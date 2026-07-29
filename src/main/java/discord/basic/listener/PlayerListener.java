package discord.basic.listener;

import discord.basic.DiscordBasic;
import discord.basic.utility.MessageUtil;
import discord.basic.utility.WebhookUtil;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class PlayerListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        DiscordBasic plugin = DiscordBasic.getInstance();
        if (!plugin.isWebhookEnabled()) return;

        Player player = event.getPlayer();
        int online = plugin.getServer().getOnlinePlayers().size();
        String message = MessageUtil.format(
            plugin.getJoinMessage(), player.getName(),
            player.getWorld().getName(), "", online
        );

        String headUrl = resolveHead(player);
        String footer = plugin.isShowOnline() ? "online: " + online : "";

        WebhookUtil.sendEmbed(plugin.getWebhookUrl(),
            "player joined", message, 0x00FF00, headUrl, footer);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        DiscordBasic plugin = DiscordBasic.getInstance();
        if (!plugin.isWebhookEnabled()) return;

        Player player = event.getPlayer();
        int online = plugin.getServer().getOnlinePlayers().size() - 1;
        String message = MessageUtil.format(
            plugin.getQuitMessage(), player.getName(),
            player.getWorld().getName(), "", online
        );

        String headUrl = resolveHead(player);
        String footer = plugin.isShowOnline() ? "online: " + online : "";

        WebhookUtil.sendEmbed(plugin.getWebhookUrl(),
            "player left", message, 0xFF0000, headUrl, footer);
    }

    private String resolveHead(Player player) {
        return "https://mc-heads.net/avatar/" + player.getUniqueId();
    }
}
