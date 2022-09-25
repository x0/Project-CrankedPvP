package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.bosses.abilities.*;

@AllArgsConstructor
public enum BossAbilities {

    LIGHTNING_STRIKE(new LightningStrike()),
    BROOD_MOTHER_BLIND(new BroodMotherBlind()),
    BROOD_MOTHER_WEB(new BroodMotherWeb()),
    BROOD_MOTHER_MINION(new BroodMotherMinion()),
    TREASURE_GOBLIN_LOOT(new TreasureGoblinLootDrop()),
    GAUNTLET_TRAP(new GauntletTrap()),
    DAMAGE_TICK(new DamageTick()),
    HEAL(new Heal()),
    KNOCKBACK(new Knockback()),
    PULL(new Pull()),
    ;

    @Getter
    private final BossAbility abilityInstance;

}
