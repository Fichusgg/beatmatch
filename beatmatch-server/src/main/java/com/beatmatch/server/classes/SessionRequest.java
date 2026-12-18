package com.beatmatch.server.classes;

public class SessionRequest {
    public int attemptNumber;
    public int sampleIntervalMs;
    public DeckInfo deckA;
    public DeckInfo deckB;
    public SnapShot[] snapShots;

    public SessionRequest(int attemptNumber, int sampleIntervalMs, DeckInfo deckA, DeckInfo deckB, SnapShot[] snapShots) {
        this.attemptNumber = attemptNumber;
        this.sampleIntervalMs = sampleIntervalMs;
        this.deckA = deckA;
        this.deckB = deckB;
        this.snapShots = snapShots;
    }

    public int getAttemptNumber() {
        return attemptNumber;
    }

    public void setAttemptNumber(int attemptNumber) {
        this.attemptNumber = attemptNumber;
    }

    public int getSampleIntervalMs() {
        return sampleIntervalMs;
    }

    public void setSampleIntervalMs(int sampleIntervalMs) {
        this.sampleIntervalMs = sampleIntervalMs;
    }

    public DeckInfo getDeckA() {
        return deckA;
    }

    public void setDeckA(DeckInfo deckA) {
        this.deckA = deckA;
    }

    public DeckInfo getDeckB() {
        return deckB;
    }

    public void setDeckB(DeckInfo deckB) {
        this.deckB = deckB;
    }

    public SnapShot[] getSnapShots() {
        return snapShots;
    }

    public void setSnapShots(SnapShot[] snapShots) {
        this.snapShots = snapShots;
    }
}
