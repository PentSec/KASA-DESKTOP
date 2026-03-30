package com.tplink.libtapoiotapi.iotcomponent.autooff;

import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import com.tplink.libtapoiotnetwork.common.ALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTComponent;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoOffComponentProxyFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007J\u0010\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u000b\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/autooff/b;", "", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "", "d", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "localIoTBaseDevice", "e", "", "b", "c", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/a;", "a", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f66816a = new b();

    private b() {
    }

    public static final boolean d(ThingContext thingContext) {
        ALIoTDevice ioTDevice;
        return e((thingContext == null || (ioTDevice = thingContext.getIoTDevice()) == null) ? null : ioTDevice.getLocalIoTDevice());
    }

    public static final boolean e(LocalIoTBaseDevice localIoTBaseDevice) {
        return f66816a.c(localIoTBaseDevice) == 2;
    }

    public final a a(ThingContext thingContext) {
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        return d(thingContext) ? new AutoOffComponentProxyImplV2(thingContext) : new AutoOffComponentProxyImpl(thingContext);
    }

    public final int b(ThingContext thingContext) {
        ALIoTDevice ioTDevice;
        return c((thingContext == null || (ioTDevice = thingContext.getIoTDevice()) == null) ? null : ioTDevice.getLocalIoTDevice());
    }

    public final int c(LocalIoTBaseDevice localIoTBaseDevice) {
        if (localIoTBaseDevice != null) {
            return localIoTBaseDevice.getComponentVersion(EnumIoTComponent.AUTO_OFF);
        }
        return 0;
    }
}
