package com.google.mlkit.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.common.sdkinternal.j;

/* JADX INFO: compiled from: com.google.mlkit:common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class a implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ComponentFactory f8314a = new a();

    private a() {
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return new j();
    }
}
