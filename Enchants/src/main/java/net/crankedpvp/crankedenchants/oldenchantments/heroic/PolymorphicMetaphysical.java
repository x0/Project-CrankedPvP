package net.crankedpvp.crankedenchants.oldenchantments.heroic;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.CrankedEnchantsAPI;
import net.crankedpvp.crankedenchants.oldenchantments.ultimate.Metaphysical;
import net.crankedpvp.crankedenchants.events.SlownessEnchantProcEvent;
import net.crankedpvp.crankedenchants.struct.annotations.ConfigValue;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;

public class PolymorphicMetaphysical extends Enchantment implements HeroicEnchantment {

    @ConfigValue
    private String message = "&d&l** POLYMORPHIC METAPHYSICAL (&8{blocked-enchantment} blocked&d&l) **";

    private Metaphysical baseEnchantment;

    public PolymorphicMetaphysical() {
        super("Polymorphic Metaphysical", EnchantTier.HEROIC, false, 4, GearType.BOOTS, "A chance to resist the slowness given by enemy Trap, Snare, and Pummel enchantments.", "At max level, you will only be affected approx. 10% of the time.");
        Enchantment enchantment = CrankedEnchants.getInstance().getEnchantRegister().getEnchantmentFromID(this.getBaseEnchantment());
        if(enchantment instanceof Metaphysical) this.baseEnchantment = (Metaphysical) enchantment;
    }

    @EventHandler
    public void runEnchantDamageProcEvent(SlownessEnchantProcEvent event) {
        if (!(event.getVictim() instanceof Player)) return;
        if (CrankedEnchantsAPI.hasEnchantment(((Player) event.getVictim()), this)) {
            if (Math.random() < this.baseEnchantment.procChance * (this.baseEnchantment.getMax() + CrankedEnchantsAPI.getEnchantmentLevel((Player) event.getVictim(), this))) {
                event.setCancelled(true);
                super.sendMessage(event.getVictim(), this.message, str -> str.replace("{blocked-enchantment}", event.getEnchantment().getName()));
            }
        }
    }

    @Override
    public String getBaseEnchantment() {
        return "metaphysical";
    }
}
