package com.tplink.libtapoiotapi.iotcomponent.lightautocontrol;

import com.tplink.libtapoiotnetwork.ThingContext;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoLightControlComponentProxyFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/b;", "", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "a", "<init>", "()V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f66845a = new b();

    private b() {
    }

    public final a a(ThingContext thingContext) {
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
        return new AutoLightControlProxyImpl(thingContext);
    }
}
