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

    public String getTrackName() {
        return trackName;
    }

    public void setTrackName(String trackName) {
        this.trackName = trackName;
    }

    public double getOriginalBpm() {
        return originalBpm;
    }

    public void setOriginalBpm(double originalBpm) {
        this.originalBpm = originalBpm;
    }

    public int getFirstBeatMs() {
        return firstBeatMs;
    }

    public void setFirstBeatMs(int firstBeatMs) {
        this.firstBeatMs = firstBeatMs;
    }
}
