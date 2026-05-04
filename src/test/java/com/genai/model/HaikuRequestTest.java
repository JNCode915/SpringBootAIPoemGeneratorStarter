package com.genai.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HaikuRequestTest {

    @Test
    void constructorAndGettersSetters_shouldWork() {
        HaikuRequest r = new HaikuRequest();
        assertNull(r.getTopic());
        assertNull(r.getHaiku());

        r.setTopic("ocean");
        r.setHaiku("vast\nblue\ncalm");

        assertEquals("ocean", r.getTopic());
        assertEquals("vast\nblue\ncalm", r.getHaiku());

        HaikuRequest r2 = new HaikuRequest("forest", "green\nquiet\nsoft");
        assertEquals("forest", r2.getTopic());
        assertEquals("green\nquiet\nsoft", r2.getHaiku());
    }
}
