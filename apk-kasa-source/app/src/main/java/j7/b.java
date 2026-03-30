package j7;

import android.app.Application;
import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.ScreenStartUpManager;
import com.tplink.libbaseui.base.core.AppContext;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import x7.i;
import x7.l;

/* JADX INFO: compiled from: KasaUIModuleUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Application f79905a;

    /* JADX INFO: renamed from: j7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class C0556b extends g7.c {
        private C0556b() {
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            zd0.a.n0(b.f79905a).l0(b.f79905a);
        }
    }

    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class c extends g7.c {
        private c() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Arrays.asList(AppContext.e.class, e.class, g.class, C0556b.class, d.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.c
        public boolean h() {
            return false;
        }

        @Override // g7.b
        public void run() {
            ScreenStartUpManager.c().b(b.f79905a);
        }
    }

    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class d extends g7.c {
        private d() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(AppContext.k.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.b
        public void run() {
            qd0.a.b(b.f79905a);
        }
    }

    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class e extends g7.c {
        private e() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Arrays.asList(AppContext.d.class, AppContext.k.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.c
        @NonNull
        public ExecutorService g() {
            return g7.a.a();
        }

        @Override // g7.b
        public void run() {
            j7.a.c(b.f79905a);
        }
    }

    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class f extends g7.c {
        private f() {
        }

        @Override // g7.b
        public void run() {
            wm.a.b(new wm.a());
            Logger.getLogger("KasaUI Module").setLevel(Level.FINEST);
        }
    }

    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class g extends g7.c {
        private g() {
        }

        @Override // g7.c
        @Nullable
        public List<Class<? extends g7.c>> a() {
            return Collections.singletonList(e.class);
        }

        @Override // g7.c
        public boolean c() {
            return true;
        }

        @Override // g7.c
        public boolean h() {
            return true;
        }

        @Override // g7.b
        public void run() {
            i.u().r(b.f79905a);
        }
    }

    /* JADX INFO: compiled from: KasaUIModuleUtils.java */
    private static class h extends g7.c {
        private h() {
        }

        @Override // g7.b
        public void run() {
            l.x().X(b.f79905a, false);
        }
    }

    public static Application b() {
        return f79905a;
    }

    public static void c(Application application, g7.f fVar) {
        Trace.beginSection("KasaUIModuleUtils2.init");
        f79905a = application;
        fVar.a(new e()).a(new g()).a(new C0556b()).a(new d()).a(new h()).a(new c()).a(new f());
        Trace.endSection();
    }
}
