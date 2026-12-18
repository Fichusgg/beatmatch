package com.beatmatch.server.service;

import com.beatmatch.server.classes.DeckInfo;
import com.beatmatch.server.classes.SnapShot;


public class SyncEvaluator {
    int MIN_VALID = 200;
    double PERFECT_MS = 5;
    double WORST_MS = 105;

    public double beatPhase(double positionMs, DeckInfo deck) {
        // Calculate the beat phase based on the position in milliseconds and the deck information

        double bpm = deck.originalBpm;
        int firstBeatMs = deck.firstBeatMs;

        // Calculate the duration of one beat in milliseconds
        double beatDurationMs = 60000.0 / bpm;
        
        // Calculate the time since the first beat
        double timeSinceFirstBeat = positionMs - firstBeatMs;
        
        // Calculate the beat phase as a value between 0 and 1
        double beatPhase = (timeSinceFirstBeat % beatDurationMs) / beatDurationMs;
        
        return beatPhase;
    }

    public double BeatDifference(SnapShot snap, DeckInfo deckA, DeckInfo deckB) {
        double difference = beatPhase(snap.posA, deckA) - beatPhase(snap.posB, deckB);

        if(difference > 0.5)
            difference -= 1;
        else if(difference < -0.5)
            difference += 1;

        double actualBeatA = 60000 / (snap.bpmA);
        double actualBeatB = 60000 / (snap.bpmB);

        return difference * (actualBeatA + actualBeatB) / 2;
    }
}


