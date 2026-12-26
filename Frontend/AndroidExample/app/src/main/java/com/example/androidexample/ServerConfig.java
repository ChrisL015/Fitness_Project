package com.example.androidexample;

/**
 * Address of the backend. Change these two values to point the app at your own server.
 * 10.0.2.2 is how the Android emulator reaches the computer it runs on.
 */
public final class ServerConfig {

    public static final String BASE_URL = "http://10.0.2.2:8080";
    public static final String WS_BASE_URL = "ws://10.0.2.2:8080";

    private ServerConfig() {
    }
}
