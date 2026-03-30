package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.hellotp.util.a0;
import com.tplink.iot.cloud.bean.thing.result.CalendarDayInfo;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVReportCalendarAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001f\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaTRVReportCalendarAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lcom/tplink/iot/cloud/bean/thing/result/CalendarDayInfo;", "", "viewType", "p", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "Lpf0/j;", "B", "Landroid/content/Context;", "d", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "dataList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVReportCalendarAdapter extends GeneralAdapter<CalendarDayInfo> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaTRVReportCalendarAdapter(Context context, List<CalendarDayInfo> dataList) {
        super(context, dataList);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(dataList, "dataList");
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(CalendarDayInfo calendarDayInfo, KasaTRVReportCalendarAdapter this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Integer index = calendarDayInfo.getIndex();
        if (index != null) {
            int iIntValue = index.intValue();
            Intent intent = new Intent();
            intent.putExtra("offset", iIntValue);
            Context context = this$0.context;
            kotlin.jvm.internal.j.f(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            activity.setResult(-1, intent);
            activity.finish();
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final CalendarDayInfo calendarDayInfo, int i11) {
        String string;
        kotlin.jvm.internal.j.h(holder, "holder");
        if (calendarDayInfo == null) {
            holder.itemView.setVisibility(4);
            return;
        }
        holder.itemView.setVisibility(0);
        TextView textView = (TextView) holder.getView(R.id.day_num_tv);
        View view = holder.getView(R.id.device_heating_time_view);
        TextView textView2 = (TextView) holder.getView(R.id.heating_time_tv);
        if (textView != null) {
            Integer dayNum = calendarDayInfo.getDayNum();
            if (dayNum == null || (string = dayNum.toString()) == null) {
                string = "";
            }
            textView.setText(string);
        }
        Integer heating = calendarDayInfo.getHeating();
        if (heating == null || heating.intValue() == 0) {
            if (textView2 != null) {
                textView2.setText("");
            }
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            if (textView2 != null) {
                textView2.setText(to.a.a(this.context, heating.intValue()));
            }
            int iD = a0.d(120 * (heating.intValue() / 1440));
            if (view != null) {
                view.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (iD == 0) {
                    iD = 1;
                }
                layoutParams.height = iD;
            }
        }
        View view2 = holder.getView(R.id.today_background_view);
        Integer index = calendarDayInfo.getIndex();
        if (index != null && index.intValue() == 0) {
            if (view2 != null) {
                view2.setVisibility(0);
            }
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(getMContext(), R.color.color_00CCB4));
            }
            if (textView != null) {
                textView.setText("Today");
            }
        } else {
            if (view2 != null) {
                view2.setVisibility(4);
            }
            if (textView != null) {
                textView.setTextColor(ContextCompat.getColor(getMContext(), R.color.color_B4B4B4));
            }
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                KasaTRVReportCalendarAdapter.C(calendarDayInfo, this, view3);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_kasa_trv_report_overall;
    }
}
