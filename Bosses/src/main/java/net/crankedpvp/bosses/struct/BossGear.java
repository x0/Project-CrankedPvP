package net.crankedpvp.bosses.struct;

import lombok.Builder;
import net.crankedpvp.crankedutils.utils.items.ItemBuilder;
import org.bukkit.entity.LivingEntity;

@Builder
public class BossGear {

    private ItemBuilder helmet;
    private ItemBuilder chestplate;
    private ItemBuilder leggings;
    private ItemBuilder boots;
    private ItemBuilder weapon;

    public void applyArmorToBoss(LivingEntity entity) {
        this.setHelmet(this.helmet, entity);
        this.setChestplate(this.chestplate, entity);
        this.setLeggings(this.leggings, entity);
        this.setBoots(this.boots, entity);
        this.setWeapon(this.weapon, entity);
    }

    private void setWeapon(ItemBuilder weapon, LivingEntity entity) {
        if (weapon == null) return;
        entity.getEquipment().setItemInHand(weapon.setUnbreakable(true).build());
        entity.getEquipment().setItemInHandDropChance(0.0f);
    }

    private void setHelmet(ItemBuilder helmet, LivingEntity entity) {
        if (helmet == null) return;
        entity.getEquipment().setHelmet(helmet.setUnbreakable(true).build());
        entity.getEquipment().setHelmetDropChance(0.0f);
    }

    private void setChestplate(ItemBuilder chest, LivingEntity entity) {
        if (chest == null) return;
        entity.getEquipment().setChestplate(chest.setUnbreakable(true).build());
        entity.getEquipment().setChestplateDropChance(0.0f);
    }

    private void setLeggings(ItemBuilder legs, LivingEntity entity) {
        if (legs == null) return;
        entity.getEquipment().setLeggings(legs.setUnbreakable(true).build());
        entity.getEquipment().setLeggingsDropChance(0.0f);
    }

    private void setBoots(ItemBuilder boots, LivingEntity entity) {
        if (boots == null) return;
        entity.getEquipment().setBoots(boots.setUnbreakable(true).build());
        entity.getEquipment().setBootsDropChance(0.0f);
    }
}
