// =============================================== //
// Recompile disabled. Please run Recaf with a JDK //
// =============================================== //

// Decompiled with: CFR 0.152
// Class Version: 8
package net.crankedpvp.rps.players.wages;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.massivecraft.factions.FPlayer;
import com.massivecraft.factions.FPlayers;
import com.mojang.authlib.GameProfile;
import net.crankedpvp.rps.RPSPlugin;
import net.crankedpvp.rps.players.PlayerData;
import net.crankedpvp.rps.utilities.MessagesX;
import net.crankedpvp.rps.utilities.NBTEditor;
import net.crankedpvp.rps.utilities.Utils;
import net.minecraft.server.v1_8_R3.*;
import org.apache.commons.lang3.StringUtils;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventory;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.text.NumberFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class WageManager {
    private final RPSPlugin core;

    public WageManager(RPSPlugin core) {
        this.core = core;
    }

    public PlayerData getWinner(PlayerData data, PlayerData accept) {
        RPS wager = data.getWageRps();
        RPS accepter = accept.getChooseRps();
        if (data.isRig() && accept.isRig()) {
            return null;
        }
        if (data.isRig()) {
            return data;
        }
        if (accept.isRig()) {
            return accept;
        }
        if (wager == null || accepter == null) {
            return null;
        }
        if (accepter == wager) {
            return null;
        }
        switch (wager) {
            case PAPER: {
                return accepter == RPS.ROCK ? data : accept;
            }
            case ROCK: {
                return accepter == RPS.PAPER ? accept : data;
            }
            case SCISSORS: {
                return accepter == RPS.ROCK ? accept : data;
            }
        }
        return null;
    }

    public List<PlayerData> getTopWagers(boolean wins) {
        Map<String, PlayerData> playerDataMap = this.core.getPlayerDataManager().getPlayerData();
        Map<String, PlayerData> sorted = wins ? this.sortByWins(playerDataMap) : this.sortByLosses(playerDataMap);
        return sorted.entrySet().stream().limit(9L).map(Map.Entry::getValue).collect(Collectors.toCollection(LinkedList::new));
    }

    public static void ensureSkullTextures(Inventory inv, int slot) {
        IInventory iinv = ((CraftInventory) inv).getInventory();
        net.minecraft.server.v1_8_R3.ItemStack item = iinv.getItem(slot);
        NBTTagCompound tag = item.getTag();
        NBTTagCompound skullOwner = (NBTTagCompound)tag.get("SkullOwner");
        if (skullOwner == null) {
            throw new IllegalArgumentException("No SkullOwner NBT tag");
        }
        GameProfile profile = GameProfileSerializer.deserialize(skullOwner);
        if (!profile.getProperties().containsKey("textures")) {
            TileEntitySkull.b(profile, input -> {
                NBTTagCompound owner = new NBTTagCompound();
                GameProfileSerializer.serialize(owner, input);
                tag.set("SkullOwner", owner);
                WageManager.updateSlot(inv, slot, item);
                return false;
            });
        }
    }

    private static void updateSlot(Inventory inventory, int slot, net.minecraft.server.v1_8_R3.ItemStack item) {
        for (HumanEntity viewer : inventory.getViewers()) {
            Player player = (Player) viewer;
            EntityPlayer ep = ((CraftPlayer) player).getHandle();
            ep.a(ep.activeContainer, slot, item);
        }
    }

    public Set<ItemStack> getWagers(boolean operator, Player viewer) {
        LinkedHashSet<ItemStack> skulls = Sets.newLinkedHashSet();
        FileConfiguration options = this.core.getOptions().getFile();
        FPlayer fviewer = FPlayers.getInstance().getByPlayer(viewer);

        Stream<Map.Entry<String, PlayerData>> playerDataStream = this.core.getPlayerDataManager().getPlayerData().entrySet().stream()
                .filter(data -> (data.getValue().getMoney() != -1L));
        this.sortByLongValue(playerDataStream.collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue))).limit(26L).forEachOrdered(wager -> {
            ItemStack item = NBTEditor.setItemTag(new ItemStack(Material.SKULL_ITEM, 1, (short) 3), wager.getKey(), "wager");
            SkullMeta meta = (SkullMeta)item.getItemMeta();
            HashMap<String, String> map = Maps.newHashMap();
            if (operator || viewer.getName().equals(wager.getKey())) {
                map.put("%rps%", StringUtils.capitalize(wager.getValue().getWageRps().name()));
            }
            FPlayer fwager = FPlayers.getInstance().getByOfflinePlayer(wager.getValue().getPlayer());
            double balance = this.core.getVault().getEconomy().getBalance(viewer);
            map.put("%enterable%", Utils.colorize(wager.getKey().equals(viewer.getName()) ? MessagesX.SELF_WAGER.getMessages()[0] : (balance >= (double) wager.getValue().getMoney() ? MessagesX.AFFORDABLE.getMessages()[0] : MessagesX.UNAFFORDABLE.getMessages()[0])));
            map.put("%name%", wager.getKey());
            map.put("%faction%", fwager.getFaction().getTag());
            map.put("%relation_color%", fviewer.getRelationTo(fwager).getColor().toString());
            map.put("%money%", NumberFormat.getNumberInstance(Locale.US).format(wager.getValue().getMoney()));
            map.put("%ratio%", String.valueOf(wager.getValue().getWins() == 0 && wager.getValue().getLosses() == 0 ? 0.0 : wager.getValue().getRatio()));
            map.put("%wins%", String.valueOf(wager.getValue().getWins()));
            map.put("%losses%", String.valueOf(wager.getValue().getLosses()));
            meta.setOwner(wager.getKey());
            meta.setDisplayName(Utils.placeHolder(Utils.colorize(options.getString(operator || viewer.getName().equals(wager.getKey()) ? "Heads.operator.name" : "Heads.normal.name")), map, false));
            meta.setLore(Utils.placeHolder(Utils.colorize(options.getStringList(operator || viewer.getName().equals(wager.getKey()) ? "Heads.operator.lore" : "Heads.normal.lore")), map, false));
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            item.setItemMeta(meta);
            skulls.add(item);
        });
        return skulls;
    }

    public Stream<Map.Entry<String, PlayerData>> sortByLongValue(Map<String, PlayerData> input) {
        return input.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.comparingLong(this::getLongValue).reversed()));
    }

    public Map<String, PlayerData> sortByWins(Map<String, PlayerData> input) {
        return input.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.comparingLong(this::getWinsValue).reversed()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
    }

    private long getWinsValue(PlayerData playerData) {
        return playerData.getWins();
    }

    private long getLossesValue(PlayerData playerData) {
        return playerData.getLosses();
    }

    public Map<String, PlayerData> sortByLosses(Map<String, PlayerData> input) {
        return input.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.comparingLong(this::getLossesValue).reversed()))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (e1, e2) -> e1, LinkedHashMap::new));
    }

    private long getLongValue(PlayerData playerData) {
        String name = playerData.getName();
        return this.core.getRps().getFile().getLong("Bets." + name + ".time");
    }
}
 