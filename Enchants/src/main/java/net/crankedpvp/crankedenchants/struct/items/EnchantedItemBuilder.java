package net.crankedpvp.crankedenchants.struct.items;

import net.crankedpvp.crankedenchants.struct.EnchantRegister;
import net.crankedpvp.crankedenchants.struct.enchantstruct.Enchantment;
import net.crankedpvp.crankedenchants.struct.enchantstruct.interfaces.HeroicEnchantment;
import net.crankedpvp.crankedenchants.struct.enums.EnchantTier;
import net.crankedpvp.crankedenchants.struct.NbtTags;
import net.crankedpvp.crankedutils.utils.CC;
import net.crankedpvp.crankedutils.utils.MiscUtils;
import net.crankedpvp.crankedutils.utils.RomanNumeral;
import de.tr7zw.nbtapi.NBTCompound;
import de.tr7zw.nbtapi.NBTItem;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.*;
import java.util.stream.Collectors;

public class EnchantedItemBuilder {

    private transient final NBTItem nbtItem;
    private transient final NBTCompound enchantsCompound;

    public EnchantedItemBuilder(ItemStack itemStack) {
        this(new NBTItem(itemStack));
    }

    public EnchantedItemBuilder(NBTItem itemStack) {
        this.nbtItem = itemStack;
        this.enchantsCompound = this.getOrCreateEnchantsCompound();
        if (!this.nbtItem.hasKey(NbtTags.SLOTS_AMOUNT_STRING))
            this.nbtItem.setInteger(NbtTags.SLOTS_AMOUNT_STRING, 9);
        if (!this.nbtItem.hasKey(NbtTags.PROTECTED_STRING))
            this.nbtItem.setBoolean(NbtTags.PROTECTED_STRING, false);
    }

    private NBTCompound getOrCreateEnchantsCompound() {
        NBTCompound enchantsCompound = this.nbtItem.getCompound(NbtTags.ENCHANTS_TAG);
        if (enchantsCompound == null) enchantsCompound = this.nbtItem.addCompound(NbtTags.ENCHANTS_TAG);
        return enchantsCompound;
    }

    public HashMap<Enchantment, Integer> getEnchantments() {
        HashMap<Enchantment, Integer> enchants = new HashMap<>();

        this.enchantsCompound.getKeys().forEach(key -> {
            int level = this.enchantsCompound.getInteger(key);
            Enchantment enchantment = EnchantRegister.getInstance().getEnchantmentFromID(key);
            if (enchantment == null) return;
            enchants.put(enchantment, level);
        });

        return enchants;
    }

    public HashMap<String, Integer> getEnchantmentsAsString() {
        HashMap<String, Integer> enchants = new HashMap<>();

        this.enchantsCompound.getKeys().forEach(key -> {
            int level = this.enchantsCompound.getInteger(key);
            enchants.put(key, level);
        });

        return enchants;
    }

    public boolean hasEnchantment(Enchantment enchantment) {
        return this.getEnchantments().containsKey(enchantment);
    }

    public boolean hasEnchantment(String enchantment) {
        return this.getEnchantmentsAsString().containsKey(enchantment);
    }

    public boolean hasEnchantments() {
        return this.getEnchantments().size() > 0;
    }

    // returns 0 if not applies
    public int getEnchantmentLevel(Enchantment enchantment) {
        if (!this.hasEnchantment(enchantment)) return 0;
        return this.enchantsCompound.getInteger(enchantment.getID());
    }

    public int getEnchantmentLevel(String enchantment) {
        if (!this.hasEnchantment(enchantment)) return 0;
        return this.enchantsCompound.getInteger(enchantment);
    }

    public int getAmountOfEnchantments() {
        return this.getEnchantments().keySet().size();
    }

    public boolean hasSoulTrackerAlreadyApplied() {
        return this.nbtItem.hasKey("soul-tracker");
    }

    public EnchantTier getSoulTrackerTier() {
        return EnchantTier.valueOf(this.nbtItem.getString("soul-tracker-tier"));
    }

    public int getHarvestedSouls() {
        return MiscUtils.defaultIfNull(this.nbtItem.getInteger("soul-tracker"), 0);
    }

