package com.tplink.hellotp.features.kasacare;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.data.kasacare.model.KasaCareFeature;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.KasaCareTerm;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.features.kasacare.model.legacy.GetAllDeviceKasaCareInfoReponse;
import com.tplink.hellotp.features.kasacare.model.legacy.GetDeviceKasaCareInfoResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.kasacare.v2.impl.RetrieveDeviceSubscriptionResponse;
import com.tplinkra.kasacare.v2.model.KasaCareStatus;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: KasaCareRepository.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.c f17873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.a f17874b;

    /* JADX INFO: compiled from: KasaCareRepository.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17875c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f17876d;

        a(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
            this.f17875c = deviceContext;
            this.f17876d = androidResponseHandler;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceKasaCareInfo deviceKasaCareInfoG;
            if (!td0.c.c(iOTResponse, RetrieveDeviceSubscriptionResponse.class) || (deviceKasaCareInfoG = h.this.g(this.f17875c, (RetrieveDeviceSubscriptionResponse) iOTResponse.getData())) == null) {
                return;
            }
            h.this.o(deviceKasaCareInfoG);
            GetDeviceKasaCareInfoResponse getDeviceKasaCareInfoResponse = new GetDeviceKasaCareInfoResponse();
            getDeviceKasaCareInfoResponse.setDeviceKasaCareInfo(deviceKasaCareInfoG);
            IOTResponse iOTResponse2 = new IOTResponse(IOTResponseStatus.SUCCESS);
            iOTResponse2.setRequestId(iOTResponse.getRequestId());
            iOTResponse2.setCorrelationId(iOTResponse.getCorrelationId());
            iOTResponse2.setData(getDeviceKasaCareInfoResponse);
            this.f17876d.handle(iOTResponse2);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            this.f17876d.handle(iOTResponse);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            this.f17876d.handle(iOTResponse);
        }
    }

    /* JADX INFO: compiled from: KasaCareRepository.java */
    class b implements p000do.f<GetAllDeviceKasaCareInfoReponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f17878a;

        b(AndroidResponseHandler androidResponseHandler) {
            this.f17878a = androidResponseHandler;
        }

        @Override // p000do.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(GetAllDeviceKasaCareInfoReponse getAllDeviceKasaCareInfoReponse) {
            List<DeviceKasaCareInfo> deviceKasaCareInfoList = getAllDeviceKasaCareInfoReponse.getDeviceKasaCareInfoList();
            if (deviceKasaCareInfoList != null) {
                Iterator<DeviceKasaCareInfo> it = deviceKasaCareInfoList.iterator();
                while (it.hasNext()) {
                    h.this.o(it.next());
                }
            }
            this.f17878a.handle(new IOTResponse(IOTResponseStatus.SUCCESS, getAllDeviceKasaCareInfoReponse));
        }
    }

    /* JADX INFO: compiled from: KasaCareRepository.java */
    class c implements Callable<GetAllDeviceKasaCareInfoReponse> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public GetAllDeviceKasaCareInfoReponse call() throws Exception {
            List<Pair<DeviceContext, IOTResponse>> listD = h.this.f17874b.d();
            ArrayList arrayList = new ArrayList();
            for (Pair<DeviceContext, IOTResponse> pair : listD) {
                if (td0.c.c((IOTResponse) pair.second, RetrieveDeviceSubscriptionResponse.class)) {
                    RetrieveDeviceSubscriptionResponse retrieveDeviceSubscriptionResponse = (RetrieveDeviceSubscriptionResponse) ((IOTResponse) pair.second).getData();
                    DeviceKasaCareInfo deviceKasaCareInfoG = h.this.g((DeviceContext) pair.first, retrieveDeviceSubscriptionResponse);
                    if (deviceKasaCareInfoG != null) {
                        h.this.o(deviceKasaCareInfoG);
                        arrayList.add(deviceKasaCareInfoG);
                    }
                }
            }
            GetAllDeviceKasaCareInfoReponse getAllDeviceKasaCareInfoReponse = new GetAllDeviceKasaCareInfoReponse();
            getAllDeviceKasaCareInfoReponse.setDeviceKasaCareInfoList(arrayList);
            return getAllDeviceKasaCareInfoReponse;
        }
    }

    public h(com.tplink.hellotp.features.kasacare.c cVar, com.tplink.hellotp.features.kasacare.a aVar) {
        this.f17873a = cVar;
        this.f17874b = aVar;
    }

    private Callable<GetAllDeviceKasaCareInfoReponse> d() {
        return new c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public DeviceKasaCareInfo g(DeviceContext deviceContext, RetrieveDeviceSubscriptionResponse retrieveDeviceSubscriptionResponse) {
        String id2;
        KasaCareSubscriptionPlan kasaCareSubscriptionPlanL;
        DeviceKasaCareInfo deviceKasaCareInfo = new DeviceKasaCareInfo();
        deviceKasaCareInfo.setKasaCareAvailabilityToUserRegion(retrieveDeviceSubscriptionResponse.getKasaCareStatus());
        deviceKasaCareInfo.setDeviceId(deviceContext.getDeviceId());
        if (retrieveDeviceSubscriptionResponse.getSubscription() == null || retrieveDeviceSubscriptionResponse.getSubscription().getPlan() == null || (kasaCareSubscriptionPlanL = l((id2 = retrieveDeviceSubscriptionResponse.getSubscription().getPlan().getId()))) == null) {
            return deviceKasaCareInfo;
        }
        Map<String, List<KasaCareFeature>> featureSets = kasaCareSubscriptionPlanL.getFeatureSets();
        String featureKey = retrieveDeviceSubscriptionResponse.getFeatureKey();
        if (featureSets == null) {
            return deviceKasaCareInfo;
        }
        if (!featureSets.containsKey(featureKey)) {
            featureKey = "default";
        }
        deviceKasaCareInfo.setDeviceId(retrieveDeviceSubscriptionResponse.getSubscription().getDeviceId());
        deviceKasaCareInfo.setKasaCareId(id2);
        deviceKasaCareInfo.setKasaCareKey(kasaCareSubscriptionPlanL.getKasaCareKey());
        deviceKasaCareInfo.setEligibleForFreeBasicPlan(Utils.O(retrieveDeviceSubscriptionResponse.getIsFreePlanEligible(), false));
        deviceKasaCareInfo.setKasaCareAvailabilityToUserRegion(retrieveDeviceSubscriptionResponse.getKasaCareStatus());
        deviceKasaCareInfo.setEligibleForCloudStorage(Utils.O(retrieveDeviceSubscriptionResponse.getIsEligibleForCloudStorage(), false));
        deviceKasaCareInfo.setKasaCareFeatureKey(featureKey);
        deviceKasaCareInfo.setDeviceOnFreeTrial(Utils.O(retrieveDeviceSubscriptionResponse.getIsTrialing(), false));
        if (Utils.O(retrieveDeviceSubscriptionResponse.getIsFreeTrialConsumed(), true) || !KasaCareStatus.available.name().equalsIgnoreCase(retrieveDeviceSubscriptionResponse.getKasaCareStatus())) {
            deviceKasaCareInfo.setEligibleForFreeTrial(false);
        } else {
            deviceKasaCareInfo.setEligibleForFreeTrial(true);
        }
        deviceKasaCareInfo.setKasaCareFeatureMap(j(featureSets.get(featureKey)));
        return deviceKasaCareInfo;
    }

    private Map<String, KasaCareFeature> j(List<KasaCareFeature> list) {
        HashMap map = new HashMap();
        for (KasaCareFeature kasaCareFeature : list) {
            map.put(kasaCareFeature.getKey(), kasaCareFeature);
        }
        return map;
    }

    @Nullable
    private Map<String, String> k() {
        return this.f17873a.g();
    }

    public List<KasaCareSubscriptionPlan> c() {
        return this.f17873a.h();
    }

    public String e() {
        return this.f17873a.d();
    }

    @Nullable
    public DeviceKasaCareInfo f(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        return this.f17873a.e(deviceContext.getDeviceId());
    }

    public void h(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        this.f17874b.c(deviceContext, new a(deviceContext, androidResponseHandler));
    }

    public String i() {
        return this.f17873a.j();
    }

    @Nullable
    public KasaCareSubscriptionPlan l(String str) {
        Map<String, String> mapK = k();
        if (mapK == null || !mapK.containsKey(str)) {
            return null;
        }
        return this.f17873a.f(mapK.get(str));
    }

    public void m(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f17873a.m(str);
    }

    public void n(List<KasaCareSubscriptionPlan> list) {
        this.f17873a.l(list);
    }

    public void o(DeviceKasaCareInfo deviceKasaCareInfo) {
        this.f17873a.n(deviceKasaCareInfo);
    }

    public void p(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f17873a.k(str);
    }

    public void q(List<KasaCareFeature> list) {
        this.f17873a.p(list);
    }

    public void r(String str) {
        this.f17873a.o(str);
    }

    public void s(Map<String, String> map) {
        if (map == null) {
            return;
        }
        this.f17873a.q(map);
    }

    public void t(List<KasaCareTerm> list) {
        this.f17873a.r(list);
    }

    @WorkerThread
    public void u() {
        for (Pair<DeviceContext, IOTResponse> pair : this.f17874b.d()) {
            if (td0.c.c((IOTResponse) pair.second, RetrieveDeviceSubscriptionResponse.class)) {
                DeviceKasaCareInfo deviceKasaCareInfoG = g((DeviceContext) pair.first, (RetrieveDeviceSubscriptionResponse) ((IOTResponse) pair.second).getData());
                if (deviceKasaCareInfoG != null) {
                    o(deviceKasaCareInfoG);
                }
            }
        }
    }

    public void v(AndroidResponseHandler androidResponseHandler) {
        p000do.a.c(d()).f(new b(androidResponseHandler));
    }
}
