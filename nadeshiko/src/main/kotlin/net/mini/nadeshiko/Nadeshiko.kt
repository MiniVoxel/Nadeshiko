package net.mini.nadeshiko

import net.fabricmc.api.ModInitializer
import net.mini.nadeshiko.agent.AgentLoader
import org.slf4j.LoggerFactory

object Nadeshiko : ModInitializer {
    private val logger = LoggerFactory.getLogger("nadeshiko")

	override fun onInitialize() {
		logger.info("Hello Fabric world!")
	}
}