    public void incrementHarvestedSouls() {
        this.nbtItem.setInteger("soul-tracker", this.getHarvestedSouls() + 1);
    }

    public void setHarvestedSouls(int amount) {
        this.nbtItem.setInteger("soul-tracker", amount);
    }

    public void removeHarvestedSouls(int amount) {
        this.nbtItem.setInteger("soul-tracker", Math.max(this.getHarvestedSouls() - amount, 0));
    }

    public void resetHarvestedSouls() {
        this.nbtItem.setInteger("soul-tracker", 0);
    }

    public EnchantedItemBuilder applySoulTracker(SoulTrackerBuilder soulTrackerBuilder) {
        this.nbtItem.setInteger("soul-tracker", 0);
        this.nbtItem.setString("soul-tracker-tier", soulTrackerBuilder.getEnchantTier().name());
        this.addSoulsHarvestedToLore();
        return this;
    }

    public EnchantedItemBuilder addEnchantment(Enchantment enchantment, int level) {
        if (enchantment instanceof HeroicEnchantment) {
            HeroicEnchantment heroicEnchantment = ((HeroicEnchantment) enchantment);
            String baseEnchantment = heroicEnchantment.getBaseEnchantment();
            if (this.getEnchantmentsAsString().containsKey(baseEnchantment)) {
                this.removeEnchantment(baseEnchantment);
            }
        }

        this.enchantsCompound.setInteger(enchantment.getID(), level);
        ItemStack item = this.nbtItem.getItem();
        ItemMeta itemMeta = item.getItemMeta();
        List<String> lore = itemMeta.getLore();
        if (lore == null) lore = new ArrayList<>();

        lore.add(this.getEnchantments().keySet().size() - 1, enchantment.getTier().getColor() + enchantment.getName() + " " + RomanNumeral.convertToRoman(level));

        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
        return this;
    }

    public EnchantedItemBuilder addEnchantments(Map<Enchantment, Integer> enchantments) {
        enchantments.forEach((this::addEnchantment));
        return this;
    }

    public Enchantment selectRandomEnchantment() {
        Random random = new Random();
        int number = random.nextInt(this.getEnchantments().size());
        Enchantment[] enchantments = this.getEnchantments().keySet().toArray(new Enchantment[0]);
        return enchantments[number];
    }

    public Enchantment selectRandomEnchantment(EnchantTier excludedTier) {
        Random random = new Random();
        Set<Enchantment> enchantmentsToBeFiltered = this.getEnchantments().keySet();
        enchantmentsToBeFiltered = enchantmentsToBeFiltered.stream().filter(enchantment -> enchantment.getTier() != excludedTier).collect(Collectors.toSet());
        int number = random.nextInt(enchantmentsToBeFiltered.size());
        Enchantment[] enchantments = enchantmentsToBeFiltered.toArray(new Enchantment[0]);
        return enchantments[number];
    }

    public EnchantedItemBuilder removeEnchantment(Enchantment enchantment) {
        this.enchantsCompound.removeKey(enchantment.getID());
        ItemStack item = this.nbtItem.getItem();
        ItemMeta itemMeta = item.getItemMeta();
        List<String> lore = itemMeta.getLore();
        if (lore == null) return this;

        for (int i = 0; i < this.getEnchantments().size() + 1; i++) {
            if (lore.get(i).contains(enchantment.getName())) {
                lore.remove(i);
                break;
            }
        }


        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
        return this;
    }

    public void removeEnchantment(String enchantmentID) {
        this.enchantsCompound.removeKey(enchantmentID);
        Enchantment enchantment = EnchantRegister.getInstance().getEnchantmentFromID(enchantmentID);
        ItemStack item = this.nbtItem.getItem();
        ItemMeta itemMeta = item.getItemMeta();
        List<String> lore = itemMeta.getLore();
        if (lore == null) return;

        for (int i = 0; i < this.getEnchantments().size() + 1; i++) {
            if (lore.get(i).contains(enchantment.getName())) {
                lore.remove(i);
                break;
            }
        }


        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
    }

    public int getSlots() {
        return MiscUtils.defaultIfNull(this.nbtItem.getInteger(NbtTags.SLOTS_AMOUNT_STRING), 9);
    }

