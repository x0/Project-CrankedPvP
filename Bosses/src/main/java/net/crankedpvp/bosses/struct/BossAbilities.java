package net.crankedpvp.bosses.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.crankedpvp.bosses.abilities.LightningStrike;

@AllArgsConstructor
public enum BossAbilities {

    LIGHTNING_STRIKE(new LightningStrike())
    ;

    @Getter
    private final BossAbility abilityInstance;

}
