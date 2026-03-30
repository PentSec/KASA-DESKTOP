package com.tplink.iot.view.iotplug.energymonitor;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.google.android.material.timepicker.TimeModel;
import com.j256.ormlite.stmt.query.SimpleComparison;
import com.tplink.iot.databinding.FragmentPowerDataBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2;
import com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandActivity;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.CurrentPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Formatter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PowerDataFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\bZ\u0010[J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0016\u0010\u0018\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016H\u0002J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0013H\u0016R\u0016\u0010#\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001b\u0010.\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010&\u001a\u0004\b,\u0010-R\u0016\u00101\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00107\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u0010\"R\u0018\u0010:\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u0010&\u001a\u0004\b=\u0010>R\u001b\u0010C\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\bA\u0010BR\u001b\u0010G\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\bE\u0010FR\u001b\u0010K\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010&\u001a\u0004\bI\u0010JR\u001b\u0010O\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010&\u001a\u0004\bM\u0010NR\u001b\u0010T\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010&\u001a\u0004\bR\u0010SR\u001b\u0010Y\u001a\u00020U8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010&\u001a\u0004\bW\u0010X¨\u0006^"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PowerDataFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentPowerDataBinding;", "", "isEmpty", "Lpf0/j;", "jf", "", "drawX", "show", "Le", "Fe", "x", "y", "showCard", "Ze", "Ve", "", "timestamp", "", "powerData", "ff", "", "data", "Ke", "", "dataStr", "unit", "Landroid/text/SpannableString;", "pe", "initView", "Zc", "getLayoutId", "i", "I", "mPosition", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "k", "Lpf0/f;", "me", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Landroidx/cardview/widget/CardView;", "o", "le", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "p", "J", "currentTimestamp", "q", "dayPowerEndTimestamp", "r", "weekPowerEndTimestamp", "s", "numberOfDayPower", "v", "Ljava/lang/Integer;", "lastWeekPower", "Ljava/util/TimeZone;", "w", "fe", "()Ljava/util/TimeZone;", "deviceTimeZone", "Ljava/text/SimpleDateFormat;", "de", "()Ljava/text/SimpleDateFormat;", "daySdfm", "Ljava/util/Calendar;", "je", "()Ljava/util/Calendar;", "localCalendar", "z", "ne", "()Ljava/lang/String;", "powerUnit", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "ce", "()F", "cardElevation", "Landroid/text/style/AbsoluteSizeSpan;", "B", "ve", "()Landroid/text/style/AbsoluteSizeSpan;", "textSizeSpan", "Landroid/text/style/ForegroundColorSpan;", "H", "re", "()Landroid/text/style/ForegroundColorSpan;", "textColorSpan", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerDataFragment extends IoTMVVMBaseFragment<FragmentPowerDataBinding> {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private long currentTimestamp;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private long dayPowerEndTimestamp;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long weekPowerEndTimestamp;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private Integer lastWeekPower;
    public Map<Integer, View> I = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            PowerDataFragment powerDataFragment = this.this$0;
            String mDeviceIdMD5 = powerDataFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = powerDataFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(powerDataFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            return this.this$0.getMBinding().f33785c;
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int numberOfDayPower = 288;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return com.tplink.libbaseui.base.utils.z.d(this.this$0.me().getDeviceRegion());
        }
    });

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f daySdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$daySdfm$2
        {
            super(0);
        }

        @Override // yf0.a
        public final SimpleDateFormat invoke() {
            SimpleDateFormat simpleDateFormat = com.tplink.libbaseui.base.utils.y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH:mm  MMM dd, yyyy") : new SimpleDateFormat("hh:mm a  MMM dd, yyyy");
            simpleDateFormat.setTimeZone(this.this$0.fe());
            return simpleDateFormat;
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f localCalendar = kotlin.b.b(new yf0.a<Calendar>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$localCalendar$2
        {
            super(0);
        }

        @Override // yf0.a
        public final Calendar invoke() {
            return Calendar.getInstance(this.this$0.fe());
        }
    });

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f powerUnit = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$powerUnit$2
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

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f cardElevation = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$cardElevation$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Float invoke() {
            return Float.valueOf(a30.d.a(4, this.this$0.requireContext()));
        }
    });

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final pf0.f textSizeSpan = kotlin.b.b(new yf0.a<AbsoluteSizeSpan>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$textSizeSpan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AbsoluteSizeSpan invoke() {
            return new AbsoluteSizeSpan(a30.d.a(34, this.this$0.requireContext()));
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f textColorSpan = kotlin.b.b(new yf0.a<ForegroundColorSpan>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$textColorSpan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ForegroundColorSpan invoke() {
            return new ForegroundColorSpan(ContextCompat.getColor(this.this$0.requireContext(), R.color.common_black));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/PowerDataFragment$a;", "", "", "deviceIdMD5", "", "position", "Lcom/tplink/iot/view/iotplug/energymonitor/PowerDataFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PowerDataFragment a(String deviceIdMD5, int position) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("position", position);
            PowerDataFragment powerDataFragment = new PowerDataFragment();
            powerDataFragment.setArguments(bundle);
            return powerDataFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PowerDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/PowerDataFragment$b", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$a;", "", "drawX", "", "inContentRect", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PowerLineChartV2.a {
        b() {
        }

        @Override // com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2.a
        public void a(float f11, boolean z11) {
            PowerDataFragment.this.Le(f11, z11);
        }
    }

    /* JADX INFO: compiled from: PowerDataFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/PowerDataFragment$c", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements OnChartValueSelectedListener {
        c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            PowerDataFragment.this.Ve();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e11, Highlight h11) {
            kotlin.jvm.internal.j.h(e11, "e");
            kotlin.jvm.internal.j.h(h11, "h");
            PowerDataFragment.this.Ze(e11.getX(), e11.getY(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(PowerDataFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.getMBinding().f33786d.getVisibility() == 8) {
            this$0.getMBinding().f33784b.highlightValue((Highlight) null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Fe() {
        return this.mPosition == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Ke(List<Integer> data) {
        Integer num;
        Iterator<T> it = data.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((Number) it.next()).intValue());
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((Number) it.next()).intValue());
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        return data.isEmpty() || num2 == null || num2.intValue() < 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Le(float f11, boolean z11) {
        if (z11) {
            le().setVisibility(0);
        } else {
            le().setVisibility(4);
        }
        if (n00.a.d(requireContext())) {
            le().setTranslationX((Math.min(Math.max(f11 - (le().getWidth() / 2.0f), 0.0f), getMBinding().f33784b.getWidth() - le().getWidth()) - getMBinding().f33784b.getWidth()) + le().getWidth());
        } else {
            le().setTranslationX(Math.min(Math.max(f11 - (le().getWidth() / 2.0f), 0.0f), getMBinding().f33784b.getWidth() - le().getWidth()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ve() {
        getMBinding().f33785c.setCardElevation(0.0f);
        getMBinding().f33785c.setTranslationX(0.0f);
        if (getMBinding().f33786d.getVisibility() != 0) {
            getMBinding().f33785c.setVisibility(0);
        } else {
            getMBinding().f33785c.setVisibility(4);
        }
        if (Fe()) {
            long j11 = this.currentTimestamp;
            CurrentPowerResult value = me().y().getValue();
            ff(j11, value != null ? value.getCurrentPower() : 0);
        } else {
            long j12 = this.weekPowerEndTimestamp;
            Integer num = this.lastWeekPower;
            ff(j12, num != null ? num.intValue() : -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ye(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ze(float f11, float f12, boolean z11) {
        getMBinding().f33785c.setVisibility(0);
        getMBinding().f33785c.setCardElevation(ce());
        if (!Fe()) {
            ff(this.weekPowerEndTimestamp + ((long) ((((int) f11) - 167) * 3600)), (int) f12);
            return;
        }
        int i11 = (int) f11;
        if (i11 == this.numberOfDayPower - 1) {
            ff(this.currentTimestamp, (int) f12);
        } else {
            ff(this.dayPowerEndTimestamp + ((long) ((i11 - 287) * 300)), (int) f12);
        }
    }

    private final float ce() {
        return ((Number) this.cardElevation.getValue()).floatValue();
    }

    private final SimpleDateFormat de() {
        return (SimpleDateFormat) this.daySdfm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone fe() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    private final void ff(long j11, int i11) {
        je().setTimeInMillis(j11 * ((long) 1000));
        getMBinding().f33788f.setText(de().format(je().getTime()));
        if (i11 < 0) {
            getMBinding().f33787e.setText(pe("-", ""));
            return;
        }
        Formatter formatter = new Formatter();
        if (i11 < 1) {
            formatter.format("%s%d", SimpleComparison.LESS_THAN_OPERATION, 1);
        } else {
            formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i11));
        }
        String string = formatter.toString();
        kotlin.jvm.internal.j.g(string, "fmt.toString()");
        formatter.close();
        getMBinding().f33787e.setText(pe(string, ne()));
    }

    private final Calendar je() {
        Object value = this.localCalendar.getValue();
        kotlin.jvm.internal.j.g(value, "<get-localCalendar>(...)");
        return (Calendar) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void jf(boolean z11) {
        getMBinding().f33784b.setVisibility(z11 ? 4 : 0);
        TextView textView = getMBinding().f33786d;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvNoData");
        textView.setVisibility(z11 ? 0 : 8);
        ImageView imageView = getMBinding().f33783a;
        kotlin.jvm.internal.j.g(imageView, "mBinding.ivFullScreen");
        imageView.setVisibility(z11 ^ true ? 0 : 8);
        CardView cardView = getMBinding().f33785c;
        kotlin.jvm.internal.j.g(cardView, "mBinding.pemMarkerView");
        cardView.setVisibility(z11 ^ true ? 0 : 8);
    }

    private final CardView le() {
        return (CardView) this.mMarkerView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlugEnergyMonitorViewModel me() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    private final String ne() {
        return (String) this.powerUnit.getValue();
    }

    private final SpannableString pe(String dataStr, String unit) {
        SpannableString spannableString = new SpannableString(dataStr + ' ' + unit);
        spannableString.setSpan(ve(), 0, dataStr.length(), 33);
        spannableString.setSpan(re(), 0, spannableString.length(), 34);
        return spannableString;
    }

    private final ForegroundColorSpan re() {
        return (ForegroundColorSpan) this.textColorSpan.getValue();
    }

    private final AbsoluteSizeSpan ve() {
        return (AbsoluteSizeSpan) this.textSizeSpan.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void xe(PowerDataFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        PowerDataLandActivity.Companion companion = PowerDataLandActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        companion.a(fragmentActivityRequireActivity, this$0.getMDeviceIdMD5(), this$0.mPosition);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        int i11 = this.mPosition;
        String str = "day_power";
        if (i11 != 0 && i11 == 1) {
            str = "week_power";
        }
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = me().E(str);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.PowerDataFragment$subscribeToViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EnergyPowerDataResult energyPowerDataResult) {
                invoke2(energyPowerDataResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EnergyPowerDataResult energyPowerDataResult) {
                Integer protectionPower;
                if (energyPowerDataResult == null) {
                    this.this$0.jf(true);
                }
                if (energyPowerDataResult != null) {
                    PowerDataFragment powerDataFragment = this.this$0;
                    powerDataFragment.jf(powerDataFragment.Ke(energyPowerDataResult.getData()));
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it = energyPowerDataResult.getData().iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(it.next().intValue()));
                    }
                    if (powerDataFragment.Fe()) {
                        powerDataFragment.dayPowerEndTimestamp = energyPowerDataResult.getEndTimestamp();
                        if (powerDataFragment.currentTimestamp > powerDataFragment.dayPowerEndTimestamp) {
                            CurrentPowerResult value = powerDataFragment.me().y().getValue();
                            arrayList.add(Integer.valueOf(value != null ? value.getCurrentPower() : 0));
                            powerDataFragment.numberOfDayPower = 289;
                        }
                        powerDataFragment.dayPowerEndTimestamp = energyPowerDataResult.getEndTimestamp();
                    } else {
                        powerDataFragment.weekPowerEndTimestamp = energyPowerDataResult.getEndTimestamp();
                    }
                    powerDataFragment.lastWeekPower = (Integer) CollectionsKt___CollectionsKt.W(arrayList);
                    PowerProtectionConfig value2 = powerDataFragment.me().M().getValue();
                    powerDataFragment.getMBinding().f33784b.setData(arrayList, powerDataFragment.fe(), powerDataFragment.Fe() ? powerDataFragment.dayPowerEndTimestamp : powerDataFragment.weekPowerEndTimestamp, (!(value2 != null && value2.getEnabled()) || (protectionPower = value2.getProtectionPower()) == null) ? 0 : protectionPower.intValue());
                    powerDataFragment.getMBinding().f33784b.highlightValue((Highlight) null, true);
                    powerDataFragment.getMBinding().f33784b.setScaleX(1.0f);
                }
            }
        };
        mutableLiveDataE.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerDataFragment.Ye(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.I.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_power_data;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        getMBinding().f33784b.setOnDrawHighlightLineListener(new b());
        Calendar calendar = Calendar.getInstance(fe());
        calendar.set(13, 0);
        long j11 = 1000;
        this.currentTimestamp = calendar.getTimeInMillis() / j11;
        calendar.set(12, (calendar.get(12) / 5) * 5);
        this.dayPowerEndTimestamp = calendar.getTimeInMillis() / j11;
        calendar.set(12, 0);
        this.weekPowerEndTimestamp = calendar.getTimeInMillis() / j11;
        getMBinding().f33784b.setOnChartValueSelectedListener(new c());
        getMBinding().f33783a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerDataFragment.xe(this.f51248a, view);
            }
        });
        getMBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerDataFragment.De(this.f51284a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
