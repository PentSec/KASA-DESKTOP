package g9;

import android.app.Activity;
import com.tplink.hellotp.model.AccountManager;
import vm.h;

/* JADX INFO: compiled from: SetLocationPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccountManager f76484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h f76485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private zd0.a f76486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private rh.b f76487e;

    public c(AccountManager accountManager, h hVar, zd0.a aVar, rh.b bVar) {
        this.f76484b = accountManager;
        this.f76485c = hVar;
        this.f76486d = aVar;
        this.f76487e = bVar;
    }

    @Override // g9.a
    public void G3(Activity activity) {
        this.f76485c.i(activity);
    }

    @Override // g9.a
    public void i7() {
        this.f76484b.a();
        if (C8()) {
            B8().u0();
        }
    }
}
