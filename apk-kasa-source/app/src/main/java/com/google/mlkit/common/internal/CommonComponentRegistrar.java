package com.google.mlkit.common.internal;

import c4.b;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzct;
import com.google.android.gms.internal.mlkit_common.zzcv;
import com.google.android.gms.internal.mlkit_common.zzcz;
import com.google.android.gms.internal.mlkit_common.zzdb;
import com.google.android.gms.internal.mlkit_common.zzdg;
import com.google.android.gms.internal.mlkit_common.zzl;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.i;
import com.google.mlkit.common.sdkinternal.j;
import com.google.mlkit.common.sdkinternal.l;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return zzl.zza(zzdb.zza, l.f8346b, zzdg.zza, zzcz.zza, zzcv.zza, zzct.zza, Component.builder(d4.a.class).add(Dependency.required(i.class)).factory(b.f8315a).build(), Component.builder(j.class).factory(a.f8314a).build(), Component.builder(c4.b.class).add(Dependency.setOf(b.a.class)).factory(d.f8317a).build(), Component.builder(com.google.mlkit.common.sdkinternal.d.class).add(Dependency.requiredProvider(j.class)).factory(c.f8316a).build(), Component.builder(com.google.mlkit.common.sdkinternal.a.class).factory(f.f8319a).build(), Component.builder(com.google.mlkit.common.sdkinternal.b.class).add(Dependency.required(com.google.mlkit.common.sdkinternal.a.class)).add(Dependency.required(zzdb.class)).factory(e.f8318a).build(), new Component[0]);
    }
}
