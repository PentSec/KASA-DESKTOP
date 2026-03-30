package com.tplink.libtapoiotapi.iotcomponent.matter;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libiotcloud.exception.IoTException;
import com.tplink.libtapoiotnetwork.bean.common.IoTResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterServiceResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import yf0.l;
import ze0.q;
import ze0.t;

/* JADX INFO: Add missing generic type declarations: [R] */
/* JADX INFO: compiled from: AbstractMatterComponentProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\t\u001a*\u0012\u000e\b\u0001\u0012\n \u0006*\u0004\u0018\u00018\u00018\u0001 \u0006*\u0014\u0012\u000e\b\u0001\u0012\n \u0006*\u0004\u0018\u00018\u00018\u0001\u0018\u00010\u00050\u0005\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "R", "", "t", "Lze0/t;", "kotlin.jvm.PlatformType", "invoke", "(Ljava/lang/Throwable;)Lze0/t;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
final class AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1<R> extends Lambda implements l<Throwable, t<? extends R>> {
    final /* synthetic */ String $method;
    final /* synthetic */ T $params;
    final /* synthetic */ Class<R> $resultClz;
    final /* synthetic */ AbstractMatterComponentProxyImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1(AbstractMatterComponentProxyImpl abstractMatterComponentProxyImpl, String str, T t11, Class<R> cls) {
        super(1);
        this.this$0 = abstractMatterComponentProxyImpl;
        this.$method = str;
        this.$params = t11;
        this.$resultClz = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t b(l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    @Override // yf0.l
    public final t<? extends R> invoke(Throwable t11) {
        kotlin.jvm.internal.j.h(t11, "t");
        if (!this.this$0.C(t11)) {
            return q.L(t11);
        }
        AbstractMatterComponentProxyImpl abstractMatterComponentProxyImpl = this.this$0;
        q<ThingServiceExecResult> qVarX = abstractMatterComponentProxyImpl.x(abstractMatterComponentProxyImpl.G(this.$method, this.$params));
        final Class<R> cls = this.$resultClz;
        final l<ThingServiceExecResult, t<? extends R>> lVar = new l<ThingServiceExecResult, t<? extends R>>() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final t<? extends R> invoke(ThingServiceExecResult it) {
                IoTResult response;
                kotlin.jvm.internal.j.h(it, "it");
                MatterServiceResponse matterServiceResponse = (MatterServiceResponse) xc0.b.c(it.getData(), new g80.f(MatterServiceResponse.class, new Class[]{cls}, null));
                return (matterServiceResponse == null || (response = matterServiceResponse.getResponse()) == null) ? q.L(new IoTException(-1, "Async /services return null result")) : response.getErrCode() == 0 ? (response.getResult() == null && kotlin.jvm.internal.j.c(cls, Boolean.class)) ? q.h0(Boolean.TRUE) : q.h0(response.getResult()) : q.L(new IoTException(response.getErrCode(), response.getMsg()));
            }
        };
        return qVarX.P(new df0.l() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.c
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1.b(lVar, obj);
            }
        });
    }
}
