package net.crankedpvp.crankedenchants.events;

import lombok.Getter;
import lombok.Setter;
import net.crankedpvp.crankedenchants.struct.items.BookBuilder;
import net.crankedpvp.crankedenchants.struct.items.EnchantedItemBuilder;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

@Getter
public class BookApplyEvent  extends Event implements Cancellable {


    private boolean cancelled;
    private final BookBuilder bookBuilder;
    private final EnchantedItemBuilder enchantedItemBuilder;
    private static final HandlerList handlers = new HandlerList();

    @Setter
    private String cancelMessage;

    public BookApplyEvent(BookBuilder bookBuilder, EnchantedItemBuilder enchantedItemBuilder) {
        this.bookBuilder = bookBuilder;
        this.enchantedItemBuilder = enchantedItemBuilder;
        this.cancelMessage = "";
    }

    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    @Override
    public void setCancelled(boolean b) {
        this.cancelled = b;
    }
}