package r9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ActivityCenterFilterBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c> f87771a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f87772b;

    private void b() {
        d dVar = this.f87772b;
        if (dVar == null) {
            return;
        }
        dVar.Y0(this.f87771a.size());
    }

    public List<z9.a> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c> it = this.f87771a.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().build());
        }
        return arrayList;
    }

    public void c(com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c cVar) {
        this.f87771a.put(cVar.b(), cVar);
        b();
    }

    public void d(com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c cVar) {
        this.f87771a.remove(cVar.b());
        b();
    }

    public void e(d dVar) {
        this.f87772b = dVar;
    }

    public int f() {
        for (com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c cVar : this.f87771a.values()) {
            if (!cVar.a()) {
                return cVar.getErrorCode();
            }
        }
        return 1;
    }
}
