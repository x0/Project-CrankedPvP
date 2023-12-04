package net.crankedpvp.staritems.staritems.cosmic;

import net.crankedpvp.crankedmasks.CrankedMasksAPI;
import net.crankedpvp.crankedutils.utils.Arrow;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.CooldownUtils;
import net.crankedpvp.crankedutils.utils.PotionEffectUtils;
import net.crankedpvp.staritems.cooldowns.SantasPieAbility;
import net.crankedpvp.staritems.cooldowns.SantasPresentAbility;
import net.crankedpvp.staritems.struct.ArmorType;
import net.crankedpvp.staritems.struct.StarItem;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.potion.PotionEffectType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class CosmicSantasBeard extends StarItem {
    @Override
    public String getName() {
        return "Santas Beard";
    }

    @Override
    public Material getHeldMaterial() {
        return Material.SNOW;
    }

    @Override
    public Material getVisualMaterial() {
        return Material.SNOW;
    }

    @Override
    public short getData() {
        return 0;
    }

    @Override
    public String getDisplayName() {
        return "&c&lSantas Beard";
    }

    @Override
    public List<String> getLore() {
        return Arrays.asList(
                "&fThe long and fluffy beard",
                "&floved by all at Christmas",
                ""
        );
    }

    @Override
    public List<String> getAbilities() {
        return Arrays.asList(
                "Bypass Abyss slowness",
                "Santas Present Ability",
                " &7&o(Chance to gain positive effects)",
                "Santas Pie Eater Ability",
                " &7&o(Chance to gain +6 absorption hearts)"
        );
    }

    @Override
    public ArmorType getArmorType() {
        return ArmorType.HELMET;
    }


    @Override
    public void onEquip(Player player) {
    }

    @Override
    public void onUnequip(Player player) {
    }


    @Override
    public void onIncomingDamage(Player victim, Entity attacker, EntityDamageByEntityEvent event) {
        if(attacker instanceof Player) {
            if(CooldownUtils.isCooldownActive(victim, "santas_beard_pie_eater_ability")) return;
            CooldownUtils.registerCooldown(victim, new SantasPieAbility());
            PotionEffectUtils.addExtraPotionEffect(victim, PotionEffectType.ABSORPTION, 3, "santas_beard_pie_eater_ability", 5);
            victim.sendMessage(CC.translate(CC.translate("&c&lSantas Beard &8" + Arrow.arrow() + " &7You ate ALOT of pies, lots of fat, lots of &eabsorption")));
        }
    }


    private List<Player> damageIncrease = new ArrayList<>();
    private List<Player> damageDecrease = new ArrayList<>();
    private List<Player> rageDamage = new ArrayList<>();

    @Override
    public void onOutgoingDamage(Player attacker, Entity victim, EntityDamageByEntityEvent event) {
        if(!(victim instanceof Player)) return;
        if (event.isCancelled()) return;

        if(damageIncrease.contains(attacker)) super.getDamageHandler().increaseDamage(5, event, "santas_beard_inc");
        if(damageDecrease.contains(victim)) super.getDamageHandler().reduceDamage(5, event, "santas_beard_reduc");

        double chance = 0.5D;
        if(CrankedMasksAPI.hasMaskEquipped(attacker, "santa")) chance *= 2;
        if(ThreadLocalRandom.current().nextDouble() > chance) return;

        if(CooldownUtils.isCooldownActive(attacker, "santas_beard_present_ability")) return;
        CooldownUtils.registerCooldown(attacker, new SantasPresentAbility());
        int num = ThreadLocalRandom.current().nextInt(1, 4);
        switch(num) {
            case 1:
                damageIncrease.add(attacker);
                attacker.sendMessage(CC.translate(CC.translate("&c&lSantas Beard &8" + Arrow.arrow() + " &7Santa dropped a present giving you &c+5% outgoing damage")));
                break;
            case 2:
                damageDecrease.add(attacker);
                attacker.sendMessage(CC.translate(CC.translate("&c&lSantas Beard &8" + Arrow.arrow() + " &7Santa dropped a present giving you &b-5% incoming damage")));
                break;
            case 3:
                PotionEffectUtils.addPotionEffect(attacker, PotionEffectType.SPEED, 5, "santas_beard_speed", 5);
                attacker.sendMessage(CC.translate(CC.translate("&c&lSantas Beard &8" + Arrow.arrow() + " &7Santa dropped a present giving you &aSpeed V")));
                break;
            case 4:
                rageDamage.add(attacker);
                attacker.sendMessage(CC.translate(CC.translate("&c&lSantas Beard &8" + Arrow.arrow() + " &7Santa dropped a present giving you &4+10% Rage Damage")));
                break;
        }

        this.getStarItemsPlugin().getServer().getScheduler().runTaskLater(this.getStarItemsPlugin(), () -> this.removeFromAll(attacker), 5 * 20L);
    }

    private void removeFromAll(Player player) {
        this.rageDamage.remove(player);
        this.damageDecrease.remove(player);
        this.damageIncrease.remove(player);
    }

}
