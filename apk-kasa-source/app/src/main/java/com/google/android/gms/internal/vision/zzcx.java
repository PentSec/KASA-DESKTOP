package com.google.android.gms.internal.vision;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzcx<T> extends zzcs<T> {
    private final T zzlu;

    zzcx(T t11) {
        this.zzlu = t11;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof zzcx) {
            return this.zzlu.equals(((zzcx) obj).zzlu);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzcs
    public final T get() {
        return this.zzlu;
    }

    public final int hashCode() {
        return this.zzlu.hashCode() + 1502476572;
    }

    @Override // com.google.android.gms.internal.vision.zzcs
    public final boolean isPresent() {
        return true;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzlu);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 13);
        sb2.append("Optional.of(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
