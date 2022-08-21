package net.crankedpvp.bosses.struct;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class BossAttributes {

    private boolean immuneToFireDamage = true;
    private boolean immuneToFallDamage = true;
    private boolean immuneToMagicDamage = true;
    private boolean immuneToProjectileDamage = true;
}
