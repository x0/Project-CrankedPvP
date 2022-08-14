package net.crankedpvp.gambling.tower.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum DifficultyType {
    EASY(new double[] { 1D, 1.5D, 2.1D, 2.75D, 3.5D, 4.2D, 5D}),
    MEDIUM(new double[] { 1D, 1.85D, 2.43D, 3.23D, 3.92D, 4.64D, 5.39D}),
    HARD(new double[] { 1D, 2.8D, 5.5D, 9.3D, 14.6D, 20.5D, 28.7D}),
    ;

    private final double[] multiplier;
}
