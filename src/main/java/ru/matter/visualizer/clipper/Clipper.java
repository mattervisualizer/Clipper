package ru.matter.visualizer.clipper;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = Clipper.MODID, name = Clipper.NAME, version = Clipper.VERSION)
public class Clipper {
    public static final String MODID = "clipper";
    public static final String NAME = "Clipper";
    public static final String VERSION = "1.0-SNAPSHOT";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
    }
}