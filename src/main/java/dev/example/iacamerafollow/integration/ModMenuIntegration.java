package dev.example.iacamerafollow.integration;

import dev.example.iacamerafollow.CameraFollowConfig;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.network.chat.Component;

public final class ModMenuIntegration implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> {
            ConfigBuilder builder = ConfigBuilder.create()
                    .setParentScreen(parent)
                    .setTitle(Component.literal("Camera Follow"));
            ConfigCategory category = builder.getOrCreateCategory(Component.literal("General"));
            ConfigEntryBuilder entries = builder.entryBuilder();

            category.addEntry(entries.startBooleanToggle(
                    Component.literal("Immersive Aircraft camera follow"),
                    CameraFollowConfig.aircraftEnabled)
                    .setDefaultValue(true)
                    .setSaveConsumer(value -> CameraFollowConfig.aircraftEnabled = value)
                    .build());

            category.addEntry(entries.startBooleanToggle(
                    Component.literal("Boat camera follow"),
                    CameraFollowConfig.boatsEnabled)
                    .setDefaultValue(true)
                    .setSaveConsumer(value -> CameraFollowConfig.boatsEnabled = value)
                    .build());

            builder.setSavingRunnable(CameraFollowConfig::save);
            return builder.build();
        };
    }
}
