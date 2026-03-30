package o9;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplinkra.common.listing.DateFilter;
import java.util.ArrayList;

/* JADX INFO: compiled from: TimeRangeSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends j9.a<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f83995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f83996b;

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public boolean a() {
        long j11 = this.f83995a;
        if (j11 > 0) {
            long j12 = this.f83996b;
            if (j12 > 0 && j12 > j11) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public String b() {
        return "Time_Range_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public z9.a build() {
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey("event.timestamp");
        dateFilter.setGte(Long.valueOf(this.f83995a));
        dateFilter.setLte(Long.valueOf(this.f83996b));
        ArrayList arrayList = new ArrayList();
        arrayList.add(dateFilter);
        return new z9.b(arrayList, "Time_Range_Filter");
    }

    public boolean d() {
        return this.f83995a > 0 && this.f83996b > 0;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(a aVar) {
        this.f83995a = aVar.c();
        this.f83996b = aVar.b();
    }

    @Override // j9.a, com.tplink.hellotp.features.activitycenterold.list.filterpicker.pickers.b
    public int getErrorCode() {
        return this.f83995a >= this.f83996b ? FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL : FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL;
    }
}
