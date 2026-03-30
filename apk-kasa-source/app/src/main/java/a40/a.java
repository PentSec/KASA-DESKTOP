package a40;

import b40.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpanalytics.bean.ScreenViewParams;
import w30.e;
import x30.b;

/* JADX INFO: compiled from: TAMScreenView.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends s30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f113b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f114c;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f114c = true;
        this.f113b = bVar;
    }

    public void b() {
        this.f114c = true;
    }

    public void c(String str) {
        f40.b bVar = new f40.b(FirebaseAnalytics.Event.SCREEN_VIEW, this.f88681a);
        bVar.d(new ScreenViewParams(str));
        d40.b bVarA = f40.a.a(bVar);
        if (bVarA != null) {
            this.f113b.i(bVarA);
            if (this.f114c) {
                return;
            }
            f.m().d();
        }
    }

    public void d(String str, String str2) {
        f40.b bVar = new f40.b(FirebaseAnalytics.Event.SCREEN_VIEW, this.f88681a);
        ScreenViewParams screenViewParams = new ScreenViewParams(str2);
        screenViewParams.setScreenClass(str);
        bVar.d(screenViewParams);
        d40.b bVarA = f40.a.a(bVar);
        if (bVarA != null) {
            this.f113b.i(bVarA);
            if (this.f114c) {
                return;
            }
            f.m().d();
        }
    }

    public void e() {
        this.f114c = false;
    }
}
