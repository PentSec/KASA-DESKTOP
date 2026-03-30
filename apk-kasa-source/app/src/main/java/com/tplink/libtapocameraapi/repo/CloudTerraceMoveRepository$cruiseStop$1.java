package com.tplink.libtapocameraapi.repo;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: CloudTerraceMoveRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class CloudTerraceMoveRepository$cruiseStop$1 extends FunctionReferenceImpl implements yf0.l<Throwable, pf0.j> {
    CloudTerraceMoveRepository$cruiseStop$1(Object obj) {
        super(1, obj, CloudTerraceMoveRepository.class, "handleError", "handleError(Ljava/lang/Throwable;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
        invoke2(th2);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable p02) {
        kotlin.jvm.internal.j.h(p02, "p0");
        ((CloudTerraceMoveRepository) this.receiver).T(p02);
    }
}
