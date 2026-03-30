package com.google.mlkit.common.internal;

import com.google.android.gms.internal.mlkit_common.zzdb;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class e implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ComponentFactory f8318a = new e();

    private e() {
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return new com.google.mlkit.common.sdkinternal.b((com.google.mlkit.common.sdkinternal.a) componentContainer.get(com.google.mlkit.common.sdkinternal.a.class), (zzdb) componentContainer.get(zzdb.class));
    }
}
