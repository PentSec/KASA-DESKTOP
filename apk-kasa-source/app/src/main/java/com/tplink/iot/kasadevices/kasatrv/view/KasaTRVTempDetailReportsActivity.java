package com.tplink.iot.kasadevices.kasatrv.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.datepicker.HorizontalDatePicker2;
import com.tplink.iot.cloud.bean.thing.result.ChartEntryData;
import com.tplink.iot.cloud.bean.thing.result.DetailReports;
import com.tplink.iot.cloud.bean.thing.result.DetailReportsResult;
import com.tplink.iot.cloud.bean.thing.result.RequestParams;
import com.tplink.iot.cloud.bean.thing.result.Temp;
import com.tplink.iot.databinding.ActivityKasaTrvTempDetailReportsBinding;
import com.tplink.iot.databinding.LayoutTempReportMarkViewBinding;
import com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity;
import com.tplink.iot.kasadevices.kasatrv.view.chart.TempReportChart;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVTempRecordViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.FrostProtectionBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.TRVCacheDataBean;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import org.joda.time.DateTime;

/* JADX INFO: compiled from: KasaTRVTempDetailReportsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 z2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001{B\u0007¢\u0006\u0004\bx\u0010yJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002JD\u0010\u0015\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u0002J>\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u000bH\u0002J\u0018\u0010\u001b\u001a\u00020\u00062\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0002J\u0012\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010 \u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0010H\u0002J\b\u0010!\u001a\u00020\u0006H\u0002J\b\u0010\"\u001a\u00020\u0006H\u0002J\u0010\u0010%\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0002J\u001a\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020\bH\u0002J\b\u0010*\u001a\u00020\u000eH\u0016J\b\u0010+\u001a\u00020\u0006H\u0016J\b\u0010,\u001a\u00020\u0006H\u0016J\b\u0010-\u001a\u00020\u0006H\u0014J\b\u0010.\u001a\u00020\u0006H\u0014J\b\u0010/\u001a\u00020\u0006H\u0016J\"\u00104\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u000e2\u0006\u00101\u001a\u00020\u000e2\b\u00103\u001a\u0004\u0018\u000102H\u0014J\b\u00105\u001a\u00020\u0006H\u0016J\b\u00106\u001a\u00020\u0006H\u0014J\b\u00107\u001a\u00020\u0006H\u0016J\u001c\u0010:\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010#2\b\u00109\u001a\u0004\u0018\u000108H\u0016R\u001b\u0010@\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001b\u0010E\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010=\u001a\u0004\bC\u0010DR\u001b\u0010J\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010=\u001a\u0004\bH\u0010IR\u0014\u0010L\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010KR\u0014\u0010N\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010KR0\u0010U\u001a\u001e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020Q0Oj\u000e\u0012\u0004\u0012\u00020P\u0012\u0004\u0012\u00020Q`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0016\u0010X\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR0\u0010Z\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020Q0Oj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020Q`R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010TR\u0016\u0010]\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010`\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u0016\u0010f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010\\R\u0016\u0010h\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010WR\u0016\u0010j\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010WR\u001e\u0010o\u001a\n l*\u0004\u0018\u00010k0k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010q\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010\\R\u0016\u0010s\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010WR\u0014\u0010w\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006|"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVTempDetailReportsActivity;", "Lcom/tplink/iot/kasadevices/kasatrv/view/base/IoTMVVMAutoSizeBaseActivity;", "Lcom/tplink/iot/databinding/ActivityKasaTrvTempDetailReportsBinding;", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Ljava/util/Date;", "date", "Lpf0/j;", "ki", "", "forceRefresh", "li", "", "Lcom/tplink/iot/cloud/bean/thing/result/Temp;", "combineList", "", FirebaseAnalytics.Param.INDEX, "", "idx", "Lcom/github/mikephil/charting/data/BarEntry;", "targetTempEntryList", "insideTempEntryList", "Lh", "start", "end", "temp", "Nh", "eventList", "ni", "tempData", "Xh", "drawX", "drawY", "Zh", "ai", "Mh", "Lcom/github/mikephil/charting/data/Entry;", "e", "oi", "Lcom/tplink/iot/cloud/bean/thing/result/RequestParams;", "params", "showLoading", "Oh", "getLayoutId", "initView", "loadData", "onPause", "onDestroy", "setupDataBinding", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "subscribeToViewModel", "onResume", "onNothingSelected", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "onValueSelected", "Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVTempRecordViewModel;", "b", "Lpf0/f;", "Wh", "()Lcom/tplink/iot/kasadevices/kasatrv/viewmodel/TRVTempRecordViewModel;", "mViewModel", "Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart;", "c", "Uh", "()Lcom/tplink/iot/kasadevices/kasatrv/view/chart/TempReportChart;", "mLineChart", "Lcom/tplink/iot/databinding/LayoutTempReportMarkViewBinding;", "d", "Vh", "()Lcom/tplink/iot/databinding/LayoutTempReportMarkViewBinding;", "mMarkerView", "Ljava/util/Date;", "mTodayDate", "f", "mTimestampDate", "Ljava/util/HashMap;", "", "Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;", "Lkotlin/collections/HashMap;", "g", "Ljava/util/HashMap;", "mLocalCacheReport", "i", "Z", "mToggleFromUser", "k", "mReportCache", "o", "I", "mCurrentSelectIndex", "p", "Lcom/tplink/iot/cloud/bean/thing/result/DetailReportsResult;", "mDetailReports", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "q", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "r", "mFrostProtectTemp", "s", "mNeedGetFrostProtectTemp", "v", "mIs24HourFormat", "Ljava/util/TimeZone;", "kotlin.jvm.PlatformType", "w", "Ljava/util/TimeZone;", "mDeviceTimeZone", "x", "mLastRefreshIndex", "y", "isPlayAnim", "Ljava/lang/Runnable;", "z", "Ljava/lang/Runnable;", "mRefreshRunnable", "<init>", "()V", "B", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVTempDetailReportsActivity extends IoTMVVMAutoSizeBaseActivity<ActivityKasaTrvTempDetailReportsBinding> implements OnChartValueSelectedListener {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mToggleFromUser;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mCurrentSelectIndex;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DetailReportsResult mDetailReports;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean mIs24HourFormat;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean isPlayAnim;
    public Map<Integer, View> A = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVTempRecordViewModel>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVTempRecordViewModel invoke() {
            KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity = this.this$0;
            return (TRVTempRecordViewModel) ((AndroidViewModel) new ViewModelProvider(kasaTRVTempDetailReportsActivity, new IoTViewModelFactory(kasaTRVTempDetailReportsActivity, kasaTRVTempDetailReportsActivity.getMDeviceIdMD5())).get(TRVTempRecordViewModel.class));
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLineChart = kotlin.b.b(new yf0.a<TempReportChart>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity$mLineChart$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TempReportChart invoke() {
            TempReportChart tempReportChart = KasaTRVTempDetailReportsActivity.uh(this.this$0).f27902r;
            kotlin.jvm.internal.j.g(tempReportChart, "mBinding.tempLineChart");
            return tempReportChart;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<LayoutTempReportMarkViewBinding>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LayoutTempReportMarkViewBinding invoke() {
            return KasaTRVTempDetailReportsActivity.uh(this.this$0).f27894e;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Date mTodayDate = new Date();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Date mTimestampDate = new Date();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final HashMap<Long, DetailReportsResult> mLocalCacheReport = new HashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final HashMap<Integer, DetailReportsResult> mReportCache = new HashMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mFrostProtectTemp = 5;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean mNeedGetFrostProtectTemp = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private TimeZone mDeviceTimeZone = TimeZone.getDefault();

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int mLastRefreshIndex = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final Runnable mRefreshRunnable = new Runnable() { // from class: com.tplink.iot.kasadevices.kasatrv.view.a8
        @Override // java.lang.Runnable
        public final void run() {
            KasaTRVTempDetailReportsActivity.Yh(this.f43533a);
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaTRVTempDetailReportsActivity.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u0016\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u000f\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/view/KasaTRVTempDetailReportsActivity$a;", "", "Ljava/util/Date;", "date", "Ljava/util/TimeZone;", "timeZone", "", "b", "a", "Landroid/content/Context;", "context", "", "deviceIdMD5", "Lpf0/j;", "c", "PARAM_OFFSET", "Ljava/lang/String;", "", "REQUEST_CODE_GET_DATE_OFFSET", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final long a(Date date, TimeZone timeZone) {
            kotlin.jvm.internal.j.h(timeZone, "timeZone");
            if (date == null) {
                return 0L;
            }
            return com.tplink.libbaseui.base.utils.a0.e(DateTime.now().withMillis(date.getTime()).getMillis(), timeZone);
        }

        public final long b(Date date, TimeZone timeZone) {
            kotlin.jvm.internal.j.h(timeZone, "timeZone");
            if (date == null) {
                return 0L;
            }
            return com.tplink.libbaseui.base.utils.a0.g(DateTime.now().withMillis(date.getTime()).getMillis(), timeZone);
        }

        public final void c(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) KasaTRVTempDetailReportsActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            Long timestamp;
            Long timestamp2;
            Temp temp = (Temp) t11;
            long jLongValue = 0;
            Long lValueOf = Long.valueOf((temp == null || (timestamp2 = temp.getTimestamp()) == null) ? 0L : timestamp2.longValue());
            Temp temp2 = (Temp) t12;
            if (temp2 != null && (timestamp = temp2.getTimestamp()) != null) {
                jLongValue = timestamp.longValue();
            }
            return rf0.b.a(lValueOf, Long.valueOf(jLongValue));
        }
    }

    private final void Lh(List<Temp> list, int i11, float f11, List<BarEntry> list2, List<BarEntry> list3) {
        int i12;
        int i13 = 0;
        if (i11 <= 0) {
            if (i11 != 0 || f11 < 1.0f) {
                return;
            }
            Nh(0, (int) (f11 - 1), list.get(0), list2, list3);
            return;
        }
        Temp temp = list.get(i11 - 1);
        Long timestamp = temp != null ? temp.getTimestamp() : null;
        if (timestamp != null) {
            Long lValueOf = Long.valueOf(timestamp.longValue() * ((long) 1000));
            Calendar calendar = Calendar.getInstance(this.mDeviceTimeZone);
            this.mTimestampDate.setTime(lValueOf.longValue());
            calendar.setTime(this.mTimestampDate);
            calendar.set(11, 0);
            calendar.set(12, 0);
            calendar.set(13, 0);
            float fLongValue = (lValueOf.longValue() - calendar.getTimeInMillis()) / 900000.0f;
            if ((fLongValue == 0.0f) && i11 == list.size() - 1) {
                fLongValue = 96.0f;
            }
            if (((int) f11) - ((int) fLongValue) > 1) {
                float f12 = 1;
                i13 = (int) (fLongValue + f12);
                i12 = (int) (f11 - f12);
            } else {
                i12 = -1;
            }
            int i14 = i12;
            int i15 = i13;
            if (i14 - i15 >= 0) {
                Nh(i15, i14, temp, list2, list3);
            }
        }
    }

    private final void Mh() {
        boolean zU = com.tplink.libbaseui.base.utils.y.u(this);
        if (zU != this.mIs24HourFormat) {
            this.mIs24HourFormat = zU;
            mi(this, false, 1, null);
        }
    }

    private final void Nh(int i11, int i12, Temp temp, List<BarEntry> list, List<BarEntry> list2) {
        Number targetTemp;
        Number insideTemp;
        if (i11 > i12) {
            return;
        }
        while (true) {
            if (temp == null || (targetTemp = temp.getTargetTemp()) == null) {
                targetTemp = 0;
            }
            int iIntValue = targetTemp.intValue() / 10;
            if (temp == null || (insideTemp = temp.getInsideTemp()) == null) {
                insideTemp = 0;
            }
            float fIntValue = insideTemp.intValue() / 10.0f;
            ChartEntryData chartEntryData = new ChartEntryData(iIntValue, fIntValue, kotlin.collections.r.n(Temp.DEVICE_NO_DATA));
            float f11 = i11;
            list.add(new BarEntry(f11, iIntValue, chartEntryData));
            list2.add(new BarEntry(f11, fIntValue, chartEntryData));
            if (i11 == i12) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Oh(RequestParams requestParams, final boolean z11) {
        ze0.a aVarU = Wh().p(requestParams).u(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity$getDetailReports$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                if (z11) {
                    com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
                }
                KasaTRVTempDetailReportsActivity.uh(this).f27892c.setLoading(true);
            }
        };
        ze0.a aVarL = aVarU.o(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.b8
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVTempDetailReportsActivity.Qh(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.c8
            @Override // df0.a
            public final void run() {
                KasaTRVTempDetailReportsActivity.Rh();
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity$getDetailReports$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        aVarL.m(new df0.g() { // from class: com.tplink.iot.kasadevices.kasatrv.view.d8
            @Override // df0.g
            public final void accept(Object obj) {
                KasaTRVTempDetailReportsActivity.Sh(lVar2, obj);
            }
        }).k(new df0.a() { // from class: com.tplink.iot.kasadevices.kasatrv.view.e8
            @Override // df0.a
            public final void run() {
                KasaTRVTempDetailReportsActivity.Th(this.f43864a);
            }
        }).C();
    }

    static /* synthetic */ void Ph(KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity, RequestParams requestParams, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        kasaTRVTempDetailReportsActivity.Oh(requestParams, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh() {
        com.tplink.iot.Utils.extension.l.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Th(KasaTRVTempDetailReportsActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ((ActivityKasaTrvTempDetailReportsBinding) this$0.getMBinding()).f27892c.setLoading(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TempReportChart Uh() {
        return (TempReportChart) this.mLineChart.getValue();
    }

    private final LayoutTempReportMarkViewBinding Vh() {
        return (LayoutTempReportMarkViewBinding) this.mMarkerView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TRVTempRecordViewModel Wh() {
        return (TRVTempRecordViewModel) this.mViewModel.getValue();
    }

    private final boolean Xh(Temp tempData) {
        if ((tempData != null ? tempData.getInsideTemp() : null) == null || tempData.getTargetTemp() == null) {
            return true;
        }
        Number insideTemp = tempData.getInsideTemp();
        if (kotlin.jvm.internal.j.b(insideTemp != null ? Float.valueOf(insideTemp.floatValue()) : null, -2000.0f)) {
            return true;
        }
        Number targetTemp = tempData.getTargetTemp();
        return kotlin.jvm.internal.j.b(targetTemp != null ? Float.valueOf(targetTemp.floatValue()) : null, -2000.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void Yh(KasaTRVTempDetailReportsActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.li(true);
        ((ActivityKasaTrvTempDetailReportsBinding) this$0.getMBinding()).f27892c.setLoading(false);
        this$0.isPlayAnim = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Zh(float f11, float f12) {
        Vh().getRoot().setTranslationX(Math.min(Math.max(f11 - (Vh().getRoot().getWidth() / 2.0f), 0.0f), Uh().getWidth() - Vh().getRoot().getWidth()));
        Vh().getRoot().setTranslationY(f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ai() {
        pf0.j jVar;
        DetailReports data;
        DetailReports data2;
        FrostProtectionBean value = Wh().s().getValue();
        if (value != null) {
            this.mNeedGetFrostProtectTemp = false;
            this.mFrostProtectTemp = value.getMinTemp();
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            Wh().r();
        }
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(getMDeviceIdMD5());
        TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(baseALIoTDeviceW0 != null ? baseALIoTDeviceW0.getDeviceRegion() : null);
        this.mDeviceTimeZone = timeZoneD;
        Calendar calendar = Calendar.getInstance(timeZoneD);
        for (int i11 = 1; i11 < 30; i11++) {
            calendar.add(5, -1);
            Companion companion = INSTANCE;
            Date time = calendar.getTime();
            TimeZone mDeviceTimeZone = this.mDeviceTimeZone;
            kotlin.jvm.internal.j.g(mDeviceTimeZone, "mDeviceTimeZone");
            DetailReportsResult detailReportsResult = this.mLocalCacheReport.get(Long.valueOf(companion.b(time, mDeviceTimeZone)));
            if (detailReportsResult != null && (data2 = detailReportsResult.getData()) != null) {
                data2.setStartIndex(Integer.valueOf(i11));
            }
        }
        HashMap<Long, DetailReportsResult> map = this.mLocalCacheReport;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Long, DetailReportsResult> entry : map.entrySet()) {
            long jLongValue = entry.getKey().longValue();
            Companion companion2 = INSTANCE;
            Date time2 = calendar.getTime();
            TimeZone mDeviceTimeZone2 = this.mDeviceTimeZone;
            kotlin.jvm.internal.j.g(mDeviceTimeZone2, "mDeviceTimeZone");
            if (jLongValue > companion2.b(time2, mDeviceTimeZone2)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        this.mLocalCacheReport.clear();
        this.mLocalCacheReport.putAll(linkedHashMap);
        HashMap<Long, DetailReportsResult> map2 = this.mLocalCacheReport;
        Companion companion3 = INSTANCE;
        Date date = this.mTodayDate;
        TimeZone mDeviceTimeZone3 = this.mDeviceTimeZone;
        kotlin.jvm.internal.j.g(mDeviceTimeZone3, "mDeviceTimeZone");
        DetailReportsResult detailReportsResult2 = map2.get(Long.valueOf(companion3.b(date, mDeviceTimeZone3)));
        if (((detailReportsResult2 == null || (data = detailReportsResult2.getData()) == null) ? null : data.getReportList()) == null) {
            Oh(new RequestParams(Integer.valueOf(this.mCurrentSelectIndex), Long.valueOf(System.currentTimeMillis())), true);
            return;
        }
        TempReportChart tempReportChartUh = Uh();
        TimeZone mDeviceTimeZone4 = this.mDeviceTimeZone;
        kotlin.jvm.internal.j.g(mDeviceTimeZone4, "mDeviceTimeZone");
        tempReportChartUh.setDeviceTimeZone(mDeviceTimeZone4);
        Wh().q().postValue(detailReportsResult2);
        com.tplink.iot.Utils.extension.l.j();
        Ph(this, new RequestParams(Integer.valueOf(this.mCurrentSelectIndex), Long.valueOf(System.currentTimeMillis())), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(KasaTRVTempDetailReportsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ci(KasaTRVTempDetailReportsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        Intent intent = new Intent(this$0, (Class<?>) KasaTRVTempOverallReportsActivity.class);
        intent.putExtra("device_id_md5", this$0.getMDeviceIdMD5());
        this$0.startActivityForResult(intent, 200);
        f00.g.r(this$0.getMDeviceIdMD5());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void di(KasaTRVTempDetailReportsActivity this$0, ActivityKasaTrvTempDetailReportsBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        Calendar calendar = Calendar.getInstance(this$0.mDeviceTimeZone);
        calendar.add(5, -29);
        if (HorizontalDatePicker2.j(calendar.getTime(), this_run.f27892c.getCurrentSelectDate())) {
            return;
        }
        Calendar calendar2 = Calendar.getInstance(this$0.mDeviceTimeZone);
        calendar2.setTime(this_run.f27892c.getCurrentSelectDate());
        calendar2.add(5, -1);
        this_run.f27892c.setCurrentSelectDate(calendar2.getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ei(KasaTRVTempDetailReportsActivity this$0, ActivityKasaTrvTempDetailReportsBinding this_run, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_run, "$this_run");
        if (HorizontalDatePicker2.j(this$0.mTodayDate, this_run.f27892c.getCurrentSelectDate())) {
            return;
        }
        Calendar calendar = Calendar.getInstance(this$0.mDeviceTimeZone);
        calendar.setTime(this_run.f27892c.getCurrentSelectDate());
        calendar.add(5, 1);
        this_run.f27892c.setCurrentSelectDate(calendar.getTime());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(KasaTRVTempDetailReportsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TempReportChart tempReportChartUh = this$0.Uh();
        if (tempReportChartUh != null) {
            tempReportChartUh.highlightValue((Highlight) null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(KasaTRVTempDetailReportsActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        TempReportChart tempReportChartUh = this$0.Uh();
        if (tempReportChartUh != null) {
            tempReportChartUh.highlightValue((Highlight) null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ii(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ji(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void ki(Date date) {
        if (date == null) {
            return;
        }
        if (HorizontalDatePicker2.j(date, this.mTodayDate)) {
            ActivityKasaTrvTempDetailReportsBinding activityKasaTrvTempDetailReportsBinding = (ActivityKasaTrvTempDetailReportsBinding) getMBinding();
            activityKasaTrvTempDetailReportsBinding.f27897i.setTextColor(ContextCompat.getColor(this, R.color.color_B4B4B4));
            activityKasaTrvTempDetailReportsBinding.f27895f.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_right_gray_arrow));
        } else {
            ActivityKasaTrvTempDetailReportsBinding activityKasaTrvTempDetailReportsBinding2 = (ActivityKasaTrvTempDetailReportsBinding) getMBinding();
            activityKasaTrvTempDetailReportsBinding2.f27897i.setTextColor(ContextCompat.getColor(this, R.color.color_00CCB4));
            activityKasaTrvTempDetailReportsBinding2.f27895f.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_right_green_arrow));
        }
        Calendar calendar = Calendar.getInstance(this.mDeviceTimeZone);
        calendar.add(5, -29);
        if (HorizontalDatePicker2.j(date, calendar.getTime())) {
            ActivityKasaTrvTempDetailReportsBinding activityKasaTrvTempDetailReportsBinding3 = (ActivityKasaTrvTempDetailReportsBinding) getMBinding();
            activityKasaTrvTempDetailReportsBinding3.f27901q.setTextColor(ContextCompat.getColor(this, R.color.color_B4B4B4));
            activityKasaTrvTempDetailReportsBinding3.f27899o.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_trv_left_gray_arrow));
        } else {
            ActivityKasaTrvTempDetailReportsBinding activityKasaTrvTempDetailReportsBinding4 = (ActivityKasaTrvTempDetailReportsBinding) getMBinding();
            activityKasaTrvTempDetailReportsBinding4.f27901q.setTextColor(ContextCompat.getColor(this, R.color.color_00CCB4));
            activityKasaTrvTempDetailReportsBinding4.f27899o.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_trv_left_green_arrow));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void li(boolean r24) {
        /*
            Method dump skipped, instruction units count: 876
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.li(boolean):void");
    }

    static /* synthetic */ void mi(KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        kasaTRVTempDetailReportsActivity.li(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002b A[EDGE_INSN: B:22:0x002b->B:16:0x002b BREAK  A[LOOP:0: B:3:0x0006->B:25:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:3:0x0006->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ni(java.util.List<com.tplink.iot.cloud.bean.thing.result.Temp> r5) {
        /*
            r4 = this;
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L6:
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 == 0) goto L2a
            java.lang.Object r0 = r5.next()
            r2 = r0
            com.tplink.iot.cloud.bean.thing.result.Temp r2 = (com.tplink.iot.cloud.bean.thing.result.Temp) r2
            if (r2 == 0) goto L26
            java.util.List r2 = r2.getDeviceState()
            if (r2 == 0) goto L26
            java.lang.String r3 = "window_open"
            boolean r2 = r2.contains(r3)
            r3 = 1
            if (r2 != r3) goto L26
            goto L27
        L26:
            r3 = r1
        L27:
            if (r3 == 0) goto L6
            goto L2b
        L2a:
            r0 = 0
        L2b:
            com.tplink.iot.cloud.bean.thing.result.Temp r0 = (com.tplink.iot.cloud.bean.thing.result.Temp) r0
            if (r0 == 0) goto L3b
            androidx.databinding.ViewDataBinding r5 = r4.getMBinding()
            com.tplink.iot.databinding.ActivityKasaTrvTempDetailReportsBinding r5 = (com.tplink.iot.databinding.ActivityKasaTrvTempDetailReportsBinding) r5
            android.widget.LinearLayout r5 = r5.f27898k
            r5.setVisibility(r1)
            goto L48
        L3b:
            androidx.databinding.ViewDataBinding r5 = r4.getMBinding()
            com.tplink.iot.databinding.ActivityKasaTrvTempDetailReportsBinding r5 = (com.tplink.iot.databinding.ActivityKasaTrvTempDetailReportsBinding) r5
            android.widget.LinearLayout r5 = r5.f27898k
            r0 = 8
            r5.setVisibility(r0)
        L48:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.ni(java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void oi(Entry entry) {
        com.tplink.libbaseui.base.utils.h0.d(this, 1L);
        Object data = entry.getData();
        kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.thing.result.ChartEntryData");
        ChartEntryData chartEntryData = (ChartEntryData) data;
        LayoutTempReportMarkViewBinding layoutTempReportMarkViewBinding = ((ActivityKasaTrvTempDetailReportsBinding) getMBinding()).f27894e;
        layoutTempReportMarkViewBinding.f38207i.setText(Uh().getXAxis().getValueFormatter().getFormattedValue(entry.getX()));
        List<String> deviceState = chartEntryData.getDeviceState();
        if (deviceState.contains(Temp.DEVICE_NO_DATA)) {
            TextViewPlus textViewPlus = layoutTempReportMarkViewBinding.f38202c;
            if (textViewPlus != null) {
                textViewPlus.setVisibility(8);
            }
            TextViewPlus textViewPlus2 = layoutTempReportMarkViewBinding.f38203d;
            if (textViewPlus2 != null) {
                textViewPlus2.setVisibility(8);
            }
            ImageView imageView = layoutTempReportMarkViewBinding.f38204e;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            TextViewPlus textViewPlus3 = layoutTempReportMarkViewBinding.f38206g;
            if (textViewPlus3 != null) {
                textViewPlus3.setVisibility(8);
            }
            layoutTempReportMarkViewBinding.f38201b.setVisibility(8);
            if (deviceState.contains(Temp.DEVICE_NO_DATA)) {
                TextViewPlus textViewPlus4 = layoutTempReportMarkViewBinding.f38200a;
                if (textViewPlus4 != null) {
                    textViewPlus4.setText(getString(R.string.setting_no_data));
                }
            } else {
                TextViewPlus textViewPlus5 = layoutTempReportMarkViewBinding.f38200a;
                if (textViewPlus5 != null) {
                    textViewPlus5.setText(getString(R.string.trv_device_offline_no_data));
                }
            }
            TextViewPlus textViewPlus6 = layoutTempReportMarkViewBinding.f38200a;
            if (textViewPlus6 == null) {
                return;
            }
            textViewPlus6.setVisibility(0);
            return;
        }
        TextViewPlus textViewPlus7 = layoutTempReportMarkViewBinding.f38202c;
        if (textViewPlus7 != null) {
            textViewPlus7.setVisibility(0);
        }
        TextViewPlus textViewPlus8 = layoutTempReportMarkViewBinding.f38203d;
        if (textViewPlus8 != null) {
            textViewPlus8.setVisibility(0);
        }
        ImageView imageView2 = layoutTempReportMarkViewBinding.f38204e;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        TextViewPlus textViewPlus9 = layoutTempReportMarkViewBinding.f38206g;
        if (textViewPlus9 != null) {
            textViewPlus9.setVisibility(0);
        }
        layoutTempReportMarkViewBinding.f38201b.setVisibility(8);
        TextViewPlus textViewPlus10 = layoutTempReportMarkViewBinding.f38200a;
        if (textViewPlus10 != null) {
            textViewPlus10.setVisibility(8);
        }
        TextViewPlus textViewPlus11 = layoutTempReportMarkViewBinding.f38202c;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(chartEntryData.getInsideTemp())}, 1));
        kotlin.jvm.internal.j.g(str, "format(this, *args)");
        textViewPlus11.setText(str);
        layoutTempReportMarkViewBinding.f38203d.setText(this.mTempUnit.getUnitText());
        if ((!deviceState.contains(EnumTRVState.TRV_HEATING) && !deviceState.contains("unknown")) || deviceState.contains(Temp.DEVICE_NOT_HEATING) || deviceState.contains(EnumTRVState.TRV_FROST_PROTECTION)) {
            layoutTempReportMarkViewBinding.f38204e.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_trv_report_device_offline));
            if (deviceState.contains(EnumTRVState.TRV_FROST_PROTECTION)) {
                layoutTempReportMarkViewBinding.f38206g.setText(getString(R.string.trv_device_off));
            } else {
                layoutTempReportMarkViewBinding.f38206g.setText(tr.a.d(chartEntryData.getTargetTemp(), this.mTempUnit));
            }
        } else {
            layoutTempReportMarkViewBinding.f38204e.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.ic_trv_report_heating));
            layoutTempReportMarkViewBinding.f38206g.setText(tr.a.d(chartEntryData.getTargetTemp(), this.mTempUnit));
        }
        if (deviceState.contains(EnumTRVState.TRV_WINDOW_OPEN)) {
            layoutTempReportMarkViewBinding.f38201b.setVisibility(0);
        } else {
            layoutTempReportMarkViewBinding.f38201b.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$23(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ ActivityKasaTrvTempDetailReportsBinding uh(KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity) {
        return (ActivityKasaTrvTempDetailReportsBinding) kasaTRVTempDetailReportsActivity.getMBinding();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.A.clear();
    }

    @Override // com.tplink.iot.kasadevices.kasatrv.view.base.IoTMVVMAutoSizeBaseActivity, com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.A;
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

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_kasa_trv_temp_detail_reports;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        Uh().setOnChartValueSelectedListener(this);
        Uh().setOnDrawHighlightLineListener(new yf0.p<Float, Float, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.initView.1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Float f11, Float f12) {
                invoke(f11.floatValue(), f12.floatValue());
                return pf0.j.f86523a;
            }

            public final void invoke(float f11, float f12) {
                KasaTRVTempDetailReportsActivity.this.Zh(f11, f12);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
        Wh().y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        Bundle extras;
        super.onActivityResult(i11, i12, intent);
        if (i11 == 200) {
            int i13 = (intent == null || (extras = intent.getExtras()) == null) ? 0 : extras.getInt("offset");
            if (this.mDetailReports != null) {
                Calendar calendar = Calendar.getInstance(this.mDeviceTimeZone);
                calendar.setTime(this.mTodayDate);
                calendar.add(5, -i13);
                ((ActivityKasaTrvTempDetailReportsBinding) getMBinding()).f27892c.setCurrentSelectDate(calendar.getTime());
            }
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Wh().q().postValue(null);
        Wh().t().postValue(null);
        this.mHandler.removeCallbacks(this.mRefreshRunnable);
        super.onDestroy();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        Vh().getRoot().setVisibility(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        Wh().z(this.mLocalCacheReport);
        super.onPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Mh();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry entry, Highlight highlight) {
        if (entry == null) {
            return;
        }
        Vh().getRoot().setVisibility(0);
        oi(entry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        this.mIs24HourFormat = com.tplink.libbaseui.base.utils.y.u(this);
        final ActivityKasaTrvTempDetailReportsBinding activityKasaTrvTempDetailReportsBinding = (ActivityKasaTrvTempDetailReportsBinding) getMBinding();
        activityKasaTrvTempDetailReportsBinding.setVariable(BR.f785vm, Wh());
        activityKasaTrvTempDetailReportsBinding.f27903s.f38320a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.i8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempDetailReportsActivity.bi(this.f43912a, view);
            }
        });
        activityKasaTrvTempDetailReportsBinding.f27903s.f38321b.setText(getString(R.string.trv_report));
        activityKasaTrvTempDetailReportsBinding.f27903s.f38322c.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.j8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempDetailReportsActivity.ci(this.f43924a, view);
            }
        });
        activityKasaTrvTempDetailReportsBinding.f27892c.setDatePickerSelectListener(new b(activityKasaTrvTempDetailReportsBinding));
        activityKasaTrvTempDetailReportsBinding.f27900p.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.k8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempDetailReportsActivity.di(this.f43935a, activityKasaTrvTempDetailReportsBinding, view);
            }
        });
        activityKasaTrvTempDetailReportsBinding.f27896g.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.l8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempDetailReportsActivity.ei(this.f43946a, activityKasaTrvTempDetailReportsBinding, view);
            }
        });
        activityKasaTrvTempDetailReportsBinding.f27893d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.m8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempDetailReportsActivity.fi(this.f43957a, view);
            }
        });
        activityKasaTrvTempDetailReportsBinding.f27890a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.kasatrv.view.n8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                KasaTRVTempDetailReportsActivity.gi(this.f43967a, view);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<BaseALIoTDevice> liveDataO = Wh().o();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(BaseALIoTDevice baseALIoTDevice) {
                invoke2(baseALIoTDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(BaseALIoTDevice baseALIoTDevice) {
                KasaTRVTempDetailReportsActivity.this.mDeviceTimeZone = com.tplink.libbaseui.base.utils.z.d(baseALIoTDevice != null ? baseALIoTDevice.getDeviceRegion() : null);
                TempReportChart tempReportChartUh = KasaTRVTempDetailReportsActivity.this.Uh();
                TimeZone mDeviceTimeZone = KasaTRVTempDetailReportsActivity.this.mDeviceTimeZone;
                kotlin.jvm.internal.j.g(mDeviceTimeZone, "mDeviceTimeZone");
                tempReportChartUh.setDeviceTimeZone(mDeviceTimeZone);
            }
        };
        liveDataO.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.z7
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTempDetailReportsActivity.subscribeToViewModel$lambda$23(lVar, obj);
            }
        });
        MutableLiveData<DetailReportsResult> mutableLiveDataQ = Wh().q();
        final yf0.l<DetailReportsResult, pf0.j> lVar2 = new yf0.l<DetailReportsResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DetailReportsResult detailReportsResult) {
                invoke2(detailReportsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DetailReportsResult detailReportsResult) {
                DetailReports data;
                KasaTRVTempDetailReportsActivity.this.mDetailReports = detailReportsResult;
                if (((detailReportsResult == null || (data = detailReportsResult.getData()) == null) ? null : data.getReportList()) != null) {
                    Companion companion = KasaTRVTempDetailReportsActivity.INSTANCE;
                    Date currentSelectDate = KasaTRVTempDetailReportsActivity.uh(KasaTRVTempDetailReportsActivity.this).f27892c.getCurrentSelectDate();
                    TimeZone mDeviceTimeZone = KasaTRVTempDetailReportsActivity.this.mDeviceTimeZone;
                    kotlin.jvm.internal.j.g(mDeviceTimeZone, "mDeviceTimeZone");
                    long jB = companion.b(currentSelectDate, mDeviceTimeZone);
                    Integer startIndex = detailReportsResult.getData().getStartIndex();
                    int i11 = KasaTRVTempDetailReportsActivity.this.mCurrentSelectIndex;
                    if (startIndex != null && startIndex.intValue() == i11) {
                        KasaTRVTempDetailReportsActivity.this.mReportCache.put(Integer.valueOf(KasaTRVTempDetailReportsActivity.this.mCurrentSelectIndex), detailReportsResult);
                        KasaTRVTempDetailReportsActivity.this.mLocalCacheReport.put(Long.valueOf(jB), detailReportsResult);
                    } else {
                        KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity = KasaTRVTempDetailReportsActivity.this;
                        DetailReportsResult detailReportsResult2 = (DetailReportsResult) kasaTRVTempDetailReportsActivity.mReportCache.get(Integer.valueOf(KasaTRVTempDetailReportsActivity.this.mCurrentSelectIndex));
                        if (detailReportsResult2 == null) {
                            detailReportsResult2 = (DetailReportsResult) KasaTRVTempDetailReportsActivity.this.mLocalCacheReport.get(Long.valueOf(jB));
                        }
                        kasaTRVTempDetailReportsActivity.mDetailReports = detailReportsResult2;
                    }
                }
                KasaTRVTempDetailReportsActivity.mi(KasaTRVTempDetailReportsActivity.this, false, 1, null);
            }
        };
        mutableLiveDataQ.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.f8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTempDetailReportsActivity.hi(lVar2, obj);
            }
        });
        LiveData<FrostProtectionBean> liveDataS = Wh().s();
        final yf0.l<FrostProtectionBean, pf0.j> lVar3 = new yf0.l<FrostProtectionBean, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(FrostProtectionBean frostProtectionBean) {
                invoke2(frostProtectionBean);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FrostProtectionBean frostProtectionBean) {
                KasaTRVTempDetailReportsActivity.this.mNeedGetFrostProtectTemp = false;
                KasaTRVTempDetailReportsActivity.this.mFrostProtectTemp = frostProtectionBean != null ? frostProtectionBean.getMinTemp() : 5;
            }
        };
        liveDataS.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.g8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTempDetailReportsActivity.ii(lVar3, obj);
            }
        });
        MutableLiveData<List<TRVCacheDataBean>> mutableLiveDataT = Wh().t();
        final yf0.l<List<? extends TRVCacheDataBean>, pf0.j> lVar4 = new yf0.l<List<? extends TRVCacheDataBean>, pf0.j>() { // from class: com.tplink.iot.kasadevices.kasatrv.view.KasaTRVTempDetailReportsActivity.subscribeToViewModel.4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends TRVCacheDataBean> list) {
                invoke2((List<TRVCacheDataBean>) list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<TRVCacheDataBean> list) {
                if (list != null) {
                    KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity = KasaTRVTempDetailReportsActivity.this;
                    for (TRVCacheDataBean tRVCacheDataBean : list) {
                        kasaTRVTempDetailReportsActivity.mLocalCacheReport.put(Long.valueOf(tRVCacheDataBean.getDate()), tRVCacheDataBean.getDetailReports());
                    }
                    kasaTRVTempDetailReportsActivity.ai();
                }
            }
        };
        mutableLiveDataT.observe(this, new Observer() { // from class: com.tplink.iot.kasadevices.kasatrv.view.h8
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                KasaTRVTempDetailReportsActivity.ji(lVar4, obj);
            }
        });
    }

    /* JADX INFO: compiled from: KasaTRVTempDetailReportsActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/kasadevices/kasatrv/view/KasaTRVTempDetailReportsActivity$b", "Lcom/tplink/hellotp/ui/datepicker/HorizontalDatePicker2$c;", "Ljava/util/Date;", "date", "Lpf0/j;", "S1", "W1", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements HorizontalDatePicker2.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ActivityKasaTrvTempDetailReportsBinding f43484b;

        b(ActivityKasaTrvTempDetailReportsBinding activityKasaTrvTempDetailReportsBinding) {
            this.f43484b = activityKasaTrvTempDetailReportsBinding;
        }

        @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker2.c
        public void S1(Date date) {
            DetailReports data;
            DetailReports data2;
            KasaTRVTempDetailReportsActivity.this.ki(date);
            KasaTRVTempDetailReportsActivity.this.mToggleFromUser = true;
            KasaTRVTempDetailReportsActivity.this.mCurrentSelectIndex = this.f43484b.f27892c.f(date);
            DetailReportsResult detailReportsResult = (DetailReportsResult) KasaTRVTempDetailReportsActivity.this.mReportCache.get(Integer.valueOf(KasaTRVTempDetailReportsActivity.this.mCurrentSelectIndex));
            HashMap map = KasaTRVTempDetailReportsActivity.this.mLocalCacheReport;
            Companion companion = KasaTRVTempDetailReportsActivity.INSTANCE;
            TimeZone mDeviceTimeZone = KasaTRVTempDetailReportsActivity.this.mDeviceTimeZone;
            kotlin.jvm.internal.j.g(mDeviceTimeZone, "mDeviceTimeZone");
            DetailReportsResult detailReportsResult2 = (DetailReportsResult) map.get(Long.valueOf(companion.b(date, mDeviceTimeZone)));
            if (((detailReportsResult == null || (data2 = detailReportsResult.getData()) == null) ? null : data2.getReportList()) != null) {
                KasaTRVTempDetailReportsActivity.this.Wh().q().postValue(detailReportsResult);
                return;
            }
            if (((detailReportsResult2 == null || (data = detailReportsResult2.getData()) == null) ? null : data.getReportList()) == null) {
                KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity = KasaTRVTempDetailReportsActivity.this;
                kasaTRVTempDetailReportsActivity.Oh(new RequestParams(Integer.valueOf(kasaTRVTempDetailReportsActivity.mCurrentSelectIndex), Long.valueOf(System.currentTimeMillis())), true);
                return;
            }
            KasaTRVTempDetailReportsActivity.this.Wh().q().postValue(detailReportsResult2);
            long timestamp = detailReportsResult2.getTimestamp() * ((long) 1000);
            TimeZone mDeviceTimeZone2 = KasaTRVTempDetailReportsActivity.this.mDeviceTimeZone;
            kotlin.jvm.internal.j.g(mDeviceTimeZone2, "mDeviceTimeZone");
            if (timestamp < companion.a(date, mDeviceTimeZone2)) {
                KasaTRVTempDetailReportsActivity kasaTRVTempDetailReportsActivity2 = KasaTRVTempDetailReportsActivity.this;
                KasaTRVTempDetailReportsActivity.Ph(kasaTRVTempDetailReportsActivity2, new RequestParams(Integer.valueOf(kasaTRVTempDetailReportsActivity2.mCurrentSelectIndex), Long.valueOf(System.currentTimeMillis())), false, 2, null);
            }
        }

        @Override // com.tplink.hellotp.ui.datepicker.HorizontalDatePicker2.c
        public void W1(Date date) {
        }
    }
}
