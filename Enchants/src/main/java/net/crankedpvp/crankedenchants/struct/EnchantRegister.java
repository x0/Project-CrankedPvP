package net.crankedpvp.crankedenchants.struct;


import com.google.common.collect.ImmutableList;
import lombok.Getter;
import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.enchantments.common.*;
import net.crankedpvp.crankedenchants.enchantments.legendary.*;
import net.crankedpvp.crankedenchants.enchantments.mythic.*;
import net.crankedpvp.crankedenchants.enchantments.rare.*;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.enums.GearType;
import org.apache.commons.lang.Validate;
import org.bukkit.Bukkit;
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
                new Aquatic(), new AutoSmelt(), new BatVision(), new EnderShift(), new ExplosiveImmunity(), new FeatherWeight(), new FlameElemental(),
                new Ghost(), new Obliterate(), new Tray(), new Zeus(), new AntiGravity(), new ArrowLifesteal(), new ArrowRain(), new Bleed(), new Blessed(),
                new Blind(), new Cleave(), new Corruption(), new DeathCurse(), new Entangle(), new Fearless(), new Frozen(), new Haste(), new Hellforged(),
                new Implants(), new Jump(), new Longbow(), new Plunder(), new RocketEscape(), new Speed(), new Spiked(), new Teleportation(), new Aegis(),
                new Angelic(), new BombAura(), new CriticalShot(), new Dodge(), new DoubleStrike(), new DualWield(), new Eradicate(), new Guardians(), new HolySmite(),
                new IceAspect(), new IceTrap(), new Metaphysical(), new ObsidianBreaker(), new ObsidianShield(), new Petrify(), new Purge(), new SoulShot(), new Tank(),
                new Unholy(), new Valor(), new Armored(), new BloodLust(), new Crushing(), new Deathbringer(), new Detonate(), new Diminish(), new Drunk(), new Enlighted(),
                new Execute(), new HealthBoost(), new Inquisitive(), new Insanity(), new Judgement(), new LifeEssence(), new Lifesteal(), new Platemail(), new Rage(), new Silence(),
                new Trickshot()
        );
/*        registerAll(
                new Aquatic(), new Gears(), new Glowing(), new AutoSmelt(), new EnderShift(), new CreeperArmor(), new Spirits(), new Ghost(), new FeatherWeight(),
                new Obliterate(), new ThunderingBlow(), new Aegis(), new AntiGravity(), new Bleed(),
                new Blessed(), new Insomnia(), new Entangle(), new Frozen(), new Haste(), new Blind(),
                new Implants(), new Trap(), new RocketEscape(), new Cactus(), new Teleportation(), new Voodoo(), new Angelic(),
                new Shockwave(), new Dodge(), new DoubleStrike(), new Guardians(), new Valor(), new Tank(), new ObsidianDestroyer(), new ObsidianShield(), new Metaphysical(),
                new Armored(), new BloodLust(), new Deathbringer(), new Diminish(), new Drunk(), new Enlighted(),
                new Execute(), new Overload(), new Inquisitive(), new Insanity(), new Lifesteal(), new Rage(), new BossSlayer(),
                new Silence(), new Confusion(), new Springs(), new RepairGuard(), new IceAspect(), new Demonforged(), new Reforged(), new Hardened(),
                new Wither(), new Vampire(), new Poison(), new Poisoned(), new Stormcaller(), new Solitude(), new Experience(), new Oxygenate(), new Lifebloom(),
                new Curse(), new SkillSwipe(), new Ravenous(), new Molten(), new Berserk(), new SelfDestruct(), new Ragdoll(), new DeepWounds(), new Pummel(),
                new Paralyze(), new Greatsword(), new DivineImmolation(), new Dominate(), new Clarity(), new Epicness(), new Decapitation(), new Telepathy(),
                new Commander(), new Trickster(), new Tray(), new Detonate(), new Teleblock(), new Paradox(), new NaturesWrath(), new DeathGod(), new Barbarian(),
                new Inversion(), new Devour(), new Cleave(), new SpiritLink(), new Leadership(), new Disintegrate(), new Protection(), new Blacksmith(), new EnderWalker(),
                new Assassin(), new Destruction(), new PlagueCarrier(), new SelfDestruct(), new UndeadRuse(), new Heavy(), new ArrowDeflect(), new Block(), new SmokeBomb(),
                new Enrage(), new AntiCactus(), new Immortal(), new AntiGank(), new Headless(), new Lucky(), new Abyss(), new AntiLife(), new Fat(), new KeyGrind(), new Judgement()
        );

        //register heroic enchantments
        registerAll(new AtomicDetonate(), new GodlyOverload(), new DivineEnlighted(), new EtherealDodge(), new PlanetaryDeathbringer(), new SoulHardened(),
                new DeepBleed(), new PolymorphicMetaphysical());*/
        //this.register(new Platemail());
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
            Bukkit.getLogger().warning("Failed to register enchantment " + enchantment.getName());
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

    public Collection<Enchantment> getOrderedEnchantments(GearType type) {
        Validate.notNull(type);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getType() == type)).sorted(Comparator.comparing(Enchantment::getTier)).collect(Collectors.toList());
    }

    public List<Enchantment> getOrderedEnchantments(EnchantTier tier) {
        Validate.notNull(tier);
        return getEnchantments().stream().filter(customEnchantment -> (customEnchantment.getTier() == tier)).sorted(Comparator.comparing(Enchantment::getID)).collect(Collectors.toList());
    }

    public Collection<Enchantment> getEnchantments() {
        return Collections.unmodifiableCollection(this.enchantments.values());
    }
    public Enchantment selectRandomEnchantment(EnchantTier enchantTier) {
        Collection<Enchantment> enchantments = this.getEnchantments(enchantTier);
        return (enchantments.size() > 0) ? ImmutableList.copyOf(enchantments).get(ThreadLocalRandom.current().nextInt(enchantments.size())) : null;
    }
}
