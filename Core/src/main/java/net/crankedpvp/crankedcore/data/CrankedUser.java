package net.crankedpvp.crankedcore.data;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedcore.struct.gifts.Gift;
import net.crankedpvp.crankedcore.struct.kits.Kit;
import net.crankedpvp.storageutils.utils.KeyToSave;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.*;
import java.util.concurrent.TimeUnit;

@Getter
@Setter
public class CrankedUser implements KeyToSave {

    private ChatColor chatColor;
    private boolean isLootTableMessageEnabled;
    private boolean factionLandTitleEnabled;
    private boolean killTitleEnabled;
    private boolean isCombatTagTimerEnabled;
    private boolean ciConfirmEnabled;
    private boolean bossDeathMessagesEnabled;
    private HashMap<String, Long> kitCooldownMap;
    private List<Gift> gifts;
    private UUID uuid;


    public CrankedUser(UUID uuid) {
        this.chatColor = ChatColor.WHITE;
        this.isCombatTagTimerEnabled = true;
        this.killTitleEnabled = true;
        this.kitCooldownMap = new HashMap<>();
        this.gifts = new ArrayList<>();
        this.uuid = uuid;
    }

    public boolean alreadyHasOver5GiftsFromPlayer(Player sender) {
        if (gifts == null) {
            gifts = new ArrayList<>();
        }
        int giftsAmount = 0;
        for (Gift gift : gifts) {
            if (gift.getSender() == sender.getUniqueId()) {
                giftsAmount++;
            }
        }
        return giftsAmount >= 5;
    }

    public void addGift(Player sender, ItemStack itemStack, String[] message) {
        this.getGifts().add(new Gift(sender, itemStack, Arrays.stream(message).reduce("", (firstString, secondString) -> firstString + " " + secondString)));
    }

    public long getLastKitUsage(Kit kit) {
        Long value = this.kitCooldownMap.get(kit.getKey());
        return value == null ? 0L : value;
    }

    public boolean hasCooldownOnKit(Kit kit) {
        long claimedTime = getLastKitUsage(kit);
        long currentTime = System.currentTimeMillis();
        long difference = currentTime - claimedTime;
        long cooldown = kit.getCooldown();
        return difference < cooldown;
    }

    public void newCooldownOnKit(Kit kit) {
        this.kitCooldownMap.put(kit.getKey(), System.currentTimeMillis());
    }

    public long getSecondsTillKitAvailable(Kit kit) {
        long claimedTimeStamp = getLastKitUsage(kit);
        long currentTimeStamp = System.currentTimeMillis();
        long difference = currentTimeStamp - claimedTimeStamp;
        long cooldown = kit.getCooldown();
        return difference >= cooldown ? 0L :
                TimeUnit.MILLISECONDS.toSeconds(cooldown-difference);
    }


    @Override
    public String getKey() {
        return uuid.toString();
    }

    @Override
    public void setKey(String s) {
        this.uuid = UUID.fromString(s);
    }

    public Player getPlayer() {
        return Bukkit.getPlayer(uuid);
    }

    public List<Gift> getGifts() {
        if (gifts == null)
            this.gifts = new ArrayList<>();

        return this.gifts;
    }

}
