package com.tplink.iot.view.iotplug.energymonitor;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.databinding.ActivityPlugPowerStatisticBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChart;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyUsageResult;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PlugPowerStatisticActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002:\u0003+/3B\u0007¢\u0006\u0004\bP\u0010QJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J(\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0003J \u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0002J\b\u0010 \u001a\u00020\u0003H\u0002J\u0012\u0010#\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014J\b\u0010$\u001a\u00020\u0003H\u0014J\u001c\u0010)\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010%2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016J\b\u0010*\u001a\u00020\u0003H\u0016R\u0016\u0010-\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u001b\u00107\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001b\u0010<\u001a\u0002088BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u00104\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u00104\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u00104\u001a\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010K\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010JR\u0016\u0010O\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010J¨\u0006R"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugPowerStatisticActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lpf0/j;", "initData", "initView", "oh", "subscribeToViewModel", "jh", "wh", "xh", "", "inPower", "", "sh", "drawX", "rh", "", "nullContent", "th", "xVal", "power", "isCurrent", "showCard", "yh", "Landroid/widget/TextView;", "view", "", "value", "unit", "uh", "ph", "qh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "onValueSelected", "onNothingSelected", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityPlugPowerStatisticBinding;", "b", "Lcom/tplink/iot/databinding/ActivityPlugPowerStatisticBinding;", "mViewBinding", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChart;", "c", "Lpf0/f;", "kh", "()Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChart;", "mLineChart", "Landroidx/cardview/widget/CardView;", "d", "lh", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "nh", "()Ljava/lang/String;", "unitW", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "f", "mh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "mEnergyUsageResult", "i", "Z", "m24hPageInit", "k", "m7dPageInit", "o", "mIs24HourFormat", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PlugPowerStatisticActivity extends BaseActivity implements OnChartValueSelectedListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityPlugPowerStatisticBinding mViewBinding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private EnergyUsageResult mEnergyUsageResult;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean m24hPageInit;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean m7dPageInit;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean mIs24HourFormat;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f51218p = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mLineChart = kotlin.b.b(new yf0.a<PowerLineChart>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugPowerStatisticActivity$mLineChart$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PowerLineChart invoke() {
            ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding = this.this$0.mViewBinding;
            if (activityPlugPowerStatisticBinding == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
                activityPlugPowerStatisticBinding = null;
            }
            return activityPlugPowerStatisticBinding.f28749b;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugPowerStatisticActivity$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding = this.this$0.mViewBinding;
            if (activityPlugPowerStatisticBinding == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
                activityPlugPowerStatisticBinding = null;
            }
            return activityPlugPowerStatisticBinding.f28750c;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f unitW = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugPowerStatisticActivity$unitW$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            String string = this.this$0.getString(R.string.power_unit_W);
            kotlin.jvm.internal.j.g(string, "getString(R.string.power_unit_W)");
            return string;
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugPowerStatisticActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            PlugPowerStatisticActivity plugPowerStatisticActivity = this.this$0;
            PlugPowerStatisticActivity plugPowerStatisticActivity2 = this.this$0;
            return (PlugEnergyMonitorViewModel) new ViewModelProvider(plugPowerStatisticActivity, new IoTViewModelFactory(plugPowerStatisticActivity2, plugPowerStatisticActivity2.mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class);
        }
    });

    /* JADX INFO: compiled from: PlugPowerStatisticActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugPowerStatisticActivity$a;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class a extends ValueFormatter {
        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        public String getFormattedValue(float value) {
            if (value <= 0.0f) {
                return "";
            }
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(value)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
            return str;
        }
    }

    /* JADX INFO: compiled from: PlugPowerStatisticActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugPowerStatisticActivity$b;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "", "a", "J", "getCurTime", "()J", "setCurTime", "(J)V", "curTime", "", "b", "I", "getTotalHours", "()I", "setTotalHours", "(I)V", "totalHours", "<init>", "(JI)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class b extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long curTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int totalHours;

        public b(long j11, int i11) {
            this.curTime = j11;
            this.totalHours = i11;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        @SuppressLint({"SimpleDateFormat"})
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(this.curTime));
            calendar.add(10, -((this.totalHours - ((int) value)) - 1));
            String str = new SimpleDateFormat("dd").format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "SimpleDateFormat(\"dd\").format(calendar.time)");
            return str;
        }
    }

    /* JADX INFO: compiled from: PlugPowerStatisticActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugPowerStatisticActivity$c;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "", "a", "J", "getCurTime", "()J", "setCurTime", "(J)V", "curTime", "", "b", "I", "getTotalHours", "()I", "setTotalHours", "(I)V", "totalHours", "<init>", "(JI)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class c extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long curTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int totalHours;

        public c(long j11, int i11) {
            this.curTime = j11;
            this.totalHours = i11;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        @SuppressLint({"SimpleDateFormat"})
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(this.curTime));
            calendar.add(10, -((this.totalHours - ((int) value)) - 1));
            String str = new SimpleDateFormat("kk:30").format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "SimpleDateFormat(\"kk:30\").format(calendar.time)");
            return str;
        }
    }

    private final void initData() {
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("device_id_md5") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.mDeviceIdMD5 = stringExtra;
    }

    private final void initView() {
        setToolbarTitle(R.string.plug_power_statistic_title);
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding = this.mViewBinding;
        if (activityPlugPowerStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugPowerStatisticBinding = null;
        }
        activityPlugPowerStatisticBinding.f28751d.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new d());
        oh();
    }

    private final void jh() {
        boolean zU = com.tplink.libbaseui.base.utils.y.u(this);
        if (zU != this.mIs24HourFormat) {
            this.mIs24HourFormat = zU;
            if (kh().getHighlighted() == null) {
                xh();
                return;
            }
            PowerLineChart powerLineChartKh = kh();
            Highlight[] highlighted = kh().getHighlighted();
            powerLineChartKh.highlightValue(highlighted != null ? (Highlight) kotlin.collections.m.v(highlighted, 0) : null, true);
        }
    }

    private final PowerLineChart kh() {
        return (PowerLineChart) this.mLineChart.getValue();
    }

    private final CardView lh() {
        return (CardView) this.mMarkerView.getValue();
    }

    private final PlugEnergyMonitorViewModel mh() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    private final String nh() {
        return (String) this.unitW.getValue();
    }

    private final void oh() {
        kh().setOnChartValueSelectedListener(this);
        kh().getYAxis().setValueFormatter(new a());
        kh().setOnDrawHighlightLineListener(new yf0.l<Float, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugPowerStatisticActivity$initChart$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Float f11) {
                invoke(f11.floatValue());
                return pf0.j.f86523a;
            }

            public final void invoke(float f11) {
                this.this$0.rh(f11);
            }
        });
    }

    private final boolean ph() {
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding = this.mViewBinding;
        if (activityPlugPowerStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugPowerStatisticBinding = null;
        }
        return activityPlugPowerStatisticBinding.f28751d.getSelectedTabPosition() == 0;
    }

    private final void qh() {
        if (ph()) {
            uo.i.m(this.mDeviceIdMD5);
        } else {
            uo.i.n(this.mDeviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rh(float f11) {
        lh().setTranslationX(Math.min(Math.max(f11 - (lh().getWidth() / 2.0f), 0.0f), kh().getWidth() - lh().getWidth()));
    }

    private final float sh(int inPower) {
        float f11 = inPower;
        if (f11 < 0.1f) {
            return 0.0f;
        }
        return f11;
    }

    private final void subscribeToViewModel() {
        mh().L().observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PlugPowerStatisticActivity.vh(this.f51585a, (EnergyUsageResult) obj);
            }
        });
    }

    private final void th(boolean z11) {
        lh().setCardElevation(0.0f);
        lh().animate().translationX(0.0f).start();
        if (!z11) {
            if (this.mEnergyUsageResult == null) {
                return;
            }
            yh(-1.0f, r4.getCurrentPower() / 1000.0f, true, false);
            return;
        }
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding = this.mViewBinding;
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding2 = null;
        if (activityPlugPowerStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugPowerStatisticBinding = null;
        }
        activityPlugPowerStatisticBinding.f28752e.setText("--");
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding3 = this.mViewBinding;
        if (activityPlugPowerStatisticBinding3 == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
        } else {
            activityPlugPowerStatisticBinding2 = activityPlugPowerStatisticBinding3;
        }
        activityPlugPowerStatisticBinding2.f28753f.setText("--");
    }

    private final void uh(TextView textView, String str, String str2) {
        SpannableString spannableString = new SpannableString(str + ' ' + str2);
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(1.6f);
        StyleSpan styleSpan = new StyleSpan(1);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(-13421773);
        spannableString.setSpan(relativeSizeSpan, 0, str.length(), 33);
        spannableString.setSpan(styleSpan, 0, str.length(), 33);
        spannableString.setSpan(foregroundColorSpan, 0, str.length(), 33);
        textView.setText(spannableString);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vh(PlugPowerStatisticActivity this$0, EnergyUsageResult energyUsageResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mEnergyUsageResult = energyUsageResult;
        this$0.xh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wh() {
        th(true);
        xh();
        qh();
    }

    private final void xh() {
        List listU;
        EnergyUsageResult energyUsageResult = this.mEnergyUsageResult;
        if (energyUsageResult == null) {
            return;
        }
        kh().clear();
        if (ph()) {
            List<Integer> past24h = energyUsageResult.getPast24h();
            if (past24h == null || past24h.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<Integer> past24h2 = energyUsageResult.getPast24h();
            if (past24h2 != null) {
                int i11 = 0;
                for (Object obj : past24h2) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.r.r();
                    }
                    arrayList.add(new BarEntry(i11, sh(((Number) obj).intValue())));
                    i11 = i12;
                }
            }
            XAxis xAxis = kh().getXAxis();
            long localTimeInMS = energyUsageResult.getLocalTimeInMS();
            List<Integer> past24h3 = energyUsageResult.getPast24h();
            kotlin.jvm.internal.j.e(past24h3);
            xAxis.setValueFormatter(new c(localTimeInMS, past24h3.size()));
            kh().getXAxis().setLabelCount(5);
            kh().d(arrayList, !this.m24hPageInit);
            th(false);
            this.m24hPageInit = true;
            return;
        }
        List<List<Integer>> past7d = energyUsageResult.getPast7d();
        if (past7d == null || past7d.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(energyUsageResult.getLocalTimeInMS()));
        calendar.add(5, 1);
        calendar.set(11, 0);
        List<List<Integer>> past7d2 = energyUsageResult.getPast7d();
        if (past7d2 != null && (listU = kotlin.collections.s.u(past7d2)) != null) {
            int i13 = 0;
            for (Object obj2 : listU) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    kotlin.collections.r.r();
                }
                arrayList2.add(new BarEntry(i13, sh(((Number) obj2).intValue())));
                i13 = i14;
            }
        }
        arrayList2.add(new BarEntry(arrayList2.size(), 0.0f));
        kh().getXAxis().setValueFormatter(new b(calendar.getTime().getTime(), energyUsageResult.getPast7dCount()));
        kh().getXAxis().setLabelCount(8, true);
        kh().d(arrayList2, !this.m7dPageInit);
        th(false);
        this.m7dPageInit = true;
    }

    @SuppressLint({"SimpleDateFormat"})
    private final void yh(float f11, float f12, boolean z11, boolean z12) {
        lh().setCardElevation(z12 ? com.tplink.iot.Utils.j.a(this, 4.0f) : 0.0f);
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding = this.mViewBinding;
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding2 = null;
        if (activityPlugPowerStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugPowerStatisticBinding = null;
        }
        TextView textView = activityPlugPowerStatisticBinding.f28752e;
        kotlin.jvm.internal.j.g(textView, "mViewBinding.tvPower");
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f12)}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        uh(textView, str, nh());
        EnergyUsageResult energyUsageResult = this.mEnergyUsageResult;
        if (energyUsageResult == null) {
            return;
        }
        String str2 = com.tplink.libbaseui.base.utils.y.u(this) ? "H" : "h";
        String str3 = com.tplink.libbaseui.base.utils.y.u(this) ? "" : " a";
        if (z11) {
            ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding3 = this.mViewBinding;
            if (activityPlugPowerStatisticBinding3 == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
            } else {
                activityPlugPowerStatisticBinding2 = activityPlugPowerStatisticBinding3;
            }
            activityPlugPowerStatisticBinding2.f28753f.setText(new SimpleDateFormat(str2 + ":mm" + str3 + ", MMM dd, yyyy").format(new Date(energyUsageResult.getLocalTimeInMS())));
            return;
        }
        if (!ph()) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(energyUsageResult.getLocalTimeInMS()));
            calendar.add(5, 1);
            calendar.set(11, 0);
            calendar.add(10, -(energyUsageResult.getPast7dCount() - ((int) f11)));
            ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding4 = this.mViewBinding;
            if (activityPlugPowerStatisticBinding4 == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
            } else {
                activityPlugPowerStatisticBinding2 = activityPlugPowerStatisticBinding4;
            }
            activityPlugPowerStatisticBinding2.f28753f.setText(new SimpleDateFormat(str2 + ":30" + str3 + ", MMM dd, yyyy").format(calendar.getTime()));
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        List<Integer> past24h = energyUsageResult.getPast24h();
        if (past24h == null || past24h.isEmpty()) {
            return;
        }
        calendar2.setTime(new Date(energyUsageResult.getLocalTimeInMS()));
        List<Integer> past24h2 = energyUsageResult.getPast24h();
        kotlin.jvm.internal.j.e(past24h2);
        calendar2.add(10, -((past24h2.size() - ((int) f11)) - 1));
        ActivityPlugPowerStatisticBinding activityPlugPowerStatisticBinding5 = this.mViewBinding;
        if (activityPlugPowerStatisticBinding5 == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
        } else {
            activityPlugPowerStatisticBinding2 = activityPlugPowerStatisticBinding5;
        }
        activityPlugPowerStatisticBinding2.f28753f.setText(new SimpleDateFormat(str2 + ":30" + str3 + ", MMM dd, yyyy").format(calendar2.getTime()));
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_plug_power_statistic);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ity_plug_power_statistic)");
        this.mViewBinding = (ActivityPlugPowerStatisticBinding) contentView;
        initData();
        initView();
        subscribeToViewModel();
        this.mIs24HourFormat = com.tplink.libbaseui.base.utils.y.u(this);
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        th(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        PlugEnergyMonitorViewModel.G(mh(), false, 1, null);
        jh();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry entry, Highlight highlight) {
        if (entry == null) {
            return;
        }
        yh(entry.getX(), entry.getY(), false, true);
    }

    /* JADX INFO: compiled from: PlugPowerStatisticActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/PlugPowerStatisticActivity$d", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "Lpf0/j;", "onTabSelected", "onTabUnselected", "onTabReselected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements TabLayout.OnTabSelectedListener {
        d() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            PlugPowerStatisticActivity.this.wh();
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}
