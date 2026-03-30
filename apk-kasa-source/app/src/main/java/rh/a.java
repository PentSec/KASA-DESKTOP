package rh;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.common.h;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplinkra.common.utils.TextUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.CreateAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingResponse;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.legalese.impl.RetrieveLatestLegalDocumentsRequest;
import com.tplinkra.legalese.impl.RetrieveLatestLegalDocumentsResponse;
import com.tplinkra.legalese.impl.RetrieveUserConsentRequest;
import com.tplinkra.legalese.impl.RetrieveUserConsentResponse;
import com.tplinkra.legalese.model.LatestCountryLegalDocuments;
import com.tplinkra.legalese.model.UserConsent;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import x7.i;

/* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f88259j = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f88260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f88261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HandlerThread f88262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UserContext f88263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private g f88264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private e9.c f88265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private rh.b f88266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final CloudClient f88267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CloudClient f88268i;

    /* JADX INFO: renamed from: rh.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    class RunnableC0710a implements Runnable {
        RunnableC0710a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = a.this.n().iterator();
            while (it.hasNext()) {
                try {
                    if (!((c) it.next()).c()) {
                        if (a.this.f88264e != null) {
                            a.this.f88264e.b();
                            a.this.m();
                            return;
                        }
                        return;
                    }
                } catch (Exception e11) {
                    r.b(a.f88259j, Log.getStackTraceString(e11));
                    if (a.this.f88264e != null) {
                        a.this.f88264e.b();
                        a.this.m();
                        return;
                    }
                    return;
                }
            }
            com.tplink.hellotp.tpanalytics.a.d(i.u(), com.tplink.hellotp.tpanalytics.a.b(i.u()));
            g8.a.b(i.e());
            if (a.this.f88264e != null) {
                a.this.f88264e.onSuccess();
            }
            a.this.m();
        }
    }

    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f88264e != null) {
                a.this.f88264e.P();
            }
            a.this.m();
        }
    }

    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    private abstract class c {
        c() {
        }

        abstract boolean a(IOTResponse iOTResponse);

        abstract IOTResponse b();

        boolean c() {
            IOTResponse iOTResponseB = b();
            if (iOTResponseB == null) {
                return false;
            }
            if (iOTResponseB.getStatus() == IOTResponseStatus.SUCCESS) {
                if (a(iOTResponseB)) {
                    return true;
                }
                r.b(a.f88259j, "persist data for " + getClass().getSimpleName() + " failed.");
            } else {
                if (a.this.l(iOTResponseB)) {
                    r.a(a.f88259j, "data unavailable for " + getClass().getSimpleName());
                    return true;
                }
                if (iOTResponseB.getException() != null) {
                    r.b(a.f88259j, Log.getStackTraceString(iOTResponseB.getException()));
                } else {
                    r.b(a.f88259j, "retrieve data failed for " + getClass().getSimpleName() + "failed: " + iOTResponseB.getMsg());
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    private class d extends c {
        private d() {
            super();
        }

        @Override // rh.a.c
        boolean a(IOTResponse iOTResponse) {
            if (iOTResponse == null) {
                r.a("DebugCountryCode", "RetrieveAccountSettingRequest iotResponse is null");
                return false;
            }
            if (iOTResponse.getData() == null) {
                r.a("DebugCountryCode", "RetrieveAccountSettingRequest iotResponse.getData is null");
                return false;
            }
            AccountSetting accountSetting = ((RetrieveAccountSettingResponse) iOTResponse.getData()).getAccountSetting();
            if (accountSetting != null && !TextUtils.a(accountSetting.getCountryCode())) {
                String countryCode = accountSetting.getCountryCode();
                r.a("DebugCountryCode", "Kasa cloud persisting countryCode: " + countryCode);
                r.e("DebugCountryCode", "Basic cloud countryCode: " + zd0.b.f());
                return a.this.f88265f.e(countryCode);
            }
            try {
                zd0.a aVarS = zd0.a.s(i.e());
                if (!aVarS.c0() || !aVarS.k0()) {
                    return false;
                }
                if (!TextUtils.a(zd0.b.f())) {
                    return true;
                }
                r.a("DebugCountryCode", "no country code to persist");
                if (a.this.f88264e == null) {
                    return true;
                }
                a.this.f88264e.a();
                return true;
            } catch (Exception e11) {
                qb0.a.d(a.f88259j, Log.getStackTraceString(e11));
                return true;
            }
        }

        @Override // rh.a.c
        IOTResponse b() {
            IOTResponse iOTResponseInvoke = a.this.f88267h.invoke(IOTRequest.builder().withUserContext(a.this.f88263d).withRequest(new RetrieveAccountSettingRequest()).build());
            if (iOTResponseInvoke != null && a.this.l(iOTResponseInvoke)) {
                a.this.s();
            }
            return iOTResponseInvoke;
        }

        /* synthetic */ d(a aVar, RunnableC0710a runnableC0710a) {
            this();
        }
    }

    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    private class e extends c {
        private e() {
            super();
        }

        @Override // rh.a.c
        boolean a(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return false;
            }
            RetrieveLatestLegalDocumentsResponse retrieveLatestLegalDocumentsResponse = (RetrieveLatestLegalDocumentsResponse) iOTResponse.getData();
            LatestCountryLegalDocuments latest = retrieveLatestLegalDocumentsResponse.getLatest();
            if (latest == null) {
                r.a(a.f88259j, "no latest legal document data to persist");
                return true;
            }
            r.a(a.f88259j, "persisting LatestCountryLegalDocuments: " + Utils.A0(latest));
            return a.this.f88266g.h(retrieveLatestLegalDocumentsResponse.getLatest());
        }

        @Override // rh.a.c
        IOTResponse b() {
            RetrieveLatestLegalDocumentsRequest retrieveLatestLegalDocumentsRequest = new RetrieveLatestLegalDocumentsRequest();
            String strB = a.this.f88265f.b();
            if (TextUtils.a(strB)) {
                strB = "us".toUpperCase();
            }
            retrieveLatestLegalDocumentsRequest.setCountry(strB);
            return a.this.f88268i.invoke(IOTRequest.builder().withUserContext(a.this.f88263d).withRequest(retrieveLatestLegalDocumentsRequest).build());
        }

        /* synthetic */ e(a aVar, RunnableC0710a runnableC0710a) {
            this();
        }
    }

    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    private class f extends c {
        private f() {
            super();
        }

        @Override // rh.a.c
        boolean a(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return false;
            }
            UserConsent userConsent = ((RetrieveUserConsentResponse) iOTResponse.getData()).getUserConsent();
            if (userConsent == null) {
                r.a(a.f88259j, "no UserConsent data to persist");
                return true;
            }
            r.a(a.f88259j, "persisting UserConsent: " + Utils.A0(userConsent));
            a.this.f88266g.b();
            return a.this.f88266g.g(userConsent);
        }

        @Override // rh.a.c
        IOTResponse b() {
            RetrieveUserConsentRequest retrieveUserConsentRequest = new RetrieveUserConsentRequest();
            retrieveUserConsentRequest.setId("latest");
            return a.this.f88268i.invoke(IOTRequest.builder().withUserContext(a.this.f88263d).withRequest(retrieveUserConsentRequest).build());
        }

        /* synthetic */ f(a aVar, RunnableC0710a runnableC0710a) {
            this();
        }
    }

    /* JADX INFO: compiled from: UserConsentDataSynchronizer.java */
    public interface g {
        void P();

        void a();

        void b();

        void onSuccess();
    }

    public a(UserContext userContext, @Nullable g gVar, e9.c cVar, rh.b bVar) {
        HandlerThread handlerThread = new HandlerThread("UserConsentDataSync");
        this.f88262c = handlerThread;
        handlerThread.start();
        this.f88260a = new Handler(this.f88262c.getLooper());
        this.f88261b = new Handler(this.f88262c.getLooper());
        this.f88263d = userContext;
        this.f88264e = gVar;
        this.f88265f = cVar;
        this.f88266g = bVar;
        this.f88267h = ClientFactory.getAuthenticationClient();
        this.f88268i = ClientFactory.getLegaleseClient();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean l(IOTResponse iOTResponse) {
        return Utils.J(iOTResponse.getErrorCode(), 0) == -99126;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.f88264e = null;
        Handler handler = this.f88260a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f88260a.getLooper().quit();
        }
        HandlerThread handlerThread = this.f88262c;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<c> n() {
        ArrayList arrayList = new ArrayList();
        RunnableC0710a runnableC0710a = null;
        arrayList.add(new d(this, runnableC0710a));
        arrayList.add(new e(this, runnableC0710a));
        arrayList.add(new f(this, runnableC0710a));
        return arrayList;
    }

    private String o() {
        return new pa.b(pa.c.c(AppContext.f64084c)).g(h.d(), h.c());
    }

    private void p() {
        this.f88260a.post(new RunnableC0710a());
    }

    private void q() {
        this.f88261b.postDelayed(new b(), AbstractTrafficShapingHandler.DEFAULT_MAX_TIME);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s() {
        CreateAccountSettingRequest createAccountSettingRequest = new CreateAccountSettingRequest();
        AccountSetting accountSetting = new AccountSetting();
        String strF = zd0.b.f();
        if (TextUtils.a(strF)) {
            return false;
        }
        accountSetting.setCountryCode(strF);
        accountSetting.setLocale(o());
        createAccountSettingRequest.setAccountSetting(accountSetting);
        IOTResponse iOTResponseInvoke = this.f88267h.invoke(IOTRequest.builder().withUserContext(this.f88263d).withRequest(createAccountSettingRequest).build());
        if (iOTResponseInvoke == null || iOTResponseInvoke.getStatus() != IOTResponseStatus.SUCCESS) {
            return false;
        }
        return this.f88265f.e(strF);
    }

    public void r() {
        q();
        p();
    }
}
