package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.internal.mlkit_vision_common.zzek;
import com.j256.ormlite.stmt.query.SimpleComparison;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzcb {

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static final class zza extends zzek<zza, C0124zza> implements zzfx {
        private static final zzet<Integer, zzcz> zzd = new zzcc();
        private static final zza zze;
        private static volatile zzgf<zza> zzf;
        private zzeq zzc = zzek.zzk();

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_common.zzcb$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class C0124zza extends zzek.zzb<zza, C0124zza> implements zzfx {
            private C0124zza() {
                super(zza.zze);
            }

            /* synthetic */ C0124zza(zzca zzcaVar) {
                this();
            }
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.mlkit_vision_common.zzcc, com.google.android.gms.internal.mlkit_vision_common.zzet<java.lang.Integer, com.google.android.gms.internal.mlkit_vision_common.zzcz>] */
        static {
            zza zzaVar = new zza();
            zze = zzaVar;
            zzek.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzcb$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzca zzcaVar = null;
            switch (zzca.zza[i11 - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0124zza(zzcaVar);
                case 3:
                    return zzek.zza(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zzcz.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzgf<zza> zzgfVar = zzf;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zza.class) {
                            zzgf<zza> zzgfVar2 = zzf;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zze);
                                zzf = zzaVar;
                                r22 = zzaVar;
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

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static final class zzb extends zzek<zzb, C0125zzb> implements zzfx {
        private static final zzb zzj;
        private static volatile zzgf<zzb> zzk;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private boolean zzg;
        private boolean zzh;
        private float zzi;

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zza implements zzep {
            CLASSIFICATION_UNKNOWN(0),
            CLASSIFICATION_NONE(1),
            CLASSIFICATION_ALL(2);

            private static final zzeo<zza> zzd = new zzce();
            private final int zze;

            zza(int i11) {
                this.zze = i11;
            }

            public static zzer zzb() {
                return zzcd.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zze;
            }
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_common.zzcb$zzb$zzb, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class C0125zzb extends zzek.zzb<zzb, C0125zzb> implements zzfx {
            private C0125zzb() {
                super(zzb.zzj);
            }

            /* synthetic */ C0125zzb(zzca zzcaVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zzc implements zzep {
            LANDMARK_UNKNOWN(0),
            LANDMARK_NONE(1),
            LANDMARK_ALL(2),
            LANDMARK_CONTOUR(3);

            private static final zzeo<zzc> zze = new zzcf();
            private final int zzf;

            zzc(int i11) {
                this.zzf = i11;
            }

            public static zzer zzb() {
                return zzcg.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zzf;
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zzd implements zzep {
            MODE_UNKNOWN(0),
            MODE_ACCURATE(1),
            MODE_FAST(2),
            MODE_SELFIE(3);

            private static final zzeo<zzd> zze = new zzci();
            private final int zzf;

            zzd(int i11) {
                this.zzf = i11;
            }

            public static zzer zzb() {
                return zzch.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zzf;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzj = zzbVar;
            zzek.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzcb$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzca zzcaVar = null;
            switch (zzca.zza[i11 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new C0125zzb(zzcaVar);
                case 3:
                    return zzek.zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", zzd.zzb(), "zze", zzc.zzb(), "zzf", zza.zzb(), "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzgf<zzb> zzgfVar = zzk;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzb.class) {
                            zzgf<zzb> zzgfVar2 = zzk;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzj);
                                zzk = zzaVar;
                                r22 = zzaVar;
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
