package com.google.android.gms.internal.vision;

import java.io.Serializable;
import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdd<T> implements zzcz<T>, Serializable {

    @NullableDecl
    private final T zzlx;

    zzdd(@NullableDecl T t11) {
        this.zzlx = t11;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj instanceof zzdd) {
            return zzct.equal(this.zzlx, ((zzdd) obj).zzlx);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.vision.zzcz
    public final T get() {
        return this.zzlx;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzlx});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzlx);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 22);
        sb2.append("Suppliers.ofInstance(");
        sb2.append(strValueOf);
        sb2.append(")");
        return sb2.toString();
    }
}
