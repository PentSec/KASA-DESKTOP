package rd0;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.features.accountmanagement.login.postlogin.PostLoginTasksService;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libbaseui.kasa.account.iKasaLoginProvider;
import com.tplinkra.android.shared.SDKAccountManager;

/* JADX INFO: compiled from: KasaLoginProvider.java */
/* JADX INFO: loaded from: classes6.dex */
@Route(path = "/kasaacount/loginRequest")
public class e implements iKasaLoginProvider {
    @Override // com.tplink.libbaseui.kasa.account.iKasaLoginProvider
    public void W() {
        PostLoginTasksService.INSTANCE.a(AppContext.f64084c);
        SDKAccountManager.getInstance().setPassword(zd0.a.r().P());
    }

    @Override // com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        qb0.a.e("KasaLoginProvider init");
    }
}
