package com.google.mlkit.vision.common.internal;

import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.mlkit.vision.common.internal.a;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@16.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class e implements ComponentFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final ComponentFactory f8401a = new e();

    private e() {
    }

    @Override // com.google.firebase.components.ComponentFactory
    public final Object create(ComponentContainer componentContainer) {
        return new a(componentContainer.setOf(a.C0169a.class));
    }
}
