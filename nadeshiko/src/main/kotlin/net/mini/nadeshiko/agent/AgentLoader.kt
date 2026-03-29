package net.mini.nadeshiko.agent

import com.sun.tools.attach.VirtualMachine
import net.mini.nadeshiko.files.FileManager
import kotlin.concurrent.atomics.AtomicBoolean
import kotlin.concurrent.atomics.ExperimentalAtomicApi

@OptIn(ExperimentalAtomicApi::class)
object AgentLoader {
    private val agentReady = AtomicBoolean(false)
    val agentLoaded : Boolean
        get() = agentReady.load()

    fun extract(){
        FileManager.extract("/rtmagent.jar", FileManager.agentFile)
        agentReady.store(true)
    }

    fun attach(){
        if (!agentLoaded) error("Agent not loaded yet!")

        val pid = ProcessHandle.current().pid().toString()

        val vm = VirtualMachine.attach(pid)
        println("Attempt to load agent  to vm $pid with path ${FileManager.agentFile.absolutePath}")
        vm.loadAgent(FileManager.agentFile.absolutePath)
        vm.detach()

        println("Agent attached")
    }
}