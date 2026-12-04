package ping;

import dev.waterdog.waterdogpe.plugin.Plugin;

public class PingPlugin extends Plugin {
    @Override
    public void onEnable() {
        getProxy().getCommandMap().registerCommand(new PingCommand());
        getLogger().info("PingProxy enabled");
    }
}
