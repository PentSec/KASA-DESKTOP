package zl;

import android.graphics.drawable.Drawable;
import com.tplink.hellotp.features.rules.RouterRuleType;
import com.tplink.hellotp.features.rules.builder.rulebuildingsteps.RuleBuildingType;

/* JADX INFO: compiled from: RuleBuildingViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f93934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f93935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Drawable f93936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f93938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f93939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f93940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RouterRuleType f93941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RuleBuildingType f93942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f93943j;

    public b(int i11, int i12, Drawable drawable, String str, String str2, int i13, int i14, RouterRuleType routerRuleType, RuleBuildingType ruleBuildingType) {
        this.f93934a = i11;
        this.f93935b = i12;
        this.f93936c = drawable;
        this.f93937d = str;
        this.f93938e = str2;
        this.f93939f = i13;
        this.f93940g = i14;
        this.f93941h = routerRuleType;
        this.f93942i = ruleBuildingType;
    }

    public int a() {
        return this.f93939f;
    }

    public int b() {
        return this.f93940g;
    }

    public Drawable c() {
        return this.f93936c;
    }

    public RuleBuildingType d() {
        return this.f93942i;
    }

    public String e() {
        return this.f93938e;
    }

    public String f() {
        return this.f93937d;
    }

    public int g() {
        return this.f93934a;
    }

    public int h() {
        return this.f93935b;
    }

    public boolean i() {
        return this.f93943j;
    }

    public void j(int i11) {
        this.f93939f = i11;
    }

    public void k(Drawable drawable) {
        this.f93936c = drawable;
    }

    public void l(String str) {
        this.f93938e = str;
    }

    public void m(String str) {
        this.f93937d = str;
    }

    public void n(boolean z11) {
        this.f93943j = z11;
    }
}
