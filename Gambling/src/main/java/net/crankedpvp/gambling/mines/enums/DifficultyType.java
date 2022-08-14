package net.crankedpvp.gambling.mines.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum DifficultyType {
    EASY(15,  new double[] { 1D, 1.08D, 1.2D, 1.45D, 1.88D, 2.11D, 2.73D, 3.32D, 4.02D, 4.56D, 5.24D, 6.3D}),
    MEDIUM(25, new double[] { 1D, 1.85D, 2.43D, 3.23D, 3.92D, 4.64D, 5.39D}),
    HARD(35, new double[] { 1D, 2.7D, 5.4D, 9.2D, 14.6D, 20.5D, 28.7D}),
    ;

    private final int mines;
    private final double[] multiplier;
}
