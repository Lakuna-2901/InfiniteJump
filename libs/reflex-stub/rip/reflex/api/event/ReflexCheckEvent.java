package rip.reflex.api.event;

import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import rip.reflex.api.Cheat;

public class ReflexCheckEvent extends Event implements Cancellable {

    private static final HandlerList HANDLERS = new HandlerList();

    private final Player player;
    private final Cheat cheat;
    private boolean cancelled;

    public ReflexCheckEvent(Player player, Cheat cheat) {
        this.player = player;
        this.cheat = cheat;
    }

    public Player getPlayer() {
        return player;
    }

    public Cheat getCheat() {
        return cheat;
    }

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancelled) {
        this.cancelled = cancelled;
    }

    @Override
    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
