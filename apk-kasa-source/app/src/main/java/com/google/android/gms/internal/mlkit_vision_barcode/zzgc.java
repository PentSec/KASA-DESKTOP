package com.google.android.gms.internal.mlkit_vision_barcode;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzgc {
    public static final byte[] zzb;
    private static final ByteBuffer zzd;
    private static final zzfi zze;
    static final Charset zza = Charset.forName("UTF-8");
    private static final Charset zzc = Charset.forName("ISO-8859-1");

    static {
        byte[] bArr = new byte[0];
        zzb = bArr;
        zzd = ByteBuffer.wrap(bArr);
        zze = zzfi.zza(bArr, 0, bArr.length, false);
    }

    public static int zza(long j11) {
        return (int) (j11 ^ (j11 >>> 32));
    }

    public static String zzb(byte[] bArr) {
        return new String(bArr, zza);
    }

    public static int zzc(byte[] bArr) {
        int length = bArr.length;
        int iZza = zza(length, bArr, 0, length);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }

    public static int zza(boolean z11) {
        return z11 ? 1231 : 1237;
    }

    static <T> T zza(T t11) {
        t11.getClass();
        return t11;
    }

    static <T> T zza(T t11, String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    public static boolean zza(byte[] bArr) {
        return zzjb.zza(bArr);
    }

    static int zza(int i11, byte[] bArr, int i12, int i13) {
        for (int i14 = i12; i14 < i12 + i13; i14++) {
            i11 = (i11 * 31) + bArr[i14];
        }
        return i11;
    }

    static boolean zza(zzhk zzhkVar) {
        if (!(zzhkVar instanceof zzet)) {
            return false;
        }
        return false;
    }

    static Object zza(Object obj, Object obj2) {
        return ((zzhk) obj).zzn().zza((zzhk) obj2).zzf();
    }
}
