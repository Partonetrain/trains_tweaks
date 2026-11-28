package info.partonetrain.trains_tweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import info.partonetrain.trains_tweaks.AllFeatures;
import info.partonetrain.trains_tweaks.feature.horse.HorseFeature;
import info.partonetrain.trains_tweaks.feature.horse.HorseFeatureConfig;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.animal.horse.Llama;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(Llama.class)
public class Horse_LlamaMixin {
    @ModifyArg(method = "setStrength", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(II)I"), index = 0)
    private int trains_tweaks$setRandomStrength(int a) {
        if (!AllFeatures.HORSE_FEATURE.isIncompatibleLoaded() && HorseFeature.enabled && HorseFeatureConfig.LLAMA_STRENGTH_BUFF.getAsInt() != 0) {
            Llama self = (Llama)(Object)this;
            return HorseFeatureConfig.LLAMA_STRENGTH_BUFF.getAsInt();
        }
        return a;
    }

    @ModifyReturnValue(method = "getMaxTemper", at = @At("RETURN"))
    private static int trains_tweaks$getMaxTemper(int original) {
        if (!AllFeatures.HORSE_FEATURE.isIncompatibleLoaded() && HorseFeature.enabled && HorseFeatureConfig.MAX_LLAMA_TEMPER.getAsInt() != HorseFeatureConfig.MAX_LLAMA_TEMPER.getDefault()) {
            return HorseFeatureConfig.MAX_LLAMA_TEMPER.getAsInt();
        }
        return original;
    }

    @WrapOperation(method = "handleEating", at= @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;is(Lnet/minecraft/world/item/Item;)Z", ordinal = 1))
    private static boolean trains_tweaks$handleEating(ItemStack instance, Item item, Operation<Boolean> original) {
        if(!AllFeatures.HORSE_FEATURE.isIncompatibleLoaded() && HorseFeature.enabled && HorseFeatureConfig.TEMPT_ITEMS_CAUSES_BREEDING.getAsBoolean()) {
            return instance.is(ItemTags.LLAMA_TEMPT_ITEMS);
        }
        return original.call(instance, item);
    }
}