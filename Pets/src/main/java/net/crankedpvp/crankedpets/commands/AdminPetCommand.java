package net.crankedpvp.crankedpets.commands;

import me.mattstudios.mf.annotations.*;
import me.mattstudios.mf.base.CommandBase;
import net.crankedpvp.crankedpets.CollarAPI;
import net.crankedpvp.crankedpets.CrankedPets;
import net.crankedpvp.crankedpets.CrankedPetsAPI;
import net.crankedpvp.crankedpets.language.Language;
import net.crankedpvp.crankedpets.language.LanguageHandler;
import net.crankedpvp.crankedpets.struct.Pet;
import net.crankedpvp.crankedpets.struct.config.PetConfigManager;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

@Command("cp")
public class AdminPetCommand extends CommandBase {

    private final LanguageHandler languageHandler;
    private final PetConfigManager petConfigManager;

    public AdminPetCommand(CrankedPets plugin) {
        this.languageHandler = plugin.getLanguageHandler();
        this.petConfigManager = plugin.getPetConfigManager();
    }

    @Default
    @Permission("cranked.admin")
    public void mainCommand(CommandSender sender) {
        Language.ADMIN_COMMAND_HELP.send(sender);
    }

    @SubCommand("pet")
    @WrongUsage("&cUsage: /cp pet <pet> [player]")
    @Permission("cranked.admin")
    public void petCommand(CommandSender sender, @Completion("#pets") Pet pet, @Completion("#players") @Optional Player player) {
        if (pet == null) {
            Language.INVALID_PET.send(sender);
            return;
        }

        if (player != null) {
            player.getInventory().addItem(pet.getItem());
            return;
        }

        if (sender instanceof Player) {
            ((Player) sender).getInventory().addItem(pet.getItem());
        }
    }

    @SubCommand("leash")
    @Alias("collar")
    @WrongUsage("&cUsage: /cp leash [player]")
    @Permission("cranked.admin")
    public void leashCommand(final CommandSender commandSender, @Optional @Completion("#players") Player receiver) {
        if (receiver != null) {
            receiver.getInventory().addItem(CollarAPI.buildCollar());
            return;
        }

        if (commandSender instanceof Player) {
            ((Player) commandSender).getInventory().addItem(CollarAPI.buildCollar());
        }
    }

    @SubCommand("reload")
    @WrongUsage("&cUsage: /cp reload")
    @Permission("cranked.admin")
    public void reloadCommand(Player sender) {
        Language.ADMIN_RELOADING.send(sender);
        long then = System.currentTimeMillis();

        this.languageHandler.load();
        this.petConfigManager.reloadFiles();

        long diff = System.currentTimeMillis() - then;
        Language.ADMIN_RELOADED.send(sender, str -> str.replace("%took%", String.valueOf(diff)));
    }
}