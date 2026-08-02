package org.meversation.LeafCarpet.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * GreetingService 单元测试
 */
class GreetingServiceTest {

    private final GreetingService service = new GreetingService();

    @Test
    void buildGreetingIncludesPlayerName() {
        assertEquals("Hello, Steve! Welcome to LeafCarpet.", service.buildGreeting("Steve"));
    }
}
