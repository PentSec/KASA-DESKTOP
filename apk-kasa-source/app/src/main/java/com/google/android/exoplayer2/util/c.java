package com.google.android.exoplayer2.util;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: Clock.java */
/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6583a = new l0();

    long a();

    void b();

    n c(Looper looper, @Nullable Handler.Callback callback);

    long elapsedRealtime();
}
