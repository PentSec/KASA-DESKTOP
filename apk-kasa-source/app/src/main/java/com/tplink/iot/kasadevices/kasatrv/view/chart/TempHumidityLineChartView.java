package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.View;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.LocalPast24hTempAndHumidityData;
import es.DayHistoryDataLocal;
import es.DetailEntry;
import es.n;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.m;
import kotlin.collections.s;
import kotlin.collections.v;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: TempHumidityLineChartView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 p2\u00020\u0001:\u0002qrB'\b\u0007\u0012\u0006\u0010j\u001a\u00020i\u0012\n\b\u0002\u0010l\u001a\u0004\u0018\u00010k\u0012\b\b\u0002\u0010m\u001a\u00020\u0015¢\u0006\u0004\bn\u0010oJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0002H\u0002J\u0016\u0010\u001b\u001a\u00020\u00022\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002J\u0010\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0013H\u0002J\u0010\u0010 \u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\u0010\u0010#\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!H\u0002J\u0010\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u0007H\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0013H\u0002J\b\u0010'\u001a\u00020\u0002H\u0002J\u0010\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020!H\u0002J?\u00103\u001a\u000202\"\b\b\u0000\u0010,*\u00020+2\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-2\f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000-2\b\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b3\u00104J\u000e\u00106\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u0007J\u0006\u00107\u001a\u00020\u0002J\u0006\u00108\u001a\u00020\u0002J\u000e\u0010,\u001a\u00020\u00022\u0006\u0010:\u001a\u000209J\u000e\u0010;\u001a\u00020\u00022\u0006\u0010:\u001a\u000209J\u000e\u0010<\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010=\u001a\u0002002\u0006\u0010\u001f\u001a\u00020\u0015J\u001e\u0010A\u001a\u00020\u00022\u0006\u0010:\u001a\u00020>2\u0006\u00101\u001a\u0002002\u0006\u0010@\u001a\u00020?J\u0016\u0010B\u001a\u00020\u00022\u0006\u0010:\u001a\u00020>2\u0006\u0010@\u001a\u00020?R\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\"\u00101\u001a\u0002008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\b1\u0010K\"\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010R\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010\u0017R\u0014\u0010T\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010\u0017R\"\u0010[\u001a\u00020?8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u0017R\u001b\u0010a\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010E\u001a\u0004\b_\u0010`R\u001b\u0010d\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010E\u001a\u0004\bc\u0010`R\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010g¨\u0006s"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChartView;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseReportChartView;", "Lpf0/j;", "J", "K", "F", "G", "", "getHumidityLabel", "Lcom/github/mikephil/charting/data/Entry;", "entry", "P", "R", "Les/d;", "details", "Q", "U", ExifInterface.LONGITUDE_WEST, "O", "", "exception", "", "B", "I", "", "Lcom/github/mikephil/charting/data/BarEntry;", "list", "Y", "value", "w", "yMin", "x", "y", "", "localTime", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "tempUnit", "X", "D", "v", "localTimeUTC", "", "z", "", ExifInterface.GPS_DIRECTION_TRUE, "", "dataList", "exceptionList", "", "isCelsius", "Landroid/text/SpannableString;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Landroid/text/SpannableString;", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "setChartTitle", "L", ExifInterface.LONGITUDE_EAST, "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/LocalPast24hTempAndHumidityData;", "data", ExifInterface.LATITUDE_SOUTH, "C", "H", "Les/b;", "Ljava/util/Calendar;", "currentCalendar", "N", "M", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;", "i1", "Lpf0/f;", "getChart", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;", "chart", "p1", "Z", "()Z", "setCelsius", "(Z)V", "v1", "Ljava/lang/String;", "unitStr", "x1", "type", "y1", RtspHeaders.Values.MODE, "M1", "Ljava/util/Calendar;", "getLatestQuarter", "()Ljava/util/Calendar;", "setLatestQuarter", "(Ljava/util/Calendar;)V", "latestQuarter", "V1", "todayPoints", "b2", "getTodayStr", "()Ljava/lang/String;", "todayStr", "i2", "getYesterdayStr", "yesterdayStr", "Lcom/tplink/iot/devices/ths/view/chart/b;", "p2", "Lcom/tplink/iot/devices/ths/view/chart/b;", "past24hRenderer", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "x2", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityLineChartView extends BaseReportChartView {

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    public Calendar latestQuarter;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private int todayPoints;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f todayStr;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final pf0.f chart;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final pf0.f yesterdayStr;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private boolean isCelsius;

    /* JADX INFO: renamed from: p2, reason: collision with root package name and from kotlin metadata */
    private com.tplink.iot.devices.ths.view.chart.b past24hRenderer;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private String unitStr;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public Map<Integer, View> f43734v2;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final int type;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final int mode;

    /* JADX INFO: compiled from: TempHumidityLineChartView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001c\u0010\n\u001a\n \u0007*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChartView$b;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Ljava/util/Calendar;", "kotlin.jvm.PlatformType", "a", "Ljava/util/Calendar;", "zeroClockTime", "Ljava/text/SimpleDateFormat;", "b", "Ljava/text/SimpleDateFormat;", "daySdf", "<init>", "(Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChartView;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public final class b extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Calendar zeroClockTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final SimpleDateFormat daySdf;

        public b() {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            this.zeroClockTime = calendar;
            this.daySdf = y.u(TempHumidityLineChartView.this.getContext()) ? new SimpleDateFormat("H:mm", Locale.getDefault()) : new SimpleDateFormat("h:mm a", Locale.getDefault());
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(this.zeroClockTime.getTime());
            calendar.add(12, (int) (15 * value));
            String formattedTime = this.daySdf.format(calendar.getTime());
            if (!y.u(TempHumidityLineChartView.this.getContext())) {
                j.g(formattedTime, "formattedTime");
                if (t.C(formattedTime, "6:00", false, 2, null)) {
                    String strSubstring = formattedTime.substring(0, 4);
                    j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring;
                }
            }
            j.g(formattedTime, "{\n                formattedTime\n            }");
            return formattedTime;
        }
    }

    /* JADX INFO: compiled from: TempHumidityLineChartView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChartView$c", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements OnChartValueSelectedListener {
        c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TempHumidityLineChartView.this.R();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            if (entry != null) {
                TempHumidityLineChartView.this.P(entry);
            }
            if (highlight != null) {
                TempHumidityLineChartView.this.n(highlight.getXPx());
            }
        }
    }

    /* JADX INFO: compiled from: TempHumidityLineChartView.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChartView$d", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements OnChartValueSelectedListener {
        d() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TempHumidityLineChartView.this.R();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            Object data = entry != null ? entry.getData() : null;
            DetailEntry detailEntry = data instanceof DetailEntry ? (DetailEntry) data : null;
            if (detailEntry == null) {
                return;
            }
            TempHumidityLineChartView.this.Q(detailEntry);
            TempHumidityLineChartView.this.U(detailEntry);
            TempHumidityLineChartView.this.W(entry);
            TempHumidityLineChartView.this.O(detailEntry);
            TempHumidityLineChartView.this.getCvMarkerView().setVisibility(0);
            TempHumidityLineChartView.this.getLlInfo().setVisibility(4);
            if (highlight != null) {
                TempHumidityLineChartView.this.n(highlight.getXPx());
            }
        }
    }

    /* JADX INFO: compiled from: TempHumidityLineChartView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChartView$e", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e extends ValueFormatter {
        e() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            Object objClone = TempHumidityLineChartView.this.getLatestQuarter().clone();
            j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
            Calendar calendar = (Calendar) objClone;
            calendar.add(12, (((int) value) - 95) * 15);
            String formattedTime = TempHumidityLineChartView.this.getDaySdf().format(calendar.getTime());
            if (!y.u(TempHumidityLineChartView.this.getContext())) {
                j.g(formattedTime, "formattedTime");
                if (t.C(formattedTime, "6:00", false, 2, null)) {
                    String strSubstring = formattedTime.substring(0, 4);
                    j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    return strSubstring;
                }
            }
            j.g(formattedTime, "{\n                      …ime\n                    }");
            return formattedTime;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChartView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final <T extends Number> SpannableString A(List<T> dataList, List<T> exceptionList, Boolean isCelsius) {
        int iIndexOf;
        int iH;
        if (isCelsius == null) {
            j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            ArrayList<Integer> arrayList = (ArrayList) dataList;
            iIndexOf = arrayList.indexOf(Collections.max(arrayList));
            iH = i(arrayList);
        } else {
            j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            ArrayList<Float> arrayList2 = (ArrayList) dataList;
            arrayList2.contains(Collections.max(arrayList2));
            iIndexOf = arrayList2.indexOf(Collections.max(arrayList2));
            iH = h(arrayList2);
        }
        qb0.a.d("TempHumidityLineChart", "minIndex:" + iH + "   maxIndex:" + iIndexOf + "   exceptionOfMin:" + exceptionList.get(iH).floatValue() + "   exceptionOfMax:" + exceptionList.get(iIndexOf).floatValue());
        String str = isCelsius == null ? "%" : isCelsius.booleanValue() ? "℃" : "℉";
        return f(rr.a.c(Float.valueOf(dataList.get(iH).floatValue())) + str, rr.a.c(Float.valueOf(dataList.get(iIndexOf).floatValue())) + str, !(exceptionList.get(iH).floatValue() == 0.0f), !(exceptionList.get(iIndexOf).floatValue() == 0.0f));
    }

    private final int B(float exception) {
        return !((exception > 0.0f ? 1 : (exception == 0.0f ? 0 : -1)) == 0) ? q.a(R.color.common_iot_red) : q.a(R.color.common_iot_dark_black);
    }

    private final String D(float value) {
        if (value == -1000.0f) {
            String string = getContext().getString(R.string.setting_no_data);
            j.g(string, "{\n            context.ge…etting_no_data)\n        }");
            return string;
        }
        return rr.a.c(Float.valueOf(value)) + this.unitStr;
    }

    private final void F() {
        this.unitStr = "%";
        getTvDataType().setText(getHumidityLabel());
        getChart().setOnChartValueSelectedListener(new c());
    }

    private final void G() {
        getChart().setOnChartValueSelectedListener(new d());
    }

    private final void I() {
        Highlight highlight;
        Highlight[] highlighted = getChart().getHighlighted();
        if (highlighted == null || (highlight = (Highlight) m.t(highlighted)) == null) {
            return;
        }
        n(highlight.getXPx());
    }

    private final void J() {
        XAxis xAxis = getChart().getXAxis();
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(96.0f);
        xAxis.setLabelCount(5, true);
        xAxis.setValueFormatter(new b());
    }

    private final void K() {
        getTvNoData().setText(q.b(R.string.past_24h_no_data));
        TempHumidityLineChart chart = getChart();
        com.tplink.iot.devices.ths.view.chart.b bVar = new com.tplink.iot.devices.ths.view.chart.b(chart.getViewPortHandler(), chart.getXAxis(), chart.getTransformer(YAxis.AxisDependency.LEFT));
        this.past24hRenderer = bVar;
        chart.setXAxisRenderer(bVar);
        XAxis xAxis = getChart().getXAxis();
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(95.0f);
        xAxis.setLabelCount(4, true);
        xAxis.setValueFormatter(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(DetailEntry detailEntry) {
        getTvMarkerEvent().setVisibility(detailEntry.b() ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void P(Entry entry) {
        getTvMakerDataNoIcon().setText(D(entry.getY()));
        Object data = entry.getData();
        if ((data instanceof Integer ? (Integer) data : null) != null) {
            getTvMakerDataNoIcon().setTextColor(B(r0.intValue()));
        }
        getTvMarkerTime().setText(C(entry));
        getCvMarkerView().setVisibility(0);
        getLlInfo().setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(DetailEntry detailEntry) {
        String strD = D(detailEntry.getInsideTemp());
        getTvMarkerData().setText(strD);
        getTvMakerDataNoIcon().setText(strD);
        int iB = B(detailEntry.getTempException());
        getTvMarkerData().setTextColor(iB);
        getTvMakerDataNoIcon().setTextColor(iB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R() {
        getCvMarkerView().setVisibility(8);
        if (getNoData()) {
            return;
        }
        getLlInfo().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(DetailEntry detailEntry) {
        getTvMarkerData2().setText(D(detailEntry.getTargetTemp()));
    }

    private final void V(long j11) {
        setLocalTimeInMillis(j11);
        com.tplink.iot.devices.ths.view.chart.b bVar = this.past24hRenderer;
        if (bVar == null) {
            j.y("past24hRenderer");
            bVar = null;
        }
        bVar.a(z(getLocalTimeInMillis()));
        v();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void W(Entry entry) {
        getTvMarkerTime().setText(C(entry));
    }

    private final void X(String str) {
        this.unitStr = EnumTemperatureUnit.INSTANCE.a(str).getUnitText();
    }

    private final void Y(List<? extends BarEntry> list) {
        List<? extends BarEntry> list2 = list;
        Iterator<T> it = list2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            float y11 = ((BarEntry) next).getY();
            do {
                Object next2 = it.next();
                float y12 = ((BarEntry) next2).getY();
                if (Float.compare(y11, y12) < 0) {
                    next = next2;
                    y11 = y12;
                }
            } while (it.hasNext());
        }
        float y13 = ((BarEntry) next).getY();
        YAxis yAxis = getChart().getYAxis();
        if (y13 <= -1000.0f) {
            if (this.type == 1) {
                yAxis.setAxisMaximum(80.0f);
                yAxis.setAxisMinimum(0.0f);
                return;
            } else {
                yAxis.setAxisMaximum(40.0f);
                yAxis.setAxisMinimum(-20.0f);
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (!(((BarEntry) obj).getY() == -1000.0f)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it2.next();
        if (it2.hasNext()) {
            float y14 = ((BarEntry) next3).getY();
            do {
                Object next4 = it2.next();
                float y15 = ((BarEntry) next4).getY();
                if (Float.compare(y14, y15) > 0) {
                    next3 = next4;
                    y14 = y15;
                }
            } while (it2.hasNext());
        }
        float y16 = ((BarEntry) next3).getY();
        yAxis.setAxisMaximum(w(y13));
        yAxis.setAxisMinimum(x(y16));
    }

    private final TempHumidityLineChart getChart() {
        return (TempHumidityLineChart) this.chart.getValue();
    }

    private final String getHumidityLabel() {
        if (isInEditMode()) {
            return "Humidity(%)";
        }
        return q.b(R.string.humidity) + "(%)";
    }

    private final String getTodayStr() {
        Object value = this.todayStr.getValue();
        j.g(value, "<get-todayStr>(...)");
        return (String) value;
    }

    private final String getYesterdayStr() {
        Object value = this.yesterdayStr.getValue();
        j.g(value, "<get-yesterdayStr>(...)");
        return (String) value;
    }

    private final void v() {
        this.todayPoints = (getLatestQuarter().get(11) * 4) + (getLatestQuarter().get(12) / 15) + 1;
    }

    private final float w(float value) {
        float f11 = 10;
        float fCeil = (float) Math.ceil(value / f11);
        float f12 = fCeil * f11;
        return (f12 > value ? 1 : (f12 == value ? 0 : -1)) == 0 ? (fCeil + 1) * f11 : f12;
    }

    private final float x(float yMin) {
        float f11;
        if (this.type != 1) {
            f11 = -20.0f;
            if (yMin < -20.0f) {
                return y(yMin);
            }
            if (yMin >= 0.0f) {
                return 0.0f;
            }
        } else {
            if (yMin < 0.0f) {
                return y(yMin);
            }
            f11 = 20.0f;
            if (yMin < 20.0f) {
                return 0.0f;
            }
        }
        return f11;
    }

    private final float y(float value) {
        float f11 = 10;
        float fFloor = (float) Math.floor(value / f11);
        float f12 = fFloor * f11;
        return (f12 > value ? 1 : (f12 == value ? 0 : -1)) == 0 ? (fFloor - 1) * f11 : f12;
    }

    private final int[] z(long localTimeUTC) {
        setLatestQuarter(n.j(localTimeUTC, getTimeZone()));
        Object objClone = getLatestQuarter().clone();
        j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 95; -1 < i11; i11--) {
            if (calendar.get(11) % 6 == 0 && calendar.get(12) == 0) {
                arrayList.add(Integer.valueOf(i11));
            }
            calendar.add(12, -15);
        }
        v.v(arrayList);
        return CollectionsKt___CollectionsKt.n0(arrayList);
    }

    public final String C(Entry entry) {
        StringBuilder sb2;
        String yesterdayStr;
        j.h(entry, "entry");
        int i11 = this.mode;
        if (i11 != 0) {
            if (i11 != 1) {
                return "-";
            }
            String formattedValue = getChart().getXAxis().getValueFormatter().getFormattedValue(entry.getX());
            j.g(formattedValue, "chart.xAxis.valueFormatt…etFormattedValue(entry.x)");
            return formattedValue;
        }
        Object objClone = getLatestQuarter().clone();
        j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        calendar.add(12, (((int) entry.getX()) - 95) * 15);
        StringBuilder sb3 = new StringBuilder();
        if (H((int) entry.getX())) {
            sb2 = new StringBuilder();
            yesterdayStr = getTodayStr();
        } else {
            sb2 = new StringBuilder();
            yesterdayStr = getYesterdayStr();
        }
        sb2.append(yesterdayStr);
        sb2.append(' ');
        sb3.append(sb2.toString());
        sb3.append(getDaySdf().format(calendar.getTime()));
        return sb3.toString();
    }

    public final void E() {
        getChart().d();
        getTvMarkerData().setVisibility(8);
        getTvMarkerData2().setVisibility(8);
        getTvMakerDataNoIcon().setVisibility(0);
        I();
    }

    public final boolean H(int x11) {
        return 95 - x11 < this.todayPoints;
    }

    public final void L() {
        getChart().m();
        getTvMarkerData().setVisibility(0);
        getTvMarkerData2().setVisibility(0);
        getTvMakerDataNoIcon().setVisibility(8);
        I();
    }

    public final void M(DayHistoryDataLocal data, Calendar currentCalendar) {
        j.h(data, "data");
        j.h(currentCalendar, "currentCalendar");
        List<Integer> listD = data.d();
        List<Integer> listC = data.c();
        getTvRange().setText(A(listD, listC, null));
        getTvPeriod().setText(getDayPeriodSdf().format(currentCalendar.getTime()));
        d(listD);
        int size = listD.size();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new BarEntry(i11, listD.get(i11).intValue(), listC.get(i11)));
        }
        Y(arrayList);
        getChart().o(arrayList);
    }

    public final void N(DayHistoryDataLocal data, boolean z11, Calendar currentCalendar) {
        j.h(data, "data");
        j.h(currentCalendar, "currentCalendar");
        List<Float> listG = data.g();
        List<Float> listF = data.f();
        List<Float> listE = data.e();
        List<Boolean> listH = data.h();
        this.unitStr = z11 ? "℃" : "℉";
        getTvDataType().setText(q.b(R.string.temperature) + '(' + this.unitStr + ')');
        getTvRange().setText(A(listG, listF, Boolean.valueOf(z11)));
        getTvPeriod().setText(getDayPeriodSdf().format(currentCalendar.getTime()));
        d(CollectionsKt___CollectionsKt.c0(listG, listE));
        int size = listG.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            DetailEntry detailEntry = new DetailEntry(listG.get(i11).floatValue(), listE.get(i11).floatValue(), listF.get(i11).floatValue(), null, 8, null);
            if (listH.get(i11).booleanValue()) {
                detailEntry.a();
            }
            float f11 = i11;
            arrayList.add(new BarEntry(f11, listG.get(i11).floatValue(), detailEntry));
            arrayList2.add(new BarEntry(f11, listE.get(i11).floatValue(), detailEntry));
        }
        Y(CollectionsKt___CollectionsKt.c0(arrayList, arrayList2));
        getChart().n(arrayList, arrayList2);
    }

    public final void S(LocalPast24hTempAndHumidityData data) {
        j.h(data, "data");
        V(data.getLocalTime() * ((long) 1000));
        List<Integer> past24hHumidity = data.getPast24hHumidity();
        List<Integer> past24hHumidityException = data.getPast24hHumidityException();
        getTvRange().setText(A(past24hHumidity, past24hHumidityException, null));
        getTvPeriod().setText(e(past24hHumidity.size()));
        d(past24hHumidity);
        int size = past24hHumidity.size();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(new BarEntry(i11, past24hHumidity.get(i11).intValue(), past24hHumidityException.get(i11)));
        }
        Y(arrayList);
        getChart().o(arrayList);
    }

    public final void T(LocalPast24hTempAndHumidityData data) {
        j.h(data, "data");
        V(data.getLocalTime() * ((long) 1000));
        X(data.getTempUnit());
        List<Integer> past24hTemp = data.getPast24hTemp();
        ArrayList arrayList = new ArrayList(s.s(past24hTemp, 10));
        Iterator<T> it = past24hTemp.iterator();
        while (true) {
            float f11 = -1000.0f;
            if (!it.hasNext()) {
                break;
            }
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue != -1000) {
                f11 = iIntValue / 10.0f;
            }
            arrayList.add(Float.valueOf(f11));
        }
        List listQ0 = CollectionsKt___CollectionsKt.q0(arrayList);
        List<Integer> past24hTempException = data.getPast24hTempException();
        ArrayList arrayList2 = new ArrayList(s.s(past24hTempException, 10));
        Iterator<T> it2 = past24hTempException.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Number) it2.next()).intValue();
            arrayList2.add(Float.valueOf(iIntValue2 != -1000 ? iIntValue2 / 10.0f : -1000.0f));
        }
        List listQ02 = CollectionsKt___CollectionsKt.q0(arrayList2);
        List<Integer> targetTemp = data.getTargetTemp();
        ArrayList arrayList3 = new ArrayList(s.s(targetTemp, 10));
        Iterator<T> it3 = targetTemp.iterator();
        while (it3.hasNext()) {
            int iIntValue3 = ((Number) it3.next()).intValue();
            arrayList3.add(Float.valueOf(iIntValue3 != -1000 ? iIntValue3 / 10.0f : -1000.0f));
        }
        List listQ03 = CollectionsKt___CollectionsKt.q0(arrayList3);
        List<List<String>> deviceStates = data.getDeviceStates();
        getTvDataType().setText(q.b(R.string.temperature) + '(' + this.unitStr + ')');
        getTvRange().setText(A(listQ0, listQ02, Boolean.valueOf(this.isCelsius)));
        getTvPeriod().setText(e(listQ0.size()));
        d(CollectionsKt___CollectionsKt.c0(listQ0, listQ03));
        int size = listQ0.size();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            DetailEntry detailEntry = new DetailEntry(((Number) listQ0.get(i11)).floatValue(), ((Number) listQ03.get(i11)).floatValue(), ((Number) listQ02.get(i11)).floatValue(), deviceStates.get(i11));
            float f12 = i11;
            arrayList4.add(new BarEntry(f12, ((Number) listQ0.get(i11)).floatValue(), detailEntry));
            arrayList5.add(new BarEntry(f12, ((Number) listQ03.get(i11)).floatValue(), detailEntry));
        }
        Y(CollectionsKt___CollectionsKt.c0(arrayList4, arrayList5));
        getChart().n(arrayList4, arrayList5);
    }

    public final Calendar getLatestQuarter() {
        Calendar calendar = this.latestQuarter;
        if (calendar != null) {
            return calendar;
        }
        j.y("latestQuarter");
        return null;
    }

    public final void setCelsius(boolean z11) {
        this.isCelsius = z11;
    }

    public final void setChartTitle(String title) {
        j.h(title, "title");
        getTvDataType().setText(title);
    }

    public final void setLatestQuarter(Calendar calendar) {
        j.h(calendar, "<set-?>");
        this.latestQuarter = calendar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChartView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43734v2 = new LinkedHashMap();
        this.chart = kotlin.b.b(new yf0.a<TempHumidityLineChart>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView$chart$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final TempHumidityLineChart invoke() {
                return this.this$0.getLineChart();
            }
        });
        this.isCelsius = true;
        this.unitStr = "℃";
        this.todayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView$todayStr$2
            @Override // yf0.a
            public final String invoke() {
                return q.b(R.string.today);
            }
        });
        this.yesterdayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.TempHumidityLineChartView$yesterdayStr$2
            @Override // yf0.a
            public final String invoke() {
                return q.b(R.string.yesterday);
            }
        });
        getChart().setVisibility(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, oo.b.TempHumidityLineChart, i11, 0);
        j.g(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…defStyleAttr, 0\n        )");
        int i12 = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.type = i12;
        int i13 = typedArrayObtainStyledAttributes.getInt(0, 0);
        this.mode = i13;
        typedArrayObtainStyledAttributes.recycle();
        if (i12 == 0) {
            G();
        } else if (i12 == 1) {
            F();
        }
        if (i13 == 0) {
            K();
        } else {
            if (i13 != 1) {
                return;
            }
            J();
        }
    }

    public /* synthetic */ TempHumidityLineChartView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
