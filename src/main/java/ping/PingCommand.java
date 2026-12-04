package ping;

import dev.waterdog.waterdogpe.ProxyServer;
import dev.waterdog.waterdogpe.command.Command;
import dev.waterdog.waterdogpe.command.CommandSender;
import dev.waterdog.waterdogpe.command.CommandSettings;
import dev.waterdog.waterdogpe.player.ProxiedPlayer;

public class PingCommand extends Command {

    public PingCommand() {
        super("ping", CommandSettings.builder()
                .setDescription("Check your ping")
                .setUsageMessage("/ping [player]")
                .build());
    }

    @Override
    public boolean onExecute(CommandSender sender, String alias, String[] args) {
        if (args.length > 0) {
            if (!sender.hasPermission("ping.other")) {
                sender.sendMessage("§cYou don't have permission to check other players' ping.");
                return true;
            }
            ProxiedPlayer target = ProxyServer.getInstance().getPlayer(args[0]);
            if (target == null) {
                sender.sendMessage("§cPlayer not found.");
                return true;
            }
            sender.sendMessage("§a" + target.getName() + "'s ping: " + format(target.getPing()));
            return true;
        }

        if (!(sender instanceof ProxiedPlayer player)) {
            sender.sendMessage("§cUsage: /ping <player>");
            return true;
        }
        sender.sendMessage("§aYour ping: " + format(player.getPing()));
        return true;
    }

    private String format(long ping) {
        String color = ping < 80 ? "§a" : (ping < 150 ? "§e" : "§c");
        return color + ping + "ms";
    }
}
