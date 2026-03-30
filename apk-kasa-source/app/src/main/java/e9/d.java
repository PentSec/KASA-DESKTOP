package e9;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.common.h;
import com.tplink.hellotp.features.accountmanagement.accountsetting.AccountSettingCountry;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libbaseui.base.utils.login.CloudRegionCode;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.CreateAccountSettingRequest;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import com.tplinkra.legalese.impl.RetrieveLatestLegalDocumentsRequest;
import com.tplinkra.legalese.impl.RetrieveLatestLegalDocumentsResponse;
import com.tplinkra.network.transport.http.HttpClient;
import com.tplinkra.network.transport.http.HttpResponseType;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: AccountSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<e9.b> implements e9.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f74994i = "d";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f74996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private UserContext f74997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e9.c f74998e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f74999f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private Callable f75000g = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ExecutorService f74995b = Executors.newSingleThreadExecutor();

    /* JADX INFO: compiled from: AccountSettingPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AccountSettingCountry f75001d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, AccountSettingCountry accountSettingCountry) {
            super(bVar);
            this.f75001d = accountSettingCountry;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(d.f74994i, "createAccountSetting onComplete");
            d.this.J8(this.f75001d.getCode());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f74994i, "createAccountSetting onException :" + iOTResponse.getException().getMessage());
            if (d.this.C8()) {
                d.this.B8().Jd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f74994i, "createAccountSetting onFailed :" + iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().Jd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().onFinish();
            }
        }
    }

    /* JADX INFO: compiled from: AccountSettingPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if ((iOTResponse == null || iOTResponse.getData() == null) && d.this.C8()) {
                d.this.B8().Jd();
            }
            RetrieveLatestLegalDocumentsResponse retrieveLatestLegalDocumentsResponse = (RetrieveLatestLegalDocumentsResponse) iOTResponse.getData();
            if (retrieveLatestLegalDocumentsResponse != null && retrieveLatestLegalDocumentsResponse.getLatest() != null) {
                rh.b.f(d.this.f74996c).h(retrieveLatestLegalDocumentsResponse.getLatest());
            }
            if (d.this.C8()) {
                d.this.B8().Wa();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f74994i, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                d.this.B8().Jd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f74994i, "retrieveLatestLegalDocument failed: " + iOTResponse.getMsg());
            if (d.this.C8()) {
                d.this.B8().Jd();
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().onFinish();
            }
        }
    }

    /* JADX INFO: compiled from: AccountSettingPresenter.java */
    class c implements Callable {
        c() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            ByteArrayInputStream byteArrayInputStream;
            try {
                HttpClient httpClient = new HttpClient(Utils.G(), "https://assets.tplinkra.com/datasets/country-codes.json");
                httpClient.setResponseType(HttpResponseType.BYTES);
                httpClient.setRequestMethod(SSLClient.HTTP_GET);
                byteArrayInputStream = new ByteArrayInputStream(httpClient.k().getBytes());
            } catch (Exception unused) {
                r.b(d.f74994i, "Download account setting json failed.");
                byteArrayInputStream = null;
            }
            if (byteArrayInputStream == null) {
                return "";
            }
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(byteArrayInputStream, Charset.forName("UTF-8")), 8);
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        byteArrayInputStream.close();
                        return sb2.toString();
                    }
                    sb2.append(line + "\n");
                }
            } catch (Exception unused2) {
                r.b(d.f74994i, "Parse account setting json failed.");
                return "";
            }
        }
    }

    public d(Context context, UserContext userContext, boolean z11) {
        this.f74996c = context;
        this.f74997d = userContext;
        this.f74998e = e9.c.d(context);
        this.f74999f = z11;
    }

    private void D8(AccountSettingCountry accountSettingCountry) {
        CloudClient authenticationClient = ClientFactory.getAuthenticationClient();
        CreateAccountSettingRequest createAccountSettingRequest = new CreateAccountSettingRequest();
        AccountSetting accountSetting = new AccountSetting();
        accountSetting.setCountryCode(accountSettingCountry.getCode());
        accountSetting.setLocale(I8());
        createAccountSettingRequest.setAccountSetting(accountSetting);
        authenticationClient.invoke(IOTRequest.builder().withRequest(createAccountSettingRequest).withUserContext(this.f74997d).build(), new a(new b.C0358b().i(Boolean.FALSE).f(), accountSettingCountry));
    }

    @NonNull
    private String H8() {
        String country;
        String networkCountryIso;
        if (this.f74999f) {
            country = e9.c.d(this.f74996c).b();
            if (!TextUtils.isEmpty(country)) {
                return country;
            }
        } else {
            country = "";
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f74996c.getSystemService("phone");
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (simCountryIso != null && simCountryIso.length() == 2) {
                country = simCountryIso;
            } else if (telephonyManager.getPhoneType() != 2 && (networkCountryIso = telephonyManager.getNetworkCountryIso()) != null && networkCountryIso.length() == 2) {
                country = networkCountryIso;
            }
            if (TextUtils.isEmpty(country)) {
                country = this.f74996c.getResources().getConfiguration().locale.getCountry();
            }
        } catch (Exception e11) {
            r.b(f74994i, "get default country code exception" + e11.getMessage());
        }
        return country.toUpperCase();
    }

    private String I8() {
        return new pa.b(pa.c.c(this.f74996c)).g(h.d(), h.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8(String str) {
        RetrieveLatestLegalDocumentsRequest retrieveLatestLegalDocumentsRequest = new RetrieveLatestLegalDocumentsRequest();
        retrieveLatestLegalDocumentsRequest.setCountry(str);
        ClientFactory.getLegaleseClient().invoke(IOTRequest.builder().withRequest(retrieveLatestLegalDocumentsRequest).build(), new b(new b.C0358b().i(Boolean.FALSE).f()));
    }

    @Override // e9.a
    public void F3(Context context) {
        ArrayList arrayList = new ArrayList();
        int size = 0;
        for (CloudRegionCode cloudRegionCode : CloudRegionCode.values()) {
            AccountSettingCountry accountSettingCountry = new AccountSettingCountry();
            accountSettingCountry.setCode(cloudRegionCode.getRegionCode());
            accountSettingCountry.setName(context.getString(cloudRegionCode.getResId()));
            accountSettingCountry.setEea(Boolean.valueOf(cloudRegionCode.isEu()));
            String strH8 = H8();
            if (strH8 != null && strH8.equals(cloudRegionCode.getRegionCode())) {
                accountSettingCountry.setSelected(Boolean.TRUE);
                size = arrayList.size();
            }
            arrayList.add(accountSettingCountry);
        }
        if (C8()) {
            B8().Ef(arrayList, size);
        }
    }

    @Override // e9.a
    public void V1(AccountSettingCountry accountSettingCountry, boolean z11) {
        this.f74998e.e(accountSettingCountry.getCode());
        if (z11) {
            return;
        }
        D8(accountSettingCountry);
    }
}
