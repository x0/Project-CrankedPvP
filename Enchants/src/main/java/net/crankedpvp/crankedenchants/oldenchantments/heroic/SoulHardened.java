package net.crankedpvp.crankedenchants.oldenchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.oldenchantments.elite.Hardened;
import net.crankedpvp.crankedenchants.struct.cache.EnchantInfo;
import net.crankedpvp.crankedenchants.struct.enchantstruct.ArmorIncomingPVPDamageEventEnchant;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.Reloadable;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.PVPUtils;
import net.crankedpvp.crankedutils.utils.items.ItemUtils;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.inventory.ItemStack;

public class SoulHardened extends ArmorIncomingPVPDamageEventEnchant implements Reloadable, HeroicEnchantment {

    private Hardened baseEnchantment;

    public SoulHardened() {
        super("Soul Hardened", EnchantTier.HEROIC, false, 3, GearType.ARMOR, "Armor takes less durability damage.");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Hardened) this.baseEnchantment = (Hardened) enchantment;
    }

    @Override
    public void runIncomingDamageEvent(EntityDamageByEntityEvent event, Player victim, LivingEntity attacker, EnchantInfo enchantInfo) {
        if (Math.random() < this.baseEnchantment.procChance * enchantInfo.getLevel()) {
            this.baseEnchantment.particle.setLocation(victim.getLocation()).display(PVPUtils.getNearbyPlayersExceptPlayer(victim, 30));
            for (ItemStack itemStack : victim.getInventory().getArmorContents()) {
                if (!ItemUtils.isArmor(itemStack)) continue;
                itemStack.setDurability((short) (itemStack.getDurability() - (this.baseEnchantment.getMax() + enchantInfo.getLevel() + 2)));
            }
        }
    }

    @Override
    public void reloadValues() {
    }

    @Override
    public String getBaseEnchantment() {
        return "hardened";
    }
}