package n20;

import com.tplink.libtapocameranetwork.model.BitwiseWeekDay;
import com.tplink.libtapocameranetwork.model.BitwiseWeekDayUtils;
import com.tplink.libtapocameranetwork.model.Schedule;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: AlarmSchedule.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @z3.c("schedule")
    private Schedule f83092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z3.c("days")
    private List<BitwiseWeekDay> f83093b;

    public b(int i11, int i12, int i13, int i14, List<BitwiseWeekDay> list) {
        ArrayList arrayList = new ArrayList();
        this.f83093b = arrayList;
        arrayList.addAll(list);
        this.f83092a = new Schedule(i11, i12, i13, i14, BitwiseWeekDayUtils.daysToRawSet(list));
    }

    public b a() {
        return new b(this.f83092a.getStartHour(), this.f83092a.getStartMinute(), this.f83092a.getEndHour(), this.f83092a.getEndMinute(), this.f83093b);
    }

    public Schedule b() {
        return this.f83092a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Objects.equals(this.f83092a, bVar.f83092a) && Objects.equals(this.f83093b, bVar.f83093b);
    }

    public int hashCode() {
        return Objects.hash(this.f83092a, this.f83093b);
    }

    public b(Schedule schedule) {
        ArrayList arrayList = new ArrayList();
        this.f83093b = arrayList;
        this.f83092a = schedule;
        arrayList.addAll(BitwiseWeekDayUtils.daysFromRawSet(schedule.getType()));
    }
}
