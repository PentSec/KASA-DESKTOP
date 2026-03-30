package k70;

import android.app.Application;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: IAMContext.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Application f80662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n7.b f80663b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private j70.h f80664c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f80665d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f80666e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f80667f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f80668g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f80669h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private List<String> f80670i;

    /* JADX INFO: compiled from: IAMContext.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private c f80671a = new c();

        public c a() {
            return this.f80671a;
        }

        public b b(String str) {
            this.f80671a.i(str);
            return this;
        }

        public b c(String str) {
            this.f80671a.j(str);
            return this;
        }

        public b d(Application application) {
            this.f80671a.k(application);
            return this;
        }

        public b e(boolean z11) {
            this.f80671a.l(z11);
            return this;
        }

        public b f(j70.h hVar) {
            this.f80671a.m(hVar);
            return this;
        }

        public b g(List<String> list) {
            this.f80671a.n(list);
            return this;
        }

        public b h(n7.b bVar) {
            this.f80671a.o(bVar);
            return this;
        }
    }

    public String a() {
        return this.f80669h;
    }

    public String b() {
        return this.f80668g;
    }

    public Application c() {
        return this.f80662a;
    }

    public j70.h d() {
        return this.f80664c;
    }

    public List<String> e() {
        return this.f80670i;
    }

    public int f() {
        return this.f80666e;
    }

    public n7.b g() {
        return this.f80663b;
    }

    public boolean h() {
        return this.f80665d;
    }

    public void i(String str) {
        this.f80669h = str;
    }

    public void j(String str) {
        this.f80668g = str;
    }

    public void k(Application application) {
        this.f80662a = application;
    }

    public void l(boolean z11) {
        this.f80665d = z11;
    }

    public void m(j70.h hVar) {
        this.f80664c = hVar;
    }

    public void n(List<String> list) {
        this.f80670i = list;
    }

    public void o(n7.b bVar) {
        this.f80663b = bVar;
    }

    private c() {
        this.f80665d = false;
        this.f80666e = 4;
        this.f80667f = "";
        this.f80670i = Arrays.asList("splash", "webpage", "notification+webpage", HitTask.PushType.MODAL, HitTask.PushType.NOTIFICATION_MODAL, HitTask.PushType.BANNER, HitTask.PushType.RATING);
    }
}
