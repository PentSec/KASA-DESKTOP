package com.tplink.hellotp.features.legalconsent.returninguser;

import android.content.Context;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.libbaseui.base.utils.j;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: SelectCountryIntroPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements com.tplink.hellotp.features.legalconsent.returninguser.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AccountManager f17950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f17951c;

    /* JADX INFO: compiled from: SelectCountryIntroPresenter.java */
    class a implements df0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f17952a;

        a(Context context) {
            this.f17952a = context;
        }

        @Override // df0.a
        public void run() throws Exception {
            zd0.a.s(this.f17952a).q0();
            s30.e.p().f("");
            s30.e.p().a("");
            e70.e.t().clear();
            j.c();
            c.this.B8().ef();
        }
    }

    public c(AccountManager accountManager, zd0.a aVar) {
        this.f17950b = accountManager;
        this.f17951c = aVar;
    }

    @Override // com.tplink.hellotp.features.legalconsent.returninguser.a
    public void v6(Context context) {
        ((TPIoTClientManager) s7.b.a(u10.a.g(), TPIoTClientManager.class)).r2().k(new a(context)).C();
    }
}
