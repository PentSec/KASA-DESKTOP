package com.google.android.gms.internal.mlkit_common;

import com.google.android.gms.internal.mlkit_common.zzez;
import com.google.android.gms.internal.mlkit_common.zzez.zza;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zzez<MessageType extends zzez<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzdq<MessageType, BuilderType> {
    private static Map<Object, zzez<?, ?>> zzd = new ConcurrentHashMap();
    protected zzhp zzb = zzhp.zza();
    private int zzc = -1;

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static abstract class zzb<MessageType extends zze<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zza<MessageType, BuilderType> implements zzgj {
        protected zzb(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzez.zza
        protected void zzc() {
            super.zzc();
            MessageType messagetype = this.zza;
            ((zze) messagetype).zzc = (zzer) ((zze) messagetype).zzc.clone();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzez.zza
        /* JADX INFO: renamed from: zze */
        public /* synthetic */ zzez zzg() {
            return (zze) zzg();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzez.zza, com.google.android.gms.internal.mlkit_common.zzgk
        public /* synthetic */ zzgh zzg() {
            if (this.zzb) {
                return (zze) this.zza;
            }
            ((zze) this.zza).zzc.zzb();
            return (zze) super.zzg();
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static class zzc<T extends zzez<T, ?>> extends zzdr<T> {
        private final T zza;

        public zzc(T t11) {
            this.zza = t11;
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    static final class zzd implements zzet<zzd> {
        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final int zza() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final zzie zzb() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final zzih zzc() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final boolean zzd() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final boolean zze() {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final zzgk zza(zzgk zzgkVar, zzgh zzghVar) {
            throw new NoSuchMethodError();
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzet
        public final zzgn zza(zzgn zzgnVar, zzgn zzgnVar2) {
            throw new NoSuchMethodError();
        }
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static abstract class zze<MessageType extends zze<MessageType, BuilderType>, BuilderType extends zzb<MessageType, BuilderType>> extends zzez<MessageType, BuilderType> implements zzgj {
        protected zzer<zzd> zzc = zzer.zza();
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public enum zzf {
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

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.mlkit_common.zzfa, com.google.android.gms.internal.mlkit_common.zzfg] */
    protected static zzfg zzk() {
        return zzfa.zzd();
    }

    protected static <E> zzfi<E> zzl() {
        return zzgw.zzd();
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgj
    public final boolean a_() {
        return zza(this, true);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return zzgt.zza().zza(this).zza(this, (zzez) obj);
        }
        return false;
    }

    public int hashCode() {
        int i11 = this.zza;
        if (i11 != 0) {
            return i11;
        }
        int iZza = zzgt.zza().zza(this).zza(this);
        this.zza = iZza;
        return iZza;
    }

    public String toString() {
        return zzgm.zza(this, super.toString());
    }

    protected final <MessageType extends zzez<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zza(MessageType messagetype) {
        return (BuilderType) zzh().zza((zzez) messagetype);
    }

    protected abstract Object zza(int i11, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.mlkit_common.zzdq
    final int zzg() {
        return this.zzc;
    }

    protected final <MessageType extends zzez<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> BuilderType zzh() {
        return (BuilderType) zza(zzf.zze, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgj
    public final /* synthetic */ zzgh zzi() {
        return (zzez) zza(zzf.zzf, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgh
    public final int zzj() {
        if (this.zzc == -1) {
            this.zzc = zzgt.zza().zza(this).zzb(this);
        }
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgh
    public final /* synthetic */ zzgk zzm() {
        zza zzaVar = (zza) zza(zzf.zze, (Object) null, (Object) null);
        zzaVar.zza(this);
        return zzaVar;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdq
    final void zza(int i11) {
        this.zzc = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzgh
    public final void zza(zzem zzemVar) throws IOException {
        zzgt.zza().zza(this).zza(this, zzeo.zza(zzemVar));
    }

    /* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
    public static abstract class zza<MessageType extends zzez<MessageType, BuilderType>, BuilderType extends zza<MessageType, BuilderType>> extends zzdp<MessageType, BuilderType> {
        protected MessageType zza;
        protected boolean zzb = false;
        private final MessageType zzc;

        protected zza(MessageType messagetype) {
            this.zzc = messagetype;
            this.zza = (MessageType) messagetype.zza(zzf.zzd, null, null);
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzgj
        public final boolean a_() {
            return zzez.zza(this.zza, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.internal.mlkit_common.zzdp
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            zza zzaVar = (zza) this.zzc.zza(zzf.zze, null, null);
            zzaVar.zza((zzez) zzg());
            return zzaVar;
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzdp
        public final BuilderType zza(MessageType messagetype) {
            if (this.zzb) {
                zzc();
                this.zzb = false;
            }
            zza(this.zza, messagetype);
            return this;
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzdp
        /* JADX INFO: renamed from: zzb */
        public final /* synthetic */ zzdp clone() {
            return (zza) clone();
        }

        protected void zzc() {
            MessageType messagetype = (MessageType) this.zza.zza(zzf.zzd, null, null);
            zza(messagetype, this.zza);
            this.zza = messagetype;
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzgk
        /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
        public MessageType zzg() {
            if (this.zzb) {
                return this.zza;
            }
            MessageType messagetype = this.zza;
            zzgt.zza().zza(messagetype).zzc(messagetype);
            this.zzb = true;
            return this.zza;
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzgk
        /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
        public final MessageType zzh() {
            MessageType messagetype = (MessageType) zzg();
            if (messagetype.a_()) {
                return messagetype;
            }
            throw new zzhn(messagetype);
        }

        @Override // com.google.android.gms.internal.mlkit_common.zzgj
        public final /* synthetic */ zzgh zzi() {
            return this.zzc;
        }

        private static void zza(MessageType messagetype, MessageType messagetype2) {
            zzgt.zza().zza(messagetype).zzb(messagetype, messagetype2);
        }
    }

    static <T extends zzez<?, ?>> T zza(Class<T> cls) {
        zzez<?, ?> zzezVar = zzd.get(cls);
        if (zzezVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzezVar = zzd.get(cls);
            } catch (ClassNotFoundException e11) {
                throw new IllegalStateException("Class initialization cannot fail.", e11);
            }
        }
        if (zzezVar == null) {
            zzezVar = (T) ((zzez) zzhw.zza(cls)).zza(zzf.zzf, (Object) null, (Object) null);
            if (zzezVar != null) {
                zzd.put(cls, zzezVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return (T) zzezVar;
    }

    protected static <T extends zzez<?, ?>> void zza(Class<T> cls, T t11) {
        zzd.put(cls, t11);
    }

    protected static Object zza(zzgh zzghVar, String str, Object[] objArr) {
        return new zzgv(zzghVar, str, objArr);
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

    protected static final <T extends zzez<T, ?>> boolean zza(T t11, boolean z11) {
        byte bByteValue = ((Byte) t11.zza(zzf.zza, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzd = zzgt.zza().zza(t11).zzd(t11);
        if (z11) {
            t11.zza(zzf.zzb, zZzd ? t11 : null, null);
        }
        return zZzd;
    }
}
