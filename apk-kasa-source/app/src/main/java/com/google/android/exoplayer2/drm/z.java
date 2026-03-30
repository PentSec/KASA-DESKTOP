package com.google.android.exoplayer2.drm;

import java.util.UUID;

/* JADX INFO: compiled from: FrameworkMediaCrypto.java */
/* JADX INFO: loaded from: classes.dex */
public final class z implements x {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final boolean f4562d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UUID f4563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4565c;

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    static {
        /*
            java.lang.String r0 = "Amazon"
            java.lang.String r1 = com.google.android.exoplayer2.util.s0.f6671c
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L1e
            java.lang.String r0 = com.google.android.exoplayer2.util.s0.f6672d
            java.lang.String r1 = "AFTM"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L1c
            java.lang.String r1 = "AFTB"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L1e
        L1c:
            r0 = 1
            goto L1f
        L1e:
            r0 = 0
        L1f:
            com.google.android.exoplayer2.drm.z.f4562d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.drm.z.<clinit>():void");
    }

    public z(UUID uuid, byte[] sessionId, boolean forceAllowInsecureDecoderComponents) {
        this.f4563a = uuid;
        this.f4564b = sessionId;
        this.f4565c = forceAllowInsecureDecoderComponents;
    }
}
