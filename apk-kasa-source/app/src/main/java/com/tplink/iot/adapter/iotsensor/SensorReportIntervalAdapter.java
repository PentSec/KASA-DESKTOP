package com.tplink.iot.adapter.iotsensor;

import com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkViewHolder;
import com.tplink.kasa_android.R;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SensorReportIntervalAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/adapter/iotsensor/SensorReportIntervalAdapter;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkAdapter;", "", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "holder", "data", "position", "Lpf0/j;", "z", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorReportIntervalAdapter extends SingleCheckMarkAdapter<Integer> {
    @Override // com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter
    public /* bridge */ /* synthetic */ void n(SingleCheckMarkViewHolder singleCheckMarkViewHolder, Integer num, int i11) {
        z(singleCheckMarkViewHolder, num.intValue(), i11);
    }

    public void z(SingleCheckMarkViewHolder holder, int i11, int i12) {
        j.h(holder, "holder");
        holder.getTitleView().setText(getMContext().getString(i11 <= 1 ? R.string.time_second : R.string.time_seconds, Integer.valueOf(i11)));
    }
}
