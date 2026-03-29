package net.mini.nadeshiko.boot

object PreMain {
    @JvmStatic
    fun run(){
        val allowAttach = System.getProperties().getProperty("jdk.attach.allowAttachSelf")?.toBoolean() ?: false

        if (!allowAttach) {
            error("Self Attach is prohibited, please add \"-Djdk.attach.allowAttachSelf=true\" to the jvm args\n as this is required to allow runtime mixins")
        }
    }
}
