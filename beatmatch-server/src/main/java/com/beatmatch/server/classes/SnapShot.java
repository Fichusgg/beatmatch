package com.beatmatch.server.classes;

public class SnapShot {
    public long timeMark;
    public double posA;
    public double posB;
    public double rateA;
    public double rateB;
    public boolean playA;
    public boolean playB;
    public double bpmA;
    public double bpmB;

    public SnapShot(long timeMark, double posA, double posB, double rateA, double rateB, boolean playA, boolean playB, double bpmA, double bpmB) {
        this.timeMark = timeMark;
        this.posA = posA;
        this.posB = posB;
        this.rateA = rateA;
        this.rateB = rateB;
        this.playA = playA;
        this.playB = playB;
        this.bpmA = bpmA;
        this.bpmB = bpmB;
    }

    public long getTimeMark() {
        return timeMark;
    }

    public void setTimeMark(long timeMark) {
        this.timeMark = timeMark;
    }

    public double getPosA() {
        return posA;
    }

    public void setPosA(double posA) {
        this.posA = posA;
    }

    public double getPosB() {
        return posB;
    }

    public void setPosB(double posB) {
        this.posB = posB;
    }

    public double getRateA() {
        return rateA;
    }

    public void setRateA(double rateA) {
        this.rateA = rateA;
    }

    public double getRateB() {
        return rateB;
    }

    public void setRateB(double rateB) {
        this.rateB = rateB;
    }

    public boolean isPlayA() {
        return playA;
    }

    public void setPlayA(boolean playA) {
        this.playA = playA;
    }

    public boolean isPlayB() {
        return playB;
    }

    public void setPlayB(boolean playB) {
        this.playB = playB;
    }

    public double getBpmA() {
        return bpmA;
    }

    public void setBpmA(double bpmA) {
        this.bpmA = bpmA;
    }

    public double getBpmB() {
        return bpmB;
    }

    public void setBpmB(double bpmB) {
        this.bpmB = bpmB;
    }
}
