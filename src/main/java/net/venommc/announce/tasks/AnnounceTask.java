package net.venommc.announce.tasks;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import net.venommc.announce.utils.ComponentUtils;
import net.venommc.announce.utils.Configuration;

import java.util.List;
import java.util.Random;

public class AnnounceTask implements Runnable {

    private final String[] messages;
    private final Random random;
    private int last = -1;

    public AnnounceTask(String[] messages) {
        this.messages = messages;
        this.random = new Random();
    }

    @Override
    public void run() {
        if (messages.length == 0)
            return;

        int roll;

        if (messages.length == 1)
            roll = 0;
        else {
            roll = random.nextInt(messages.length - 1);

            if (roll >= last)
                roll++;
        }

        last = roll;
        Component message = ComponentUtils.toComponent(messages[roll]);

        for (Player player : Bukkit.getOnlinePlayers())
            player.sendMessage(message);
    }

}
