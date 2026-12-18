package com.beatmatch.server.service;

import com.beatmatch.server.classes.DeckInfo;
import com.beatmatch.server.classes.EvaluationResult;
import com.beatmatch.server.classes.SessionRequest;
import com.beatmatch.server.classes.SnapShot;
import com.beatmatch.server.exception.InvalidSessionException;


public class SyncEvaluator {
    int MIN_VALID = 200;
    double PERFECT_MS = 5;
    double WORST_MS = 105;
    int score;
    String ahead;

    public double beatPhase(double positionMs, DeckInfo deck) {
        // Calculate the beat phase based on the position in milliseconds and the deck information

        double bpm = deck.originalBpm;
        int firstBeatMs = deck.firstBeatMs;

        // Calculate the duration of one beat in milliseconds
        double beatDurationMs = 60000.0 / bpm;
        
        // Calculate the time since the first beat
        double timeSinceFirstBeat = positionMs - firstBeatMs;
        
        // Calculate the beat phase as a value between 0 and 1
        double beatPhase = ((timeSinceFirstBeat % beatDurationMs) + beatDurationMs) % beatDurationMs / beatDurationMs;
        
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

    public EvaluationResult EvaluateAttempt(SessionRequest session){
        if(session.sampleIntervalMs != 100)
            throw new InvalidSessionException("Invalid sample interval");

        if(session.deckA.originalBpm < 60 || session.deckA.originalBpm > 200)
            throw new InvalidSessionException("Invalid BPM for deck A");

        if(session.deckB.originalBpm < 60 || session.deckB.originalBpm > 200)
            throw new InvalidSessionException("Invalid BPM for deck B");

        double sumAbs = 0; //Stores the sum of all absolute beat offsets
        double sumSigned = 0; //Stores the actual signed offsets
        int frames = 0; //Counts the number of valid snapshots.

        for(SnapShot snap : session.snapShots){
            if(snap.rateA < 0.9 || snap.rateA > 1.1 || snap.rateB < 0.9 || snap.rateB > 1.1)
                throw new InvalidSessionException("Invalid playback rate");

            if(snap.playA && snap.playB){
                double offset = BeatDifference(snap, session.deckA, session.deckB);
                
                sumAbs += Math.abs(offset);
                sumSigned += offset;
                frames++;
            }
        }

        if(frames < MIN_VALID)
            throw new InvalidSessionException("Not enough valid snapshots");

        double meanAbs = sumAbs / frames;        //measures accuracy              
        double meanSigned = sumSigned / frames; //measures which deck tends to be ahead
        
        if(meanAbs <= PERFECT_MS)
            score = 100;
        else if(meanAbs >= WORST_MS)
            score = 0;
        else
            score = (int) Math.round(100 * (WORST_MS - meanAbs) / (WORST_MS - PERFECT_MS)); //chatGPT linear mapping prompt

        if(Math.abs(meanSigned) <= PERFECT_MS)
            ahead = "NONE";
        else if(meanSigned > 0)  //if positive then A ahead
            ahead = "A";
        else
            ahead = "B";

        return new EvaluationResult(score, meanAbs, meanSigned, ahead, frames);


    }
}


