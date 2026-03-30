package com.tplink.iot.widget.plug;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.NumberPickerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: YearDatePicker.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u001eB'\b\u0007\u0012\u0006\u0010K\u001a\u00020J\u0012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010L\u0012\b\b\u0002\u0010N\u001a\u00020\u0005¢\u0006\u0004\bO\u0010PJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J!\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0002J\u000e\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rJ.\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016J\u0016\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0016\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001c\u001a\u00020\u0005J\u0006\u0010\u001d\u001a\u00020\u0005R\u0016\u0010\u0011\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\u0013\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0016\u0010\u0012\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010\u0014\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001fR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010*\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010,\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b+\u0010)R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u00101R\u001d\u00107\u001a\b\u0012\u0004\u0012\u00020\u0005038\u0006¢\u0006\f\n\u0004\b\f\u00104\u001a\u0004\b5\u00106R#\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.080-8\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b:\u00101R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020.0-8\u0006¢\u0006\f\n\u0004\b<\u0010/\u001a\u0004\b=\u00101R\u0016\u0010@\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010\u001fR\u0016\u0010B\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010\u001fR$\u0010I\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006Q"}, d2 = {"Lcom/tplink/iot/widget/plug/YearDatePicker;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "g", "i", "", "month", "", "isStart", "h", "(ILjava/lang/Boolean;)V", "monthIndex", "k", "Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "l", "setOnDatePickerValueChangeListener", "isLeapYear", "startMonth", "startDayInMonth", "endMonth", "endDayInMonth", "setRange", "Ljava/util/TimeZone;", "timeZone", "setLeapYear", "day", "setCurrentMonthAndDay", "setCurrentMonthAndDaySmoothly", "getCurrentMonth", "getCurrentDay", "a", "I", "b", "c", "d", "e", "Z", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "f", "Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "getMonthPicker", "()Lcom/tplink/libbaseui/base/widget/NumberPickerView;", "monthPicker", "getDayPicker", "dayPicker", "", "", "Ljava/util/List;", "getAllMonths", "()Ljava/util/List;", "allMonths", "", "[Ljava/lang/Integer;", "getDayOfMonth", "()[Ljava/lang/Integer;", "dayOfMonth", "", "o", "getDayInStr", "dayInStr", "p", "getMonths", "months", "q", "currentMonth", "r", "currentDay", "s", "Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "getMOnDatePickerValueChangeListener", "()Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "setMOnDatePickerValueChangeListener", "(Lcom/tplink/iot/widget/plug/YearDatePicker$a;)V", "mOnDatePickerValueChangeListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class YearDatePicker extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int startMonth;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int endMonth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int startDayInMonth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int endDayInMonth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean isLeapYear;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final NumberPickerView monthPicker;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final NumberPickerView dayPicker;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<String> allMonths;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Integer[] dayOfMonth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<List<String>> dayInStr;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final List<String> months;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int currentMonth;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int currentDay;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private a mOnDatePickerValueChangeListener;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f63486v;

    /* JADX INFO: compiled from: YearDatePicker.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H&¨\u0006\b"}, d2 = {"Lcom/tplink/iot/widget/plug/YearDatePicker$a;", "", "", "currentMonth", "Lpf0/j;", "a", "currentDay", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(int i11);

        void b(int i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YearDatePicker(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(YearDatePicker this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.k(i12);
        int i13 = i12 + 1;
        this$0.currentMonth = i13;
        a aVar = this$0.mOnDatePickerValueChangeListener;
        if (aVar != null) {
            aVar.a(i13);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(YearDatePicker this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        int i13 = i12 + 1;
        this$0.currentDay = i13;
        a aVar = this$0.mOnDatePickerValueChangeListener;
        if (aVar != null) {
            aVar.b(i13);
        }
    }

    private final void g() {
        if (this.isLeapYear) {
            this.dayOfMonth[1] = 29;
        } else {
            this.dayOfMonth[1] = 28;
        }
    }

    private final void i() {
        this.months.clear();
        this.months.addAll(this.allMonths.subList(this.startMonth - 1, this.endMonth));
        this.monthPicker.S((String[]) this.months.toArray(new String[0]));
        this.monthPicker.setOnValueChangeListenerInScrolling(new NumberPickerView.e() { // from class: com.tplink.iot.widget.plug.l
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.e
            public final void ag(NumberPickerView numberPickerView, int i11, int i12) {
                YearDatePicker.j(this.f63501a, numberPickerView, i11, i12);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(YearDatePicker this$0, NumberPickerView numberPickerView, int i11, int i12) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i12 == 0) {
            this$0.h(this$0.startMonth, Boolean.TRUE);
            return;
        }
        int i13 = this$0.endMonth;
        int i14 = this$0.startMonth;
        if (i12 == i13 - i14) {
            this$0.h(i13, Boolean.FALSE);
        } else {
            this$0.h((i13 - i14) + i12, null);
        }
    }

    private final void k(int i11) {
        g();
        final int iIntValue = this.dayOfMonth[i11].intValue();
        String[] strArr = new String[iIntValue];
        int i12 = 0;
        while (i12 < iIntValue) {
            p pVar = p.f81172a;
            int i13 = i12 + 1;
            String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i13)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            strArr[i12] = str;
            i12 = i13;
        }
        final int i14 = this.currentDay;
        this.dayPicker.S(strArr);
        if (i14 > iIntValue) {
            this.currentDay = iIntValue;
        }
        a aVar = this.mOnDatePickerValueChangeListener;
        if (aVar != null) {
            aVar.b(this.currentDay);
        }
        this.dayPicker.post(new Runnable() { // from class: com.tplink.iot.widget.plug.i
            @Override // java.lang.Runnable
            public final void run() {
                YearDatePicker.l(i14, iIntValue, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(int i11, int i12, YearDatePicker this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (i11 > i12) {
            this$0.dayPicker.setValue(i12 - 1);
        } else {
            this$0.dayPicker.setValue(i11 - 1);
        }
    }

    public final List<String> getAllMonths() {
        return this.allMonths;
    }

    public final int getCurrentDay() {
        return this.currentDay;
    }

    public final int getCurrentMonth() {
        return this.currentMonth;
    }

    public final List<List<String>> getDayInStr() {
        return this.dayInStr;
    }

    public final Integer[] getDayOfMonth() {
        return this.dayOfMonth;
    }

    public final NumberPickerView getDayPicker() {
        return this.dayPicker;
    }

    public final a getMOnDatePickerValueChangeListener() {
        return this.mOnDatePickerValueChangeListener;
    }

    public final NumberPickerView getMonthPicker() {
        return this.monthPicker;
    }

    public final List<String> getMonths() {
        return this.months;
    }

    public final void setCurrentMonthAndDay(int i11, int i12) {
        this.currentMonth = i11;
        this.currentDay = i12;
        this.monthPicker.setValue(i11 - 1);
        k(this.currentMonth - 1);
        a aVar = this.mOnDatePickerValueChangeListener;
        if (aVar != null) {
            aVar.a(this.currentMonth);
        }
    }

    public final void setLeapYear(TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.isLeapYear = com.tplink.iot.widget.calendarView.b.A(Calendar.getInstance(timeZone).get(1));
    }

    public final void setMOnDatePickerValueChangeListener(a aVar) {
        this.mOnDatePickerValueChangeListener = aVar;
    }

    public final void setOnDatePickerValueChangeListener(a l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        this.mOnDatePickerValueChangeListener = l11;
    }

    public final void setRange(boolean z11, int i11, int i12, int i13, int i14) {
        this.isLeapYear = z11;
        if (z11) {
            this.dayOfMonth[1] = 29;
        } else {
            this.dayOfMonth[1] = 28;
        }
        boolean z12 = false;
        this.startMonth = 1 <= i11 && i11 < 13 ? i11 : 1;
        if (!(1 <= i12 && i12 <= this.dayOfMonth[i11 + (-1)].intValue())) {
            i12 = 1;
        }
        this.startDayInMonth = i12;
        this.endMonth = i11 <= i13 && i13 < 13 ? i13 : 12;
        if (1 <= i14 && i14 <= this.dayOfMonth[i13 - 1].intValue()) {
            z12 = true;
        }
        if (!z12) {
            i14 = this.dayOfMonth[i13 - 1].intValue();
        }
        this.endDayInMonth = i14;
        i();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YearDatePicker(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YearDatePicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f63486v = new LinkedHashMap();
        this.startMonth = 1;
        this.endMonth = 12;
        this.startDayInMonth = 1;
        this.endDayInMonth = 31;
        this.isLeapYear = true;
        this.allMonths = new ArrayList();
        this.dayOfMonth = new Integer[]{31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        this.dayInStr = new ArrayList();
        this.months = new ArrayList();
        this.currentMonth = 1;
        this.currentDay = 1;
        g();
        LayoutInflater.from(context).inflate(R.layout.view_year_date_picker, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.month_picker);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.month_picker)");
        this.monthPicker = (NumberPickerView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.day_picker);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.day_picker)");
        this.dayPicker = (NumberPickerView) viewFindViewById2;
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, 0);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MMMM", Locale.getDefault());
        for (int i12 = 0; i12 < 12; i12++) {
            List<String> list = this.allMonths;
            String str = simpleDateFormat.format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "monthSdf.format(tempCalendar.time)");
            list.add(str);
            calendar.add(2, 1);
        }
        this.months.addAll(this.allMonths);
        this.monthPicker.S((String[]) this.allMonths.toArray(new String[0]));
        NumberPickerView numberPickerView = this.dayPicker;
        String[] strArr = new String[31];
        int i13 = 0;
        while (i13 < 31) {
            p pVar = p.f81172a;
            int i14 = i13 + 1;
            String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i14)}, 1));
            kotlin.jvm.internal.j.g(str2, "format(format, *args)");
            strArr[i13] = str2;
            i13 = i14;
        }
        numberPickerView.S(strArr);
        this.monthPicker.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.plug.j
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i15, int i16) {
                YearDatePicker.e(this.f63499a, numberPickerView2, i15, i16);
            }
        });
        this.dayPicker.setOnValueChangedListener(new NumberPickerView.d() { // from class: com.tplink.iot.widget.plug.k
            @Override // com.tplink.libbaseui.base.widget.NumberPickerView.d
            public final void j7(NumberPickerView numberPickerView2, int i15, int i16) {
                YearDatePicker.f(this.f63500a, numberPickerView2, i15, i16);
            }
        });
    }

    public /* synthetic */ YearDatePicker(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    private final void h(int month, Boolean isStart) {
    }

    public final void setCurrentMonthAndDaySmoothly(int i11, int i12) {
    }
}
