package com.tplink.iot.aclauth.view;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import yf0.l;

/* JADX INFO: compiled from: AclAuthCancelFailFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AclAuthCancelFailFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<Boolean, pf0.j> {
    AclAuthCancelFailFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, AclAuthCancelFailFragment.class, "handleCancelAclAuthLoading", "handleCancelAclAuthLoading(Ljava/lang/Boolean;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
        invoke2(bool);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        ((AclAuthCancelFailFragment) this.receiver).yd(bool);
    }
}
