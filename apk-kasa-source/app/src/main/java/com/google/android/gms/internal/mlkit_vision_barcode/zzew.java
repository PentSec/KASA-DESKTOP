package com.google.android.gms.internal.mlkit_vision_barcode;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzew implements Serializable, Iterable<Byte> {
    public static final zzew zza = new zzfg(zzgc.zzb);
    private static final zzfc zzb;
    private static final Comparator<zzew> zzd;
    private int zzc = 0;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        zzez zzezVar = null;
        zzb = zzeu.zza() ? new zzfj(zzezVar) : new zzfa(zzezVar);
        zzd = new zzey();
    }

    zzew() {
    }

    public static zzew zza(String str) {
        return new zzfg(str.getBytes(zzgc.zza));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzb(byte b11) {
        return b11 & 255;
    }

    static zzfe zzc(int i11) {
        return new zzfe(i11, null);
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZza = this.zzc;
        if (iZza == 0) {
            int iZza2 = zza();
            iZza = zza(iZza2, 0, iZza2);
            if (iZza == 0) {
                iZza = 1;
            }
            this.zzc = iZza;
        }
        return iZza;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzez(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zza());
        objArr[2] = zza() <= 50 ? zzip.zza(this) : String.valueOf(zzip.zza(zza(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte zza(int i11);

    public abstract int zza();

    protected abstract int zza(int i11, int i12, int i13);

    public abstract zzew zza(int i11, int i12);

    protected abstract String zza(Charset charset);

    abstract void zza(zzex zzexVar) throws IOException;

    abstract byte zzb(int i11);

    public abstract boolean zzc();

    protected final int zzd() {
        return this.zzc;
    }

    public final String zzb() {
        return zza() == 0 ? "" : zza(zzgc.zza);
    }

    static int zzb(int i11, int i12, int i13) {
        int i14 = i12 - i11;
        if ((i11 | i12 | i14 | (i13 - i12)) >= 0) {
            return i14;
        }
        if (i11 < 0) {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append("Beginning index: ");
            sb2.append(i11);
            sb2.append(" < 0");
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i12 < i11) {
            StringBuilder sb3 = new StringBuilder(66);
            sb3.append("Beginning index larger than ending index: ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(i12);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        StringBuilder sb4 = new StringBuilder(37);
        sb4.append("End index: ");
        sb4.append(i12);
        sb4.append(" >= ");
        sb4.append(i13);
        throw new IndexOutOfBoundsException(sb4.toString());
    }
}
