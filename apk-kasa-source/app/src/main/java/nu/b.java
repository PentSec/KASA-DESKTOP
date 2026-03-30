package nu;

import androidx.annotation.ColorInt;

/* JADX INFO: compiled from: IndicatorConfig.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f83647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f83648b;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f83657k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f83649c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f83650d = nu.a.f83643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f83651e = nu.a.f83641b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f83652f = nu.a.f83642c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @ColorInt
    private int f83653g = 857548073;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @ColorInt
    private int f83654h = nu.a.f83640a;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f83655i = nu.a.f83646g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f83656j = nu.a.f83645f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f83658l = true;

    /* JADX INFO: compiled from: IndicatorConfig.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f83659a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f83660b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f83661c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f83662d;

        public a() {
            this(nu.a.f83644e);
        }

        public a(int i11) {
            this(i11, i11, i11, i11);
        }

        public a(int i11, int i12, int i13, int i14) {
            this.f83659a = i11;
            this.f83660b = i12;
            this.f83661c = i13;
            this.f83662d = i14;
        }
    }

    public int a() {
        return this.f83648b;
    }

    public int b() {
        return this.f83649c;
    }

    public int c() {
        return this.f83647a;
    }

    public int d() {
        return this.f83650d;
    }

    public a e() {
        if (this.f83657k == null) {
            q(new a());
        }
        return this.f83657k;
    }

    public int f() {
        return this.f83653g;
    }

    public int g() {
        return this.f83651e;
    }

    public int h() {
        return this.f83654h;
    }

    public int i() {
        return this.f83652f;
    }

    public boolean j() {
        return this.f83658l;
    }

    public b k(boolean z11) {
        this.f83658l = z11;
        return this;
    }

    public b l(int i11) {
        this.f83648b = i11;
        return this;
    }

    public b m(int i11) {
        this.f83649c = i11;
        return this;
    }

    public b n(int i11) {
        this.f83656j = i11;
        return this;
    }

    public b o(int i11) {
        this.f83647a = i11;
        return this;
    }

    public b p(int i11) {
        this.f83650d = i11;
        return this;
    }

    public b q(a aVar) {
        this.f83657k = aVar;
        return this;
    }

    public b r(int i11) {
        this.f83653g = i11;
        return this;
    }

    public b s(int i11) {
        this.f83651e = i11;
        return this;
    }

    public b t(int i11) {
        this.f83655i = i11;
        return this;
    }

    public b u(int i11) {
        this.f83654h = i11;
        return this;
    }

    public b v(int i11) {
        this.f83652f = i11;
        return this;
    }
}
