package com.tplink.iot.devices.trv.view;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.databinding.ActivityTrvTemperatureRecordBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.view.chart.TemperatureRecordChart;
import com.tplink.iot.devices.trv.viewmodel.TRVDetailViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.TRVTemperatureRecordsResult;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: TRVTemperatureRecordActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\bQ\u0010RJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002J(\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0003J\b\u0010\u0014\u001a\u00020\u0013H\u0002J \u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\u0012\u0010\u001e\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014J\b\u0010\u001f\u001a\u00020\u0004H\u0014J\b\u0010 \u001a\u00020\u0013H\u0016J\b\u0010!\u001a\u00020\u0004H\u0016J\b\u0010\"\u001a\u00020\u0004H\u0016J\b\u0010#\u001a\u00020\u0004H\u0016J\b\u0010$\u001a\u00020\u0004H\u0016J\u001c\u0010)\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016R\u001b\u0010/\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u00103R\u001b\u00109\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010;R\u0016\u0010?\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010;R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010N\u001a\u00020K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010P\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010;¨\u0006S"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVTemperatureRecordActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvTemperatureRecordBinding;", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lpf0/j;", "rh", "Ch", "Dh", "", "drawX", "xh", "", "nullContent", "yh", "xVal", "temp", "isCurrent", "showCard", "Eh", "", "sh", "Landroid/widget/TextView;", "view", "", "value", "unit", "zh", "wh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "getLayoutId", "setupDataBinding", "initView", "subscribeToViewModel", "onNothingSelected", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "onValueSelected", "Lcom/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel;", "a", "Lpf0/f;", "vh", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVDetailViewModel;", "mViewModel", "Lcom/tplink/iot/devices/trv/view/chart/TemperatureRecordChart;", "b", "th", "()Lcom/tplink/iot/devices/trv/view/chart/TemperatureRecordChart;", "mLineChart", "Landroidx/cardview/widget/CardView;", "c", "uh", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "d", "Z", "mTodayPageInit", "mYesterdayPageInit", "f", "mIs24HourFormat", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/TRVTemperatureRecordsResult;", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/result/TRVTemperatureRecordsResult;", "mTempRecordsResult", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "i", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "k", "I", "mTempOffset", "Ljava/util/TimeZone;", "o", "Ljava/util/TimeZone;", "mDeviceRegion", "p", "mIsShutdownMode", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVTemperatureRecordActivity extends IoTMVVMBaseActivity<ActivityTrvTemperatureRecordBinding> implements OnChartValueSelectedListener {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean mTodayPageInit;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mYesterdayPageInit;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mIs24HourFormat;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private TRVTemperatureRecordsResult mTempRecordsResult;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int mTempOffset;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TimeZone mDeviceRegion;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private boolean mIsShutdownMode;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f41679q = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVDetailViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVDetailViewModel invoke() {
            TRVTemperatureRecordActivity tRVTemperatureRecordActivity = this.this$0;
            return (TRVDetailViewModel) ((AndroidViewModel) new ViewModelProvider(tRVTemperatureRecordActivity, new IoTViewModelFactory(tRVTemperatureRecordActivity, tRVTemperatureRecordActivity.getMDeviceIdMD5())).get(TRVDetailViewModel.class));
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLineChart = kotlin.b.b(new yf0.a<TemperatureRecordChart>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity$mLineChart$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TemperatureRecordChart invoke() {
            TemperatureRecordChart temperatureRecordChart = this.this$0.getMBinding().f30403c;
            kotlin.jvm.internal.j.g(temperatureRecordChart, "mBinding.tempLineChart");
            return temperatureRecordChart;
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            return this.this$0.getMBinding().f30402b;
        }
    });

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    public TRVTemperatureRecordActivity() {
        TimeZone timeZone = TimeZone.getDefault();
        kotlin.jvm.internal.j.g(timeZone, "getDefault()");
        this.mDeviceRegion = timeZone;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ah(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ch() {
        yh(true);
        Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Dh() {
        List<Integer> yesterdayStatus;
        List<Integer> todayStatus;
        TRVTemperatureRecordsResult tRVTemperatureRecordsResult = this.mTempRecordsResult;
        if (tRVTemperatureRecordsResult == null) {
            return;
        }
        th().clear();
        th().setTemperatureUnit(this.mTempUnit);
        if (wh()) {
            List<Integer> today = tRVTemperatureRecordsResult.getToday();
            if (today == null || (todayStatus = tRVTemperatureRecordsResult.getTodayStatus()) == null) {
                return;
            }
            int iMin = Math.min(today.size(), todayStatus.size());
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < iMin; i11++) {
                if (today.get(i11).intValue() != -200) {
                    arrayList.add(new BarEntry(i11, today.get(i11).intValue(), todayStatus.get(i11)));
                }
            }
            th().g(arrayList, !this.mTodayPageInit);
            yh(false);
            this.mTodayPageInit = true;
            return;
        }
        List<Integer> yesterday = tRVTemperatureRecordsResult.getYesterday();
        if (yesterday == null || (yesterdayStatus = tRVTemperatureRecordsResult.getYesterdayStatus()) == null) {
            return;
        }
        int iMin2 = Math.min(yesterday.size(), yesterdayStatus.size());
        ArrayList arrayList2 = new ArrayList();
        for (int i12 = 0; i12 < iMin2; i12++) {
            if (yesterday.get(i12).intValue() != -200) {
                arrayList2.add(new BarEntry(i12, yesterday.get(i12).intValue(), yesterdayStatus.get(i12)));
            }
        }
        th().g(arrayList2, !this.mYesterdayPageInit);
        yh(false);
        this.mYesterdayPageInit = true;
    }

    @SuppressLint({"SimpleDateFormat"})
    private final void Eh(float f11, float f12, boolean z11, boolean z12) {
        String strValueOf;
        uh().setCardElevation(z12 ? com.tplink.iot.Utils.j.a(this, 4.0f) : 0.0f);
        if (z11 && this.mIsShutdownMode) {
            getMBinding().f30405e.setText("--");
        } else {
            int i11 = (int) f12;
            if (((float) i11) == f12) {
                strValueOf = String.valueOf(i11);
            } else {
                strValueOf = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f12)}, 1));
                kotlin.jvm.internal.j.g(strValueOf, "format(this, *args)");
            }
            TextView textView = getMBinding().f30405e;
            kotlin.jvm.internal.j.g(textView, "mBinding.tvTemperature");
            zh(textView, strValueOf, this.mTempUnit.getUnitText());
        }
        TRVTemperatureRecordsResult tRVTemperatureRecordsResult = this.mTempRecordsResult;
        if (tRVTemperatureRecordsResult == null) {
            return;
        }
        boolean z13 = this.mIs24HourFormat;
        String str = (z13 ? "H" : "h") + ":mm" + (z13 ? "" : " a") + ", MMM dd, yyyy";
        if (z11) {
            getMBinding().f30407g.setText(R.string.trv_current_temperature);
            getMBinding().f30406f.setText(e00.a.s(new Date(e00.a.t(tRVTemperatureRecordsResult.getLocalTime())), str, this.mDeviceRegion, null, 4, null));
            return;
        }
        getMBinding().f30407g.setText(R.string.trv_average_temperature);
        Calendar calendar = Calendar.getInstance(this.mDeviceRegion);
        calendar.setTime(new Date(e00.a.t(tRVTemperatureRecordsResult.getLocalTime())));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.add(12, ((int) f11) * 30);
        calendar.add(5, sh());
        TextView textView2 = getMBinding().f30406f;
        Date time = calendar.getTime();
        kotlin.jvm.internal.j.g(time, "calendar.time");
        textView2.setText(e00.a.s(time, str, this.mDeviceRegion, null, 4, null));
    }

    private final void rh() {
        boolean zU = com.tplink.libbaseui.base.utils.y.u(this);
        if (zU != this.mIs24HourFormat) {
            this.mIs24HourFormat = zU;
            if (th().getHighlighted() == null) {
                Dh();
                return;
            }
            TemperatureRecordChart temperatureRecordChartTh = th();
            Highlight[] highlighted = th().getHighlighted();
            temperatureRecordChartTh.highlightValue(highlighted != null ? (Highlight) kotlin.collections.m.v(highlighted, 0) : null, true);
        }
    }

    private final int sh() {
        return !wh() ? -1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final TemperatureRecordChart th() {
        return (TemperatureRecordChart) this.mLineChart.getValue();
    }

    private final CardView uh() {
        return (CardView) this.mMarkerView.getValue();
    }

    private final TRVDetailViewModel vh() {
        return (TRVDetailViewModel) this.mViewModel.getValue();
    }

    private final boolean wh() {
        return getMBinding().f30404d.getSelectedTabPosition() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xh(float f11) {
        uh().setTranslationX(Math.min(Math.max(f11 - (uh().getWidth() / 2.0f), 0.0f), th().getWidth() - uh().getWidth()));
    }

    private final void yh(boolean z11) {
        uh().setCardElevation(0.0f);
        uh().animate().translationX(0.0f).start();
        if (z11) {
            getMBinding().f30405e.setText("--");
            getMBinding().f30406f.setText("--");
        } else {
            TRVTemperatureRecordsResult tRVTemperatureRecordsResult = this.mTempRecordsResult;
            if (tRVTemperatureRecordsResult == null) {
                return;
            }
            Eh(-1.0f, tRVTemperatureRecordsResult.getCurrentTemp(), true, false);
        }
    }

    private final void zh(TextView textView, String str, String str2) {
        SpannableString spannableString = new SpannableString(str + ' ' + str2);
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(1.6f);
        StyleSpan styleSpan = new StyleSpan(1);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-13421773);
        spannableString.setSpan(relativeSizeSpan, 0, str.length(), 33);
        spannableString.setSpan(styleSpan, 0, str.length(), 33);
        spannableString.setSpan(foregroundColorSpan, 0, str.length(), 33);
        textView.setText(spannableString);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41679q.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41679q;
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
        return R.layout.activity_trv_temperature_record;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_temp_record);
        getMBinding().f30404d.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new a());
        th().setOnChartValueSelectedListener(this);
        th().setOnDrawHighlightLineListener(new yf0.l<Float, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity.initView.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Float f11) {
                invoke(f11.floatValue());
                return pf0.j.f86523a;
            }

            public final void invoke(float f11) {
                TRVTemperatureRecordActivity.this.xh(f11);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIs24HourFormat = com.tplink.libbaseui.base.utils.y.u(this);
        vh().f1();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        yh(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        rh();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry entry, Highlight highlight) {
        if (entry == null) {
            return;
        }
        Eh(entry.getX(), ag0.c.b(entry.getY()), false, true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<TRVTemperatureRecordsResult> liveDataG1 = vh().g1();
        final yf0.l<TRVTemperatureRecordsResult, pf0.j> lVar = new yf0.l<TRVTemperatureRecordsResult, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(TRVTemperatureRecordsResult tRVTemperatureRecordsResult) {
                invoke2(tRVTemperatureRecordsResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(TRVTemperatureRecordsResult tRVTemperatureRecordsResult) {
                TRVTemperatureRecordActivity.this.mTempRecordsResult = tRVTemperatureRecordsResult;
                TRVTemperatureRecordActivity.this.Dh();
            }
        };
        liveDataG1.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.x0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVTemperatureRecordActivity.Ah(lVar, obj);
            }
        });
        LiveData<IoTSubDevice> liveDataH1 = vh().h1();
        final yf0.l<IoTSubDevice, pf0.j> lVar2 = new yf0.l<IoTSubDevice, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(IoTSubDevice ioTSubDevice) {
                invoke2(ioTSubDevice);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(IoTSubDevice ioTSubDevice) {
                List<EnumTRVState> trvStates;
                boolean zContains = false;
                TRVTemperatureRecordActivity.this.mTempOffset = ioTSubDevice != null ? ioTSubDevice.getTempOffset() : 0;
                TRVTemperatureRecordActivity tRVTemperatureRecordActivity = TRVTemperatureRecordActivity.this;
                EnumTemperatureUnit enumTempUnit = ioTSubDevice != null ? ioTSubDevice.getEnumTempUnit() : null;
                if (enumTempUnit == null) {
                    enumTempUnit = EnumTemperatureUnit.CELSIUS;
                }
                tRVTemperatureRecordActivity.mTempUnit = enumTempUnit;
                TRVTemperatureRecordActivity tRVTemperatureRecordActivity2 = TRVTemperatureRecordActivity.this;
                if (ioTSubDevice != null && (trvStates = ioTSubDevice.getTrvStates()) != null) {
                    zContains = trvStates.contains(EnumTRVState.SHUTDOWN);
                }
                tRVTemperatureRecordActivity2.mIsShutdownMode = zContains;
                TRVTemperatureRecordActivity.this.Dh();
            }
        };
        liveDataH1.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.y0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVTemperatureRecordActivity.subscribeToViewModel$lambda$1(lVar2, obj);
            }
        });
        LiveData<BaseALIoTDevice> liveDataM = vh().M();
        final yf0.l<BaseALIoTDevice, pf0.j> lVar3 = new yf0.l<BaseALIoTDevice, pf0.j>() { // from class: com.tplink.iot.devices.trv.view.TRVTemperatureRecordActivity.subscribeToViewModel.3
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
                TRVTemperatureRecordActivity tRVTemperatureRecordActivity = TRVTemperatureRecordActivity.this;
                TimeZone timeZoneD = com.tplink.libbaseui.base.utils.z.d(baseALIoTDevice != null ? baseALIoTDevice.getDeviceRegion() : null);
                kotlin.jvm.internal.j.g(timeZoneD, "getDeviceTimeZone(it?.deviceRegion)");
                tRVTemperatureRecordActivity.mDeviceRegion = timeZoneD;
                TRVTemperatureRecordActivity.this.Dh();
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.devices.trv.view.z0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TRVTemperatureRecordActivity.Bh(lVar3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: TRVTemperatureRecordActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/trv/view/TRVTemperatureRecordActivity$a", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "Lpf0/j;", "onTabReselected", "onTabUnselected", "onTabSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a implements TabLayout.OnTabSelectedListener {
        a() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            TRVTemperatureRecordActivity.this.Ch();
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
    }
}
