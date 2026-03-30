package com.tplink.hellotp.features.media.hls.internal;

import com.google.android.exoplayer2.m;
import java.util.concurrent.TimeUnit;
import s3.j;

/* JADX INFO: compiled from: TPLoadControl.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends m {
    public a() {
        super(new j(true, 65536), 360000, 600000, 2500, 5000, -1, false, 0, true);
    }

    @Override // com.google.android.exoplayer2.m, com.google.android.exoplayer2.w0
    public boolean c() {
        return true;
    }

    @Override // com.google.android.exoplayer2.m, com.google.android.exoplayer2.w0
    public long g() {
        return TimeUnit.MICROSECONDS.convert(2L, TimeUnit.MINUTES);
    }
}
