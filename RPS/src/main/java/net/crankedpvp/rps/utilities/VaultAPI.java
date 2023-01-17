package net.crankedpvp.rps.utilities;

import net.crankedpvp.rps.RPSPlugin;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.plugin.RegisteredServiceProvider;

public class VaultAPI {
    private final RPSPlugin core;

    private Economy economy;

    public VaultAPI(RPSPlugin core) {
        this.core = core;
    }

    public Economy getEconomy() {
        return this.economy;
    }

    public boolean setupEconomy() {
        RegisteredServiceProvider<Economy> economyProvider = this.core.getServer().getServicesManager()
                .getRegistration(Economy.class);
        if (economyProvider != null)
            this.economy = (Economy)economyProvider.getProvider();
        return (this.economy != null);
    }
}
