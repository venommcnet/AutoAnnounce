package net.venommc.announce.tasks;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import net.venommc.announce.utils.ComponentUtils;
import net.venommc.announce.utils.Configuration;

import java.util.List;
import java.util.Random;

public class AnnounceTask implements Runnable {

    private Random random = new Random();

    @Override
    public void run() {
        List<String> messages = Configuration.getConfig().getStringList("announcements");
        if (messages.isEmpty()) return;
        Component message = ComponentUtils.toComponent(messages.get(random.nextInt(messages.size())));


        for (Player player : Bukkit.getOnlinePlayers())
            player.sendMessage(message);
    }

}
