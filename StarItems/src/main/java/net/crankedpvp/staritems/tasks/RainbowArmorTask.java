package net.crankedpvp.staritems.tasks;

import org.bukkit.Color;
import org.bukkit.scheduler.BukkitRunnable;

public class RainbowArmorTask extends BukkitRunnable {
    public static Color currentColor;
    public static short currentStainedGlassPaneShort;
    public static int r;
    public static int g;
    public static int b = 20;
    public static int time = 59;

    @Override
    public void run() {
        switch (RainbowArmorTask.time) {
            case 59:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)14;
                RainbowArmorTask.time--;
                break;
            case 58:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 68;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)14;
                RainbowArmorTask.time--;
                break;
            case 57:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 73;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)14;
                RainbowArmorTask.time--;
                break;
            case 56:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 85;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)14;
                RainbowArmorTask.time--;
                break;
            case 55:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 100;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)14;
                RainbowArmorTask.time--;
                break;
            case 54:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 111;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)1;
                RainbowArmorTask.time--;
                break;
            case 53:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 138;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)1;
                RainbowArmorTask.time--;
                break;
            case 52:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 156;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)1;
                RainbowArmorTask.time--;
                break;
            case 51:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 171;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)1;
                RainbowArmorTask.time--;
                break;


            case 50:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 210;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)4;
                RainbowArmorTask.time--;
                break;
            case 49:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 245;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)4;
                RainbowArmorTask.time--;
                break;
            case 48:
                RainbowArmorTask.r = 208;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)4;
                RainbowArmorTask.time--;
                break;




            case 47:
                RainbowArmorTask.r = 188;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 46:
                RainbowArmorTask.r = 128;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 45:
                RainbowArmorTask.r = 43;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 0;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 44:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 9;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 43:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 51;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 42:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 111;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 41:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 162;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)5;
                RainbowArmorTask.time--;
                break;
            case 40:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 255;
                RainbowArmorTask.b = 230;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)3;
                RainbowArmorTask.time--;
                break;
            case 39:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 239;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)3;
                RainbowArmorTask.time--;
                break;
            case 38:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 196;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)3;
                RainbowArmorTask.time--;
                break;
            case 37:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 173;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)9;
                RainbowArmorTask.time--;
                break;
            case 36:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 162;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)9;
                RainbowArmorTask.time--;
                break;
            case 35:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 137;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)9;
                RainbowArmorTask.time--;
                break;
            case 34:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 100;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)9;
                RainbowArmorTask.time--;
                break;
            case 33:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 77;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)9;
                RainbowArmorTask.time--;
                break;
            case 32:
                RainbowArmorTask.r = 0;
                RainbowArmorTask.g = 34;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)11;
                RainbowArmorTask.time--;
                break;
            case 31:
                RainbowArmorTask.r = 17;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)11;
                RainbowArmorTask.time--;
                break;
            case 30:
                RainbowArmorTask.r = 37;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)11;
                RainbowArmorTask.time--;
                break;
            case 29:
                RainbowArmorTask.r = 68;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)11;
                RainbowArmorTask.time--;
                break;
            case 28:
                RainbowArmorTask.r = 89;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)11;
                RainbowArmorTask.time--;
                break;
            case 27:
                RainbowArmorTask.r = 102;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)10;
                RainbowArmorTask.time--;
                break;
            case 26:
                RainbowArmorTask.r = 124;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)10;
                RainbowArmorTask.time--;
                break;
            case 25:
                RainbowArmorTask.r = 154;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)10;
                RainbowArmorTask.time--;
                break;
            case 24:
                RainbowArmorTask.r = 222;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 255;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)10;
                RainbowArmorTask.time--;
                break;
            case 23:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 247;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)6;
                RainbowArmorTask.time--;
                break;
            case 22:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 179;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)6;
                RainbowArmorTask.time--;
                break;
            case 21:
                RainbowArmorTask.r = 255;
                RainbowArmorTask.g = 0;
                RainbowArmorTask.b = 128;
                RainbowArmorTask.time = 59;
                RainbowArmorTask.currentStainedGlassPaneShort = (short)6;
                break;
        }
        currentColor = Color.fromRGB(RainbowArmorTask.r, RainbowArmorTask.g, RainbowArmorTask.b);
    }
}