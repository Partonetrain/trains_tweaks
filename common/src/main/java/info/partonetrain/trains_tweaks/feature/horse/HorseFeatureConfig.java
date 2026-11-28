package info.partonetrain.trains_tweaks.feature.horse;

import net.minecraft.tags.ItemTags;
import net.neoforged.neoforge.common.ModConfigSpec;

public class HorseFeatureConfig {
    public static ModConfigSpec.Builder builder;
    public final static ModConfigSpec SPEC;

    public static ModConfigSpec.BooleanValue ENABLED;
    public static ModConfigSpec.BooleanValue GUARANTEE_GREATER_THAN_OR_EQUAL_TO_STATS;
    public static ModConfigSpec.DoubleValue MAX_HEALTH_BUFF;
    public static ModConfigSpec.DoubleValue SPEED_BUFF;
    public static ModConfigSpec.DoubleValue JUMP_BUFF;
    public static ModConfigSpec.IntValue LLAMA_STRENGTH_BUFF;
    public static ModConfigSpec.IntValue MAX_TEMPER;
    public static ModConfigSpec.IntValue MAX_LLAMA_TEMPER;
    public static ModConfigSpec.BooleanValue TEMPT_ITEMS_CAUSES_BREEDING;

    static {
        builder = new ModConfigSpec.Builder();
        registerConfig(builder);
        SPEC = builder.build();
    }

    public static void registerConfig(ModConfigSpec.Builder builder) {

        ENABLED = builder
                .comment("Whether or not to enable any tweaks relating to horses and related mobs")
                .define("Horse Tweaks", true);

        GUARANTEE_GREATER_THAN_OR_EQUAL_TO_STATS = builder.comment("If set to true, a bred horse's stats will never have a random variation that makes that stat worse than the average of its parents")
                .define("Guarantee Greater Than Or Equal To Stats", true);

        MAX_HEALTH_BUFF = builder.comment("Newly-spawned horses (including offspring) with a health value lower than this will have their health upped to this minimum")
                .comment("For reference, the average is ~22.5")
                .comment("Leave as default for vanilla value")
                .defineInRange("Horse Health Minimum", 15.0, 15.0, 30.0);

        SPEED_BUFF = builder.comment("Newly-spawned horses (including offspring) with a speed value lower than this will have their speed upped to this minimum")
                .comment("For reference, the average is ~0.225, or 9.49 blocks/sec")
                .comment("Leave as default for vanilla value")
                .defineInRange("Horse Speed Minimum", 0.1125, 0.1125, 0.3375);

        JUMP_BUFF = builder.comment("Newly-spawned horses (including offspring) with a jump value lower than this will have their jump upped to this minimum")
                .comment("For reference, the average is ~0.7, or 2.89 blocks (does not scale linearly)")
                .comment("Leave as default for vanilla value")
                .defineInRange("Horse Jump Minimum", 0.4, 0.4, 1.0);

        LLAMA_STRENGTH_BUFF = builder.comment("Newly-spawned llamas (including offspring) with a strength value lower than this will have their strength upped to this minimum")
                .comment("Set to 0 to disable")
                .defineInRange("Llama Strength Minimum", 0, 0, 5);

        MAX_TEMPER = builder.comment("Max Temper of Horses, determines how easily they can be tamed. Higher values make horses more time consuming to tame on average")
                .comment("Leave as default for vanilla value")
                .defineInRange("Max Horse Temper", 100, 1, 999);

        MAX_LLAMA_TEMPER = builder.comment("Max Temper of Llamas, determines how easily they can be tamed")
                .comment("Leave as default for vanilla value")
                .defineInRange("Max Llama Temper", 30, 1, 999);

        TEMPT_ITEMS_CAUSES_BREEDING = builder.comment("If true, any item in both of the vanilla tags " + ItemTags.HORSE_FOOD.location() + " and " + ItemTags.HORSE_TEMPT_ITEMS.location() + " will act like Golden Apples for tamed horses, activating Love Mode" )
                .comment("Similarly, any item in both tags " + ItemTags.LLAMA_FOOD.location() + " and " + ItemTags.LLAMA_TEMPT_ITEMS.location() + " will act like Hay Bales for tamed llamas")
                .comment("Vanilla behavior is for this tag to only cause these mobs to follow you")
                .comment("Due to hardcoded limitations, for horses, Golden Carrots and Enchanted Golden Apples will not remove their functionality when removed from this tag")
                .define("Tempt Items Tags Causes Breeding", true);

    }
}
