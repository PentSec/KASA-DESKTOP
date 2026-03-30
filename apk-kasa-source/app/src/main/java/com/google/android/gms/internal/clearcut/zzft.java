package com.google.android.gms.internal.clearcut;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzft extends IOException {
    zzft(int i11, int i12) {
        StringBuilder sb2 = new StringBuilder(108);
        sb2.append("CodedOutputStream was writing to a flat byte array and ran out of space (pos ");
        sb2.append(i11);
        sb2.append(" limit ");
        sb2.append(i12);
        sb2.append(").");
        super(sb2.toString());
    }
}
