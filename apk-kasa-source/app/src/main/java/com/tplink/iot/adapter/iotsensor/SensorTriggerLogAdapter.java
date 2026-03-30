package com.tplink.iot.adapter.iotsensor;

import a30.d;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.Utils.extension.v;
import com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration;
import com.tplink.iot.cloud.bean.smart.common.RelatedSmartInfo;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.sensor.view.SensorEventsLogActivity;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.a0;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libtpnetwork.IoTNetwork.bean.sub.common.TriggerLog;
import com.tplinkra.iot.device.AbstractDevice;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlin.text.r;
import pf0.f;
import uo.x;

/* JADX INFO: compiled from: SensorTriggerLogAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001gB1\u0012\u0006\u0010b\u001a\u00020a\u0012\f\u0010d\u001a\b\u0012\u0004\u0012\u00020\u00020c\u0012\b\b\u0002\u00106\u001a\u00020\u0010\u0012\b\b\u0002\u00108\u001a\u00020\u0010¢\u0006\u0004\be\u0010fJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J \u0010\u0014\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\u0012\u0010\u001c\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\nH\u0002J\u0012\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010 H\u0002J\b\u0010#\u001a\u00020\nH\u0016J\u0010\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\nH\u0016J\u0010\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020\nH\u0016J \u0010(\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0018\u0010)\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\nH\u0016J\u000e\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\u0015J\u0017\u0010-\u001a\u0004\u0018\u00010\u00152\u0006\u0010$\u001a\u00020\n¢\u0006\u0004\b-\u0010.J\u000e\u00101\u001a\u00020\f2\u0006\u00100\u001a\u00020/R\u0017\u00106\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u00108\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R\"\u0010?\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010B\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010:\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\"\u0010F\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u00103\u001a\u0004\bD\u00105\"\u0004\b3\u0010ER\"\u0010J\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00103\u001a\u0004\bH\u00105\"\u0004\bI\u0010ER\u0014\u0010L\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010\u001fR\u0014\u0010M\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0014\u0010O\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010\u001fR\u0014\u0010Q\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010\u001fR\u0014\u0010S\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010\u001fR\u001b\u0010W\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010<R\u001b\u0010Z\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010U\u001a\u0004\bY\u0010<R\u001b\u0010]\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010U\u001a\u0004\b\\\u0010<R\u0018\u0010`\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006h"}, d2 = {"Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lcom/tplink/iot/adapter/iotsensor/a;", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogDecoration$a;", "", "text", "Landroid/text/SpannableString;", "Q", "Landroid/view/View;", "itemView", "", "pos", "Lpf0/j;", ExifInterface.LONGITUDE_WEST, "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "holder", "", "shown", "a0", "data", "b0", "", "timeInMillis", "G", "(Ljava/lang/Long;)Ljava/lang/String;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/sub/common/TriggerLog;", "triggerLog", "H", "F", "eventText", "eventTriggeredTextRes", "I", "Lcom/tplink/iot/cloud/bean/smart/common/RelatedSmartInfo;", "relatedSmartInfo", "P", "getItemCount", "position", "getItemViewType", "viewType", "p", "C", "n", "g", "timestamp", "D", ExifInterface.LONGITUDE_EAST, "(I)Ljava/lang/Long;", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$a;", "eventLogHelper", "U", "d", "Z", "getCanShowFooterView", "()Z", "canShowFooterView", "e", "isDetail", "f", "Ljava/lang/String;", AbstractDevice.getDeviceRegion, "()Ljava/lang/String;", ExifInterface.GPS_DIRECTION_TRUE, "(Ljava/lang/String;)V", "deviceRegion", "J", "R", "deviceIdMD5", "i", "getShowFooterView", "(Z)V", "showFooterView", "k", "K", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "filterLogsEnabled", "o", "paddingStart", "paddingEnd", "q", "paddingTop", "r", "paddingBottom", "s", "extraPaddingBottom", "v", "Lpf0/f;", "L", "mTodayStr", "w", "O", "mYesterdayStr", "x", "M", "mViewAllStr", "y", "Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$a;", "mEventLogHelper", "Landroid/content/Context;", "context", "", "logList", "<init>", "(Landroid/content/Context;Ljava/util/List;ZZ)V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorTriggerLogAdapter extends GeneralAdapter<SensorTriggerLogItem> implements SensorTriggerLogDecoration.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean canShowFooterView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isDetail;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String deviceRegion;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String deviceIdMD5;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean showFooterView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean filterLogsEnabled;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final int paddingStart;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int paddingEnd;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int paddingTop;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int paddingBottom;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final int extraPaddingBottom;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final f mTodayStr;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final f mYesterdayStr;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final f mViewAllStr;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private a mEventLogHelper;

    /* JADX INFO: compiled from: SensorTriggerLogAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$a;", "", "", "smartId", "w1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        String w1(String smartId);
    }

    /* JADX INFO: compiled from: SensorTriggerLogAdapter.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"com/tplink/iot/adapter/iotsensor/SensorTriggerLogAdapter$b", "Landroid/text/style/ClickableSpan;", "Landroid/view/View;", "widget", "Lpf0/j;", "onClick", "Landroid/text/TextPaint;", "ds", "updateDrawState", "", "a", "I", "getColor", "()I", "color", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends ClickableSpan {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final int color;

        b() {
            this.color = ContextCompat.getColor(SensorTriggerLogAdapter.this.getMContext(), R.color.common_iot_purple);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            j.h(widget, "widget");
            x.w(SensorTriggerLogAdapter.this.getDeviceIdMD5());
            SensorEventsLogActivity.INSTANCE.a(SensorTriggerLogAdapter.this.getMContext(), SensorTriggerLogAdapter.this.getDeviceIdMD5(), SensorTriggerLogAdapter.this.getFilterLogsEnabled());
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds2) {
            j.h(ds2, "ds");
            super.updateDrawState(ds2);
            ds2.setColor(this.color);
            ds2.setUnderlineText(true);
        }
    }

    public /* synthetic */ SensorTriggerLogAdapter(Context context, List list, boolean z11, boolean z12, int i11, kotlin.jvm.internal.f fVar) {
        this(context, list, (i11 & 4) != 0 ? true : z11, (i11 & 8) != 0 ? true : z12);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String F(TriggerLog triggerLog) {
        Object obj;
        String string;
        Double dI;
        if (triggerLog == null) {
            return "";
        }
        String event = triggerLog.getEvent();
        if (event != null) {
            switch (event.hashCode()) {
                case -1757823456:
                    if (event.equals("singleClick")) {
                        String string2 = getMContext().getString(R.string.event_log_single_tapped);
                        j.g(string2, "mContext.getString(R.str….event_log_single_tapped)");
                        return I(triggerLog, string2, R.string.event_log_single_tapped_and_triggered_smart);
                    }
                    break;
                case -1643834313:
                    if (event.equals("doubleClick")) {
                        String string3 = getMContext().getString(R.string.event_log_double_tapped);
                        j.g(string3, "mContext.getString(R.str….event_log_double_tapped)");
                        return I(triggerLog, string3, R.string.event_log_double_tapped_and_triggered_smart);
                    }
                    break;
                case -1068318794:
                    if (event.equals("motion")) {
                        String string4 = getMContext().getString(R.string.smart_trigger_motion_detected);
                        j.g(string4, "mContext.getString(R.str…_trigger_motion_detected)");
                        return I(triggerLog, string4, R.string.event_log_motion_triggered_smart);
                    }
                    break;
                case -238158823:
                    if (event.equals("lowBattery")) {
                        String string5 = getMContext().getString(R.string.switch_low_battery);
                        j.g(string5, "mContext.getString(R.string.switch_low_battery)");
                        return I(triggerLog, string5, R.string.switch_low_battery);
                    }
                    break;
                case -214403814:
                    if (event.equals("waterLeak")) {
                        String string6 = getMContext().getString(R.string.water_leak_detected);
                        j.g(string6, "mContext.getString(R.string.water_leak_detected)");
                        return I(triggerLog, string6, R.string.event_log_water_leak_and_triggered_smart);
                    }
                    break;
                case -56853649:
                    if (event.equals("keepOpen")) {
                        String string7 = getMContext().getString(R.string.event_log_kept_open);
                        j.g(string7, "mContext.getString(R.string.event_log_kept_open)");
                        return I(triggerLog, string7, R.string.event_log_kept_open_and_triggered_smart);
                    }
                    break;
                case -40300674:
                    if (event.equals("rotation")) {
                        Map<String, Object> params = triggerLog.getParams();
                        if (((params == null || (obj = params.get("rotate_deg")) == null || (string = obj.toString()) == null || (dI = r.i(string)) == null) ? 0.0d : dI.doubleValue()) < 0.0d) {
                            String string8 = getMContext().getString(R.string.event_log_rotated_anticlockwise);
                            j.g(string8, "mContext.getString(R.str…og_rotated_anticlockwise)");
                            return I(triggerLog, string8, R.string.event_log_rotated_anticlockwise_and_triggered_smart);
                        }
                        String string9 = getMContext().getString(R.string.event_log_rotated_clockwise);
                        j.g(string9, "mContext.getString(R.str…nt_log_rotated_clockwise)");
                        return I(triggerLog, string9, R.string.event_log_rotated_clockwise_and_triggered_smart);
                    }
                    break;
                case 3417674:
                    if (event.equals("open")) {
                        String string10 = getMContext().getString(R.string.event_log_opened);
                        j.g(string10, "mContext.getString(R.string.event_log_opened)");
                        return I(triggerLog, string10, R.string.event_log_opened_and_triggered_smart);
                    }
                    break;
                case 94756344:
                    if (event.equals("close")) {
                        String string11 = getMContext().getString(R.string.closed);
                        j.g(string11, "mContext.getString(R.string.closed)");
                        return I(triggerLog, string11, R.string.event_log_closed_and_triggered_smart);
                    }
                    break;
                case 547265812:
                    if (event.equals("waterDry")) {
                        String string12 = getMContext().getString(R.string.water_leak_solved);
                        j.g(string12, "mContext.getString(R.string.water_leak_solved)");
                        return I(triggerLog, string12, R.string.event_log_water_leak_solved_and_triggered_smart);
                    }
                    break;
            }
        }
        String string13 = getMContext().getString(R.string.event_log_event_triggered);
        j.g(string13, "mContext.getString(R.str…vent_log_event_triggered)");
        return I(triggerLog, string13, R.string.event_log_event_triggered_smart);
    }

    private final String G(Long timeInMillis) {
        if (timeInMillis == null) {
            return "";
        }
        long jLongValue = timeInMillis.longValue();
        Date date = new Date();
        Date date2 = new Date(jLongValue);
        TimeZone deviceTimeZone = z.d(this.deviceRegion);
        if (a0.l(date, date2, deviceTimeZone)) {
            String strL = L();
            j.g(strL, "{\n                mTodayStr\n            }");
            return strL;
        }
        if (!a0.v(date2, deviceTimeZone)) {
            j.g(deviceTimeZone, "deviceTimeZone");
            return v.d(date2, deviceTimeZone, null, 2, null);
        }
        String strO = O();
        j.g(strO, "{\n                mYesterdayStr\n            }");
        return strO;
    }

    private final String H(TriggerLog triggerLog) {
        if (triggerLog == null) {
            return "";
        }
        TimeZone deviceTimeZone = z.d(this.deviceRegion);
        Date date = new Date(e00.a.t(triggerLog.getTimestamp()));
        Context mContext = getMContext();
        j.g(deviceTimeZone, "deviceTimeZone");
        String str = String.format(v.b(date, mContext, deviceTimeZone, null, 4, null), Arrays.copyOf(new Object[0], 0));
        j.g(str, "format(this, *args)");
        return str;
    }

    private final String I(TriggerLog triggerLog, String eventText, int eventTriggeredTextRes) {
        return mq.b.c(getMContext(), triggerLog, eventText, Integer.valueOf(eventTriggeredTextRes), null, new SensorTriggerLogAdapter$generateTriggerLogContent$1(this));
    }

    private final String L() {
        return (String) this.mTodayStr.getValue();
    }

    private final String M() {
        return (String) this.mViewAllStr.getValue();
    }

    private final String O() {
        return (String) this.mYesterdayStr.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String P(RelatedSmartInfo relatedSmartInfo) {
        if (relatedSmartInfo == null) {
            return "";
        }
        a aVar = this.mEventLogHelper;
        String strW1 = aVar != null ? aVar.w1(relatedSmartInfo.getSmartId()) : null;
        if (!(strW1 == null || strW1.length() == 0)) {
            return strW1;
        }
        String smartName = relatedSmartInfo.getSmartName();
        return smartName == null ? "" : smartName;
    }

    private final SpannableString Q(String text) {
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new b(), 0, spannableString.length(), 33);
        return spannableString;
    }

    private final void W(View view, int i11) {
        if (!s().get(i11).getIsLog()) {
            view.setBackgroundResource(R.drawable.bg_round_corner_top_12);
            view.setPadding(this.paddingStart, this.paddingTop, this.paddingEnd, this.paddingBottom);
        } else if (s().get(i11 + 1).getIsDate()) {
            view.setBackgroundResource(R.drawable.bg_round_corner_bottom_12);
            view.setPadding(this.paddingStart, 0, this.paddingEnd, this.extraPaddingBottom);
        } else {
            view.setBackgroundColor(-1);
            view.setPadding(this.paddingStart, 0, this.paddingEnd, 0);
        }
    }

    private final void a0(GeneralAdapter.GeneralVH generalVH, boolean z11) {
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

    private final void b0(GeneralAdapter.GeneralVH generalVH, SensorTriggerLogItem sensorTriggerLogItem, int i11) {
        View view;
        View view2 = generalVH.getView(R.id.view_line_above);
        if (view2 != null) {
            SensorTriggerLogItem sensorTriggerLogItem2 = (SensorTriggerLogItem) CollectionsKt___CollectionsKt.O(s(), i11 - 1);
            view2.setVisibility(sensorTriggerLogItem2 != null && sensorTriggerLogItem2.getIsDate() ? 4 : 0);
        }
        View view3 = generalVH.getView(R.id.view_line_below);
        if (view3 != null) {
            SensorTriggerLogItem sensorTriggerLogItem3 = (SensorTriggerLogItem) CollectionsKt___CollectionsKt.O(s(), i11 + 1);
            view3.setVisibility((sensorTriggerLogItem3 != null && !sensorTriggerLogItem3.getIsDate()) ^ true ? 4 : 0);
        }
        if (this.showFooterView && i11 == s().size() - 1 && (view = generalVH.getView(R.id.view_line_below)) != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, SensorTriggerLogItem data, int i11) {
        TextView textView;
        j.h(holder, "holder");
        j.h(data, "data");
        if (s().get(i11).getIsDate()) {
            holder.m(R.id.tv_date, G(data.getTimestamp()));
            View view = holder.getView(R.id.divider);
            if (view != null) {
                view.setVisibility(this.isDetail ? 0 : 8);
            }
        } else if (mq.b.g(data.getTriggerLog())) {
            holder.setIsRecyclable(false);
            TextView textView2 = (TextView) holder.getView(R.id.tv_trigger_time);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            a0(holder, false);
            TextView textView3 = (TextView) holder.getView(R.id.tv_trigger_log);
            if (textView3 != null) {
                textView3.setText(getMContext().getString(R.string.sensor_no_trigger_logs));
                textView3.setGravity(1);
                textView3.setTextColor(ContextCompat.getColor(textView3.getContext(), R.color.common_iot_light_black));
            }
        } else {
            a0(holder, true);
            String strF = F(data.getTriggerLog());
            holder.m(R.id.tv_trigger_time, H(data.getTriggerLog()));
            holder.m(R.id.tv_trigger_log, strF);
            if (this.isDetail && (textView = (TextView) holder.getView(R.id.tv_trigger_log)) != null) {
                textView.setTextColor(ContextCompat.getColor(textView.getContext(), R.color.common_iot_dark_black));
            }
            b0(holder, data, i11);
        }
        if (this.isDetail) {
            return;
        }
        if (i11 == getItemCount() - 1) {
            holder.itemView.setBackgroundResource(R.drawable.bg_round_corner_bottom_12);
            holder.itemView.setPadding(this.paddingStart, 0, this.paddingEnd, this.extraPaddingBottom);
        } else {
            View view2 = holder.itemView;
            j.g(view2, "holder.itemView");
            W(view2, i11);
        }
    }

    public final int D(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        calendar.set(14, 0);
        calendar.set(13, 0);
        calendar.set(12, 0);
        calendar.set(11, 0);
        int size = s().size();
        for (int i11 = 0; i11 < size; i11++) {
            if (s().get(i11).getIsDate()) {
                Long timestamp2 = s().get(i11).getTimestamp();
                long timeInMillis = calendar.getTimeInMillis();
                if (timestamp2 != null && timestamp2.longValue() == timeInMillis) {
                    return i11;
                }
            }
        }
        return s().size() - 1;
    }

    public final Long E(int position) {
        if (position < s().size()) {
            SensorTriggerLogItem sensorTriggerLogItem = s().get(position);
            if (sensorTriggerLogItem.getIsDate()) {
                return sensorTriggerLogItem.getTimestamp();
            }
            if (sensorTriggerLogItem.getTriggerLog() != null) {
                TriggerLog triggerLog = sensorTriggerLogItem.getTriggerLog();
                j.e(triggerLog);
                return Long.valueOf(triggerLog.getTimestamp() * ((long) 1000));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final String getDeviceIdMD5() {
        return this.deviceIdMD5;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final boolean getFilterLogsEnabled() {
        return this.filterLogsEnabled;
    }

    public final void R(String str) {
        j.h(str, "<set-?>");
        this.deviceIdMD5 = str;
    }

    public final void T(String str) {
        j.h(str, "<set-?>");
        this.deviceRegion = str;
    }

    public final void U(a eventLogHelper) {
        j.h(eventLogHelper, "eventLogHelper");
        this.mEventLogHelper = eventLogHelper;
    }

    public final void V(boolean z11) {
        this.filterLogsEnabled = z11;
    }

    public final void Z(boolean z11) {
        this.showFooterView = z11;
    }

    @Override // com.tplink.iot.adapter.iotsensor.SensorTriggerLogDecoration.a
    public boolean g(int position) {
        if (position >= s().size()) {
            return false;
        }
        return s().get(position).getIsDate();
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (!this.canShowFooterView || !this.showFooterView) {
            return s().size();
        }
        if (!s().isEmpty()) {
            return s().size() + 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        SensorTriggerLogItem sensorTriggerLogItem = (SensorTriggerLogItem) CollectionsKt___CollectionsKt.O(s(), position);
        boolean z11 = false;
        if (sensorTriggerLogItem != null && sensorTriggerLogItem.getIsDate()) {
            z11 = true;
        }
        return z11 ? 1 : 2;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public void n(GeneralAdapter.GeneralVH holder, int i11) {
        j.h(holder, "holder");
        holder.setIsRecyclable(false);
        TextView textView = (TextView) holder.getView(R.id.tv_trigger_time);
        if (textView != null) {
            textView.setVisibility(4);
        }
        View view = holder.getView(R.id.view_line_above);
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = holder.getView(R.id.view_line_below);
        if (view2 != null) {
            view2.setVisibility(4);
        }
        TextView textView2 = (TextView) holder.getView(R.id.tv_trigger_log);
        if (textView2 != null) {
            textView2.setMovementMethod(new LinkMovementMethod());
            String mViewAllStr = M();
            j.g(mViewAllStr, "mViewAllStr");
            textView2.setText(Q(mViewAllStr));
        }
        if (this.isDetail) {
            return;
        }
        holder.itemView.setBackgroundResource(R.drawable.bg_round_corner_bottom_12);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return viewType == 2 ? R.layout.item_sensor_trigger_log : R.layout.item_sensor_trigger_log_date;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SensorTriggerLogAdapter(final Context context, List<SensorTriggerLogItem> logList, boolean z11, boolean z12) {
        super(context, CollectionsKt___CollectionsKt.q0(logList));
        j.h(context, "context");
        j.h(logList, "logList");
        this.canShowFooterView = z11;
        this.isDetail = z12;
        String id2 = TimeZone.getDefault().getID();
        j.g(id2, "getDefault().id");
        this.deviceRegion = id2;
        this.deviceIdMD5 = "";
        int iA = d.a(16, context);
        this.paddingStart = iA;
        this.paddingEnd = iA;
        this.paddingTop = d.a(12, context);
        this.paddingBottom = d.a(20, context);
        this.extraPaddingBottom = d.a(32, context);
        this.mTodayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter$mTodayStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return context.getString(R.string.today);
            }
        });
        this.mYesterdayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter$mYesterdayStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return context.getString(R.string.yesterday);
            }
        });
        this.mViewAllStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.adapter.iotsensor.SensorTriggerLogAdapter$mViewAllStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                return context.getString(R.string.view_all);
            }
        });
    }
}
