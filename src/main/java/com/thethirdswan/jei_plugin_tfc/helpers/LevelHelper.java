package com.thethirdswan.jei_plugin_tfc.helpers;

import net.minecraft.client.Minecraft;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class LevelHelper {
    public static Optional<Level> getServerLevel() {
        Minecraft inst = Minecraft.getInstance();
        return Optional.of(inst).map(Minecraft::getSingleplayerServer)
                .map(integratedServer -> integratedServer.getLevel(Level.OVERWORLD));
    }

    @NotNull
    public static Level getLevel() {
        Minecraft inst = Minecraft.getInstance();
        Level level = inst.level;
        if (level != null) {
            return level;
        }
        return new FakeLevel();
    }
}
