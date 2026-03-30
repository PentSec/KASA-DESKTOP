package com.tplink.hellotp.features.clientlist.smartrouter;

import android.content.res.Resources;
import android.os.Handler;
import android.text.TextUtils;
import androidx.work.WorkRequest;
import com.tplink.hellotp.features.clientlist.smartrouter.itemview.SRClientItemViewModel;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.router.impl.BlockClientRequest;
import com.tplinkra.iot.devices.router.impl.BlockClientResponse;
import com.tplinkra.iot.devices.router.impl.Client;
import com.tplinkra.iot.devices.router.impl.ConnectionMode;
import com.tplinkra.iot.devices.router.impl.GetClientsRequest;
import com.tplinkra.iot.devices.router.impl.GetClientsResponse;
import com.tplinkra.iot.devices.router.impl.ListBlockedClientsRequest;
import com.tplinkra.iot.devices.router.impl.ListBlockedClientsResponse;
import com.tplinkra.iot.devices.router.impl.PauseClientInternetAccessRequest;
import com.tplinkra.iot.devices.router.impl.PauseClientInternetAccessResponse;
import com.tplinkra.iot.devices.router.impl.ResumeClientInternetAccessRequest;
import com.tplinkra.iot.devices.router.impl.ResumeClientInternetAccessResponse;
import com.tplinkra.iot.devices.router.impl.UnblockClientRequest;
import com.tplinkra.iot.devices.router.impl.UnblockClientResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import u7.p;

