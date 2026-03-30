package y30;

import com.tplink.libtpanalytics.bean.ExceptionParams;
import w30.e;
import y30.a;

/* JADX INFO: compiled from: TAMAppException.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends s30.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private y30.a f93035b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private x30.b f93036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a.InterfaceC0804a f93037d;

    /* JADX INFO: compiled from: TAMAppException.java */
    class a implements a.InterfaceC0804a {
        a() {
        }

        @Override // y30.a.InterfaceC0804a
        public void a(String str) {
            f40.b bVar = new f40.b("app_exception", ((s30.a) b.this).f88681a);
            bVar.d(new ExceptionParams(str, (System.currentTimeMillis() / 1000) + ""));
            d40.b bVarA = f40.a.a(bVar);
            if (bVarA != null) {
                b.this.f93036c.b(bVarA);
            }
        }
    }

    public b(e eVar, x30.b bVar) {
        super(eVar);
        a aVar = new a();
        this.f93037d = aVar;
        this.f93036c = bVar;
        this.f93035b = new y30.a(aVar);
    }

    @Override // s30.a
    protected void a(boolean z11) {
        if (z11) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(null);
    }
}
