package nq;

import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import g80.q;
import g80.s;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceFirstShowUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H\u0007J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"Lnq/a;", "", "", "deviceIdMd5", "model", "", "b", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f83611a = new a();

    private a() {
    }

    public static final boolean a(String model) {
        j.h(model, "model");
        return j.c("P135", model);
    }

    public static final boolean b(String deviceIdMd5, String model) {
        ALIoTDevice ioTDevice;
        ThingContext thingContextM1 = deviceIdMd5 != null ? TPIoTClientManager.M1(deviceIdMd5) : null;
        return (thingContextM1 == null || (ioTDevice = thingContextM1.getIoTDevice()) == null || !ioTDevice.isUserRoleTypeDevice()) && j.c("P135", model) && s.a(deviceIdMd5) && !q.b(deviceIdMd5) && q.a();
    }
}
