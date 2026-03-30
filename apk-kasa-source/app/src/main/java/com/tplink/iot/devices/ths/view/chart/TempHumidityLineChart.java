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
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.ths.result.THSHistoryDataDayBean;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: TempHumidityLineChart.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0013\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0006\bå\u0001\u0010æ\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010è\u0001\u001a\u0005\u0018\u00010ç\u0001¢\u0006\u0006\bå\u0001\u0010é\u0001B(\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010è\u0001\u001a\u0005\u0018\u00010ç\u0001\u0012\u0007\u0010ê\u0001\u001a\u00020\u000b¢\u0006\u0006\bå\u0001\u0010ë\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J \u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J[\u0010\u0015\u001a\u00020\u0004\"\b\b\u0000\u0010\r*\u00020\t2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0002JS\u0010\u001b\u001a\u00020\u001a\"\b\b\u0000\u0010\r*\u00020\t2\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0083\u0001\u0010!\u001a\u00020\u001a\"\b\b\u0000\u0010\r*\u00020\t2\u0016\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u0010 \u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b!\u0010\"J(\u0010(\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0013H\u0002J \u0010*\u001a\u00020\u000b2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u000ej\b\u0012\u0004\u0012\u00020\u0017`\u000fH\u0002J \u0010+\u001a\u00020\u000b2\u0016\u0010)\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\u000b`\u000fH\u0002J\u0018\u0010-\u001a\u00020#2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u000e\u0010/\u001a\u00020\u00042\u0006\u0010.\u001a\u00020#J\u008b\u0001\u00104\u001a\u00020\u0004\"\b\b\u0000\u0010\r*\u00020\t2\u0016\u00100\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u00101\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u00102\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0016\u00103\u001a\u0012\u0012\u0004\u0012\u00028\u00000\u000ej\b\u0012\u0004\u0012\u00028\u0000`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b4\u00105J*\u00109\u001a\u00020\u00042\u001a\u00107\u001a\u0016\u0012\u0004\u0012\u000206\u0018\u00010\u000ej\n\u0012\u0004\u0012\u000206\u0018\u0001`\u000f2\u0006\u00108\u001a\u00020#J\"\u0010:\u001a\u00020\u00042\u001a\u00107\u001a\u0016\u0012\u0004\u0012\u000206\u0018\u00010\u000ej\n\u0012\u0004\u0012\u000206\u0018\u0001`\u000fJ\u0016\u0010<\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010;\u001a\u00020\u0013J\u000e\u0010>\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020=J\u0010\u0010A\u001a\u00020\u00042\b\u0010@\u001a\u0004\u0018\u00010?J9\u0010B\u001a\u00020#\"\b\b\u0000\u0010\r*\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bB\u0010CJc\u0010D\u001a\u00020\u001a\"\b\b\u0000\u0010\r*\u00020\t2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bD\u0010EJ\u0018\u0010G\u001a\u00020#2\u0006\u0010F\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u0006\u0010H\u001a\u00020\u0004J\u000e\u0010J\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u000bJ\u0006\u0010L\u001a\u00020KJ\u0018\u0010O\u001a\u00020\u00042\u0006\u0010M\u001a\u00020\u00132\b\b\u0002\u0010N\u001a\u00020\u0013J\u0010\u0010R\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020PH\u0016J\u0012\u0010S\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016J\u000e\u0010V\u001a\u00020\u00042\u0006\u0010U\u001a\u00020TJ\u000e\u0010Y\u001a\u00020\u00042\u0006\u0010X\u001a\u00020WR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010m\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bj\u0010d\u001a\u0004\bk\u0010f\"\u0004\bl\u0010hR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010x\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bL\u0010d\u001a\u0004\bv\u0010f\"\u0004\bw\u0010hR\"\u0010{\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bH\u0010d\u001a\u0004\by\u0010f\"\u0004\bz\u0010hR\"\u0010~\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b<\u0010d\u001a\u0004\b|\u0010f\"\u0004\b}\u0010hR$\u0010\u0081\u0001\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0013\n\u0004\b!\u0010d\u001a\u0004\b\u007f\u0010f\"\u0005\b\u0080\u0001\u0010hR)\u0010\u0088\u0001\u001a\u00030\u0082\u00018\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\b(\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R%\u0010\u008b\u0001\u001a\u00020b8\u0006@\u0006X\u0086.¢\u0006\u0014\n\u0004\b+\u0010d\u001a\u0005\b\u0089\u0001\u0010f\"\u0005\b\u008a\u0001\u0010hR&\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bD\u0010\u008c\u0001\u001a\u0005\b\u0014\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R(\u0010\u0090\u0001\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bB\u0010\u008c\u0001\u001a\u0006\b\u0090\u0001\u0010\u008d\u0001\"\u0006\b\u0091\u0001\u0010\u008f\u0001R+\u0010\u0095\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u000ej\b\u0012\u0004\u0012\u00020\u0017`\u000f8\u0006¢\u0006\u000f\n\u0005\bA\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R+\u0010\u0097\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u00170\u000ej\b\u0012\u0004\u0012\u00020\u0017`\u000f8\u0006¢\u0006\u000f\n\u0005\b\u0005\u0010\u0092\u0001\u001a\u0006\b\u0096\u0001\u0010\u0094\u0001R+\u0010\u0099\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\u000b`\u000f8\u0006¢\u0006\u000f\n\u0005\b\u0015\u0010\u0092\u0001\u001a\u0006\b\u0098\u0001\u0010\u0094\u0001R+\u0010\u009b\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\u000ej\b\u0012\u0004\u0012\u00020\u000b`\u000f8\u0006¢\u0006\u000f\n\u0005\bO\u0010\u0092\u0001\u001a\u0006\b\u009a\u0001\u0010\u0094\u0001R\u0017\u0010X\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010\u009c\u0001R(\u0010¢\u0001\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0019\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R)\u0010©\u0001\u001a\u00020K8\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b£\u0001\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R)\u0010°\u0001\u001a\u00030ª\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bY\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R)\u0010·\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R\u001d\u0010º\u0001\u001a\u00030ª\u00018\u0006¢\u0006\u0010\n\u0006\b¸\u0001\u0010«\u0001\u001a\u0006\b¹\u0001\u0010\u00ad\u0001R\u001d\u0010¼\u0001\u001a\u00030ª\u00018\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010«\u0001\u001a\u0006\b»\u0001\u0010\u00ad\u0001R\u001d\u0010Â\u0001\u001a\u00030½\u00018\u0006¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001R \u0010Ç\u0001\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001R \u0010Ê\u0001\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÈ\u0001\u0010Ä\u0001\u001a\u0006\bÉ\u0001\u0010Æ\u0001R)\u0010Ñ\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R)\u0010Õ\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÒ\u0001\u0010Ì\u0001\u001a\u0006\bÓ\u0001\u0010Î\u0001\"\u0006\bÔ\u0001\u0010Ð\u0001R)\u0010Ù\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÖ\u0001\u0010Ì\u0001\u001a\u0006\b×\u0001\u0010Î\u0001\"\u0006\bØ\u0001\u0010Ð\u0001R)\u0010Ý\u0001\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010Ì\u0001\u001a\u0006\bÛ\u0001\u0010Î\u0001\"\u0006\bÜ\u0001\u0010Ð\u0001R+\u0010ä\u0001\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÞ\u0001\u0010ß\u0001\u001a\u0006\bà\u0001\u0010á\u0001\"\u0006\bâ\u0001\u0010ã\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/tplink/iot/devices/ths/view/chart/TempHumidityLineChart;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Lpf0/j;", "s", "Lcom/github/mikephil/charting/data/Entry;", "entry", "", "", "exceptionList", "", "l", ExifInterface.GPS_DIRECTION_TRUE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "dataList", "", "timeInMillis", "", "isCelsius", "v", "(Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/lang/Boolean;)V", "", "drawX", "y", "Landroid/text/SpannableString;", "h", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "highList", "lowList", "highExceptionList", "lowExceptionList", "i", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "", "minStr", "maxStr", "isMinRed", "isMaxRed", "k", "list", "n", "o", "dataSize", "j", FFmpegMediaMetadataRetriever.METADATA_KEY_TITLE, "setChartTitle", "highestList", "lowestList", "highestExceptionList", "lowestExceptionList", "setHighAndLowData", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;JLjava/lang/Boolean;)V", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/ths/result/THSHistoryDataDayBean;", "data", "unit", "setTemperatureData", "setHumidityData", "showYAxis", "g", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "setOnChartValueSelectedListener", "Lcom/github/mikephil/charting/highlight/Highlight;", "highlight", "r", "q", "(Ljava/util/List;Lcom/github/mikephil/charting/data/Entry;Ljava/lang/Boolean;)Ljava/lang/String;", "p", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/github/mikephil/charting/data/Entry;Ljava/lang/Boolean;)Landroid/text/SpannableString;", "size", "m", "f", "x", "u", "Ljava/util/Calendar;", "e", "show", "retry", "w", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "onInterceptTouchEvent", "Landroid/view/View$OnClickListener;", "clickListener", "setOnRetryClickListener", "Ljava/util/TimeZone;", "timeZone", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;", "a", "Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;", "getChart", "()Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;", "setChart", "(Lcom/tplink/iot/devices/ths/view/chart/TempHumidityBaseChart;)V", "chart", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "getTvDataType", "()Landroid/widget/TextView;", "setTvDataType", "(Landroid/widget/TextView;)V", "tvDataType", "c", "getTvRange", "setTvRange", "tvRange", "Landroid/widget/LinearLayout;", "d", "Landroid/widget/LinearLayout;", "getLlInfo", "()Landroid/widget/LinearLayout;", "setLlInfo", "(Landroid/widget/LinearLayout;)V", "llInfo", "getTvPeriod", "setTvPeriod", "tvPeriod", "getTvMarkerData", "setTvMarkerData", "tvMarkerData", "getTvMarkerTime", "setTvMarkerTime", "tvMarkerTime", "getTvPast24hNoData", "setTvPast24hNoData", "tvPast24hNoData", "Landroidx/cardview/widget/CardView;", "Landroidx/cardview/widget/CardView;", "getCvMarkerView", "()Landroidx/cardview/widget/CardView;", "setCvMarkerView", "(Landroidx/cardview/widget/CardView;)V", "cvMarkerView", "getTvRetry", "setTvRetry", "tvRetry", "Z", "()Z", "setCelsius", "(Z)V", "isPast7dData", "setPast7dData", "Ljava/util/ArrayList;", "getTempList", "()Ljava/util/ArrayList;", "tempList", "getTempExceptionList", "tempExceptionList", "getHmdtList", "hmdtList", "getHmdtExceptionList", "hmdtExceptionList", "Ljava/util/TimeZone;", "J", "getLocalTime", "()J", "setLocalTime", "(J)V", "localTime", "z", "Ljava/util/Calendar;", "getLatestQuarter", "()Ljava/util/Calendar;", "setLatestQuarter", "(Ljava/util/Calendar;)V", "latestQuarter", "Ljava/text/SimpleDateFormat;", "Ljava/text/SimpleDateFormat;", "getDaySdf", "()Ljava/text/SimpleDateFormat;", "setDaySdf", "(Ljava/text/SimpleDateFormat;)V", "daySdf", "B", "I", "getTodayPoints", "()I", "setTodayPoints", "(I)V", "todayPoints", "H", "getMonthSdf", "monthSdf", "getRealMonthSdf", "realMonthSdf", "Landroid/text/style/ForegroundColorSpan;", "L", "Landroid/text/style/ForegroundColorSpan;", "getRedSpan", "()Landroid/text/style/ForegroundColorSpan;", "redSpan", "M", "Lpf0/f;", "getTodayStr", "()Ljava/lang/String;", "todayStr", "P", "getYesterdayStr", "yesterdayStr", "Q", "F", "getPrevX", "()F", "setPrevX", "(F)V", "prevX", ExifInterface.LONGITUDE_WEST, "getPrevY", "setPrevY", "prevY", "p0", "getDx", "setDx", "dx", "b1", "getDy", "setDy", "dy", "i1", "Ljava/lang/Boolean;", "getHasHorizontalMove", "()Ljava/lang/Boolean;", "setHasHorizontalMove", "(Ljava/lang/Boolean;)V", "hasHorizontalMove", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TempHumidityLineChart extends RelativeLayout {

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
    public TempHumidityBaseChart chart;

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
    public Map<Integer, View> f41470p1;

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

    /* JADX INFO: compiled from: TempHumidityLineChart.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/ths/view/chart/TempHumidityLineChart$a", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements OnChartValueSelectedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<T> f41480b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ArrayList<T> f41481c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList<T> f41482d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ArrayList<T> f41483e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Boolean f41484f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f41485g;

        a(ArrayList<T> arrayList, ArrayList<T> arrayList2, ArrayList<T> arrayList3, ArrayList<T> arrayList4, Boolean bool, int i11) {
            this.f41480b = arrayList;
            this.f41481c = arrayList2;
            this.f41482d = arrayList3;
            this.f41483e = arrayList4;
            this.f41484f = bool;
            this.f41485g = i11;
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TempHumidityLineChart.this.getTvPeriod().setVisibility(0);
            TempHumidityLineChart.this.getTvRange().setVisibility(0);
            TempHumidityLineChart.this.getCvMarkerView().setVisibility(8);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            TempHumidityLineChart.this.getTvMarkerData().setText(TempHumidityLineChart.this.p(this.f41480b, this.f41481c, this.f41482d, this.f41483e, !(highlight != null && ((int) highlight.getY()) == -1000) ? entry : null, this.f41484f));
            TempHumidityLineChart.this.getTvMarkerTime().setText(TempHumidityLineChart.this.m(this.f41485g, entry));
            TempHumidityLineChart.this.getCvMarkerView().setVisibility(0);
            TempHumidityLineChart.this.getTvPeriod().setVisibility(4);
            TempHumidityLineChart.this.getTvRange().setVisibility(4);
            if (highlight != null) {
                TempHumidityLineChart.this.y(highlight.getXPx());
            }
        }
    }

    /* JADX INFO: compiled from: TempHumidityLineChart.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/ths/view/chart/TempHumidityLineChart$b", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements OnChartValueSelectedListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList<T> f41487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Boolean f41488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList<T> f41489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f41490e;

        b(ArrayList<T> arrayList, Boolean bool, ArrayList<T> arrayList2, int i11) {
            this.f41487b = arrayList;
            this.f41488c = bool;
            this.f41489d = arrayList2;
            this.f41490e = i11;
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            TempHumidityLineChart.this.getTvPeriod().setVisibility(0);
            TempHumidityLineChart.this.getTvRange().setVisibility(0);
            TempHumidityLineChart.this.getCvMarkerView().setVisibility(8);
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry entry, Highlight highlight) {
            TempHumidityLineChart.this.getTvMarkerData().setText(TempHumidityLineChart.this.q(this.f41487b, !(highlight != null && ((int) highlight.getY()) == -1000) ? entry : null, this.f41488c));
            TempHumidityLineChart.this.getTvMarkerData().setTextColor(TempHumidityLineChart.this.l(entry, this.f41489d));
            TempHumidityLineChart.this.getTvMarkerTime().setText(TempHumidityLineChart.this.m(this.f41490e, entry));
            TempHumidityLineChart.this.getCvMarkerView().setVisibility(0);
            if (m.i()) {
                CardView cvMarkerView = TempHumidityLineChart.this.getCvMarkerView();
                Boolean bool = this.f41488c;
                int i11 = -6964;
                if (!kotlin.jvm.internal.j.c(bool, Boolean.TRUE) && !kotlin.jvm.internal.j.c(bool, Boolean.FALSE)) {
                    i11 = -3213840;
                }
                cvMarkerView.setCardBackgroundColor(i11);
            }
            TempHumidityLineChart.this.getTvPeriod().setVisibility(4);
            TempHumidityLineChart.this.getTvRange().setVisibility(4);
            if (highlight != null) {
                TempHumidityLineChart.this.y(highlight.getXPx());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChart(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f41470p1 = new LinkedHashMap();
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
        this.redSpan = new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        this.todayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart$todayStr$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = this.this$0.getContext().getString(R.string.today);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.today)");
                return string;
            }
        });
        this.yesterdayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart$yesterdayStr$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = this.this$0.getContext().getString(R.string.yesterday);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.yesterday)");
                return string;
            }
        });
        s(context);
    }

    private final String getTodayStr() {
        return (String) this.todayStr.getValue();
    }

    private final String getYesterdayStr() {
        return (String) this.yesterdayStr.getValue();
    }

    private final <T extends Number> SpannableString h(ArrayList<T> dataList, ArrayList<T> exceptionList, Boolean isCelsius) {
        int iIndexOf;
        int iN;
        if (isCelsius == null) {
            kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            iIndexOf = dataList.indexOf(Collections.max(dataList));
            iN = o(dataList);
        } else {
            kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            dataList.contains(Collections.max(dataList));
            iIndexOf = dataList.indexOf(Collections.max(dataList));
            iN = n(dataList);
        }
        qb0.a.d("TempHumidityLineChart", "minIndex:" + iN + "   maxIndex:" + iIndexOf + "   exceptionOfMin:" + exceptionList.get(iN).floatValue() + "   exceptionOfMax:" + exceptionList.get(iIndexOf).floatValue());
        String str = isCelsius == null ? "%" : isCelsius.booleanValue() ? "℃" : "℉";
        return k(rr.a.c(Float.valueOf(dataList.get(iN).floatValue())) + str, rr.a.c(Float.valueOf(dataList.get(iIndexOf).floatValue())) + str, !(exceptionList.get(iN).floatValue() == 0.0f), !(exceptionList.get(iIndexOf).floatValue() == 0.0f));
    }

    private final <T extends Number> SpannableString i(ArrayList<T> highList, ArrayList<T> lowList, ArrayList<T> highExceptionList, ArrayList<T> lowExceptionList, Boolean isCelsius) {
        int iIndexOf;
        int iN;
        if (isCelsius == null) {
            kotlin.jvm.internal.j.f(highList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            iIndexOf = highList.indexOf(Collections.max(highList));
            kotlin.jvm.internal.j.f(lowList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Int>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Int> }");
            iN = o(lowList);
        } else {
            kotlin.jvm.internal.j.f(highList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            iIndexOf = highList.indexOf(Collections.max(highList));
            kotlin.jvm.internal.j.f(lowList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            iN = n(lowList);
        }
        String str = isCelsius == null ? "%" : isCelsius.booleanValue() ? "℃" : "℉";
        return k(rr.a.c(Float.valueOf(lowList.get(iN).floatValue())) + str, rr.a.c(Float.valueOf(highList.get(iIndexOf).floatValue())) + str, !(lowExceptionList.get(iN).floatValue() == 0.0f), !(highExceptionList.get(iIndexOf).floatValue() == 0.0f));
    }

    private final String j(int dataSize, long timeInMillis) {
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
        p pVar = p.f81172a;
        Object[] objArr = new Object[2];
        String displayName = calendar2.getDisplayName(2, 2, Locale.getDefault());
        if (displayName == null) {
            displayName = "";
        }
        objArr[0] = displayName;
        objArr[1] = Integer.valueOf(calendar2.get(1));
        String str2 = String.format("%s%d", Arrays.copyOf(objArr, 2));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        calendar2.add(2, -11);
        Object[] objArr2 = new Object[2];
        String displayName2 = calendar2.getDisplayName(2, 2, Locale.getDefault());
        objArr2[0] = displayName2 != null ? displayName2 : "";
        objArr2[1] = Integer.valueOf(calendar2.get(1));
        String str3 = String.format("%s%d", Arrays.copyOf(objArr2, 2));
        kotlin.jvm.internal.j.g(str3, "format(format, *args)");
        return str3 + " - " + str2;
    }

    private final SpannableString k(String minStr, String maxStr, boolean isMinRed, boolean isMaxRed) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final int l(Entry entry, List<? extends Number> exceptionList) {
        if (entry == null) {
            return ContextCompat.getColor(getContext(), R.color.common_iot_dark_black);
        }
        Number number = exceptionList.get(TempHumidityBaseChart.INSTANCE.a(exceptionList.size(), entry.getX()));
        return (((number.floatValue() > 0.0f ? 1 : (number.floatValue() == 0.0f ? 0 : -1)) == 0) || number.intValue() == -1000) ? ContextCompat.getColor(getContext(), R.color.common_iot_dark_black) : ContextCompat.getColor(getContext(), R.color.common_iot_red);
    }

    private final int n(ArrayList<Float> list) {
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

    private final int o(ArrayList<Integer> list) {
        int size = list.size();
        int iIntValue = 1000;
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = list.get(i12);
            if (num == null || num.intValue() != -1000) {
                Integer num2 = list.get(i12);
                kotlin.jvm.internal.j.g(num2, "list[i]");
                if (num2.intValue() < iIntValue) {
                    Integer num3 = list.get(i12);
                    kotlin.jvm.internal.j.g(num3, "list[i]");
                    iIntValue = num3.intValue();
                    i11 = i12;
                }
            }
        }
        return i11;
    }

    private final void s(Context context) {
        LayoutInflater.from(context).inflate(R.layout.layout_temp_humidity_chart, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.base_chart);
        kotlin.jvm.internal.j.g(viewFindViewById, "findViewById(R.id.base_chart)");
        setChart((TempHumidityBaseChart) viewFindViewById);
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
        setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.ths.view.chart.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TempHumidityLineChart.t(this.f41514a, view);
            }
        });
        getChart().setNoDataText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(TempHumidityLineChart this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getChart().highlightValue((Highlight) null, true);
    }

    private final <T extends Number> void v(ArrayList<T> dataList, ArrayList<T> exceptionList, long timeInMillis, Boolean isCelsius) {
        if (isCelsius == null) {
            getTvDataType().setText(getResources().getString(R.string.humidity) + "(%)");
        } else {
            TextView tvDataType = getTvDataType();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getResources().getString(R.string.temperature));
            sb2.append(isCelsius.booleanValue() ? "(℃)" : "(℉)");
            tvDataType.setText(sb2.toString());
        }
        int size = dataList.size();
        this.localTime = timeInMillis;
        setLatestQuarter(e());
        f();
        if (isCelsius != null) {
            boolean zBooleanValue = isCelsius.booleanValue();
            this.isCelsius = zBooleanValue;
            if (!zBooleanValue) {
                kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
                ArrayList arrayList = new ArrayList(dataList);
                kotlin.jvm.internal.j.f(exceptionList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
                ArrayList arrayList2 = new ArrayList(exceptionList);
                for (int i11 = 0; i11 < size; i11++) {
                    if (((int) dataList.get(i11).floatValue()) != -1000) {
                        T t11 = dataList.get(i11);
                        kotlin.jvm.internal.j.g(t11, "dataList[i]");
                        arrayList.set(i11, Float.valueOf(rr.a.a(t11.floatValue())));
                        arrayList2.set(i11, Float.valueOf(((Number) arrayList2.get(i11)).floatValue() * 1.8f));
                    }
                }
                dataList.clear();
                dataList.addAll(arrayList);
                exceptionList.clear();
                exceptionList.addAll(arrayList2);
            }
            this.tempList.clear();
            ArrayList<Float> arrayList3 = this.tempList;
            kotlin.jvm.internal.j.f(dataList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            arrayList3.addAll(dataList);
            this.tempExceptionList.clear();
            ArrayList<Float> arrayList4 = this.tempExceptionList;
            kotlin.jvm.internal.j.f(exceptionList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
            arrayList4.addAll(exceptionList);
        }
        qb0.a.d("TempHumidityLineChart", "isCelsius: " + isCelsius + ", dataList: " + xc0.b.g(dataList) + ", exceptionList: " + xc0.b.g(exceptionList));
        getTvPeriod().setText(j(dataList.size(), timeInMillis));
        getTvRange().setText(h(dataList, exceptionList, isCelsius));
        getChart().setOnChartValueSelectedListener(new b(dataList, isCelsius, exceptionList, size));
        getChart().getAxisRight().setEnabled(false);
        getChart().setTempOrHumidityData(dataList, exceptionList, timeInMillis, this.timeZone, isCelsius);
        x(this, false, false, 2, null);
    }

    public static /* synthetic */ void x(TempHumidityLineChart tempHumidityLineChart, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        tempHumidityLineChart.w(z11, z12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(final float f11) {
        post(new Runnable() { // from class: com.tplink.iot.devices.ths.view.chart.j
            @Override // java.lang.Runnable
            public final void run() {
                TempHumidityLineChart.z(this.f41515a, f11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(TempHumidityLineChart this$0, float f11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (n00.a.d(this$0.getContext())) {
            this$0.getCvMarkerView().setTranslationX((Math.min(Math.max(f11 - (this$0.getCvMarkerView().getWidth() / 2.0f), 0.0f), this$0.getChart().getWidth() - this$0.getCvMarkerView().getWidth()) - this$0.getChart().getWidth()) + this$0.getCvMarkerView().getWidth());
        } else {
            this$0.getCvMarkerView().setTranslationX(Math.min(Math.max(f11 - (this$0.getCvMarkerView().getWidth() / 2.0f), 0.0f), this$0.getChart().getWidth() - this$0.getCvMarkerView().getWidth()));
        }
    }

    public final void A(TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        this.timeZone = timeZone;
        this.daySdf.setTimeZone(timeZone);
        this.monthSdf.setTimeZone(timeZone);
        this.realMonthSdf.setTimeZone(timeZone);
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

    public final Calendar e() {
        Calendar calendar = Calendar.getInstance(this.timeZone);
        calendar.setTimeInMillis(this.localTime);
        calendar.set(12, (calendar.get(12) / 15) * 15);
        kotlin.jvm.internal.j.g(calendar, "calendar");
        return calendar;
    }

    public final void f() {
        this.todayPoints = (getLatestQuarter().get(11) * 4) + (getLatestQuarter().get(12) / 15) + 1;
    }

    public final void g(boolean z11, boolean z12) {
        if (z11 == this.isCelsius) {
            return;
        }
        if (!this.tempList.isEmpty()) {
            if (this.isCelsius) {
                Object objClone = this.tempList.clone();
                kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
                ArrayList arrayList = (ArrayList) objClone;
                Object objClone2 = this.tempExceptionList.clone();
                kotlin.jvm.internal.j.f(objClone2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.Float>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Float> }");
                v(arrayList, (ArrayList) objClone2, this.localTime, Boolean.valueOf(z11));
            } else {
                ArrayList arrayList2 = new ArrayList(this.tempList);
                ArrayList arrayList3 = new ArrayList(this.tempExceptionList);
                int size = this.tempList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (!(this.tempList.get(i11).floatValue() == -1000.0f)) {
                        Float f11 = this.tempList.get(i11);
                        kotlin.jvm.internal.j.g(f11, "tempList[i]");
                        arrayList2.set(i11, Float.valueOf(rr.a.b(f11.floatValue())));
                        arrayList3.set(i11, Float.valueOf(this.tempExceptionList.get(i11).floatValue() / 1.8f));
                    }
                }
                v(arrayList2, arrayList3, this.localTime, Boolean.valueOf(z11));
            }
        }
        this.isCelsius = z11;
    }

    public final TempHumidityBaseChart getChart() {
        TempHumidityBaseChart tempHumidityBaseChart = this.chart;
        if (tempHumidityBaseChart != null) {
            return tempHumidityBaseChart;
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

    public final String m(int size, Entry entry) {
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
        if (u((int) entry.getX())) {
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

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev2) {
        if (kotlin.jvm.internal.j.c(this.hasHorizontalMove, Boolean.FALSE)) {
            return true;
        }
        return super.onInterceptTouchEvent(ev2);
    }

    public final <T extends Number> SpannableString p(List<? extends T> highList, List<? extends T> lowList, List<? extends T> highExceptionList, List<? extends T> lowExceptionList, Entry entry, Boolean isCelsius) {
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
        return k(rr.a.c(Float.valueOf(lowList.get((int) entry.getX()).floatValue())) + str, rr.a.c(Float.valueOf(t11.floatValue())) + str, !(lowExceptionList.get((int) entry.getX()).floatValue() == 0.0f), !(highExceptionList.get((int) entry.getX()).floatValue() == 0.0f));
    }

    public final <T extends Number> String q(List<? extends T> dataList, Entry entry, Boolean isCelsius) {
        kotlin.jvm.internal.j.h(dataList, "dataList");
        if (entry == null) {
            return "--";
        }
        T t11 = dataList.get((int) entry.getX());
        if (kotlin.jvm.internal.j.c(t11, Integer.valueOf(NotificationManagerCompat.IMPORTANCE_UNSPECIFIED))) {
            return "--";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(rr.a.c(Float.valueOf(t11.floatValue())));
        sb2.append(kotlin.jvm.internal.j.c(isCelsius, Boolean.TRUE) ? " ℃" : kotlin.jvm.internal.j.c(isCelsius, Boolean.FALSE) ? " ℉" : " %");
        return sb2.toString();
    }

    public final void r(Highlight highlight) {
        getChart().highlightValue(highlight, true);
    }

    public final void setCelsius(boolean z11) {
        this.isCelsius = z11;
    }

    public final void setChart(TempHumidityBaseChart tempHumidityBaseChart) {
        kotlin.jvm.internal.j.h(tempHumidityBaseChart, "<set-?>");
        this.chart = tempHumidityBaseChart;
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

    public final <T extends Number> void setHighAndLowData(ArrayList<T> highestList, ArrayList<T> lowestList, ArrayList<T> highestExceptionList, ArrayList<T> lowestExceptionList, long timeInMillis, Boolean isCelsius) {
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
                        T t11 = highestList.get(i11);
                        kotlin.jvm.internal.j.g(t11, "highestList[i]");
                        arrayList.set(i11, Float.valueOf(rr.a.a(t11.floatValue())));
                        arrayList3.set(i11, Float.valueOf(((Number) arrayList3.get(i11)).floatValue() * 1.8f));
                    }
                    if (((int) lowestList.get(i11).floatValue()) != -1000) {
                        T t12 = lowestList.get(i11);
                        kotlin.jvm.internal.j.g(t12, "lowestList[i]");
                        arrayList2.set(i11, Float.valueOf(rr.a.a(t12.floatValue())));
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
        getTvRange().setText(i(highestList, lowestList, highestExceptionList, lowestExceptionList, isCelsius));
        getTvPeriod().setText(j(highestList.size(), timeInMillis));
        getChart().setOnChartValueSelectedListener(new a(highestList, lowestList, highestExceptionList, lowestExceptionList, isCelsius, size));
        getChart().getAxisRight().setEnabled(false);
        getChart().setSingleTempOrHumidityData(highestList, lowestList, highestExceptionList, lowestExceptionList, timeInMillis, this.timeZone, isCelsius);
        x(this, false, false, 2, null);
    }

    public final void setHumidityData(ArrayList<THSHistoryDataDayBean> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Integer.valueOf(arrayList.get(i11).getHumidity()));
                arrayList3.add(Integer.valueOf(arrayList.get(i11).getHmdtException()));
            }
            v(arrayList2, arrayList3, ((THSHistoryDataDayBean) CollectionsKt___CollectionsKt.V(arrayList)).getTimeStamp() * ((long) 1000), null);
        }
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

    public final void setTemperatureData(ArrayList<THSHistoryDataDayBean> arrayList, String unit) {
        kotlin.jvm.internal.j.h(unit, "unit");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList2.add(Float.valueOf(arrayList.get(i11).getTemperature()));
                arrayList3.add(Float.valueOf(arrayList.get(i11).getTempException()));
            }
            v(arrayList2, arrayList3, ((long) 1000) * ((THSHistoryDataDayBean) CollectionsKt___CollectionsKt.V(arrayList)).getTimeStamp(), Boolean.valueOf(kotlin.jvm.internal.j.c(unit, EnumTemperatureUnit.CELSIUS.getValue())));
        }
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

    public final boolean u(int x11) {
        return 95 - x11 < this.todayPoints;
    }

    public final void w(boolean z11, boolean z12) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.j.h(context, "context");
        this.f41470p1 = new LinkedHashMap();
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
        this.redSpan = new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        this.todayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart$todayStr$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = this.this$0.getContext().getString(R.string.today);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.today)");
                return string;
            }
        });
        this.yesterdayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart$yesterdayStr$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = this.this$0.getContext().getString(R.string.yesterday);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.yesterday)");
                return string;
            }
        });
        s(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempHumidityLineChart(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f41470p1 = new LinkedHashMap();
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
        this.redSpan = new ForegroundColorSpan(ContextCompat.getColor(getContext(), R.color.common_iot_red));
        this.todayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart$todayStr$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = this.this$0.getContext().getString(R.string.today);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.today)");
                return string;
            }
        });
        this.yesterdayStr = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.devices.ths.view.chart.TempHumidityLineChart$yesterdayStr$2
            {
                super(0);
            }

            @Override // yf0.a
            public final String invoke() {
                String string = this.this$0.getContext().getString(R.string.yesterday);
                kotlin.jvm.internal.j.g(string, "context.getString(R.string.yesterday)");
                return string;
            }
        });
        s(context);
    }
}
