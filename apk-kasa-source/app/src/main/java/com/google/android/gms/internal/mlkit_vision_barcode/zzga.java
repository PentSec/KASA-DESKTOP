package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.mlkit_vision_barcode.zzga;
import com.google.android.gms.internal.mlkit_vision_barcode.zzga.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzga<MessageType extends zzga<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzer<MessageType, BuilderType> {
    private static Map<Object, zzga<?, ?>> zzd = new ConcurrentHashMap();
    protected zzis zzb = zzis.zza();
    private int zzc = -1;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static class zza<T extends zzga<T, ?>> extends zzes<T> {
        private final T zza;

        public zza(T t11) {
            this.zza = t11;
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzd<MessageType, BuilderType>> extends zzga<MessageType, BuilderType> implements zzhm {
        protected zzfs<zzf> zzc = zzfs.zza();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static abstract class zzd<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzd<MessageType, BuilderType>> extends zzb<MessageType, BuilderType> implements zzhm {
        protected zzd(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzga.zzb
        protected void zzc() {
            super.zzc();
            MessageType messagetype = this.zza;
            ((zzc) messagetype).zzc = (zzfs) ((zzc) messagetype).zzc.clone();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzga.zzb
        /* JADX INFO: renamed from: zzd */
        public /* synthetic */ zzga zzf() {
            return (zzc) zzf();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzga.zzb, com.google.android.gms.internal.mlkit_vision_barcode.zzhn
        public /* synthetic */ zzhk zzf() {
            if (this.zzb) {
                return (zzc) this.zza;
            }
            ((zzc) this.zza).zzc.zzb();
            return (zzc) super.zzf();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public enum zze {
        public static final int zza = 1;
        public static final int zzb = 2;
        public static final int zzc = 3;
        public static final int zzd = 4;
        public static final int zze = 5;
        public static final int zzf = 6;
        public static final int zzg = 7;
        public static final int zzh = 1;
        public static final int zzi = 2;
        public static final int zzj = 1;
        public static final int zzk = 2;
        private static final /* synthetic */ int[] zzl = {1, 2, 3, 4, 5, 6, 7};
        private static final /* synthetic */ int[] zzm = {1, 2};
        private static final /* synthetic */ int[] zzn = {1, 2};

        public static int[] zza() {
            return (int[]) zzl.clone();
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    static final class zzf implements zzfu<zzf> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final zzjh zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final zzjk zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final zzhn zza(zzhn zzhnVar, zzhk zzhkVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzfu
        public final zzhq zza(zzhq zzhqVar, zzhq zzhqVar2) {
            throw new NoSuchMethodError();
        }
    }

    protected static zzgj zzk() {
        return zzgd.zzd();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.mlkit_vision_barcode.zzfy, com.google.android.gms.internal.mlkit_vision_barcode.zzgg] */
    protected static zzgg zzl() {
        return zzfy.zzd();
    }

    protected static <E> zzgl<E> zzm() {
        return zzhz.zzd();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzhw.zza().zza(this).zza(this, (zzga) obj);
        }
        return false;
    }

    public int hashCode() {
        int i11 = this.zza;
        if (i11 != 0) {
            return i11;
        }
        int iZza = zzhw.zza().zza(this).zza(this);
        this.zza = iZza;
        return iZza;
    }

    public String toString() {
        return zzhp.zza(this, super.toString());
    }

    protected final <MessageType extends zzga<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zza(MessageType messagetype) {
        return (BuilderType) zzh().zza((zzga) messagetype);
    }

    protected abstract Object zza(int i11, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final int zzg() {
        return this.zzc;
    }

    protected final <MessageType extends zzga<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzh() {
        return (BuilderType) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhm
    public final boolean zzi() {
        return zza(this, true);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhk
    public final int zzj() {
        if (this.zzc == -1) {
            this.zzc = zzhw.zza().zza(this).zzb(this);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhk
    public final /* synthetic */ zzhn zzn() {
        zzb zzbVar = (zzb) zza(zze.zze, (Object) null, (Object) null);
        zzbVar.zza(this);
        return zzbVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhm
    public final /* synthetic */ zzhk zzo() {
        return (zzga) zza(zze.zzf, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzer
    final void zza(int i11) {
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhk
    public final void zza(zzfn zzfnVar) throws IOException {
        zzhw.zza().zza(this).zza(this, zzfp.zza(zzfnVar));
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@16.1.0 */
    public static abstract class zzb<MessageType extends zzga<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzeq<MessageType, BuilderType> {
        protected MessageType zza;
        protected boolean zzb = false;
        private final MessageType zzc;

        protected zzb(MessageType messagetype) {
            this.zzc = messagetype;
            this.zza = (MessageType) messagetype.zza(zze.zzd, null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeq
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzc.zza(zze.zze, null, null);
            zzbVar.zza((zzga) zzf());
            return zzbVar;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeq
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb) {
                zzc();
                this.zzb = false;
            }
            zza(this.zza, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzeq
        /* JADX INFO: renamed from: zzb */
        public final /* synthetic */ zzeq clone() {
            return (zzb) clone();
        }

        protected void zzc() {
            MessageType messagetype = (MessageType) this.zza.zza(zze.zzd, null, null);
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhn
        /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public MessageType zzf() {
            if (this.zzb) {
                return this.zza;
            }
            MessageType messagetype = this.zza;
            zzhw.zza().zza(messagetype).zzc(messagetype);
            this.zzb = true;
            return this.zza;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhn
        /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
        public final MessageType zzg() {
            MessageType messagetype = (MessageType) zzf();
            if (messagetype.zzi()) {
                return messagetype;
            }
            throw new zziq(messagetype);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhm
        public final boolean zzi() {
            return zzga.zza(this.zza, false);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzhm
        public final /* synthetic */ zzhk zzo() {
            return this.zzc;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzhw.zza().zza(messagetype).zzb(messagetype, messagetype2);
        }
    }

    static <T extends zzga<?, ?>> T zza(Class<T> cls) {
        zzga<?, ?> zzgaVar = zzd.get(cls);
        if (zzgaVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgaVar = zzd.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (zzgaVar == null) {
            zzgaVar = (T) ((zzga) zziz.zza(cls)).zza(zze.zzf, (Object) null, (Object) null);
            if (zzgaVar != null) {
                zzd.put(cls, zzgaVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) zzgaVar;
    }

    protected static <T extends zzga<?, ?>> void zza(Class<T> cls, T t11) {
        zzd.put(cls, t11);
    }

    protected static Object zza(zzhk zzhkVar, String str, Object[] objArr) {
        return new zzhy(zzhkVar, str, objArr);
    }

    static Object zza(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e11) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e11);
        } catch (InvocationTargetException e12) {
            Throwable cause = e12.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    protected static final <T extends zzga<T, ?>> boolean zza(T t11, boolean z11) {
        byte bByteValue = ((Byte) t11.zza(zze.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzd = zzhw.zza().zza(t11).zzd(t11);
        if (z11) {
            t11.zza(zze.zzb, zZzd ? t11 : null, null);
        }
        return zZzd;
    }

    protected static zzgj zza(zzgj zzgjVar) {
        int size = zzgjVar.size();
        return zzgjVar.zza(size == 0 ? 10 : size << 1);
    }
}
