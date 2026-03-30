package com.google.android.gms.internal.vision;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-vision-common@@19.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgy {
    public static final byte[] zzxr;
    private static final ByteBuffer zzxs;
    private static final zzfy zzxt;
    static final Charset UTF_8 = Charset.forName("UTF-8");
    private static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");

    static {
        byte[] bArr = new byte[0];
        zzxr = bArr;
        zzxs = ByteBuffer.wrap(bArr);
        zzxt = zzfy.zza(bArr, 0, bArr.length, false);
    }

    static <T> T checkNotNull(T t11) {
        t11.getClass();
        return t11;
    }

    public static int hashCode(byte[] bArr) {
        int length = bArr.length;
        int iZza = zza(length, bArr, 0, length);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    static <T> T zza(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    public static int zzab(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    static Object zzb(Object obj, Object obj2) {
        return ((zzih) obj).zzgj().zza((zzih) obj2).zzgc();
    }

    static boolean zzf(zzih zzihVar) {
        if (!(zzihVar instanceof zzfa)) {
            return false;
        }
        return false;
    }

    public static boolean zzg(byte[] bArr) {
        return zzjx.zzg(bArr);
    }

    public static String zzh(byte[] bArr) {
        return new String(bArr, UTF_8);
    }

    public static int zzm(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    static int zza(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }
}
