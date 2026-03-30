package com.tplink.iot.widget.ths;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.widget.calendarView.CalendarView;
import com.tplink.iot.widget.calendarView.MonthViewPager;
import com.tplink.iot.widget.ths.THSCalendarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: THSCalendarView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001^\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u001fwB'\b\u0007\u0012\u0006\u0010q\u001a\u00020p\u0012\n\b\u0002\u0010s\u001a\u0004\u0018\u00010r\u0012\b\b\u0002\u0010t\u001a\u00020c¢\u0006\u0004\bu\u0010vJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0014\u0010\f\u001a\u00020\u0003*\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rJ\u0018\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\nJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013J\u0006\u0010\u0016\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017J\u0012\u0010\u001c\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010)\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010/\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u00104\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u00107\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00101\u001a\u0004\b6\u00103R\u0017\u0010:\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b8\u00101\u001a\u0004\b9\u00103R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010?R\u0017\u0010I\u001a\u00020D8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001e\u0010L\u001a\n J*\u0004\u0018\u00010\u00170\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR$\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u001e0Yj\b\u0012\u0004\u0012\u00020\u001e`Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010`\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010_R\u0018\u0010b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010h\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010eR$\u0010j\u001a\u0004\u0018\u00010i8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010o¨\u0006x"}, d2 = {"Lcom/tplink/iot/widget/ths/THSCalendarView;", "Landroid/widget/RelativeLayout;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "s", "t", "Lcom/tplink/iot/widget/ths/THSCalendarView$Range;", "range", "setMonthAndYearArrays", "Landroid/widget/ImageView;", "", PreviewAudio.AUDIO_ENABLE, "o", "Lcom/tplink/iot/widget/calendarView/CalendarView$m;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnCalendarSelectListener", "forceUpdate", "setCalendarRangeMode", "getCalendarRangeMode", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "n", "getSelectedCalendar", "Ljava/util/TimeZone;", "timeZone", AbstractSmartDevice.setTimeZone, "Landroid/view/View;", "v", "onClick", "", "", "a", "[Ljava/lang/String;", "getAllMonths", "()[Ljava/lang/String;", "allMonths", "Lcom/tplink/iot/widget/calendarView/CalendarView;", "b", "Lcom/tplink/iot/widget/calendarView/CalendarView;", "getCalendarView", "()Lcom/tplink/iot/widget/calendarView/CalendarView;", "calendarView", "Landroid/widget/TextView;", "c", "Landroid/widget/TextView;", "getTvMonthAndYear", "()Landroid/widget/TextView;", "tvMonthAndYear", "d", "Landroid/widget/ImageView;", "getIvMore", "()Landroid/widget/ImageView;", "ivMore", "e", "getIvArrowLeft", "ivArrowLeft", "f", "getIvArrowRight", "ivArrowRight", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "g", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "getMonthPickerView", "()Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "monthPickerView", "i", "getYearPickerView", "yearPickerView", "Landroid/widget/LinearLayout;", "k", "Landroid/widget/LinearLayout;", "getLlMonthYearPicker", "()Landroid/widget/LinearLayout;", "llMonthYearPicker", "kotlin.jvm.PlatformType", "Ljava/util/TimeZone;", "mTimeZone", "Ljava/util/Calendar;", "p", "Ljava/util/Calendar;", "getTodayCalendar", "()Ljava/util/Calendar;", "setTodayCalendar", "(Ljava/util/Calendar;)V", "todayCalendar", "", "q", "J", "tomorrowTimeInMillis", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "r", "Ljava/util/ArrayList;", "latestYears", "com/tplink/iot/widget/ths/THSCalendarView$c", "Lcom/tplink/iot/widget/ths/THSCalendarView$c;", "defaultInterceptListener", "Lcom/tplink/iot/widget/ths/THSCalendarView$Range;", "mRange", "", "w", "I", "currentShownYear", "x", "currentShownMonth", "Lcom/tplink/iot/widget/ths/THSCalendarView$a;", "mCalendarSelectListener", "Lcom/tplink/iot/widget/ths/THSCalendarView$a;", "getMCalendarSelectListener", "()Lcom/tplink/iot/widget/ths/THSCalendarView$a;", "setMCalendarSelectListener", "(Lcom/tplink/iot/widget/ths/THSCalendarView$a;)V", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Range", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSCalendarView extends RelativeLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String[] allMonths;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final CalendarView calendarView;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final TextView tvMonthAndYear;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivMore;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivArrowLeft;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ImageView ivArrowRight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final NumberPickerView monthPickerView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final NumberPickerView yearPickerView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout llMonthYearPicker;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TimeZone mTimeZone;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private Calendar todayCalendar;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private long tomorrowTimeInMillis;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> latestYears;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final c defaultInterceptListener;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Range mRange;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private int currentShownYear;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int currentShownMonth;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f63595y;

    /* JADX INFO: compiled from: THSCalendarView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/widget/ths/THSCalendarView$Range;", "", "(Ljava/lang/String;I)V", "TWO_YEAR", "ONE_MONTH", "ONE_YEAR", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum Range {
        TWO_YEAR,
        ONE_MONTH,
        ONE_YEAR
    }

    /* JADX INFO: compiled from: THSCalendarView.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/tplink/iot/widget/ths/THSCalendarView$a;", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
    }

    /* JADX INFO: compiled from: THSCalendarView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f63596a;

        static {
            int[] iArr = new int[Range.values().length];
            try {
                iArr[Range.TWO_YEAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Range.ONE_MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Range.ONE_YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f63596a = iArr;
        }
    }

    /* JADX INFO: compiled from: THSCalendarView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/widget/ths/THSCalendarView$c", "Lcom/tplink/iot/widget/calendarView/CalendarView$i;", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "", "b", "isClick", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements CalendarView.i {
        c() {
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.i
        public void a(com.tplink.iot.widget.calendarView.Calendar calendar, boolean z11) {
            j.h(calendar, "calendar");
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.i
        public boolean b(com.tplink.iot.widget.calendarView.Calendar calendar) {
            j.h(calendar, "calendar");
            return calendar.getTimeInMillis(THSCalendarView.this.mTimeZone) > THSCalendarView.this.tomorrowTimeInMillis;
        }
    }

    /* JADX INFO: compiled from: THSCalendarView.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/widget/ths/THSCalendarView$d", "Lcom/tplink/iot/widget/calendarView/CalendarView$i;", "Lcom/tplink/iot/widget/calendarView/Calendar;", "calendar", "", "b", "isClick", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements CalendarView.i {
        d() {
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.i
        public void a(com.tplink.iot.widget.calendarView.Calendar calendar, boolean z11) {
            j.h(calendar, "calendar");
        }

        @Override // com.tplink.iot.widget.calendarView.CalendarView.i
        public boolean b(com.tplink.iot.widget.calendarView.Calendar calendar) {
            j.h(calendar, "calendar");
            return calendar.getTimeInMillis(THSCalendarView.this.mTimeZone) > THSCalendarView.this.tomorrowTimeInMillis;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public THSCalendarView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(THSCalendarView this$0, NumberPickerView numberPickerView, int i11) {
        j.h(this$0, "this$0");
        if (i11 == 0) {
            if (this$0.yearPickerView.getValue() == 0 && numberPickerView.getValue() < this$0.calendarView.getMinRangeCalendar().getMonth() - 1) {
                numberPickerView.Y(this$0.calendarView.getMinRangeCalendar().getMonth() - 1);
            } else {
                if (this$0.yearPickerView.getValue() != this$0.latestYears.size() - 1 || numberPickerView.getValue() <= this$0.calendarView.getMaxRangeCalendar().getMonth() - 1) {
                    return;
                }
                numberPickerView.Y(this$0.calendarView.getMaxRangeCalendar().getMonth() - 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(THSCalendarView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        if (i12 == 0 && this$0.monthPickerView.getValue() < this$0.calendarView.getMinRangeCalendar().getMonth() - 1) {
            this$0.monthPickerView.Y(this$0.calendarView.getMinRangeCalendar().getMonth() - 1);
        } else {
            if (i12 != this$0.latestYears.size() - 1 || this$0.monthPickerView.getValue() <= this$0.calendarView.getMaxRangeCalendar().getMonth() - 1) {
                return;
            }
            this$0.monthPickerView.Y(this$0.calendarView.getMaxRangeCalendar().getMonth() - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(THSCalendarView this$0, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.o(this$0.ivArrowLeft, (i11 == this$0.calendarView.getMinRangeCalendar().getYear() && i12 == this$0.calendarView.getMinRangeCalendar().getMonth()) ? false : true);
        this$0.o(this$0.ivArrowRight, (i11 == this$0.calendarView.getMaxRangeCalendar().getYear() && i12 == this$0.calendarView.getMaxRangeCalendar().getMonth()) ? false : true);
        this$0.currentShownYear = i11;
        this$0.currentShownMonth = i12;
        TextView textView = this$0.tvMonthAndYear;
        p pVar = p.f81172a;
        String str = String.format("%s %d", Arrays.copyOf(new Object[]{this$0.allMonths[i12 - 1], Integer.valueOf(i11)}, 2));
        j.g(str, "format(format, *args)");
        textView.setText(str);
    }

    private final void o(ImageView imageView, boolean z11) {
        if (z11) {
            imageView.setEnabled(true);
            imageView.setAlpha(1.0f);
        } else {
            imageView.setEnabled(false);
            imageView.setAlpha(0.4f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(THSCalendarView this$0, int i11, int i12) {
        j.h(this$0, "this$0");
        this$0.o(this$0.ivArrowLeft, (i11 == this$0.calendarView.getMinRangeCalendar().getYear() && i12 == this$0.calendarView.getMinRangeCalendar().getMonth()) ? false : true);
        this$0.o(this$0.ivArrowRight, (i11 == this$0.calendarView.getMaxRangeCalendar().getYear() && i12 == this$0.calendarView.getMaxRangeCalendar().getMonth()) ? false : true);
        this$0.currentShownYear = i11;
        this$0.currentShownMonth = i12;
        TextView textView = this$0.tvMonthAndYear;
        p pVar = p.f81172a;
        String str = String.format("%s %d", Arrays.copyOf(new Object[]{this$0.allMonths[i12 - 1], Integer.valueOf(i11)}, 2));
        j.g(str, "format(format, *args)");
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(THSCalendarView this$0, NumberPickerView numberPickerView, int i11) {
        j.h(this$0, "this$0");
        if (i11 == 0) {
            if (this$0.yearPickerView.getValue() == 0 && numberPickerView.getValue() < this$0.calendarView.getMinRangeCalendar().getMonth() - 1) {
                numberPickerView.Y(this$0.calendarView.getMinRangeCalendar().getMonth() - 1);
            } else {
                if (this$0.yearPickerView.getValue() != this$0.latestYears.size() - 1 || numberPickerView.getValue() <= this$0.calendarView.getMaxRangeCalendar().getMonth() - 1) {
                    return;
                }
                numberPickerView.Y(this$0.calendarView.getMaxRangeCalendar().getMonth() - 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(THSCalendarView this$0, NumberPickerView numberPickerView, int i11, int i12) {
        j.h(this$0, "this$0");
        if (i12 == 0 && this$0.monthPickerView.getValue() < this$0.calendarView.getMinRangeCalendar().getMonth() - 1) {
            this$0.monthPickerView.Y(this$0.calendarView.getMinRangeCalendar().getMonth() - 1);
        } else {
            if (i12 != this$0.latestYears.size() - 1 || this$0.monthPickerView.getValue() <= this$0.calendarView.getMaxRangeCalendar().getMonth() - 1) {
                return;
            }
            this$0.monthPickerView.Y(this$0.calendarView.getMaxRangeCalendar().getMonth() - 1);
        }
    }

    private final void s() {
        if (m.i()) {
            if (this.llMonthYearPicker.getVisibility() == 0) {
                ObjectAnimator.ofFloat(this.ivMore, RelativeLayout.ROTATION.getName(), 90.0f, 0.0f).start();
                return;
            } else {
                ObjectAnimator.ofFloat(this.ivMore, RelativeLayout.ROTATION.getName(), 0.0f, 90.0f).start();
                return;
            }
        }
        if (this.llMonthYearPicker.getVisibility() == 0) {
            ObjectAnimator.ofFloat(this.ivMore, RelativeLayout.ROTATION.getName(), 0.0f, -90.0f).start();
        } else {
            ObjectAnimator.ofFloat(this.ivMore, RelativeLayout.ROTATION.getName(), -90.0f, 0.0f).start();
        }
    }

    public static /* synthetic */ void setCalendarRangeMode$default(THSCalendarView tHSCalendarView, Range range, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        tHSCalendarView.setCalendarRangeMode(range, z11);
    }

    private final void setMonthAndYearArrays(Range range) {
        this.latestYears.clear();
        int i11 = b.f63596a[range.ordinal()];
        if (i11 == 1) {
            Calendar calendar = Calendar.getInstance(this.mTimeZone);
            calendar.setTimeInMillis(this.todayCalendar.getTimeInMillis());
            calendar.add(1, -2);
            int i12 = calendar.get(1);
            int i13 = this.todayCalendar.get(1);
            if (i12 <= i13) {
                while (true) {
                    ArrayList<String> arrayList = this.latestYears;
                    p pVar = p.f81172a;
                    String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i12)}, 1));
                    j.g(str, "format(format, *args)");
                    arrayList.add(str);
                    if (i12 == i13) {
                        break;
                    } else {
                        i12++;
                    }
                }
            }
        } else if (i11 == 2) {
            Calendar calendar2 = Calendar.getInstance(this.mTimeZone);
            calendar2.setTimeInMillis(this.todayCalendar.getTimeInMillis());
            calendar2.add(6, -30);
            int i14 = calendar2.get(1);
            int i15 = this.todayCalendar.get(1);
            if (i14 <= i15) {
                while (true) {
                    ArrayList<String> arrayList2 = this.latestYears;
                    p pVar2 = p.f81172a;
                    String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i14)}, 1));
                    j.g(str2, "format(format, *args)");
                    arrayList2.add(str2);
                    if (i14 == i15) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
        } else if (i11 == 3) {
            Calendar calendar3 = Calendar.getInstance(this.mTimeZone);
            calendar3.setTimeInMillis(this.todayCalendar.getTimeInMillis());
            calendar3.add(1, -1);
            int i16 = calendar3.get(1);
            int i17 = this.todayCalendar.get(1);
            if (i16 <= i17) {
                while (true) {
                    ArrayList<String> arrayList3 = this.latestYears;
                    p pVar3 = p.f81172a;
                    String str3 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i16)}, 1));
                    j.g(str3, "format(format, *args)");
                    arrayList3.add(str3);
                    if (i16 == i17) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
        }
        this.yearPickerView.S((String[]) this.latestYears.toArray(new String[0]));
        this.monthPickerView.setValue(this.calendarView.getMaxRangeCalendar().getMonth() - 1);
        this.yearPickerView.setValue(this.latestYears.size() - 1);
    }

    private final void t() {
        if (this.llMonthYearPicker.getVisibility() == 0) {
            String str = this.latestYears.get(this.yearPickerView.getValue());
            j.g(str, "latestYears[yearPickerView.value]");
            int i11 = ((((Integer.parseInt(str) - this.currentShownYear) * 12) + this.monthPickerView.getValue()) + 1) - this.currentShownMonth;
            MonthViewPager monthViewPager = this.calendarView.getMonthViewPager();
            monthViewPager.setCurrentItem(monthViewPager.getCurrentItem() + i11);
            this.llMonthYearPicker.setVisibility(8);
            this.ivArrowRight.setVisibility(0);
            this.ivArrowLeft.setVisibility(0);
            return;
        }
        NumberPickerView numberPickerView = this.yearPickerView;
        ArrayList<String> arrayList = this.latestYears;
        p pVar = p.f81172a;
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(this.currentShownYear)}, 1));
        j.g(str2, "format(format, *args)");
        numberPickerView.setValue(arrayList.indexOf(str2));
        this.monthPickerView.setValue(this.currentShownMonth - 1);
        this.llMonthYearPicker.setVisibility(0);
        this.ivArrowRight.setVisibility(8);
        this.ivArrowLeft.setVisibility(8);
    }

    public final String[] getAllMonths() {
        return this.allMonths;
    }

    /* JADX INFO: renamed from: getCalendarRangeMode, reason: from getter */
    public final Range getMRange() {
        return this.mRange;
    }

    public final CalendarView getCalendarView() {
        return this.calendarView;
    }

    public final ImageView getIvArrowLeft() {
        return this.ivArrowLeft;
    }

    public final ImageView getIvArrowRight() {
        return this.ivArrowRight;
    }

    public final ImageView getIvMore() {
        return this.ivMore;
    }

    public final LinearLayout getLlMonthYearPicker() {
        return this.llMonthYearPicker;
    }

    public final a getMCalendarSelectListener() {
        return null;
    }

    public final NumberPickerView getMonthPickerView() {
        return this.monthPickerView;
    }

    public final com.tplink.iot.widget.calendarView.Calendar getSelectedCalendar() {
        com.tplink.iot.widget.calendarView.Calendar selectedCalendar = this.calendarView.getSelectedCalendar();
        j.g(selectedCalendar, "calendarView.selectedCalendar");
        return selectedCalendar;
    }

    public final Calendar getTodayCalendar() {
        return this.todayCalendar;
    }

    public final TextView getTvMonthAndYear() {
        return this.tvMonthAndYear;
    }

    public final NumberPickerView getYearPickerView() {
        return this.yearPickerView;
    }

    public final void n(com.tplink.iot.widget.calendarView.Calendar calendar) {
        if (calendar != null) {
            this.calendarView.m(calendar.getYear(), calendar.getMonth(), calendar.getDay());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if ((numValueOf != null && numValueOf.intValue() == R.id.tv_month_and_year) || (numValueOf != null && numValueOf.intValue() == R.id.iv_more)) {
            s();
            t();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_arrow_left) {
            this.calendarView.r(true);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.iv_arrow_right) {
            this.calendarView.q(true);
        }
    }

    public final void setCalendarRangeMode(Range range, boolean z11) {
        int i11;
        j.h(range, "range");
        if (this.mRange != range || z11) {
            this.mRange = range;
            int i12 = this.todayCalendar.get(1);
            int i13 = this.todayCalendar.get(2) + 1;
            int i14 = this.todayCalendar.get(5);
            if (range == Range.TWO_YEAR) {
                i11 = 29;
                this.calendarView.setRange(i12 - 2, (i13 == 2 && i14 == 29) ? 3 : i13, (i13 == 2 && i14 == 29) ? 1 : i14, i12, i13, i14);
                this.calendarView.o();
            } else {
                i11 = 29;
            }
            if (range == Range.ONE_MONTH) {
                Calendar calendar = Calendar.getInstance(this.mTimeZone);
                calendar.setTimeInMillis(this.todayCalendar.getTimeInMillis());
                calendar.add(6, -30);
                this.calendarView.setRange(calendar.get(1), calendar.get(2) + 1, calendar.get(5), i12, i13, i14);
                this.calendarView.o();
            }
            if (range == Range.ONE_YEAR) {
                this.calendarView.setRange(i12 - 1, (i13 == 2 && i14 == i11) ? 3 : i13, (i13 == 2 && i14 == i11) ? 1 : i14, i12, i13, i14);
                this.calendarView.o();
            }
            setMonthAndYearArrays(range);
        }
    }

    public final void setOnCalendarSelectListener(CalendarView.m listener) {
        j.h(listener, "listener");
        this.calendarView.setOnCalendarSelectListener(listener);
    }

    public final void setTimeZone(TimeZone timeZone) {
        j.h(timeZone, "timeZone");
        this.mTimeZone = timeZone;
        this.calendarView.setTimeZone(timeZone);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        j.g(calendar, "getInstance(timeZone).ap…ISECOND, 0)\n            }");
        this.todayCalendar = calendar;
        this.currentShownYear = calendar.get(1);
        this.currentShownMonth = this.todayCalendar.get(2) + 1;
        Calendar calendar2 = Calendar.getInstance(this.mTimeZone);
        calendar2.setTimeInMillis(System.currentTimeMillis());
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        calendar2.add(5, 1);
        this.tomorrowTimeInMillis = calendar2.getTimeInMillis();
        this.calendarView.setOnCalendarInterceptListener(new d());
        this.calendarView.setOnMonthChangeListener(new CalendarView.p() { // from class: nz.a
            @Override // com.tplink.iot.widget.calendarView.CalendarView.p
            public final void a(int i11, int i12) {
                THSCalendarView.p(this.f83708a, i11, i12);
            }
        });
        Range range = this.mRange;
        if (range == null) {
            range = Range.TWO_YEAR;
        }
        setCalendarRangeMode(range, true);
        this.monthPickerView.S(this.allMonths);
        this.monthPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: nz.b
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView, int i11) {
                THSCalendarView.q(this.f83709a, numberPickerView, i11);
            }
        });
        this.yearPickerView.setOnValueChangedListener(new NumberPickerView.d() { // from class: nz.c
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView, int i11, int i12) {
                THSCalendarView.r(this.f83710a, numberPickerView, i11, i12);
            }
        });
        Range range2 = this.mRange;
        if (range2 == null) {
            range2 = Range.TWO_YEAR;
        }
        setCalendarRangeMode(range2, true);
    }

    public final void setTodayCalendar(Calendar calendar) {
        j.h(calendar, "<set-?>");
        this.todayCalendar = calendar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public THSCalendarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public THSCalendarView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f63595y = new LinkedHashMap();
        String[] strArr = new String[12];
        for (int i12 = 0; i12 < 12; i12++) {
            strArr[i12] = "";
        }
        this.allMonths = strArr;
        TimeZone timeZone = TimeZone.getDefault();
        this.mTimeZone = timeZone;
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(System.currentTimeMillis());
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        j.g(calendar, "getInstance(mTimeZone).a…MILLISECOND, 0)\n        }");
        this.todayCalendar = calendar;
        Calendar calendar2 = Calendar.getInstance(this.mTimeZone);
        calendar2.setTimeInMillis(System.currentTimeMillis());
        calendar2.set(11, 0);
        calendar2.set(12, 0);
        calendar2.set(13, 0);
        calendar2.set(14, 0);
        calendar2.add(5, 1);
        this.tomorrowTimeInMillis = calendar2.getTimeInMillis();
        this.latestYears = new ArrayList<>();
        this.defaultInterceptListener = new c();
        this.currentShownYear = this.todayCalendar.get(1);
        this.currentShownMonth = this.todayCalendar.get(2) + 1;
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(2, 0);
        for (int i13 = 0; i13 < 12; i13++) {
            String[] strArr2 = this.allMonths;
            String displayName = calendar3.getDisplayName(2, 2, Locale.getDefault());
            if (displayName == null) {
                displayName = "";
            }
            strArr2[i13] = displayName;
            calendar3.add(2, 1);
        }
        if (n00.a.d(context)) {
            LayoutInflater.from(context).inflate(R.layout.view_ths_calendar_rtl, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(context).inflate(R.layout.view_ths_calendar, (ViewGroup) this, true);
        }
        View viewFindViewById = findViewById(R.id.calendar_view);
        j.g(viewFindViewById, "findViewById(R.id.calendar_view)");
        CalendarView calendarView = (CalendarView) viewFindViewById;
        this.calendarView = calendarView;
        View viewFindViewById2 = findViewById(R.id.tv_month_and_year);
        j.g(viewFindViewById2, "findViewById(R.id.tv_month_and_year)");
        TextView textView = (TextView) viewFindViewById2;
        this.tvMonthAndYear = textView;
        View viewFindViewById3 = findViewById(R.id.iv_more);
        j.g(viewFindViewById3, "findViewById(R.id.iv_more)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.ivMore = imageView;
        View viewFindViewById4 = findViewById(R.id.iv_arrow_left);
        j.g(viewFindViewById4, "findViewById(R.id.iv_arrow_left)");
        ImageView imageView2 = (ImageView) viewFindViewById4;
        this.ivArrowLeft = imageView2;
        View viewFindViewById5 = findViewById(R.id.iv_arrow_right);
        j.g(viewFindViewById5, "findViewById(R.id.iv_arrow_right)");
        ImageView imageView3 = (ImageView) viewFindViewById5;
        this.ivArrowRight = imageView3;
        View viewFindViewById6 = findViewById(R.id.month_picker);
        j.g(viewFindViewById6, "findViewById(R.id.month_picker)");
        NumberPickerView numberPickerView = (NumberPickerView) viewFindViewById6;
        this.monthPickerView = numberPickerView;
        View viewFindViewById7 = findViewById(R.id.year_picker);
        j.g(viewFindViewById7, "findViewById(R.id.year_picker)");
        NumberPickerView numberPickerView2 = (NumberPickerView) viewFindViewById7;
        this.yearPickerView = numberPickerView2;
        View viewFindViewById8 = findViewById(R.id.ll_month_year_picker);
        j.g(viewFindViewById8, "findViewById(R.id.ll_month_year_picker)");
        this.llMonthYearPicker = (LinearLayout) viewFindViewById8;
        textView.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView3.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        if (m.i()) {
            imageView.setImageResource(R.drawable.ic_right_green_arrow);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
            imageView.setRotation(0.0f);
            imageView2.setImageResource(R.drawable.ic_left_green_arrow);
            imageView3.setImageResource(R.drawable.ic_right_green_arrow);
        }
        findViewById(R.id.rl_date).setOnClickListener(this);
        numberPickerView.S(this.allMonths);
        numberPickerView.setOnScrollListener(new NumberPickerView.c() { // from class: nz.d
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.c
            public final void a(NumberPickerView numberPickerView3, int i14) {
                THSCalendarView.h(this.f83711a, numberPickerView3, i14);
            }
        });
        numberPickerView2.setOnValueChangedListener(new NumberPickerView.d() { // from class: nz.e
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView3, int i14, int i15) {
                THSCalendarView.i(this.f83712a, numberPickerView3, i14, i15);
            }
        });
        calendarView.setOnCalendarInterceptListener(this.defaultInterceptListener);
        calendarView.setOnMonthChangeListener(new CalendarView.p() { // from class: nz.f
            @Override // com.tplink.iot.widget.calendarView.CalendarView.p
            public final void a(int i14, int i15) {
                THSCalendarView.j(this.f83713a, i14, i15);
            }
        });
        calendarView.setOnClickListener(new View.OnClickListener() { // from class: nz.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                THSCalendarView.k(view);
            }
        });
        setCalendarRangeMode$default(this, Range.TWO_YEAR, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(View view) {
    }

    public final void setMCalendarSelectListener(a aVar) {
    }

    public /* synthetic */ THSCalendarView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
