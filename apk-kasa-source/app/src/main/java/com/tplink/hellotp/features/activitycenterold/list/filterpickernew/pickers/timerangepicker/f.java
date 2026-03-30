package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker;

import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplinkra.common.listing.DateFilter;
import java.util.ArrayList;

/* JADX INFO: compiled from: TimeRangeSearchContextBuilder.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends r9.a<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f11752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11753b;

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public boolean a() {
        long j11 = this.f11752a;
        if (j11 > 0) {
            long j12 = this.f11753b;
            if (j12 > 0 && j12 > j11) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public String b() {
        return "Time_Range_Filter";
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public z9.a build() {
        DateFilter dateFilter = new DateFilter();
        dateFilter.setKey("event.timestamp");
        dateFilter.setGte(Long.valueOf(this.f11752a));
        dateFilter.setLte(Long.valueOf(this.f11753b));
        ArrayList arrayList = new ArrayList();
        arrayList.add(dateFilter);
        return new z9.b(arrayList, "Time_Range_Filter");
    }

    public boolean d() {
        return this.f11752a > 0 && this.f11753b > 0;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(e eVar) {
        this.f11752a = eVar.c();
        this.f11753b = eVar.b();
    }

    @Override // r9.a, com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.c
    public int getErrorCode() {
        return this.f11752a >= this.f11753b ? FirmwareDownloadState.UPGRADE_STATE_DOWNLOAD_FAIL : FirmwareDownloadState.UPGRADE_STATE_CHECK_FAIL;
    }
}
