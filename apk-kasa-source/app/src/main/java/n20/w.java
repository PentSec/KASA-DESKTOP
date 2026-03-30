package n20;

import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.Schedule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: RecordPlanSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<DayOfWeek, List<Schedule>> f83166b = new EnumMap(DayOfWeek.class);

    public Map<DayOfWeek, List<Schedule>> a() {
        return this.f83166b;
    }

    public List<Schedule> b(DayOfWeek dayOfWeek) {
        return Collections.unmodifiableList(this.f83166b.get(dayOfWeek));
    }

    public boolean c() {
        return this.f83165a;
    }

    public void d(boolean z11) {
        this.f83165a = z11;
    }

    public void e(DayOfWeek dayOfWeek, @Nullable List<Schedule> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        this.f83166b.put(dayOfWeek, arrayList);
    }
}
