package ph;

import android.text.TextUtils;
import com.tplink.common.a;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.impl.LogoutRequest;
import com.tplinkra.iot.authentication.impl.LogoutResponse;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.LoginRequest;
import com.tplinkra.tplink.appserver.impl.LoginResponse;

/* JADX INFO: compiled from: KasaWebPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<ph.b> implements ph.a<ph.b> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f86530e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f86531b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f86532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f86533d;

    /* JADX INFO: compiled from: KasaWebPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, LoginResponse.class)) {
                LoginResponse loginResponse = (LoginResponse) iOTResponse.getData();
                c.this.f86533d = loginResponse.getToken();
                if (c.this.C8()) {
                    String strB = c.this.f86532c.b(c.this.f86533d, c.this.f86531b.X());
                    if (TextUtils.isEmpty(strB)) {
                        c.this.B8().n(new IOTResponse(IOTResponseStatus.FAILED));
                    } else {
                        c.this.B8().lb(strB);
                    }
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f86530e, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().Nf(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String msg = iOTResponse.getMsg();
            r.b(c.f86530e, "Could not login: " + msg);
            if (c.this.C8()) {
                c.this.B8().Nf(iOTResponse);
            }
        }
    }

    /* JADX INFO: compiled from: KasaWebPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, LogoutResponse.class) && c.this.C8()) {
                c.this.B8().o7();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f86530e, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().o7();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            String msg = iOTResponse.getMsg();
            r.b(c.f86530e, "Could not logout" + msg);
            if (c.this.C8()) {
                c.this.B8().o7();
            }
        }
    }

    public c(zd0.a aVar, e eVar) {
        this.f86531b = aVar;
        this.f86532c = eVar;
    }

    @Override // ph.a
    public void H1() {
        String strE = this.f86531b.E();
        String strP = this.f86531b.P();
        String strV = this.f86531b.V();
        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail(strE);
        loginRequest.setPassword(strP);
        loginRequest.setTerminalId(strV);
        loginRequest.setTerminalMeta("1");
        a.Companion companion = com.tplink.common.a.INSTANCE;
        loginRequest.setTerminalName(companion.b());
        loginRequest.setAppServerUrl(this.f86531b.u());
        loginRequest.setAppType(this.f86532c.e());
        loginRequest.setAppVersion(this.f86532c.f());
        loginRequest.setPlatform(companion.a());
        AppServerFactory.getInstance().invoke(IOTRequest.builder().withRequest(loginRequest).build(), new a());
    }

    @Override // ph.a
    public void K7(String str) {
        String strD = this.f86532c.d(str);
        if (TextUtils.isEmpty(strD)) {
            r.b(f86530e, "Could not parse for token");
            strD = this.f86533d;
        }
        if (TextUtils.isEmpty(strD) && C8()) {
            B8().o7();
        }
        String strE = this.f86531b.E();
        String strV = this.f86531b.V();
        UserContextImpl userContextImpl = new UserContextImpl();
        userContextImpl.setAccountToken(strD);
        userContextImpl.setTerminalId(strV);
        userContextImpl.setAppServerUrl(this.f86531b.u());
        IOTContext iOTContextB = ContextFactory.b(userContextImpl, null);
        LogoutRequest logoutRequest = new LogoutRequest();
        logoutRequest.setEmail(strE);
        logoutRequest.setClientId(Configuration.getConfig().getIot().getIotCloud().getClientId());
        ClientFactory.getAuthenticationClient().invoke(td0.c.l(iOTContextB, logoutRequest), new b());
    }
}
