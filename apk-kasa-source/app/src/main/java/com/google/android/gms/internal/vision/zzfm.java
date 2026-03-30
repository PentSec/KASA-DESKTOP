package com.google.android.gms.internal.vision;

import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfm implements Serializable, Iterable<Byte> {
    public static final zzfm zzsm = new zzfw(zzgy.zzxr);
    private static final zzfs zzsn;
    private static final Comparator<zzfm> zzso;
    private int zzmv = 0;

    static {
        zzfp zzfpVar = null;
        zzsn = zzff.zzds() ? new zzfz(zzfpVar) : new zzfq(zzfpVar);
        zzso = new zzfo();
    }

    zzfm() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zza(byte b11) {
        return b11 & 255;
    }

    static zzfu zzaq(int i11) {
        return new zzfu(i11, null);
    }

    static zzfm zzb(byte[] bArr, int i11, int i12) {
        return new zzft(bArr, i11, i12);
    }

    static int zzc(int i11, int i12, int i13) {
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

    static zzfm zzd(byte[] bArr) {
        return new zzfw(bArr);
    }

    public static zzfm zzw(String str) {
        return new zzfw(str.getBytes(zzgy.UTF_8));
    }

    public abstract boolean equals(Object obj);

    public final int hashCode() {
        int iZzb = this.zzmv;
        if (iZzb == 0) {
            int size = size();
            iZzb = zzb(size, 0, size);
            if (iZzb == 0) {
                iZzb = 1;
            }
            this.zzmv = iZzb;
        }
        return iZzb;
    }

    @Override // java.lang.Iterable
    public /* synthetic */ Iterator<Byte> iterator() {
        return new zzfp(this);
    }

    public abstract int size();

    public final String toString() {
        Locale locale = Locale.ROOT;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.toHexString(System.identityHashCode(this));
        objArr[1] = Integer.valueOf(size());
        objArr[2] = size() <= 50 ? zzjk.zzd(this) : String.valueOf(zzjk.zzd(zzg(0, 47))).concat("...");
        return String.format(locale, "<ByteString@%s size=%d contents=\"%s\">", objArr);
    }

    protected abstract String zza(Charset charset);

    abstract void zza(zzfn zzfnVar) throws IOException;

    protected abstract void zza(byte[] bArr, int i11, int i12, int i13);

    public abstract byte zzao(int i11);

    abstract byte zzap(int i11);

    protected abstract int zzb(int i11, int i12, int i13);

    public final String zzes() {
        return size() == 0 ? "" : zza(zzgy.UTF_8);
    }

    public abstract boolean zzet();

    protected final int zzeu() {
        return this.zzmv;
    }

    public abstract zzfm zzg(int i11, int i12);

    public static zzfm zza(byte[] bArr, int i11, int i12) {
        zzc(i11, i11 + i12, bArr.length);
        return new zzfw(zzsn.zzd(bArr, i11, i12));
    }
}
