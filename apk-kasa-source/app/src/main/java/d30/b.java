package d30;

import com.tplink.libtapoiotapi.iotcomponent.matter.e;
import com.tplink.libtapoiotapi.repository.IoTComponentProxyRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTComponentProxyFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0018\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r¨\u0006\u0016"}, d2 = {"Ld30/b;", "", "", "deviceIdMD5", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "f", "Lcom/tplink/libtapoiotapi/iotcomponent/doubleclick/a;", "c", "Lcom/tplink/libtapoiotapi/repository/IoTComponentProxyRepository;", "e", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "d", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTComponent;", "component", "", "a", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "localIoTBaseDevice", "b", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f74377a = new b();

    private b() {
    }

    public static final com.tplink.libtapoiotapi.iotcomponent.doubleclick.a c(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        return e(deviceIdMD5).u();
    }

    public static final IoTComponentProxyRepository d(ThingContext thingContext) {
        j.h(thingContext, "thingContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = d.c(thingContext, IoTComponentProxyRepository.class);
        j.g(bVarC, "create(thingContext, IoT…xyRepository::class.java)");
        return (IoTComponentProxyRepository) bVarC;
    }

    public static final IoTComponentProxyRepository e(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarH = d.h(deviceIdMD5, IoTComponentProxyRepository.class);
        j.g(bVarH, "createThing(deviceIdMD5,…xyRepository::class.java)");
        return (IoTComponentProxyRepository) bVarH;
    }

    public static final e f(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        return e(deviceIdMD5).v();
    }

    public final int a(ThingContext thingContext, EnumIoTComponent component) {
        ALIoTDevice ioTDevice;
        j.h(component, "component");
        return b((thingContext == null || (ioTDevice = thingContext.getIoTDevice()) == null) ? null : ioTDevice.getLocalIoTDevice(), component);
    }

    public final int b(LocalIoTBaseDevice localIoTBaseDevice, EnumIoTComponent component) {
        j.h(component, "component");
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.getComponentVersion(component);
        }
        return 0;
    }
}
