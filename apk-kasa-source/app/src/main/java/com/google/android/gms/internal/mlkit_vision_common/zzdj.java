package com.google.android.gms.internal.mlkit_vision_common;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdj implements Serializable, Iterable<Byte> {
    public static final zzdj zza = new zzdt(zzem.zzb);
    private static final zzdp zzb;
    private static final Comparator<zzdj> zzd;
    private int zzc = 0;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        zzdi zzdiVar = null;
        zzb = zzdh.zza() ? new zzds(zzdiVar) : new zzdn(zzdiVar);
        zzd = new zzdl();
    }

    zzdj() {
    }

    public static zzdj zza(String str) {
        return new zzdt(str.getBytes(zzem.zza));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zzb(byte b11) {
        return b11 & 255;
    }

    static zzdr zzc(int i11) {
        return new zzdr(i11, null);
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
        return new zzdi(this);
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(zza());
        objArr[2] = zza() <= 50 ? zzgw.zza(this) : String.valueOf(zzgw.zza(zza(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    public abstract byte zza(int i11);

    public abstract int zza();

    protected abstract int zza(int i11, int i12, int i13);

    public abstract zzdj zza(int i11, int i12);

    protected abstract String zza(Charset charset);

    abstract void zza(zzdg zzdgVar) throws IOException;

    abstract byte zzb(int i11);

    public abstract boolean zzc();

    protected final int zzd() {
        return this.zzc;
    }

    public final String zzb() {
        return zza() == 0 ? "" : zza(zzem.zza);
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
