package f90;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingEventData;
import com.tplink.iot.cloud.bean.thing.common.ThingEventMessage;
import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtpnetwork.robotnetwork.net.repo.RobotThingBaseRepository;
import com.tplink.libtpnetwork.robotnetwork.thingcloud.bean.ThingMapData;
import g80.j;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import xc0.b;

/* JADX INFO: compiled from: ThingShadowQueue.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements IMqttMessageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPBaseDeviceContext f75904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0481a f75905b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThingCloudRepository f75906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RobotThingBaseRepository f75907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BlockingQueue<ThingShadowUpdateParams> f75908e = new LinkedBlockingQueue(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConcurrentHashMap<ThingShadowUpdateParams, Object> f75909f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f75910g = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ThingShadow f75911h;

    /* JADX INFO: renamed from: f90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ThingShadowQueue.java */
    public interface InterfaceC0481a {
        void n(@Nullable List<ThingEventData> list);

        void onThingShadowUpdated();

        void q(ThingMapData thingMapData);
    }

    public a(TPBaseDeviceContext tPBaseDeviceContext, ThingCloudRepository thingCloudRepository, RobotThingBaseRepository robotThingBaseRepository, InterfaceC0481a interfaceC0481a) {
        this.f75904a = tPBaseDeviceContext;
        this.f75905b = interfaceC0481a;
        this.f75906c = thingCloudRepository;
        this.f75907d = robotThingBaseRepository;
    }

    private void c(ThingShadow thingShadow) {
        if (thingShadow != null) {
            this.f75904a.updateThingShadow(thingShadow.getVersion(), thingShadow.getState().getDesired(), thingShadow.getState().getReported());
            if (thingShadow.getState().getReported() != null) {
                this.f75905b.onThingShadowUpdated();
            }
        }
    }

    public boolean a() {
        return this.f75910g.g() <= 0;
    }

    public void b(ThingShadow thingShadow) {
        if (this.f75911h == null) {
            this.f75911h = new ThingShadow(0L, new ThingShadowState(new HashMap(), new HashMap()));
        }
        if (thingShadow.getVersion() >= this.f75911h.getVersion()) {
            this.f75911h.setVersion(thingShadow.getVersion());
            if (thingShadow.getState() != null) {
                Map<String, Object> desired = thingShadow.getState().getDesired();
                if (desired != null) {
                    this.f75911h.getState().getDesired().putAll(desired);
                }
                Map<String, Object> reported = thingShadow.getState().getReported();
                if (reported != null) {
                    this.f75911h.getState().getReported().putAll(reported);
                }
            }
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.IMqttMessageListener
    public void messageArrived(String str, MqttMessage mqttMessage) throws Exception {
        qb0.a.p(str + "  " + mqttMessage);
        j.h(str, mqttMessage);
        String str2 = String.format("$tpiot/things/%s/real-time-map/download", this.f75904a.getThingName());
        String str3 = String.format("$tpiot/things/%s/events/accepted", this.f75904a.getThingName());
        if (str2.equals(str)) {
            ThingMapData thingMapData = (ThingMapData) b.b(mqttMessage.toString(), ThingMapData.class);
            j.g(thingMapData);
            InterfaceC0481a interfaceC0481a = this.f75905b;
            if (interfaceC0481a != null) {
                interfaceC0481a.q(thingMapData);
                return;
            }
            return;
        }
        if (!str3.equals(str)) {
            ThingShadow thingShadow = (ThingShadow) b.b(mqttMessage.toString(), ThingShadow.class);
            j.i(thingShadow);
            b(thingShadow);
            if (a()) {
                thingShadow = this.f75911h;
            }
            c(thingShadow);
            return;
        }
        ThingEventMessage thingEventMessage = (ThingEventMessage) b.b(mqttMessage.toString(), ThingEventMessage.class);
        j.f(thingEventMessage);
        InterfaceC0481a interfaceC0481a2 = this.f75905b;
        if (interfaceC0481a2 == null || thingEventMessage == null) {
            return;
        }
        interfaceC0481a2.n(thingEventMessage.getEvents());
    }
}
