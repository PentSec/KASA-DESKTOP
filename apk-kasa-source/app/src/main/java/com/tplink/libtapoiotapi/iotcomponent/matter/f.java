package com.tplink.libtapoiotapi.iotcomponent.matter;

import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.common.LocalIoTBaseDevice;
import kotlin.Metadata;

/* JADX INFO: compiled from: MatterComponentProxyFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/f;", "", "Lcom/tplink/libtapoiotnetwork/bean/common/LocalIoTBaseDevice;", "localIoTBaseDevice", "", "b", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "Lcom/tplink/libtapoiotapi/iotcomponent/matter/e;", "a", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f66870a = new f();

    private f() {
    }

    public final e a(ThingContext thingContext) {
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        int iA = d30.b.f74377a.a(thingContext, e.INSTANCE.a());
        return MatterComponentProxyImplV3.INSTANCE.a(iA) ? new MatterComponentProxyImplV3(thingContext) : MatterComponentProxyImplV2.INSTANCE.a(iA) ? new MatterComponentProxyImplV2(thingContext) : new MatterComponentProxyImpl(thingContext);
    }

    public final boolean b(LocalIoTBaseDevice localIoTBaseDevice) {
        return MatterComponentProxyImplV3.INSTANCE.a(d30.b.f74377a.b(localIoTBaseDevice, e.INSTANCE.a()));
    }
}
