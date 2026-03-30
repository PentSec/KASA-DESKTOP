package com.tplink.iot.adapter.iothub;

import a30.d;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.Utils.extension.v;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration;
import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import com.tplink.iot.cloud.bean.thing.common.ThingEventLog;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtpnetwork.IoTNetwork.repository.eventlog.ThingEventLogRepositoryImpl;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: HubEventLogAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001d\u0012\u0006\u0010D\u001a\u00020C\u0012\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00020E¢\u0006\u0004\bG\u0010HJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J \u0010\u0015\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0018\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0019\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J \u0010\u001f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010!\u001a\u00020 J\u0010\u0010$\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0013H\u0016J\u0010\u0010%\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\u0013H\u0016J\u0017\u0010&\u001a\u0004\u0018\u00010\u00192\u0006\u0010#\u001a\u00020\u0013¢\u0006\u0004\b&\u0010'J\u000e\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u0019R\"\u00100\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001b\u00104\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010-R\u001b\u00107\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b6\u0010-R\u0014\u00108\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u00106R\u0014\u0010:\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0014\u0010<\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00106R\u0014\u0010>\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u00106R\u0014\u0010?\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00106R\u0018\u0010B\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006I"}, d2 = {"Lcom/tplink/iot/adapter/iothub/HubEventLogAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lcom/tplink/iot/adapter/iothub/a;", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogDecoration$a;", "Lcom/tplink/iot/cloud/bean/thing/common/ThingEventLog;", "eventLog", "", "G", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;", "relatedSmartInfo", "J", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "", "shown", "Lpf0/j;", "O", "data", "", "pos", "P", "Landroid/view/View;", "itemView", "L", "", "timeInMillis", "F", "(Ljava/lang/Long;)Ljava/lang/String;", "viewType", "p", "B", "Lmq/a;", "eventLogHelper", "M", "position", "getItemViewType", "g", "D", "(I)Ljava/lang/Long;", "timestamp", "C", "d", "Ljava/lang/String;", AbstractDevice.getDeviceRegion, "()Ljava/lang/String;", "K", "(Ljava/lang/String;)V", "deviceRegion", "e", "Lpf0/f;", "H", "mTodayStr", "f", "I", "mYesterdayStr", "paddingStart", "i", "paddingEnd", "k", "paddingTop", "o", "paddingBottom", "extraPaddingBottom", "q", "Lmq/a;", "mEventLogHelper", "Landroid/content/Context;", "context", "", "dataList", "<init>", "(Landroid/content/Context;Ljava/util/List;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubEventLogAdapter extends GeneralAdapter<HubEventLogItemBean> implements SensorTriggerLogDecoration.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String deviceRegion;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final f mTodayStr;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final f mYesterdayStr;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int paddingStart;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int paddingEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final int paddingTop;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int paddingBottom;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int extraPaddingBottom;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private mq.a mEventLogHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HubEventLogAdapter(final Context context, List<HubEventLogItemBean> dataList) {
        super(context, dataList);
        j.h(context, "context");
        j.h(dataList, "dataList");
        String id2 = TimeZone.getDefault().getID();
        j.g(id2, "getDefault().id");
        this.deviceRegion = id2;
        this.mTodayStr = b.b(new yf0.a<String>() { // from class: com.tplink.iot.adapter.iothub.HubEventLogAdapter$mTodayStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return context.getString(R.string.today);
            }
        });
        this.mYesterdayStr = b.b(new yf0.a<String>() { // from class: com.tplink.iot.adapter.iothub.HubEventLogAdapter$mYesterdayStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return context.getString(R.string.yesterday);
            }
        });
        int iA = d.a(16, context);
        this.paddingStart = iA;
        this.paddingEnd = iA;
        this.paddingTop = d.a(12, context);
        this.paddingBottom = d.a(20, context);
        this.extraPaddingBottom = d.a(32, context);
    }

    private final String E(ThingEventLog eventLog) {
        if (eventLog == null) {
            return "";
        }
        if (j.c(eventLog.getName(), "ringEvent")) {
            Context mContext = getMContext();
            String string = getMContext().getString(R.string.event_log_rang);
            j.g(string, "mContext.getString(R.string.event_log_rang)");
            return mq.b.b(mContext, eventLog, string, null, Integer.valueOf(R.string.event_log_smart_triggered_ring), new HubEventLogAdapter$formatEventLogText$1(this));
        }
        Context mContext2 = getMContext();
        String string2 = getMContext().getString(R.string.event_log_event_triggered);
        j.g(string2, "mContext.getString(R.str…vent_log_event_triggered)");
        return mq.b.b(mContext2, eventLog, string2, null, Integer.valueOf(R.string.event_log_smart_triggered_event), new HubEventLogAdapter$formatEventLogText$2(this));
    }

    private final String F(Long timeInMillis) {
        if (timeInMillis == null) {
            return "";
        }
        long jLongValue = timeInMillis.longValue();
        Date date = new Date();
        Date date2 = new Date(jLongValue);
        TimeZone deviceTimeZone = z.d(this.deviceRegion);
        if (a0.l(date, date2, deviceTimeZone)) {
            String strH = H();
            j.g(strH, "{\n                mTodayStr\n            }");
            return strH;
        }
        if (!a0.v(date2, deviceTimeZone)) {
            j.g(deviceTimeZone, "deviceTimeZone");
            return v.d(date2, deviceTimeZone, null, 2, null);
        }
        String strI = I();
        j.g(strI, "{\n                mYesterdayStr\n            }");
        return strI;
    }

    private final String G(ThingEventLog eventLog) {
        if (eventLog == null) {
            return "";
        }
        TimeZone deviceTimeZone = z.d(this.deviceRegion);
        Date date = new Date(e00.a.t(eventLog.getTimestamp()));
        Context mContext = getMContext();
        j.g(deviceTimeZone, "deviceTimeZone");
        String str = String.format(v.b(date, mContext, deviceTimeZone, null, 4, null), Arrays.copyOf(new Object[0], 0));
        j.g(str, "format(this, *args)");
        return str;
    }

    private final String H() {
        return (String) this.mTodayStr.getValue();
    }

    private final String I() {
        return (String) this.mYesterdayStr.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String J(RelatedSmartInfo relatedSmartInfo) {
        if (relatedSmartInfo == null) {
            return "";
        }
        mq.a aVar = this.mEventLogHelper;
        String strW1 = aVar != null ? aVar.w1(relatedSmartInfo.getSmartId()) : null;
        if (!(strW1 == null || strW1.length() == 0)) {
            return strW1;
        }
        String smartName = relatedSmartInfo.getSmartName();
        return smartName == null ? "" : smartName;
    }

    private final void L(View view, int i11) {
        if (s().get(i11).c()) {
            view.setBackgroundResource(R.drawable.bg_round_corner_top_12);
            view.setPadding(this.paddingStart, this.paddingTop, this.paddingEnd, this.paddingBottom);
        } else if (s().get(i11 + 1).c()) {
            view.setBackgroundResource(R.drawable.bg_round_corner_bottom_12);
            view.setPadding(this.paddingStart, 0, this.paddingEnd, this.extraPaddingBottom);
        } else {
            view.setBackgroundColor(-1);
            view.setPadding(this.paddingStart, 0, this.paddingEnd, 0);
        }
    }

    private final void O(GeneralAdapter.GeneralVH generalVH, boolean z11) {
        View view = generalVH.getView(R.id.view_line_above);
        if (view != null) {
            view.setVisibility(z11 ? 0 : 8);
        }
        View view2 = generalVH.getView(R.id.view_dot);
        if (view2 != null) {
            view2.setVisibility(z11 ? 0 : 8);
        }
        View view3 = generalVH.getView(R.id.view_line_below);
        if (view3 == null) {
            return;
        }
        view3.setVisibility(z11 ? 0 : 8);
    }

    private final void P(GeneralAdapter.GeneralVH generalVH, HubEventLogItemBean hubEventLogItemBean, int i11) {
        View view = generalVH.getView(R.id.view_line_above);
        if (view != null) {
            HubEventLogItemBean hubEventLogItemBean2 = (HubEventLogItemBean) CollectionsKt___CollectionsKt.O(s(), i11 - 1);
            view.setVisibility(hubEventLogItemBean2 != null && hubEventLogItemBean2.c() ? 4 : 0);
        }
        View view2 = generalVH.getView(R.id.view_line_below);
        if (view2 == null) {
            return;
        }
        HubEventLogItemBean hubEventLogItemBean3 = (HubEventLogItemBean) CollectionsKt___CollectionsKt.O(s(), i11 + 1);
        view2.setVisibility((hubEventLogItemBean3 != null && !hubEventLogItemBean3.c()) ^ true ? 4 : 0);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, HubEventLogItemBean data, int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        int i12 = m.i() ? 1023462580 : 1025231871;
        View view = holder.getView(R.id.view_line_above);
        if (view != null) {
            view.setBackgroundColor(i12);
        }
        View view2 = holder.getView(R.id.view_line_below);
        if (view2 != null) {
            view2.setBackgroundColor(i12);
        }
        if (data.c()) {
            holder.m(R.id.tv_date, F(data.getTimestamp()));
            View view3 = holder.getView(R.id.divider);
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            ThingEventLog eventLog = data.getEventLog();
            if (ThingEventLogRepositoryImpl.INSTANCE.b(eventLog)) {
                holder.setIsRecyclable(false);
                TextView textView = (TextView) holder.getView(R.id.tv_trigger_time);
                if (textView != null) {
                    textView.setVisibility(8);
                }
                O(holder, false);
                TextView textView2 = (TextView) holder.getView(R.id.tv_trigger_log);
                if (textView2 != null) {
                    textView2.setText(getMContext().getString(R.string.sensor_no_trigger_logs));
                    textView2.setGravity(1);
                    textView2.setTextColor(ContextCompat.getColor(textView2.getContext(), R.color.common_iot_light_black));
                }
            } else {
                O(holder, true);
                String strE = E(eventLog);
                holder.m(R.id.tv_trigger_time, G(eventLog));
                holder.m(R.id.tv_trigger_log, strE);
                P(holder, data, i11);
            }
        }
        if (i11 == getItemCount() - 1) {
            holder.itemView.setBackgroundResource(R.drawable.bg_round_corner_bottom_12);
            holder.itemView.setPadding(this.paddingStart, 0, this.paddingEnd, this.extraPaddingBottom);
        } else {
            View view4 = holder.itemView;
            j.g(view4, "holder.itemView");
            L(view4, i11);
        }
    }

    public final int C(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        int size = s().size();
        for (int i11 = 0; i11 < size; i11++) {
            if (s().get(i11).c()) {
                Long timestamp2 = s().get(i11).getTimestamp();
                long timeInMillis = calendar.getTimeInMillis();
                if (timestamp2 != null && timestamp2.longValue() == timeInMillis) {
                    return i11;
                }
            }
        }
        return s().size() - 1;
    }

    public final Long D(int position) {
        if (position < s().size()) {
            return s().get(position).getTimestamp();
        }
        return null;
    }

    public final void K(String str) {
        j.h(str, "<set-?>");
        this.deviceRegion = str;
    }

    public final void M(mq.a eventLogHelper) {
        j.h(eventLogHelper, "eventLogHelper");
        this.mEventLogHelper = eventLogHelper;
    }

    @Override // com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration.a
    public boolean g(int position) {
        if (position >= s().size()) {
            return false;
        }
        return s().get(position).c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return s().get(position).c() ? 1 : 2;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return viewType == 1 ? R.layout.item_sensor_trigger_log_date : R.layout.item_sensor_trigger_log;
    }
}
