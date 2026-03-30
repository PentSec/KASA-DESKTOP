package com.tplink.libtapoiotapi.iotcomponent.lightautocontrol;

import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.enumerate.EnumFeatureType;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: AutoLightControlProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0007\u001a*\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003 \u0004*\u0014\u0012\u000e\b\u0001\u0012\n \u0004*\u0004\u0018\u00010\u00030\u0003\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "throwable", "Lze0/t;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AutoLightControlProxyImpl$getAutoLightControlConfig$1 extends Lambda implements yf0.l<Throwable, t<? extends AutoLightControlConfig>> {
    final /* synthetic */ AutoLightControlProxyImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutoLightControlProxyImpl$getAutoLightControlConfig$1(AutoLightControlProxyImpl autoLightControlProxyImpl) {
        super(1);
        this.this$0 = autoLightControlProxyImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AutoLightControlConfig b(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (AutoLightControlConfig) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<? extends AutoLightControlConfig> invoke(Throwable throwable) {
        kotlin.jvm.internal.j.h(throwable, "throwable");
        if (!this.this$0.C(throwable)) {
            return q.L(throwable);
        }
        AutoLightControlProxyImpl autoLightControlProxyImpl = this.this$0;
        String value = EnumFeatureType.AUTO_LIGHT_CONTROL_CONFIG.getValue();
        kotlin.jvm.internal.j.g(value, "AUTO_LIGHT_CONTROL_CONFIG.value");
        q<com.google.gson.h> qVarZ = autoLightControlProxyImpl.z(value);
        final AnonymousClass1 anonymousClass1 = new yf0.l<com.google.gson.h, AutoLightControlConfig>() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.AutoLightControlProxyImpl$getAutoLightControlConfig$1.1
            @Override // yf0.l
            public final AutoLightControlConfig invoke(com.google.gson.h it) {
                kotlin.jvm.internal.j.h(it, "it");
                return (AutoLightControlConfig) xc0.b.a(it, AutoLightControlConfig.class);
            }
        };
        return qVarZ.i0(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.lightautocontrol.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return AutoLightControlProxyImpl$getAutoLightControlConfig$1.b(anonymousClass1, obj);
            }
        });
    }
}
