package com.beatmatch.server;

import org.junit.jupiter.api.Test;

import com.beatmatch.server.classes.DeckInfo;
import com.beatmatch.server.classes.EvaluationResult;
import com.beatmatch.server.classes.SessionRequest;
import com.beatmatch.server.classes.SnapShot;
import com.beatmatch.server.exception.InvalidSessionException;
import com.beatmatch.server.service.SyncEvaluator;

import static org.junit.jupiter.api.Assertions.*;

class SyncEvaluatorTest {

    // Tolerance for comparing doubles (rounding errors)
    private static final double TOLERANCE = 0.0001;

    // Both test decks: 120 BPM (one beat = 500 ms), first beat at 500 ms
    private final DeckInfo deckA = new DeckInfo("Test Track A", 120, 500);
    private final DeckInfo deckB = new DeckInfo("Test Track B", 120, 500);
    private final SyncEvaluator evaluator = new SyncEvaluator();

    // Builds a valid 20 s attempt: 200 snapshots, 100 ms apart, both decks playing at rate 1.0.
    // Deck A always sits at posA and Deck B at posB, so every snapshot has the same offset.
    private SessionRequest sessionWith(double posA, double posB) {
        SnapShot[] snapShots = new SnapShot[200];
        for (int i = 0; i < 200; i++) {
            snapShots[i] = new SnapShot(i * 100, posA, posB, 1, 1, true, true, 120, 120);
        }
        return new SessionRequest(1, 100, deckA, deckB, snapShots);
    }


    // ===================== ALG-08: beatPhase helpers =====================

    // ALG-08 helper: phase halfway through a beat = 0.5
    @Test
    void phaseIsHalfwayBetweenBeats() {
        assertEquals(0.5, evaluator.beatPhase(1250, deckA), TOLERANCE);
    }

    // ALG-08 helper: phase just before a beat = 0.98 (used in Test 40)
    @Test
    void phaseIsAlmostOneJustBeforeBeat() {
        assertEquals(0.98, evaluator.beatPhase(1490, deckA), TOLERANCE);
    }


    // ===================== SC7: Score from 0 to 100 =====================

    // Test 35 (SC7): positions always match → score 100, aheadDeck NONE
    @Test
    void test35_perfectAlignmentScores100() {
        EvaluationResult result = evaluator.EvaluateAttempt(sessionWith(1250, 1250));
        assertEquals(100, result.getScore());
        assertEquals("NONE", result.getAheadDeck());
    }

    // Test 36 (SC7): Deck A always 30 ms ahead → score 75, Deck A ahead
    // phaseA 0.5, phaseB 0.44 → 0.06 × 500 = +30 ms
    @Test
    void test36_deckA30msAheadScores75() {
        EvaluationResult result = evaluator.EvaluateAttempt(sessionWith(1250, 1220));
        assertEquals(75, result.getScore());
        assertEquals("A", result.getAheadDeck());
    }

    // Test 37 (SC7): Deck B always 55 ms ahead → score 50, Deck B ahead
    // phaseA 0.5, phaseB 0.61 → −0.11 × 500 = −55 ms
    @Test
    void test37_deckB55msAheadScores50() {
        EvaluationResult result = evaluator.EvaluateAttempt(sessionWith(1250, 1305));
        assertEquals(50, result.getScore());
        assertEquals("B", result.getAheadDeck());
    }

    // Test 38a (SC7): 5 ms offset (PERFECT_MS boundary) → score 100
    // phaseA 0.5, phaseB 0.49 → 0.01 × 500 = 5 ms
    @Test
    void test38a_fiveMsOffsetScores100() {
        EvaluationResult result = evaluator.EvaluateAttempt(sessionWith(1250, 1245));
        assertEquals(100, result.getScore());
    }

    // Test 38b (SC7): 105 ms offset (WORST_MS boundary) → score 0
    // phaseA 0.5, phaseB 0.29 → 0.21 × 500 = 105 ms
    @Test
    void test38b_105msOffsetScores0() {
        EvaluationResult result = evaluator.EvaluateAttempt(sessionWith(1250, 1145));
        assertEquals(0, result.getScore());
    }

