package net.mini.nadeshiko.boot

import net.mini.nadeshiko.agent.AgentLoader

object PreLaunch {

    @JvmStatic
    fun run(){
        AgentLoader.attach()
    }
}