package net.crankedpvp.spawners.events;

import net.crankedpvp.crankedutils.utils.EssentialsUtils;
import net.crankedpvp.shop.ShopPlugin;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;

import java.util.EnumMap;
import java.util.Map;
import java.util.Random;

public class StackedMobDeathEvent extends Event implements Cancellable {

    private boolean cancel;
    private final Entity entity;
    private final Entity damager;

    private static final HandlerList handlers;
    private static final Map<EntityType, ItemStack> itemDrops = new EnumMap<>(EntityType.class);
    private static final Map<EntityType, Integer> xpDrops = new EnumMap<>(EntityType.class);
    private static final Map<EntityType, Integer> moneyDrops = new EnumMap<>(EntityType.class);


    static {
        Random random = new Random();
        itemDrops.put(EntityType.VILLAGER, new ItemStack(Material.EMERALD, random.nextInt((3 - 1) + 1) + 1));
        itemDrops.put(EntityType.CREEPER, new ItemStack(Material.TNT, 1));
        itemDrops.put(EntityType.WITCH, new ItemStack(Material.DIAMOND, random.nextInt((3 - 1) + 1) + 1));
        itemDrops.put(EntityType.IRON_GOLEM, new ItemStack(Material.IRON_INGOT, random.nextInt((3 - 1) + 1) + 1));
        itemDrops.put(EntityType.PIG_ZOMBIE, new ItemStack(Material.GOLD_INGOT, 1));
        itemDrops.put(EntityType.SKELETON, new ItemStack(Material.BONE));
        itemDrops.put(EntityType.ZOMBIE, new ItemStack(Material.ROTTEN_FLESH));
        itemDrops.put(EntityType.BLAZE, new ItemStack(Material.BLAZE_ROD, 1));
    }

    static {
        Random random = new Random();
        xpDrops.put(EntityType.VILLAGER, random.nextInt((50 - 1) + 1) + 35);
        xpDrops.put(EntityType.CREEPER, random.nextInt((25 - 1) + 1) + 15);
        xpDrops.put(EntityType.WITCH, random.nextInt((50 - 1) + 1) + 35);
        xpDrops.put(EntityType.IRON_GOLEM, random.nextInt((40 - 1) + 1) + 25);
        xpDrops.put(EntityType.PIG_ZOMBIE, random.nextInt((40 - 1) + 1) + 20);
        xpDrops.put(EntityType.SKELETON, random.nextInt((35 - 1) + 1) + 20);
        xpDrops.put(EntityType.ZOMBIE, random.nextInt((35 - 1) + 1) + 20);
        xpDrops.put(EntityType.BLAZE, random.nextInt((50 - 1) + 1) + 35);
    }



    public StackedMobDeathEvent(Entity entity, Entity damager) {
        this.entity = entity;
        this.damager = damager;
    }

    public static HandlerList getHandlerList() {
        return StackedMobDeathEvent.handlers;
    }

    public ItemStack getItemDrops(EntityType entityType) {
        return itemDrops.get(entityType);
    }

    public double getExp(EntityType entityType) {
        return xpDrops.get(entityType);
    }

    public double getMoney(EntityType entityType) {
        return ShopPlugin.getShopHandler().getSellPrice(getItemDrops(entityType));
    }

    public Entity getDamager() {
        return damager;
    }

    @Override
    public final HandlerList getHandlers() {
        return StackedMobDeathEvent.handlers;
    }


    @Override
    public final void setCancelled(final boolean cancel) {
        this.cancel = cancel;
    }

    @Override
    public final boolean isCancelled() {
        return this.cancel;
    }

    static {
        handlers = new HandlerList();
    }


    public Entity getEntity() {
        return entity;
    }
}
