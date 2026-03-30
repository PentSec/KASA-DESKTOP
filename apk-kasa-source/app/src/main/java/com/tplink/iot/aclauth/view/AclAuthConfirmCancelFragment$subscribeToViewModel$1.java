package com.tplink.iot.aclauth.view;

import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import yf0.l;

/* JADX INFO: compiled from: AclAuthConfirmCancelFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class AclAuthConfirmCancelFragment$subscribeToViewModel$1 extends FunctionReferenceImpl implements l<List<? extends ThingInfo>, pf0.j> {
    AclAuthConfirmCancelFragment$subscribeToViewModel$1(Object obj) {
        super(1, obj, AclAuthConfirmCancelFragment.class, "handleOtherBrandThingsData", "handleOtherBrandThingsData(Ljava/util/List;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends ThingInfo> list) {
        invoke2(list);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(List<? extends ThingInfo> list) {
        ((AclAuthConfirmCancelFragment) this.receiver).qd(list);
    }
}
