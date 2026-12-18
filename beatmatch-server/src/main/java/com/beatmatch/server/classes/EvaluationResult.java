package com.beatmatch.server.classes;

public class EvaluationResult {
    public int score;
    public double meanAbsOffsetMs;
    public double meanSignedOffsetMs;
    public String aheadDeck;
    public int framesEvaluated;

    public EvaluationResult(int score, double meanAbsOffsetMs, double meanSignedOffsetMs, String aheadDeck, int framesEvaluated) {
        this.score = score;
        this.meanAbsOffsetMs = meanAbsOffsetMs;
        this.meanSignedOffsetMs = meanSignedOffsetMs;
        this.aheadDeck = aheadDeck;
        this.framesEvaluated = framesEvaluated;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public double getMeanAbsOffsetMs() {
        return meanAbsOffsetMs;
    }

    public void setMeanAbsOffsetMs(double meanAbsOffsetMs) {
        this.meanAbsOffsetMs = meanAbsOffsetMs;
    }

    public double getMeanSignedOffsetMs() {
        return meanSignedOffsetMs;
    }

    public void setMeanSignedOffsetMs(double meanSignedOffsetMs) {
        this.meanSignedOffsetMs = meanSignedOffsetMs;
    }

    public String getAheadDeck() {
        return aheadDeck;
    }

    public void setAheadDeck(String aheadDeck) {
        this.aheadDeck = aheadDeck;
    }

    public int getFramesEvaluated() {
        return framesEvaluated;
    }

    public void setFramesEvaluated(int framesEvaluated) {
        this.framesEvaluated = framesEvaluated;
    }
}
