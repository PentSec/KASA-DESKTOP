package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import com.j256.ormlite.stmt.query.SimpleComparison;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class zzdv {

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static final class zza extends zzga<zza, C0119zza> implements zzhm {
        private static final zzgi<Integer, zzen> zzd = new zzdw();
        private static final zza zze;
        private static volatile zzhu<zza> zzf;
        private zzgj zzc = zzga.zzk();

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode.zzdv$zza$zza, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
        public static final class C0119zza extends zzga.zzb<zza, C0119zza> implements zzhm {
            private C0119zza() {
                super(zza.zze);
            }

            public final C0119zza zza(Iterable<? extends zzen> iterable) {
                if (this.zzb) {
                    zzc();
                    this.zzb = false;
                }
                ((zza) this.zza).zza(iterable);
                return this;
            }

            /* synthetic */ C0119zza(zzdu zzduVar) {
                this();
            }
        }

        static {
            zza zzaVar = new zza();
            zze = zzaVar;
            zzga.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void zza(Iterable<? extends zzen> iterable) {
            zzgj zzgjVar = this.zzc;
            if (!zzgjVar.zza()) {
                this.zzc = zzga.zza(zzgjVar);
            }
            Iterator<? extends zzen> it = iterable.iterator();
            while (it.hasNext()) {
                this.zzc.zzd(it.next().zza());
            }
        }

        public static C0119zza zza() {
            return zze.zzh();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzga
        protected final Object zza(int i11, Object obj, Object obj2) {
            zzdu zzduVar = null;
            switch (zzdu.zza[i11 - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0119zza(zzduVar);
                case 3:
                    return zzga.zza(zze, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001e", new Object[]{"zzc", zzen.zzb()});
                case 4:
                    return zze;
                case 5:
                    zzhu<zza> zzaVar = zzf;
                    if (zzaVar == null) {
                        synchronized (zza.class) {
                            zzaVar = zzf;
                            if (zzaVar == null) {
                                zzaVar = new zzga.zza<>(zze);
                                zzf = zzaVar;
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static final class zzb extends zzga<zzb, C0120zzb> implements zzhm {
        private static final zzb zzj;
        private static volatile zzhu<zzb> zzk;
        private int zzc;
        private int zzd;
        private int zze;
        private int zzf;
        private boolean zzg;
        private boolean zzh;
        private float zzi;

        /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
        public enum zza implements zzgf {
            CLASSIFICATION_UNKNOWN(0),
            CLASSIFICATION_NONE(1),
            CLASSIFICATION_ALL(2);

            private static final zzge<zza> zzd = new zzdy();
            private final int zze;

            zza(int i11) {
                this.zze = i11;
            }

            public static zzgh zzb() {
                return zzdx.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zza.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zze + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgf
            public final int zza() {
                return this.zze;
            }
        }

        /* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode.zzdv$zzb$zzb, reason: collision with other inner class name */
        /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
        public static final class C0120zzb extends zzga.zzb<zzb, C0120zzb> implements zzhm {
            private C0120zzb() {
                super(zzb.zzj);
            }

            /* synthetic */ C0120zzb(zzdu zzduVar) {
                this();
            }
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
        public enum zzc implements zzgf {
            LANDMARK_UNKNOWN(0),
            LANDMARK_NONE(1),
            LANDMARK_ALL(2),
            LANDMARK_CONTOUR(3);

            private static final zzge<zzc> zze = new zzdz();
            private final int zzf;

            zzc(int i11) {
                this.zzf = i11;
            }

            public static zzgh zzb() {
                return zzea.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzc.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgf
            public final int zza() {
                return this.zzf;
            }
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
        public enum zzd implements zzgf {
            MODE_UNKNOWN(0),
            MODE_ACCURATE(1),
            MODE_FAST(2),
            MODE_SELFIE(3);

            private static final zzge<zzd> zze = new zzec();
            private final int zzf;

            zzd(int i11) {
                this.zzf = i11;
            }

            public static zzgh zzb() {
                return zzeb.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return SimpleComparison.LESS_THAN_OPERATION + zzd.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzf + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzgf
            public final int zza() {
                return this.zzf;
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzj = zzbVar;
            zzga.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzga
        protected final Object zza(int i11, Object obj, Object obj2) {
            zzdu zzduVar = null;
            switch (zzdu.zza[i11 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new C0120zzb(zzduVar);
                case 3:
                    return zzga.zza(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", zzd.zzb(), "zze", zzc.zzb(), "zzf", zza.zzb(), "zzg", "zzh", "zzi"});
                case 4:
                    return zzj;
                case 5:
                    zzhu<zzb> zzaVar = zzk;
                    if (zzaVar == null) {
                        synchronized (zzb.class) {
                            zzaVar = zzk;
                            if (zzaVar == null) {
                                zzaVar = new zzga.zza<>(zzj);
                                zzk = zzaVar;
                            }
                            break;
                        }
                    }
                    return zzaVar;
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
