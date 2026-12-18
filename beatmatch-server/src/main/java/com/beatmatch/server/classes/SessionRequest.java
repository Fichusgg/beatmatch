package com.beatmatch.server.classes;

public class SessionRequest {
    public int attemptNumber;
    public int sampleIntervalMs;
    public DeckInfo deckA;
    public DeckInfo deckB;
    public SnapShot[] snapShots;
}
