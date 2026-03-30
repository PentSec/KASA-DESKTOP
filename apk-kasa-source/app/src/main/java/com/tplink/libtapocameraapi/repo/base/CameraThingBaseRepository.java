package com.tplink.libtapocameraapi.repo.base;

import android.text.TextUtils;
import com.tplink.iot.cloud.bean.thing.result.ThingShadowResult;
import com.tplink.iot.cloud.mqtt.MqttRepository;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapoiotnetwork.bean.common.IoTDataWrapper;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.subjects.c;
import java.util.Map;
import k20.a;
import p7.b;

/* JADX INFO: loaded from: classes6.dex */
public class CameraThingBaseRepository extends CameraBaseRepository implements a.InterfaceC0575a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ThingCloudRepository f66223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected MqttRepository f66224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f66225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected c<IoTDataWrapper<ThingShadowResult>> f66226e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected a f66227f;

    public CameraThingBaseRepository(TPCameraDeviceContext tPCameraDeviceContext) {
        super(tPCameraDeviceContext);
        this.f66225d = false;
        this.f66226e = PublishSubject.x1();
        b bVarC = s7.b.c(tPCameraDeviceContext.getAccountContext());
        this.f66223b = (ThingCloudRepository) bVarC.a(ThingCloudRepository.class);
        this.f66224c = (MqttRepository) bVarC.a(MqttRepository.class);
        this.f66227f = new a(tPCameraDeviceContext, this.f66223b, this, this);
    }

    private String getThingGatewayUrlV2() {
        T t11 = this.mThingContext;
        if (t11 != 0) {
            return ((TPCameraDeviceContext) t11).getThingGatewayUrlV2();
        }
        return null;
    }

    private String getThingName() {
        T t11 = this.mThingContext;
        if (t11 != 0) {
            return ((TPCameraDeviceContext) t11).getThingName();
        }
        return null;
    }

    private ze0.a subscribeThingTopic() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.f66224c.J0(thingGatewayUrlV2, thingName, this.f66227f);
    }

    private ze0.a unsubscribeThingTopic() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.f66224c.M0(thingGatewayUrlV2, thingName);
    }

    protected void checkAndSubscribeTopic() {
        subscribeThingTopic().G(jf0.a.c()).C();
        z().G(jf0.a.c()).C();
    }

    public boolean isHttpTMPAvailable() {
        return t().x4();
    }

    protected boolean isThingCloudSupported() {
        return ((TPCameraDeviceContext) this.mThingContext).getThingDevice() != null;
    }

    @Override // com.tplink.libtapocameraapi.repo.base.CameraBaseRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
        t().b2();
        unsubscribeTopic();
        super.onCleared();
    }

    protected void unsubscribeTopic() {
        unsubscribeThingTopic().G(jf0.a.c()).C();
    }

    protected ze0.a z() {
        String thingGatewayUrlV2 = getThingGatewayUrlV2();
        String thingName = getThingName();
        return (TextUtils.isEmpty(thingGatewayUrlV2) || TextUtils.isEmpty(thingName)) ? ze0.a.e() : this.f66224c.G0(thingGatewayUrlV2, thingName);
    }

    public void h(Map<String, Object> map) {
    }
}
