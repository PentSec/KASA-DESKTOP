package com.tplinkra.video.analytics.impl;

import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.video.analytics.model.SummaryOptions;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class CreateVideoSummaryRequest extends Request {
    private DateFilter dateRange;
    private List<DeviceContextImpl> devices;
    private SummaryOptions options;

    public DateFilter getDateRange() {
        return this.dateRange;
    }

    public List<DeviceContextImpl> getDevices() {
        return this.devices;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "createVideoSummary";
    }

    public SummaryOptions getOptions() {
        return this.options;
    }

    public void setDateRange(DateFilter dateFilter) {
        this.dateRange = dateFilter;
    }

    public void setDevices(List<DeviceContextImpl> list) {
        this.devices = list;
    }

    public void setOptions(SummaryOptions summaryOptions) {
        this.options = summaryOptions;
    }
}
