package com.example.namhoalu;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;


public class DemoApplicationTests {
    @Test
    @DisplayName("Test 0")
    public void contextLoads() {
        int a = 9, b = 10;
        int c = sum(a, b);
        assertThat(c).isEqualTo(sum(a, b));
    }

    private int sum(int a, int b) {
        return a + b;
    }
}
