package com.tplink.iot.kasadevices.kasatrv.view.chart;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.ViewCompat;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.BarLineScatterCandleBubbleData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.interfaces.datasets.IBarLineScatterCandleBubbleDataSet;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpcommonstream.stream.control.common.MotorDirection;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: BaseReportChartView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\b\u0002\u0010Ï\u0001\u001a\u0005\u0018\u00010Î\u0001\u0012\t\b\u0002\u0010Ð\u0001\u001a\u00020\u0012¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002JH\u0010\u000b\u001aB\u0012>\b\u0001\u0012:\u0012\u0016\b\u0001\u0012\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t \n*\u001c\u0012\u0016\b\u0001\u0012\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t\u0018\u00010\b0\b0\u0007H\u0002J?\u0010\u0013\u001a\u00020\u0012\"\u000e\b\u0000\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\f2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0006\u0010\u0011\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000e\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0002J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0012\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016J\u0010\u0010 \u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0004J \u0010!\u001a\u00020\u00122\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u001e0\u000ej\b\u0012\u0004\u0012\u00020\u001e`\u000fH\u0004J \u0010\"\u001a\u00020\u00122\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000ej\b\u0012\u0004\u0012\u00020\u0012`\u000fH\u0004J(\u0010)\u001a\u00020(2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001bH\u0004J\u001a\u0010-\u001a\u00020#2\u0006\u0010*\u001a\u00020\u00122\b\u0010,\u001a\u0004\u0018\u00010+H\u0004J\u0010\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0012H\u0004J\u0014\u00102\u001a\u00020\u00022\n\u00101\u001a\u0006\u0012\u0002\b\u000300H\u0004R\"\u0010:\u001a\u0002038\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010I\u001a\u00020C8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0018\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010P\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b2\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010S\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b/\u0010K\u001a\u0004\bQ\u0010M\"\u0004\bR\u0010OR\"\u0010Z\u001a\u00020T8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b)\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010]\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b-\u0010K\u001a\u0004\b[\u0010M\"\u0004\b\\\u0010OR\"\u0010`\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\"\u0010K\u001a\u0004\b^\u0010M\"\u0004\b_\u0010OR\"\u0010c\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b\u0006\u0010K\u001a\u0004\ba\u0010M\"\u0004\bb\u0010OR\u0016\u0010f\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010eR\"\u0010j\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bg\u0010K\u001a\u0004\bh\u0010M\"\u0004\bi\u0010OR\"\u0010r\u001a\u00020k8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010v\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bs\u0010K\u001a\u0004\bt\u0010M\"\u0004\bu\u0010OR\"\u0010z\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\bw\u0010K\u001a\u0004\bx\u0010M\"\u0004\by\u0010OR\"\u0010~\u001a\u00020J8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b{\u0010K\u001a\u0004\b|\u0010M\"\u0004\b}\u0010OR)\u0010\u0086\u0001\u001a\u00020\u007f8\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u008e\u0001\u001a\u00030\u0087\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R(\u0010\u0016\u001a\u00020\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u009c\u0001\u001a\u00030\u0095\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010 \u0001\u001a\u00030\u0095\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b\u009d\u0001\u0010\u0097\u0001\u001a\u0006\b\u009e\u0001\u0010\u0099\u0001\"\u0006\b\u009f\u0001\u0010\u009b\u0001R*\u0010¤\u0001\u001a\u00030\u0095\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b¡\u0001\u0010\u0097\u0001\u001a\u0006\b¢\u0001\u0010\u0099\u0001\"\u0006\b£\u0001\u0010\u009b\u0001R*\u0010¨\u0001\u001a\u00030\u0095\u00018\u0004@\u0004X\u0084.¢\u0006\u0018\n\u0006\b¥\u0001\u0010\u0097\u0001\u001a\u0006\b¦\u0001\u0010\u0099\u0001\"\u0006\b§\u0001\u0010\u009b\u0001R)\u0010¯\u0001\u001a\u00020\u001b8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R)\u0010º\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R)\u0010¾\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b»\u0001\u0010µ\u0001\u001a\u0006\b¼\u0001\u0010·\u0001\"\u0006\b½\u0001\u0010¹\u0001R)\u0010Â\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¿\u0001\u0010µ\u0001\u001a\u0006\bÀ\u0001\u0010·\u0001\"\u0006\bÁ\u0001\u0010¹\u0001R)\u0010Æ\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010µ\u0001\u001a\u0006\bÄ\u0001\u0010·\u0001\"\u0006\bÅ\u0001\u0010¹\u0001R+\u0010Í\u0001\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010È\u0001\u001a\u0006\bÉ\u0001\u0010Ê\u0001\"\u0006\bË\u0001\u0010Ì\u0001¨\u0006Ó\u0001"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/chart/BaseReportChartView;", "Landroid/widget/RelativeLayout;", "Lpf0/j;", "m", "Landroid/content/Context;", "context", "k", "Lcom/github/mikephil/charting/charts/BarLineChartBase;", "Lcom/github/mikephil/charting/data/BarLineScatterCandleBubbleData;", "Lcom/github/mikephil/charting/interfaces/datasets/IBarLineScatterCandleBubbleDataSet;", "kotlin.jvm.PlatformType", "getChart", "", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "list", "invalidValue", "", "j", "(Ljava/util/ArrayList;Ljava/lang/Comparable;)I", "Ljava/util/TimeZone;", "timeZone", "o", "c", "Landroid/view/MotionEvent;", "ev", "", "dispatchTouchEvent", "onInterceptTouchEvent", "", "drawX", "n", "h", "i", "", "minStr", "maxStr", "isMinRed", "isMaxRed", "Landroid/text/SpannableString;", "f", "size", "Lcom/github/mikephil/charting/data/Entry;", "entry", "g", "dataSize", "e", "", "dataList", "d", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;", "a", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;", "getLineChart", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;", "setLineChart", "(Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityLineChart;)V", "lineChart", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;", "b", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;", "getBarChart", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;", "setBarChart", "(Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempHumidityBarChart;)V", "barChart", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;", "getNormalBarChart", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;", "setNormalBarChart", "(Lcom/tplink/iot/kasadevices/kasatrv/view/chart/HeatingTimeBarChart;)V", "normalBarChart", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "getTvDataType", "()Landroid/widget/TextView;", "setTvDataType", "(Landroid/widget/TextView;)V", "tvDataType", "getTvRange", "setTvRange", "tvRange", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "getLlInfo", "()Landroid/widget/LinearLayout;", "setLlInfo", "(Landroid/widget/LinearLayout;)V", "llInfo", "getTvPeriod", "setTvPeriod", "tvPeriod", "getTvMarkerData", "setTvMarkerData", "tvMarkerData", "getTvMarkerTime", "setTvMarkerTime", "tvMarkerTime", "Landroid/widget/FrameLayout;", "Landroid/widget/FrameLayout;", "noDataView", "p", "getTvNoData", "setTvNoData", "tvNoData", "Landroidx/cardview/widget/CardView;", "q", "Landroidx/cardview/widget/CardView;", "getCvMarkerView", "()Landroidx/cardview/widget/CardView;", "setCvMarkerView", "(Landroidx/cardview/widget/CardView;)V", "cvMarkerView", "r", "getTvMakerDataNoIcon", "setTvMakerDataNoIcon", "tvMakerDataNoIcon", "s", "getTvMarkerData2", "setTvMarkerData2", "tvMarkerData2", "v", "getTvMarkerEvent", "setTvMarkerEvent", "tvMarkerEvent", "Landroid/widget/ImageView;", "w", "Landroid/widget/ImageView;", "getIvQuestionIcon", "()Landroid/widget/ImageView;", "setIvQuestionIcon", "(Landroid/widget/ImageView;)V", "ivQuestionIcon", "", "x", "J", "getLocalTimeInMillis", "()J", "setLocalTimeInMillis", "(J)V", "localTimeInMillis", "y", "Ljava/util/TimeZone;", AbstractSmartDevice.getTimeZone, "()Ljava/util/TimeZone;", AbstractSmartDevice.setTimeZone, "(Ljava/util/TimeZone;)V", "Ljava/text/SimpleDateFormat;", "z", "Ljava/text/SimpleDateFormat;", "getDaySdf", "()Ljava/text/SimpleDateFormat;", "setDaySdf", "(Ljava/text/SimpleDateFormat;)V", "daySdf", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getDayPeriodSdf", "setDayPeriodSdf", "dayPeriodSdf", "B", "getMonthSdf", "setMonthSdf", "monthSdf", "H", "getRealMonthSdf", "setRealMonthSdf", "realMonthSdf", "I", "Z", "getNoData", "()Z", "setNoData", "(Z)V", "noData", "Landroid/text/style/ForegroundColorSpan;", "L", "Landroid/text/style/ForegroundColorSpan;", "redSpan", "M", "F", "getPrevX", "()F", "setPrevX", "(F)V", "prevX", "P", "getPrevY", "setPrevY", "prevY", "Q", "getDx", "setDx", "dx", ExifInterface.LONGITUDE_WEST, "getDy", "setDy", "dy", "p0", "Ljava/lang/Boolean;", "getHasHorizontalMove", "()Ljava/lang/Boolean;", "setHasHorizontalMove", "(Ljava/lang/Boolean;)V", "hasHorizontalMove", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class BaseReportChartView extends RelativeLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    protected SimpleDateFormat dayPeriodSdf;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    protected SimpleDateFormat monthSdf;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    protected SimpleDateFormat realMonthSdf;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean noData;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ForegroundColorSpan redSpan;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private float prevX;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private float prevY;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private float dx;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private float dy;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    protected TempHumidityLineChart lineChart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    protected TempHumidityBarChart barChart;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public Map<Integer, View> f43674b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    protected HeatingTimeBarChart normalBarChart;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    protected TextView tvDataType;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    protected TextView tvRange;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    protected LinearLayout llInfo;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    protected TextView tvPeriod;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    protected TextView tvMarkerData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    protected TextView tvMarkerTime;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private FrameLayout noDataView;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    protected TextView tvNoData;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private Boolean hasHorizontalMove;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    protected CardView cvMarkerView;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    protected TextView tvMakerDataNoIcon;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    protected TextView tvMarkerData2;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    protected TextView tvMarkerEvent;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    protected ImageView ivQuestionIcon;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private long localTimeInMillis;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private TimeZone timeZone;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    protected SimpleDateFormat daySdf;

    /* JADX INFO: compiled from: View.kt */
    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JP\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0016¨\u0006\u000f¸\u0006\u0010"}, d2 = {"androidx/core/view/ViewKt$doOnNextLayout$1", "Landroid/view/View$OnLayoutChangeListener;", "Landroid/view/View;", "view", "", MotorDirection.LEFT, "top", MotorDirection.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "Lpf0/j;", "onLayoutChange", "core-ktx_release", "androidx/core/view/ViewKt$doOnLayout$$inlined$doOnNextLayout$1"}, k = 1, mv = {1, 7, 1})
    public static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f43694b;

        public a(float f11) {
            this.f43694b = f11;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            j.h(view, "view");
            view.removeOnLayoutChangeListener(this);
            BaseReportChartView.this.getCvMarkerView().setTranslationX(Math.min(Math.max(this.f43694b - (BaseReportChartView.this.getCvMarkerView().getWidth() / 2.0f), BaseReportChartView.this.getCvMarkerView().getLeft()), BaseReportChartView.this.getChart().getViewPortHandler().getContentRect().right - BaseReportChartView.this.getCvMarkerView().getWidth()));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseReportChartView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BarLineChartBase<? extends BarLineScatterCandleBubbleData<? extends IBarLineScatterCandleBubbleDataSet<?>>> getChart() {
        return getLineChart().getVisibility() == 0 ? getLineChart() : getBarChart().getVisibility() == 0 ? getBarChart() : getNormalBarChart();
    }

    private final <T extends Comparable<? super T>> int j(ArrayList<T> list, T invalidValue) {
        Object obj;
        Iterable iterableT0 = CollectionsKt___CollectionsKt.t0(list);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterableT0) {
            if (!j.c(((IndexedValue) obj2).b(), invalidValue)) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Comparable comparable = (Comparable) ((IndexedValue) next).b();
                do {
                    Object next2 = it.next();
                    Comparable comparable2 = (Comparable) ((IndexedValue) next2).b();
                    if (comparable.compareTo(comparable2) > 0) {
                        next = next2;
                        comparable = comparable2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        if (indexedValue != null) {
            return indexedValue.getIndex();
        }
        return 0;
    }

    private final void k(Context context) {
        LayoutInflater.from(context).inflate(R.layout.layout_temp_humidity_chart_v2, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.tv_data_type);
        j.g(viewFindViewById, "findViewById(R.id.tv_data_type)");
        setTvDataType((TextView) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.ll_info);
        j.g(viewFindViewById2, "findViewById(R.id.ll_info)");
        setLlInfo((LinearLayout) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.tv_range);
        j.g(viewFindViewById3, "findViewById(R.id.tv_range)");
        setTvRange((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.tv_period);
        j.g(viewFindViewById4, "findViewById(R.id.tv_period)");
        setTvPeriod((TextView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.pem_marker_view);
        j.g(viewFindViewById5, "findViewById(R.id.pem_marker_view)");
        setCvMarkerView((CardView) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.tv_data);
        j.g(viewFindViewById6, "findViewById(R.id.tv_data)");
        setTvMarkerData((TextView) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.tv_time);
        j.g(viewFindViewById7, "findViewById(R.id.tv_time)");
        setTvMarkerTime((TextView) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.tv_data_no_icon);
        j.g(viewFindViewById8, "findViewById(R.id.tv_data_no_icon)");
        setTvMakerDataNoIcon((TextView) viewFindViewById8);
        View viewFindViewById9 = findViewById(R.id.tv_data_2);
        j.g(viewFindViewById9, "findViewById(R.id.tv_data_2)");
        setTvMarkerData2((TextView) viewFindViewById9);
        View viewFindViewById10 = findViewById(R.id.tv_data_event);
        j.g(viewFindViewById10, "findViewById(R.id.tv_data_event)");
        setTvMarkerEvent((TextView) viewFindViewById10);
        View viewFindViewById11 = findViewById(R.id.line_chart);
        j.g(viewFindViewById11, "findViewById(R.id.line_chart)");
        setLineChart((TempHumidityLineChart) viewFindViewById11);
        View viewFindViewById12 = findViewById(R.id.bar_chart);
        j.g(viewFindViewById12, "findViewById(R.id.bar_chart)");
        setBarChart((TempHumidityBarChart) viewFindViewById12);
        View viewFindViewById13 = findViewById(R.id.normal_bar_chart);
        j.g(viewFindViewById13, "findViewById(R.id.normal_bar_chart)");
        setNormalBarChart((HeatingTimeBarChart) viewFindViewById13);
        View viewFindViewById14 = findViewById(R.id.no_data_view);
        j.g(viewFindViewById14, "findViewById(R.id.no_data_view)");
        this.noDataView = (FrameLayout) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.tv_no_data);
        j.g(viewFindViewById15, "findViewById(R.id.tv_no_data)");
        setTvNoData((TextView) viewFindViewById15);
        View viewFindViewById16 = findViewById(R.id.iv_question);
        j.g(viewFindViewById16, "findViewById(R.id.iv_question)");
        setIvQuestionIcon((ImageView) viewFindViewById16);
        setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.chart.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseReportChartView.l(this.f43765a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(BaseReportChartView this$0, View view) {
        j.h(this$0, "this$0");
        this$0.getLineChart().highlightValue((Highlight) null, true);
        this$0.getBarChart().highlightValue((Highlight) null, true);
        this$0.getNormalBarChart().highlightValue((Highlight) null, true);
    }

    private final void m() {
        Locale locale = Locale.getDefault();
        setDaySdf(y.u(getContext()) ? new SimpleDateFormat("H:mm", locale) : new SimpleDateFormat("h:mm a", locale));
        setDayPeriodSdf(new SimpleDateFormat("MMM dd", locale));
        setMonthSdf(new SimpleDateFormat("MMM dd, yyyy", locale));
        setRealMonthSdf(new SimpleDateFormat("MMM, yyyy", locale));
    }

    public final void c() {
        getChart().highlightValue((Highlight) null, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void d(java.util.List<?> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "dataList"
            kotlin.jvm.internal.j.h(r6, r0)
            boolean r0 = r6.isEmpty()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto Lf
        Ld:
            r6 = r2
            goto L41
        Lf:
            java.lang.Object r0 = kotlin.collections.p.N(r6)
            boolean r3 = r0 instanceof java.lang.Integer
            r4 = -998637568(0xffffffffc47a0000, float:-1000.0)
            if (r3 == 0) goto L29
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Comparable r6 = kotlin.collections.p.X(r6)
            java.lang.Integer r6 = (java.lang.Integer) r6
            if (r6 == 0) goto L3a
            int r6 = r6.intValue()
            float r6 = (float) r6
            goto L3b
        L29:
            boolean r0 = r0 instanceof java.lang.Float
            if (r0 == 0) goto L3a
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Float r6 = kotlin.collections.p.Y(r6)
            if (r6 == 0) goto L3a
            float r6 = r6.floatValue()
            goto L3b
        L3a:
            r6 = r4
        L3b:
            int r6 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r6 != 0) goto L40
            goto Ld
        L40:
            r6 = r1
        L41:
            r5.noData = r6
            android.widget.FrameLayout r6 = r5.noDataView
            if (r6 != 0) goto L4d
            java.lang.String r6 = "noDataView"
            kotlin.jvm.internal.j.y(r6)
            r6 = 0
        L4d:
            boolean r0 = r5.noData
            if (r0 == 0) goto L53
            r0 = r1
            goto L55
        L53:
            r0 = 8
        L55:
            r6.setVisibility(r0)
            android.widget.LinearLayout r6 = r5.getLlInfo()
            boolean r0 = r5.noData
            if (r0 == 0) goto L61
            r1 = 4
        L61:
            r6.setVisibility(r1)
            com.github.mikephil.charting.charts.BarLineChartBase r6 = r5.getChart()
            boolean r0 = r5.noData
            r0 = r0 ^ r2
            r6.setTouchEnabled(r0)
            com.github.mikephil.charting.charts.BarLineChartBase r6 = r5.getChart()
            com.github.mikephil.charting.components.YAxis r6 = r6.getAxisLeft()
            boolean r0 = r5.noData
            r0 = r0 ^ r2
            r6.setDrawLabels(r0)
            android.widget.ImageView r6 = r5.getIvQuestionIcon()
            boolean r0 = r5.noData
            if (r0 == 0) goto L88
            r0 = 2131233402(0x7f080a7a, float:1.808294E38)
            goto L8b
        L88:
            r0 = 2131233401(0x7f080a79, float:1.8082938E38)
        L8b:
            r6.setImageResource(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.chart.BaseReportChartView.d(java.util.List):void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        j.h(ev2, "ev");
        if (this.noData) {
            return super.dispatchTouchEvent(ev2);
        }
        if (getChart().getContentRect().contains(ev2.getX() - r0.getLeft(), ev2.getY() - r0.getTop())) {
            int action = ev2.getAction();
            if (action == 0) {
                this.prevX = ev2.getX();
                this.prevY = ev2.getY();
                getParent().requestDisallowInterceptTouchEvent(true);
                this.hasHorizontalMove = null;
            } else if (action == 2) {
                this.dx = Math.abs(ev2.getX() - this.prevX);
                this.dy = Math.abs(ev2.getY() - this.prevY);
                this.prevY = ev2.getY();
                this.prevX = ev2.getX();
                if (this.hasHorizontalMove != null) {
                    ViewParent parent = getParent();
                    Boolean bool = this.hasHorizontalMove;
                    j.e(bool);
                    parent.requestDisallowInterceptTouchEvent(bool.booleanValue());
                } else if (this.dx < this.dy * 2) {
                    this.hasHorizontalMove = Boolean.FALSE;
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else {
                    this.hasHorizontalMove = Boolean.TRUE;
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    protected final String e(int dataSize) {
        if (dataSize != 12) {
            if (dataSize != 31) {
                if (dataSize != 96) {
                    return "";
                }
                String string = getContext().getString(R.string.past_hours24);
                j.g(string, "context.getString(R.string.past_hours24)");
                return string;
            }
            Calendar calendar = Calendar.getInstance(this.timeZone);
            calendar.setTimeInMillis(this.localTimeInMillis);
            String str = getMonthSdf().format(calendar.getTime());
            calendar.setTimeInMillis(calendar.getTimeInMillis() - 2592000000L);
            return getMonthSdf().format(calendar.getTime()) + " - " + str;
        }
        Calendar calendar2 = Calendar.getInstance(this.timeZone);
        calendar2.setTimeInMillis(this.localTimeInMillis);
        StringBuilder sb2 = new StringBuilder();
        String displayName = calendar2.getDisplayName(2, 2, Locale.getDefault());
        if (displayName == null) {
            displayName = "";
        }
        sb2.append(displayName);
        sb2.append(' ');
        sb2.append(calendar2.get(1));
        String string2 = sb2.toString();
        calendar2.add(2, -11);
        StringBuilder sb3 = new StringBuilder();
        String displayName2 = calendar2.getDisplayName(2, 2, Locale.getDefault());
        sb3.append(displayName2 != null ? displayName2 : "");
        sb3.append(' ');
        sb3.append(calendar2.get(1));
        return sb3.toString() + " - " + string2;
    }

    protected final SpannableString f(String minStr, String maxStr, boolean isMinRed, boolean isMaxRed) {
        j.h(minStr, "minStr");
        j.h(maxStr, "maxStr");
        SpannableString spannableString = new SpannableString(minStr + " - " + maxStr);
        if (isMinRed && isMaxRed) {
            spannableString.setSpan(this.redSpan, 0, spannableString.length(), 17);
        } else if (isMinRed) {
            spannableString.setSpan(this.redSpan, 0, minStr.length(), 17);
        } else if (isMaxRed) {
            spannableString.setSpan(this.redSpan, minStr.length() + 3, spannableString.length(), 17);
        }
        return spannableString;
    }

    protected final String g(int size, Entry entry) {
        if (entry == null) {
            return "-";
        }
        if (size != 12) {
            String str = getMonthSdf().format(Long.valueOf(this.localTimeInMillis + (((long) ((((int) entry.getX()) + (size % 2 == 0 ? 0 : 1)) - size)) * 24 * ((long) 3600) * ((long) 1000))));
            j.g(str, "monthSdf.format(localTim…ize) * 24L * 3600 * 1000)");
            return str;
        }
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTimeInMillis);
        calendar.add(2, ((int) entry.getX()) - 11);
        String str2 = getRealMonthSdf().format(calendar.getTime());
        j.g(str2, "realMonthSdf.format(calendar.time)");
        return str2;
    }

    protected final TempHumidityBarChart getBarChart() {
        TempHumidityBarChart tempHumidityBarChart = this.barChart;
        if (tempHumidityBarChart != null) {
            return tempHumidityBarChart;
        }
        j.y("barChart");
        return null;
    }

    protected final CardView getCvMarkerView() {
        CardView cardView = this.cvMarkerView;
        if (cardView != null) {
            return cardView;
        }
        j.y("cvMarkerView");
        return null;
    }

    protected final SimpleDateFormat getDayPeriodSdf() {
        SimpleDateFormat simpleDateFormat = this.dayPeriodSdf;
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        j.y("dayPeriodSdf");
        return null;
    }

    protected final SimpleDateFormat getDaySdf() {
        SimpleDateFormat simpleDateFormat = this.daySdf;
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        j.y("daySdf");
        return null;
    }

    public final float getDx() {
        return this.dx;
    }

    public final float getDy() {
        return this.dy;
    }

    public final Boolean getHasHorizontalMove() {
        return this.hasHorizontalMove;
    }

    protected final ImageView getIvQuestionIcon() {
        ImageView imageView = this.ivQuestionIcon;
        if (imageView != null) {
            return imageView;
        }
        j.y("ivQuestionIcon");
        return null;
    }

    protected final TempHumidityLineChart getLineChart() {
        TempHumidityLineChart tempHumidityLineChart = this.lineChart;
        if (tempHumidityLineChart != null) {
            return tempHumidityLineChart;
        }
        j.y("lineChart");
        return null;
    }

    protected final LinearLayout getLlInfo() {
        LinearLayout linearLayout = this.llInfo;
        if (linearLayout != null) {
            return linearLayout;
        }
        j.y("llInfo");
        return null;
    }

    protected final long getLocalTimeInMillis() {
        return this.localTimeInMillis;
    }

    protected final SimpleDateFormat getMonthSdf() {
        SimpleDateFormat simpleDateFormat = this.monthSdf;
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        j.y("monthSdf");
        return null;
    }

    protected final boolean getNoData() {
        return this.noData;
    }

    protected final HeatingTimeBarChart getNormalBarChart() {
        HeatingTimeBarChart heatingTimeBarChart = this.normalBarChart;
        if (heatingTimeBarChart != null) {
            return heatingTimeBarChart;
        }
        j.y("normalBarChart");
        return null;
    }

    public final float getPrevX() {
        return this.prevX;
    }

    public final float getPrevY() {
        return this.prevY;
    }

    protected final SimpleDateFormat getRealMonthSdf() {
        SimpleDateFormat simpleDateFormat = this.realMonthSdf;
        if (simpleDateFormat != null) {
            return simpleDateFormat;
        }
        j.y("realMonthSdf");
        return null;
    }

    protected final TimeZone getTimeZone() {
        return this.timeZone;
    }

    protected final TextView getTvDataType() {
        TextView textView = this.tvDataType;
        if (textView != null) {
            return textView;
        }
        j.y("tvDataType");
        return null;
    }

    protected final TextView getTvMakerDataNoIcon() {
        TextView textView = this.tvMakerDataNoIcon;
        if (textView != null) {
            return textView;
        }
        j.y("tvMakerDataNoIcon");
        return null;
    }

    protected final TextView getTvMarkerData() {
        TextView textView = this.tvMarkerData;
        if (textView != null) {
            return textView;
        }
        j.y("tvMarkerData");
        return null;
    }

    protected final TextView getTvMarkerData2() {
        TextView textView = this.tvMarkerData2;
        if (textView != null) {
            return textView;
        }
        j.y("tvMarkerData2");
        return null;
    }

    protected final TextView getTvMarkerEvent() {
        TextView textView = this.tvMarkerEvent;
        if (textView != null) {
            return textView;
        }
        j.y("tvMarkerEvent");
        return null;
    }

    protected final TextView getTvMarkerTime() {
        TextView textView = this.tvMarkerTime;
        if (textView != null) {
            return textView;
        }
        j.y("tvMarkerTime");
        return null;
    }

    protected final TextView getTvNoData() {
        TextView textView = this.tvNoData;
        if (textView != null) {
            return textView;
        }
        j.y("tvNoData");
        return null;
    }

    protected final TextView getTvPeriod() {
        TextView textView = this.tvPeriod;
        if (textView != null) {
            return textView;
        }
        j.y("tvPeriod");
        return null;
    }

    protected final TextView getTvRange() {
        TextView textView = this.tvRange;
        if (textView != null) {
            return textView;
        }
        j.y("tvRange");
        return null;
    }

    protected final int h(ArrayList<Float> list) {
        j.h(list, "list");
        return j(list, Float.valueOf(-1000.0f));
    }

    protected final int i(ArrayList<Integer> list) {
        j.h(list, "list");
        return j(list, Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED));
    }

    protected final void n(float f11) {
        CardView cvMarkerView = getCvMarkerView();
        if (!ViewCompat.isLaidOut(cvMarkerView) || cvMarkerView.isLayoutRequested()) {
            cvMarkerView.addOnLayoutChangeListener(new a(f11));
            return;
        }
        getCvMarkerView().setTranslationX(Math.min(Math.max(f11 - (getCvMarkerView().getWidth() / 2.0f), getCvMarkerView().getLeft()), getChart().getViewPortHandler().getContentRect().right - getCvMarkerView().getWidth()));
    }

    public final void o(TimeZone timeZone) {
        j.h(timeZone, "timeZone");
        this.timeZone = timeZone;
        getDaySdf().setTimeZone(timeZone);
        getDayPeriodSdf().setTimeZone(timeZone);
        getMonthSdf().setTimeZone(timeZone);
        getRealMonthSdf().setTimeZone(timeZone);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (j.c(this.hasHorizontalMove, Boolean.FALSE)) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    protected final void setBarChart(TempHumidityBarChart tempHumidityBarChart) {
        j.h(tempHumidityBarChart, "<set-?>");
        this.barChart = tempHumidityBarChart;
    }

    protected final void setCvMarkerView(CardView cardView) {
        j.h(cardView, "<set-?>");
        this.cvMarkerView = cardView;
    }

    protected final void setDayPeriodSdf(SimpleDateFormat simpleDateFormat) {
        j.h(simpleDateFormat, "<set-?>");
        this.dayPeriodSdf = simpleDateFormat;
    }

    protected final void setDaySdf(SimpleDateFormat simpleDateFormat) {
        j.h(simpleDateFormat, "<set-?>");
        this.daySdf = simpleDateFormat;
    }

    public final void setDx(float f11) {
        this.dx = f11;
    }

    public final void setDy(float f11) {
        this.dy = f11;
    }

    public final void setHasHorizontalMove(Boolean bool) {
        this.hasHorizontalMove = bool;
    }

    protected final void setIvQuestionIcon(ImageView imageView) {
        j.h(imageView, "<set-?>");
        this.ivQuestionIcon = imageView;
    }

    protected final void setLineChart(TempHumidityLineChart tempHumidityLineChart) {
        j.h(tempHumidityLineChart, "<set-?>");
        this.lineChart = tempHumidityLineChart;
    }

    protected final void setLlInfo(LinearLayout linearLayout) {
        j.h(linearLayout, "<set-?>");
        this.llInfo = linearLayout;
    }

    protected final void setLocalTimeInMillis(long j11) {
        this.localTimeInMillis = j11;
    }

    protected final void setMonthSdf(SimpleDateFormat simpleDateFormat) {
        j.h(simpleDateFormat, "<set-?>");
        this.monthSdf = simpleDateFormat;
    }

    protected final void setNoData(boolean z11) {
        this.noData = z11;
    }

    protected final void setNormalBarChart(HeatingTimeBarChart heatingTimeBarChart) {
        j.h(heatingTimeBarChart, "<set-?>");
        this.normalBarChart = heatingTimeBarChart;
    }

    public final void setPrevX(float f11) {
        this.prevX = f11;
    }

    public final void setPrevY(float f11) {
        this.prevY = f11;
    }

    protected final void setRealMonthSdf(SimpleDateFormat simpleDateFormat) {
        j.h(simpleDateFormat, "<set-?>");
        this.realMonthSdf = simpleDateFormat;
    }

    protected final void setTimeZone(TimeZone timeZone) {
        j.h(timeZone, "<set-?>");
        this.timeZone = timeZone;
    }

    protected final void setTvDataType(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvDataType = textView;
    }

    protected final void setTvMakerDataNoIcon(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvMakerDataNoIcon = textView;
    }

    protected final void setTvMarkerData(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvMarkerData = textView;
    }

    protected final void setTvMarkerData2(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvMarkerData2 = textView;
    }

    protected final void setTvMarkerEvent(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvMarkerEvent = textView;
    }

    protected final void setTvMarkerTime(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvMarkerTime = textView;
    }

    protected final void setTvNoData(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvNoData = textView;
    }

    protected final void setTvPeriod(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvPeriod = textView;
    }

    protected final void setTvRange(TextView textView) {
        j.h(textView, "<set-?>");
        this.tvRange = textView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseReportChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseReportChartView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f43674b1 = new LinkedHashMap();
        TimeZone timeZone = TimeZone.getDefault();
        j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        this.redSpan = !isInEditMode() ? new ForegroundColorSpan(q.a(R.color.common_iot_red)) : null;
        k(context);
        m();
    }

    public /* synthetic */ BaseReportChartView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
