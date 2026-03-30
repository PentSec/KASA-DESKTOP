package y6;

/* JADX INFO: compiled from: DimensionStatus.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f93093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f93094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f93095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f93096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f93097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f93098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f93099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f93100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f93101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f93102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f93103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f93104n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a[] f93105o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f93106a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f93107b;

    static {
        a aVar = new a(0, false);
        f93093c = aVar;
        a aVar2 = new a(1, true);
        f93094d = aVar2;
        a aVar3 = new a(2, false);
        f93095e = aVar3;
        a aVar4 = new a(3, true);
        f93096f = aVar4;
        a aVar5 = new a(4, false);
        f93097g = aVar5;
        a aVar6 = new a(5, true);
        f93098h = aVar6;
        a aVar7 = new a(6, false);
        f93099i = aVar7;
        a aVar8 = new a(7, true);
        f93100j = aVar8;
        a aVar9 = new a(8, false);
        f93101k = aVar9;
        a aVar10 = new a(9, true);
        f93102l = aVar10;
        a aVar11 = new a(10, false);
        f93103m = aVar11;
        a aVar12 = new a(10, true);
        f93104n = aVar12;
        f93105o = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12};
    }

    private a(int i11, boolean z11) {
        this.f93106a = i11;
        this.f93107b = z11;
    }

    public boolean a(a aVar) {
        int i11 = this.f93106a;
        int i12 = aVar.f93106a;
        return i11 < i12 || ((!this.f93107b || f93102l == this) && i11 == i12);
    }

    public a b() {
        return !this.f93107b ? f93105o[this.f93106a + 1] : this;
    }

    public a c() {
        if (!this.f93107b) {
            return this;
        }
        a aVar = f93105o[this.f93106a - 1];
        return !aVar.f93107b ? aVar : f93093c;
    }
}
