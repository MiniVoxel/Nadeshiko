package net.mini.nadeshiko.files

import net.mini.nadeshiko.agent.AgentLoader
import java.io.File
import java.io.InputStream

object FileManager {
    lateinit var gameDir: File
        private set

    lateinit var configDir: File
        private set

    lateinit var nadeshikoDir: File
        private set

    lateinit var agentDir: File
        private set

    lateinit var agentFile: File
        private set

    lateinit var pluginDir: File
        private set

    @JvmStatic
    fun init(gameDir: File) {
        this.gameDir = gameDir
        nadeshikoDir = File(gameDir, "nadeshiko")

        configDir = File(nadeshikoDir, "config")
        agentDir = File(nadeshikoDir, "agent")
        agentFile = File(agentDir, "rtmagent.jar")
        pluginDir = File(nadeshikoDir, "plugins")

        createDirs(nadeshikoDir, configDir, agentDir, pluginDir)

        AgentLoader.extract()
    }


    private fun createDirs(vararg dirs: File) {
        for (dir in dirs) {
            if (!dir.exists()) {
                dir.mkdirs()
            }
        }
    }

    fun extract(from: String, to: File): File {
        val stream = javaClass.getResourceAsStream(from)
            ?: error("File $from does not exist")

        if (!to.exists()) {
            copy(stream, to)
            println("Extracting from $from to $to")
            return to
        }

        val currentHash = SimpleHash.sha256(to)
        val newHash = SimpleHash.sha256(stream)

        if (currentHash != newHash) {
            stream.close()
            val newStream = javaClass.getResourceAsStream(from)!!
            copy(newStream, to)
            println("Updating $to, hash changed")
        } else {
            println("File $to is up to date")
        }

        return to
    }

    fun copy(input: InputStream, out: File) {
        input.use { inp ->
            out.outputStream().use { outStream ->
                inp.copyTo(outStream)
            }
        }
    }
}