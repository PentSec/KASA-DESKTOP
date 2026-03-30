package com.tplink.iot.view.iotplug.energymonitor;

import android.annotation.SuppressLint;
import android.content.Context;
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
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.databinding.ActivityPlugElectricityStatisticBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.ElectricityBarChart;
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
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PlugElectricityStatisticActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0004)-17B\u0007¢\u0006\u0004\bL\u0010MJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0010H\u0002J \u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0010H\u0003J \u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0010H\u0002J\b\u0010\u001e\u001a\u00020\u0003H\u0002J\u0012\u0010!\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010\"\u001a\u00020\u0003H\u0014J\u001c\u0010'\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016J\b\u0010(\u001a\u00020\u0003H\u0016R\u0016\u0010+\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u001b\u0010=\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010H¨\u0006O"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugElectricityStatisticActivity;", "Lcom/tplink/libbaseui/base/core/BaseActivity;", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lpf0/j;", "initData", "initView", "oh", "subscribeToViewModel", "yh", "zh", "", "inElec", "", "uh", "drawX", "sh", "", "nullContent", "vh", "xVal", "power", "showCard", "Ah", "Landroid/widget/TextView;", "view", "", "value", "unit", "wh", "qh", "rh", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "onResume", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "onValueSelected", "onNothingSelected", "a", "Ljava/lang/String;", "mDeviceIdMD5", "Lcom/tplink/iot/databinding/ActivityPlugElectricityStatisticBinding;", "b", "Lcom/tplink/iot/databinding/ActivityPlugElectricityStatisticBinding;", "mViewBinding", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/ElectricityBarChart;", "c", "Lpf0/f;", "kh", "()Lcom/tplink/iot/view/iotplug/energymonitor/chart/ElectricityBarChart;", "mBarChart", "Landroidx/cardview/widget/CardView;", "d", "lh", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "nh", "()Ljava/lang/String;", "unitKWH", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "f", "mh", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "g", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/plug/result/EnergyUsageResult;", "mEnergyUsageResult", "i", "Z", "mMonthPageInit", "k", "mYearPageInit", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PlugElectricityStatisticActivity extends BaseActivity implements OnChartValueSelectedListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private ActivityPlugElectricityStatisticBinding mViewBinding;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private EnergyUsageResult mEnergyUsageResult;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mMonthPageInit;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mYearPageInit;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f51202o = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5 = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mBarChart = kotlin.b.b(new yf0.a<ElectricityBarChart>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity$mBarChart$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ElectricityBarChart invoke() {
            ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding = this.this$0.mViewBinding;
            if (activityPlugElectricityStatisticBinding == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
                activityPlugElectricityStatisticBinding = null;
            }
            ElectricityBarChart electricityBarChart = activityPlugElectricityStatisticBinding.f28738a;
            kotlin.jvm.internal.j.g(electricityBarChart, "mViewBinding.pemBarChart");
            return electricityBarChart;
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding = this.this$0.mViewBinding;
            if (activityPlugElectricityStatisticBinding == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
                activityPlugElectricityStatisticBinding = null;
            }
            CardView cardView = activityPlugElectricityStatisticBinding.f28740c;
            kotlin.jvm.internal.j.g(cardView, "mViewBinding.pemMarkerView");
            return cardView;
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final pf0.f unitKWH = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity$unitKWH$2
        {
            super(0);
        }

        @Override // yf0.a
        public final String invoke() {
            String string = this.this$0.getString(R.string.power_unit);
            kotlin.jvm.internal.j.g(string, "getString(R.string.power_unit)");
            return string;
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            PlugElectricityStatisticActivity plugElectricityStatisticActivity = this.this$0;
            PlugElectricityStatisticActivity plugElectricityStatisticActivity2 = this.this$0;
            return (PlugEnergyMonitorViewModel) new ViewModelProvider(plugElectricityStatisticActivity, new IoTViewModelFactory(plugElectricityStatisticActivity2, plugElectricityStatisticActivity2.mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class);
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PlugElectricityStatisticActivity.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugElectricityStatisticActivity$a;", "", "Landroid/content/Context;", "context", "", "type", "", "deviceIdMD5", "Landroid/content/Intent;", "b", "Lpf0/j;", "a", "EXTRA_TYPE", "Ljava/lang/String;", "TYPE_MONTH", "I", "TYPE_YEAR", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        private final Intent b(Context context, int type, String deviceIdMD5) {
            Intent intent = new Intent(context, (Class<?>) PlugElectricityStatisticActivity.class);
            intent.putExtra("PageType", type);
            intent.putExtra("device_id_md5", deviceIdMD5);
            return intent;
        }

        public final void a(Context context, String deviceIdMD5) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            context.startActivity(b(context, 0, deviceIdMD5));
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PlugElectricityStatisticActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugElectricityStatisticActivity$b;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "", "a", "J", "getCurTime", "()J", "setCurTime", "(J)V", "curTime", "", "b", "I", "getTotalDays", "()I", "setTotalDays", "(I)V", "totalDays", "<init>", "(JI)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class b extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long curTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int totalDays;

        public b(long j11, int i11) {
            this.curTime = j11;
            this.totalDays = i11;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        @SuppressLint({"SimpleDateFormat"})
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(this.curTime));
            calendar.add(5, -((this.totalDays - ((int) value)) - 1));
            if (calendar.get(5) != 1) {
                return String.valueOf(calendar.get(5));
            }
            String str = new SimpleDateFormat("d MMM").format(calendar.getTime());
            kotlin.jvm.internal.j.g(str, "SimpleDateFormat(\"d MMM\").format(calendar.time)");
            return str;
        }
    }

    /* JADX INFO: compiled from: PlugElectricityStatisticActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\"\u0010\u0015\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugElectricityStatisticActivity$c;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "", "a", "J", "getCurTime", "()J", "setCurTime", "(J)V", "curTime", "", "b", "I", "getTotalMonths", "()I", "setTotalMonths", "(I)V", "totalMonths", "<init>", "(JI)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class c extends ValueFormatter {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private long curTime;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int totalMonths;

        public c(long j11, int i11) {
            this.curTime = j11;
            this.totalMonths = i11;
        }

        @Override // com.github.mikephil.charting.formatter.ValueFormatter
        @SuppressLint({"SimpleDateFormat"})
        public String getFormattedValue(float value) {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date(this.curTime));
            calendar.add(2, -((this.totalMonths - ((int) value)) - 1));
            if (calendar.get(2) == 0) {
                String str = new SimpleDateFormat("MMM yyyy").format(calendar.getTime());
                kotlin.jvm.internal.j.g(str, "{\n                Simple…endar.time)\n            }");
                return str;
            }
            String str2 = new SimpleDateFormat("MMM").format(calendar.getTime());
            kotlin.jvm.internal.j.g(str2, "{\n                Simple…endar.time)\n            }");
            return str2;
        }
    }

    /* JADX INFO: compiled from: PlugElectricityStatisticActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PlugElectricityStatisticActivity$d;", "Lcom/github/mikephil/charting/formatter/ValueFormatter;", "", "value", "", "getFormattedValue", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private static final class d extends ValueFormatter {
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

    @SuppressLint({"SimpleDateFormat"})
    private final void Ah(float f11, float f12, boolean z11) {
        String str;
        if (z11) {
            lh().setCardElevation(com.tplink.iot.Utils.j.a(this, 4.0f));
        }
        if (f12 < 0.1f) {
            str = "<0.1";
        } else {
            kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
            str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f12)}, 1));
            kotlin.jvm.internal.j.g(str, "format(format, *args)");
        }
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding = this.mViewBinding;
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding2 = null;
        if (activityPlugElectricityStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugElectricityStatisticBinding = null;
        }
        TextView textView = activityPlugElectricityStatisticBinding.f28742e;
        kotlin.jvm.internal.j.g(textView, "mViewBinding.tvPower");
        wh(textView, str, nh());
        EnergyUsageResult energyUsageResult = this.mEnergyUsageResult;
        if (energyUsageResult == null) {
            return;
        }
        if (qh()) {
            Calendar calendar = Calendar.getInstance();
            List<Integer> past30d = energyUsageResult.getPast30d();
            if (past30d == null || past30d.isEmpty()) {
                return;
            }
            calendar.setTime(new Date(energyUsageResult.getLocalTimeInMS()));
            List<Integer> past30d2 = energyUsageResult.getPast30d();
            kotlin.jvm.internal.j.e(past30d2);
            calendar.add(5, -((past30d2.size() - ((int) f11)) - 1));
            ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding3 = this.mViewBinding;
            if (activityPlugElectricityStatisticBinding3 == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
            } else {
                activityPlugElectricityStatisticBinding2 = activityPlugElectricityStatisticBinding3;
            }
            activityPlugElectricityStatisticBinding2.f28743f.setText(new SimpleDateFormat("MMM dd, yyyy").format(calendar.getTime()));
            return;
        }
        Calendar calendar2 = Calendar.getInstance();
        List<Integer> past1y = energyUsageResult.getPast1y();
        if (past1y == null || past1y.isEmpty()) {
            return;
        }
        calendar2.setTime(new Date(energyUsageResult.getLocalTimeInMS()));
        List<Integer> past1y2 = energyUsageResult.getPast1y();
        kotlin.jvm.internal.j.e(past1y2);
        calendar2.add(2, -((past1y2.size() - ((int) f11)) - 1));
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding4 = this.mViewBinding;
        if (activityPlugElectricityStatisticBinding4 == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
        } else {
            activityPlugElectricityStatisticBinding2 = activityPlugElectricityStatisticBinding4;
        }
        activityPlugElectricityStatisticBinding2.f28743f.setText(new SimpleDateFormat("MMM yyyy").format(calendar2.getTime()));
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
        setToolbarTitle(R.string.plug_electricity_statistic_title);
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding = this.mViewBinding;
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding2 = null;
        if (activityPlugElectricityStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugElectricityStatisticBinding = null;
        }
        activityPlugElectricityStatisticBinding.f28741d.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new e());
        Intent intent = getIntent();
        int intExtra = intent != null ? intent.getIntExtra("PageType", 0) : 0;
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding3 = this.mViewBinding;
        if (activityPlugElectricityStatisticBinding3 == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugElectricityStatisticBinding3 = null;
        }
        TabLayout tabLayout = activityPlugElectricityStatisticBinding3.f28741d;
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding4 = this.mViewBinding;
        if (activityPlugElectricityStatisticBinding4 == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
        } else {
            activityPlugElectricityStatisticBinding2 = activityPlugElectricityStatisticBinding4;
        }
        tabLayout.selectTab(activityPlugElectricityStatisticBinding2.f28741d.getTabAt(intExtra));
        lh().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlugElectricityStatisticActivity.ph(this.f51583a, view);
            }
        });
        oh();
    }

    private final ElectricityBarChart kh() {
        return (ElectricityBarChart) this.mBarChart.getValue();
    }

    private final CardView lh() {
        return (CardView) this.mMarkerView.getValue();
    }

    private final PlugEnergyMonitorViewModel mh() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    private final String nh() {
        return (String) this.unitKWH.getValue();
    }

    private final void oh() {
        kh().setOnChartValueSelectedListener(this);
        kh().getYAxis().setValueFormatter(new d());
        kh().setOnDrawHighlightLineListener(new yf0.l<Float, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PlugElectricityStatisticActivity$initChart$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Float f11) {
                invoke(f11.floatValue());
                return pf0.j.f86523a;
            }

            public final void invoke(float f11) {
                this.this$0.sh(f11);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ph(PlugElectricityStatisticActivity this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.kh().a();
    }

    private final boolean qh() {
        ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding = this.mViewBinding;
        if (activityPlugElectricityStatisticBinding == null) {
            kotlin.jvm.internal.j.y("mViewBinding");
            activityPlugElectricityStatisticBinding = null;
        }
        return activityPlugElectricityStatisticBinding.f28741d.getSelectedTabPosition() == 0;
    }

    private final void rh() {
        if (qh()) {
            uo.i.k(this.mDeviceIdMD5);
        } else {
            uo.i.j(this.mDeviceIdMD5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sh(float f11) {
        lh().setTranslationX(Math.min(Math.max(f11 - (lh().getWidth() / 2.0f), 0.0f), kh().getWidth() - lh().getWidth()));
    }

    private final void subscribeToViewModel() {
        mh().L().observe(this, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.x
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PlugElectricityStatisticActivity.xh(this.f51584a, (EnergyUsageResult) obj);
            }
        });
    }

    public static final void th(Context context, String str) {
        INSTANCE.a(context, str);
    }

    private final float uh(int inElec) {
        return inElec / 1000.0f;
    }

    private final void vh(boolean z11) {
        lh().setCardElevation(0.0f);
        lh().animate().translationX(0.0f).start();
        if (z11) {
            ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding = this.mViewBinding;
            ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding2 = null;
            if (activityPlugElectricityStatisticBinding == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
                activityPlugElectricityStatisticBinding = null;
            }
            activityPlugElectricityStatisticBinding.f28742e.setText("--");
            ActivityPlugElectricityStatisticBinding activityPlugElectricityStatisticBinding3 = this.mViewBinding;
            if (activityPlugElectricityStatisticBinding3 == null) {
                kotlin.jvm.internal.j.y("mViewBinding");
            } else {
                activityPlugElectricityStatisticBinding2 = activityPlugElectricityStatisticBinding3;
            }
            activityPlugElectricityStatisticBinding2.f28743f.setText("--");
            return;
        }
        EnergyUsageResult energyUsageResult = this.mEnergyUsageResult;
        if (energyUsageResult == null) {
            return;
        }
        boolean z12 = true;
        if (qh()) {
            List<Integer> past30d = energyUsageResult.getPast30d();
            if (past30d != null && !past30d.isEmpty()) {
                z12 = false;
            }
            if (z12) {
                return;
            }
            List<Integer> past30d2 = energyUsageResult.getPast30d();
            kotlin.jvm.internal.j.e(past30d2);
            float fK = kotlin.collections.r.k(past30d2);
            List<Integer> past30d3 = energyUsageResult.getPast30d();
            kotlin.jvm.internal.j.e(past30d3);
            Ah(fK, uh(((Number) CollectionsKt___CollectionsKt.V(past30d3)).intValue()), false);
            return;
        }
        List<Integer> past1y = energyUsageResult.getPast1y();
        if (past1y != null && !past1y.isEmpty()) {
            z12 = false;
        }
        if (z12) {
            return;
        }
        List<Integer> past1y2 = energyUsageResult.getPast1y();
        kotlin.jvm.internal.j.e(past1y2);
        float fK2 = kotlin.collections.r.k(past1y2);
        List<Integer> past1y3 = energyUsageResult.getPast1y();
        kotlin.jvm.internal.j.e(past1y3);
        Ah(fK2, uh(((Number) CollectionsKt___CollectionsKt.V(past1y3)).intValue()), false);
    }

    private final void wh(TextView textView, String str, String str2) {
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
    public static final void xh(PlugElectricityStatisticActivity this$0, EnergyUsageResult energyUsageResult) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        qb0.a.b("EnergyUsage Result：" + energyUsageResult);
        this$0.mEnergyUsageResult = energyUsageResult;
        this$0.zh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yh() {
        vh(true);
        zh();
        rh();
    }

    private final void zh() {
        EnergyUsageResult energyUsageResult = this.mEnergyUsageResult;
        if (energyUsageResult == null) {
            return;
        }
        kh().clear();
        if (qh()) {
            List<Integer> past30d = energyUsageResult.getPast30d();
            if (past30d == null || past30d.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            List<Integer> past30d2 = energyUsageResult.getPast30d();
            if (past30d2 != null) {
                int i11 = 0;
                for (Object obj : past30d2) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        kotlin.collections.r.r();
                    }
                    arrayList.add(new BarEntry(i11, uh(((Number) obj).intValue()), Long.valueOf(energyUsageResult.getLocalTimeInMS())));
                    i11 = i12;
                }
            }
            XAxis xAxis = kh().getXAxis();
            long localTimeInMS = energyUsageResult.getLocalTimeInMS();
            List<Integer> past30d3 = energyUsageResult.getPast30d();
            kotlin.jvm.internal.j.e(past30d3);
            xAxis.setValueFormatter(new b(localTimeInMS, past30d3.size()));
            kh().c(arrayList, !this.mMonthPageInit);
            ElectricityBarChart electricityBarChartKh = kh();
            kotlin.jvm.internal.j.e(energyUsageResult.getPast30d());
            electricityBarChartKh.centerViewToAnimated(kotlin.collections.r.k(r0), 0.0f, YAxis.AxisDependency.LEFT, 400L);
            vh(false);
            this.mMonthPageInit = true;
            return;
        }
        List<Integer> past1y = energyUsageResult.getPast1y();
        if (past1y == null || past1y.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<Integer> past1y2 = energyUsageResult.getPast1y();
        if (past1y2 != null) {
            int i13 = 0;
            for (Object obj2 : past1y2) {
                int i14 = i13 + 1;
                if (i13 < 0) {
                    kotlin.collections.r.r();
                }
                arrayList2.add(new BarEntry(i13, uh(((Number) obj2).intValue()), Long.valueOf(energyUsageResult.getLocalTimeInMS())));
                i13 = i14;
            }
        }
        XAxis xAxis2 = kh().getXAxis();
        long localTimeInMS2 = energyUsageResult.getLocalTimeInMS();
        List<Integer> past1y3 = energyUsageResult.getPast1y();
        kotlin.jvm.internal.j.e(past1y3);
        xAxis2.setValueFormatter(new c(localTimeInMS2, past1y3.size()));
        kh().c(arrayList2, !this.mYearPageInit);
        ElectricityBarChart electricityBarChartKh2 = kh();
        kotlin.jvm.internal.j.e(energyUsageResult.getPast1y());
        electricityBarChartKh2.centerViewToAnimated(kotlin.collections.r.k(r0), 0.0f, YAxis.AxisDependency.LEFT, 400L);
        vh(false);
        this.mYearPageInit = true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ViewDataBinding contentView = DataBindingUtil.setContentView(this, R.layout.activity_plug_electricity_statistic);
        kotlin.jvm.internal.j.g(contentView, "setContentView(this, R.l…ug_electricity_statistic)");
        this.mViewBinding = (ActivityPlugElectricityStatisticBinding) contentView;
        initData();
        initView();
        subscribeToViewModel();
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onNothingSelected() {
        vh(false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        PlugEnergyMonitorViewModel.G(mh(), false, 1, null);
    }

    @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
    public void onValueSelected(Entry entry, Highlight highlight) {
        if (entry == null) {
            return;
        }
        Ah(entry.getX(), entry.getY(), true);
    }

    /* JADX INFO: compiled from: PlugElectricityStatisticActivity.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0006\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/PlugElectricityStatisticActivity$e", "Lcom/google/android/material/tabs/TabLayout$OnTabSelectedListener;", "Lcom/google/android/material/tabs/TabLayout$Tab;", "tab", "Lpf0/j;", "onTabSelected", "onTabUnselected", "onTabReselected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements TabLayout.OnTabSelectedListener {
        e() {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabSelected(TabLayout.Tab tab) {
            PlugElectricityStatisticActivity.this.yh();
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public void onTabUnselected(TabLayout.Tab tab) {
        }
    }
}
