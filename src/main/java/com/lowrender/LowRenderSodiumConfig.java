package com.lowrender;

import net.caffeinemc.mods.sodium.api.config.ConfigEntryPoint;
import net.caffeinemc.mods.sodium.api.config.structure.ConfigBuilder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class LowRenderSodiumConfig implements ConfigEntryPoint {
    @Override
    public void registerConfigLate(ConfigBuilder builder) {
        Identifier id = Identifier.parse("sodium:general.render_distance");

        var option = builder.createIntegerOption(id);
        option.setName(Component.translatable("options.renderDistance"));
        option.setTooltip(Component.translatable("lowrender.tooltip"));
        option.setStorageHandler(LowRender::apply);
        option.setBinding(LowRender::setDistance, LowRender::getDistance);
        option.setDefaultValue(12);
        option.setRange(0, 32, 1);
        option.setValueFormatter(value -> value == 0
                ? Component.translatable("lowrender.zero")
                : Component.translatable("options.chunks", value));

        builder.registerOwnModOptions().registerOptionReplacement(id, option);
    }
}
