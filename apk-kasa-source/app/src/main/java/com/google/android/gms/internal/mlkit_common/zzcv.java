package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import com.google.android.datatransport.cct.a;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzdb;
import com.google.firebase.components.Component;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;
import s1.c;
import s1.e;
import u1.t;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class zzcv implements zzdb.zza {
    private final Provider<e<zzaa.zzad>> zzc;
    private static final GmsLogger zzb = new GmsLogger("FirelogLoggingTransport", "");
    public static final Component<?> zza = Component.builder(zzcv.class).add(Dependency.required(Context.class)).factory(zzcw.zza).build();

    public zzcv(final Context context) {
        this.zzc = new Lazy(new Provider(context) { // from class: com.google.android.gms.internal.mlkit_common.zzcu
            private final Context zza;

            {
                this.zza = context;
            }

            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return zzcv.zza(this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzdb.zza
    public final void zza(zzaa.zzad zzadVar) {
        GmsLogger gmsLogger = zzb;
        String strValueOf = String.valueOf(zzadVar);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 30);
        sb2.append("Logging FirebaseMlSdkLogEvent ");
        sb2.append(strValueOf);
        gmsLogger.d("FirelogLoggingTransport", sb2.toString());
        this.zzc.get().a(c.d(zzadVar));
    }

    static final /* synthetic */ e zza(Context context) {
        t.f(context);
        return t.c().g(a.f3892g).a("FIREBASE_ML_SDK", zzaa.zzad.class, zzcx.zza);
    }
}
