package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.internal.mlkit_vision_common.zzek;
import com.j256.ormlite.stmt.query.SimpleComparison;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzhx {

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static final class zzc extends zzek<zzc, zzb> implements zzfx {
        private static final zzc zzm;
        private static volatile zzgf<zzc> zzn;
        private int zzc;
        private int zzd;
        private int zze;
        private zza zzh;
        private zzd zzi;
        private int zzj;
        private int zzl;
        private String zzf = "";
        private String zzg = "";
        private zzes<zzg> zzk = zzek.zzl();

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zza implements zzep {
            UNKNOWN_ACTION(0),
            INITIALIZATION(1),
            COMPILATION(2),
            EXECUTION(3),
            TEARDOWN(4);

            private static final zzeo<zza> zzf = new zzia();
            private final int zzg;

            zza(int i11) {
                this.zzg = i11;
            }

            public static zzer zzb() {
                return zzib.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zzg;
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zzb extends zzek.zzb<zzc, zzb> implements zzfx {
            private zzb() {
                super(zzc.zzm);
            }

            /* synthetic */ zzb(zzhw zzhwVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zze implements zzep {
            UNKNOWN_STATUS(0),
            COMPLETED_EVENT(1),
            MISSING_END_EVENT(2),
            HANG(3),
            ABANDONED_FROM_HANG(4),
            FORCED_CRASH_FROM_HANG(5);

            private static final zzeo<zze> zzg = new zzic();
            private final int zzh;

            zze(int i11) {
                this.zzh = i11;
            }

            public static zzer zzb() {
                return zzie.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zze.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzh + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zzh;
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzm = zzcVar;
            zzek.zza((Class<zzc>) zzc.class, zzcVar);
        }

        private zzc() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzc>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zzb(zzhwVar);
                case 3:
                    return zzek.zza(zzm, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007င\u0006\b\u001b\tင\u0007", new Object[]{"zzc", "zzd", zza.zzb(), "zze", zze.zzb(), "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzg.class, "zzl"});
                case 4:
                    return zzm;
                case 5:
                    zzgf<zzc> zzgfVar = zzn;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzc.class) {
                            zzgf<zzc> zzgfVar2 = zzn;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzm);
                                zzn = zzaVar;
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

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_common.zzhx$zzc$zzc, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class C0127zzc extends zzek<C0127zzc, zza> implements zzfx {
            private static final C0127zzc zzf;
            private static volatile zzgf<C0127zzc> zzg;
            private int zzc;
            private int zzd;
            private int zze;

            /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_common.zzhx$zzc$zzc$zza */
            /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
            public static final class zza extends zzek.zzb<C0127zzc, zza> implements zzfx {
                private zza() {
                    super(C0127zzc.zzf);
                }

                /* synthetic */ zza(zzhw zzhwVar) {
                    this();
                }
            }

            static {
                C0127zzc c0127zzc = new C0127zzc();
                zzf = c0127zzc;
                zzek.zza((Class<C0127zzc>) C0127zzc.class, c0127zzc);
            }

            private C0127zzc() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzc$zzc>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
            protected final Object zza(int i11, Object obj, Object obj2) {
                ?? r22;
                zzhw zzhwVar = null;
                switch (zzhw.zza[i11 - 1]) {
                    case 1:
                        return new C0127zzc();
                    case 2:
                        return new zza(zzhwVar);
                    case 3:
                        return zzek.zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
                    case 4:
                        return zzf;
                    case 5:
                        zzgf<C0127zzc> zzgfVar = zzg;
                        Object obj3 = zzgfVar;
                        if (zzgfVar == null) {
                            synchronized (C0127zzc.class) {
                                zzgf<C0127zzc> zzgfVar2 = zzg;
                                r22 = zzgfVar2;
                                if (zzgfVar2 == null) {
                                    ?? zzaVar = new zzek.zza(zzf);
                                    zzg = zzaVar;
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
        public static final class zzd extends zzek<zzd, zza> implements zzfx {
            private static final zzd zzg;
            private static volatile zzgf<zzd> zzh;
            private int zzc;
            private C0127zzc zzd;
            private C0127zzc zze;
            private boolean zzf;

            /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
            public static final class zza extends zzek.zzb<zzd, zza> implements zzfx {
                private zza() {
                    super(zzd.zzg);
                }

                /* synthetic */ zza(zzhw zzhwVar) {
                    this();
                }
            }

            static {
                zzd zzdVar = new zzd();
                zzg = zzdVar;
                zzek.zza((Class<zzd>) zzd.class, zzdVar);
            }

            private zzd() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzc$zzd>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
            protected final Object zza(int i11, Object obj, Object obj2) {
                ?? r22;
                zzhw zzhwVar = null;
                switch (zzhw.zza[i11 - 1]) {
                    case 1:
                        return new zzd();
                    case 2:
                        return new zza(zzhwVar);
                    case 3:
                        return zzek.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002", new Object[]{"zzc", "zzd", "zze", "zzf"});
                    case 4:
                        return zzg;
                    case 5:
                        zzgf<zzd> zzgfVar = zzh;
                        Object obj3 = zzgfVar;
                        if (zzgfVar == null) {
                            synchronized (zzd.class) {
                                zzgf<zzd> zzgfVar2 = zzh;
                                r22 = zzgfVar2;
                                if (zzgfVar2 == null) {
                                    ?? zzaVar = new zzek.zza(zzg);
                                    zzh = zzaVar;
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

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static final class zzi extends zzek<zzi, zza> implements zzfx {
        private static final zzi zzd;
        private static volatile zzgf<zzi> zze;
        private zzes<zzb> zzc = zzek.zzl();

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzi, zza> implements zzfx {
            private zza() {
                super(zzi.zzd);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzi zziVar = new zzi();
            zzd = zziVar;
            zzek.zza((Class<zzi>) zzi.class, zziVar);
        }

        private zzi() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzi>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", zzb.class});
                case 4:
                    return zzd;
                case 5:
                    zzgf<zzi> zzgfVar = zze;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzi.class) {
                            zzgf<zzi> zzgfVar2 = zze;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzd);
                                zze = zzaVar;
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

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zzb extends zzek<zzb, zza> implements zzfx {
            private static final zzb zzh;
            private static volatile zzgf<zzb> zzi;
            private int zzc;
            private int zze;
            private long zzg;
            private String zzd = "";
            private String zzf = "";

            /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
            public static final class zza extends zzek.zzb<zzb, zza> implements zzfx {
                private zza() {
                    super(zzb.zzh);
                }

                /* synthetic */ zza(zzhw zzhwVar) {
                    this();
                }
            }

            static {
                zzb zzbVar = new zzb();
                zzh = zzbVar;
                zzek.zza((Class<zzb>) zzb.class, zzbVar);
            }

            private zzb() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzi$zzb>] */
            /* JADX WARN: Type inference failed for: r2v17 */
            /* JADX WARN: Type inference failed for: r2v18 */
            @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
            protected final Object zza(int i11, Object obj, Object obj2) {
                ?? r22;
                zzhw zzhwVar = null;
                switch (zzhw.zza[i11 - 1]) {
                    case 1:
                        return new zzb();
                    case 2:
                        return new zza(zzhwVar);
                    case 3:
                        return zzek.zza(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003ဈ\u0002\u0004ဂ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
                    case 4:
                        return zzh;
                    case 5:
                        zzgf<zzb> zzgfVar = zzi;
                        Object obj3 = zzgfVar;
                        if (zzgfVar == null) {
                            synchronized (zzb.class) {
                                zzgf<zzb> zzgfVar2 = zzi;
                                r22 = zzgfVar2;
                                if (zzgfVar2 == null) {
                                    ?? zzaVar = new zzek.zza(zzh);
                                    zzi = zzaVar;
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

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static final class zzb extends zzek<zzb, zza> implements zzfx {
        private static final zzb zzn;
        private static volatile zzgf<zzb> zzo;
        private int zzc;
        private int zzd;
        private String zze = "";
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";
        private String zzm = "";

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzb, zza> implements zzfx {
            private zza() {
                super(zzb.zzn);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzn = zzbVar;
            zzek.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzb>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzn, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဈ\u0007\tဈ\b\nဈ\t", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
                case 4:
                    return zzn;
                case 5:
                    zzgf<zzb> zzgfVar = zzo;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzb.class) {
                            zzgf<zzb> zzgfVar2 = zzo;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzn);
                                zzo = zzaVar;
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
    public static final class zzd extends zzek<zzd, zza> implements zzfx {
        private static final zzd zzk;
        private static volatile zzgf<zzd> zzl;
        private int zzc;
        private int zzg;
        private int zzh;
        private int zzj;
        private String zzd = "";
        private String zze = "";
        private String zzf = "";
        private String zzi = "";

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzd, zza> implements zzfx {
            private zza() {
                super(zzd.zzk);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzk = zzdVar;
            zzek.zza((Class<zzd>) zzd.class, zzdVar);
        }

        private zzd() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzd>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzk, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004င\u0003\u0005င\u0004\u0006ဈ\u0005\u0007င\u0006", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzk;
                case 5:
                    zzgf<zzd> zzgfVar = zzl;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzd.class) {
                            zzgf<zzd> zzgfVar2 = zzl;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzk);
                                zzl = zzaVar;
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
    public static final class zze extends zzek<zze, zza> implements zzfx {
        private static final zze zze;
        private static volatile zzgf<zze> zzf;
        private int zzc;
        private int zzd;

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zze, zza> implements zzfx {
            private zza() {
                super(zze.zze);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zze zzeVar = new zze();
            zze = zzeVar;
            zzek.zza((Class<zze>) zze.class, zzeVar);
        }

        private zze() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zze>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzc", "zzd"});
                case 4:
                    return zze;
                case 5:
                    zzgf<zze> zzgfVar = zzf;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zze.class) {
                            zzgf<zze> zzgfVar2 = zzf;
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
    public static final class zzg extends zzek<zzg, zza> implements zzfx {
        private static final zzg zzd;
        private static volatile zzgf<zzg> zze;
        private zzeq zzc = zzek.zzk();

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzg, zza> implements zzfx {
            private zza() {
                super(zzg.zzd);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzg zzgVar = new zzg();
            zzd = zzgVar;
            zzek.zza((Class<zzg>) zzg.class, zzgVar);
        }

        private zzg() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzg>] */
        /* JADX WARN: Type inference failed for: r1v16 */
        /* JADX WARN: Type inference failed for: r1v17 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r12;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0016", new Object[]{"zzc"});
                case 4:
                    return zzd;
                case 5:
                    zzgf<zzg> zzgfVar = zze;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzg.class) {
                            zzgf<zzg> zzgfVar2 = zze;
                            r12 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzd);
                                zze = zzaVar;
                                r12 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r12;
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
    public static final class zzh extends zzek<zzh, zza> implements zzfx {
        private static final zzh zzf;
        private static volatile zzgf<zzh> zzg;
        private int zzc;
        private String zzd = "";
        private int zze;

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzh, zza> implements zzfx {
            private zza() {
                super(zzh.zzf);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzf = zzhVar;
            zzek.zza((Class<zzh>) zzh.class, zzhVar);
        }

        private zzh() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzh>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001", new Object[]{"zzc", "zzd", "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzgf<zzh> zzgfVar = zzg;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzh.class) {
                            zzgf<zzh> zzgfVar2 = zzg;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzf);
                                zzg = zzaVar;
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
    public static final class zza extends zzek<zza, C0126zza> implements zzfx {
        private static final zza zzf;
        private static volatile zzgf<zza> zzg;
        private int zzc;
        private int zzd;
        private zzj zze;

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_common.zzhx$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class C0126zza extends zzek.zzb<zza, C0126zza> implements zzfx {
            private C0126zza() {
                super(zza.zzf);
            }

            /* synthetic */ C0126zza(zzhw zzhwVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zzb implements zzep {
            UNKNOWN_ENGINE(0),
            TFLITE(1);

            private static final zzeo<zzb> zzc = new zzhy();
            private final int zzd;

            zzb(int i11) {
                this.zzd = i11;
            }

            public static zzer zzb() {
                return zzhz.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zzd;
            }
        }

        static {
            zza zzaVar = new zza();
            zzf = zzaVar;
            zzek.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zza>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0126zza(zzhwVar);
                case 3:
                    return zzek.zza(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001", new Object[]{"zzc", "zzd", zzb.zzb(), "zze"});
                case 4:
                    return zzf;
                case 5:
                    zzgf<zza> zzgfVar = zzg;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zza.class) {
                            zzgf<zza> zzgfVar2 = zzg;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzf);
                                zzg = zzaVar;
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
    public static final class zzj extends zzek<zzj, zza> implements zzfx {
        private static final zzj zzg;
        private static volatile zzgf<zzj> zzh;
        private int zzc;
        private int zzd;
        private zzh zze;
        private zze zzf;

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzj, zza> implements zzfx {
            private zza() {
                super(zzj.zzg);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public enum zzb implements zzep {
            DELEGATE_NONE(0),
            NNAPI(1),
            GPU(2),
            HEXAGON(3);

            private static final zzeo<zzb> zze = new zzih();
            private final int zzf;

            zzb(int i11) {
                this.zzf = i11;
            }

            public static zzer zzb() {
                return zzii.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_common.zzep
            public final int zza() {
                return this.zzf;
            }
        }

        static {
            zzj zzjVar = new zzj();
            zzg = zzjVar;
            zzek.zza((Class<zzj>) zzj.class, zzjVar);
        }

        private zzj() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v13 */
        /* JADX WARN: Type inference failed for: r2v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzj>] */
        /* JADX WARN: Type inference failed for: r2v17 */
        /* JADX WARN: Type inference failed for: r2v18 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzc", "zzd", zzb.zzb(), "zze", "zzf"});
                case 4:
                    return zzg;
                case 5:
                    zzgf<zzj> zzgfVar = zzh;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzj.class) {
                            zzgf<zzj> zzgfVar2 = zzh;
                            r22 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzg);
                                zzh = zzaVar;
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
    public static final class zzk extends zzek.zzc<zzk, zza> {
        private static final zzk zze;
        private static volatile zzgf<zzk> zzf;
        private byte zzd = 2;

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzd<zzk, zza> {
            private zza() {
                super(zzk.zze);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzk zzkVar = new zzk();
            zze = zzkVar;
            zzek.zza((Class<zzk>) zzk.class, zzkVar);
        }

        private zzk() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v12 */
        /* JADX WARN: Type inference failed for: r2v13, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzk>] */
        /* JADX WARN: Type inference failed for: r2v18 */
        /* JADX WARN: Type inference failed for: r2v19 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r22;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zze, "\u0001\u0000", (Object[]) null);
                case 4:
                    return zze;
                case 5:
                    zzgf<zzk> zzgfVar = zzf;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzk.class) {
                            zzgf<zzk> zzgfVar2 = zzf;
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
                    return Byte.valueOf(this.zzd);
                case 7:
                    this.zzd = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static final class zzf extends zzek<zzf, zza> implements zzfx {
        private static final zzf zzo;
        private static volatile zzgf<zzf> zzp;
        private int zzc;
        private zzb zzd;
        private zzi zze;
        private zzd zzf;
        private int zzg;
        private zzc zzh;
        private zzk zzi;
        private long zzj;
        private long zzk;
        private boolean zzl;
        private int zzm;
        private byte zzn = 2;

        /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
        public static final class zza extends zzek.zzb<zzf, zza> implements zzfx {
            private zza() {
                super(zzf.zzo);
            }

            /* synthetic */ zza(zzhw zzhwVar) {
                this();
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzo = zzfVar;
            zzek.zza((Class<zzf>) zzf.class, zzfVar);
        }

        private zzf() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v13 */
        /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.gms.internal.mlkit_vision_common.zzek$zza, com.google.android.gms.internal.mlkit_vision_common.zzgf<com.google.android.gms.internal.mlkit_vision_common.zzhx$zzf>] */
        /* JADX WARN: Type inference failed for: r3v19 */
        /* JADX WARN: Type inference failed for: r3v20 */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek
        protected final Object zza(int i11, Object obj, Object obj2) {
            ?? r32;
            zzhw zzhwVar = null;
            switch (zzhw.zza[i11 - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza(zzhwVar);
                case 3:
                    return zzek.zza(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0001\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဌ\u0003\u0004ဉ\u0004\u0005ᐉ\u0005\u0006ဂ\u0006\u0007ဂ\u0007\bဇ\b\tင\t\nဉ\u0002", new Object[]{"zzc", "zzd", "zze", "zzg", zzid.zzb(), "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzf"});
                case 4:
                    return zzo;
                case 5:
                    zzgf<zzf> zzgfVar = zzp;
                    Object obj3 = zzgfVar;
                    if (zzgfVar == null) {
                        synchronized (zzf.class) {
                            zzgf<zzf> zzgfVar2 = zzp;
                            r32 = zzgfVar2;
                            if (zzgfVar2 == null) {
                                ?? zzaVar = new zzek.zza(zzo);
                                zzp = zzaVar;
                                r32 = zzaVar;
                            }
                            break;
                        }
                        obj3 = r32;
                    }
                    return obj3;
                case 6:
                    return Byte.valueOf(this.zzn);
                case 7:
                    this.zzn = (byte) (obj == null ? 0 : 1);
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }
}
