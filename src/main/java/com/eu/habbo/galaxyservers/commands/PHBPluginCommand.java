package com.eu.habbo.galaxyservers.commands;
import com.eu.habbo.habbohotel.commands.Command;
import com.eu.habbo.habbohotel.gameclients.GameClient;
import com.eu.habbo.galaxyservers.GalaxyPanel;
public class PHBPluginCommand extends Command {
    public PHBPluginCommand() {
        super(null, new String[]{"phbplugin", "phb", "galaxyservers"});
    }
     @Override
    public boolean handle(GameClient gameClient, String[] params) {
        String message = "<b>GalaxyServers Plugin v"+ GalaxyPanel.INSTANCE.PHBPluginVersion+"</b>\r\n";
        message += "\r" +
                "Powered by GalaxyServers\n. \r" +
                "    - WhatsApp:  +55 21 99814-9241" + "\r" +
                "    - Email:  pedrohenriquebottoni@gmail.com" + "\r" +
                "    - Discord:  PedroHB#9569" + "\r" +
                "\r" +
                "    https://galaxyservers.com.br";
        gameClient.getHabbo().alert(message);
        return true;
    }
}