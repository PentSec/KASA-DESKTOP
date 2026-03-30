package com.google.android.gms.internal.firebase_messaging;

import androidx.annotation.NonNull;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-messaging@@23.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzp extends OutputStream {
    private long zza = 0;

    zzp() {
    }

    @Override // java.io.OutputStream
    public final void write(int i11) {
        this.zza++;
    }

    final long zza() {
        return this.zza;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        this.zza += (long) bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(@NonNull byte[] bArr, int i11, int i12) {
        int length;
        int i13;
        if (i11 >= 0 && i11 <= (length = bArr.length) && i12 >= 0 && (i13 = i11 + i12) <= length && i13 >= 0) {
            this.zza += (long) i12;
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
