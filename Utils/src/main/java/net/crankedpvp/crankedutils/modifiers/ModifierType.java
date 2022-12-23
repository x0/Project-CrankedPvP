package net.crankedpvp.crankedutils.modifiers;

import lombok.Getter;

public enum ModifierType {

    ATTACK_DAMAGE("generic.attackDamage"),
    ;

    @Getter
    private String modifier;

    ModifierType(String modifier) {
        this.modifier = modifier;
    }

}
