package com.ytlife.ytlifesim;

import com.mojang.logging.LogUtils;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(YTLifeSim.MOD_ID)
public class YTLifeSim {
    public static final String MOD_ID = "ytlifesim";
    private static final Logger LOGGER = LogUtils.getLogger();

    public YTLifeSim() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("YouTuber Life Simulator загружен");
    }
}
