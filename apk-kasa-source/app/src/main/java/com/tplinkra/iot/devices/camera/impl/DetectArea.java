package com.tplinkra.iot.devices.camera.impl;

import java.util.Arrays;
import z3.c;

/* JADX INFO: loaded from: classes7.dex */
public class DetectArea {

    @c("x")
    private int[] xCoordinates;

    @c("y")
    private int[] yCoordinates;

    public DetectArea() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DetectArea detectArea = (DetectArea) obj;
        return Arrays.equals(this.xCoordinates, detectArea.xCoordinates) && Arrays.equals(this.yCoordinates, detectArea.yCoordinates);
    }

    public int[] getXCoordinates() {
        return this.xCoordinates;
    }

    public int[] getYCoordinates() {
        return this.yCoordinates;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.xCoordinates) * 31) + Arrays.hashCode(this.yCoordinates);
    }

    public void setXCoordinates(int[] iArr) {
        this.xCoordinates = iArr;
    }

    public void setYCoordinates(int[] iArr) {
        this.yCoordinates = iArr;
    }

    public DetectArea(int[] iArr, int[] iArr2) {
        this.xCoordinates = iArr;
        this.yCoordinates = iArr2;
    }
}