    // Test 39 (SC7): offsets of 150 ms → score 0, not negative
    // phaseA 0.5, phaseB 0.2 → 0.3 × 500 = 150 ms
    @Test
    void test39_150msOffsetScores0NotNegative() {
        EvaluationResult result = evaluator.EvaluateAttempt(sessionWith(1250, 1100));
        assertEquals(0, result.getScore());
    }

    // Test 40 (SC7): wraparound, phases 0.98 and 0.02 → 20 ms, Deck B ahead (not 480 ms)
    @Test
    void test40_wraparoundGivesShortDistance() {
        SnapShot snap = new SnapShot(0, 1490, 1010, 1, 1, true, true, 120, 120);
        assertEquals(-20, evaluator.BeatDifference(snap, deckA, deckB), TOLERANCE);
    }

    // Test 41 (SC7): different BPMs that both sound 120 → 50 ms, Deck B ahead, score 55
    // Deck A 120 BPM at rate 1.0; Deck B 125 BPM at rate 0.96 (= 120 BPM). First beat 0 on both.
    // phaseA = 5000 % 500 = 0 → 0.0; phaseB = 4848 % 480 = 48 → 0.1; −0.1 × 500 = −50 ms
    @Test
    void test41_differentBpmsScore55() {
        DeckInfo deck120 = new DeckInfo("Test Track A", 120, 0);
        DeckInfo deck125 = new DeckInfo("Test Track B", 125, 0);
        SnapShot[] snapShots = new SnapShot[200];
        for (int i = 0; i < 200; i++) {
            snapShots[i] = new SnapShot(i * 100, 5000, 4848, 1, 0.96, true, true, 120.0, 120.0);
        }
        SessionRequest session = new SessionRequest(1, 100, deck120, deck125, snapShots);

        EvaluationResult result = evaluator.EvaluateAttempt(session);
        assertEquals(55, result.getScore());
        assertEquals("B", result.getAheadDeck());
    }

    // Test 42 (SC7): 100 frames A 55 ms ahead + 100 frames B 55 ms ahead cancel out
    // → score 50, aheadDeck NONE (not "in sync")
    @Test
    void test42_cancellingOffsetsScore50AndNone() {
        SnapShot[] snapShots = new SnapShot[200];
        for (int i = 0; i < 200; i++) {
            double posB = (i < 100) ? 1195 : 1305;   // 1195 → A 55 ms ahead, 1305 → B 55 ms ahead
            snapShots[i] = new SnapShot(i * 100, 1250, posB, 1, 1, true, true, 120, 120);
        }
        SessionRequest session = new SessionRequest(1, 100, deckA, deckB, snapShots);

        EvaluationResult result = evaluator.EvaluateAttempt(session);
        assertEquals(50, result.getScore());
        assertEquals("NONE", result.getAheadDeck());
    }

    // Test 43 (SC7): before the first beat, phase is not negative
    // first beat 500, position 400 → 100 ms before the first beat = 0.8 of the previous beat
    @Test
    void test43_phaseBeforeFirstBeatIsNotNegative() {
        assertEquals(0.8, evaluator.beatPhase(400, deckA), TOLERANCE);
    }


    // ===================== Invalid sessions (need InvalidSessionException) =====================

    // Test 44 (SC7): a snapshot with rateA 1.188 is rejected
    @Test
    void test44_rateAbove110IsRejected() {
        SessionRequest session = sessionWith(1250, 1250);
        session.getSnapShots()[50] = new SnapShot(5000, 1250, 1250, 1.188, 1, true, true, 142.56, 120);
        assertThrows(InvalidSessionException.class, () -> evaluator.EvaluateAttempt(session));
    }

    // Test 33 (SC6): only 100 snapshots (10 s) is rejected
    @Test
    void test33_only10SecondsIsRejected() {
        SnapShot[] snapShots = new SnapShot[100];
        for (int i = 0; i < 100; i++) {
            snapShots[i] = new SnapShot(i * 100, 1250, 1250, 1, 1, true, true, 120, 120);
        }
        SessionRequest session = new SessionRequest(1, 100, deckA, deckB, snapShots);
        assertThrows(InvalidSessionException.class, () -> evaluator.EvaluateAttempt(session));
    }
}