/* JADX INFO: compiled from: SRClientListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.clientlist.smartrouter.c> implements com.tplink.hellotp.features.clientlist.smartrouter.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f12370o = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f12371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f12372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Resources f12373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    List<SRClientItemViewModel> f12374e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    List<ma.a> f12375f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    Handler f12376g = new Handler();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Runnable f12377i = new g();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Runnable f12378k = new h();

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetClientsResponse)) {
                return;
            }
            GetClientsResponse getClientsResponse = (GetClientsResponse) iOTResponse.getData();
            ArrayList arrayList = new ArrayList();
            Iterator<Client> it = getClientsResponse.getListing().iterator();
            while (it.hasNext()) {
                arrayList.add(SRClientItemViewModel.a(it.next()));
            }
            d dVar = d.this;
            dVar.f12374e = arrayList;
            if (dVar.C8()) {
                d.this.B8().P0(d.this.f12374e);
                if (d.this.J8()) {
                    d.this.O8();
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getException().getMessage());
            d.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getMsg());
            d.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof ListBlockedClientsResponse)) {
                return;
            }
            ListBlockedClientsResponse listBlockedClientsResponse = (ListBlockedClientsResponse) iOTResponse.getData();
            ArrayList arrayList = new ArrayList();
            if (listBlockedClientsResponse.getListing() != null) {
                for (Object obj : listBlockedClientsResponse.getListing()) {
                    if (obj instanceof Client) {
                        arrayList.add(ma.a.b((Client) obj));
                    }
                }
            }
            d dVar = d.this;
            dVar.f12375f = arrayList;
            if (dVar.C8()) {
                d.this.B8().o1(d.this.f12375f);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getException().getMessage());
            d.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getMsg());
            d.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SRClientItemViewModel f12381c;

        c(SRClientItemViewModel sRClientItemViewModel) {
            this.f12381c = sRClientItemViewModel;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getData() != null && (iOTResponse.getData() instanceof BlockClientResponse) && d.this.C8() && d.this.f12374e.contains(this.f12381c)) {
                d.this.f12374e.remove(this.f12381c);
                d.this.f12375f.add(ma.a.a(this.f12381c));
                d.this.B8().P0(d.this.f12374e);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getException().getMessage());
            d.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getMsg());
            d.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.clientlist.smartrouter.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class C0244d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ma.a f12383c;

        C0244d(ma.a aVar) {
            this.f12383c = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getData() != null && (iOTResponse.getData() instanceof UnblockClientResponse) && d.this.C8() && d.this.f12375f.contains(this.f12383c)) {
                d.this.f12375f.remove(this.f12383c);
                d.this.B8().o1(d.this.f12375f);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getException().getMessage());
            d.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getMsg());
            d.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class e extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SRClientItemViewModel f12385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12386d;

        e(SRClientItemViewModel sRClientItemViewModel, int i11) {
            this.f12385c = sRClientItemViewModel;
            this.f12386d = i11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof PauseClientInternetAccessResponse) || !d.this.C8()) {
                return;
            }
            this.f12385c.s(this.f12386d * 60);
            this.f12385c.q(true);
            d.this.B8().P0(d.this.f12374e);
            d.this.O8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getException().getMessage());
            d.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getMsg());
            d.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class f extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SRClientItemViewModel f12388c;

        f(SRClientItemViewModel sRClientItemViewModel) {
            this.f12388c = sRClientItemViewModel;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof ResumeClientInternetAccessResponse) || !d.this.C8()) {
                return;
            }
            this.f12388c.s(0);
            this.f12388c.q(false);
            d.this.B8().P0(d.this.f12374e);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getException().getMessage());
            d.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg()) || !d.this.C8()) {
                return;
            }
            r.b(d.f12370o, iOTResponse.getMsg());
            d.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f12376g.removeCallbacks(this);
            d.this.A();
            d.this.f12376g.postDelayed(this, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    }

    /* JADX INFO: compiled from: SRClientListPresenter.java */
    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f12376g.removeCallbacks(this);
            d.this.I8();
            if (d.this.C8()) {
                d.this.B8().P0(d.this.f12374e);
            }
            if (d.this.J8()) {
                d dVar = d.this;
                dVar.f12376g.postDelayed(dVar.f12378k, 1000L);
            }
        }
    }

    public d(zd0.a aVar, DeviceContext deviceContext, Resources resources) {
        this.f12372c = aVar;
        if (deviceContext != null) {
            this.f12371b = deviceContext;
        }
        this.f12374e = new ArrayList();
        this.f12375f = new ArrayList();
        this.f12373d = resources;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8() {
        List<SRClientItemViewModel> list = this.f12374e;
        if (list == null) {
            return;
        }
        for (SRClientItemViewModel sRClientItemViewModel : list) {
            if (sRClientItemViewModel.h() > 0) {
                sRClientItemViewModel.s(sRClientItemViewModel.h() - 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J8() {
        List<SRClientItemViewModel> list = this.f12374e;
        if (list == null) {
            return false;
        }
        Iterator<SRClientItemViewModel> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().i()) {
                return true;
            }
        }
        return false;
    }

    private boolean K8(String str) {
        return td0.c.s(ka.e.a()).equalsIgnoreCase(td0.c.s(str));
    }

    private void L8() {
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f12371b.getDeviceType(), this.f12371b.getModel())).invoke(td0.c.l(td0.c.i(this.f12372c, this.f12371b), new ListBlockedClientsRequest()), new b());
    }

    private void M8() {
        GetClientsRequest getClientsRequest = new GetClientsRequest();
        getClientsRequest.setConnectionMode(ConnectionMode.WIRELESS);
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f12371b.getDeviceType(), this.f12371b.getModel())).invoke(td0.c.l(td0.c.i(this.f12372c, this.f12371b), getClientsRequest), new a());
    }

    private void N8() {
        if (C8()) {
            B8().a(this.f12373d.getString(p.smart_router_client_cant_block_yourself));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O8() {
        Handler handler = this.f12376g;
        if (handler != null) {
            handler.postDelayed(this.f12378k, 1000L);
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void A() {
        if (this.f12371b != null) {
            M8();
            L8();
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void F0() {
        Handler handler = this.f12376g;
        if (handler != null) {
            handler.postDelayed(this.f12377i, WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void H4(SRClientItemViewModel sRClientItemViewModel) {
        ResumeClientInternetAccessRequest resumeClientInternetAccessRequest = new ResumeClientInternetAccessRequest();
        ArrayList arrayList = new ArrayList();
        arrayList.add(sRClientItemViewModel.t());
        resumeClientInternetAccessRequest.setClientList(arrayList);
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f12371b.getDeviceType(), this.f12371b.getModel())).invoke(td0.c.l(td0.c.i(this.f12372c, this.f12371b), resumeClientInternetAccessRequest), new f(sRClientItemViewModel));
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void Y0() {
        Handler handler = this.f12376g;
        if (handler != null) {
            handler.removeCallbacks(this.f12377i);
            this.f12376g.removeCallbacks(this.f12378k);
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void b1(SRClientItemViewModel sRClientItemViewModel, int i11) {
        if (K8(sRClientItemViewModel.b())) {
            N8();
            return;
        }
        PauseClientInternetAccessRequest pauseClientInternetAccessRequest = new PauseClientInternetAccessRequest();
        pauseClientInternetAccessRequest.setBlockMinutes(i11);
        ArrayList arrayList = new ArrayList();
        arrayList.add(sRClientItemViewModel.t());
        pauseClientInternetAccessRequest.setClientList(arrayList);
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f12371b.getDeviceType(), this.f12371b.getModel())).invoke(td0.c.l(td0.c.i(this.f12372c, this.f12371b), pauseClientInternetAccessRequest), new e(sRClientItemViewModel, i11));
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void u2(SRClientItemViewModel sRClientItemViewModel) {
        BlockClientRequest blockClientRequest = new BlockClientRequest();
        if (K8(sRClientItemViewModel.b())) {
            N8();
            return;
        }
        blockClientRequest.setMacAddress(sRClientItemViewModel.b());
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f12371b.getDeviceType(), this.f12371b.getModel())).invoke(td0.c.l(td0.c.i(this.f12372c, this.f12371b), blockClientRequest), new c(sRClientItemViewModel));
    }

    @Override // com.tplink.hellotp.features.clientlist.smartrouter.b
    public void w1(ma.a aVar) {
        UnblockClientRequest unblockClientRequest = new UnblockClientRequest();
        unblockClientRequest.setMacAddress(aVar.c());
        ((AbstractSmartDevice) DeviceFactory.resolve(this.f12371b.getDeviceType(), this.f12371b.getModel())).invoke(td0.c.l(td0.c.i(this.f12372c, this.f12371b), unblockClientRequest), new C0244d(aVar));
    }
}
