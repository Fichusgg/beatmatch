package com.beatmatch.server.classes;

public class DeckInfo {
    public String trackName;
    public double originalBpm;
    public int firstBeatMs;

    public DeckInfo(String trackName, double originalBpm, int firstBeatMs) {
        this.trackName = trackName;
        this.originalBpm = originalBpm;
        this.firstBeatMs = firstBeatMs;
    }
}
