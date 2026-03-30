package com.tplink.libtapoiotapi.repository;

import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.h;
import com.tplink.iot.cloud.bean.thing.params.ThingServiceParams;
import com.tplink.iot.cloud.bean.thing.result.ThingServiceSyncResult;
import com.tplink.libiotcloud.bean.common.result.ThingServiceExecResult;
import com.tplink.libtapoiotapi.repository.base.ThingBaseRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.enumerate.EnumIoTTransportType;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: CommonIoTRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J.\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016JE\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00018\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\fJO\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b\"\u0004\b\u0000\u0010\n\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00018\u00002\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\t\u0010\u000fJ\u0012\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J/\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b\"\b\b\u0000\u0010\n*\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\b2\u0006\u0010\u0014\u001a\u00020\u0004H\u0016J\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\b2\u0006\u0010\u000b\u001a\u00020\u0019J\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\b2\u0006\u0010\u000b\u001a\u00020\u0019¨\u0006\""}, d2 = {"Lcom/tplink/libtapoiotapi/repository/CommonIoTRepository;", "Lcom/tplink/libtapoiotapi/repository/base/ThingBaseRepository;", "", "R", "", FirebaseAnalytics.Param.METHOD, "Ljava/lang/Class;", "clazz", "Lze0/q;", "postRequest", ExifInterface.GPS_DIRECTION_TRUE, "params", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;)Lze0/q;", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTTransportType;", "transportType", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Class;Lcom/tplink/libtapoiotnetwork/enumerate/EnumIoTTransportType;)Lze0/q;", "", "throwable", "", "tryRemote", "featureType", "Lcom/google/gson/h;", "updateThingFeature", "(Ljava/lang/String;Ljava/lang/Object;)Lze0/q;", "getThingFeature", "Lcom/tplink/iot/cloud/bean/thing/params/ThingServiceParams;", "Lcom/tplink/libiotcloud/bean/common/result/ThingServiceExecResult;", "O", "Lcom/tplink/iot/cloud/bean/thing/result/ThingServiceSyncResult;", "P", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CommonIoTRepository extends ThingBaseRepository {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonIoTRepository(ThingContext thingContext) {
        super(thingContext);
        j.h(thingContext, "thingContext");
    }

    public final q<ThingServiceExecResult> O(ThingServiceParams params) {
        j.h(params, "params");
        q<ThingServiceExecResult> qVarM = this.mThingCloudRepository.M(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), ((ThingContext) this.mThingContext).getThingGatewayUrlV2(), params);
        j.g(qVarM, "mThingCloudRepository.ex…ayUrlV2, params\n        )");
        return qVarM;
    }

    public final q<ThingServiceSyncResult> P(ThingServiceParams params) {
        j.h(params, "params");
        q<ThingServiceSyncResult> qVarN = this.mThingCloudRepository.N(((ThingContext) this.mThingContext).getThingUrl(), ((ThingContext) this.mThingContext).getThingName(), params);
        j.g(qVarN, "mThingCloudRepository.ex…        params,\n        )");
        return qVarN;
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public q<h> getThingFeature(String featureType) {
        j.h(featureType, "featureType");
        q<h> thingFeature = super.getThingFeature(featureType);
        j.g(thingFeature, "super.getThingFeature(featureType)");
        return thingFeature;
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public <R> q<R> postRequest(String method, Class<R> clazz) {
        j.h(method, "method");
        j.h(clazz, "clazz");
        q<R> qVarPostRequest = super.postRequest(method, clazz);
        j.g(qVarPostRequest, "super.postRequest(method, clazz)");
        return qVarPostRequest;
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public boolean tryRemote(Throwable throwable) {
        return super.tryRemote(throwable);
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public <T> q<h> updateThingFeature(String featureType, T params) {
        j.h(featureType, "featureType");
        j.h(params, "params");
        q<h> qVarUpdateThingFeature = super.updateThingFeature(featureType, params);
        j.g(qVarUpdateThingFeature, "super.updateThingFeature(featureType, params)");
        return qVarUpdateThingFeature;
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public <T, R> q<R> postRequest(String method, T params, Class<R> clazz) {
        j.h(method, "method");
        j.h(clazz, "clazz");
        q<R> qVarPostRequest = super.postRequest(method, params, clazz);
        j.g(qVarPostRequest, "super.postRequest(method, params, clazz)");
        return qVarPostRequest;
    }

    @Override // com.tplink.libtapoiotapi.repository.base.ThingBaseRepository
    public <T, R> q<R> postRequest(String method, T params, Class<R> clazz, EnumIoTTransportType transportType) {
        j.h(method, "method");
        j.h(clazz, "clazz");
        q<R> qVarPostRequest = super.postRequest(method, params, clazz, transportType);
        j.g(qVarPostRequest, "super.postRequest(method…ms, clazz, transportType)");
        return qVarPostRequest;
    }
}
