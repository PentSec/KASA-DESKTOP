package n20;

import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.IntrusionSchedule;
import com.tplink.libtapocameranetwork.model.LineCrossingDetectionRegion;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: LineCrossingSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83116a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<LineCrossingDetectionRegion> f83117b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<DayOfWeek, List<IntrusionSchedule>> f83118c = new EnumMap(DayOfWeek.class);

    public List<LineCrossingDetectionRegion> a() {
        return Collections.unmodifiableList(this.f83117b);
    }

    public List<IntrusionSchedule> b(DayOfWeek dayOfWeek) {
        return Collections.unmodifiableList(this.f83118c.get(dayOfWeek));
    }

    public boolean c() {
        return this.f83116a;
    }

    public void d(boolean z11) {
        this.f83116a = z11;
    }

    public void e(List<LineCrossingDetectionRegion> list) {
        this.f83117b.clear();
        this.f83117b.addAll(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (gVar.f83116a == this.f83116a && gVar.f83117b.equals(this.f83117b)) {
                return true;
            }
        }
        return false;
    }

    public void f(DayOfWeek dayOfWeek, @Nullable List<IntrusionSchedule> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f83118c.put(dayOfWeek, arrayList);
    }
}
