package net.crankedpvp.adminweapons.struct;

import com.google.common.collect.Maps;
import lombok.Getter;
import net.crankedpvp.adminweapons.AdminWeaponsPlugin;
import net.crankedpvp.adminweapons.adminweapons.cosmic.TimeSplitter;
import net.crankedpvp.adminweapons.adminweapons.current.*;
import net.crankedpvp.adminweapons.adminweapons.madebyretards.*;
import org.apache.commons.lang.Validate;
import org.bukkit.entity.Player;

import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

public class AdminWeaponRegister {

    private final AdminWeaponsPlugin plugin;
    private final Map<String, AdminWeapon> adminWeapons;
    @Getter
    private final Map<Player, AdminWeapon> cachedPlayers;
    public AdminWeaponRegister(AdminWeaponsPlugin plugin) {
        this.plugin = plugin;
        this.adminWeapons = Maps.newConcurrentMap();
        this.cachedPlayers = Maps.newConcurrentMap();
    }

    public void initialize() {
        this.registerAll(
                new TimeSplitter()
        );
        /*
        this.registerAll(new Kaladanda(), new BlackMirror(), new Kusangi());
        this.registerAll(new Shigenjo(), new Purifier(), new Trixary(), new Deathraze(), new Hellforge());
        this.registerAll(new Seppuku(), new Yorukaze(), new Nagamaki());
        this.registerAll(new Igniscale(), new Duskbane());
        //this.register(new Excalibur(), new Mugenjin(), new Kazeshini());
        /*
        old
        this.registerAll(new ChristmasHook(), new DiamondHook(), new ShuangGou());
        this.registerAll(new Deathraze(), new ElementalExcalibur(), new Hofund(), new Purifier(), new Retribution(), new Shigenjo(), new YinYangSword());
        this.registerAll(new Hellforge(), new NanoblackReaper(), new Trixary(), new WitchsForgery(), new YinYangAxe());
         */
    }

    public void registerAll(AdminWeapon... adminWeapons) {
        for (AdminWeapon adminWeapon : adminWeapons) {
            this.register(adminWeapon);
        }
    }

    public void register(AdminWeapon adminWeapon) {
        try {
            this.adminWeapons.put(adminWeapon.getID(), adminWeapon);
            this.plugin.getServer().getPluginManager().registerEvents(adminWeapon, this.plugin);
            this.plugin.getLogger().info("Successfully registered admin weapon: " + adminWeapon.getID());
        } catch (Exception e) {
            this.plugin.getLogger().warning("Failed to register admin weapon: " + adminWeapon.getID());
            System.out.println(e.getMessage());
        }
    }

    public void unregisterAll() {
        this.adminWeapons.clear();
    }

    public void unregister(AdminWeapon adminWeapon) {
        this.adminWeapons.remove(adminWeapon.getID());
    }

    public void reload() {
        this.unregisterAll();
        this.initialize();
    }

    public boolean isAdminWeapon(String name) {
        return (this.getAdminWeaponFromID(name) != null);
    }

    public AdminWeapon getAdminWeaponFromID(String id) {
        Validate.notNull(id);
        Validate.notEmpty(id);
        return this.adminWeapons.get(id.toLowerCase());
    }

    public AdminWeapon getAdminWeaponFromName(String name) {
        Validate.notNull(name);
        Validate.notEmpty(name);
        name = this.getAdminWeaponIDFromName(name);
        return this.adminWeapons.get(name.toLowerCase());
    }

    public String getAdminWeaponIDFromName(String name) {
        return name.replace(" ", "").toLowerCase(Locale.ROOT);
    }

    public Collection<AdminWeapon> getAdminWeapons() {
        return Collections.unmodifiableCollection(this.adminWeapons.values());
    }

}
