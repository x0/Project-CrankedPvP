package net.crankedpvp.adminarmor.struct;

import com.google.common.collect.Maps;
import lombok.Getter;
import net.crankedpvp.adminarmor.AdminArmorPlugin;
import net.crankedpvp.adminarmor.adminarmor.cosmic.CosmicTasteTheRainbow;
import net.crankedpvp.adminarmor.adminarmor.current.*;
import net.crankedpvp.adminarmor.adminarmor.old.CloakOfInvisibility;
import net.crankedpvp.adminarmor.adminarmor.old.MrCrux;
import net.crankedpvp.adminarmor.adminarmor.old.ReaperWings;
import net.crankedpvp.adminarmor.adminarmor.old.TuxedoClad;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

public class AdminArmorRegister {

    private AdminArmorPlugin plugin;
    private Map<String, AdminArmor> adminArmor;
    @Getter
    private Map<Player, AdminArmor> cachedPlayers;
    public AdminArmorRegister(AdminArmorPlugin plugin) {
        this.plugin = plugin;
        this.adminArmor = Maps.newConcurrentMap();
        this.cachedPlayers = Maps.newConcurrentMap();
    }

    public void initialize() {
        this.registerAll(
                new CosmicTasteTheRainbow()
        );
        /*
        this.registerAll(new TasteTheRainbow(), new Tarnhelm(), new TuxedoClad(), new ReaperWings(), new MrCrux(), new CloakOfInvisibility());
        this.registerAll(new AbyssWalkingSabatons(), new CaptainsDreadHelm(), new DevilsHeart(), new EternityBoundCrown(), new HoodOfDarkSouls(),
                new NemesisAndTheFallen(), new StarForgedChausses(), new SnowflakeSlippers(), new BuffedBard());
        /*
        old cranked
        this.registerAll(
                new AddictionPants(),
                new AgniMani(),
                new CargoPants(),
                new CloakOfInvisibility(),
                new Jester(),
                new MarkOfDeath(),
                new MrCrux(),
                new ReaperWings(),
                new RocketBoots(),
                new TasteTheRainbow(),
                new TiaraOfBliss(),
                new TuxedoClad()
        );

         */
    }

    public void registerAll(AdminArmor... adminArmors) {
        for (AdminArmor adminArmor : adminArmors) {
            this.register(adminArmor);
        }
    }

    public void register(AdminArmor adminArmor) {
        try {
            this.adminArmor.put(adminArmor.getID(), adminArmor);
            this.plugin.getServer().getPluginManager().registerEvents(adminArmor, this.plugin);
            this.plugin.getLogger().info("Successfully registered admin armor: " + adminArmor.getID());
        } catch (Exception e) {
            this.plugin.getLogger().warning("Failed to register admin armor: " + adminArmor.getID());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.adminArmor.clear();
    }

    public void unregister(AdminArmor adminArmor) {
        this.adminArmor.remove(adminArmor.getID());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isAdminArmor(String name) {
        return (this.getAdminArmorFromID(name) != null);
    }

    public AdminArmor getAdminArmorFromID(String id) {
        Validate.notNull(id);
        Validate.notEmpty(id);
        return this.adminArmor.get(id.toLowerCase());
    }

    public AdminArmor getAdminArmorFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getAdminArmorIDFromName(name);
        return this.adminArmor.get(name.toLowerCase());
    }

    public String getAdminArmorIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<AdminArmor> getAdminArmor() {
        return Collections.unmodifiableCollection(this.adminArmor.values());
    }

}
