package com.tplink.iot.view.iotplug.energymonitor.land;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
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
import com.tplink.iot.databinding.FragmentPowerDataLandBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2;
import com.tplink.iot.viewmodel.iotplug.PlugEnergyMonitorViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.CurrentPowerResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.EnergyPowerDataResult;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PowerProtectionConfig;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PowerDataLandFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \\2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001]B\u0007¢\u0006\u0004\bZ\u0010[J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\t\u001a\u00020\u0005H\u0002J \u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0005H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0016\u0010\u0016\u001a\u00020\u00052\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u0014H\u0002J\u0018\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J\b\u0010\u001c\u001a\u00020\u0007H\u0016J\b\u0010\u001d\u001a\u00020\u0007H\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0016R\u0016\u0010!\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00101\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010.R\u0016\u00103\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010.R\u0016\u00105\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010 R\u0018\u00108\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010<\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b:\u0010;R\u001b\u0010@\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b>\u0010?R\u001b\u0010D\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010$\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010$\u001a\u0004\bK\u0010LR\u0016\u0010P\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010$\u001a\u0004\bS\u0010TR\u001b\u0010Y\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010$\u001a\u0004\bW\u0010X¨\u0006^"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/land/PowerDataLandFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentPowerDataLandBinding;", "", "drawX", "", "show", "Lpf0/j;", "Le", "Fe", "x", "y", "showCard", "Ze", "Ve", "", "timestamp", "", "powerData", "ff", "", "data", "Ke", "", "dataStr", "unit", "Landroid/text/SpannableString;", "re", "initView", "Zc", "getLayoutId", "i", "I", "mPosition", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "k", "Lpf0/f;", "ne", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Landroidx/cardview/widget/CardView;", "o", "me", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "p", "J", "currentTimestamp", "q", "dayPowerEndTimestamp", "r", "weekPowerEndTimestamp", "s", "numberOfDayPower", "v", "Ljava/lang/Integer;", "lastWeekPower", "w", "de", "()F", "cardElevation", "Ljava/util/TimeZone;", "je", "()Ljava/util/TimeZone;", "deviceTimeZone", "Ljava/util/Calendar;", "le", "()Ljava/util/Calendar;", "localCalendar", "z", "pe", "()Ljava/lang/String;", "powerUnit", "Ljava/text/SimpleDateFormat;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "fe", "()Ljava/text/SimpleDateFormat;", "daySdfm", "B", "Z", "firstIn", "Landroid/text/style/AbsoluteSizeSpan;", "H", "xe", "()Landroid/text/style/AbsoluteSizeSpan;", "textSizeSpan", "Landroid/text/style/ForegroundColorSpan;", "ve", "()Landroid/text/style/ForegroundColorSpan;", "textColorSpan", "<init>", "()V", "M", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerDataLandFragment extends IoTMVVMBaseFragment<FragmentPowerDataLandBinding> {

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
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
    public Map<Integer, View> L = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            PowerDataLandFragment powerDataLandFragment = this.this$0;
            String mDeviceIdMD5 = powerDataLandFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = powerDataLandFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(powerDataLandFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            return this.this$0.getMBinding().f33803b;
        }
    });

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int numberOfDayPower = 288;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f cardElevation = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$cardElevation$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Float invoke() {
            return Float.valueOf(a30.d.a(4, this.this$0.requireContext()));
        }
    });

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return z.d(this.this$0.ne().getDeviceRegion());
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f localCalendar = kotlin.b.b(new yf0.a<Calendar>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$localCalendar$2
        {
            super(0);
        }

        @Override // yf0.a
        public final Calendar invoke() {
            return Calendar.getInstance(this.this$0.je());
        }
    });

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f powerUnit = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$powerUnit$2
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
    private final pf0.f daySdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$daySdfm$2
        {
            super(0);
        }

        @Override // yf0.a
        public final SimpleDateFormat invoke() {
            SimpleDateFormat simpleDateFormat = y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH:mm  MMM dd, yyyy") : new SimpleDateFormat("hh:mm a  MMM dd, yyyy");
            simpleDateFormat.setTimeZone(this.this$0.je());
            return simpleDateFormat;
        }
    });

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean firstIn = true;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final pf0.f textSizeSpan = kotlin.b.b(new yf0.a<AbsoluteSizeSpan>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$textSizeSpan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final AbsoluteSizeSpan invoke() {
            return new AbsoluteSizeSpan(a30.d.a(34, this.this$0.requireContext()));
        }
    });

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final pf0.f textColorSpan = kotlin.b.b(new yf0.a<ForegroundColorSpan>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$textColorSpan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ForegroundColorSpan invoke() {
            return new ForegroundColorSpan(ContextCompat.getColor(this.this$0.requireContext(), R.color.common_black));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerDataLandFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/iotplug/energymonitor/land/PowerDataLandFragment$a;", "", "", "deviceIdMD5", "", "position", "Lcom/tplink/iot/view/iotplug/energymonitor/land/PowerDataLandFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PowerDataLandFragment a(String deviceIdMD5, int position) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("position", position);
            PowerDataLandFragment powerDataLandFragment = new PowerDataLandFragment();
            powerDataLandFragment.setArguments(bundle);
            return powerDataLandFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PowerDataLandFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/land/PowerDataLandFragment$b", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$a;", "", "drawX", "", "inContentRect", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PowerLineChartV2.a {
        b() {
        }

        @Override // com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2.a
        public void a(float f11, boolean z11) {
            PowerDataLandFragment.this.Le(f11, z11);
        }
    }

    /* JADX INFO: compiled from: PowerDataLandFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/view/iotplug/energymonitor/land/PowerDataLandFragment$c", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements OnChartValueSelectedListener {
        c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            PowerDataLandFragment.this.Ve();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e11, Highlight h11) {
            kotlin.jvm.internal.j.h(e11, "e");
            kotlin.jvm.internal.j.h(h11, "h");
            PowerDataLandFragment.this.Ze(e11.getX(), e11.getY(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void De(PowerDataLandFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.getMBinding().f33802a.highlightValue((Highlight) null, true);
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
            me().setVisibility(0);
        } else {
            me().setVisibility(4);
        }
        if (n00.a.d(requireContext())) {
            me().setTranslationX((Math.min(Math.max(f11 - (me().getWidth() / 2.0f), 0.0f), getMBinding().f33802a.getWidth() - me().getWidth()) - getMBinding().f33802a.getWidth()) + me().getWidth());
        } else {
            me().setTranslationX(Math.min(Math.max(f11 - (me().getWidth() / 2.0f), 0.0f), getMBinding().f33802a.getWidth() - me().getWidth()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ve() {
        getMBinding().f33803b.setCardElevation(0.0f);
        getMBinding().f33803b.setTranslationX(0.0f);
        if (getMBinding().f33804c.getVisibility() != 0) {
            getMBinding().f33803b.setVisibility(0);
        } else {
            getMBinding().f33803b.setVisibility(4);
        }
        if (Fe()) {
            long j11 = this.currentTimestamp;
            CurrentPowerResult value = ne().y().getValue();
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
        getMBinding().f33803b.setVisibility(0);
        getMBinding().f33803b.setCardElevation(de());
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

    private final float de() {
        return ((Number) this.cardElevation.getValue()).floatValue();
    }

    private final SimpleDateFormat fe() {
        return (SimpleDateFormat) this.daySdfm.getValue();
    }

    private final void ff(long j11, int i11) {
        le().setTimeInMillis(j11 * ((long) 1000));
        getMBinding().f33807f.setText(fe().format(le().getTime()));
        if (i11 < 0) {
            getMBinding().f33805d.setText(re("-", ""));
        } else {
            getMBinding().f33805d.setText(re(i11 < 1 ? "<1" : String.valueOf(i11), pe()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone je() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    private final Calendar le() {
        Object value = this.localCalendar.getValue();
        kotlin.jvm.internal.j.g(value, "<get-localCalendar>(...)");
        return (Calendar) value;
    }

    private final CardView me() {
        return (CardView) this.mMarkerView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlugEnergyMonitorViewModel ne() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    private final String pe() {
        return (String) this.powerUnit.getValue();
    }

    private final SpannableString re(String dataStr, String unit) {
        SpannableString spannableString = new SpannableString(dataStr + ' ' + unit);
        spannableString.setSpan(xe(), 0, dataStr.length(), 33);
        spannableString.setSpan(ve(), 0, spannableString.length(), 34);
        return spannableString;
    }

    private final ForegroundColorSpan ve() {
        return (ForegroundColorSpan) this.textColorSpan.getValue();
    }

    private final AbsoluteSizeSpan xe() {
        return (AbsoluteSizeSpan) this.textSizeSpan.getValue();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        int i11 = this.mPosition;
        String str = "day_power";
        if (i11 != 0 && i11 == 1) {
            str = "week_power";
        }
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = ne().E(str);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.PowerDataLandFragment$subscribeToViewModel$1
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
                if (energyPowerDataResult != null) {
                    PowerDataLandFragment powerDataLandFragment = this.this$0;
                    boolean zKe = powerDataLandFragment.Ke(energyPowerDataResult.getData());
                    PowerLineChartV2 powerLineChartV2 = powerDataLandFragment.getMBinding().f33802a;
                    kotlin.jvm.internal.j.g(powerLineChartV2, "mBinding.pemLineChart");
                    powerLineChartV2.setVisibility(zKe ^ true ? 0 : 8);
                    TextView textView = powerDataLandFragment.getMBinding().f33804c;
                    kotlin.jvm.internal.j.g(textView, "mBinding.tvNoData");
                    textView.setVisibility(zKe ? 0 : 8);
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it = energyPowerDataResult.getData().iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(it.next().intValue()));
                    }
                    if (powerDataLandFragment.Fe()) {
                        powerDataLandFragment.dayPowerEndTimestamp = energyPowerDataResult.getEndTimestamp() - ((long) 300);
                        if (powerDataLandFragment.currentTimestamp > powerDataLandFragment.dayPowerEndTimestamp) {
                            CurrentPowerResult value = powerDataLandFragment.ne().y().getValue();
                            arrayList.add(Integer.valueOf(value != null ? value.getCurrentPower() : 0));
                            powerDataLandFragment.numberOfDayPower = 289;
                        }
                    } else {
                        powerDataLandFragment.weekPowerEndTimestamp = energyPowerDataResult.getEndTimestamp() - ((long) 3600);
                    }
                    powerDataLandFragment.lastWeekPower = (Integer) CollectionsKt___CollectionsKt.W(arrayList);
                    PowerProtectionConfig value2 = powerDataLandFragment.ne().M().getValue();
                    powerDataLandFragment.getMBinding().f33802a.setData(arrayList, powerDataLandFragment.je(), powerDataLandFragment.Fe() ? powerDataLandFragment.dayPowerEndTimestamp : powerDataLandFragment.weekPowerEndTimestamp, (!(value2 != null && value2.getEnabled()) || (protectionPower = value2.getProtectionPower()) == null) ? 0 : protectionPower.intValue());
                    if (powerDataLandFragment.Fe() && powerDataLandFragment.firstIn) {
                        powerDataLandFragment.getMBinding().f33802a.zoom(6.0f, 1.0f, 0.0f, 0.0f);
                        powerDataLandFragment.getMBinding().f33802a.moveViewToX(powerDataLandFragment.numberOfDayPower - 1);
                        powerDataLandFragment.firstIn = false;
                    }
                    powerDataLandFragment.getMBinding().f33802a.highlightValue((Highlight) null, true);
                    powerDataLandFragment.getMBinding().f33802a.setScaleX(1.0f);
                }
            }
        };
        mutableLiveDataE.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerDataLandFragment.Ye(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_power_data_land;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        getMBinding().f33802a.setOnDrawHighlightLineListener(new b());
        Calendar calendar = Calendar.getInstance(je());
        calendar.set(13, 0);
        long j11 = 1000;
        this.currentTimestamp = calendar.getTimeInMillis() / j11;
        calendar.set(12, (calendar.get(12) / 5) * 5);
        this.dayPowerEndTimestamp = calendar.getTimeInMillis() / j11;
        calendar.set(12, 0);
        this.weekPowerEndTimestamp = calendar.getTimeInMillis() / j11;
        getMBinding().f33802a.setOnChartValueSelectedListener(new c());
        getMBinding().f33802a.setXAxisLabelCount(7);
        getMBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iotplug.energymonitor.land.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerDataLandFragment.De(this.f51573a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
