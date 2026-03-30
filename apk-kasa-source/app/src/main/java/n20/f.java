package n20;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CoverConfigSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<e> f83115b = new ArrayList();

    public List<e> a() {
        return this.f83115b;
    }

    public boolean b() {
        return this.f83114a;
    }

    public void c(boolean z11) {
        this.f83114a = z11;
    }

    public void d(List<e> list) {
        this.f83115b.clear();
        this.f83115b.addAll(list);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return fVar.f83114a == this.f83114a && fVar.f83115b.equals(this.f83115b);
    }
}
