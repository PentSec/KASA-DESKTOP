package d30;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceSyncResult;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotapi.repository.CommonIoTRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.d;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: AbstractIoTComponentProxy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J,\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005JC\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\"\u0004\b\u0000\u0010\t\"\b\b\u0001\u0010\u0002*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00018\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ-\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\"\b\b\u0000\u0010\t*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\u0006\u0010\u0011\u001a\u00020\u0003J\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00072\u0006\u0010\n\u001a\u00020\u0016J\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00072\u0006\u0010\n\u001a\u00020\u0016R\u001a\u0010 \u001a\u00020\u001b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Ld30/a;", "", "R", "", FirebaseAnalytics.Param.METHOD, "Ljava/lang/Class;", "resultClass", "Lze0/q;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, ExifInterface.GPS_DIRECTION_TRUE, "params", "B", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)Lze0/q;", "", "throwable", "", "C", "featureType", "Lcom/google/gson/h;", "D", "(Ljava/lang/String;Ljava/lang/Object;)Lze0/q;", "z", "Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", "Lcom/tplink/libiotcloud/bean/common/result/ThingServiceExecResult;", "x", "Lcom/tplink/iot/cloud/bean/thing/result/ThingServiceSyncResult;", "y", "Lcom/tplink/libtapoiotapi/repository/CommonIoTRepository;", "b", "Lcom/tplink/libtapoiotapi/repository/CommonIoTRepository;", "getMCommonIoTRepository", "()Lcom/tplink/libtapoiotapi/repository/CommonIoTRepository;", "mCommonIoTRepository", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CommonIoTRepository mCommonIoTRepository;

    public a(ThingContext thingContext) {
        j.h(thingContext, "thingContext");
        com.tplink.libtpnetwork.IoTNetwork.repository.base.b bVarC = d.c(thingContext, CommonIoTRepository.class);
        j.g(bVarC, "create(thingContext, com…oTRepository::class.java)");
        this.mCommonIoTRepository = (CommonIoTRepository) bVarC;
    }

    public final <R> q<R> A(String method, Class<R> resultClass) {
        j.h(method, "method");
        j.h(resultClass, "resultClass");
        return this.mCommonIoTRepository.postRequest(method, resultClass);
    }

    public final <T, R> q<R> B(String method, T params, Class<R> resultClass) {
        j.h(method, "method");
        j.h(resultClass, "resultClass");
        return this.mCommonIoTRepository.postRequest(method, params, resultClass);
    }

    public final boolean C(Throwable throwable) {
        return this.mCommonIoTRepository.tryRemote(throwable);
    }

    public final <T> q<h> D(String featureType, T params) {
        j.h(featureType, "featureType");
        j.h(params, "params");
        return this.mCommonIoTRepository.updateThingFeature(featureType, params);
    }

    public final q<ThingServiceExecResult> x(ThingServiceParams params) {
        j.h(params, "params");
        return this.mCommonIoTRepository.O(params);
    }

    public final q<ThingServiceSyncResult> y(ThingServiceParams params) {
        j.h(params, "params");
        return this.mCommonIoTRepository.P(params);
    }

    public final q<h> z(String featureType) {
        j.h(featureType, "featureType");
        return this.mCommonIoTRepository.getThingFeature(featureType);
    }
}
