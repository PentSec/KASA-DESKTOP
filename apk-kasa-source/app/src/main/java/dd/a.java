package dd;

import android.os.AsyncTask;
import android.util.Log;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.discovery.DeviceList;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.db.android.DatabaseManager;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.Protocol;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.light.AbstractLight;
import com.tplinkra.iot.devices.light.impl.GetLightStateRequest;
import com.tplinkra.iot.devices.light.impl.GetLightStateResponse;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;
import dd.c;

/* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<V extends dd.c> extends com.tplink.hellotp.ui.mvp.a<V> implements dd.b<V> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f74612p = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final DatabaseManager f74613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f74614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected DeviceContext f74615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected AbstractLight f74616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected GetLightStateRequest f74617f = new GetLightStateRequest();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private zd0.a f74618g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private cn.n f74619i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AppManager f74620k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SmartBulb f74621o;

    /* JADX INFO: renamed from: dd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
    class C0446a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: dd.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
        class AsyncTaskC0447a extends f {
            AsyncTaskC0447a(SmartBulb smartBulb, AppManager appManager) {
                super(smartBulb, appManager, null);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r12) {
                super.onPostExecute(r12);
                if (a.this.C8()) {
                    ((dd.c) a.this.B8()).tb();
                }
            }
        }

        /* JADX INFO: renamed from: dd.a$a$b */
        /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
        class b extends f {
            b(SmartBulb smartBulb, AppManager appManager) {
                super(smartBulb, appManager, null);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r12) {
                super.onPostExecute(r12);
                if (a.this.C8()) {
                    ((dd.c) a.this.B8()).tb();
                }
            }
        }

        C0446a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            ae.g gVarB = ae.g.b(((GetLightStateResponse) iOTResponse.getData()).getState());
            if (a.this.C8()) {
                ((dd.c) a.this.B8()).zb(gVarB);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f74612p, Log.getStackTraceString(iOTResponse.getException()));
            new b(a.this.f74621o, a.this.f74620k).execute(new Void[0]);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f74612p, "Could not get light state");
            new AsyncTaskC0447a(a.this.f74621o, a.this.f74620k).execute(new Void[0]);
        }
    }

    /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: dd.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
        class AsyncTaskC0448a extends f {
            AsyncTaskC0448a(SmartBulb smartBulb, AppManager appManager) {
                super(smartBulb, appManager, null);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r12) {
                super.onPostExecute(r12);
                if (a.this.C8()) {
                    ((dd.c) a.this.B8()).tb();
                }
            }
        }

        /* JADX INFO: renamed from: dd.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
        class AsyncTaskC0449b extends f {
            AsyncTaskC0449b(SmartBulb smartBulb, AppManager appManager) {
                super(smartBulb, appManager, null);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.os.AsyncTask
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void onPostExecute(Void r12) {
                super.onPostExecute(r12);
                if (a.this.C8()) {
                    ((dd.c) a.this.B8()).tb();
                }
            }
        }

        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            ae.g gVarB = ae.g.b(((GetLightStateResponse) iOTResponse.getData()).getState());
            if (a.this.C8()) {
                ((dd.c) a.this.B8()).Ya(gVarB);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f74612p, Log.getStackTraceString(iOTResponse.getException()));
            new AsyncTaskC0449b(a.this.f74621o, a.this.f74620k).execute(new Void[0]);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f74612p, "Could not get initial light state");
            new AsyncTaskC0448a(a.this.f74621o, a.this.f74620k).execute(new Void[0]);
        }
    }

    /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
    class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f74628d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f74628d = z11;
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d(com.tplinkra.iot.IOTResponse r4) {
            /*
                r3 = this;
                super.d(r4)
                java.lang.Object r4 = r4.getData()
                com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse r4 = (com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse) r4
                com.tplinkra.iot.devices.common.LightState r4 = r4.getLightState()
                java.lang.Integer r0 = r4.getRelayState()
                boolean r1 = r3.f74628d
                if (r0 == 0) goto L1d
                int r0 = r0.intValue()
                r2 = 1
                if (r0 != r2) goto L1d
                goto L1e
            L1d:
                r2 = 0
            L1e:
                dd.a r0 = dd.a.this
                boolean r0 = r0.C8()
                if (r0 == 0) goto L31
                dd.a r0 = dd.a.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                dd.c r0 = (dd.c) r0
                r0.Re(r2)
            L31:
                ae.g r4 = ae.g.b(r4)
                dd.a r0 = dd.a.this
                boolean r0 = r0.C8()
                if (r0 == 0) goto L4d
                if (r1 == 0) goto L4d
                if (r2 == 0) goto L4d
                dd.a r0 = dd.a.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                dd.c r0 = (dd.c) r0
                r0.Ya(r4)
                goto L60
            L4d:
                dd.a r0 = dd.a.this
                boolean r0 = r0.C8()
                if (r0 == 0) goto L60
                dd.a r0 = dd.a.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                dd.c r0 = (dd.c) r0
                r0.zb(r4)
            L60:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: dd.a.c.d(com.tplinkra.iot.IOTResponse):void");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f74612p, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f74612p, "Could not transition relay state");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (td0.c.q(iOTResponse) || !a.this.C8()) {
                return;
            }
            ((dd.c) a.this.B8()).Re(false);
        }
    }

    /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
    class d extends com.tplink.hellotp.util.c {
        d(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f74612p, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f74612p, "Could not transition brightness");
        }
    }

    /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
    class e extends com.tplink.hellotp.util.c {
        e(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            ae.g gVarB = ae.g.b(((TransitionLightStateResponse) iOTResponse.getData()).getLightState());
            if (a.this.C8()) {
                ((dd.c) a.this.B8()).zb(gVarB);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f74612p, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f74612p, "Could not set mode");
        }
    }

    /* JADX INFO: compiled from: AbstractSmartBulbDetailPresenter.java */
    private static class f extends AsyncTask<Void, Void, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AppManager f74632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SmartBulb f74633b;

        /* synthetic */ f(SmartBulb smartBulb, AppManager appManager, C0446a c0446a) {
            this(smartBulb, appManager);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            this.f74632a.getDiscoveryManager().A();
            return null;
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            super.onPreExecute();
            SmartBulb smartBulb = this.f74633b;
            if (smartBulb != null) {
                smartBulb.setLocalOnline(false);
                this.f74633b.setCloudOnline(false);
            }
        }

        private f(SmartBulb smartBulb, AppManager appManager) {
            this.f74633b = smartBulb;
            this.f74632a = appManager;
        }
    }

    public a(String str, g gVar) {
        this.f74613b = gVar.c();
        this.f74618g = gVar.a();
        this.f74620k = gVar.b();
        I8(gVar.d());
        H8(str);
        this.f74619i = new cn.n(1.0d, 30.0d);
    }

    private void H8(String str) {
        this.f74614c = str;
        DeviceContext deviceContext = getDeviceContext();
        this.f74615d = deviceContext;
        try {
            this.f74616e = (AbstractLight) td0.c.n(deviceContext.getDeviceType(), this.f74615d.getModel());
        } catch (Exception e11) {
            r.b(f74612p, Log.getStackTraceString(e11));
            this.f74616e = new com.tplinkra.light.lball.SmartBulb(MessageBrokerFactory.getDefaultMessageBroker());
        }
    }

    private void I8(SmartDevice smartDevice) {
        try {
            this.f74621o = (SmartBulb) smartDevice;
        } catch (ClassCastException e11) {
            r.b(f74612p, Log.getStackTraceString(e11));
        }
    }

    private void K8() {
        if (this.f74621o == null || !C8()) {
            return;
        }
        B8().Ya(ae.g.a(this.f74621o));
    }

    private void L8(DeviceContext deviceContext, Protocol protocol) {
        if (deviceContext != null) {
            try {
                ((DeviceContextImpl) deviceContext.m129clone()).setProtocol(protocol);
            } catch (ClassCastException e11) {
                r.g(f74612p, Log.getStackTraceString(e11));
            }
        }
    }

    @Override // dd.b
    public void F4(String str) {
        H8(str);
        if (!C8() || this.f74615d == null) {
            return;
        }
        B8().x2(this.f74615d);
    }

    @Override // dd.b
    public void G4(LightMode lightMode) {
        IOTContext iOTContextG8 = G8(Protocol.TCP);
        if (iOTContextG8 != null) {
            if (C8()) {
                B8().H6();
            }
            TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
            transitionLightStateRequest.setMode(lightMode);
            transitionLightStateRequest.setTransitionPeriod(0);
            this.f74616e.invoke(new IOTRequest(iOTContextG8, transitionLightStateRequest), new e(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.TRUE).f()));
        }
    }

    protected IOTContext G8(Protocol protocol) {
        if (this.f74615d == null) {
            this.f74615d = getDeviceContext();
        }
        L8(this.f74615d, protocol);
        return ContextFactory.b(td0.c.o(this.f74618g), this.f74615d);
    }

    @Override // dd.b
    public void I4() {
        IOTContext iOTContextG8 = G8(Protocol.TCP);
        if (iOTContextG8 != null) {
            this.f74616e.invoke(new IOTRequest(iOTContextG8, this.f74617f), new C0446a(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.TRUE).f()));
        }
    }

    protected boolean J8(boolean z11) {
        return this.f74619i.d(z11);
    }

    @Override // dd.b
    public void M6(int i11, boolean z11) {
        IOTContext iOTContextG8 = G8(z11 ? Protocol.TCP : Protocol.UDP);
        if (iOTContextG8 == null || J8(z11)) {
            return;
        }
        if (C8()) {
            B8().H6();
        }
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(Integer.valueOf(i11));
        setBrightnessRequest.setTransitionPeriod(Integer.valueOf(BR.onBoardingViewModel));
        this.f74616e.invoke(new IOTRequest(iOTContextG8, setBrightnessRequest), new d(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.valueOf(z11)).f()));
    }

    @Override // dd.b
    public void Q5(boolean z11) {
        IOTContext iOTContextG8 = G8(Protocol.TCP);
        if (iOTContextG8 != null) {
            if (C8()) {
                B8().H6();
            }
            TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
            transitionLightStateRequest.setRelayState(Integer.valueOf(z11 ? 1 : 0));
            transitionLightStateRequest.setTransitionPeriod(0);
            this.f74616e.invoke(new IOTRequest(iOTContextG8, transitionLightStateRequest), new c(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.TRUE).f(), z11));
        }
    }

    @Override // dd.b
    public void a2() {
        K8();
        IOTContext iOTContextG8 = G8(Protocol.TCP);
        if (iOTContextG8 != null) {
            this.f74616e.invoke(new IOTRequest(iOTContextG8, this.f74617f), new b(new b.C0358b().g(this.f74615d).j(iOTContextG8.getUserContext()).i(Boolean.TRUE).f()));
        }
    }

    protected DeviceContext getDeviceContext() {
        return ((DeviceList) this.f74620k.getSavedDevices()).getByDeviceId(this.f74614c);
    }
}
