package com.notgamers.npt.item;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class ModFoodComponents {
    public static final FoodComponent Rod_Uranium = new FoodComponent.Builder()
            .nutrition(0)
            .saturationModifier(0f)
            .statusEffect(new StatusEffectInstance(StatusEffects.POISON, 2400, 10), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.WITHER, 2400, 10), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 2400, 10), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 2400, 10), 1f)
            .statusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 2400, 10), 1f)
            .alwaysEdible()
            .build();
}
