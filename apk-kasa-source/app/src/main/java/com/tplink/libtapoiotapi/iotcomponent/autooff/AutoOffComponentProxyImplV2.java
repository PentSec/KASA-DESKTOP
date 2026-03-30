package com.tplink.libtapoiotapi.iotcomponent.autooff;

import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatusV2;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: AutoOffComponentProxyImplV2.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/autooff/AutoOffComponentProxyImplV2;", "Lcom/tplink/libtapoiotapi/iotcomponent/autooff/AutoOffComponentProxyImpl;", "", "ver", "", "f", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoOffStatusV2;", "r", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "e", "a", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public class AutoOffComponentProxyImplV2 extends AutoOffComponentProxyImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoOffComponentProxyImplV2(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AutoOffStatusV2 T(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (AutoOffStatusV2) tmp0.invoke(obj);
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.AutoOffComponentProxyImpl, com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public boolean f(int ver) {
        return ver == 2;
    }

    @Override // com.tplink.libtapoiotapi.iotcomponent.autooff.AutoOffComponentProxyImpl, com.tplink.libtapoiotapi.iotcomponent.autooff.a
    public q<AutoOffStatusV2> r() {
        q<ThingServiceExecResult> qVarX = x(new ThingServiceParams("getAutoOffRemainTime"));
        final AutoOffComponentProxyImplV2$getAutoOffRemainTimeFromCloud$1 autoOffComponentProxyImplV2$getAutoOffRemainTimeFromCloud$1 = new yf0.l<ThingServiceExecResult, AutoOffStatusV2>() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.AutoOffComponentProxyImplV2$getAutoOffRemainTimeFromCloud$1
            @Override // yf0.l
            public final AutoOffStatusV2 invoke(ThingServiceExecResult it) {
                kotlin.jvm.internal.j.h(it, "it");
                return (AutoOffStatusV2) xc0.b.a(it.getData(), AutoOffStatusV2.class);
            }
        };
        q qVarI0 = qVarX.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.autooff.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoOffComponentProxyImplV2.T(autoOffComponentProxyImplV2$getAutoOffRemainTimeFromCloud$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "executeThingService(serv…class.java)\n            }");
        return qVarI0;
    }
}
