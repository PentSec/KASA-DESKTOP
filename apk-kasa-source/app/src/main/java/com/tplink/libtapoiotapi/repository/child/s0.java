package com.tplink.libtapoiotapi.repository.child;

import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s0 implements df0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractSubThingRepository f67356a;

    public /* synthetic */ s0(AbstractSubThingRepository abstractSubThingRepository) {
        this.f67356a = abstractSubThingRepository;
    }

    @Override // df0.g
    public final void accept(Object obj) {
        this.f67356a.updateComponentNegotiation((DeviceRunningInfoResult) obj);
    }
}
