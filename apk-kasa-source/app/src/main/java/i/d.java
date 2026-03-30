package i;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: KeyPath.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f77661c = new d("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f77662a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private e f77663b;

    public d(String... strArr) {
        this.f77662a = Arrays.asList(strArr);
    }

    private boolean b() {
        return this.f77662a.get(r0.size() - 1).equals("**");
    }

    private boolean f(String str) {
        return "__container".equals(str);
    }

    @CheckResult
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public d a(String str) {
        d dVar = new d(this);
        dVar.f77662a.add(str);
        return dVar;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean c(String str, int i11) {
        if (i11 >= this.f77662a.size()) {
            return false;
        }
        boolean z11 = i11 == this.f77662a.size() - 1;
        String str2 = this.f77662a.get(i11);
        if (!str2.equals("**")) {
            return (z11 || (i11 == this.f77662a.size() + (-2) && b())) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z11 && this.f77662a.get(i11 + 1).equals(str)) {
            return i11 == this.f77662a.size() + (-2) || (i11 == this.f77662a.size() + (-3) && b());
        }
        if (z11) {
            return true;
        }
        int i12 = i11 + 1;
        if (i12 < this.f77662a.size() - 1) {
            return false;
        }
        return this.f77662a.get(i12).equals(str);
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public e d() {
        return this.f77663b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int e(String str, int i11) {
        if (f(str)) {
            return 0;
        }
        if (this.f77662a.get(i11).equals("**")) {
            return (i11 != this.f77662a.size() - 1 && this.f77662a.get(i11 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public String g() {
        return this.f77662a.toString();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean h(String str, int i11) {
        if (f(str)) {
            return true;
        }
        if (i11 >= this.f77662a.size()) {
            return false;
        }
        return this.f77662a.get(i11).equals(str) || this.f77662a.get(i11).equals("**") || this.f77662a.get(i11).equals("*");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean i(String str, int i11) {
        return "__container".equals(str) || i11 < this.f77662a.size() - 1 || this.f77662a.get(i11).equals("**");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public d j(e eVar) {
        d dVar = new d(this);
        dVar.f77663b = eVar;
        return dVar;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("KeyPath{keys=");
        sb2.append(this.f77662a);
        sb2.append(",resolved=");
        sb2.append(this.f77663b != null);
        sb2.append('}');
        return sb2.toString();
    }

    private d(d dVar) {
        this.f77662a = new ArrayList(dVar.f77662a);
        this.f77663b = dVar.f77663b;
    }
}
