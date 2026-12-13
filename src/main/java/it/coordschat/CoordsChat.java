package it.coordschat;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class CoordsChat implements ClientModInitializer {

    // true = coordinate con decimali (es. 123.46), false = coordinate del blocco (es. 123)
    private static final boolean DECIMALI = false;

    @Override
    public void onInitializeClient() {
        // Messaggi normali in chat
        ClientSendMessageEvents.MODIFY_CHAT.register(CoordsChat::sostituisci);
        // Comandi (es. /msg amico sono a {x} {y} {z})
        ClientSendMessageEvents.MODIFY_COMMAND.register(CoordsChat::sostituisci);
    }

    private static String sostituisci(String messaggio) {
        if (!messaggio.contains("{")) return messaggio;

        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return messaggio;

        String x, y, z;
        if (DECIMALI) {
            x = String.format(java.util.Locale.ROOT, "%.2f", player.getX());
            y = String.format(java.util.Locale.ROOT, "%.2f", player.getY());
            z = String.format(java.util.Locale.ROOT, "%.2f", player.getZ());
        } else {
            x = String.valueOf(player.getBlockX());
            y = String.valueOf(player.getBlockY());
            z = String.valueOf(player.getBlockZ());
        }

        return messaggio
                .replace("{x}", x).replace("{X}", x)
                .replace("{y}", y).replace("{Y}", y)
                .replace("{z}", z).replace("{Z}", z);
    }
}
