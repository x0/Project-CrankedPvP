package net.crankedpvp.bosses.struct;

import lombok.Builder;
import lombok.Getter;

import java.util.Collections;
import java.util.List;

@Getter
@Builder
public class BossPhaseInfo {

    @Builder.Default
    private List<BossAbility> abilities = Collections.emptyList();
    @Builder.Default
    private double outgoingDamageIncrease = 0;
    @Builder.Default
    private double incomingDamageDecrease = 0;
}
