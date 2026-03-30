package com.tplink.iot.devices.ths.view.chart;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.work.PeriodicWorkRequest;
import com.github.mikephil.charting.animation.ChartAnimator;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.highlight.IHighlighter;
import com.github.mikephil.charting.interfaces.datasets.ILineDataSet;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.XAxisRenderer;
import com.github.mikephil.charting.utils.ViewPortHandler;
import com.google.firebase.messaging.Constants;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.video.analytics.model.VideoAnalyticsState;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.v;
import kotlin.text.t;

/* JADX INFO: compiled from: TempHumidityBaseChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u009a\u00012\u00020\u0001:\u0002CJB\u0017\b\u0016\u0012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001B#\b\u0016\u0012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001\u0012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0097\u0001B,\b\u0016\u0012\n\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u0091\u0001\u0012\n\u0010\u0096\u0001\u001a\u0005\u0018\u00010\u0095\u0001\u0012\u0007\u0010\u0098\u0001\u001a\u00020\u0014¢\u0006\u0006\b\u0093\u0001\u0010\u0099\u0001J2\u0010\n\u001a\u00020\t\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J;\u0010\u000e\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u0012\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J \u0010\u001c\u001a\u00020\u001a2\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u001a0\u0004j\b\u0012\u0004\u0012\u00020\u001a`\u0005H\u0002J \u0010\u001d\u001a\u00020\u00142\u0016\u0010\u001b\u001a\u0012\u0012\u0004\u0012\u00020\u00140\u0004j\b\u0012\u0004\u0012\u00020\u0014`\u0005H\u0002J*\u0010#\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u00142\b\b\u0002\u0010\"\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\rH\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u001aH\u0002J\u0010\u0010'\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u001aH\u0002J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010%\u001a\u00020\u001aH\u0002J\b\u0010)\u001a\u00020\rH\u0002J\u0018\u0010.\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002J\b\u0010/\u001a\u00020\rH\u0014Ja\u00105\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b5\u00106J\u0093\u0001\u0010:\u001a\u00020\r\"\b\b\u0000\u0010\u0003*\u00020\u00022\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0016\u00107\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0016\u00108\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u0004j\b\u0012\u0004\u0012\u00028\u0000`\u00052\u0006\u00109\u001a\u0002012\u0006\u00104\u001a\u0002032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b:\u0010;J\u0006\u0010=\u001a\u00020<J\u0010\u0010>\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0014J\u001f\u0010A\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001e\u001a\u00020?2\u0006\u0010@\u001a\u00020\u001a¢\u0006\u0004\bA\u0010BR\"\u0010I\u001a\u0002018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010P\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010ZR\u0017\u0010_\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\n\u0010\\\u001a\u0004\b]\u0010^R\u0017\u0010a\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b.\u0010\\\u001a\u0004\b`\u0010^R\"\u0010g\u001a\u00020<8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bA\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u0014\u0010h\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010ZR\u0014\u0010i\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010ZR\u0014\u0010j\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010ZR\"\u00104\u001a\u0002038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001b\u0010t\u001a\u00020p8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010q\u001a\u0004\br\u0010sR?\u0010|\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020v0uj\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020v`w8\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R%\u0010\u0082\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b}\u0010Z\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R'\u0010\u0086\u0001\u001a\u00020Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0083\u0001\u0010Z\u001a\u0005\b\u0084\u0001\u0010\u007f\"\u0006\b\u0085\u0001\u0010\u0081\u0001R$\u0010\u008d\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00018\u0006¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R%\u0010\u0090\u0001\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b@\u0010K\u001a\u0005\b\u008e\u0001\u0010M\"\u0005\b\u008f\u0001\u0010O¨\u0006\u009b\u0001"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;", "Lcom/github/mikephil/charting/charts/LineChart;", "", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dataList", "", Constants.ScionAnalytics.PARAM_LABEL, "Lcom/github/mikephil/charting/data/LineDataSet;", "e", "", "isCelsius", "Lpf0/j;", "p", "(Ljava/util/ArrayList;Ljava/lang/Boolean;)V", "highestList", "lowestList", "o", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)V", "", "getXAxisLabelCount", "", "getSundayIndexList", "()[Ljava/lang/Integer;", "getDayLabelIndexList", "", "list", "k", "l", "dataSet", "Lcom/github/mikephil/charting/components/YAxis$AxisDependency;", "dependency", "lineColor", "fillColor", "n", "q", "value", "h", "i", "j", "m", "Lcom/github/mikephil/charting/highlight/Highlight;", "highlight", "Landroid/graphics/Canvas;", "canvas", "f", VideoAnalyticsState.STATE_INIT, "exceptionList", "", "time", "Ljava/util/TimeZone;", "timeZone", "setTempOrHumidityData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/util/TimeZone;Ljava/lang/Boolean;)V", "highestExceptionList", "lowestExceptionList", "timeInMillis", "setSingleTempOrHumidityData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/util/TimeZone;Ljava/lang/Boolean;)V", "Ljava/util/Calendar;", "d", "onDraw", "Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;", "x", "g", "(Lcom/github/mikephil/charting/interfaces/datasets/ILineDataSet;F)Ljava/lang/Float;", "a", "J", "getLocalTimeInMillis", "()J", "setLocalTimeInMillis", "(J)V", "localTimeInMillis", "b", "I", "getDataSize", "()I", "setDataSize", "(I)V", "dataSize", "Lcom/github/mikephil/charting/renderer/XAxisRenderer;", "c", "Lcom/github/mikephil/charting/renderer/XAxisRenderer;", "getDefaultRenderer", "()Lcom/github/mikephil/charting/renderer/XAxisRenderer;", "setDefaultRenderer", "(Lcom/github/mikephil/charting/renderer/XAxisRenderer;)V", "defaultRenderer", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "whitePaint", "F", "getHighlightCircleInnerRadius", "()F", "highlightCircleInnerRadius", "getHighlightCircleOuterWidth", "highlightCircleOuterWidth", "Ljava/util/Calendar;", "getLatestQuarter", "()Ljava/util/Calendar;", "setLatestQuarter", "(Ljava/util/Calendar;)V", "latestQuarter", "tempPaint", "humidityPaint", "exceptionCirclePaint", "Ljava/util/TimeZone;", AbstractSmartDevice.getTimeZone, "()Ljava/util/TimeZone;", AbstractSmartDevice.setTimeZone, "(Ljava/util/TimeZone;)V", "Ljava/text/SimpleDateFormat;", "Lpf0/f;", "getDaySdf", "()Ljava/text/SimpleDateFormat;", "daySdf", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "r", "Ljava/util/HashMap;", "getExceptionListMap", "()Ljava/util/HashMap;", "exceptionListMap", "s", "getLeftPaint", "()Landroid/graphics/Paint;", "setLeftPaint", "(Landroid/graphics/Paint;)V", "leftPaint", "v", "getRightPaint", "setRightPaint", "rightPaint", "", "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart$b;", "w", "Ljava/util/List;", "getPointsOnYAxis", "()Ljava/util/List;", "pointsOnYAxis", "getMonthLabelCount", "setMonthLabelCount", "monthLabelCount", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "z", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityBaseChart extends LineChart {
    private static final int A;
    private static final int B;
    private static final int H;
    private static final int I;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private long localTimeInMillis;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int dataSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public XAxisRenderer defaultRenderer;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Paint whitePaint;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float highlightCircleInnerRadius;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final float highlightCircleOuterWidth;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public Calendar latestQuarter;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Paint tempPaint;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Paint humidityPaint;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Paint exceptionCirclePaint;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TimeZone timeZone;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pf0.f daySdf;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, List<Number>> exceptionListMap;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private Paint leftPaint;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Paint rightPaint;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final List<PointOnYAxis> pointsOnYAxis;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int monthLabelCount;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Map<Integer, View> f41433y = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChart$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TempHumidityBaseChart.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0016\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart$a;", "", "", "size", "", "x", "a", "FILL_COLOR_HIGH_HUMIDITY", "I", "FILL_COLOR_HIGH_TEMP", "FILL_COLOR_LOW_HUMIDITY", "FILL_COLOR_LOW_TEMP", "", "HIGHEST_HUMIDITY", "Ljava/lang/String;", "HIGHEST_TEMPERATURE", "HUMIDITY", "LINE_COLOR_HIGH_HUMIDITY", "LINE_COLOR_HIGH_TEMP", "LINE_COLOR_LOW_HUMIDITY", "LINE_COLOR_LOW_TEMP", "LOWEST_HUMIDITY", "LOWEST_TEMPERATURE", "TEMPERATURE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final int a(int size, float x11) {
            return (int) x11;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChart$b, reason: from toString */
    /* JADX INFO: compiled from: TempHumidityBaseChart.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u000e\u001a\u00020\t\u0012\u0006\u0010\u0010\u001a\u00020\t\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0010\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\n\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart$b;", "", "", "toString", "", "hashCode", "other", "", "equals", "", "a", "F", "b", "()F", "xPx", "c", "yPx", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "()Landroid/graphics/Paint;", "paint", "<init>", "(FFLandroid/graphics/Paint;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final /* data */ class PointOnYAxis {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final float xPx;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final float yPx;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final Paint paint;

        public PointOnYAxis(float f11, float f12, Paint paint) {
            kotlin.jvm.internal.j.h(paint, "paint");
            this.xPx = f11;
            this.yPx = f12;
            this.paint = paint;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Paint getPaint() {
            return this.paint;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getXPx() {
            return this.xPx;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final float getYPx() {
            return this.yPx;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PointOnYAxis)) {
                return false;
            }
            PointOnYAxis pointOnYAxis = (PointOnYAxis) other;
            return Float.compare(this.xPx, pointOnYAxis.xPx) == 0 && Float.compare(this.yPx, pointOnYAxis.yPx) == 0 && kotlin.jvm.internal.j.c(this.paint, pointOnYAxis.paint);
        }

        public int hashCode() {
            return (((Float.hashCode(this.xPx) * 31) + Float.hashCode(this.yPx)) * 31) + this.paint.hashCode();
        }

        public String toString() {
            return "PointOnYAxis(xPx=" + this.xPx + ", yPx=" + this.yPx + ", paint=" + this.paint + ')';
        }
    }

    /* JADX INFO: compiled from: TempHumidityBaseChart.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart$c", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends ValueFormatter {
        c() {
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            int dataSize = TempHumidityBaseChart.this.getDataSize();
            return dataSize != 12 ? dataSize != 96 ? TempHumidityBaseChart.this.i(value) : TempHumidityBaseChart.this.h(value) : TempHumidityBaseChart.this.j(value);
        }
    }

    static {
        A = m.i() ? -16724812 : -13391105;
        B = m.i() ? -16724812 : -10691841;
        H = m.i() ? -2147431244 : -2144097537;
        I = m.i() ? -2147431244 : -2141398273;
    }

    public TempHumidityBaseChart(Context context) {
        super(context);
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.whitePaint = paint;
        float fA = a30.d.a(3, getContext());
        this.highlightCircleInnerRadius = fA;
        this.highlightCircleOuterWidth = fA;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-20454);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fA);
        this.tempPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(m.i() ? -16724812 : -15021057);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(fA);
        this.humidityPaint = paint3;
        Paint paint4 = new Paint();
        paint4.setFlags(1);
        paint4.setColor(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(fA);
        this.exceptionCirclePaint = paint4;
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        this.daySdf = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChart$daySdf$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                return y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH") : new SimpleDateFormat("hh a");
            }
        });
        this.exceptionListMap = new HashMap<>();
        this.leftPaint = paint2;
        this.rightPaint = paint3;
        this.pointsOnYAxis = new ArrayList();
    }

    private final <T extends Number> LineDataSet e(ArrayList<T> dataList, String label) {
        int size = dataList.size();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (size == -1) {
            while (i11 < size) {
                int i12 = i11 + 1;
                arrayList.add(new Entry(i12, dataList.get(i11).floatValue()));
                i11 = i12;
            }
        } else {
            while (i11 < size) {
                arrayList.add(new Entry(i11, dataList.get(i11).floatValue()));
                i11++;
            }
        }
        return new LineDataSet(arrayList, label);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void f(Highlight highlight, Canvas canvas) {
        if (highlight.getXPx() > getContentRect().right || highlight.getXPx() < getContentRect().left) {
            return;
        }
        canvas.drawCircle(highlight.getXPx(), highlight.getYPx(), this.highlightCircleInnerRadius, this.whitePaint);
        List<Number> list = this.exceptionListMap.get(((LineData) getData()).getDataSetLabels()[highlight.getDataSetIndex()]);
        if (list != null) {
            canvas.drawCircle(highlight.getXPx(), highlight.getYPx(), this.highlightCircleInnerRadius * 1.5f, !((list.get(INSTANCE.a(list.size(), highlight.getX())).floatValue() > 0.0f ? 1 : (list.get(INSTANCE.a(list.size(), highlight.getX())).floatValue() == 0.0f ? 0 : -1)) == 0) ? this.exceptionCirclePaint : highlight.getAxis() == YAxis.AxisDependency.LEFT ? this.leftPaint : this.rightPaint);
        }
    }

    private final Integer[] getDayLabelIndexList() {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis + PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
        ArrayList arrayList = new ArrayList();
        int i11 = 95;
        while (true) {
            if (-1 >= i11) {
                break;
            }
            calendar.setTimeInMillis(calendar.getTimeInMillis() - PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS);
            if (calendar.get(11) % 6 == 0 && calendar.get(12) == 0) {
                arrayList.add(Integer.valueOf(i11));
                break;
            }
            i11--;
        }
        int i12 = 0;
        while (i12 < 3) {
            i12++;
            arrayList.add(Integer.valueOf(((Number) arrayList.get(0)).intValue() - (i12 * 24)));
        }
        v.v(arrayList);
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }

    private final Integer[] getSundayIndexList() {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis + 86400000);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 30; -1 < i11; i11--) {
            calendar.setTimeInMillis(calendar.getTimeInMillis() - 86400000);
            if (calendar.get(7) == 1) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        this.monthLabelCount = arrayList.size();
        v.v(arrayList);
        return (Integer[]) arrayList.toArray(new Integer[0]);
    }

    private final int getXAxisLabelCount() {
        int i11 = this.dataSize;
        if (i11 == 12) {
            return 12;
        }
        if (i11 != 96) {
            return this.monthLabelCount;
        }
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String h(float value) {
        Object objClone = getLatestQuarter().clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        calendar.add(12, (((int) value) - 95) * 15);
        String time = getDaySdf().format(calendar.getTime());
        kotlin.jvm.internal.j.g(time, "time");
        if (!t.C(time, "06", false, 2, null)) {
            return time;
        }
        String strSubstring = time.substring(0, 2);
        kotlin.jvm.internal.j.g(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String i(float value) {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis);
        calendar.setTimeInMillis(calendar.getTimeInMillis() + (((long) ((((int) value) - 30) * 24 * 3600)) * 1000));
        return String.valueOf(calendar.get(5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String j(float value) {
        int i11 = (((Calendar.getInstance(this.timeZone).get(2) + 1) + ((int) value)) - 11) % 12;
        if (i11 <= 0) {
            i11 += 12;
        }
        return String.valueOf(i11);
    }

    private final float k(ArrayList<Float> list) {
        float fFloatValue = 1000.0f;
        for (Float num : list) {
            if (Math.abs(num.floatValue() - NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) > 0.001f) {
                kotlin.jvm.internal.j.g(num, "num");
                if (num.floatValue() < fFloatValue) {
                    fFloatValue = num.floatValue();
                }
            }
        }
        return fFloatValue;
    }

    private final int l(ArrayList<Integer> list) {
        int iIntValue = 1000;
        for (Integer num : list) {
            if (num == null || num.intValue() != -1000) {
                kotlin.jvm.internal.j.g(num, "num");
                if (num.intValue() < iIntValue) {
                    iIntValue = num.intValue();
                }
            }
        }
        return iIntValue;
    }

    private final void m() {
        getAxisLeft().setDrawAxisLine(false);
        getAxisLeft().enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
        getXAxis().enableGridDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
    }

    private final void n(LineDataSet lineDataSet, YAxis.AxisDependency axisDependency, int i11, int i12) {
        lineDataSet.setMode(LineDataSet.Mode.HORIZONTAL_BEZIER);
        lineDataSet.setDrawValues(false);
        lineDataSet.setDrawHorizontalHighlightIndicator(false);
        lineDataSet.setDrawFilled(true);
        lineDataSet.setColor(i11);
        lineDataSet.setLineWidth(2.0f);
        lineDataSet.setFillColor(i12);
        lineDataSet.setFillAlpha(128);
        lineDataSet.setHighLightColor(ContextCompat.getColor(getContext(), R.color.common_gray_black_color_transparent_8));
        lineDataSet.setHighlightLineWidth(2.0f);
        lineDataSet.setDrawCircles(false);
        lineDataSet.setAxisDependency(axisDependency);
    }

    private final <T extends Number> void o(ArrayList<T> highestList, ArrayList<T> lowestList, Boolean isCelsius) {
        if (isCelsius == null) {
            kotlin.jvm.internal.j.f(lowestList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            int iL = l(lowestList);
            kotlin.jvm.internal.j.f(highestList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            Integer num = (Integer) Collections.max(highestList);
            YAxis axisLeft = getAxisLeft();
            axisLeft.setAxisMinimum(iL == 0 ? 0.0f : iL % 10 == 0 ? iL - 10.0f : ((float) Math.floor(iL / 10.0f)) * 10);
            axisLeft.setAxisMaximum((num != null && num.intValue() == 100) ? 100.0f : num.intValue() % 10 == 0 ? num.intValue() + 10.0f : ((float) Math.ceil(num.intValue() / 10.0f)) * 10);
        } else if (kotlin.jvm.internal.j.c(isCelsius, Boolean.TRUE)) {
            kotlin.jvm.internal.j.f(lowestList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            float fK = k(lowestList);
            kotlin.jvm.internal.j.f(highestList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            Float f11 = (Float) Collections.max(highestList);
            YAxis axisLeft2 = getAxisLeft();
            float f12 = 10;
            axisLeft2.setAxisMinimum(((int) (fK * f12)) % 100 == 0 ? fK - 10.0f : ((float) Math.floor(fK / 10.0f)) * f12);
            axisLeft2.setAxisMaximum(((int) (f11.floatValue() * f12)) % 100 == 0 ? f11.floatValue() + 10.0f : ((float) Math.ceil(r7 / 10.0f)) * f12);
        } else if (kotlin.jvm.internal.j.c(isCelsius, Boolean.FALSE)) {
            kotlin.jvm.internal.j.f(lowestList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            float fB = rr.a.b(k(lowestList));
            kotlin.jvm.internal.j.f(highestList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            Object objMax = Collections.max(highestList);
            kotlin.jvm.internal.j.g(objMax, "max(highestList as ArrayList<Float>)");
            float fB2 = rr.a.b(((Number) objMax).floatValue());
            YAxis axisLeft3 = getAxisLeft();
            float fA = rr.a.a(fB);
            float fA2 = rr.a.a(fB2);
            float f13 = 10;
            axisLeft3.setAxisMinimum(((int) (fA * f13)) % 100 == 0 ? fA - 10.0f : ((float) Math.floor(fA / 10.0f)) * f13);
            axisLeft3.setAxisMaximum(((int) (fA2 * f13)) % 100 == 0 ? fA2 + 10.0f : ((float) Math.ceil(fA2 / 10.0f)) * f13);
        }
        XAxis xAxis = this.mXAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(this.dataSize - 1.0f);
        xAxis.setLabelCount(getXAxisLabelCount(), true);
    }

    private final <T extends Number> void p(ArrayList<T> dataList, Boolean isCelsius) {
        XAxis xAxis = this.mXAxis;
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setAxisMinimum(0.0f);
        xAxis.setAxisMaximum(this.dataSize - 1.0f);
        xAxis.setLabelCount(getXAxisLabelCount(), true);
        if (isCelsius == null) {
            kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            int iL = l(dataList);
            Integer num = (Integer) Collections.max(dataList);
            YAxis axisLeft = getAxisLeft();
            axisLeft.setAxisMinimum(iL == 0 ? 0.0f : iL % 10 == 0 ? iL - 10.0f : ((float) Math.floor(iL / 10.0f)) * 10);
            axisLeft.setAxisMaximum((num != null && num.intValue() == 100) ? 100.0f : num.intValue() % 10 == 0 ? num.intValue() + 10.0f : ((float) Math.ceil(num.intValue() / 10.0f)) * 10);
        } else if (kotlin.jvm.internal.j.c(isCelsius, Boolean.TRUE)) {
            kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            float fK = k(dataList);
            Float f11 = (Float) Collections.max(dataList);
            YAxis axisLeft2 = getAxisLeft();
            float f12 = 10;
            axisLeft2.setAxisMinimum(((int) (fK * f12)) % 100 == 0 ? fK - 10.0f : ((float) Math.floor(fK / 10.0f)) * f12);
            axisLeft2.setAxisMaximum(((int) (f11.floatValue() * f12)) % 100 == 0 ? f11.floatValue() + 10.0f : ((float) Math.ceil(r8 / 10.0f)) * f12);
        } else if (kotlin.jvm.internal.j.c(isCelsius, Boolean.FALSE)) {
            kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            float fB = rr.a.b(k(dataList));
            Object objMax = Collections.max(dataList);
            kotlin.jvm.internal.j.f(objMax, "null cannot be cast to non-null type kotlin.Float");
            float fB2 = rr.a.b(((Float) objMax).floatValue());
            YAxis axisLeft3 = getAxisLeft();
            float fA = rr.a.a(fB);
            float fA2 = rr.a.a(fB2);
            float f13 = 10;
            axisLeft3.setAxisMinimum(((int) (fA * f13)) % 100 == 0 ? fA - 10.0f : ((float) Math.floor(fA / 10.0f)) * f13);
            axisLeft3.setAxisMaximum(((int) (fA2 * f13)) % 100 == 0 ? fA2 + 10.0f : ((float) Math.ceil(fA2 / 10.0f)) * f13);
        }
        setScaleEnabled(false);
        getXAxis().enableAxisLineDashedLine(a30.d.a(2, getContext()), a30.d.a(2, getContext()), 0.0f);
    }

    private final void q() {
        this.mXAxis.setValueFormatter(new c());
    }

    public final Calendar d() {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis);
        calendar.set(12, (calendar.get(12) / 15) * 15);
        kotlin.jvm.internal.j.g(calendar, "calendar");
        return calendar;
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [com.github.mikephil.charting.data.BaseEntry, com.github.mikephil.charting.data.Entry] */
    public final Float g(ILineDataSet dataSet, float x11) {
        kotlin.jvm.internal.j.h(dataSet, "dataSet");
        List<Number> list = this.exceptionListMap.get(dataSet.getLabel());
        if (list == null) {
            return null;
        }
        int iA = INSTANCE.a(this.dataSize, x11);
        float y11 = dataSet.getEntryForIndex(iA).getY();
        float fFloatValue = list.get(iA).floatValue();
        if (((int) y11) == -1000) {
            return null;
        }
        if (fFloatValue == 0.0f) {
            return null;
        }
        return Float.valueOf(y11 - list.get(iA).floatValue());
    }

    public final int getDataSize() {
        return this.dataSize;
    }

    public final SimpleDateFormat getDaySdf() {
        return (SimpleDateFormat) this.daySdf.getValue();
    }

    public final XAxisRenderer getDefaultRenderer() {
        XAxisRenderer xAxisRenderer = this.defaultRenderer;
        if (xAxisRenderer != null) {
            return xAxisRenderer;
        }
        kotlin.jvm.internal.j.y("defaultRenderer");
        return null;
    }

    public final HashMap<String, List<Number>> getExceptionListMap() {
        return this.exceptionListMap;
    }

    public final float getHighlightCircleInnerRadius() {
        return this.highlightCircleInnerRadius;
    }

    public final float getHighlightCircleOuterWidth() {
        return this.highlightCircleOuterWidth;
    }

    public final Calendar getLatestQuarter() {
        Calendar calendar = this.latestQuarter;
        if (calendar != null) {
            return calendar;
        }
        kotlin.jvm.internal.j.y("latestQuarter");
        return null;
    }

    public final Paint getLeftPaint() {
        return this.leftPaint;
    }

    public final long getLocalTimeInMillis() {
        return this.localTimeInMillis;
    }

    public final int getMonthLabelCount() {
        return this.monthLabelCount;
    }

    public final List<PointOnYAxis> getPointsOnYAxis() {
        return this.pointsOnYAxis;
    }

    public final Paint getRightPaint() {
        return this.rightPaint;
    }

    public final TimeZone getTimeZone() {
        return this.timeZone;
    }

    @Override // com.github.mikephil.charting.charts.LineChart, com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart
    protected void init() {
        super.init();
        setDescription(null);
        this.mLegend = null;
        setHighlighter(new a(this));
        Matrix matrixTouch = this.mViewPortHandler.getMatrixTouch();
        kotlin.jvm.internal.j.g(matrixTouch, "mViewPortHandler.matrixTouch");
        setOnTouchListener((ChartTouchListener) new h(this, matrixTouch, 3.0f));
        XAxisRenderer rendererXAxis = getRendererXAxis();
        kotlin.jvm.internal.j.g(rendererXAxis, "rendererXAxis");
        setDefaultRenderer(rendererXAxis);
        ChartAnimator animator = getAnimator();
        kotlin.jvm.internal.j.g(animator, "animator");
        ViewPortHandler viewPortHandler = getViewPortHandler();
        kotlin.jvm.internal.j.g(viewPortHandler, "viewPortHandler");
        setRenderer(new TempHumidityBaseChartRenderer(this, animator, viewPortHandler));
        getAxisRight().setEnabled(false);
        getAxisLeft().setDrawAxisLine(false);
        getAxisLeft().setLabelCount(3, true);
    }

    @Override // com.github.mikephil.charting.charts.BarLineChartBase, com.github.mikephil.charting.charts.Chart, android.view.View
    protected void onDraw(Canvas canvas) {
        kotlin.jvm.internal.j.h(canvas, "canvas");
        if (getHighlighted() != null) {
            IHighlighter highlighter = getHighlighter();
            kotlin.jvm.internal.j.f(highlighter, "null cannot be cast to non-null type com.tplink.iot.devices.ths.view.chart.THSChartHighlighter");
            a aVar = (a) highlighter;
            if (Math.abs(aVar.a().get(0).getX() - getHighlighted()[0].getX()) < 0.001f) {
                aVar.c();
            } else {
                aVar.b();
            }
        }
        super.onDraw(canvas);
        for (PointOnYAxis pointOnYAxis : this.pointsOnYAxis) {
            canvas.drawPoint(pointOnYAxis.getXPx(), pointOnYAxis.getYPx(), pointOnYAxis.getPaint());
        }
        if (getHighlighted() != null) {
            IHighlighter highlighter2 = getHighlighter();
            kotlin.jvm.internal.j.f(highlighter2, "null cannot be cast to non-null type com.tplink.iot.devices.ths.view.chart.THSChartHighlighter");
            for (Highlight highlight : ((a) highlighter2).a()) {
                kotlin.jvm.internal.j.g(highlight, "highlight");
                f(highlight, canvas);
            }
        }
    }

    public final void setDataSize(int i11) {
        this.dataSize = i11;
    }

    public final void setDefaultRenderer(XAxisRenderer xAxisRenderer) {
        kotlin.jvm.internal.j.h(xAxisRenderer, "<set-?>");
        this.defaultRenderer = xAxisRenderer;
    }

    public final void setLatestQuarter(Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "<set-?>");
        this.latestQuarter = calendar;
    }

    public final void setLeftPaint(Paint paint) {
        kotlin.jvm.internal.j.h(paint, "<set-?>");
        this.leftPaint = paint;
    }

    public final void setLocalTimeInMillis(long j11) {
        this.localTimeInMillis = j11;
    }

    public final void setMonthLabelCount(int i11) {
        this.monthLabelCount = i11;
    }

    public final void setRightPaint(Paint paint) {
        kotlin.jvm.internal.j.h(paint, "<set-?>");
        this.rightPaint = paint;
    }

    public final <T extends Number> void setSingleTempOrHumidityData(ArrayList<T> highestList, ArrayList<T> lowestList, ArrayList<T> highestExceptionList, ArrayList<T> lowestExceptionList, long timeInMillis, TimeZone timeZone, Boolean isCelsius) {
        XAxisRenderer defaultRenderer;
        kotlin.jvm.internal.j.h(highestList, "highestList");
        kotlin.jvm.internal.j.h(lowestList, "lowestList");
        kotlin.jvm.internal.j.h(highestExceptionList, "highestExceptionList");
        kotlin.jvm.internal.j.h(lowestExceptionList, "lowestExceptionList");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.localTimeInMillis = timeInMillis;
        this.dataSize = highestList.size();
        this.timeZone = timeZone;
        getDaySdf().setTimeZone(timeZone);
        Paint paint = isCelsius == null ? this.humidityPaint : this.tempPaint;
        this.leftPaint = paint;
        this.rightPaint = paint;
        if (highestList.size() != 12) {
            b bVar = new b(getViewPortHandler(), getXAxis(), this.mLeftAxisTransformer);
            bVar.b(kotlin.collections.m.L(getSundayIndexList()));
            defaultRenderer = bVar;
        } else {
            defaultRenderer = getDefaultRenderer();
        }
        setXAxisRenderer(defaultRenderer);
        LineDataSet lineDataSetE = e(highestList, isCelsius == null ? "highestHumidity" : "highestTemperature");
        LineDataSet lineDataSetE2 = e(lowestList, isCelsius == null ? "lowestHumidity" : "lowestTemperature");
        HashMap<String, List<Number>> map = this.exceptionListMap;
        String label = lineDataSetE.getLabel();
        kotlin.jvm.internal.j.g(label, "highestSet.label");
        map.put(label, highestExceptionList);
        HashMap<String, List<Number>> map2 = this.exceptionListMap;
        String label2 = lineDataSetE2.getLabel();
        kotlin.jvm.internal.j.g(label2, "lowestSet.label");
        map2.put(label2, lowestExceptionList);
        setData(new LineData(lineDataSetE, lineDataSetE2));
        o(highestList, lowestList, isCelsius);
        YAxis.AxisDependency axisDependency = YAxis.AxisDependency.LEFT;
        n(lineDataSetE, axisDependency, isCelsius == null ? A : -21988, isCelsius == null ? H : -2130728420);
        n(lineDataSetE2, axisDependency, isCelsius == null ? B : -214522, isCelsius == null ? I : -2130920954);
        q();
        setDrawBorders(false);
        setScaleEnabled(false);
        setDoubleTapToZoomEnabled(false);
        highlightValue((Highlight) null, true);
        m();
        notifyDataSetChanged();
        invalidate();
    }

    public final <T extends Number> void setTempOrHumidityData(ArrayList<T> dataList, ArrayList<T> exceptionList, long time, TimeZone timeZone, Boolean isCelsius) {
        kotlin.jvm.internal.j.h(dataList, "dataList");
        kotlin.jvm.internal.j.h(exceptionList, "exceptionList");
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.localTimeInMillis = time;
        this.dataSize = dataList.size();
        this.timeZone = timeZone;
        getDaySdf().setTimeZone(timeZone);
        this.leftPaint = isCelsius == null ? this.humidityPaint : this.tempPaint;
        b bVar = new b(getViewPortHandler(), getXAxis(), this.mLeftAxisTransformer);
        bVar.a(kotlin.collections.m.L(getDayLabelIndexList()));
        setXAxisRenderer(bVar);
        setLatestQuarter(d());
        LineDataSet lineDataSetE = e(dataList, isCelsius == null ? "Humidity" : "Temperature");
        HashMap<String, List<Number>> map = this.exceptionListMap;
        String label = lineDataSetE.getLabel();
        kotlin.jvm.internal.j.g(label, "dataSet.label");
        map.put(label, exceptionList);
        setData(new LineData(lineDataSetE));
        p(dataList, isCelsius);
        q();
        n(lineDataSetE, YAxis.AxisDependency.LEFT, isCelsius == null ? A : -21988, isCelsius == null ? H : -2130728420);
        setDrawBorders(false);
        setScaleEnabled(false);
        setDoubleTapToZoomEnabled(false);
        highlightValue((Highlight) null, true);
        m();
        notifyDataSetChanged();
        invalidate();
    }

    public final void setTimeZone(TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "<set-?>");
        this.timeZone = timeZone;
    }

    public TempHumidityBaseChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.whitePaint = paint;
        float fA = a30.d.a(3, getContext());
        this.highlightCircleInnerRadius = fA;
        this.highlightCircleOuterWidth = fA;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-20454);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fA);
        this.tempPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(m.i() ? -16724812 : -15021057);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(fA);
        this.humidityPaint = paint3;
        Paint paint4 = new Paint();
        paint4.setFlags(1);
        paint4.setColor(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(fA);
        this.exceptionCirclePaint = paint4;
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        this.daySdf = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChart$daySdf$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                return y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH") : new SimpleDateFormat("hh a");
            }
        });
        this.exceptionListMap = new HashMap<>();
        this.leftPaint = paint2;
        this.rightPaint = paint3;
        this.pointsOnYAxis = new ArrayList();
    }

    public TempHumidityBaseChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        this.whitePaint = paint;
        float fA = a30.d.a(3, getContext());
        this.highlightCircleInnerRadius = fA;
        this.highlightCircleOuterWidth = fA;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setColor(-20454);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(fA);
        this.tempPaint = paint2;
        Paint paint3 = new Paint();
        paint3.setFlags(1);
        paint3.setColor(m.i() ? -16724812 : -15021057);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(fA);
        this.humidityPaint = paint3;
        Paint paint4 = new Paint();
        paint4.setFlags(1);
        paint4.setColor(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        paint4.setStyle(Paint.Style.STROKE);
        paint4.setStrokeWidth(fA);
        this.exceptionCirclePaint = paint4;
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        this.daySdf = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBaseChart$daySdf$2
            {
                super(0);
            }

            @Override // yf0.a
            public final SimpleDateFormat invoke() {
                return y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH") : new SimpleDateFormat("hh a");
            }
        });
        this.exceptionListMap = new HashMap<>();
        this.leftPaint = paint2;
        this.rightPaint = paint3;
        this.pointsOnYAxis = new ArrayList();
    }
}
