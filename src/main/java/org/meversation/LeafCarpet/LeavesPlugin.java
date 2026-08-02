package org.meversation.LeafCarpet;

import org.meversation.LeafCarpet.command.LeafCarpetCommand;
import org.meversation.LeafCarpet.service.GreetingService;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Leaves插件主类
 * <p>
 * 继承 {@link JavaPlugin} 并重写 onEnable/onDisable 生命周期方法。
 */
public class LeavesPlugin extends JavaPlugin {

    private GreetingService greetingService;

    @Override
    public void onEnable() {
        greetingService = new GreetingService();

        // 注册命令
        var command = getCommand("leafcarpet");
        if (command != null) {
            command.setExecutor(new LeafCarpetCommand(this));
        }

        getLogger().info("LeafCarpet 插件已启用!");
    }

    @Override
    public void onDisable() {
        getLogger().info("LeafCarpet 插件已禁用!");
    }

    public GreetingService getGreetingService() {
        return greetingService;
    }
}
