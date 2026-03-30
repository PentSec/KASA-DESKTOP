package f;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CompoundTrimPathContent.java */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<s> f75485a = new ArrayList();

    void a(s sVar) {
        this.f75485a.add(sVar);
    }

    public void b(Path path) {
        for (int size = this.f75485a.size() - 1; size >= 0; size--) {
            n.j.b(path, this.f75485a.get(size));
        }
    }
}
