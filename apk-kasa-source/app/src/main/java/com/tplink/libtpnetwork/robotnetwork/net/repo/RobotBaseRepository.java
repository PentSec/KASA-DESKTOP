package com.tplink.libtpnetwork.robotnetwork.net.repo;

import com.tplink.libtpnetwork.robotnetwork.TPRobotDeviceContext;

/* JADX INFO: loaded from: classes6.dex */
public class RobotBaseRepository extends com.tplink.libtpnetwork.IoTNetwork.repository.base.b<TPRobotDeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected x80.e f70751a;

    public RobotBaseRepository(TPRobotDeviceContext tPRobotDeviceContext) {
        super(tPRobotDeviceContext);
        if (tPRobotDeviceContext.getDeviceIdMD5() != null) {
            this.f70751a = this.mClientManager.H1(tPRobotDeviceContext.getDeviceIdMD5());
        }
        if (this.f70751a == null) {
            this.f70751a = new x80.e();
        }
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        this.f70751a.i();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void loadCacheData() {
    }
}
