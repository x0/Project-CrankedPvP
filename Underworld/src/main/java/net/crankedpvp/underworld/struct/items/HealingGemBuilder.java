package net.crankedpvp.underworld.struct.items;

import de.tr7zw.nbtapi.NBTItem;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.crankedenchants.struct.items.CustomItem;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import net.crankedpvp.crankedutils.utils.items.SkullUtils;
import net.crankedpvp.underworld.struct.wavespawner.WaveSpawnerTier;
import org.bukkit.inventory.ItemStack;

import java.util.UUID;

public class HealingGemBuilder extends CustomItem {

    public HealingGemBuilder(int level) {
        super("healing-gem");

        int cooldown = 20 - level;
        int healAmount = 5 + level;

        ItemStack itemStack = new ItemBuilder(this.getHealGemTier(level).getSkull())
                .setName("&c&lDraculas Lifesteal")
                .addLore(
                        "&7An ancient gem made by combining",
                        "&7a demons heart and a diamond.",
                        "",
                        "&c&lRight Click",
                        " &fHeal yourself substantially to continue",
                        " &ffighting underworld mobs with more health",
                        "",
                        "&c&lLeft Click",
                        " &fAttack any underworld mob with draculas",
                        " &flifesteal heart to slightly heal yourself",
                        " &fand damage the mob for half of its health!",
                        "&f",
                        "&c&lHeart Stats",
                        " &c• &fLevel: &c" + level,
                        " &c• &fCooldown: &c" + cooldown + "s",
                        " &c• &fHeal Amount: &c" + healAmount + " ❤"
                )
                .colorize()
                .build();

        NBTItem nbtItem = new NBTItem(itemStack);
        nbtItem.setString("randomUUID", String.valueOf(UUID.randomUUID()));
        nbtItem.setInteger("healing-cooldown", cooldown);
        nbtItem.setInteger("healing-level", level);
        nbtItem.setInteger("healing-amount", healAmount);
        super.nbtItem = nbtItem;
        super.applyID();
    }

    public HealingGemBuilder() {
        this(1);
    }

    public HealingGemBuilder(ItemStack itemStack) {
        super("healing-gem");
        this.nbtItem = new NBTItem(itemStack);
    }

    public HealingGemBuilder setLevel(int level) {
        this.nbtItem.setInteger("healing-level", level);
        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setLoreLine("&7Level: &f" + level, 6)
                .build());
        return this;
    }

    public HealingGemBuilder setCooldown(int cooldown) {
        this.nbtItem.setInteger("healing-cooldown", cooldown);
        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setLoreLine("&7Cooldown: &f" + cooldown + "s", 6)
                .build());
        return this;
    }

    public HealingGemBuilder setHealAmount(int healAmount) {
        this.nbtItem.setInteger("healing-amount", healAmount);
        this.nbtItem = new NBTItem(new ItemBuilder(this.nbtItem.getItem())
                .setLoreLine("&7Heal Amount: &f" + healAmount + "s", 7)
                .build());
        return this;
    }

    public HealingGemBuilder upgrade() {
        this.setLevel(this.getLevel() + 1)
        .setCooldown(this.getCooldown() - 1)
        .setHealAmount(this.getHealAmount() + 1);

        if (this.getLevel() == 5 || this.getLevel() == 10)
            this.nbtItem = new NBTItem(SkullUtils.editSkullTexture(this.nbtItem.getItem(), this.getHealGemTier().getSkullTexture()));

        return this;
    }


    public int getUpgradePrice() {
        if (this.getLevel() == 15) {
            return -1;
        }

        return this.getLevel() * 10;
    }


    public int getLevel() {
        return this.nbtItem.getInteger("healing-level");
    }

    public int getCooldown() {
        return this.nbtItem.getInteger("healing-cooldown");
    }

    public int getHealAmount() {
        return this.nbtItem.getInteger("healing-amount");
    }

    public HealGemTier getHealGemTier(int level) {
        if (level < 5) {
            return HealGemTier.TIER_I;
        }

        if (level < 10) {
            return HealGemTier.TIER_II;
        }

        if (level <= 15) {
            return HealGemTier.TIER_III;
        }

        return HealGemTier.TIER_I;
    }

    public WaveSpawnerTier getRequiredTier() {
        return this.getHealGemTier().getWaveSpawnerTier();
    }

    public HealGemTier getHealGemTier() {
        return this.getHealGemTier(this.getLevel());
    }

    @Getter
    @AllArgsConstructor
    public enum HealGemTier {
        TIER_I(WaveSpawnerTier.TIER_I, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNTFmMzI1ZTJmZjRkNzZjODZiNjFlYzc3YTlmNWMyNDE2MmFhZmZhZDUzYWE3OWNlNTQ5NjJmNzQzOGM0NGNlOSJ9fX0="),
        TIER_II(WaveSpawnerTier.TIER_III, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZGViMDVkY2U2ZTg2YmZhM2Q3NWJmZDFlMDE1ZDM0ZjRhNzMxYTllNzA5ZmJkYTYxMWE2ODRjYjU2ZDdhNDU3NiJ9fX0="),
        TIER_III(WaveSpawnerTier.TIER_V, "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNzIzYjQ4YjllZGI5MTBlYWNmZmNmMDc4MmE0YzljMWRhZDY5ODVlYmQ0MmY2OTA4ZDY4YmFlNzUyYjRiNmVkMiJ9fX0=")
        ;
        private final WaveSpawnerTier waveSpawnerTier;
        private final String skullTexture;

        public ItemStack getSkull() {
            return SkullUtils.getSkull(this.getSkullTexture()).clone();
        }

        public int getLevelForTier() {
            return this.ordinal() * 5;
        }
    }
}