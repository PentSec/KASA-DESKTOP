package o9;

import com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.utils.Utils;

/* JADX INFO: compiled from: TimeRangeFilterPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f83993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f83994b;

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.c
    public void a(z9.a aVar) {
        DateFilter dateFilter = (DateFilter) aVar.a().get(0);
        this.f83993a = Utils.L(dateFilter.getGte(), 0L);
        this.f83994b = Utils.L(dateFilter.getLte(), 0L);
    }

    public long b() {
        return this.f83994b;
    }

    public long c() {
        return this.f83993a;
    }

    public void d(long j11) {
        this.f83994b = j11;
    }

    public void e(long j11) {
        this.f83993a = j11;
    }
}
