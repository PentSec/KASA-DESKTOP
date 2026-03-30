package n20;

import androidx.annotation.Nullable;
import com.tplink.libtapocameranetwork.business.model.DayOfWeek;
import com.tplink.libtapocameranetwork.model.IntrusionSchedule;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AreaIntrusionSetting.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f83103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<a> f83104b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<DayOfWeek, List<IntrusionSchedule>> f83105c = new EnumMap(DayOfWeek.class);

    /* JADX INFO: compiled from: AreaIntrusionSetting.java */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f83106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f83107b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f83108c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f83109d;

        public a() {
        }

        public int a() {
            return this.f83109d;
        }

        public int b() {
            return this.f83108c;
        }

        public int c() {
            return this.f83106a;
        }

        public int d() {
            return this.f83107b;
        }

        public void e(int i11) {
            this.f83109d = i11;
        }

        public boolean equals(@Nullable Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            a aVar = (a) obj;
            return aVar.f83106a == this.f83106a && aVar.f83107b == this.f83107b && aVar.f83108c == this.f83108c && aVar.f83109d == this.f83109d;
        }

        public void f(int i11) {
            this.f83108c = i11;
        }

        public void g(int i11) {
            this.f83106a = i11;
        }

        public void h(int i11) {
            this.f83107b = i11;
        }

        public int hashCode() {
            return (((((this.f83106a * 31) + this.f83107b) * 31) + this.f83108c) * 31) + this.f83109d;
        }

        public a(int i11, int i12, int i13, int i14) {
            this.f83106a = i11;
            this.f83107b = i12;
            this.f83108c = i13;
            this.f83109d = i14;
        }
    }

    public List<a> a() {
        return Collections.unmodifiableList(this.f83104b);
    }

    public List<IntrusionSchedule> b(DayOfWeek dayOfWeek) {
        if (this.f83105c.get(dayOfWeek) != null) {
            return Collections.unmodifiableList(this.f83105c.get(dayOfWeek));
        }
        return null;
    }

    public boolean c() {
        return this.f83103a;
    }

    public void d(boolean z11) {
        this.f83103a = z11;
    }

    public void e(List<a> list) {
        this.f83104b.clear();
        this.f83104b.addAll(list);
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (dVar.f83103a == this.f83103a && dVar.f83104b.equals(this.f83104b)) {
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
        this.f83105c.put(dayOfWeek, arrayList);
    }
}
