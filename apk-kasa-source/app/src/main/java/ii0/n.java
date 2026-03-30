package ii0;

import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Hashtable f78520a = new Hashtable();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Vector f78521b = new Vector();

    public m a() {
        l[] lVarArr = new l[this.f78521b.size()];
        for (int i11 = 0; i11 != this.f78521b.size(); i11++) {
            lVarArr[i11] = (l) this.f78520a.get(this.f78521b.elementAt(i11));
        }
        return new m(lVarArr);
    }

    public boolean b() {
        return this.f78521b.isEmpty();
    }
}
