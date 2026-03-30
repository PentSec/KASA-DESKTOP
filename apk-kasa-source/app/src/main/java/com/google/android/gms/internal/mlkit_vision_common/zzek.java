package com.google.android.gms.internal.mlkit_vision_common;

import com.google.android.gms.internal.mlkit_vision_common.zzek;
import com.google.android.gms.internal.mlkit_vision_common.zzek.zzb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzek<MessageType extends zzek<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzda<MessageType, BuilderType> {
    private static Map<Object, zzek<?, ?>> zzd = new ConcurrentHashMap();
    protected zzhd zzb = zzhd.zza();
    private int zzc = -1;

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static class zza<T extends zzek<T, ?>> extends zzdf<T> {
        private final T zza;

        public zza(T t11) {
            this.zza = t11;
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static abstract class zzc<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzd<MessageType, BuilderType>> extends zzek<MessageType, BuilderType> implements zzfx {
        protected zzef<zzf> zzc = zzef.zza();
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static abstract class zzd<MessageType extends zzc<MessageType, BuilderType>, BuilderType extends zzd<MessageType, BuilderType>> extends zzb<MessageType, BuilderType> implements zzfx {
        protected zzd(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek.zzb
        protected void zzc() {
            super.zzc();
            MessageType messagetype = this.zza;
            ((zzc) messagetype).zzc = (zzef) ((zzc) messagetype).zzc.clone();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek.zzb
        /* JADX INFO: renamed from: zzd */
        public /* synthetic */ zzek zzf() {
            return (zzc) zzf();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzek.zzb, com.google.android.gms.internal.mlkit_vision_common.zzfu
        public /* synthetic */ zzfv zzf() {
            if (this.zzb) {
                return (zzc) this.zza;
            }
            ((zzc) this.zza).zzc.zzb();
            return (zzc) super.zzf();
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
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

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    static final class zzf implements zzeh<zzf> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final zzho zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final zzhv zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final zzfu zza(zzfu zzfuVar, zzfv zzfvVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzeh
        public final zzgb zza(zzgb zzgbVar, zzgb zzgbVar2) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.mlkit_vision_common.zzen, com.google.android.gms.internal.mlkit_vision_common.zzeq] */
    protected static zzeq zzk() {
        return zzen.zzd();
    }

    protected static <E> zzes<E> zzl() {
        return zzgg.zzd();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzgh.zza().zza(this).zza(this, (zzek) obj);
        }
        return false;
    }

    public int hashCode() {
        int i11 = this.zza;
        if (i11 != 0) {
            return i11;
        }
        int iZza = zzgh.zza().zza(this).zza(this);
        this.zza = iZza;
        return iZza;
    }

    public String toString() {
        return zzfw.zza(this, super.toString());
    }

    protected final <MessageType extends zzek<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zza(MessageType messagetype) {
        return (BuilderType) zzh().zza((zzek) messagetype);
    }

    protected abstract Object zza(int i11, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzda
    final int zzg() {
        return this.zzc;
    }

    protected final <MessageType extends zzek<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> BuilderType zzh() {
        return (BuilderType) zza(zze.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfx
    public final boolean zzi() {
        return zza(this, true);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfv
    public final int zzj() {
        if (this.zzc == -1) {
            this.zzc = zzgh.zza().zza(this).zzd(this);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfv
    public final /* synthetic */ zzfu zzm() {
        zzb zzbVar = (zzb) zza(zze.zze, (Object) null, (Object) null);
        zzbVar.zza(this);
        return zzbVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfx
    public final /* synthetic */ zzfv zzn() {
        return (zzek) zza(zze.zzf, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzda
    final void zza(int i11) {
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzfv
    public final void zza(zzdw zzdwVar) throws IOException {
        zzgh.zza().zza(this).zza(this, zzdz.zza(zzdwVar));
    }

    /* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
    public static abstract class zzb<MessageType extends zzek<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzdd<MessageType, BuilderType> {
        protected MessageType zza;
        protected boolean zzb = false;
        private final MessageType zzc;

        protected zzb(MessageType messagetype) {
            this.zzc = messagetype;
            this.zza = (MessageType) messagetype.zza(zze.zzd, null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdd
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zzb zzbVar = (zzb) this.zzc.zza(zze.zze, null, null);
            zzbVar.zza((zzek) zzf());
            return zzbVar;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdd
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb) {
                zzc();
                this.zzb = false;
            }
            zza(this.zza, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzdd
        /* JADX INFO: renamed from: zzb */
        public final /* synthetic */ zzdd clone() {
            return (zzb) clone();
        }

        protected void zzc() {
            MessageType messagetype = (MessageType) this.zza.zza(zze.zzd, null, null);
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzfu
        /* JADX INFO: renamed from: zzd, reason: merged with bridge method [inline-methods] */
        public MessageType zzf() {
            if (this.zzb) {
                return this.zza;
            }
            MessageType messagetype = this.zza;
            zzgh.zza().zza(messagetype).zzb(messagetype);
            this.zzb = true;
            return this.zza;
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzfu
        /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
        public final MessageType zzg() {
            MessageType messagetype = (MessageType) zzf();
            if (messagetype.zzi()) {
                return messagetype;
            }
            throw new zzhb(messagetype);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzfx
        public final boolean zzi() {
            return zzek.zza(this.zza, false);
        }

        @Override // com.google.android.gms.internal.mlkit_vision_common.zzfx
        public final /* synthetic */ zzfv zzn() {
            return this.zzc;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzgh.zza().zza(messagetype).zzb(messagetype, messagetype2);
        }
    }

    static <T extends zzek<?, ?>> T zza(Class<T> cls) {
        zzek<?, ?> zzekVar = zzd.get(cls);
        if (zzekVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzekVar = zzd.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (zzekVar == null) {
            zzekVar = (T) ((zzek) zzhg.zza(cls)).zza(zze.zzf, (Object) null, (Object) null);
            if (zzekVar != null) {
                zzd.put(cls, zzekVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) zzekVar;
    }

    protected static <T extends zzek<?, ?>> void zza(Class<T> cls, T t11) {
        zzd.put(cls, t11);
    }

    protected static Object zza(zzfv zzfvVar, String str, Object[] objArr) {
        return new zzgj(zzfvVar, str, objArr);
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

    protected static final <T extends zzek<T, ?>> boolean zza(T t11, boolean z11) {
        byte bByteValue = ((Byte) t11.zza(zze.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzc = zzgh.zza().zza(t11).zzc(t11);
        if (z11) {
            t11.zza(zze.zzb, zZzc ? t11 : null, null);
        }
        return zZzc;
    }
}
