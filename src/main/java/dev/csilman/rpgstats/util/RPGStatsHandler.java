package dev.csilman.rpgstats.util;

import dev.csilman.rpgstats.RPGStatsMod;
import dev.csilman.rpgstats.attributes.ModAttributes;
import dev.csilman.rpgstats.dataattachment.ModData;
import dev.csilman.rpgstats.dataattachment.RPGStats;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

import java.util.Objects;

public class RPGStatsHandler {

    private static final ResourceLocation STR_MOD_ID = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "str_mod_id");
    private static final ResourceLocation CON_MOD_ID = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "con_mod_id");
    private static final ResourceLocation CON_MOD_ID_2 = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "con_mod_id_2");
    private static final ResourceLocation DEX_MOD_ID = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "dex_mod_id");
    private static final ResourceLocation DEX_MOD_ID_2 = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "dex_mod_id_2");
    private static final ResourceLocation WIS_MOD_ID = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "wis_mod_id");
    private static final ResourceLocation INT_MOD_ID = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "int_mod_id");
    private static final ResourceLocation CHA_MOD_ID = ResourceLocation.fromNamespaceAndPath(RPGStatsMod.MOD_ID, "cha_mod_id");

    public static void applyStats(Player player) {
        // Needs to be called whenever a player's RPGStats gets updated.
        // This is what applies all the changes to the attributes.
        RPGStats stats = player.getData(ModData.RPG_STATS);

        // Intellij suggested requiring non-null, but I am pretty sure getData will just set the default values lol
        Objects.requireNonNull(
                player.getAttribute(ModAttributes.STRENGTH),
                String.format("[%s] Attempted to set player Strength attribute to null", RPGStatsMod.MOD_ID)
        ).setBaseValue(stats.getRPGStat(RPGStatsEnum.Strength));

        Objects.requireNonNull(
                player.getAttribute(ModAttributes.CONSTITUTION),
                String.format("[%s] Attempted to set player Constitution attribute to null", RPGStatsMod.MOD_ID)
        ).setBaseValue(stats.getRPGStat(RPGStatsEnum.Constitution));

        Objects.requireNonNull(
                player.getAttribute(ModAttributes.DEXTERITY),
                String.format("[%s] Attempted to set player Dexterity attribute to null", RPGStatsMod.MOD_ID)
        ).setBaseValue(stats.getRPGStat(RPGStatsEnum.Dexterity));

        Objects.requireNonNull(
                player.getAttribute(ModAttributes.WISDOM),
                String.format("[%s] Attempted to set player Wisdom attribute to null", RPGStatsMod.MOD_ID)
        ).setBaseValue(stats.getRPGStat(RPGStatsEnum.Wisdom));

        Objects.requireNonNull(
                player.getAttribute(ModAttributes.INTELLIGENCE),
                String.format("[%s] Attempted to set player Intelligence attribute to null", RPGStatsMod.MOD_ID)
        ).setBaseValue(stats.getRPGStat(RPGStatsEnum.Intelligence));

        Objects.requireNonNull(
                player.getAttribute(ModAttributes.CHARISMA),
                String.format("[%s] Attempted to set player Strength Charisma to null", RPGStatsMod.MOD_ID
                )).setBaseValue(stats.getRPGStat(RPGStatsEnum.Charisma));

        refreshStatEffects(player);
    }

    private static void refreshStatEffects(Player player) {
        // Update attributes based on RPGStat attributes
        // The attributes are such that equipment that increases your RPGStat attribute will affect modifiers
        AttributeMap attributes = player.getAttributes();

        //--------------------
        // Strength
        //--------------------
        double strength = attributes.getValue(ModAttributes.STRENGTH);
        double strengthMod = Math.floor((strength)/2.0d)+((0.25d*(strength-1))); // 1 attack damage every 2 levels + 0.25 per level. Adjusted to be zero at level 1
        AttributeModifier modifier = new AttributeModifier(
            STR_MOD_ID, strengthMod, AttributeModifier.Operation.ADD_VALUE
        );

        Objects.requireNonNull(attributes.getInstance(Attributes.ATTACK_DAMAGE)).addOrUpdateTransientModifier(modifier);

        //--------------------
        // Constitution
        //--------------------
        double constitution = attributes.getValue(ModAttributes.CONSTITUTION);
        double constitutionMod = Math.floor((constitution/2.0d))*2.0d; // Every even level increase HP by 1 heart (2)
        double constitutionMod2 = (Math.ceil((constitution/2.0d))-1)*0.05d; // Every odd level increase knock res by 0.10. Adjusted to be zero at level 1
        modifier = new AttributeModifier(
                CON_MOD_ID, constitutionMod, AttributeModifier.Operation.ADD_VALUE
        );

        Objects.requireNonNull(attributes.getInstance((Attributes.MAX_HEALTH))).addOrUpdateTransientModifier(modifier);
        player.setHealth(player.getMaxHealth());

        modifier = new AttributeModifier(
                CON_MOD_ID_2, constitutionMod2, AttributeModifier.Operation.ADD_VALUE
        );

        Objects.requireNonNull(attributes.getInstance((Attributes.KNOCKBACK_RESISTANCE))).addOrUpdateTransientModifier(modifier);

        //--------------------
        // Dexterity
        //--------------------
        double dexterity = attributes.getValue(ModAttributes.DEXTERITY);
        double dexterityMod = Math.floor(dexterity)*0.0025d; // Every level increase move speed by 1.25%
        double dexterityMod2 = Math.floor(dexterity)*1.25d; // Every level increase mining speed by 1.75%

        modifier = new AttributeModifier(
                DEX_MOD_ID, dexterityMod, AttributeModifier.Operation.ADD_VALUE
        );

        Objects.requireNonNull(attributes.getInstance(Attributes.MOVEMENT_SPEED)).addOrUpdateTransientModifier(modifier);

        modifier = new AttributeModifier(
                DEX_MOD_ID_2, dexterityMod2, AttributeModifier.Operation.ADD_VALUE
        );

        Objects.requireNonNull(attributes.getInstance(Attributes.MINING_EFFICIENCY)).addOrUpdateTransientModifier(modifier);

    }
}
