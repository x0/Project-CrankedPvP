package net.crankedpvp.crankedenchants.struct;


import com.google.common.collect.ImmutableList;
import lombok.Getter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.enchantments.common.*;
import net.crankedpvp.crankedenchants.enchantments.cursed.*;
import net.crankedpvp.crankedenchants.enchantments.heroic.DivineEnlighted;
import net.crankedpvp.crankedenchants.enchantments.heroic.DynamicImmunity;
import net.crankedpvp.crankedenchants.enchantments.heroic.ShadowAssassin;
import net.crankedpvp.crankedenchants.enchantments.heroic.SpinfulTrickshot;
import net.crankedpvp.crankedenchants.enchantments.legendary.*;
import net.crankedpvp.crankedenchants.enchantments.mythic.*;
import net.crankedpvp.crankedenchants.enchantments.rare.*;
import net.crankedpvp.crankedenchants.enchantments.soul.*;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import net.crankedpvp.crankedutils.utils.CC;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.HandlerList;

import java.util.*;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Collectors;

public class EnchantRegister {

    @Getter
    private static EnchantRegister instance;
    private final CrankedEnchants plugin;
    private final Map<String, Enchantment> enchantments;


    public EnchantRegister(CrankedEnchants plugin) {
        instance = this;
        this.plugin = plugin;
        this.enchantments = new HashMap<>();
    }

    public void initialize() {
        registerAll(
                new Aquatic(), new ArrowDeflect(), new AutoSmelt(), new BatVision(), new EnderShift(), new ExplosiveImmunity(), new FeatherWeight(), new FlameElemental(),
                new Ghost(), new Obliterate(), new Tray(), new Zeus(),

                new AntiGravity(), new ArrowLifesteal(), new ArrowRain(), new Bleed(), new Blessed(),
                new Blind(), new Cleave(), new Corruption(), new DeathCurse(), new DemonicAura(), new Entangle(), new Fearless(), new Frozen(), new Haste(), new Hellforged(),
                new Implants(), new Jump(), new Longbow(), new Plunder(), new Reinforced(), new RocketEscape(), new Speed(), new Spiked(), new Teleportation(), new WildMark(),

                new Aegis(), new Angelic(), new Assassin(), new Backbone(), new BombAura(), new CriticalShot(), new Dodge(), new DoubleStrike(), new DualWield(), new Eradicate(), new Guardians(), new HolySmite(),
                new IceAspect(), new IceTrap(), new Metaphysical(), new ObsidianBreaker(), new ObsidianShield(), new Petrify(), new Purge(), new SoulShot(), new Tank(),
                new Unholy(), new Valor(),

                new Armored(), new BloodLust(), new Crushing(), new Deathbringer(), new Detonate(), new Diminish(), new Drunk(), new Enlighted(),
                new Execute(), new HealthBoost(), new Inquisitive(), new Insanity(), new Judgement(), new LifeEssence(), new Lifesteal(), new Platemail(), new Rage(), new Silence(),
                new Trickshot(),

                new DivineImmolation(), new Immortal(), new Lockdown(), new Sabotage(), new Shock(), new SoulTrap(), new Teleblock(),


                new Abyss(), new Chef(), new CursedMark(), new Enforcer(), new Enrage(), new Equalizer(), new Fat(), new Halloweenify(), new Internal(), new Jewels(),
                new Lucky(), new Mirror(), new Ricochet(), new RotAndDecay(), new Spectral() // new TreasureHunt()
        );
        registerAll(new DivineEnlighted(), new DynamicImmunity(), new ShadowAssassin(), new SpinfulTrickshot());
    }

    public void registerAll(Enchantment... enchantments) {
        for (Enchantment enchantment : enchantments) {
            register(enchantment);
        }
    }

    public void register(Enchantment enchantment) {
        try {
            this.enchantments.put(enchantment.getID(), enchantment);
            this.plugin.getServer().getPluginManager().registerEvents(enchantment, plugin);
        } catch (Exception e) {
            Bukkit.getConsoleSender().sendMessage(CC.translate("&cFailed to register enchantment " + enchantment.getName()));
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.enchantments.forEach(((enchantName, enchantment) -> HandlerList.unregisterAll(enchantment)));
        this.enchantments.clear();
    }

    public void unregister(Enchantment enchantment) {
        HandlerList.unregisterAll(enchantment);
        this.enchantments.remove(enchantment.getName());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isEnchantment(String name) {
        return (getEnchantmentFromID(name) != null);
    }

    public Enchantment getEnchantmentFromID(String id) {
        Validate.notNull(id);
        Validate.notEmpty(id);
        return this.enchantments.get(id.toLowerCase());
    }

    public Enchantment getEnchantmentFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getEnchantIDFromName(name);
        return this.enchantments.get(name.toLowerCase());
    }

    public String getEnchantIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<Enchantment> getEnchantments(EnchantTier tier) {
        Validate.notNull(tier);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getTier() == tier)).collect(Collectors.toList());
    }

    public Collection<Enchantment> getEnchantments(GearType type) {
        Validate.notNull(type);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getType() == type)).collect(Collectors.toList());
    }

    public Collection<Enchantment> getEnchantments(Material material) {
        Validate.notNull(material);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getType().contains(material))).collect(Collectors.toList());
    }

    public Collection<Enchantment> getOrderedEnchantments(GearType type) {
        Validate.notNull(type);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getType() == type)).sorted(Comparator.comparing(Enchantment::getTier)).collect(Collectors.toList());
    }

    public List<Enchantment> getOrderedEnchantments(EnchantTier tier) {
        Validate.notNull(tier);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getTier() == tier)).sorted(Comparator.comparing(Enchantment::getID)).collect(Collectors.toList());
    }

    public List<Enchantment> getOrderedEnchantments(Material material) {
        Validate.notNull(material);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getType().contains(material))).sorted(Comparator.comparing(Enchantment::getID)).collect(Collectors.toList());
    }

    public Collection<Enchantment> getEnchantments() {
        return Collections.unmodifiableCollection(this.enchantments.values());
    }
    public Enchantment selectRandomEnchantment(EnchantTier enchantTier) {
        Collection<Enchantment> enchantments = this.getEnchantments(enchantTier);
        return (enchantments.size() > 0) ? ImmutableList.copyOf(enchantments).get(ThreadLocalRandom.current().nextInt(enchantments.size())) : null;
    }
}
