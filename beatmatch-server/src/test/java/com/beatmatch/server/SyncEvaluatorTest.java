package com.beatmatch.server;                  

import org.junit.jupiter.api.Test;        

import com.beatmatch.server.classes.DeckInfo;
import com.beatmatch.server.classes.SnapShot;
import com.beatmatch.server.service.SyncEvaluator;

import static org.junit.jupiter.api.Assertions.*;   

class SyncEvaluatorTest {                    


    @Test                                  // marks this method as a test
    void phaseIsHalfwayBetweenBeats() {                // name says what it checks
        SyncEvaluator evaluator = new SyncEvaluator();  // create an instance of the class being tested
        DeckInfo TestDeck = new DeckInfo("Test Track", 120, 500);

        double result1 = evaluator.beatPhase(1250, TestDeck);
        assertEquals(0.5, result1);
    }

    @Test
    void phaseIsAlmostOneJustBeforeBeat(){
        SyncEvaluator evaluator = new SyncEvaluator();  // create an instance of the class being tested
        DeckInfo TestDeck = new DeckInfo("Test Track", 120, 500);

        double result2 = evaluator.beatPhase(1490, TestDeck);
        assertEquals(0.98, result2); 
    }

    @Test
    void beatDifferenceBig(){
        SyncEvaluator evaluator = new SyncEvaluator();  // create an instance of the class being tested
        DeckInfo TestDeckA = new DeckInfo("Test Track A", 120, 500);
        DeckInfo TestDeckB = new DeckInfo("Test Track B", 120, 500);
        SnapShot snap = new SnapShot(1250, 1490, 1010, 1, 1, true, true, 120, 120);
        
        double result3 = evaluator.BeatDifference(snap, TestDeckA, TestDeckB);
        assertEquals(-20, result3, 0.01);
    }

        

}