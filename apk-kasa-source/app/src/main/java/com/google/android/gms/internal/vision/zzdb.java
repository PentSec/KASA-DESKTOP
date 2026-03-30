package com.google.android.gms.internal.vision;

import com.j256.ormlite.stmt.query.SimpleComparison;
import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
final class zzdb<T> implements zzcz<T>, Serializable {

    @NullableDecl
    private transient T value;
    private final zzcz<T> zzlv;
    private volatile transient boolean zzlw;

    zzdb(zzcz<T> zzczVar) {
        this.zzlv = (zzcz) zzcy.checkNotNull(zzczVar);
    }

    @Override // com.google.android.gms.internal.vision.zzcz
    public final T get() {
        if (!this.zzlw) {
            synchronized (this) {
                if (!this.zzlw) {
                    T t11 = this.zzlv.get();
                    this.value = t11;
                    this.zzlw = true;
                    return t11;
                }
            }
        }
        return this.value;
    }

    public final String toString() {
        Object string;
        if (this.zzlw) {
            String strValueOf = String.valueOf(this.value);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 25);
            sb2.append("<supplier that returned ");
            sb2.append(strValueOf);
            sb2.append(SimpleComparison.GREATER_THAN_OPERATION);
            string = sb2.toString();
        } else {
            string = this.zzlv;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 19);
        sb3.append("Suppliers.memoize(");
        sb3.append(strValueOf2);
        sb3.append(")");
        return sb3.toString();
    }
}
