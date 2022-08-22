package net.crankedpvp.bosses.struct;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BossAttributes {

    @Builder.Default
    private boolean immuneToFireDamage = true;
    @Builder.Default
    private boolean immuneToFallDamage = true;
    @Builder.Default
    private boolean immuneToMagicDamage = true;
    @Builder.Default
    private boolean immuneToProjectileDamage = true;
}
