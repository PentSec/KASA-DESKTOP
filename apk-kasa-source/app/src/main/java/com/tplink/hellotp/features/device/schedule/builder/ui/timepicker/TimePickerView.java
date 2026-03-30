package com.tplink.hellotp.features.device.schedule.builder.ui.timepicker;

import am.a;
import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerView;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TpTime;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.Regex;
import kotlin.text.t;
import u7.h;
import u7.i;

/* JADX INFO: compiled from: TimePickerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001fB\u0013\b\u0016\u0012\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/B\u001d\b\u0016\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u00101\u001a\u0004\u0018\u000100¢\u0006\u0004\b.\u00102B%\b\u0016\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\b\u00101\u001a\u0004\u0018\u000100\u0012\u0006\u00103\u001a\u00020\u0004¢\u0006\u0004\b.\u00104J\b\u0010\u0003\u001a\u00020\u0002H\u0002J/\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u000e\u001a\u00020\u0002H\u0002J\b\u0010\u000f\u001a\u00020\u0007H\u0002J\u0012\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u0012\u001a\u00020\u0002H\u0014J\u0016\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0004J\u0010\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0013R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010)¨\u00065"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView;", "Landroid/widget/LinearLayout;", "Lpf0/j;", "p", "", "count", "start", "", "format", "", "n", "(IILjava/lang/String;)[Ljava/lang/String;", "getMinWithIntervalArray", "()[Ljava/lang/String;", "q", "getRootViewDesc", "value", "m", "onFinishInflate", "Lcom/tplink/smarthome/model/TpTime;", "tpTime", "", "isSupportMinInterval", "o", "getMinutes", "Lam/a;", "onWheelChangedListener", "i", "time", "r", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "a", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "hourPicker", "b", "minPicker", "c", "periodPicker", "d", "Lcom/tplink/smarthome/model/TpTime;", "e", "Z", "is24Hours", "f", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimePickerView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView hourPicker;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView minPicker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ScheduleWheelView periodPicker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TpTime time;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean is24Hours;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean isSupportMinInterval;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f15672g = new LinkedHashMap();

    /* JADX INFO: compiled from: TimePickerView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView$b", "Lam/b;", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "wheel", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements am.b {
        b() {
        }

        @Override // am.b
        public void a(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
        }

        @Override // am.b
        public void b(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
            ScheduleWheelView scheduleWheelView = TimePickerView.this.hourPicker;
            j.e(scheduleWheelView);
            p pVar = p.f81172a;
            String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{TimePickerView.this.getRootViewDesc(), TimePickerView.this.getContext().getString(u7.p.talkback_time_picker_hour_only), TimePickerView.this.getContext().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
            j.g(str, "format(format, *args)");
            scheduleWheelView.announceForAccessibility(str);
        }
    }

    /* JADX INFO: compiled from: TimePickerView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView$c", "Lam/b;", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "wheel", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements am.b {
        c() {
        }

        @Override // am.b
        public void a(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
        }

        @Override // am.b
        public void b(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
            ScheduleWheelView scheduleWheelView = TimePickerView.this.minPicker;
            j.e(scheduleWheelView);
            p pVar = p.f81172a;
            String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{TimePickerView.this.getRootViewDesc(), TimePickerView.this.getContext().getString(u7.p.talkback_time_picker_minute_only), TimePickerView.this.getContext().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
            j.g(str, "format(format, *args)");
            scheduleWheelView.announceForAccessibility(str);
        }
    }

    /* JADX INFO: compiled from: TimePickerView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerView$d", "Lam/b;", "Lcom/tplink/hellotp/features/rules/builder/schedulepickers/views/ScheduleWheelView;", "wheel", "Lpf0/j;", "a", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements am.b {
        d() {
        }

        @Override // am.b
        public void a(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
        }

        @Override // am.b
        public void b(ScheduleWheelView wheel) {
            j.h(wheel, "wheel");
            ScheduleWheelView scheduleWheelView = TimePickerView.this.periodPicker;
            j.e(scheduleWheelView);
            p pVar = p.f81172a;
            String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{TimePickerView.this.getRootViewDesc(), TimePickerView.this.getContext().getString(u7.p.talkback_time_picker_period_only), TimePickerView.this.getContext().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
            j.g(str, "format(format, *args)");
            scheduleWheelView.announceForAccessibility(str);
        }
    }

    public TimePickerView(Context context) {
        super(context);
    }

    private final String[] getMinWithIntervalArray() {
        String[] strArr = new String[12];
        for (int i11 = 0; i11 < 12; i11++) {
            p pVar = p.f81172a;
            String str = String.format("%01d", Arrays.copyOf(new Object[]{Integer.valueOf(i11 * 5)}, 1));
            j.g(str, "format(format, *args)");
            String strY = t.y(str, "", SSLClient.WHITE_SPACE, false, 4, null);
            int length = strY.length() - 1;
            int i12 = 0;
            boolean z11 = false;
            while (i12 <= length) {
                boolean z12 = j.j(strY.charAt(!z11 ? i12 : length), 32) <= 0;
                if (z11) {
                    if (!z12) {
                        break;
                    }
                    length--;
                } else if (z12) {
                    i12++;
                } else {
                    z11 = true;
                }
            }
            strArr[i11] = strY.subSequence(i12, length + 1).toString();
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRootViewDesc() {
        StringBuilder sb2 = new StringBuilder();
        if (this.is24Hours) {
            ScheduleWheelView scheduleWheelView = this.hourPicker;
            j.e(scheduleWheelView);
            sb2.append(m(scheduleWheelView.getCurrentValue()));
            sb2.append(" : ");
            ScheduleWheelView scheduleWheelView2 = this.minPicker;
            j.e(scheduleWheelView2);
            sb2.append(m(scheduleWheelView2.getCurrentValue()));
        } else {
            ScheduleWheelView scheduleWheelView3 = this.hourPicker;
            j.e(scheduleWheelView3);
            sb2.append(m(scheduleWheelView3.getCurrentValue()));
            sb2.append(" : ");
            ScheduleWheelView scheduleWheelView4 = this.minPicker;
            j.e(scheduleWheelView4);
            sb2.append(m(scheduleWheelView4.getCurrentValue()));
            sb2.append(SSLClient.WHITE_SPACE);
            ScheduleWheelView scheduleWheelView5 = this.periodPicker;
            j.e(scheduleWheelView5);
            sb2.append(m(scheduleWheelView5.getCurrentValue()));
        }
        String string = sb2.toString();
        j.g(string, "timeBuilder.toString()");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(a aVar, TimePickerView this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        if (aVar != null) {
            aVar.a6(scheduleWheelView, i11, i12);
        }
        this$0.setContentDescription(this$0.getRootViewDesc());
        ScheduleWheelView scheduleWheelView2 = this$0.hourPicker;
        j.e(scheduleWheelView2);
        p pVar = p.f81172a;
        Resources resources = this$0.getResources();
        int i13 = u7.p.talkback_time_picker_hour;
        ScheduleWheelView scheduleWheelView3 = this$0.hourPicker;
        j.e(scheduleWheelView3);
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{resources.getString(i13, this$0.m(scheduleWheelView3.getCurrentValue())), this$0.getResources().getString(u7.p.talkback_double_tap_scroll_tip)}, 2));
        j.g(str, "format(format, *args)");
        scheduleWheelView2.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(a aVar, TimePickerView this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        if (aVar != null) {
            aVar.a6(scheduleWheelView, i11, i12);
        }
        this$0.setContentDescription(this$0.getRootViewDesc());
        ScheduleWheelView scheduleWheelView2 = this$0.minPicker;
        j.e(scheduleWheelView2);
        p pVar = p.f81172a;
        Resources resources = this$0.getResources();
        int i13 = u7.p.talkback_time_picker_minute;
        ScheduleWheelView scheduleWheelView3 = this$0.minPicker;
        j.e(scheduleWheelView3);
        String str = String.format("%s %s", Arrays.copyOf(new Object[]{resources.getString(i13, this$0.m(scheduleWheelView3.getCurrentValue())), this$0.getResources().getString(u7.p.talkback_double_tap_scroll_tip)}, 2));
        j.g(str, "format(format, *args)");
        scheduleWheelView2.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(a aVar, TimePickerView this$0, ScheduleWheelView scheduleWheelView, int i11, int i12) {
        j.h(this$0, "this$0");
        if (aVar != null) {
            aVar.a6(scheduleWheelView, i11, i12);
        }
        this$0.setContentDescription(this$0.getRootViewDesc());
        ScheduleWheelView scheduleWheelView2 = this$0.periodPicker;
        j.e(scheduleWheelView2);
        p pVar = p.f81172a;
        ScheduleWheelView scheduleWheelView3 = this$0.periodPicker;
        j.e(scheduleWheelView3);
        String str = String.format("%s, %s %s", Arrays.copyOf(new Object[]{this$0.m(scheduleWheelView3.getCurrentValue()), this$0.getContext().getString(u7.p.talkback_time_picker_period_only), this$0.getResources().getString(u7.p.talkback_double_tap_scroll_tip)}, 3));
        j.g(str, "format(format, *args)");
        scheduleWheelView2.setContentDescription(str);
    }

    private final String m(String value) {
        String strReplace;
        return (value == null || (strReplace = new Regex(SSLClient.WHITE_SPACE).replace(value, "")) == null) ? "" : strReplace;
    }

    private final String[] n(int count, int start, String format) {
        String[] strArr = new String[count - start];
        for (int i11 = start; i11 < count; i11++) {
            p pVar = p.f81172a;
            String str = String.format(format, Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            j.g(str, "format(format, *args)");
            String strY = t.y(str, "", "", false, 4, null);
            int length = strY.length() - 1;
            int i12 = 0;
            boolean z11 = false;
            while (i12 <= length) {
                boolean z12 = j.j(strY.charAt(!z11 ? i12 : length), 32) <= 0;
                if (z11) {
                    if (!z12) {
                        break;
                    }
                    length--;
                } else if (z12) {
                    i12++;
                } else {
                    z11 = true;
                }
            }
            strArr[i11 - start] = strY.subSequence(i12, length + 1).toString();
        }
        return strArr;
    }

    private final void p() {
        boolean zIs24HourFormat = DateFormat.is24HourFormat(getContext());
        this.is24Hours = zIs24HourFormat;
        String[] strArrN = !zIs24HourFormat ? n(13, 1, TimeModel.ZERO_LEADING_NUMBER_FORMAT) : n(24, 0, TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        String[] minWithIntervalArray = this.isSupportMinInterval ? getMinWithIntervalArray() : n(60, 0, TimeModel.ZERO_LEADING_NUMBER_FORMAT);
        if (this.is24Hours) {
            ScheduleWheelView scheduleWheelView = this.periodPicker;
            if (scheduleWheelView != null) {
                scheduleWheelView.setImportantForAccessibility(2);
            }
        } else {
            String[] strArr = {getResources().getString(u7.p.device_list_time_am), getResources().getString(u7.p.device_list_time_pm)};
            ScheduleWheelView scheduleWheelView2 = this.periodPicker;
            if (scheduleWheelView2 != null) {
                scheduleWheelView2.setAdapter(new wd0.a(strArr));
            }
            ScheduleWheelView scheduleWheelView3 = this.periodPicker;
            if (scheduleWheelView3 != null) {
                scheduleWheelView3.setImportantForAccessibility(1);
            }
        }
        ScheduleWheelView scheduleWheelView4 = this.hourPicker;
        if (scheduleWheelView4 != null) {
            scheduleWheelView4.setAdapter(new wd0.a(strArrN));
        }
        ScheduleWheelView scheduleWheelView5 = this.minPicker;
        if (scheduleWheelView5 != null) {
            scheduleWheelView5.setAdapter(new wd0.a(minWithIntervalArray));
        }
        ScheduleWheelView scheduleWheelView6 = this.hourPicker;
        if (scheduleWheelView6 != null) {
            scheduleWheelView6.setCyclic(true);
        }
        ScheduleWheelView scheduleWheelView7 = this.minPicker;
        if (scheduleWheelView7 != null) {
            scheduleWheelView7.setCyclic(true);
        }
        ScheduleWheelView scheduleWheelView8 = this.hourPicker;
        if (scheduleWheelView8 != null) {
            scheduleWheelView8.setImportantForAccessibility(1);
        }
        ScheduleWheelView scheduleWheelView9 = this.minPicker;
        if (scheduleWheelView9 != null) {
            scheduleWheelView9.setImportantForAccessibility(1);
        }
        ScheduleWheelView scheduleWheelView10 = this.hourPicker;
        if (scheduleWheelView10 != null) {
            scheduleWheelView10.setValueTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView11 = this.hourPicker;
        if (scheduleWheelView11 != null) {
            scheduleWheelView11.setItemTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView12 = this.minPicker;
        if (scheduleWheelView12 != null) {
            scheduleWheelView12.setValueTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView13 = this.minPicker;
        if (scheduleWheelView13 != null) {
            scheduleWheelView13.setItemTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView14 = this.periodPicker;
        if (scheduleWheelView14 != null) {
            scheduleWheelView14.setValueTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView15 = this.periodPicker;
        if (scheduleWheelView15 != null) {
            scheduleWheelView15.setItemTextSize(24.0f);
        }
        ScheduleWheelView scheduleWheelView16 = this.hourPicker;
        if (scheduleWheelView16 != null) {
            scheduleWheelView16.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView17 = this.minPicker;
        if (scheduleWheelView17 != null) {
            scheduleWheelView17.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView18 = this.periodPicker;
        if (scheduleWheelView18 != null) {
            scheduleWheelView18.setCenterDrawable(ContextCompat.getDrawable(getContext(), h.time_picker_highlighted_bgd));
        }
        ScheduleWheelView scheduleWheelView19 = this.hourPicker;
        if (scheduleWheelView19 != null) {
            scheduleWheelView19.setDrawShadow(true);
        }
        ScheduleWheelView scheduleWheelView20 = this.minPicker;
        if (scheduleWheelView20 != null) {
            scheduleWheelView20.setDrawShadow(true);
        }
        ScheduleWheelView scheduleWheelView21 = this.periodPicker;
        if (scheduleWheelView21 != null) {
            scheduleWheelView21.setDrawShadow(true);
        }
        int[] iArr = {-1996488705, -1996488705, -1996488705};
        ScheduleWheelView scheduleWheelView22 = this.hourPicker;
        if (scheduleWheelView22 != null) {
            scheduleWheelView22.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView23 = this.minPicker;
        if (scheduleWheelView23 != null) {
            scheduleWheelView23.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        ScheduleWheelView scheduleWheelView24 = this.periodPicker;
        if (scheduleWheelView24 != null) {
            scheduleWheelView24.setShadowColor(iArr[0], iArr[1], iArr[2]);
        }
        q();
    }

    private final void q() {
        int i11;
        TpTime tpTime = this.time;
        if (tpTime != null) {
            if (this.is24Hours) {
                int i12 = tpTime.f71898a;
                if (i12 == 12 || (i11 = tpTime.f71900c) != 2) {
                    ScheduleWheelView scheduleWheelView = this.hourPicker;
                    if (scheduleWheelView != null) {
                        scheduleWheelView.setCurrentItem(i12, false);
                    }
                } else {
                    ScheduleWheelView scheduleWheelView2 = this.hourPicker;
                    if (scheduleWheelView2 != null) {
                        scheduleWheelView2.setCurrentItem(i12 + ((i11 - 1) * 12), false);
                    }
                }
                if (this.isSupportMinInterval) {
                    ScheduleWheelView scheduleWheelView3 = this.minPicker;
                    if (scheduleWheelView3 != null) {
                        scheduleWheelView3.setCurrentItem(tpTime.f71899b / 5, false);
                        return;
                    }
                    return;
                }
                ScheduleWheelView scheduleWheelView4 = this.minPicker;
                if (scheduleWheelView4 != null) {
                    scheduleWheelView4.setCurrentItem(tpTime.f71899b, false);
                    return;
                }
                return;
            }
            if (tpTime.f71900c == 2) {
                ScheduleWheelView scheduleWheelView5 = this.periodPicker;
                if (scheduleWheelView5 != null) {
                    scheduleWheelView5.setCurrentItem(1, false);
                }
            } else {
                ScheduleWheelView scheduleWheelView6 = this.periodPicker;
                if (scheduleWheelView6 != null) {
                    scheduleWheelView6.setCurrentItem(0, false);
                }
            }
            ScheduleWheelView scheduleWheelView7 = this.hourPicker;
            if (scheduleWheelView7 != null) {
                scheduleWheelView7.setCurrentItem(tpTime.f71898a - 1, false);
            }
            if (this.isSupportMinInterval) {
                ScheduleWheelView scheduleWheelView8 = this.minPicker;
                if (scheduleWheelView8 != null) {
                    scheduleWheelView8.setCurrentItem(tpTime.f71899b / 5, false);
                    return;
                }
                return;
            }
            ScheduleWheelView scheduleWheelView9 = this.minPicker;
            if (scheduleWheelView9 != null) {
                scheduleWheelView9.setCurrentItem(tpTime.f71899b, false);
            }
        }
    }

    public View d(int i11) {
        Map<Integer, View> map = this.f15672g;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getMinutes() {
        /*
            r5 = this;
            boolean r0 = r5.is24Hours
            r1 = 0
            if (r0 != 0) goto L6c
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r0 = r5.periodPicker
            r2 = 1
            if (r0 == 0) goto L12
            int r0 = r0.getCurrentItem()
            if (r0 != 0) goto L12
            r0 = r2
            goto L13
        L12:
            r0 = r1
        L13:
            r3 = 11
            if (r0 == 0) goto L27
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r0 = r5.hourPicker
            if (r0 == 0) goto L23
            int r0 = r0.getCurrentItem()
            if (r0 != r3) goto L23
            r0 = r2
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L27
            goto L31
        L27:
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r0 = r5.hourPicker
            if (r0 == 0) goto L31
            int r0 = r0.getCurrentItem()
            int r0 = r0 + r2
            goto L32
        L31:
            r0 = r1
        L32:
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r4 = r5.periodPicker
            if (r4 == 0) goto L3e
            int r4 = r4.getCurrentItem()
            if (r4 != r2) goto L3e
            r4 = r2
            goto L3f
        L3e:
            r4 = r1
        L3f:
            if (r4 == 0) goto L51
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r4 = r5.hourPicker
            if (r4 == 0) goto L4c
            int r4 = r4.getCurrentItem()
            if (r4 != r3) goto L4c
            goto L4d
        L4c:
            r2 = r1
        L4d:
            if (r2 != 0) goto L51
            int r0 = r0 + 12
        L51:
            boolean r2 = r5.isSupportMinInterval
            if (r2 == 0) goto L60
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r2 = r5.minPicker
            if (r2 == 0) goto L98
            int r1 = r2.getCurrentItem()
            int r1 = r1 * 5
            goto L68
        L60:
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r2 = r5.minPicker
            if (r2 == 0) goto L98
            int r1 = r2.getCurrentItem()
        L68:
            int r0 = r0 * 60
            int r1 = r1 + r0
            goto L98
        L6c:
            boolean r0 = r5.isSupportMinInterval
            if (r0 == 0) goto L85
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r0 = r5.hourPicker
            if (r0 == 0) goto L98
            int r0 = r0.getCurrentItem()
            int r0 = r0 * 60
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r2 = r5.minPicker
            if (r2 == 0) goto L97
            int r1 = r2.getCurrentItem()
            int r1 = r1 * 5
            goto L97
        L85:
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r0 = r5.hourPicker
            if (r0 == 0) goto L98
            int r0 = r0.getCurrentItem()
            int r0 = r0 * 60
            com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView r2 = r5.minPicker
            if (r2 == 0) goto L97
            int r1 = r2.getCurrentItem()
        L97:
            int r1 = r1 + r0
        L98:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.schedule.builder.ui.timepicker.TimePickerView.getMinutes():int");
    }

    public final void i(final a aVar) {
        ScheduleWheelView scheduleWheelView = this.hourPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.o(new a() { // from class: qe.i
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView2, int i11, int i12) {
                    TimePickerView.j(aVar, this, scheduleWheelView2, i11, i12);
                }
            });
        }
        ScheduleWheelView scheduleWheelView2 = this.minPicker;
        if (scheduleWheelView2 != null) {
            scheduleWheelView2.o(new a() { // from class: qe.j
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView3, int i11, int i12) {
                    TimePickerView.k(aVar, this, scheduleWheelView3, i11, i12);
                }
            });
        }
        ScheduleWheelView scheduleWheelView3 = this.periodPicker;
        if (scheduleWheelView3 != null) {
            scheduleWheelView3.o(new a() { // from class: qe.k
                @Override // am.a
                public final void a6(ScheduleWheelView scheduleWheelView4, int i11, int i12) {
                    TimePickerView.l(aVar, this, scheduleWheelView4, i11, i12);
                }
            });
        }
        ScheduleWheelView scheduleWheelView4 = this.hourPicker;
        if (scheduleWheelView4 != null) {
            scheduleWheelView4.p(new b());
        }
        ScheduleWheelView scheduleWheelView5 = this.minPicker;
        if (scheduleWheelView5 != null) {
            scheduleWheelView5.p(new c());
        }
        ScheduleWheelView scheduleWheelView6 = this.periodPicker;
        if (scheduleWheelView6 != null) {
            scheduleWheelView6.p(new d());
        }
    }

    public final void o(TpTime tpTime, boolean z11) {
        j.h(tpTime, "tpTime");
        this.time = tpTime;
        this.isSupportMinInterval = z11;
        p();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.hourPicker = (ScheduleWheelView) d(i.timepicker_hour);
        this.minPicker = (ScheduleWheelView) d(i.timepicker_min);
        this.periodPicker = (ScheduleWheelView) d(i.timepicker_period);
        boolean zIs24HourFormat = DateFormat.is24HourFormat(getContext().getApplicationContext());
        this.is24Hours = zIs24HourFormat;
        ScheduleWheelView scheduleWheelView = this.periodPicker;
        if (scheduleWheelView != null) {
            scheduleWheelView.setVisibility(zIs24HourFormat ? 8 : 0);
        }
        ViewCompat.setImportantForAccessibility(this, 1);
    }

    public final void r(TpTime time) {
        j.h(time, "time");
        this.time = time;
        q();
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TimePickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
