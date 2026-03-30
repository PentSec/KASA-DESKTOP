package com.tplink.hellotp.features.cvrsetting;

import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CVRSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u0018B\u0019\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/CVRSettingPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/cvrsetting/b;", "Lcom/tplink/hellotp/features/cvrsetting/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "H8", "", "I8", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Lpf0/j;", "i1", "Q", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "c", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "querySDCardStatusInteractor", "Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "d", "Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "cvrSwitchInteractor", "<init>", "(Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;)V", "e", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CVRSettingPresenter extends e<b> implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f12488f = CVRSettingPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardStatusInteractor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.cvrsetting.CVRSettingPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CVRSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/cvrsetting/CVRSettingPresenter$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CVRSettingPresenter.f12488f;
        }

        private Companion() {
        }
    }

    public CVRSettingPresenter(com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a querySDCardStatusInteractor, com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor) {
        j.h(querySDCardStatusInteractor, "querySDCardStatusInteractor");
        j.h(cvrSwitchInteractor, "cvrSwitchInteractor");
        this.querySDCardStatusInteractor = querySDCardStatusInteractor;
        this.cvrSwitchInteractor = cvrSwitchInteractor;
        querySDCardStatusInteractor.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceContext H8(DeviceContext deviceContext) {
        if (I8(deviceContext)) {
            return deviceContext;
        }
        DeviceContext deviceContextM129clone = deviceContext.m129clone();
        j.f(deviceContextM129clone, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContextM129clone;
        deviceContextImpl.setIsLocal(Boolean.FALSE);
        return deviceContextImpl;
    }

    private final boolean I8(DeviceContext deviceContext) {
        return (deviceContext.getIPAddress() == null || zk.c.b(deviceContext)) ? false : true;
    }

    @Override // com.tplink.hellotp.features.cvrsetting.a
    public void Q(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CVRSettingPresenter$querySDCardStatus$1(this, deviceContext, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.cvrsetting.a
    public void i1(boolean z11, DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CVRSettingPresenter$setCVRStatus$1(this, deviceContext, z11, null), 3, null);
    }
}
