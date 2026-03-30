package qa;

import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingResponse;
import com.tplinkra.iot.authentication.impl.UpdateAccountSettingRequest;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iotclient.ClientFactory;

/* JADX INFO: compiled from: EditLocaleSettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<qa.b> implements qa.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f87063c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f87064b;

    /* JADX INFO: compiled from: EditLocaleSettingPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, RetrieveAccountSettingResponse.class)) {
                AccountSetting accountSetting = ((RetrieveAccountSettingResponse) iOTResponse.getData()).getAccountSetting();
                if (!c.this.C8() || accountSetting == null) {
                    return;
                }
                c.this.B8().O3(accountSetting.getLocale());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(c.f87063c, "Failed to retrieve account setting", iOTResponse.getException());
            if (c.this.C8()) {
                c.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f87063c, "Failed to retrieve account setting " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: EditLocaleSettingPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.c(c.f87063c, "Failed to update account setting", iOTResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f87063c, "Failed to update account setting " + iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar) {
        this.f87064b = aVar;
    }

    @Override // qa.a
    public void T5() {
        RetrieveAccountSettingRequest retrieveAccountSettingRequest = new RetrieveAccountSettingRequest();
        UserContext userContextO = td0.c.o(this.f87064b);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().withRequest(retrieveAccountSettingRequest).withUserContext(userContextO).build(), new a(new b.C0358b().j(userContextO).f()));
    }

    @Override // qa.a
    public void q3(String str) {
        UpdateAccountSettingRequest updateAccountSettingRequest = new UpdateAccountSettingRequest();
        AccountSetting accountSetting = new AccountSetting();
        accountSetting.setLocale(str);
        updateAccountSettingRequest.setAccountSetting(accountSetting);
        UserContext userContextO = td0.c.o(this.f87064b);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().withRequest(updateAccountSettingRequest).withUserContext(userContextO).build(), new b(new b.C0358b().j(userContextO).f()));
    }
}
