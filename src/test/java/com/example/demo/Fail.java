package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class Fail {
  @Test
  void to_fail() {
    assertEquals("ping", "pong");
  }
}
