package k20;

import com.tplink.iot.cloud.bean.thing.common.ThingShadow;
import com.tplink.iot.cloud.bean.thing.common.ThingShadowState;
import com.tplink.iot.cloud.bean.thing.params.ThingShadowUpdateParams;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameraapi.repo.base.CameraThingBaseRepository;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import org.eclipse.paho.client.mqttv3.IMqttMessageListener;
import org.eclipse.paho.client.mqttv3.MqttMessage;
import xc0.b;

/* JADX INFO: compiled from: BaseShadowQueue.java */
/* JADX INFO: loaded from: classes6.dex */
public class a implements IMqttMessageListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TPBaseDeviceContext f80569a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private InterfaceC0575a f80570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThingCloudRepository f80571c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CameraThingBaseRepository f80572d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BlockingQueue<ThingShadowUpdateParams> f80573e = new LinkedBlockingQueue(16);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ConcurrentHashMap<ThingShadowUpdateParams, Object> f80574f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private io.reactivex.disposables.a f80575g = new io.reactivex.disposables.a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ThingShadow f80576h;

    /* JADX INFO: renamed from: k20.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BaseShadowQueue.java */
    public interface InterfaceC0575a {
        void h(Map<String, Object> map);
    }

    public a(TPBaseDeviceContext tPBaseDeviceContext, ThingCloudRepository thingCloudRepository, CameraThingBaseRepository cameraThingBaseRepository, InterfaceC0575a interfaceC0575a) {
        this.f80569a = tPBaseDeviceContext;
        this.f80570b = interfaceC0575a;
        this.f80571c = thingCloudRepository;
        this.f80572d = cameraThingBaseRepository;
    }

    private void c(ThingShadow thingShadow) {
        if (thingShadow != null) {
            this.f80569a.updateThingShadow(thingShadow.getVersion(), thingShadow.getState().getDesired(), thingShadow.getState().getReported());
            if (thingShadow.getState().getReported() != null) {
                this.f80570b.h(thingShadow.getState().getReported());
            }
        }
    }

    public boolean a() {
        return this.f80575g.g() <= 0;
    }

    public void b(ThingShadow thingShadow) {
        if (this.f80576h == null) {
            this.f80576h = new ThingShadow(0L, new ThingShadowState(new HashMap(), new HashMap()));
        }
        if (thingShadow.getVersion() >= this.f80576h.getVersion()) {
            this.f80576h.setVersion(thingShadow.getVersion());
            if (thingShadow.getState() != null) {
                Map<String, Object> desired = thingShadow.getState().getDesired();
                if (desired != null) {
                    this.f80576h.getState().getDesired().putAll(desired);
                }
                Map<String, Object> reported = thingShadow.getState().getReported();
                if (reported != null) {
                    this.f80576h.getState().getReported().putAll(reported);
                }
            }
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.IMqttMessageListener
    public void messageArrived(String str, MqttMessage mqttMessage) throws Exception {
        qb0.a.p(str + "  " + mqttMessage);
        ThingShadow thingShadow = (ThingShadow) b.b(mqttMessage.toString(), ThingShadow.class);
        qb0.a.p(str + "  ThingShadow: " + b.k(thingShadow));
        b(thingShadow);
        if (a()) {
            thingShadow = this.f80576h;
        }
        c(thingShadow);
    }
}
