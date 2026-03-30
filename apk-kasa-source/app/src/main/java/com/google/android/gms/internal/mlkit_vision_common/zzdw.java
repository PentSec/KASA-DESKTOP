package com.google.android.gms.internal.mlkit_vision_common;

import androidx.databinding.library.baseAdapters.BR;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzdw extends zzdg {
    private static final Logger zzb = Logger.getLogger(zzdw.class.getName());
    private static final boolean zzc = zzhg.zza();
    zzdz zza;

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    static class zza extends zzdw {
        private final byte[] zzb;
        private final int zzc;
        private final int zzd;
        private int zze;

        zza(byte[] bArr, int i11, int i12) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            }
            int i13 = i12 + 0;
            if ((i12 | 0 | (bArr.length - i13)) < 0) {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i12)));
            }
            this.zzb = bArr;
            this.zzc = 0;
            this.zze = 0;
            this.zzd = i13;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11, int i12) throws IOException {
            zzb((i11 << 3) | i12);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzb(int i11, int i12) throws IOException {
            zza(i11, 0);
            zza(i12);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzc(int i11, int i12) throws IOException {
            zza(i11, 0);
            zzb(i12);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzd(int i11) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i12 = this.zze;
                int i13 = i12 + 1;
                bArr[i12] = (byte) i11;
                int i14 = i13 + 1;
                bArr[i13] = (byte) (i11 >> 8);
                int i15 = i14 + 1;
                bArr[i14] = (byte) (i11 >> 16);
                this.zze = i15 + 1;
                bArr[i15] = (byte) (i11 >>> 24);
            } catch (IndexOutOfBoundsException e11) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e11);
            }
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zze(int i11, int i12) throws IOException {
            zza(i11, 5);
            zzd(i12);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11, long j11) throws IOException {
            zza(i11, 0);
            zza(j11);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzb(byte[] bArr, int i11, int i12) throws IOException {
            zzb(i12);
            zzc(bArr, 0, i12);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzc(int i11, long j11) throws IOException {
            zza(i11, 1);
            zzc(j11);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11, boolean z11) throws IOException {
            zza(i11, 0);
            zza(z11 ? (byte) 1 : (byte) 0);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzb(int i11, zzdj zzdjVar) throws IOException {
            zza(1, 3);
            zzc(2, i11);
            zza(3, zzdjVar);
            zza(1, 4);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzc(long j11) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i11 = this.zze;
                int i12 = i11 + 1;
                bArr[i11] = (byte) j11;
                int i13 = i12 + 1;
                bArr[i12] = (byte) (j11 >> 8);
                int i14 = i13 + 1;
                bArr[i13] = (byte) (j11 >> 16);
                int i15 = i14 + 1;
                bArr[i14] = (byte) (j11 >> 24);
                int i16 = i15 + 1;
                bArr[i15] = (byte) (j11 >> 32);
                int i17 = i16 + 1;
                bArr[i16] = (byte) (j11 >> 40);
                int i18 = i17 + 1;
                bArr[i17] = (byte) (j11 >> 48);
                this.zze = i18 + 1;
                bArr[i18] = (byte) (j11 >> 56);
            } catch (IndexOutOfBoundsException e11) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e11);
            }
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11, String str) throws IOException {
            zza(i11, 2);
            zza(str);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11, zzdj zzdjVar) throws IOException {
            zza(i11, 2);
            zza(zzdjVar);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zzb(int i11) throws IOException {
            if (!zzdw.zzc || zzdh.zza() || zza() < 5) {
                while ((i11 & (-128)) != 0) {
                    try {
                        byte[] bArr = this.zzb;
                        int i12 = this.zze;
                        this.zze = i12 + 1;
                        bArr[i12] = (byte) ((i11 & BR.liveTagVisible) | 128);
                        i11 >>>= 7;
                    } catch (IndexOutOfBoundsException e11) {
                        throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e11);
                    }
                }
                byte[] bArr2 = this.zzb;
                int i13 = this.zze;
                this.zze = i13 + 1;
                bArr2[i13] = (byte) i11;
                return;
            }
            if ((i11 & (-128)) == 0) {
                byte[] bArr3 = this.zzb;
                int i14 = this.zze;
                this.zze = i14 + 1;
                zzhg.zza(bArr3, i14, (byte) i11);
                return;
            }
            byte[] bArr4 = this.zzb;
            int i15 = this.zze;
            this.zze = i15 + 1;
            zzhg.zza(bArr4, i15, (byte) (i11 | 128));
            int i16 = i11 >>> 7;
            if ((i16 & (-128)) == 0) {
                byte[] bArr5 = this.zzb;
                int i17 = this.zze;
                this.zze = i17 + 1;
                zzhg.zza(bArr5, i17, (byte) i16);
                return;
            }
            byte[] bArr6 = this.zzb;
            int i18 = this.zze;
            this.zze = i18 + 1;
            zzhg.zza(bArr6, i18, (byte) (i16 | 128));
            int i19 = i16 >>> 7;
            if ((i19 & (-128)) == 0) {
                byte[] bArr7 = this.zzb;
                int i21 = this.zze;
                this.zze = i21 + 1;
                zzhg.zza(bArr7, i21, (byte) i19);
                return;
            }
            byte[] bArr8 = this.zzb;
            int i22 = this.zze;
            this.zze = i22 + 1;
            zzhg.zza(bArr8, i22, (byte) (i19 | 128));
            int i23 = i19 >>> 7;
            if ((i23 & (-128)) == 0) {
                byte[] bArr9 = this.zzb;
                int i24 = this.zze;
                this.zze = i24 + 1;
                zzhg.zza(bArr9, i24, (byte) i23);
                return;
            }
            byte[] bArr10 = this.zzb;
            int i25 = this.zze;
            this.zze = i25 + 1;
            zzhg.zza(bArr10, i25, (byte) (i23 | 128));
            byte[] bArr11 = this.zzb;
            int i26 = this.zze;
            this.zze = i26 + 1;
            zzhg.zza(bArr11, i26, (byte) (i23 >>> 7));
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(zzdj zzdjVar) throws IOException {
            zzb(zzdjVar.zza());
            zzdjVar.zza(this);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        final void zza(int i11, zzfv zzfvVar, zzgi zzgiVar) throws IOException {
            zza(i11, 2);
            zzda zzdaVar = (zzda) zzfvVar;
            int iZzg = zzdaVar.zzg();
            if (iZzg == -1) {
                iZzg = zzgiVar.zzd(zzdaVar);
                zzdaVar.zza(iZzg);
            }
            zzb(iZzg);
            zzgiVar.zza(zzfvVar, this.zza);
        }

        private final void zzc(byte[] bArr, int i11, int i12) throws IOException {
            try {
                System.arraycopy(bArr, i11, this.zzb, this.zze, i12);
                this.zze += i12;
            } catch (IndexOutOfBoundsException e11) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), Integer.valueOf(i12)), e11);
            }
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11, zzfv zzfvVar) throws IOException {
            zza(1, 3);
            zzc(2, i11);
            zza(3, 2);
            zza(zzfvVar);
            zza(1, 4);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(zzfv zzfvVar) throws IOException {
            zzb(zzfvVar.zzj());
            zzfvVar.zza(this);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(byte b11) throws IOException {
            try {
                byte[] bArr = this.zzb;
                int i11 = this.zze;
                this.zze = i11 + 1;
                bArr[i11] = b11;
            } catch (IndexOutOfBoundsException e11) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e11);
            }
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(int i11) throws IOException {
            if (i11 >= 0) {
                zzb(i11);
            } else {
                zza(i11);
            }
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(long j11) throws IOException {
            if (zzdw.zzc && zza() >= 10) {
                while ((j11 & (-128)) != 0) {
                    byte[] bArr = this.zzb;
                    int i11 = this.zze;
                    this.zze = i11 + 1;
                    zzhg.zza(bArr, i11, (byte) ((((int) j11) & BR.liveTagVisible) | 128));
                    j11 >>>= 7;
                }
                byte[] bArr2 = this.zzb;
                int i12 = this.zze;
                this.zze = i12 + 1;
                zzhg.zza(bArr2, i12, (byte) j11);
                return;
            }
            while ((j11 & (-128)) != 0) {
                try {
                    byte[] bArr3 = this.zzb;
                    int i13 = this.zze;
                    this.zze = i13 + 1;
                    bArr3[i13] = (byte) ((((int) j11) & BR.liveTagVisible) | 128);
                    j11 >>>= 7;
                } catch (IndexOutOfBoundsException e11) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.zze), Integer.valueOf(this.zzd), 1), e11);
                }
            }
            byte[] bArr4 = this.zzb;
            int i14 = this.zze;
            this.zze = i14 + 1;
            bArr4[i14] = (byte) j11;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdg
        public final void zza(byte[] bArr, int i11, int i12) throws IOException {
            zzc(bArr, i11, i12);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final void zza(String str) throws IOException {
            int i11 = this.zze;
            try {
                int iZzg = zzdw.zzg(str.length() * 3);
                int iZzg2 = zzdw.zzg(str.length());
                if (iZzg2 == iZzg) {
                    int i12 = i11 + iZzg2;
                    this.zze = i12;
                    int iZza = zzhj.zza(str, this.zzb, i12, zza());
                    this.zze = i11;
                    zzb((iZza - i11) - iZzg2);
                    this.zze = iZza;
                    return;
                }
                zzb(zzhj.zza(str));
                this.zze = zzhj.zza(str, this.zzb, this.zze, zza());
            } catch (zzhn e11) {
                this.zze = i11;
                zza(str, e11);
            } catch (IndexOutOfBoundsException e12) {
                throw new zzb(e12);
            }
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdw
        public final int zza() {
            return this.zzd - this.zze;
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static class zzb extends IOException {
        zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        zzb(Throwable th2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th2);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        zzb(String str, Throwable th2) {
            String strValueOf = String.valueOf(str);
            super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th2);
        }
    }

    private zzdw() {
    }

    public static zzdw zza(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public static int zzb(double d11) {
        return 8;
    }

    public static int zze(long j11) {
        int i11;
        if (((-128) & j11) == 0) {
            return 1;
        }
        if (j11 < 0) {
            return 10;
        }
        if (((-34359738368L) & j11) != 0) {
            j11 >>>= 28;
            i11 = 6;
        } else {
            i11 = 2;
        }
        if (((-2097152) & j11) != 0) {
            i11 += 2;
            j11 >>>= 14;
        }
        return (j11 & (-16384)) != 0 ? i11 + 1 : i11;
    }

    public static int zzf(int i11, int i12) {
        return zze(i11) + zzf(i12);
    }

    public static int zzg(int i11) {
        if ((i11 & (-128)) == 0) {
            return 1;
        }
        if ((i11 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i11) == 0) {
            return 3;
        }
        return (i11 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int zzh(long j11) {
        return 8;
    }

    public static int zzi(int i11) {
        return 4;
    }

    public static int zzj(int i11) {
        return 4;
    }

    public static int zzk(int i11, int i12) {
        return zze(i11) + zzf(i12);
    }

    @Deprecated
    public static int zzl(int i11) {
        return zzg(i11);
    }

    private static int zzm(int i11) {
        return (i11 >> 31) ^ (i11 << 1);
    }

    public abstract int zza();

    public abstract void zza(byte b11) throws IOException;

    public abstract void zza(int i11) throws IOException;

    public abstract void zza(int i11, int i12) throws IOException;

    public abstract void zza(int i11, long j11) throws IOException;

    public abstract void zza(int i11, zzdj zzdjVar) throws IOException;

    public abstract void zza(int i11, zzfv zzfvVar) throws IOException;

    abstract void zza(int i11, zzfv zzfvVar, zzgi zzgiVar) throws IOException;

    public abstract void zza(int i11, String str) throws IOException;

    public abstract void zza(int i11, boolean z11) throws IOException;

    public abstract void zza(long j11) throws IOException;

    public abstract void zza(zzdj zzdjVar) throws IOException;

    public abstract void zza(zzfv zzfvVar) throws IOException;

    public abstract void zza(String str) throws IOException;

    public abstract void zzb(int i11) throws IOException;

    public abstract void zzb(int i11, int i12) throws IOException;

    public abstract void zzb(int i11, zzdj zzdjVar) throws IOException;

    abstract void zzb(byte[] bArr, int i11, int i12) throws IOException;

    public final void zzc(int i11) throws IOException {
        zzb(zzm(i11));
    }

    public abstract void zzc(int i11, int i12) throws IOException;

    public abstract void zzc(int i11, long j11) throws IOException;

    public abstract void zzc(long j11) throws IOException;

    public abstract void zzd(int i11) throws IOException;

    public final void zzd(int i11, int i12) throws IOException {
        zzc(i11, zzm(i12));
    }

    public abstract void zze(int i11, int i12) throws IOException;

    public static int zzb(float f11) {
        return 4;
    }

    public static int zzc(int i11, zzdj zzdjVar) {
        int iZze = zze(i11);
        int iZza = zzdjVar.zza();
        return iZze + zzg(iZza) + iZza;
    }

    public static int zzd(int i11, long j11) {
        return zze(i11) + zze(j11);
    }

    public static int zze(int i11, long j11) {
        return zze(i11) + zze(j11);
    }

    public static int zzf(int i11, long j11) {
        return zze(i11) + zze(zzi(j11));
    }

    public static int zzg(long j11) {
        return 8;
    }

    public static int zzh(int i11, int i12) {
        return zze(i11) + zzg(zzm(i12));
    }

    private static long zzi(long j11) {
        return (j11 >> 63) ^ (j11 << 1);
    }

    public static int zzj(int i11, int i12) {
        return zze(i11) + 4;
    }

    public static int zzb(boolean z11) {
        return 1;
    }

    public static int zze(int i11) {
        return zzg(i11 << 3);
    }

    public static int zzg(int i11, int i12) {
        return zze(i11) + zzg(i12);
    }

    public static int zzi(int i11, int i12) {
        return zze(i11) + 4;
    }

    public static int zzk(int i11) {
        return zzf(i11);
    }

    public final void zza(int i11, float f11) throws IOException {
        zze(i11, Float.floatToRawIntBits(f11));
    }

    public static int zzd(int i11, zzdj zzdjVar) {
        return (zze(1) << 1) + zzg(2, i11) + zzc(3, zzdjVar);
    }

    public static int zzf(int i11) {
        if (i11 >= 0) {
            return zzg(i11);
        }
        return 10;
    }

    public static int zzg(int i11, long j11) {
        return zze(i11) + 8;
    }

    public static int zzh(int i11, long j11) {
        return zze(i11) + 8;
    }

    public final void zza(int i11, double d11) throws IOException {
        zzc(i11, Double.doubleToRawLongBits(d11));
    }

    public final void zzb(int i11, long j11) throws IOException {
        zza(i11, zzi(j11));
    }

    @Deprecated
    static int zzc(int i11, zzfv zzfvVar, zzgi zzgiVar) {
        int iZze = zze(i11) << 1;
        zzda zzdaVar = (zzda) zzfvVar;
        int iZzg = zzdaVar.zzg();
        if (iZzg == -1) {
            iZzg = zzgiVar.zzd(zzdaVar);
            zzdaVar.zza(iZzg);
        }
        return iZze + iZzg;
    }

    public static int zzf(long j11) {
        return zze(zzi(j11));
    }

    public static int zzh(int i11) {
        return zzg(zzm(i11));
    }

    public final void zza(float f11) throws IOException {
        zzd(Float.floatToRawIntBits(f11));
    }

    public final void zzb(long j11) throws IOException {
        zza(zzi(j11));
    }

    public static int zzb(int i11, float f11) {
        return zze(i11) + 4;
    }

    public final void zza(double d11) throws IOException {
        zzc(Double.doubleToRawLongBits(d11));
    }

    public static int zzb(int i11, double d11) {
        return zze(i11) + 8;
    }

    public static int zzd(long j11) {
        return zze(j11);
    }

    public final void zza(boolean z11) throws IOException {
        zza(z11 ? (byte) 1 : (byte) 0);
    }

    public static int zza(int i11, zzfa zzfaVar) {
        int iZze = zze(i11);
        int iZzb = zzfaVar.zzb();
        return iZze + zzg(iZzb) + iZzb;
    }

    public static int zzb(int i11, boolean z11) {
        return zze(i11) + 1;
    }

    public static int zzb(int i11, String str) {
        return zze(i11) + zzb(str);
    }

    static int zzb(int i11, zzfv zzfvVar, zzgi zzgiVar) {
        return zze(i11) + zza(zzfvVar, zzgiVar);
    }

    @Deprecated
    public static int zzc(zzfv zzfvVar) {
        return zzfvVar.zzj();
    }

    public static int zza(zzfa zzfaVar) {
        int iZzb = zzfaVar.zzb();
        return zzg(iZzb) + iZzb;
    }

    public static int zzb(int i11, zzfv zzfvVar) {
        return (zze(1) << 1) + zzg(2, i11) + zze(3) + zzb(zzfvVar);
    }

    static int zza(zzfv zzfvVar, zzgi zzgiVar) {
        zzda zzdaVar = (zzda) zzfvVar;
        int iZzg = zzdaVar.zzg();
        if (iZzg == -1) {
            iZzg = zzgiVar.zzd(zzdaVar);
            zzdaVar.zza(iZzg);
        }
        return zzg(iZzg) + iZzg;
    }

    public static int zzb(int i11, zzfa zzfaVar) {
        return (zze(1) << 1) + zzg(2, i11) + zza(3, zzfaVar);
    }

    public static int zzb(String str) {
        int length;
        try {
            length = zzhj.zza(str);
        } catch (zzhn unused) {
            length = str.getBytes(zzem.zza).length;
        }
        return zzg(length) + length;
    }

    final void zza(String str, zzhn zzhnVar) throws IOException {
        zzb.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhnVar);
        byte[] bytes = str.getBytes(zzem.zza);
        try {
            zzb(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (zzb e11) {
            throw e11;
        } catch (IndexOutOfBoundsException e12) {
            throw new zzb(e12);
        }
    }

    public static int zzb(zzdj zzdjVar) {
        int iZza = zzdjVar.zza();
        return zzg(iZza) + iZza;
    }

    public static int zzb(byte[] bArr) {
        int length = bArr.length;
        return zzg(length) + length;
    }

    public static int zzb(zzfv zzfvVar) {
        int iZzj = zzfvVar.zzj();
        return zzg(iZzj) + iZzj;
    }

    public final void zzb() {
        if (zza() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }
}
