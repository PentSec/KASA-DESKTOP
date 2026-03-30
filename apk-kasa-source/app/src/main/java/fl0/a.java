package fl0;

import android.content.res.ColorStateList;
import android.graphics.Color;

/* JADX INFO: compiled from: ColorState.java */
/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f76066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f76067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f76068c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f76069d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f76070e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    String f76071f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    String f76072g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    String f76073h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    String f76074i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f76075j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    String f76076k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    String f76077l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    String f76078m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    String f76079n;

    private String a(String str) {
        if (str.startsWith("#")) {
            return str;
        }
        a aVarG = f.d().g(str);
        if (aVarG == null) {
            return null;
        }
        if (aVarG.b()) {
            return aVarG.f76079n;
        }
        if (!hl0.c.f77465a) {
            return null;
        }
        hl0.c.a("ColorState", str + " cannot reference " + aVarG.f76067b);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.content.res.ColorStateList d() {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fl0.a.d():android.content.res.ColorStateList");
    }

    public boolean b() {
        return this.f76066a;
    }

    ColorStateList c() {
        return this.f76066a ? ColorStateList.valueOf(Color.parseColor(this.f76079n)) : d();
    }
}
