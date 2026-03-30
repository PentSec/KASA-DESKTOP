package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.animation.Easing;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.LimitLine;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IFillFormatter;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.dataprovider.LineDataProvider;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.utils.Transformer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.android.material.timepicker.TimeModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.iot.cloud.bean.thing.result.ChartEntryData;
import com.tplink.iot.cloud.bean.thing.result.Temp;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.collections.r;
import pf0.j;
import yf0.p;

/* JADX INFO: compiled from: TempReportChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 h2\u00020\u0001:\u0002<?B'\b\u0007\u0012\u0006\u0010b\u001a\u00020a\u0012\n\b\u0002\u0010d\u001a\u0004\u0018\u00010c\u0012\b\b\u0002\u0010e\u001a\u00020\b¢\u0006\u0004\bf\u0010gJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J \u0010\r\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0018\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J$\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J\u0010\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0002JB\u0010\u001f\u001a\u00020\u00022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\bH\u0002J\u0018\u0010\"\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002J\u0018\u0010#\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020 H\u0002J\f\u0010%\u001a\u00020\u0002*\u00020$H\u0002J\f\u0010&\u001a\u00020\u0002*\u00020$H\u0002J\u000e\u0010)\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'J\b\u0010*\u001a\u00020\u0002H\u0014J\u0018\u0010-\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\b2\u0006\u0010,\u001a\u00020\bH\u0014J\u0010\u00100\u001a\u00020\u00022\u0006\u0010/\u001a\u00020.H\u0014J<\u00105\u001a\u00020\u00022\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\f\u001a\u00020\u00042\u0006\u00103\u001a\u00020\u00062\b\b\u0002\u00104\u001a\u00020\u0006J \u00108\u001a\u00020\u00022\u0018\u00107\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000206J\u000e\u0010;\u001a\u00020\u00022\u0006\u0010:\u001a\u000209R\u0014\u0010>\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R*\u0010A\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010CR\u0014\u0010F\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010CR\u0014\u0010G\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b%\u0010CR\u0014\u0010H\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b&\u0010CR\u0014\u0010I\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0019\u0010CR\u0014\u0010J\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0018\u0010=R\u0014\u0010K\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b#\u0010=R\u0014\u0010M\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\bL\u0010CR\u0014\u0010N\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\"\u0010=R\u0016\u0010P\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010OR\u0014\u0010Q\u001a\u00020\u00048\u0002X\u0082D¢\u0006\u0006\n\u0004\b\r\u0010=R\u001e\u0010U\u001a\n R*\u0004\u0018\u00010'0'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u001c\u0010Y\u001a\n R*\u0004\u0018\u00010V0V8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u0014\u0010]\u001a\u00020Z8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b[\u0010\\R\u0018\u0010`\u001a\u00020\u0004*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b^\u0010_¨\u0006i"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart;", "Lcom/github/mikephil/charting/charts/LineChart;", "Lpf0/j;", "m", "", "t", "", "getMax", "", "e", "yMin", "yMax", "frostProtectTemp", "s", "Lcom/github/mikephil/charting/data/LineDataSet;", "dataSet", "Lcom/github/mikephil/charting/data/BarEntry;", "barEntry", "n", "", "tempList", "tempType", "l", "j", "k", "i", "", "list", "tempEntryList", "tempTye", FirebaseAnalytics.Param.INDEX, "d", "Lcom/tplink/iot/cloud/bean/thing/result/ChartEntryData;", "entry", "q", "o", "Lcom/github/mikephil/charting/components/LimitLine;", "f", "g", "Ljava/util/TimeZone;", "timeZone", "setDeviceTimeZone", "onFinishInflate", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "Landroid/graphics/Canvas;", "canvas", "onDraw", "targetTempList", "insideTempList", "playAnim", "isFirst", "r", "Lkotlin/Function2;", "action", "setOnDrawHighlightLineListener", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "setTemperatureUnit", "a", "F", "mMaxHeight", "b", "Lyf0/p;", "mOnDrawHighlightLineListener", "c", "I", "mChartLineColor", "mHeatingStatusColor", "mNoDataStatusColor", "mTransparentColor", "mOpenWindowStatusColor", "mGreenColor", "mChartLineWidth", "mFrostLineWidth", "p", "mTextColor", "mTextSize", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "mFahrenheitZero", "kotlin.jvm.PlatformType", "v", "Ljava/util/TimeZone;", "mDeviceTimeZone", "Lcom/github/mikephil/charting/components/YAxis;", "getYAxis", "()Lcom/github/mikephil/charting/components/YAxis;", "yAxis", "", "getMTempUnitStr", "()Ljava/lang/String;", "mTempUnitStr", "h", "(I)F", "dp", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "x", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempReportChart extends LineChart {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static boolean f43744y;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final float mMaxHeight;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private p<? super Float, ? super Float, j> mOnDrawHighlightLineListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final int mChartLineColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int mHeatingStatusColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int mNoDataStatusColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final int mTransparentColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final int mOpenWindowStatusColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final int mGreenColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final float mChartLineWidth;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final float mFrostLineWidth;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final int mTextColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final float mTextSize;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final float mFahrenheitZero;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private TimeZone mDeviceTimeZone;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f43760w;

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.chart.TempReportChart$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TempReportChart.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart$a;", "", "", "is24HourFormat", "Z", "a", "()Z", "set24HourFormat", "(Z)V", "", "LABEL_EVENT", "Ljava/lang/String;", "LABEL_INSIDE_TEMP", "LABEL_TARGET_TEMP", "LABEL_WINDOW_OPEN", "", "TYPE_INSIDE_TEMP", "I", "TYPE_TARGET_TEMP", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final boolean a() {
            return TempReportChart.f43744y;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: TempReportChart.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016R\u001e\u0010\u000b\u001a\n \t*\u0004\u0018\u00010\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u001c\u0010\u000f\u001a\n \t*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart$b;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "Ljava/util/TimeZone;", "timeZone", "a", "", "value", "", "getFormattedValue", "kotlin.jvm.PlatformType", "Ljava/util/TimeZone;", "formatTimeZone", "Ljava/util/Calendar;", "b", "Ljava/util/Calendar;", "zeroClockTime", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class b extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private TimeZone formatTimeZone;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final Calendar zeroClockTime;

        public b() {
            TimeZone timeZone = TimeZone.getDefault();
            this.formatTimeZone = timeZone;
            Calendar calendar = Calendar.getInstance(timeZone);
            calendar.setTime(new Date());
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            this.zeroClockTime = calendar;
        }

        public final b a(TimeZone timeZone) {
            kotlin.jvm.internal.j.h(timeZone, "timeZone");
            this.formatTimeZone = timeZone;
            return this;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance(this.formatTimeZone);
            calendar.setTime(this.zeroClockTime.getTime());
            calendar.add(12, (int) (15 * value));
            Companion companion = TempReportChart.INSTANCE;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat((companion.a() ? "H" : "h") + ":mm" + (companion.a() ? "" : " a"), Locale.getDefault());
            simpleDateFormat.setTimeZone(this.formatTimeZone);
            String str = simpleDateFormat.format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "simpleDateFormat.format(calendar.time)");
            return str;
        }
    }

    /* JADX INFO: compiled from: TempReportChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends ValueFormatter {
        c() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT + TempReportChart.this.getMTempUnitStr(), Arrays.copyOf(new Object[]{Integer.valueOf((int) value)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
    }

    /* JADX INFO: compiled from: TempReportChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart$d", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends ValueFormatter {
        d() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format(TimeModel.NUMBER_FORMAT + TempReportChart.this.getMTempUnitStr(), Arrays.copyOf(new Object[]{Integer.valueOf((int) value)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempReportChart(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void d(List<LineDataSet> list, List<BarEntry> list2, List<? extends BarEntry> list3, int i11, int i12) {
        int i13 = i12 <= 0 ? 0 : i12 - 1;
        if (i11 == 1) {
            LineDataSet lineDataSet = new LineDataSet(list2, "targetTemp" + i12);
            Object data = list3.get(i13).getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.thing.result.ChartEntryData");
            q(lineDataSet, (ChartEntryData) data);
            list.add(lineDataSet);
            return;
        }
        LineDataSet lineDataSet2 = new LineDataSet(list2, "insideTemp" + i12);
        Object data2 = list3.get(i13).getData();
        kotlin.jvm.internal.j.f(data2, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.thing.result.ChartEntryData");
        o(lineDataSet2, (ChartEntryData) data2);
        list.add(lineDataSet2);
    }

    private final int e(float t11, boolean getMax) {
        int iCeil = (int) (getMax ? Math.ceil(t11) : Math.floor(t11));
        int i11 = iCeil % 10;
        if (i11 == 0) {
            if (!getMax) {
                return iCeil;
            }
        } else {
            if (!getMax) {
                return iCeil - Math.abs(i11);
            }
            iCeil -= Math.abs(i11);
        }
        return iCeil + 10;
    }

    private final void f(LimitLine limitLine) {
        limitLine.setXOffset(2.0f);
        limitLine.setTextColor(this.mTextColor);
        limitLine.setTextSize(this.mTextSize);
        limitLine.setLineWidth(this.mChartLineWidth);
        limitLine.setLineColor(this.mChartLineColor);
        limitLine.enableDashedLine(h(2), h(4), 0.0f);
    }

    private final void g(LimitLine limitLine) {
        limitLine.setXOffset(2.0f);
        limitLine.setTextColor(this.mTextColor);
        limitLine.setTextSize(this.mTextSize);
        limitLine.setLineWidth(this.mFrostLineWidth);
        limitLine.setLineColor(this.mGreenColor);
        limitLine.enableDashedLine(6.0f, 6.0f, 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMTempUnitStr() {
        return this.mTempUnit.getUnitText();
    }

    private final YAxis getYAxis() {
        return this.mAxisLeft;
    }

    private final float h(int i11) {
        return TypedValue.applyDimension(1, i11, getContext().getResources().getDisplayMetrics());
    }

    private final boolean i(BarEntry barEntry) {
        List<String> deviceState;
        ChartEntryData chartEntryData = (ChartEntryData) barEntry.getData();
        return chartEntryData != null && (deviceState = chartEntryData.getDeviceState()) != null && deviceState.contains(EnumTRVState.TRV_FROST_PROTECTION);
    }

    private final boolean j(BarEntry barEntry) {
        ChartEntryData chartEntryData = (ChartEntryData) barEntry.getData();
        return chartEntryData == null || chartEntryData.getDeviceState().contains(Temp.DEVICE_NO_DATA);
    }

    private final boolean k(BarEntry barEntry) {
        List<String> deviceState;
        ChartEntryData chartEntryData = (ChartEntryData) barEntry.getData();
        return chartEntryData != null && (deviceState = chartEntryData.getDeviceState()) != null && deviceState.contains(Temp.DEVICE_NOT_HEATING);
    }

    private final List<LineDataSet> l(List<? extends BarEntry> tempList, int tempType) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = arrayList2;
        int i11 = 0;
        boolean zJ = true;
        boolean zI = true;
        boolean zK = true;
        for (Object obj : tempList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            BarEntry barEntry = (BarEntry) obj;
            if (i11 == 0) {
                arrayList3 = new ArrayList();
                arrayList3.add(barEntry);
                zJ = j(barEntry);
                zK = k(barEntry);
                zI = i(barEntry);
            } else {
                boolean zJ2 = j(barEntry);
                if (zJ != zJ2) {
                    if (!arrayList3.isEmpty()) {
                        d(arrayList, arrayList3, tempList, tempType, i11);
                    }
                    arrayList3 = new ArrayList();
                    arrayList3.add(barEntry);
                    zJ = j(barEntry);
                    zK = k(barEntry);
                    zI = i(barEntry);
                } else if (zJ2) {
                    arrayList3.add(barEntry);
                } else if (zI != i(barEntry) && tempType == 1) {
                    if (!arrayList3.isEmpty()) {
                        d(arrayList, arrayList3, tempList, tempType, i11);
                    }
                    arrayList3 = new ArrayList();
                    arrayList3.add(barEntry);
                    zJ = j(barEntry);
                    zK = k(barEntry);
                    zI = i(barEntry);
                } else if (tempType != 1 || zK == k(barEntry)) {
                    arrayList3.add(barEntry);
                } else {
                    if (!arrayList3.isEmpty()) {
                        d(arrayList, arrayList3, tempList, tempType, i11);
                    }
                    arrayList3 = new ArrayList();
                    arrayList3.add(barEntry);
                    zJ = j(barEntry);
                    zK = k(barEntry);
                    zI = i(barEntry);
                }
            }
            boolean z11 = zJ;
            boolean z12 = zI;
            ArrayList arrayList4 = arrayList3;
            boolean z13 = zK;
            if (i11 == r.k(tempList) && !arrayList4.isEmpty()) {
                d(arrayList, arrayList4, tempList, tempType, i11);
            }
            i11 = i12;
            zJ = z11;
            zI = z12;
            arrayList3 = arrayList4;
            zK = z13;
        }
        return arrayList;
    }

    private final void m() {
        this.mLegend.setEnabled(false);
        this.mDescription.setEnabled(false);
        setDragEnabled(true);
        setScaleXEnabled(false);
        setScaleYEnabled(false);
        setNoDataText("");
        setHighlighter(new f(this));
        XAxis xAxis = this.mXAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGridColor(this.mChartLineColor);
        xAxis.setGridLineWidth(this.mChartLineWidth);
        xAxis.enableGridDashedLine(h(2), h(4), 0.0f);
        xAxis.setAxisLineColor(this.mChartLineColor);
        xAxis.setAxisLineWidth(this.mChartLineWidth);
        xAxis.setSpaceMin(0.0f);
        xAxis.setSpaceMax(0.0f);
        xAxis.setTextColor(this.mTextColor);
        xAxis.setTextSize(this.mTextSize);
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(96.0f);
        xAxis.setLabelCount(5, true);
        f43744y = y.u(getContext());
        b bVar = new b();
        TimeZone mDeviceTimeZone = this.mDeviceTimeZone;
        kotlin.jvm.internal.j.g(mDeviceTimeZone, "mDeviceTimeZone");
        xAxis.setValueFormatter(bVar.a(mDeviceTimeZone));
        YAxis yAxis = getYAxis();
        yAxis.setDrawGridLines(false);
        yAxis.setDrawLabels(true);
        yAxis.setLabelCount(1, true);
        yAxis.setAxisLineColor(this.mChartLineColor);
        yAxis.setAxisLineWidth(this.mChartLineWidth);
        yAxis.setTextColor(-1);
        yAxis.setTextSize(this.mTextSize);
        yAxis.setValueFormatter(new c());
        ViewPortHandler mViewPortHandler = this.mViewPortHandler;
        kotlin.jvm.internal.j.g(mViewPortHandler, "mViewPortHandler");
        YAxis yAxis2 = getYAxis();
        kotlin.jvm.internal.j.g(yAxis2, "yAxis");
        Transformer mLeftAxisTransformer = this.mLeftAxisTransformer;
        kotlin.jvm.internal.j.g(mLeftAxisTransformer, "mLeftAxisTransformer");
        this.mAxisRendererLeft = new h(mViewPortHandler, yAxis2, mLeftAxisTransformer);
        YAxis yAxis3 = this.mAxisRight;
        yAxis3.setDrawGridLines(false);
        yAxis3.setDrawLabels(true);
        yAxis3.setLabelCount(1, true);
        yAxis3.setPosition(YAxis.YAxisLabelPosition.OUTSIDE_CHART);
        yAxis3.setAxisLineColor(this.mChartLineColor);
        yAxis3.setAxisLineWidth(this.mChartLineWidth);
        yAxis3.setTextColor(-1);
        yAxis3.setTextSize(this.mTextSize);
        yAxis3.setValueFormatter(new d());
        ChartAnimator mAnimator = this.mAnimator;
        kotlin.jvm.internal.j.g(mAnimator, "mAnimator");
        ViewPortHandler mViewPortHandler2 = this.mViewPortHandler;
        kotlin.jvm.internal.j.g(mViewPortHandler2, "mViewPortHandler");
        this.mRenderer = new g(this, mAnimator, mViewPortHandler2);
        setExtraBottomOffset(9.0f);
    }

    private final void n(LineDataSet lineDataSet, BarEntry barEntry) {
        Object data = barEntry.getData();
        kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.thing.result.ChartEntryData");
        if (!((ChartEntryData) data).getDeviceState().contains(EnumTRVState.TRV_WINDOW_OPEN)) {
            lineDataSet.setDrawCircles(false);
            return;
        }
        lineDataSet.setDrawCircles(true);
        lineDataSet.setCircleRadius(5.0f);
        lineDataSet.setCircleHoleRadius(3.0f);
        lineDataSet.setCircleColor(-1);
        lineDataSet.setCircleColor(this.mOpenWindowStatusColor);
        lineDataSet.setLineWidth(2.0f);
    }

    private final void o(LineDataSet lineDataSet, ChartEntryData chartEntryData) {
        int i11;
        boolean z11 = true;
        lineDataSet.setHighlightEnabled(true);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setDrawFilled(true);
        lineDataSet.setFillFormatter(new IFillFormatter() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.e
            @Override // com.github.mikephil.charting.formatter.IFillFormatter
            public final float getFillLinePosition(ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
                return TempReportChart.p(this.f43769a, iLineDataSet, lineDataProvider);
            }
        });
        List<String> deviceState = chartEntryData.getDeviceState();
        if (deviceState != null && !deviceState.isEmpty()) {
            z11 = false;
        }
        if (z11 || chartEntryData.getDeviceState().contains(Temp.DEVICE_NO_DATA)) {
            lineDataSet.enableDashedLine(3.0f, 3.0f, 0.0f);
            i11 = this.mNoDataStatusColor;
        } else {
            i11 = this.mGreenColor;
        }
        lineDataSet.setColor(i11);
        lineDataSet.setFillDrawable(chartEntryData.getDeviceState().contains(Temp.DEVICE_NO_DATA) ? new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-1118482, -2960686}) : new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{-2147431244, 16777215}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float p(TempReportChart this$0, ILineDataSet iLineDataSet, LineDataProvider lineDataProvider) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        return this$0.getYAxis().getAxisMinimum();
    }

    private final void q(LineDataSet lineDataSet, ChartEntryData chartEntryData) {
        boolean z11 = true;
        lineDataSet.setHighlightEnabled(true);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setDrawCircles(false);
        if (chartEntryData != null) {
            List<String> deviceState = chartEntryData.getDeviceState();
            if (deviceState != null && !deviceState.isEmpty()) {
                z11 = false;
            }
            if (!z11 && !chartEntryData.getDeviceState().contains(Temp.DEVICE_NO_DATA)) {
                if (chartEntryData.getDeviceState().contains(Temp.DEVICE_NOT_HEATING)) {
                    lineDataSet.setColor(this.mHeatingStatusColor);
                    lineDataSet.enableDashedLine(3.0f, 3.0f, 0.0f);
                    return;
                } else if (chartEntryData.getDeviceState().contains(EnumTRVState.TRV_FROST_PROTECTION)) {
                    lineDataSet.setColor(this.mNoDataStatusColor);
                    return;
                } else {
                    lineDataSet.setColor(this.mHeatingStatusColor);
                    lineDataSet.disableDashedLine();
                    return;
                }
            }
        }
        lineDataSet.setColor(this.mTransparentColor);
    }

    private final void s(float f11, float f12, float f13) {
        int iE = e(f11, false);
        int iE2 = e(f12, true);
        if (f13 > iE2) {
            iE2 = e(f13, true);
        }
        if (f13 < iE) {
            iE = e(f13, false);
        }
        YAxis yAxis = getYAxis();
        float f14 = iE2;
        yAxis.setAxisMaximum(f14);
        float f15 = iE;
        yAxis.setAxisMinimum(f15);
        yAxis.removeAllLimitLines();
        while (iE <= iE2) {
            LimitLine limitLine = new LimitLine(iE, iE + getMTempUnitStr());
            f(limitLine);
            yAxis.addLimitLine(limitLine);
            iE += 10;
        }
        LimitLine limitLine2 = new LimitLine(f13, ((int) f13) + getMTempUnitStr());
        g(limitLine2);
        yAxis.addLimitLine(limitLine2);
        YAxis yAxis2 = this.mAxisRight;
        yAxis2.setAxisMaximum(f14);
        yAxis2.setAxisMinimum(f15);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onDraw(Canvas canvas) {
        Highlight highlight;
        p<? super Float, ? super Float, j> pVar;
        kotlin.jvm.internal.j.h(canvas, "canvas");
        super.onDraw(canvas);
        Highlight[] highlighted = getHighlighted();
        if (highlighted != null) {
            if (!(!(highlighted.length == 0))) {
                highlighted = null;
            }
            if (highlighted == null || (highlight = highlighted[0]) == null || highlight.getDrawX() > getContentRect().right || highlight.getDrawX() < getContentRect().left || (pVar = this.mOnDrawHighlightLineListener) == null) {
                return;
            }
            pVar.mo6invoke(Float.valueOf(highlight.getDrawX()), Float.valueOf(this.mViewPortHandler.contentTop()));
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        m();
    }

    @Override // com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(getMeasuredWidth(), Math.min(getMeasuredHeight(), (int) this.mMaxHeight));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(List<? extends BarEntry> targetTempList, List<? extends BarEntry> insideTempList, float f11, boolean z11, boolean z12) {
        Object next;
        Object next2;
        kotlin.jvm.internal.j.h(targetTempList, "targetTempList");
        kotlin.jvm.internal.j.h(insideTempList, "insideTempList");
        f43744y = y.u(getContext());
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(targetTempList);
        arrayList.addAll(insideTempList);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                float y11 = ((BarEntry) next).getY();
                do {
                    Object next3 = it.next();
                    float y12 = ((BarEntry) next3).getY();
                    if (Float.compare(y11, y12) > 0) {
                        next = next3;
                        y11 = y12;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        BarEntry barEntry = (BarEntry) next;
        Float fValueOf = barEntry != null ? Float.valueOf(barEntry.getY()) : null;
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            next2 = it2.next();
            if (it2.hasNext()) {
                float y13 = ((BarEntry) next2).getY();
                do {
                    Object next4 = it2.next();
                    float y14 = ((BarEntry) next4).getY();
                    if (Float.compare(y13, y14) < 0) {
                        next2 = next4;
                        y13 = y14;
                    }
                } while (it2.hasNext());
            }
        } else {
            next2 = null;
        }
        BarEntry barEntry2 = (BarEntry) next2;
        Float fValueOf2 = barEntry2 != null ? Float.valueOf(barEntry2.getY()) : null;
        if (fValueOf == null || fValueOf2 == null || fValueOf.floatValue() <= -200.0f || fValueOf2.floatValue() >= 200.0f) {
            s(5.0f, 25.0f, f11);
        } else {
            s(fValueOf.floatValue(), fValueOf2.floatValue(), f11);
        }
        setData(new LineData());
        Iterator<LineDataSet> it3 = l(insideTempList, 2).iterator();
        while (it3.hasNext()) {
            ((LineData) getData()).addDataSet(it3.next());
        }
        Iterator<LineDataSet> it4 = l(targetTempList, 1).iterator();
        while (it4.hasNext()) {
            ((LineData) getData()).addDataSet(it4.next());
        }
        int i11 = 0;
        for (Object obj : targetTempList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                r.r();
            }
            BarEntry barEntry3 = (BarEntry) obj;
            Object data = barEntry3.getData();
            kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.thing.result.ChartEntryData");
            if (((ChartEntryData) data).getDeviceState().contains(EnumTRVState.TRV_WINDOW_OPEN)) {
                LineDataSet lineDataSet = new LineDataSet(q.d(barEntry3), "windowOpen" + i11);
                n(lineDataSet, barEntry3);
                ((LineData) getData()).addDataSet(lineDataSet);
            }
            i11 = i12;
        }
        ((LineData) getData()).setDrawValues(false);
        if (z11) {
            if (z12) {
                animateXY(500, 1);
            } else {
                animateXY(1, 500, Easing.Linear, Easing.EaseOutBack);
            }
        }
        invalidate();
    }

    public final void setDeviceTimeZone(TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.mDeviceTimeZone = timeZone;
    }

    public final void setOnDrawHighlightLineListener(p<? super Float, ? super Float, j> action) {
        kotlin.jvm.internal.j.h(action, "action");
        this.mOnDrawHighlightLineListener = action;
    }

    public final void setTemperatureUnit(EnumTemperatureUnit unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        this.mTempUnit = unit;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempReportChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempReportChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f43760w = new LinkedHashMap();
        this.mMaxHeight = h(600);
        this.mChartLineColor = -2631463;
        this.mHeatingStatusColor = -26051;
        this.mNoDataStatusColor = -4934476;
        this.mOpenWindowStatusColor = -11632147;
        this.mGreenColor = -16724812;
        this.mChartLineWidth = 0.75f;
        this.mFrostLineWidth = 2.0f;
        this.mTextColor = -5789268;
        this.mTextSize = 12.0f;
        this.mTempUnit = EnumTemperatureUnit.CELSIUS;
        this.mFahrenheitZero = 32.0f;
        this.mDeviceTimeZone = TimeZone.getDefault();
    }

    public /* synthetic */ TempReportChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
