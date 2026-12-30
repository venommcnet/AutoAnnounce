package net.venommc.announce.commands;

import net.venommc.announce.utils.ComponentUtils;
import net.venommc.announce.utils.Configuration;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import net.venommc.announce.Announce;

public class CommandReload implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String name, String[] args) {
        if (!sender.hasPermission("venom.announce.reload")) {
            sender.sendMessage(ComponentUtils.toComponent(Configuration.getConfig().getString("reload.nopermissions")));
            return true;
        }

        Configuration.load();
        Announce.cancelTask();
        Announce.createTask();

        sender.sendMessage(ComponentUtils.toComponent(Configuration.getConfig().getString("reload.complete")));

        return true;
    }

}
