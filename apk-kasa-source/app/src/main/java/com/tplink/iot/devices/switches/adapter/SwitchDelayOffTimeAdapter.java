package com.tplink.iot.devices.switches.adapter;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter;
import com.tplink.iot.devicecommon.adapter.SingleCheckMarkViewHolder;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchDelayOffTimeAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/devices/switches/adapter/SwitchDelayOffTimeAdapter;", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkAdapter;", "", "Lcom/tplink/iot/devicecommon/adapter/SingleCheckMarkViewHolder;", "holder", "data", "position", "Lpf0/j;", "z", "time", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchDelayOffTimeAdapter extends SingleCheckMarkAdapter<Integer> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<Integer> f41152i = r.l(30, 20, 10, 5);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchDelayOffTimeAdapter(Context context) {
        super(context, f41152i, 0);
        j.h(context, "context");
    }

    public final void A(int i11) {
        y(Math.max(f41152i.indexOf(Integer.valueOf(i11)), 0));
    }

    @Override // com.tplink.iot.devicecommon.adapter.SingleCheckMarkAdapter
    public /* bridge */ /* synthetic */ void n(SingleCheckMarkViewHolder singleCheckMarkViewHolder, Integer num, int i11) {
        z(singleCheckMarkViewHolder, num.intValue(), i11);
    }

    public void z(SingleCheckMarkViewHolder holder, int i11, int i12) {
        j.h(holder, "holder");
        holder.getCheckIcon().setImageResource(R.mipmap.radio_button_on);
        holder.getTitleView().setText(getMContext().getString(R.string.time_seconds, Integer.valueOf(i11)));
    }
}
