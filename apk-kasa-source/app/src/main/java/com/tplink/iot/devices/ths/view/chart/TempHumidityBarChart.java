package com.tplink.iot.devices.ths.view.chart;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: TempHumidityBarChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\b\u0002\u0010×\u0001\u001a\u0005\u0018\u00010Ö\u0001\u0012\t\b\u0002\u0010Ø\u0001\u001a\u00020\u001b¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002Jy\u0010\u0012\u001a\u00020\u00112\u0016\u0010\u000b\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0016\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0016\u0010\u000e\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J(\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000fH\u0002J \u0010\u001c\u001a\u00020\u001b2\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\nH\u0002J\u0018\u0010 \u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002J\u000e\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0014J\u0081\u0001\u0010'\u001a\u00020\u00042\u0016\u0010#\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0016\u0010$\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0016\u0010%\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n2\u0006\u0010\u001f\u001a\u00020\u001e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b'\u0010(J\u000e\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)Jc\u00101\u001a\u00020\u0011\"\b\b\u0000\u0010-*\u00020,2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000.2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000.2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000.2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000.2\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b1\u00102J\u0018\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u00020\u001b2\b\u00100\u001a\u0004\u0018\u00010/J\u000e\u0010*\u001a\u00020\u000f2\u0006\u00105\u001a\u00020\u001bJ\u0018\u00108\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u000f2\b\b\u0002\u00107\u001a\u00020\u000fJ\u0010\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u000209H\u0016J\u0012\u0010<\u001a\u00020\u000f2\b\u0010:\u001a\u0004\u0018\u000109H\u0016J\u000e\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020=J\u000e\u0010B\u001a\u00020\u00042\u0006\u0010A\u001a\u00020@R\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010V\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bS\u0010M\u001a\u0004\bT\u0010O\"\u0004\bU\u0010QR\"\u0010]\u001a\u00020W8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010`\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010M\u001a\u0004\b^\u0010O\"\u0004\b_\u0010QR\"\u0010c\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010M\u001a\u0004\ba\u0010O\"\u0004\bb\u0010QR\"\u0010f\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b4\u0010M\u001a\u0004\bd\u0010O\"\u0004\be\u0010QR\"\u0010i\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b1\u0010M\u001a\u0004\bg\u0010O\"\u0004\bh\u0010QR\"\u0010q\u001a\u00020j8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bk\u0010l\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR\"\u0010t\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\b\u0010M\u001a\u0004\br\u0010O\"\u0004\bs\u0010QR\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\b\u0010\u0010w\"\u0004\bx\u0010yR\"\u0010z\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010v\u001a\u0004\bz\u0010w\"\u0004\b{\u0010yR(\u0010\u0080\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n8\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR*\u0010\u0083\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00060\tj\b\u0012\u0004\u0012\u00020\u0006`\n8\u0006¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010}\u001a\u0005\b\u0082\u0001\u0010\u007fR*\u0010\u0086\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\tj\b\u0012\u0004\u0012\u00020\u001b`\n8\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010}\u001a\u0005\b\u0085\u0001\u0010\u007fR*\u0010\u0089\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\tj\b\u0012\u0004\u0012\u00020\u001b`\n8\u0006¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010}\u001a\u0005\b\u0088\u0001\u0010\u007fR\u0017\u0010A\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b5\u0010\u008a\u0001R)\u0010\u0091\u0001\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001\"\u0006\b\u008f\u0001\u0010\u0090\u0001R*\u0010\u0099\u0001\u001a\u00030\u0092\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R*\u0010¡\u0001\u001a\u00030\u009a\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R)\u0010¨\u0001\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R\u001d\u0010«\u0001\u001a\u00030\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b©\u0001\u0010\u009c\u0001\u001a\u0006\bª\u0001\u0010\u009e\u0001R\u001d\u0010\u00ad\u0001\u001a\u00030\u009a\u00018\u0006¢\u0006\u0010\n\u0006\b£\u0001\u0010\u009c\u0001\u001a\u0006\b¬\u0001\u0010\u009e\u0001R\u001d\u0010³\u0001\u001a\u00030®\u00018\u0006¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R \u0010¸\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010»\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¹\u0001\u0010µ\u0001\u001a\u0006\bº\u0001\u0010·\u0001R)\u0010Â\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R)\u0010Æ\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÃ\u0001\u0010½\u0001\u001a\u0006\bÄ\u0001\u0010¿\u0001\"\u0006\bÅ\u0001\u0010Á\u0001R)\u0010Ê\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÇ\u0001\u0010½\u0001\u001a\u0006\bÈ\u0001\u0010¿\u0001\"\u0006\bÉ\u0001\u0010Á\u0001R)\u0010Î\u0001\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010½\u0001\u001a\u0006\bÌ\u0001\u0010¿\u0001\"\u0006\bÍ\u0001\u0010Á\u0001R+\u0010Õ\u0001\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÏ\u0001\u0010Ð\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001\"\u0006\bÓ\u0001\u0010Ô\u0001¨\u0006Û\u0001"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBarChart;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Lpf0/j;", "j", "", "drawX", "o", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "highList", "lowList", "highExceptionList", "lowExceptionList", "", "isCelsius", "Landroid/text/SpannableString;", "d", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "", "minStr", "maxStr", "isMinRed", "isMaxRed", "f", "list", "", "h", "dataSize", "", "timeInMillis", "e", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "setChartTitle", "highestList", "lowestList", "highestExceptionList", "lowestExceptionList", "setHighAndLowData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/lang/Boolean;)V", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "l", "setOnChartValueSelectedListener", "", ExifInterface.GPS_DIRECTION_TRUE, "", "Lcom/github/mikephil/charting/data/Entry;", "entry", "i", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/github/mikephil/charting/data/Entry;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "size", "g", "x", "show", "retry", "m", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "onInterceptTouchEvent", "Landroid/view/View$OnClickListener;", "clickListener", "setOnRetryClickListener", "Ljava/util/TimeZone;", "timeZone", "q", "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;", "a", "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;", "getChart", "()Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;", "setChart", "(Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseBarChart;)V", "chart", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "getTvDataType", "()Landroid/widget/TextView;", "setTvDataType", "(Landroid/widget/TextView;)V", "tvDataType", "c", "getTvRange", "setTvRange", "tvRange", "Landroid/widget/LinearLayout;", "Landroid/widget/LinearLayout;", "getLlInfo", "()Landroid/widget/LinearLayout;", "setLlInfo", "(Landroid/widget/LinearLayout;)V", "llInfo", "getTvPeriod", "setTvPeriod", "tvPeriod", "getTvMarkerData", "setTvMarkerData", "tvMarkerData", "getTvMarkerTime", "setTvMarkerTime", "tvMarkerTime", "getTvPast24hNoData", "setTvPast24hNoData", "tvPast24hNoData", "Landroidx/cardview/widget/CardView;", "k", "Landroidx/cardview/widget/CardView;", "getCvMarkerView", "()Landroidx/cardview/widget/CardView;", "setCvMarkerView", "(Landroidx/cardview/widget/CardView;)V", "cvMarkerView", "getTvRetry", "setTvRetry", "tvRetry", "p", "Z", "()Z", "setCelsius", "(Z)V", "isPast7dData", "setPast7dData", "r", "Ljava/util/ArrayList;", "getTempList", "()Ljava/util/ArrayList;", "tempList", "s", "getTempExceptionList", "tempExceptionList", "v", "getHmdtList", "hmdtList", "w", "getHmdtExceptionList", "hmdtExceptionList", "Ljava/util/TimeZone;", "y", "J", "getLocalTime", "()J", "setLocalTime", "(J)V", "localTime", "Ljava/util/Calendar;", "z", "Ljava/util/Calendar;", "getLatestQuarter", "()Ljava/util/Calendar;", "setLatestQuarter", "(Ljava/util/Calendar;)V", "latestQuarter", "Ljava/text/SimpleDateFormat;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Ljava/text/SimpleDateFormat;", "getDaySdf", "()Ljava/text/SimpleDateFormat;", "setDaySdf", "(Ljava/text/SimpleDateFormat;)V", "daySdf", "B", "I", "getTodayPoints", "()I", "setTodayPoints", "(I)V", "todayPoints", "H", "getMonthSdf", "monthSdf", "getRealMonthSdf", "realMonthSdf", "Landroid/text/style/ForegroundColorSpan;", "L", "Landroid/text/style/ForegroundColorSpan;", "getRedSpan", "()Landroid/text/style/ForegroundColorSpan;", "redSpan", "M", "Lpf0/f;", "getTodayStr", "()Ljava/lang/String;", "todayStr", "P", "getYesterdayStr", "yesterdayStr", "Q", "F", "getPrevX", "()F", "setPrevX", "(F)V", "prevX", ExifInterface.LONGITUDE_WEST, "getPrevY", "setPrevY", "prevY", "p0", "getDx", "setDx", "dx", "b1", "getDy", "setDy", "dy", "i1", "Ljava/lang/Boolean;", "getHasHorizontalMove", "()Ljava/lang/Boolean;", "setHasHorizontalMove", "(Ljava/lang/Boolean;)V", "hasHorizontalMove", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityBarChart extends RelativeLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private SimpleDateFormat daySdf;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int todayPoints;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final SimpleDateFormat monthSdf;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final SimpleDateFormat realMonthSdf;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ForegroundColorSpan redSpan;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final pf0.f todayStr;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final pf0.f yesterdayStr;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private float prevX;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private float prevY;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public TempHumidityBaseBarChart chart;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public TextView tvDataType;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private float dy;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public TextView tvRange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public LinearLayout llInfo;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public TextView tvPeriod;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public TextView tvMarkerData;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public TextView tvMarkerTime;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public TextView tvPast24hNoData;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private Boolean hasHorizontalMove;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public CardView cvMarkerView;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public TextView tvRetry;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean isCelsius;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private float dx;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public Map<Integer, View> f41390p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean isPast7dData;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Float> tempList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Float> tempExceptionList;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Integer> hmdtList;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<Integer> hmdtExceptionList;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private TimeZone timeZone;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private long localTime;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    public Calendar latestQuarter;

    /* JADX INFO: compiled from: TempHumidityBarChart.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/ths/view/chart/TempHumidityBarChart$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements OnChartValueSelectedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f41400b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f41401c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f41402d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList<Float> f41403e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Boolean f41404f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f41405g;

        a(ArrayList<Float> arrayList, ArrayList<Float> arrayList2, ArrayList<Float> arrayList3, ArrayList<Float> arrayList4, Boolean bool, int i11) {
            this.f41400b = arrayList;
            this.f41401c = arrayList2;
            this.f41402d = arrayList3;
            this.f41403e = arrayList4;
            this.f41404f = bool;
            this.f41405g = i11;
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TempHumidityBarChart.this.getTvPeriod().setVisibility(0);
            TempHumidityBarChart.this.getTvRange().setVisibility(0);
            TempHumidityBarChart.this.getCvMarkerView().setVisibility(8);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            TempHumidityBarChart.this.getTvMarkerData().setText(TempHumidityBarChart.this.i(this.f41400b, this.f41401c, this.f41402d, this.f41403e, !(highlight != null && ((int) highlight.getY()) == -1000) ? entry : null, this.f41404f));
            TempHumidityBarChart.this.getTvMarkerTime().setText(TempHumidityBarChart.this.g(this.f41405g, entry));
            TempHumidityBarChart.this.getCvMarkerView().setVisibility(0);
            if (m.i()) {
                CardView cvMarkerView = TempHumidityBarChart.this.getCvMarkerView();
                Boolean bool = this.f41404f;
                int i11 = -6964;
                if (!kotlin.jvm.internal.j.c(bool, Boolean.TRUE) && !kotlin.jvm.internal.j.c(bool, Boolean.FALSE)) {
                    i11 = -3213840;
                }
                cvMarkerView.setCardBackgroundColor(i11);
            }
            TempHumidityBarChart.this.getTvPeriod().setVisibility(4);
            TempHumidityBarChart.this.getTvRange().setVisibility(4);
            if (highlight != null) {
                TempHumidityBarChart.this.o(highlight.getXPx());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChart(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final SpannableString d(ArrayList<Float> highList, ArrayList<Float> lowList, ArrayList<Float> highExceptionList, ArrayList<Float> lowExceptionList, Boolean isCelsius) {
        int iIndexOf;
        int iH;
        if (isCelsius == null) {
            iIndexOf = highList.indexOf(Collections.max(highList));
            iH = h(lowList);
        } else {
            iIndexOf = highList.indexOf(Collections.max(highList));
            iH = h(lowList);
        }
        String str = isCelsius == null ? "%" : isCelsius.booleanValue() ? "℃" : "℉";
        return f(rr.a.c(lowList.get(iH)) + str, rr.a.c(highList.get(iIndexOf)) + str, !(lowExceptionList.get(iH).floatValue() == 0.0f), !(highExceptionList.get(iIndexOf).floatValue() == 0.0f));
    }

    private final String e(int dataSize, long timeInMillis) {
        if (dataSize != 12) {
            if (dataSize != 31) {
                if (dataSize != 96) {
                    return "";
                }
                String string = getContext().getString(R.string.past_hours24);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.past_hours24)");
                return string;
            }
            Calendar calendar = Calendar.getInstance(this.timeZone);
            calendar.setTimeInMillis(timeInMillis);
            String str = this.monthSdf.format(calendar.getTime());
            calendar.setTimeInMillis(calendar.getTimeInMillis() - 2592000000L);
            return this.monthSdf.format(calendar.getTime()) + " - " + str;
        }
        Calendar calendar2 = Calendar.getInstance(this.timeZone);
        calendar2.setTimeInMillis(timeInMillis);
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

    private final SpannableString f(String minStr, String maxStr, boolean isMinRed, boolean isMaxRed) {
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

    private final String getTodayStr() {
        return (String) this.todayStr.getValue();
    }

    private final String getYesterdayStr() {
        return (String) this.yesterdayStr.getValue();
    }

    private final int h(ArrayList<Float> list) {
        int size = list.size();
        float fFloatValue = 1000.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            if (Math.abs(list.get(i12).floatValue() - NotificationManagerCompat.IMPORTANCE_UNSPECIFIED) > 0.001f) {
                Float f11 = list.get(i12);
                kotlin.jvm.internal.j.g(f11, "list[i]");
                if (f11.floatValue() < fFloatValue) {
                    Float f12 = list.get(i12);
                    kotlin.jvm.internal.j.g(f12, "list[i]");
                    fFloatValue = f12.floatValue();
                    i11 = i12;
                }
            }
        }
        return i11;
    }

    private final void j(Context context) {
        LayoutInflater.from(context).inflate(R.layout.layout_temp_humidity_bar_chart, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.base_chart);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.base_chart)");
        setChart((TempHumidityBaseBarChart) viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.tv_data_type);
        kotlin.jvm.internal.j.g(viewFindViewById2, "findViewById(R.id.tv_data_type)");
        setTvDataType((TextView) viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.tv_range);
        kotlin.jvm.internal.j.g(viewFindViewById3, "findViewById(R.id.tv_range)");
        setTvRange((TextView) viewFindViewById3);
        View viewFindViewById4 = findViewById(R.id.tv_period);
        kotlin.jvm.internal.j.g(viewFindViewById4, "findViewById(R.id.tv_period)");
        setTvPeriod((TextView) viewFindViewById4);
        View viewFindViewById5 = findViewById(R.id.ll_info);
        kotlin.jvm.internal.j.g(viewFindViewById5, "findViewById(R.id.ll_info)");
        setLlInfo((LinearLayout) viewFindViewById5);
        View viewFindViewById6 = findViewById(R.id.tv_data);
        kotlin.jvm.internal.j.g(viewFindViewById6, "findViewById(R.id.tv_data)");
        setTvMarkerData((TextView) viewFindViewById6);
        View viewFindViewById7 = findViewById(R.id.tv_time);
        kotlin.jvm.internal.j.g(viewFindViewById7, "findViewById(R.id.tv_time)");
        setTvMarkerTime((TextView) viewFindViewById7);
        View viewFindViewById8 = findViewById(R.id.tv_past24h_no_data);
        kotlin.jvm.internal.j.g(viewFindViewById8, "findViewById(R.id.tv_past24h_no_data)");
        setTvPast24hNoData((TextView) viewFindViewById8);
        View viewFindViewById9 = findViewById(R.id.pem_marker_view);
        kotlin.jvm.internal.j.g(viewFindViewById9, "findViewById(R.id.pem_marker_view)");
        setCvMarkerView((CardView) viewFindViewById9);
        if (m.i() && getCvMarkerView() != null) {
            getCvMarkerView().setCardElevation(0.0f);
        }
        View viewFindViewById10 = findViewById(R.id.tv_retry);
        kotlin.jvm.internal.j.g(viewFindViewById10, "findViewById(R.id.tv_retry)");
        setTvRetry((TextView) viewFindViewById10);
        if (y.u(context)) {
            this.daySdf = new SimpleDateFormat("HH:mm");
        }
        setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.chart.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TempHumidityBarChart.k(this.f41497a, view);
            }
        });
        getChart().setNoDataText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(TempHumidityBarChart this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getChart().highlightValue((Highlight) null, true);
    }

    public static /* synthetic */ void n(TempHumidityBarChart tempHumidityBarChart, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        tempHumidityBarChart.m(z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(final float f11) {
        post(new Runnable() { // from class: com.tplink.iot.devices.ths.view.chart.c
            @Override // java.lang.Runnable
            public final void run() {
                TempHumidityBarChart.p(this.f41495a, f11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(TempHumidityBarChart this$0, float f11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getCvMarkerView().setTranslationX(Math.min(Math.max(f11 - (this$0.getCvMarkerView().getWidth() / 2.0f), 0.0f), this$0.getChart().getWidth() - this$0.getCvMarkerView().getWidth()));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev2) {
        kotlin.jvm.internal.j.h(ev2, "ev");
        if (getChart().getContentRect().contains(ev2.getX() - getChart().getLeft(), ev2.getY() - getChart().getTop())) {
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
                    kotlin.jvm.internal.j.e(bool);
                    parent.requestDisallowInterceptTouchEvent(bool.booleanValue());
                } else if (2 * this.dx < this.dy) {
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

    public final String g(int size, Entry entry) {
        StringBuilder sb2;
        String yesterdayStr;
        if (entry == null) {
            return "-";
        }
        if (size == 12) {
            Calendar calendar = Calendar.getInstance(this.timeZone);
            calendar.setTimeInMillis(this.localTime);
            calendar.add(2, ((int) entry.getX()) - 11);
            String str = this.realMonthSdf.format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "realMonthSdf.format(calendar.time)");
            return str;
        }
        if (size != 96) {
            String str2 = this.monthSdf.format(Long.valueOf(this.localTime + (((long) ((((int) entry.getX()) + (size % 2 == 0 ? 0 : 1)) - size)) * 24 * ((long) 3600) * ((long) 1000))));
            kotlin.jvm.internal.j.g(str2, "monthSdf.format(localTim…ize) * 24L * 3600 * 1000)");
            return str2;
        }
        Object objClone = getLatestQuarter().clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar2 = (Calendar) objClone;
        calendar2.add(12, (((int) entry.getX()) - 95) * 15);
        StringBuilder sb3 = new StringBuilder();
        if (l((int) entry.getX())) {
            sb2 = new StringBuilder();
            yesterdayStr = getTodayStr();
        } else {
            sb2 = new StringBuilder();
            yesterdayStr = getYesterdayStr();
        }
        sb2.append(yesterdayStr);
        sb2.append(' ');
        sb3.append(sb2.toString());
        sb3.append(this.daySdf.format(calendar2.getTime()));
        return sb3.toString();
    }

    public final TempHumidityBaseBarChart getChart() {
        TempHumidityBaseBarChart tempHumidityBaseBarChart = this.chart;
        if (tempHumidityBaseBarChart != null) {
            return tempHumidityBaseBarChart;
        }
        kotlin.jvm.internal.j.y("chart");
        return null;
    }

    public final CardView getCvMarkerView() {
        CardView cardView = this.cvMarkerView;
        if (cardView != null) {
            return cardView;
        }
        kotlin.jvm.internal.j.y("cvMarkerView");
        return null;
    }

    public final SimpleDateFormat getDaySdf() {
        return this.daySdf;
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

    public final ArrayList<Integer> getHmdtExceptionList() {
        return this.hmdtExceptionList;
    }

    public final ArrayList<Integer> getHmdtList() {
        return this.hmdtList;
    }

    public final Calendar getLatestQuarter() {
        Calendar calendar = this.latestQuarter;
        if (calendar != null) {
            return calendar;
        }
        kotlin.jvm.internal.j.y("latestQuarter");
        return null;
    }

    public final LinearLayout getLlInfo() {
        LinearLayout linearLayout = this.llInfo;
        if (linearLayout != null) {
            return linearLayout;
        }
        kotlin.jvm.internal.j.y("llInfo");
        return null;
    }

    public final long getLocalTime() {
        return this.localTime;
    }

    public final SimpleDateFormat getMonthSdf() {
        return this.monthSdf;
    }

    public final float getPrevX() {
        return this.prevX;
    }

    public final float getPrevY() {
        return this.prevY;
    }

    public final SimpleDateFormat getRealMonthSdf() {
        return this.realMonthSdf;
    }

    public final ForegroundColorSpan getRedSpan() {
        return this.redSpan;
    }

    public final ArrayList<Float> getTempExceptionList() {
        return this.tempExceptionList;
    }

    public final ArrayList<Float> getTempList() {
        return this.tempList;
    }

    public final int getTodayPoints() {
        return this.todayPoints;
    }

    public final TextView getTvDataType() {
        TextView textView = this.tvDataType;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvDataType");
        return null;
    }

    public final TextView getTvMarkerData() {
        TextView textView = this.tvMarkerData;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvMarkerData");
        return null;
    }

    public final TextView getTvMarkerTime() {
        TextView textView = this.tvMarkerTime;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvMarkerTime");
        return null;
    }

    public final TextView getTvPast24hNoData() {
        TextView textView = this.tvPast24hNoData;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvPast24hNoData");
        return null;
    }

    public final TextView getTvPeriod() {
        TextView textView = this.tvPeriod;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvPeriod");
        return null;
    }

    public final TextView getTvRange() {
        TextView textView = this.tvRange;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvRange");
        return null;
    }

    public final TextView getTvRetry() {
        TextView textView = this.tvRetry;
        if (textView != null) {
            return textView;
        }
        kotlin.jvm.internal.j.y("tvRetry");
        return null;
    }

    public final <T extends Number> SpannableString i(List<? extends T> highList, List<? extends T> lowList, List<? extends T> highExceptionList, List<? extends T> lowExceptionList, Entry entry, Boolean isCelsius) {
        kotlin.jvm.internal.j.h(highList, "highList");
        kotlin.jvm.internal.j.h(lowList, "lowList");
        kotlin.jvm.internal.j.h(highExceptionList, "highExceptionList");
        kotlin.jvm.internal.j.h(lowExceptionList, "lowExceptionList");
        if (entry == null) {
            return new SpannableString("--");
        }
        T t11 = highList.get((int) entry.getX());
        if (kotlin.jvm.internal.j.c(t11, Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED))) {
            return new SpannableString("--");
        }
        String str = kotlin.jvm.internal.j.c(isCelsius, Boolean.TRUE) ? " ℃" : kotlin.jvm.internal.j.c(isCelsius, Boolean.FALSE) ? " ℉" : " %";
        return f(rr.a.c(Float.valueOf(lowList.get((int) entry.getX()).floatValue())) + str, rr.a.c(Float.valueOf(t11.floatValue())) + str, !(lowExceptionList.get((int) entry.getX()).floatValue() == 0.0f), !(highExceptionList.get((int) entry.getX()).floatValue() == 0.0f));
    }

    public final boolean l(int x11) {
        return 95 - x11 < this.todayPoints;
    }

    public final void m(boolean z11, boolean z12) {
        Context context;
        int i11;
        getChart().setVisibility(z11 ^ true ? 0 : 8);
        getLlInfo().setVisibility(z11 ? 4 : 0);
        getTvPast24hNoData().setVisibility(z11 ? 0 : 8);
        getTvRetry().setVisibility(z12 ? 0 : 8);
        TextView tvPast24hNoData = getTvPast24hNoData();
        if (z12) {
            context = getContext();
            i11 = R.string.fail_to_load_data_and_retry;
        } else {
            context = getContext();
            i11 = R.string.past_24h_no_data;
        }
        tvPast24hNoData.setText(context.getString(i11));
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (kotlin.jvm.internal.j.c(this.hasHorizontalMove, Boolean.FALSE)) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public final void q(TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.timeZone = timeZone;
        this.daySdf.setTimeZone(timeZone);
        this.monthSdf.setTimeZone(timeZone);
        this.realMonthSdf.setTimeZone(timeZone);
    }

    public final void setCelsius(boolean z11) {
        this.isCelsius = z11;
    }

    public final void setChart(TempHumidityBaseBarChart tempHumidityBaseBarChart) {
        kotlin.jvm.internal.j.h(tempHumidityBaseBarChart, "<set-?>");
        this.chart = tempHumidityBaseBarChart;
    }

    public final void setChartTitle(String title) {
        kotlin.jvm.internal.j.h(title, "title");
        getTvDataType().setText(title);
    }

    public final void setCvMarkerView(CardView cardView) {
        kotlin.jvm.internal.j.h(cardView, "<set-?>");
        this.cvMarkerView = cardView;
    }

    public final void setDaySdf(SimpleDateFormat simpleDateFormat) {
        kotlin.jvm.internal.j.h(simpleDateFormat, "<set-?>");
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

    public final void setHighAndLowData(ArrayList<Float> highestList, ArrayList<Float> lowestList, ArrayList<Float> highestExceptionList, ArrayList<Float> lowestExceptionList, long timeInMillis, Boolean isCelsius) {
        kotlin.jvm.internal.j.h(highestList, "highestList");
        kotlin.jvm.internal.j.h(lowestList, "lowestList");
        kotlin.jvm.internal.j.h(highestExceptionList, "highestExceptionList");
        kotlin.jvm.internal.j.h(lowestExceptionList, "lowestExceptionList");
        if (isCelsius == null) {
            getTvDataType().setText(getResources().getString(R.string.humidity) + "(%)");
        } else {
            TextView tvDataType = getTvDataType();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getResources().getString(R.string.temperature));
            sb2.append(isCelsius.booleanValue() ? "(℃)" : "(℉)");
            tvDataType.setText(sb2.toString());
        }
        int size = highestList.size();
        this.localTime = timeInMillis;
        if (isCelsius != null) {
            boolean zBooleanValue = isCelsius.booleanValue();
            this.isCelsius = zBooleanValue;
            if (!zBooleanValue) {
                ArrayList arrayList = new ArrayList(highestList);
                ArrayList arrayList2 = new ArrayList(lowestList);
                ArrayList arrayList3 = new ArrayList(highestExceptionList);
                ArrayList arrayList4 = new ArrayList(lowestExceptionList);
                for (int i11 = 0; i11 < size; i11++) {
                    if (((int) highestList.get(i11).floatValue()) != -1000) {
                        Float f11 = highestList.get(i11);
                        kotlin.jvm.internal.j.g(f11, "highestList[i]");
                        arrayList.set(i11, Float.valueOf(rr.a.a(f11.floatValue())));
                        arrayList3.set(i11, Float.valueOf(((Number) arrayList3.get(i11)).floatValue() * 1.8f));
                    }
                    if (((int) lowestList.get(i11).floatValue()) != -1000) {
                        Float f12 = lowestList.get(i11);
                        kotlin.jvm.internal.j.g(f12, "lowestList[i]");
                        arrayList2.set(i11, Float.valueOf(rr.a.a(f12.floatValue())));
                        arrayList4.set(i11, Float.valueOf(((Number) arrayList4.get(i11)).floatValue() * 1.8f));
                    }
                }
                highestList.clear();
                highestList.addAll(arrayList);
                highestExceptionList.clear();
                highestExceptionList.addAll(arrayList3);
                lowestList.clear();
                lowestList.addAll(arrayList2);
                lowestExceptionList.clear();
                lowestExceptionList.addAll(arrayList4);
            }
        }
        getTvRange().setText(d(highestList, lowestList, highestExceptionList, lowestExceptionList, isCelsius));
        getTvPeriod().setText(e(highestList.size(), timeInMillis));
        getChart().setOnChartValueSelectedListener(new a(highestList, lowestList, highestExceptionList, lowestExceptionList, isCelsius, size));
        getChart().getAxisRight().setEnabled(false);
        getChart().setTempOrHumidityData(highestList, lowestList, highestExceptionList, lowestExceptionList, timeInMillis, this.timeZone, isCelsius);
        n(this, false, false, 2, null);
    }

    public final void setLatestQuarter(Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "<set-?>");
        this.latestQuarter = calendar;
    }

    public final void setLlInfo(LinearLayout linearLayout) {
        kotlin.jvm.internal.j.h(linearLayout, "<set-?>");
        this.llInfo = linearLayout;
    }

    public final void setLocalTime(long j11) {
        this.localTime = j11;
    }

    public final void setOnChartValueSelectedListener(OnChartValueSelectedListener l11) {
        kotlin.jvm.internal.j.h(l11, "l");
        getChart().setOnChartValueSelectedListener(l11);
    }

    public final void setOnRetryClickListener(View.OnClickListener clickListener) {
        kotlin.jvm.internal.j.h(clickListener, "clickListener");
        getTvRetry().setOnClickListener(clickListener);
    }

    public final void setPast7dData(boolean z11) {
        this.isPast7dData = z11;
    }

    public final void setPrevX(float f11) {
        this.prevX = f11;
    }

    public final void setPrevY(float f11) {
        this.prevY = f11;
    }

    public final void setTodayPoints(int i11) {
        this.todayPoints = i11;
    }

    public final void setTvDataType(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvDataType = textView;
    }

    public final void setTvMarkerData(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvMarkerData = textView;
    }

    public final void setTvMarkerTime(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvMarkerTime = textView;
    }

    public final void setTvPast24hNoData(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvPast24hNoData = textView;
    }

    public final void setTvPeriod(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvPeriod = textView;
    }

    public final void setTvRange(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvRange = textView;
    }

    public final void setTvRetry(TextView textView) {
        kotlin.jvm.internal.j.h(textView, "<set-?>");
        this.tvRetry = textView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChart(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityBarChart(final Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f41390p1 = new LinkedHashMap();
        this.isCelsius = true;
        this.tempList = new ArrayList<>();
        this.tempExceptionList = new ArrayList<>();
        this.hmdtList = new ArrayList<>();
        this.hmdtExceptionList = new ArrayList<>();
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        this.timeZone = timeZone;
        this.daySdf = new SimpleDateFormat("hh:mm a");
        this.monthSdf = new SimpleDateFormat("MMM dd, yyyy");
        this.realMonthSdf = new SimpleDateFormat("MMM, yyyy");
        this.redSpan = new ForegroundColorSpan(ContextCompat.getColor(context, R.color.common_iot_red));
        this.todayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBarChart$todayStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = context.getString(R.string.today);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.today)");
                return string;
            }
        });
        this.yesterdayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityBarChart$yesterdayStr$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = context.getString(R.string.yesterday);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.yesterday)");
                return string;
            }
        });
        j(context);
    }

    public /* synthetic */ TempHumidityBarChart(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
