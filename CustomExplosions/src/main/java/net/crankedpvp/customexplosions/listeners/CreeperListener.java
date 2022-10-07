package net.crankedpvp.customexplosions.listeners;

import lombok.SneakyThrows;
import net.crankedpvp.crankedutils.utils.WorldGuardUtils;
import net.crankedpvp.customexplosions.struct.CreeperTypes;
import net.minecraft.server.v1_8_R3.EntityLiving;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftCreeper;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftEntity;
import org.bukkit.entity.Creeper;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.entity.EntityExplodeEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;

import java.io.File;
import java.util.*;

public class CreeperListener implements Listener {
    private final List<Material> nonSolidBlocks;
    public static final Map<UUID, CreeperTypes> creepers = new HashMap<>();

    public CreeperListener() {
        this.nonSolidBlocks = new ArrayList<>(Arrays.asList(Material.AIR, Material.CHEST, Material.OBSIDIAN));
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onPlayerUseCreeperEgg(PlayerInteractEvent e) {
        CreeperTypes ct;
        if (e.isCancelled() && e.useItemInHand() != Event.Result.ALLOW) {
            return;
        }
        if (e.hasItem() && (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK) && (ct = this.getCCType(e.getItem())) != null) {
            this.processCustomCreeperPlaced(e, ct);
        }
    }

    public void processCustomCreeperPlaced(PlayerInteractEvent e, CreeperTypes ct) {
        if (e.hasItem() && (e.getAction() == Action.RIGHT_CLICK_AIR || e.getAction() == Action.RIGHT_CLICK_BLOCK)) {
            Location spawnLoc;
            Block b;
            e.setCancelled(true);
            Player p = e.getPlayer();
            try {
                Material m2;
                try {
                    b = e.getClickedBlock().getY() < 254 ? p.getTargetBlock((HashSet<Byte>) null, 4) : e.getClickedBlock();
                } catch (Exception err) {
                    b = e.getClickedBlock();
                }
                if (e.getClickedBlock().getY() >= 254 && e.getBlockFace() != BlockFace.UP) {
                    return;
                }
                if (!WorldGuardUtils.canPvPInRegion(b.getLocation())) {
                    return;
                }

                spawnLoc = b.getLocation().getY() >= 255.0 ? b.getLocation() : b.getLocation().add(0.0, 1.0, 0.0);
                ItemStack egg = e.getItem();
                if (egg.getAmount() > 1) {
                    egg.setAmount(egg.getAmount() - 1);
                    p.setItemInHand(egg);
                } else {
                    p.setItemInHand(null);
                }
                spawnLoc.add(0.5, 0.0, 0.5);
            } catch (Exception err) {
                err.printStackTrace();
                return;
            }
            Bukkit.getLogger().info("[CosmicCustomCreeper] (" + ct.name() + ") spawnLocation: " + spawnLoc);
            Creeper c = (Creeper) b.getWorld().spawnEntity(spawnLoc, EntityType.CREEPER);

            c.setCustomName(ct.getMobName());
            c.setCustomNameVisible(true);

            creepers.put(c.getUniqueId(), ct);
        }
    }




    @EventHandler(priority = EventPriority.LOW, ignoreCancelled = true)
    public void onCustomCreeperExplode(EntityExplodeEvent e) {
        if (e.getEntity() == null || !creepers.containsKey(e.getEntity().getUniqueId())) {
            return;
        }
        Creeper c = (Creeper) e.getEntity();
        if (creepers.containsKey(c.getUniqueId())) {
            CreeperTypes egg_type = creepers.get(c.getUniqueId());
            Bukkit.getLogger().info("[CosmicCustomCreepers] EntityExplodeEvent for CustomCreeperEgg: " + egg_type.name() + " entity: " + c);

            switch (egg_type) {
                case HUGE:
                    Location loc = c.getLocation();
                    this.spawnFastExplosion(loc.clone().add(0.0, 3.0, 0.0));
                    this.spawnFastExplosion(loc.clone().add(0.0, -3.0, 0.0));
                    if (new Random().nextBoolean()) {
                        this.spawnFastExplosion(loc.clone().add(3.0, 0.0, 0.0));
                        this.spawnFastExplosion(loc.clone().add(0.0, 0.0, 3.0));
                    } else {
                        this.spawnFastExplosion(loc.clone().add(-3.0, 0.0, 0.0));
                        this.spawnFastExplosion(loc.clone().add(0.0, 0.0, -3.0));
                    }
                    break;
                case LUCKY:
                    //This is handled in the spawners plugin (SpawnerBreakListener)
                    break;
                case RAID:
                    //This is handled in the spawners plugin (SpawnerBreakListener)
                    break;
                default:
                    Bukkit.getLogger().info("[CosmicCustomCreeper] No Creeper type found!");

            }


        }
    }

    private void spawnFastExplosion(Location l) {
        if (this.nonSolidBlocks.contains(l.getBlock().getType()) || l.getBlock().isLiquid()) {
            return;
        }
        CraftCreeper creeper = l.getWorld().spawn(l, CraftCreeper.class);
        net.minecraft.server.v1_8_R3.Entity nms = ((CraftEntity) creeper).getHandle();
        NBTTagCompound nbt = new NBTTagCompound();
        nms.c(nbt);
        nbt.setInt("Fuse", 0);
        EntityLiving living = (EntityLiving) nms;
        living.a(nbt);
    }

    private CreeperTypes getCCType(ItemStack creeper_egg) {
        if (!(creeper_egg != null && creeper_egg.hasItemMeta() && creeper_egg.getItemMeta().hasDisplayName() && creeper_egg.getItemMeta().hasLore())) {
            return null;
        }
        CreeperTypes tnt_type = null;
        String name = creeper_egg.getItemMeta().getDisplayName();
        for (CreeperTypes tt : CreeperTypes.values()) {
            if (!name.equals(tt.getItemName())) continue;
            tnt_type = tt;
            break;
        }
        return tnt_type;
    }
}

