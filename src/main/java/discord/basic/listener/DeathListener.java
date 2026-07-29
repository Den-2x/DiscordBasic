package discord.basic.listener;

import discord.basic.DiscordBasic;
import discord.basic.utility.MessageUtil;
import discord.basic.utility.WebhookUtil;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        DiscordBasic plugin = DiscordBasic.getInstance();
        if (!plugin.isWebhookEnabled()) return;

        Player player = event.getPlayer();
        String deathMsg = event.deathMessage() != null
            ? PlainTextComponentSerializer.plainText().serialize(event.deathMessage())
            : "died";

        String message = MessageUtil.format(
            plugin.getDeathMessage(), player.getName(),
            player.getWorld().getName(), deathMsg,
            plugin.getServer().getOnlinePlayers().size()
        );

        String headUrl = resolveHead(player);

        WebhookUtil.sendEmbed(plugin.getWebhookUrl(),
            "player died", message, 0x808080, headUrl, "");
    }

    private String resolveHead(Player player) {
        return "https://mc-heads.net/avatar/" + player.getUniqueId();
    }
}
