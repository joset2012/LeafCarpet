package org.meversation.LeafCarpet.service;

/**
 * 纯业务逻辑类，不依赖 Bukkit API，便于单元测试。
 */
public class GreetingService {

    public String buildGreeting(String playerName) {
        return "Hello, " + playerName + "! Welcome to LeafCarpet.";
    }
}
