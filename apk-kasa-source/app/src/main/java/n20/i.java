package n20;

import com.tplink.libtapocameranetwork.model.Schedule;

/* JADX INFO: compiled from: MsgPushSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f83126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f83127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Schedule f83128d;

    public Schedule a() {
        return this.f83128d;
    }

    public boolean b() {
        return this.f83127c;
    }

    public boolean c() {
        return this.f83125a;
    }

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean d() {
        return this.f83126b;
    }

    public void e(boolean z11) {
        this.f83127c = z11;
    }

    public void f(boolean z11) {
        this.f83125a = z11;
    }

    public void g(boolean z11) {
        this.f83126b = z11;
    }

    public void h(Schedule schedule) {
        this.f83128d = schedule;
    }
}
