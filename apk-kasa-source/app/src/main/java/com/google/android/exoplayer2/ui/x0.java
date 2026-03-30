package com.google.android.exoplayer2.ui;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: TimeBar.java */
/* JADX INFO: loaded from: classes.dex */
public interface x0 {

    /* JADX INFO: compiled from: TimeBar.java */
    public interface a {
        void B(x0 timeBar, long position);

        void C(x0 timeBar, long position);

        void d(x0 timeBar, long position, boolean canceled);
    }

    void a(a listener);

    long getPreferredUpdateDelay();

    void setAdGroupTimesMs(@Nullable long[] adGroupTimesMs, @Nullable boolean[] playedAdGroups, int adGroupCount);

    void setBufferedPosition(long bufferedPosition);

    void setDuration(long duration);

    void setEnabled(boolean enabled);

    void setPosition(long position);
}
