package ri;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: NavigationLog.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<Integer, Integer> f88325a = new LinkedHashMap();

    public void a() {
        this.f88325a.clear();
    }

    public boolean b(int i11) {
        return this.f88325a.containsKey(Integer.valueOf(i11));
    }

    public int c(int i11) {
        Integer num = this.f88325a.get(Integer.valueOf(i11));
        if (num == null) {
            return -1;
        }
        this.f88325a.remove(Integer.valueOf(i11));
        return num.intValue();
    }

    public void d(int i11, int i12) {
        this.f88325a.put(Integer.valueOf(i11), Integer.valueOf(i12));
    }
}
