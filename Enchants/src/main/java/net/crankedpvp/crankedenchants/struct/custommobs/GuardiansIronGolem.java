package net.crankedpvp.crankedenchants.struct.custommobs;

import net.crankedpvp.crankedenchants.CrankedEnchants;
import net.crankedpvp.crankedenchants.utils.NmsUtils;
import net.crankedpvp.crankedutils.utils.CC;
import net.minecraft.server.v1_8_R3.*;
import org.bukkit.World;
import org.bukkit.craftbukkit.v1_8_R3.CraftWorld;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftPlayer;
import org.bukkit.entity.IronGolem;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityTargetEvent;
import org.bukkit.metadata.FixedMetadataValue;

import java.util.List;

public class GuardiansIronGolem extends EntityIronGolem {

    public GuardiansIronGolem(World world, Player golemOwner, Player target) {
        super(((CraftWorld) world).getHandle());

        List<?> goalB = (List<?>) NmsUtils.getPrivateField("b", PathfinderGoalSelector.class, goalSelector);
        goalB.clear();
        List<?> goalC = (List<?>) NmsUtils.getPrivateField("c", PathfinderGoalSelector.class, goalSelector);
        goalC.clear();
        List<?> targetB = (List<?>) NmsUtils.getPrivateField("b", PathfinderGoalSelector.class, targetSelector);
        targetB.clear();
        List<?> targetC = (List<?>) NmsUtils.getPrivateField("c", PathfinderGoalSelector.class, targetSelector);
        targetC.clear();

        EntityPlayer entityPlayer = ((CraftPlayer) target).getHandle();

        this.setGoalTarget(entityPlayer, EntityTargetEvent.TargetReason.CUSTOM, true);

        this.goalSelector.a(1, new PathfinderGoalMeleeAttack(this, 1.0D, true));
        this.goalSelector.a(2, new PathfinderGoalMoveTowardsTarget(this, 0.9D, 32.0F));
        this.targetSelector.a(2, new PathfinderGoalNearestAttackableTarget<>(this, EntityHuman.class, true));

        this.fireProof = true;
        this.expToDrop = 0;
        this.setCustomName(CC.translate("&3" + golemOwner.getName() + "'s Guardian"));
        this.setCustomNameVisible(true);

        IronGolem ironGolem = (IronGolem) this.getBukkitEntity();
        ironGolem.setMaxHealth(800);
        ironGolem.setHealth(800);
        ironGolem.setMetadata("guardian-target", new FixedMetadataValue(CrankedEnchants.getInstance(), String.valueOf(target.getUniqueId())));
        ironGolem.setMetadata("guardian-owner", new FixedMetadataValue(CrankedEnchants.getInstance(), String.valueOf(golemOwner.getUniqueId())));
    }

    @Override
    protected void dropDeathLoot(boolean flag, int i) {

    }
}
