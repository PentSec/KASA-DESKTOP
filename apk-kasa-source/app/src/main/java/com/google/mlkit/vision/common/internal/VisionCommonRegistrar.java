package com.google.mlkit.vision.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_common.zzcj;
import com.google.android.gms.internal.mlkit_vision_common.zzck;
import com.google.android.gms.internal.mlkit_vision_common.zzco;
import com.google.android.gms.internal.mlkit_vision_common.zzcq;
import com.google.android.gms.internal.mlkit_vision_common.zzh;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.vision.common.internal.a;
import java.util.List;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class VisionCommonRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return zzh.zza(zzco.zza, zzck.zza, zzcj.zza, zzcq.zza, Component.builder(a.class).add(Dependency.setOf(a.C0169a.class)).factory(e.f8401a).build());
    }
}
