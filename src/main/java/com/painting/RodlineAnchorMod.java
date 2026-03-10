package com.painting;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RodlineAnchorMod implements ModInitializer {
	public static final String MOD_ID = "rodlineanchor";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Rodline Anchor initialized");
	}
}
