package net.crankedpvp.bosses.struct;

import lombok.Builder;
import lombok.Getter;
import org.bukkit.Effect;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

import java.util.Collections;
import java.util.List;

@Getter
@Builder
public class BossPhaseInfo {

    @Builder.Default
    private List<PotionEffect> potionEffects = Collections.emptyList();
    @Builder.Default
    private List<BossAbilities> abilities = Collections.emptyList();
    @Builder.Default
    private double outgoingDamageIncrease = 0;
    @Builder.Default
    private double incomingDamageDecrease = 0;
}
