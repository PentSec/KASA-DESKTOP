package com.tplink.libtapoiotapi.iotcomponent.matter;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpnetwork.IoTNetwork.bean.matter.MatterServiceRequest;
import df0.l;
import g80.w;
import kotlin.Metadata;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: AbstractMatterComponentProxyImpl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018JE\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJE\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\fJ'\u0010\u000f\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b\u000f\u0010\u0010JO\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\n\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\u0004*\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/matter/AbstractMatterComponentProxyImpl;", "Ld30/a;", ExifInterface.GPS_DIRECTION_TRUE, "", "R", "", FirebaseAnalytics.Param.METHOD, "params", "Ljava/lang/Class;", "resultClz", "Lze0/q;", "J", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)Lze0/q;", "L", "Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", "G", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", "", "isAsync", "H", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Z)Lze0/q;", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractMatterComponentProxyImpl extends d30.a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractMatterComponentProxyImpl(ThingContext thingContext) {
        super(thingContext);
        kotlin.jvm.internal.j.h(thingContext, "thingContext");
    }

    public static /* synthetic */ q I(AbstractMatterComponentProxyImpl abstractMatterComponentProxyImpl, String str, Object obj, Class cls, boolean z11, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postRequestByLocalOrCloudServices");
        }
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        return abstractMatterComponentProxyImpl.H(str, obj, cls, z11);
    }

    private final <T, R> q<R> J(String method, T params, Class<R> resultClz) {
        q<R> qVarB = B(method, params, resultClz);
        final AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1 abstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1 = new AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1(this, method, params, resultClz);
        q<R> qVarQ0 = qVarB.q0(new l() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.b
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractMatterComponentProxyImpl.K(abstractMatterComponentProxyImpl$postRequestByLocalOrServicesAsync$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarQ0, "private fun <T : Any?, R…    }\n            }\n    }");
        return qVarQ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t K(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    private final <T, R> q<R> L(String method, T params, Class<R> resultClz) {
        q<R> qVarB = B(method, params, resultClz);
        final AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesSync$1 abstractMatterComponentProxyImpl$postRequestByLocalOrServicesSync$1 = new AbstractMatterComponentProxyImpl$postRequestByLocalOrServicesSync$1(this, method, params, resultClz);
        q<R> qVarQ0 = qVarB.q0(new l() { // from class: com.tplink.libtapoiotapi.iotcomponent.matter.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return AbstractMatterComponentProxyImpl.M(abstractMatterComponentProxyImpl$postRequestByLocalOrServicesSync$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarQ0, "private fun <T : Any?, R…    }\n            }\n    }");
        return qVarQ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t M(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (t) tmp0.invoke(obj);
    }

    protected final <T> ThingServiceParams G(String method, T params) {
        kotlin.jvm.internal.j.h(method, "method");
        MatterServiceRequest matterServiceRequest = new MatterServiceRequest(method, params);
        com.google.gson.j jVar = new com.google.gson.j();
        jVar.o(StreamControlType.REQUEST, w.b(matterServiceRequest));
        return new ThingServiceParams("matter", jVar);
    }

    protected final <T, R> q<R> H(String method, T params, Class<R> resultClz, boolean isAsync) {
        kotlin.jvm.internal.j.h(method, "method");
        kotlin.jvm.internal.j.h(resultClz, "resultClz");
        return isAsync ? J(method, params, resultClz) : L(method, params, resultClz);
    }
}
