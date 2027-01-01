package net.venommc.announce;

import net.venommc.announce.commands.CommandReload;
import net.venommc.announce.tasks.AnnounceTask;
import net.venommc.announce.utils.Configuration;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class Announce extends JavaPlugin {

    private static Announce instance;
    private static BukkitTask task;

    public static Announce getInstance() {
        return instance;
    }

    public Announce() {
        instance = this;
    }

    @Override
    public void onEnable() {
        Configuration.load();
        createTask();

        getCommand("autoannouncereload").setExecutor(new CommandReload());
    }

    public static void createTask() {
        int interval = Configuration.getConfig().getInt("interval") * 20;

        task = Bukkit.getScheduler().runTaskTimerAsynchronously(instance, new AnnounceTask(
                Configuration.getConfig().getStringList("announcements").toArray(String[]::new)
        ), interval, interval);
    }

    public static void cancelTask() {
        task.cancel();
    }

}
