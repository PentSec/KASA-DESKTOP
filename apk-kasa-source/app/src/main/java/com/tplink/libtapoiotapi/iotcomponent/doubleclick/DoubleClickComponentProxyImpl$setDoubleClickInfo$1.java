package com.tplink.libtapoiotapi.iotcomponent.doubleclick;

import com.tplink.libtpnetwork.IoTNetwork.bean.sub.params.DoubleClickInfoBean;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import yf0.l;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: DoubleClickComponentProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class DoubleClickComponentProxyImpl$setDoubleClickInfo$1 extends Lambda implements l<Throwable, t<? extends Boolean>> {
    final /* synthetic */ DoubleClickInfoBean $info;
    final /* synthetic */ DoubleClickComponentProxyImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DoubleClickComponentProxyImpl$setDoubleClickInfo$1(DoubleClickComponentProxyImpl doubleClickComponentProxyImpl, DoubleClickInfoBean doubleClickInfoBean) {
        super(1);
        this.this$0 = doubleClickComponentProxyImpl;
        this.$info = doubleClickInfoBean;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean b(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<? extends Boolean> invoke(Throwable throwable) {
        j.h(throwable, "throwable");
        if (!this.this$0.C(throwable)) {
            return q.L(throwable);
        }
        DoubleClickComponentProxyImpl doubleClickComponentProxyImpl = this.this$0;
        String name = EnumFeatureType.DOUBLE_CLICK_CONFIG.getName();
        j.g(name, "DOUBLE_CLICK_CONFIG.getName()");
        q<com.google.gson.h> qVarD = doubleClickComponentProxyImpl.D(name, this.$info);
        final AnonymousClass1 anonymousClass1 = new l<com.google.gson.h, Boolean>() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.DoubleClickComponentProxyImpl$setDoubleClickInfo$1.1
            @Override // yf0.l
            public final Boolean invoke(com.google.gson.h it) {
                j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        return qVarD.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.doubleclick.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return DoubleClickComponentProxyImpl$setDoubleClickInfo$1.b(anonymousClass1, obj);
            }
        });
    }
}
