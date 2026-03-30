package j9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ActivityCenterFilterBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b> f79909a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f79910b;

    public b(d dVar) {
        this.f79910b = dVar;
    }

    private void b() {
        d dVar = this.f79910b;
        if (dVar == null) {
            return;
        }
        dVar.Y0(this.f79909a.size());
    }

    public List<z9.a> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b> it = this.f79909a.values().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().build());
        }
        return arrayList;
    }

    public void c(com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b bVar) {
        this.f79909a.put(bVar.b(), bVar);
        b();
    }

    public void d(com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b bVar) {
        this.f79909a.remove(bVar.b());
        b();
    }

    public int e() {
        for (com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b bVar : this.f79909a.values()) {
            if (!bVar.a()) {
                return bVar.getErrorCode();
            }
        }
        return 1;
    }
}
