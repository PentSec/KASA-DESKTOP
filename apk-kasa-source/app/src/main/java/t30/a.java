package t30;

import android.text.TextUtils;
import com.tplink.libtpanalytics.bean.AppUpdateParams;
import com.tplink.libtpanalytics.bean.OSUpdateParams;
import i40.j;
import w30.e;
import w30.f;
import x30.b;

/* JADX INFO: compiled from: TAMAppLaunch.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends s30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f89893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89894c;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f89894c = false;
        this.f89893b = bVar;
    }

    private void b() {
        f.a().c();
        d40.b bVarA = f40.a.a(new f40.b("app_launch", this.f88681a));
        if (bVarA != null) {
            this.f89893b.c(bVarA);
        }
    }

    private void c() {
        String strG = j.j(this.f88681a.c()).g();
        String strD = this.f88681a.e().d();
        if (TextUtils.isEmpty(strG)) {
            j.j(this.f88681a.c()).o(strD);
            return;
        }
        if (strG.equals(strD)) {
            return;
        }
        j.j(this.f88681a.c()).o(strD);
        f40.b bVar = new f40.b("app_update", this.f88681a);
        bVar.d(new AppUpdateParams(strG));
        d40.b bVarA = f40.a.a(bVar);
        if (bVarA != null) {
            this.f89893b.d(bVarA);
        }
    }

    private void d() {
        String strK = j.j(this.f88681a.c()).k();
        String strJ = this.f88681a.e().j();
        if (TextUtils.isEmpty(strK)) {
            j.j(this.f88681a.c()).r(strJ);
            return;
        }
        if (strK.equals(strJ)) {
            return;
        }
        j.j(this.f88681a.c()).r(strJ);
        f40.b bVar = new f40.b("os_update", this.f88681a);
        bVar.d(new OSUpdateParams(strK));
        d40.b bVarA = f40.a.a(bVar);
        if (bVarA != null) {
            this.f89893b.h(bVarA);
        }
    }

    @Override // s30.a
    protected void a(boolean z11) {
        super.a(z11);
        this.f89894c = z11;
    }

    public void e() {
        if (this.f89894c) {
            b();
            d();
            c();
        }
    }
}