    public void setSlots(int slots) {
        this.nbtItem.setInteger(NbtTags.SLOTS_AMOUNT_STRING, slots);
    }

    public boolean isProtected() {
        return this.nbtItem.getBoolean(NbtTags.PROTECTED_STRING);
    }

    public void setProtected(boolean status) {
        this.nbtItem.setBoolean(NbtTags.PROTECTED_STRING, status);

        if (status) {
            this.addProtectedToLore();
            return;
        }

        this.removeProtectedFromLore();
    }

    private void addProtectedToLore() {
        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();
        List<String> lore = this.getLore();
        String protectedLoreLine = CC.translate("&f&lPROTECTED");

        if (lore.contains(protectedLoreLine)) return;

        lore.add(protectedLoreLine);

        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
    }

    private void removeProtectedFromLore() {
        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();

        String protectedLoreLine = CC.translate("&f&lPROTECTED");

        List<String> lore = this.getLore()
                .stream()
                .filter(str -> !str.equals(protectedLoreLine))
                .collect(Collectors.toList());

        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
    }

    public EnchantedItemBuilder sortEnchantLore() {
        if (this.getLore().isEmpty()) return this;

        List<String> sortedEnchantsLore = this.getEnchantments()
                .keySet()
                .stream()
                .sorted(Comparator.comparingInt(Enchantment::getEnchantTierWeight))
                .map(enchantment -> enchantment.getTier().getColor() + enchantment.getName() + " " + RomanNumeral.convertToRoman(this.getEnchantmentLevel(enchantment)))
                .collect(Collectors.toList());

        List<String> newLore = this.getLore();

        for (int i = 0; i < this.getAmountOfEnchantments(); i++) {
            newLore.set(i, sortedEnchantsLore.get(i));
        }

        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();
        itemMeta.setLore(newLore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
        return this;
    }

    private void addSoulsHarvestedToLore() {
        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();

        String soulHarvesterLoreLine = CC.translate("&6&lSouls Harvested: ");

        List<String> lore = this.getLore()
                .stream()
                .filter(str -> !str.startsWith(soulHarvesterLoreLine))
                .collect(Collectors.toList());

        lore.add(soulHarvesterLoreLine + this.getHarvestedSouls());

        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
    }

    public void updateSoulsHarvested() {
        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();

        String soulHarvesterLoreLine = CC.translate("&6&lSouls Harvested: ");

        List<String> lore = this.getLore();
        lore.replaceAll(str -> str.startsWith(soulHarvesterLoreLine) ? soulHarvesterLoreLine + this.getHarvestedSouls() : str);

        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
    }

    public void updateSlotsLore(int newSlotsAmount) {
        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();

        List<String> lore = this.getLore()
                .stream()
                .filter(str -> !str.startsWith(CC.translate("&a&l" + this.getSlots() + " Enchantment Slots &7(Orb [&a+")))
                .collect(Collectors.toList());

        lore.add(CC.translate("&a&l" + newSlotsAmount + " Enchantment Slots &7(Orb [&a+" + (newSlotsAmount - 9) + "&7])"));

        itemMeta.setLore(lore);
        this.nbtItem.getItem().setItemMeta(itemMeta);
    }

    public EnchantedItemBuilder addEnchantAmountToName() {
        ItemStack itemStack = this.nbtItem.getItem();
        ItemMeta itemMeta = itemStack.getItemMeta();
        String itemName = itemMeta.getDisplayName();

        if (itemName != null && itemName.contains(CC.translate("&d&l[&b&l&n"))) {
            itemName = itemName.substring(0, itemName.lastIndexOf(" "));
        }

        String name = MiscUtils.defaultIfNull(itemName, CC.translate("&b" + MiscUtils.toNiceString(itemStack.getType().name())));

        itemMeta.setDisplayName(CC.translate(name + " &d&l[&b&l&n" + this.getAmountOfEnchantments() + "&d&l]"));
        this.nbtItem.getItem().setItemMeta(itemMeta);
        return this;
    }

    public List<String> getLore() {
        return MiscUtils.defaultIfNull(this.nbtItem.getItem().getItemMeta().getLore(), new ArrayList<>());
    }

    public ItemStack build() {
        return this.nbtItem.getItem();
    }
}
