package discord.basic.listener;

import discord.basic.DiscordBasic;
import discord.basic.utility.MessageUtil;
import discord.basic.utility.WebhookUtil;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

public class ChatListener implements Listener {

    @EventHandler
    @SuppressWarnings("deprecation")
    public void onChat(AsyncPlayerChatEvent event) {
        DiscordBasic plugin = DiscordBasic.getInstance();
        if (!plugin.isWebhookEnabled()) return;
        if (!plugin.isChatLoggingEnabled()) return;

        String message = MessageUtil.format(
            plugin.getChatFormat(), event.getPlayer().getName(),
            event.getPlayer().getWorld().getName(), event.getMessage(),
            plugin.getServer().getOnlinePlayers().size()
        );

        String headUrl = "https://mc-heads.net/avatar/" + event.getPlayer().getUniqueId();

        WebhookUtil.sendEmbed(plugin.getWebhookUrl(),
            "chat", message, 0x00BFFF, headUrl, "");
    }


}
