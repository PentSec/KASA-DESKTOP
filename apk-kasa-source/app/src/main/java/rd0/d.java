package rd0;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider;
import com.tplinkra.activitycenter.client.ActivityCenterClient;
import com.tplinkra.activitycenter.client.ActivityCenterProxy;
import com.tplinkra.activitycenter.impl.RetrieveActivityRequest;
import com.tplinkra.activitycenter.impl.RetrieveActivityResponse;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.kasacare.kasasmart.imp.RetrieveKasaCareHomeRequest;
import com.tplinkra.kasacare.kasasmart.imp.RetrieveKasaCareHomeResponse;
import com.tplinkra.kasacare.v3.model.KCSubscription;
import com.tplinkra.kasacare.v3.model.KCSubscriptionStatus;
import df0.g;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlinx.coroutines.j0;
import x7.i;
import ze0.q;
import ze0.r;
import ze0.s;

/* JADX INFO: compiled from: KasaCommonProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/kasa/Common")
public class d implements iKasaCommonProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MutableLiveData<Boolean> f87994a = new MutableLiveData<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MutableLiveData<Integer> f87995b = new MutableLiveData<>();

    /* JADX INFO: compiled from: KasaCommonProvider.java */
    class a implements g<Boolean> {

        /* JADX INFO: renamed from: rd0.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: KasaCommonProvider.java */
        class C0703a extends AndroidResponseHandler {
            C0703a() {
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void d(IOTResponse iOTResponse) {
                if (td0.c.c(iOTResponse, RetrieveKasaCareHomeResponse.class)) {
                    RetrieveKasaCareHomeResponse retrieveKasaCareHomeResponse = (RetrieveKasaCareHomeResponse) iOTResponse.getData();
                    KCSubscription subscription = retrieveKasaCareHomeResponse.getSubscription();
                    if (!retrieveKasaCareHomeResponse.a()) {
                        if (subscription == null) {
                            return;
                        }
                        if (subscription.getStatus() != KCSubscriptionStatus.active && subscription.getStatus() != KCSubscriptionStatus.in_trial) {
                            return;
                        }
                    }
                    d.this.f87994a.postValue(Boolean.TRUE);
                }
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void f(IOTResponse iOTResponse) {
                d.this.f87994a.postValue(Boolean.FALSE);
            }

            @Override // com.tplinkra.android.AndroidResponseHandler
            public void g(IOTResponse iOTResponse) {
                d.this.f87994a.postValue(Boolean.FALSE);
            }
        }

        a() {
        }

        @Override // df0.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean bool) throws Exception {
            UserContext userContextO = td0.c.o(zd0.a.r());
            ClientFactory.getKasaCareSmartClient().invoke(new IOTRequest.RequestBuilder().request(new RetrieveKasaCareHomeRequest()).userContext(userContextO).build(), new C0703a());
        }
    }

    /* JADX INFO: compiled from: KasaCommonProvider.java */
    class b implements p000do.c<List<LightState>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f87998a;

        b(r rVar) {
            this.f87998a = rVar;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            com.tplink.hellotp.util.r.b("KasaCommonProvider", "loadPresets error");
            this.f87998a.onError(th2);
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<LightState> list) {
            this.f87998a.onNext(list);
            this.f87998a.onComplete();
        }
    }

    /* JADX INFO: compiled from: KasaCommonProvider.java */
    class c implements p000do.c<IOTResponse<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f88000a;

        c(r rVar) {
            this.f88000a = rVar;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            this.f88000a.onError(th2);
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<?> iOTResponse) {
            this.f88000a.onNext(Boolean.TRUE);
            this.f88000a.onComplete();
        }
    }

    /* JADX INFO: compiled from: KasaCommonProvider.java */
    class e implements s<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.tplink.hellotp.data.cvr.cvrstatus.a f88004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f88005b;

        /* JADX INFO: compiled from: KasaCommonProvider.java */
        class a implements p000do.c<CVRStatus> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ r f88007a;

            a(r rVar) {
                this.f88007a = rVar;
            }

            @Override // p000do.c
            public void a(Throwable th2) {
                this.f88007a.onError(th2);
            }

            @Override // p000do.c
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onSuccess(CVRStatus cVRStatus) {
                if (cVRStatus != null && org.apache.commons.lang.b.d(Boolean.valueOf(cVRStatus.getEnabled())) && cVRStatus.getSdCardStatus() == SDCardStatus.OK) {
                    this.f88007a.onNext(Boolean.TRUE);
                    this.f88007a.onComplete();
                }
            }
        }

        e(com.tplink.hellotp.data.cvr.cvrstatus.a aVar, DeviceContext deviceContext) {
            this.f88004a = aVar;
            this.f88005b = deviceContext;
        }

        @Override // ze0.s
        public void subscribe(r<Boolean> rVar) throws Exception {
            this.f88004a.G(this.f88005b, CachePolicy.Type.CACHE_FIRST).c(new a(rVar));
        }
    }

    /* JADX INFO: compiled from: KasaCommonProvider.java */
    class f implements s<RetrieveActivityResponse> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ IOTRequest f88009a;

        f(IOTRequest iOTRequest) {
            this.f88009a = iOTRequest;
        }

        @Override // ze0.s
        public void subscribe(r<RetrieveActivityResponse> rVar) throws Exception {
            try {
                rVar.onNext(ActivityCenterProxy.n().b((ActivityCenterClient) ClientFactory.getActivityCenterClient()).a().k(this.f88009a).getData());
                rVar.onComplete();
            } catch (Exception e11) {
                rVar.onError(e11);
            }
        }
    }

    private com.tplink.hellotp.domain.device.light.preset.a j0() {
        try {
            return (com.tplink.hellotp.domain.device.light.preset.a) i.u().h().get(com.tplink.hellotp.domain.device.light.preset.a.class);
        } catch (Exception e11) {
            com.tplink.hellotp.util.r.b("KasaCommonProvider", com.tplink.hellotp.util.r.d(e11));
            return null;
        }
    }

    private com.tplink.hellotp.domain.device.light.preset.b k0() {
        try {
            return (com.tplink.hellotp.domain.device.light.preset.b) i.u().h().get(com.tplink.hellotp.domain.device.light.preset.b.class);
        } catch (Exception e11) {
            com.tplink.hellotp.util.r.b("KasaCommonProvider", com.tplink.hellotp.util.r.d(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l0(com.tplink.hellotp.domain.device.light.preset.b bVar, DeviceContext deviceContext, boolean z11, r rVar) throws Exception {
        bVar.b(deviceContext, z11).c(new b(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(com.tplink.hellotp.features.device.devicedeleter.c cVar, DeviceContext deviceContext, r rVar) throws Exception {
        cVar.a(deviceContext, new C0704d(rVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n0(com.tplink.hellotp.domain.device.light.preset.a aVar, DeviceContext deviceContext, LightState lightState, String str, r rVar) throws Exception {
        aVar.d0(deviceContext, lightState, str).c(new c(rVar));
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> A(DeviceContext deviceContext, j0 j0Var) {
        if (!td0.b.m(deviceContext, "traits.devices.ContinuousVideoRecording")) {
            return q.h0(Boolean.FALSE);
        }
        com.tplink.hellotp.data.cvr.cvrstatus.a aVar = (com.tplink.hellotp.data.cvr.cvrstatus.a) i.u().h().get(com.tplink.hellotp.data.cvr.cvrstatus.a.class);
        aVar.c(j0Var);
        return q.o(new e(aVar, deviceContext)).c1(15L, TimeUnit.SECONDS).R0(jf0.a.c());
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> D() {
        return q.h0(Boolean.TRUE).G(new a()).R0(jf0.a.c());
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public MutableLiveData<Integer> K() {
        return this.f87995b;
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> L(final DeviceContext deviceContext) {
        if (deviceContext == null) {
            return q.h0(Boolean.FALSE);
        }
        final com.tplink.hellotp.features.device.devicedeleter.c cVarA = ((com.tplink.hellotp.features.device.devicedeleter.d) i.u().h().get(com.tplink.hellotp.features.device.devicedeleter.d.class)).a(deviceContext);
        return q.o(new s() { // from class: rd0.b
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f87986a.m0(cVarA, deviceContext, rVar);
            }
        });
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public MutableLiveData<Boolean> S() {
        return this.f87994a;
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Integer> X(int i11) {
        this.f87995b.postValue(Integer.valueOf(i11));
        return q.h0(1);
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<List<LightState>> c0(final DeviceContext deviceContext, final boolean z11) {
        final com.tplink.hellotp.domain.device.light.preset.b bVarK0 = k0();
        if (bVarK0 == null) {
            return q.h0(null);
        }
        bVarK0.c(io.b.d(io.b.c()));
        return q.o(new s() { // from class: rd0.a
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f87982a.l0(bVarK0, deviceContext, z11, rVar);
            }
        });
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<RetrieveActivityResponse> f(String str) {
        if (TextUtils.isEmpty(str)) {
            return q.L(new Exception("uuid cannot be empty"));
        }
        IOTContextImpl iOTContextImpl = new IOTContextImpl(td0.c.o(zd0.a.r()));
        RetrieveActivityRequest retrieveActivityRequest = new RetrieveActivityRequest();
        retrieveActivityRequest.setEventId(str);
        return q.o(new f(new IOTRequest(iOTContextImpl, retrieveActivityRequest))).c1(15L, TimeUnit.SECONDS).R0(jf0.a.c());
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public q<Boolean> l(final DeviceContext deviceContext, final LightState lightState) {
        final com.tplink.hellotp.domain.device.light.preset.a aVarJ0 = j0();
        if (aVarJ0 == null) {
            return q.h0(Boolean.FALSE);
        }
        aVarJ0.c(io.b.d(io.b.c()));
        final String str = ae.f.h(lightState) ? "" : "device_detail_preset";
        return q.o(new s() { // from class: rd0.c
            @Override // ze0.s
            public final void subscribe(r rVar) throws Exception {
                this.f87989a.n0(aVarJ0, deviceContext, lightState, str, rVar);
            }
        });
    }

    @Override // com.tplink.libtpnetwork.iprovider.kasa.common.iKasaCommonProvider
    public String v() {
        String strI = zd0.a.m0().I();
        return !TextUtils.isEmpty(strI) ? strI : "";
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
    }

    /* JADX INFO: renamed from: rd0.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaCommonProvider.java */
    class C0704d implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r f88002a;

        C0704d(r rVar) {
            this.f88002a = rVar;
        }

        @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
        public void jc(IOTResponse iOTResponse, Object obj) {
            this.f88002a.onNext(Boolean.FALSE);
            this.f88002a.onComplete();
        }

        @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
        public void v1() {
            this.f88002a.onNext(Boolean.TRUE);
            this.f88002a.onComplete();
        }

        @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
        public void N9() {
        }
    }
}
