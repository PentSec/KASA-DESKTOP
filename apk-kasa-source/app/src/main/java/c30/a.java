package c30;

import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceComponentUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¨\u0006\b"}, d2 = {"Lc30/a;", "", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "", "a", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f1620a = new a();

    private a() {
    }

    public static final boolean a(ThingContext thingContext) {
        ALIoTDevice ioTDevice;
        LocalIoTBaseDevice localIoTDevice;
        return (thingContext == null || (ioTDevice = thingContext.getIoTDevice()) == null || (localIoTDevice = ioTDevice.getLocalIoTDevice()) == null || localIoTDevice.getComponentVersion(EnumIoTComponent.DELAY_ACTION) < 2) ? false : true;
    }
}
