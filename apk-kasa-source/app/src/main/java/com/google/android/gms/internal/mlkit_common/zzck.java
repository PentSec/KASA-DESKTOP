package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzez;
import com.j256.ormlite.stmt.query.SimpleComparison;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzck {

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static final class zza extends zzez<zza, C0110zza> implements zzgj {
        private static final zzff<Integer, zzdm> zzd = new zzcl();
        private static final zza zze;
        private static volatile zzgr<zza> zzf;
        private zzfg zzc = zzez.zzk();

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.zzck$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
        public static final class C0110zza extends zzez.zza<zza, C0110zza> implements zzgj {
            private C0110zza() {
                super(zza.zze);
            }

            /* synthetic */ C0110zza(zzcj zzcjVar) {
                this();
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.mlkit_common.zzcl, com.google.android.gms.internal.mlkit_common.zzff<java.lang.Integer, com.google.android.gms.internal.mlkit_common.zzdm>] */
        static {
            zza zzaVar = new zza();
            zze = zzaVar;
            zzez.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_common.zzez$zzc, com.google.android.gms.internal.mlkit_common.zzgr<com.google.android.gms.internal.mlkit_common.zzck$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_common.zzez
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzcj zzcjVar = null;
            switch (zzcj.zza[i11 - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0110zza(zzcjVar);
                case 3:
                    return zzez.zza(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zzdm.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzgr<zza> zzgrVar = zzf;
                    Object obj3 = zzgrVar;
                    if (zzgrVar == null) {
                        synchronized (zza.class) {
                            zzgr<zza> zzgrVar2 = zzf;
                            r22 = zzgrVar2;
                            if (zzgrVar2 == null) {
                                ?? zzcVar = new zzez.zzc(zze);
                                zzf = zzcVar;
                                r22 = zzcVar;
                            }
                            break;
                        }
                        obj3 = r22;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static final class zzb extends zzez<zzb, C0111zzb> implements zzgj {
        private static final zzb zzj;
        private static volatile zzgr<zzb> zzk;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private boolean zzg;
        private boolean zzh;
        private float zzi;

        /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
        public enum zza implements zzfb {
            CLASSIFICATION_UNKNOWN(0),
            CLASSIFICATION_NONE(1),
            CLASSIFICATION_ALL(2);

            private static final zzfe<zza> zzd = new zzcn();
            private final int zze;

            zza(int i11) {
                this.zze = i11;
            }

            public static zzfd zzb() {
                return zzcm.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_common.zzfb
            public final int zza() {
                return this.zze;
            }
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_common.zzck$zzb$zzb, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
        public static final class C0111zzb extends zzez.zza<zzb, C0111zzb> implements zzgj {
            private C0111zzb() {
                super(zzb.zzj);
            }

            /* synthetic */ C0111zzb(zzcj zzcjVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
        public enum zzc implements zzfb {
            LANDMARK_UNKNOWN(0),
            LANDMARK_NONE(1),
            LANDMARK_ALL(2),
            LANDMARK_CONTOUR(3);

            private static final zzfe<zzc> zze = new zzco();
            private final int zzf;

            zzc(int i11) {
                this.zzf = i11;
            }

            public static zzfd zzb() {
                return zzcp.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_common.zzfb
            public final int zza() {
                return this.zzf;
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
        public enum zzd implements zzfb {
            MODE_UNKNOWN(0),
            MODE_ACCURATE(1),
            MODE_FAST(2),
            MODE_SELFIE(3);

            private static final zzfe<zzd> zze = new zzcr();
            private final int zzf;

            zzd(int i11) {
                this.zzf = i11;
            }

            public static zzfd zzb() {
                return zzcq.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_common.zzfb
            public final int zza() {
                return this.zzf;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzj = zzbVar;
            zzez.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_common.zzez$zzc, com.google.android.gms.internal.mlkit_common.zzgr<com.google.android.gms.internal.mlkit_common.zzck$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_common.zzez
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzcj zzcjVar = null;
            switch (zzcj.zza[i11 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new C0111zzb(zzcjVar);
                case 3:
                    return zzez.zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", zzd.zzb(), "zze", zzc.zzb(), "zzf", zza.zzb(), "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzgr<zzb> zzgrVar = zzk;
                    Object obj3 = zzgrVar;
                    if (zzgrVar == null) {
                        synchronized (zzb.class) {
                            zzgr<zzb> zzgrVar2 = zzk;
                            r22 = zzgrVar2;
                            if (zzgrVar2 == null) {
                                ?? zzcVar = new zzez.zzc(zzj);
                                zzk = zzcVar;
                                r22 = zzcVar;
                            }
                            break;
                        }
                        obj3 = r22;
                    }
                    return obj3;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
