package com.google.android.exoplayer2;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: RendererCapabilities.java */
/* JADX INFO: loaded from: classes.dex */
public interface n1 {
    @SuppressLint({"WrongConstant"})
    static int i(int supportFlags) {
        return supportFlags & 24;
    }

    @SuppressLint({"WrongConstant"})
    static int l(int formatSupport, int adaptiveSupport, int tunnelingSupport) {
        return formatSupport | adaptiveSupport | tunnelingSupport;
    }

    @SuppressLint({"WrongConstant"})
    static int q(int supportFlags) {
        return supportFlags & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int t(int supportFlags) {
        return supportFlags & 32;
    }

    static int u(int formatSupport) {
        return l(formatSupport, 0, 0);
    }

    int a(Format format) throws ExoPlaybackException;

    int f();

    String getName();

    int z() throws ExoPlaybackException;
}
