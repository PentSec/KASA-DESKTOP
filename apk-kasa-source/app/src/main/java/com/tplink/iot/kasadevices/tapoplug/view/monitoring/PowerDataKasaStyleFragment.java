package com.tplink.iot.kasadevices.tapoplug.view.monitoring;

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
import com.tplink.iot.databinding.FragmentPowerDataKasaStyleBinding;
import com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2;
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
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: PowerDataKasaStyleFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 ]2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001^B\u0007¢\u0006\u0004\b[\u0010\\J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J \u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0005H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0016\u0010\u0018\u001a\u00020\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0016H\u0002J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u0013H\u0016R\u0016\u0010$\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010.R\u001b\u00104\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010'\u001a\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00106R\u0016\u0010=\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010#R\u0018\u0010@\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u001b\u0010D\u001a\u00020A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\bB\u0010CR\u001b\u0010H\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\bF\u0010GR\u001b\u0010L\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010'\u001a\u0004\bJ\u0010KR\u001b\u0010P\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010'\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010'\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010'\u001a\u0004\bX\u0010Y¨\u0006_"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerDataKasaStyleFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentPowerDataKasaStyleBinding;", "", "isEmpty", "Lpf0/j;", "Ze", "", "drawX", "show", "Fe", "xe", "x", "y", "showCard", "Ve", "Ke", "", "timestamp", "", "powerData", "Ye", "", "data", "De", "", "dataStr", "unit", "Landroid/text/SpannableString;", "ne", "onResume", "initView", "Zc", "getLayoutId", "i", "I", "mPosition", "Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "k", "Lpf0/f;", "le", "()Lcom/tplink/iot/viewmodel/iotplug/PlugEnergyMonitorViewModel;", "mViewModel", "Landroidx/cardview/widget/CardView;", "o", "je", "()Landroidx/cardview/widget/CardView;", "mMarkerView", "Ljava/text/SimpleDateFormat;", "p", "ce", "()Ljava/text/SimpleDateFormat;", "daySdfm", "q", "J", "currentTimestamp", "r", "dayPowerEndTimestamp", "s", "weekPowerEndTimestamp", "v", "numberOfDayPower", "w", "Ljava/lang/Integer;", "lastWeekPower", "Ljava/util/TimeZone;", "de", "()Ljava/util/TimeZone;", "deviceTimeZone", "Ljava/util/Calendar;", "fe", "()Ljava/util/Calendar;", "localCalendar", "z", "me", "()Ljava/lang/String;", "powerUnit", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Wd", "()F", "cardElevation", "Landroid/text/style/AbsoluteSizeSpan;", "B", "re", "()Landroid/text/style/AbsoluteSizeSpan;", "textSizeSpan", "Landroid/text/style/ForegroundColorSpan;", "H", "pe", "()Landroid/text/style/ForegroundColorSpan;", "textColorSpan", "<init>", "()V", "L", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PowerDataKasaStyleFragment extends IoTMVVMBaseFragment<FragmentPowerDataKasaStyleBinding> {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int mPosition;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private long currentTimestamp;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private long dayPowerEndTimestamp;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private long weekPowerEndTimestamp;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private Integer lastWeekPower;
    public Map<Integer, View> I = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<PlugEnergyMonitorViewModel>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final PlugEnergyMonitorViewModel invoke() {
            PowerDataKasaStyleFragment powerDataKasaStyleFragment = this.this$0;
            String mDeviceIdMD5 = powerDataKasaStyleFragment.getMDeviceIdMD5();
            FragmentActivity fragmentActivityRequireActivity = powerDataKasaStyleFragment.requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            return (PlugEnergyMonitorViewModel) ((AndroidViewModel) new ViewModelProvider(fragmentActivityRequireActivity, new IoTViewModelFactory(powerDataKasaStyleFragment.requireActivity(), mDeviceIdMD5)).get(PlugEnergyMonitorViewModel.class));
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mMarkerView = kotlin.b.b(new yf0.a<CardView>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$mMarkerView$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CardView invoke() {
            return this.this$0.getMBinding().f33794b;
        }
    });

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final pf0.f daySdfm = kotlin.b.b(new yf0.a<SimpleDateFormat>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$daySdfm$2
        {
            super(0);
        }

        @Override // yf0.a
        public final SimpleDateFormat invoke() {
            return com.tplink.libbaseui.base.utils.y.u(this.this$0.getContext()) ? new SimpleDateFormat("HH:mm  MMM dd, yyyy") : new SimpleDateFormat("hh:mm a  MMM dd, yyyy");
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int numberOfDayPower = 288;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final pf0.f deviceTimeZone = kotlin.b.b(new yf0.a<TimeZone>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$deviceTimeZone$2
        {
            super(0);
        }

        @Override // yf0.a
        public final TimeZone invoke() {
            return com.tplink.libbaseui.base.utils.z.d(this.this$0.le().getDeviceRegion());
        }
    });

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final pf0.f localCalendar = kotlin.b.b(new yf0.a<Calendar>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$localCalendar$2
        @Override // yf0.a
        public final Calendar invoke() {
            return Calendar.getInstance();
        }
    });

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final pf0.f powerUnit = kotlin.b.b(new yf0.a<String>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$powerUnit$2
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
    private final pf0.f cardElevation = kotlin.b.b(new yf0.a<Float>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$cardElevation$2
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
    private final pf0.f textSizeSpan = kotlin.b.b(new yf0.a<AbsoluteSizeSpan>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$textSizeSpan$2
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
    private final pf0.f textColorSpan = kotlin.b.b(new yf0.a<ForegroundColorSpan>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$textColorSpan$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ForegroundColorSpan invoke() {
            return new ForegroundColorSpan(ContextCompat.getColor(this.this$0.requireContext(), R.color.common_black));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PowerDataKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerDataKasaStyleFragment$a;", "", "", "deviceIdMD5", "", "position", "Lcom/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerDataKasaStyleFragment;", "a", "POSITION", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PowerDataKasaStyleFragment a(String deviceIdMD5, int position) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Bundle bundle = new Bundle();
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putInt("position", position);
            PowerDataKasaStyleFragment powerDataKasaStyleFragment = new PowerDataKasaStyleFragment();
            powerDataKasaStyleFragment.setArguments(bundle);
            return powerDataKasaStyleFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: PowerDataKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerDataKasaStyleFragment$b", "Lcom/tplink/iot/view/iotplug/energymonitor/chart/PowerLineChartV2$a;", "", "drawX", "", "inContentRect", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements PowerLineChartV2.a {
        b() {
        }

        @Override // com.tplink.iot.view.iotplug.energymonitor.chart.PowerLineChartV2.a
        public void a(float f11, boolean z11) {
            PowerDataKasaStyleFragment.this.Fe(f11, z11);
        }
    }

    /* JADX INFO: compiled from: PowerDataKasaStyleFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/kasadevices/tapoplug/view/monitoring/PowerDataKasaStyleFragment$c", "Lcom/github/mikephil/charting/listener/OnChartValueSelectedListener;", "Lcom/github/mikephil/charting/data/Entry;", "e", "Lcom/github/mikephil/charting/highlight/Highlight;", "h", "Lpf0/j;", "onValueSelected", "onNothingSelected", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements OnChartValueSelectedListener {
        c() {
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onNothingSelected() {
            PowerDataKasaStyleFragment.this.Ke();
        }

        @Override // com.github.mikephil.charting.listener.OnChartValueSelectedListener
        public void onValueSelected(Entry e11, Highlight h11) {
            kotlin.jvm.internal.j.h(e11, "e");
            kotlin.jvm.internal.j.h(h11, "h");
            PowerDataKasaStyleFragment.this.Ve(e11.getX(), e11.getY(), true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean De(List<Integer> data) {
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
    public final void Fe(float f11, boolean z11) {
        if (z11) {
            je().setVisibility(0);
        } else {
            je().setVisibility(4);
        }
        je().setTranslationX(Math.min(Math.max(f11 - (je().getWidth() / 2.0f), 0.0f), getMBinding().f33793a.getWidth() - je().getWidth()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ke() {
        getMBinding().f33794b.setCardElevation(0.0f);
        getMBinding().f33794b.setTranslationX(0.0f);
        if (getMBinding().f33795c.getVisibility() != 0) {
            getMBinding().f33794b.setVisibility(0);
        } else {
            getMBinding().f33794b.setVisibility(4);
        }
        if (xe()) {
            long j11 = this.currentTimestamp;
            CurrentPowerResult value = le().y().getValue();
            Ye(j11, value != null ? value.getCurrentPower() : 0);
        } else {
            long j12 = this.weekPowerEndTimestamp;
            Integer num = this.lastWeekPower;
            Ye(j12, num != null ? num.intValue() : -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ve(float f11, float f12, boolean z11) {
        getMBinding().f33794b.setVisibility(0);
        getMBinding().f33794b.setCardElevation(Wd());
        if (!xe()) {
            Ye(this.weekPowerEndTimestamp + ((long) ((((int) f11) - 167) * 3600)), (int) f12);
            return;
        }
        int i11 = (int) f11;
        if (i11 == this.numberOfDayPower - 1) {
            Ye(this.currentTimestamp, (int) f12);
        } else {
            Ye(this.dayPowerEndTimestamp + ((long) ((i11 - 287) * 300)), (int) f12);
        }
    }

    private final float Wd() {
        return ((Number) this.cardElevation.getValue()).floatValue();
    }

    private final void Ye(long j11, int i11) {
        fe().setTimeInMillis(j11 * ((long) 1000));
        ce().setTimeZone(de());
        getMBinding().f33797e.setText(ce().format(fe().getTime()));
        if (i11 < 0) {
            getMBinding().f33796d.setText(ne("0", me()));
        } else {
            getMBinding().f33796d.setText(ne(i11 < 1 ? "<1" : String.valueOf(i11), me()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ze(boolean z11) {
        getMBinding().f33793a.setVisibility(z11 ? 4 : 0);
        TextView textView = getMBinding().f33795c;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvNoData");
        textView.setVisibility(z11 ? 0 : 8);
        CardView cardView = getMBinding().f33794b;
        kotlin.jvm.internal.j.g(cardView, "mBinding.pemMarkerView");
        cardView.setVisibility(z11 ^ true ? 0 : 8);
    }

    private final SimpleDateFormat ce() {
        return (SimpleDateFormat) this.daySdfm.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TimeZone de() {
        Object value = this.deviceTimeZone.getValue();
        kotlin.jvm.internal.j.g(value, "<get-deviceTimeZone>(...)");
        return (TimeZone) value;
    }

    private final Calendar fe() {
        Object value = this.localCalendar.getValue();
        kotlin.jvm.internal.j.g(value, "<get-localCalendar>(...)");
        return (Calendar) value;
    }

    private final CardView je() {
        return (CardView) this.mMarkerView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PlugEnergyMonitorViewModel le() {
        return (PlugEnergyMonitorViewModel) this.mViewModel.getValue();
    }

    private final String me() {
        return (String) this.powerUnit.getValue();
    }

    private final SpannableString ne(String dataStr, String unit) {
        SpannableString spannableString = new SpannableString(dataStr + ' ' + unit);
        spannableString.setSpan(re(), 0, dataStr.length(), 33);
        spannableString.setSpan(pe(), 0, spannableString.length(), 34);
        return spannableString;
    }

    private final ForegroundColorSpan pe() {
        return (ForegroundColorSpan) this.textColorSpan.getValue();
    }

    private final AbsoluteSizeSpan re() {
        return (AbsoluteSizeSpan) this.textSizeSpan.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ve(PowerDataKasaStyleFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (this$0.getMBinding().f33795c.getVisibility() == 8) {
            this$0.getMBinding().f33793a.highlightValue((Highlight) null, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean xe() {
        return this.mPosition == 0;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        int i11 = this.mPosition;
        String str = "day_power";
        if (i11 != 0 && i11 == 1) {
            str = "week_power";
        }
        MutableLiveData<EnergyPowerDataResult> mutableLiveDataE = le().E(str);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<EnergyPowerDataResult, pf0.j> lVar = new yf0.l<EnergyPowerDataResult, pf0.j>() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.PowerDataKasaStyleFragment$subscribeToViewModel$1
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
                    this.this$0.Ze(true);
                }
                if (energyPowerDataResult != null) {
                    PowerDataKasaStyleFragment powerDataKasaStyleFragment = this.this$0;
                    powerDataKasaStyleFragment.Ze(powerDataKasaStyleFragment.De(energyPowerDataResult.getData()));
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it = energyPowerDataResult.getData().iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(it.next().intValue()));
                    }
                    if (powerDataKasaStyleFragment.xe()) {
                        powerDataKasaStyleFragment.dayPowerEndTimestamp = energyPowerDataResult.getEndTimestamp() - ((long) 300);
                        if (powerDataKasaStyleFragment.currentTimestamp > powerDataKasaStyleFragment.dayPowerEndTimestamp) {
                            CurrentPowerResult value = powerDataKasaStyleFragment.le().y().getValue();
                            arrayList.add(Integer.valueOf(value != null ? value.getCurrentPower() : 0));
                            powerDataKasaStyleFragment.numberOfDayPower = 289;
                        }
                    } else {
                        powerDataKasaStyleFragment.weekPowerEndTimestamp = energyPowerDataResult.getEndTimestamp() - ((long) 3600);
                    }
                    powerDataKasaStyleFragment.lastWeekPower = (Integer) CollectionsKt___CollectionsKt.W(arrayList);
                    PowerProtectionConfig value2 = powerDataKasaStyleFragment.le().M().getValue();
                    powerDataKasaStyleFragment.getMBinding().f33793a.setData(arrayList, powerDataKasaStyleFragment.de(), powerDataKasaStyleFragment.xe() ? powerDataKasaStyleFragment.dayPowerEndTimestamp : powerDataKasaStyleFragment.weekPowerEndTimestamp, (!(value2 != null && value2.getEnabled()) || (protectionPower = value2.getProtectionPower()) == null) ? 0 : protectionPower.intValue());
                    powerDataKasaStyleFragment.getMBinding().f33793a.highlightValue((Highlight) null, true);
                    powerDataKasaStyleFragment.getMBinding().f33793a.setScaleX(1.0f);
                }
            }
        };
        mutableLiveDataE.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.u1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PowerDataKasaStyleFragment.Le(lVar, obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.I.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_power_data_kasa_style;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Bundle arguments = getArguments();
        this.mPosition = arguments != null ? arguments.getInt("position") : 0;
        getMBinding().f33793a.setOnDrawHighlightLineListener(new b());
        Calendar calendar = Calendar.getInstance();
        calendar.set(13, 0);
        long j11 = 1000;
        this.currentTimestamp = calendar.getTimeInMillis() / j11;
        calendar.set(12, (calendar.get(12) / 5) * 5);
        this.dayPowerEndTimestamp = calendar.getTimeInMillis() / j11;
        calendar.set(12, 0);
        this.weekPowerEndTimestamp = calendar.getTimeInMillis() / j11;
        Ke();
        getMBinding().f33793a.setOnChartValueSelectedListener(new c());
        getMBinding().getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.kasadevices.tapoplug.view.monitoring.v1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PowerDataKasaStyleFragment.ve(this.f45350a, view);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Calendar calendar = Calendar.getInstance();
        calendar.set(13, 0);
        this.currentTimestamp = calendar.getTimeInMillis() / ((long) 1000);
        Ke();
    }
}
