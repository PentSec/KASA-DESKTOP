package com.tplink.libtapoiotapi.repository.parent;

import com.tplink.libtapoiotnetwork.bean.common.result.DeviceRunningInfoResult;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o0 implements df0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractThingRepository f67802a;

    public /* synthetic */ o0(AbstractThingRepository abstractThingRepository) {
        this.f67802a = abstractThingRepository;
    }

    @Override // df0.g
    public final void accept(Object obj) {
        this.f67802a.updateComponentNegotiation((DeviceRunningInfoResult) obj);
    }
}
