package net.crankedpvp.crankedenchants.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import net.crankedpvp.crankedenchants.struct.cache.SoulTrackerCache;
import net.crankedpvp.crankedenchants.struct.cache.enchantscache.*;
import net.crankedpvp.crankedutils.utils.cache.CacheManager;
import org.bukkit.entity.Player;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CacheUtils {

    public static boolean hasLockdownCache(Player player) {
        return CacheManager.getInstance().getCachedPlayer(player).getCache("lockdown") != null;
    }

    public static void removeLockdownCache(Player player) {
        CacheManager.getInstance().getCachedPlayer(player).removeCache("lockdown");
    }

    public static LockdownCache getLockdownCache(Player player) {
        LockdownCache cache = (LockdownCache) CacheManager.getInstance().getCachedPlayer(player).getCache("lockdown");

        if (cache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new LockdownCache());

        return (LockdownCache) CacheManager.getInstance().getCachedPlayer(player).getCache("lockdown");
    }

    public static SpectralCache getSpectralCache(Player player) {
        SpectralCache cache = (SpectralCache) CacheManager.getInstance().getCachedPlayer(player).getCache("spectral");

        if (cache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new SpectralCache());

        return (SpectralCache) CacheManager.getInstance().getCachedPlayer(player).getCache("spectral");
    }

    public static CursedMarkCache getCursedMarkCache(Player player) {
        CursedMarkCache cache = (CursedMarkCache) CacheManager.getInstance().getCachedPlayer(player).getCache("cursed_mark");

        if (cache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new CursedMarkCache());

        return (CursedMarkCache) CacheManager.getInstance().getCachedPlayer(player).getCache("cursed_mark");
    }

    public static SoulTrapCache getSoulTrapCache(Player player) {
        SoulTrapCache soulTrap = (SoulTrapCache) CacheManager.getInstance().getCachedPlayer(player).getCache("soul_trap");

        if (soulTrap == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new SoulTrapCache());

        return (SoulTrapCache) CacheManager.getInstance().getCachedPlayer(player).getCache("soul_trap");
    }

    public static BleedStacksCache getBleedStackCache(Player player) {
        BleedStacksCache bleedStacksCache = (BleedStacksCache) CacheManager.getInstance().getCachedPlayer(player).getCache("bleed_stacks");

        if (bleedStacksCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new BleedStacksCache());

        return (BleedStacksCache) CacheManager.getInstance().getCachedPlayer(player).getCache("bleed_stacks");
    }

    public static RageStacksCache getRageStackCache(Player player) {
        RageStacksCache rageStacksCache = (RageStacksCache) CacheManager.getInstance().getCachedPlayer(player).getCache("rage_stacks");

        if (rageStacksCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new RageStacksCache());

        return (RageStacksCache) CacheManager.getInstance().getCachedPlayer(player).getCache("rage_stacks");
    }

    public static DiminishCache getDiminishLastAttackCache(Player player) {
        DiminishCache bleedStacksCache = (DiminishCache) CacheManager.getInstance().getCachedPlayer(player).getCache("diminish_last_damage");

        if (bleedStacksCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new DiminishCache());

        return (DiminishCache) CacheManager.getInstance().getCachedPlayer(player).getCache("diminish_last_damage");
    }

    public static SilenceCache getSilenceCache(Player player) {
        SilenceCache silenceCache = (SilenceCache) CacheManager.getInstance().getCachedPlayer(player).getCache("silence_effect");

        if (silenceCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new SilenceCache());

        return (SilenceCache) CacheManager.getInstance().getCachedPlayer(player).getCache("silence_effect");
    }

    public static DominateCache getDominateCache(Player player) {
        DominateCache dominateCache = (DominateCache) CacheManager.getInstance().getCachedPlayer(player).getCache("dominate_proc_time");

        if (dominateCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new DominateCache());

        return (DominateCache) CacheManager.getInstance().getCachedPlayer(player).getCache("dominate_proc_time");
    }

    public static TeleblockCache getTeleblockCache(Player player) {
        TeleblockCache teleblockCache = (TeleblockCache) CacheManager.getInstance().getCachedPlayer(player).getCache("teleblock");

        if (teleblockCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new TeleblockCache());

        return (TeleblockCache) CacheManager.getInstance().getCachedPlayer(player).getCache("teleblock");
    }

    public static NaturesWrathCache getNaturesWrathCache(Player player) {
        NaturesWrathCache naturesWrathCache = (NaturesWrathCache) CacheManager.getInstance().getCachedPlayer(player).getCache("natures-wrath");

        if (naturesWrathCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new NaturesWrathCache());

        return (NaturesWrathCache) CacheManager.getInstance().getCachedPlayer(player).getCache("natures-wrath");
    }

    public static AbyssCache getAbyssCache(Player player) {
        AbyssCache abyssCache = (AbyssCache) CacheManager.getInstance().getCachedPlayer(player).getCache("abyss");

        if (abyssCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new AbyssCache());

        return (AbyssCache) CacheManager.getInstance().getCachedPlayer(player).getCache("abyss");
    }

    public static DivineCache getDivineCache(Player player) {
        DivineCache divineCache = (DivineCache) CacheManager.getInstance().getCachedPlayer(player).getCache("divine_proc_time");

        if (divineCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new DivineCache());

        return (DivineCache) CacheManager.getInstance().getCachedPlayer(player).getCache("divine_proc_time");
    }

    public static EqualizerCache getEqualizerCache(Player player) {
        EqualizerCache equalizerCache = (EqualizerCache) CacheManager.getInstance().getCachedPlayer(player).getCache("equalizer");

        if (equalizerCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new EqualizerCache());

        return (EqualizerCache) CacheManager.getInstance().getCachedPlayer(player).getCache("equalizer");
    }

    public static AegisCache getAegisCache(Player player) {
        AegisCache aegisCache = (AegisCache) CacheManager.getInstance().getCachedPlayer(player).getCache("aegis");

        if (aegisCache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new AegisCache());

        return (AegisCache) CacheManager.getInstance().getCachedPlayer(player).getCache("aegis");
    }

    public static SoulTrackerCache getSoulTrackerCache(Player player) {
        SoulTrackerCache cache = (SoulTrackerCache) CacheManager.getInstance().getCachedPlayer(player).getCache("soul-tracker");

        if (cache == null) CacheManager.getInstance().getCachedPlayer(player).registerCache(new SoulTrackerCache());

        return (SoulTrackerCache) CacheManager.getInstance().getCachedPlayer(player).getCache("soul-tracker");
    }
}
