package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.kasa_android.R;
import es.ReportedDayInfo;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaKe110ReportCalendarAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u000b\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0015\u001a\u00020\u0010\u0012\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\"\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\r\u001a\u00020\u0007H\u0016J\u000e\u0010\u000f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007R\u0017\u0010\u0015\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001f\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006!"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Les/i;", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter$a;", "onItemClickListener", "Lpf0/j;", "F", "", "viewType", "p", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "data", "pos", "B", "D", "Landroid/content/Context;", "d", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "context", "", "e", "Ljava/util/List;", ExifInterface.LONGITUDE_EAST, "()Ljava/util/List;", "dataList", "f", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter$a;", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaKe110ReportCalendarAdapter extends GeneralAdapter<ReportedDayInfo> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<ReportedDayInfo> dataList;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a onItemClickListener;

    /* JADX INFO: compiled from: KasaKe110ReportCalendarAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter$a;", "", "Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaKe110ReportCalendarAdapter;", "adapter", "", "pos", "Lpf0/j;", "F4", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void F4(KasaKe110ReportCalendarAdapter kasaKe110ReportCalendarAdapter, int i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaKe110ReportCalendarAdapter(Context context, List<ReportedDayInfo> dataList) {
        super(context, dataList);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(dataList, "dataList");
        this.context = context;
        this.dataList = dataList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(KasaKe110ReportCalendarAdapter this$0, int i11, ReportedDayInfo dayInfo, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(dayInfo, "$dayInfo");
        a aVar = this$0.onItemClickListener;
        if (aVar != null) {
            aVar.F4(this$0, i11);
        }
        dayInfo.c(true);
        this$0.notifyItemChanged(i11);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final ReportedDayInfo reportedDayInfo, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        holder.itemView.setVisibility(reportedDayInfo == null ? 4 : 0);
        if (reportedDayInfo != null) {
            TextView textView = (TextView) holder.getView(R.id.tv_day_num);
            if (textView != null) {
                textView.setText(String.valueOf(com.tplink.common.c.a(reportedDayInfo.getDayCalendar())));
            }
            if (textView != null) {
                textView.setTextColor(com.tplink.libbaseui.base.utils.q.a(reportedDayInfo.getSelected() ? R.color.white : es.n.l(reportedDayInfo.getDayCalendar()) ? R.color.color_00CCB4 : R.color.color_1D2529));
            }
            if (textView != null) {
                textView.setBackgroundResource(reportedDayInfo.getSelected() ? R.drawable.shape_oval_00ccb4 : 0);
            }
            holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.adapter.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    KasaKe110ReportCalendarAdapter.C(this.f43214a, i11, reportedDayInfo, view);
                }
            });
        }
    }

    public final void D(int i11) {
        ReportedDayInfo reportedDayInfo = this.dataList.get(i11);
        if (reportedDayInfo != null) {
            reportedDayInfo.c(false);
        }
        notifyItemChanged(i11);
    }

    public final List<ReportedDayInfo> E() {
        return this.dataList;
    }

    public final void F(a onItemClickListener) {
        kotlin.jvm.internal.j.h(onItemClickListener, "onItemClickListener");
        this.onItemClickListener = onItemClickListener;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_kasa_ke110_report_calendar;
    }
}
