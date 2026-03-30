package com.tplink.libtpappcommonmedia.bean.detect;

import android.graphics.Color;

/* JADX INFO: loaded from: classes6.dex */
public class DetectRect {
    public int color;
    public int height;
    public int pixelOfHeight;
    public int pixelOfWidth;
    public int pixels;
    public DetectType type;
    public int width;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f68041x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f68042y;

    public DetectRect(int x11, int y11, int width, int height, int type, int pixelOfWidth, int pixelOfHeight) {
        this.f68041x = x11;
        this.f68042y = y11;
        this.width = width;
        this.height = height;
        this.type = DetectType.valueOf(type);
        this.pixelOfWidth = pixelOfWidth;
        this.pixelOfHeight = pixelOfHeight;
        this.pixels = 3;
        this.color = Color.parseColor("#FF1BCBFF");
    }

    public DetectRect(int x11, int y11, int width, int height, int type, int pixelOfWidth, int pixelOfHeight, int pixels, int color) {
        this.f68041x = x11;
        this.f68042y = y11;
        this.width = width;
        this.height = height;
        this.type = DetectType.valueOf(type);
        this.pixelOfWidth = pixelOfWidth;
        this.pixelOfHeight = pixelOfHeight;
        this.pixels = pixels;
        this.color = color;
    }
}
