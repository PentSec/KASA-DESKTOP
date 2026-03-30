package com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor;

import ag0.c;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.databinding.FragmentThsTriggerBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import eg0.d;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.q;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;
import kotlin.text.s;
import yf0.l;

/* JADX INFO: compiled from: THSTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b0\u00101J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\rH\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\b\u0010\u0016\u001a\u00020\u0005H\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u0012\u0010\u001a\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014J\u0010\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0018H\u0016R\u0016\u0010\u001e\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R \u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010(\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010'R\u0014\u0010/\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010*¨\u00064"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/sensor/THSTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentThsTriggerBinding;", "Lpf0/j;", "ce", "", "checkedId", "je", "Wd", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "le", "temp", "Lcom/tplink/iot/cloud/enumerate/StateOperator;", "tempOp", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "Ed", "humidity", "humidityOp", "Dd", "Leg0/d;", "fe", "getLayoutId", "initView", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "q", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "Lkotlin/Function1;", "", "r", "Lyf0/l;", "mTemperatureTransformer", "s", "mHumidityTransformer", "Od", "()Leg0/d;", "mTempAboveRange", "Gd", "()I", "mDefaultTempAbove", "Sd", "mTempBelowRange", "Ld", "mDefaultTempBelow", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class THSTriggerFragment extends DeviceTriggerBaseFragment<FragmentThsTriggerBinding> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final d f57265x = new d(0, 99);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final d f57266y = new d(1, 100);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f57270v = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, String> mTemperatureTransformer = new l<Integer, String>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.THSTriggerFragment$mTemperatureTransformer$1
        {
            super(1);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final String invoke(int i11) {
            p pVar = p.f81172a;
            String str = String.format("%d%s", Arrays.copyOf(new Object[]{Integer.valueOf(i11), this.this$0.mTempUnit.getUnitText()}, 2));
            j.g(str, "format(format, *args)");
            return str;
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final l<Integer, String> mHumidityTransformer = new l<Integer, String>() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.THSTriggerFragment$mHumidityTransformer$1
        @Override // yf0.l
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final String invoke(int i11) {
            p pVar = p.f81172a;
            String str = String.format("%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(i11)}, 1));
            j.g(str, "format(format, *args)");
            return str;
        }
    };

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.THSTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: THSTriggerFragment.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/sensor/THSTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/sensor/THSTriggerFragment;", "a", "", "DEFAULT_HUMIDITY_ABOVE", "I", "DEFAULT_HUMIDITY_BELOW", "DEFAULT_TEMPERATURE_ABOVE_CELSIUS", "DEFAULT_TEMPERATURE_ABOVE_FAHRENHEIT", "DEFAULT_TEMPERATURE_BELOW_CELSIUS", "DEFAULT_TEMPERATURE_BELOW_FAHRENHEIT", "Leg0/d;", "HUMIDITY_ABOVE_RANGE", "Leg0/d;", "HUMIDITY_BELOW_RANGE", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final THSTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            THSTriggerFragment tHSTriggerFragment = new THSTriggerFragment();
            tHSTriggerFragment.Wc(deviceIdMD5);
            return tHSTriggerFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: THSTriggerFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57271a;

        static {
            int[] iArr = new int[EnumTemperatureUnit.values().length];
            try {
                iArr[EnumTemperatureUnit.CELSIUS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumTemperatureUnit.FAHRENHEIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57271a = iArr;
        }
    }

    private final SmartThingStateReported Dd(int humidity, StateOperator humidityOp) {
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue(String.valueOf(humidity)));
        ThingProperty thingPropertyU = pd().u("current_humidity");
        String dataType = thingPropertyU != null ? thingPropertyU.getDataType() : null;
        if (dataType == null) {
            dataType = StateValueDataType.INT.name();
        } else {
            j.g(dataType, "mBaseViewModel.getThingP…ateValueDataType.INT.name");
        }
        smartThingTriggerState.setDataType(h.F(dataType));
        smartThingTriggerState.setOp(humidityOp);
        smartThingTriggerState.setKey("current_humidity");
        smartThingStateReported.setStateList(q.d(smartThingTriggerState));
        smartThingStateReported.setPending(SmartThingTriggerUtils.f57747a.a());
        return smartThingStateReported;
    }

    private final SmartThingStateReported Ed(int temp, StateOperator tempOp) {
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue(String.valueOf(temp)));
        ThingProperty thingPropertyU = pd().u("current_temp");
        String dataType = thingPropertyU != null ? thingPropertyU.getDataType() : null;
        if (dataType == null) {
            dataType = StateValueDataType.DOUBLE.name();
        } else {
            j.g(dataType, "mBaseViewModel.getThingP…ValueDataType.DOUBLE.name");
        }
        smartThingTriggerState.setDataType(h.F(dataType));
        smartThingTriggerState.setOp(tempOp);
        smartThingTriggerState.setKey("current_temp");
        SmartThingTriggerUtils smartThingTriggerUtils = SmartThingTriggerUtils.f57747a;
        smartThingStateReported.setStateList(r.l(smartThingTriggerState, smartThingTriggerUtils.b(this.mTempUnit)));
        smartThingStateReported.setPending(smartThingTriggerUtils.a());
        return smartThingStateReported;
    }

    private final int Gd() {
        int i11 = b.f57271a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return 40;
        }
        if (i11 == 2) {
            return 104;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final int Ld() {
        int i11 = b.f57271a[this.mTempUnit.ordinal()];
        if (i11 == 1) {
            return 10;
        }
        if (i11 == 2) {
            return 50;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final d Od() {
        return fe();
    }

    private final d Sd() {
        return fe();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Wd() {
        FragmentThsTriggerBinding fragmentThsTriggerBinding = (FragmentThsTriggerBinding) getMBinding();
        RangeableLabelSeekbar seekbarTempAbove = fragmentThsTriggerBinding.f35899i;
        j.g(seekbarTempAbove, "seekbarTempAbove");
        seekbarTempAbove.setVisibility(8);
        RangeableLabelSeekbar seekbarTempBelow = fragmentThsTriggerBinding.f35900k;
        j.g(seekbarTempBelow, "seekbarTempBelow");
        seekbarTempBelow.setVisibility(8);
        RangeableLabelSeekbar seekbarHumidityAbove = fragmentThsTriggerBinding.f35897f;
        j.g(seekbarHumidityAbove, "seekbarHumidityAbove");
        seekbarHumidityAbove.setVisibility(8);
        RangeableLabelSeekbar seekbarHumidityBelow = fragmentThsTriggerBinding.f35898g;
        j.g(seekbarHumidityBelow, "seekbarHumidityBelow");
        seekbarHumidityBelow.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ce() {
        boolean zW = pd().w("current_temp");
        RadioButton radioButton = ((FragmentThsTriggerBinding) getMBinding()).f35895d;
        j.g(radioButton, "mBinding.rbTempAbove");
        radioButton.setVisibility(zW ? 0 : 8);
        RadioButton radioButton2 = ((FragmentThsTriggerBinding) getMBinding()).f35896e;
        j.g(radioButton2, "mBinding.rbTempBelow");
        radioButton2.setVisibility(zW ? 0 : 8);
        boolean zW2 = pd().w("current_humidity");
        RadioButton radioButton3 = ((FragmentThsTriggerBinding) getMBinding()).f35893b;
        j.g(radioButton3, "mBinding.rbHumidityAbove");
        radioButton3.setVisibility(zW2 ? 0 : 8);
        RadioButton radioButton4 = ((FragmentThsTriggerBinding) getMBinding()).f35894c;
        j.g(radioButton4, "mBinding.rbHumidityBelow");
        radioButton4.setVisibility(zW2 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void de(THSTriggerFragment this$0, RadioGroup radioGroup, int i11) {
        j.h(this$0, "this$0");
        this$0.je(i11);
    }

    private final d fe() {
        String strH = com.tplink.iot.Utils.iot.r.h(pd().p());
        if (j.c(strH, "T310")) {
            int i11 = b.f57271a[this.mTempUnit.ordinal()];
            if (i11 == 1) {
                return new d(-20, 60);
            }
            if (i11 == 2) {
                return new d(-4, BR.maybeLater);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (j.c(strH, "T315")) {
            int i12 = b.f57271a[this.mTempUnit.ordinal()];
            if (i12 == 1) {
                return new d(0, 50);
            }
            if (i12 == 2) {
                return new d(32, 122);
            }
            throw new NoWhenBranchMatchedException();
        }
        int i13 = b.f57271a[this.mTempUnit.ordinal()];
        if (i13 == 1) {
            return new d(-20, 60);
        }
        if (i13 == 2) {
            return new d(-4, BR.maybeLater);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void je(int i11) {
        Wd();
        switch (i11) {
            case R.id.rb_humidity_above /* 2131367338 */:
                RangeableLabelSeekbar rangeableLabelSeekbar = ((FragmentThsTriggerBinding) getMBinding()).f35897f;
                j.g(rangeableLabelSeekbar, "mBinding.seekbarHumidityAbove");
                rangeableLabelSeekbar.setVisibility(0);
                break;
            case R.id.rb_humidity_below /* 2131367339 */:
                RangeableLabelSeekbar rangeableLabelSeekbar2 = ((FragmentThsTriggerBinding) getMBinding()).f35898g;
                j.g(rangeableLabelSeekbar2, "mBinding.seekbarHumidityBelow");
                rangeableLabelSeekbar2.setVisibility(0);
                break;
            case R.id.rb_temp_above /* 2131367377 */:
                RangeableLabelSeekbar rangeableLabelSeekbar3 = ((FragmentThsTriggerBinding) getMBinding()).f35899i;
                j.g(rangeableLabelSeekbar3, "mBinding.seekbarTempAbove");
                rangeableLabelSeekbar3.setVisibility(0);
                break;
            case R.id.rb_temp_below /* 2131367378 */:
                RangeableLabelSeekbar rangeableLabelSeekbar4 = ((FragmentThsTriggerBinding) getMBinding()).f35900k;
                j.g(rangeableLabelSeekbar4, "mBinding.seekbarTempBelow");
                rangeableLabelSeekbar4.setVisibility(0);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void le(EnumTemperatureUnit enumTemperatureUnit) {
        this.mTempUnit = enumTemperatureUnit;
        FragmentThsTriggerBinding fragmentThsTriggerBinding = (FragmentThsTriggerBinding) getMBinding();
        RangeableLabelSeekbar rangeableLabelSeekbar = fragmentThsTriggerBinding.f35899i;
        d dVarOd = Od();
        rangeableLabelSeekbar.setMinAndMaxValue(dVarOd.getFirst(), dVarOd.getLast());
        rangeableLabelSeekbar.setValue(Gd());
        RangeableLabelSeekbar rangeableLabelSeekbar2 = fragmentThsTriggerBinding.f35900k;
        d dVarSd = Sd();
        rangeableLabelSeekbar2.setMinAndMaxValue(dVarSd.getFirst(), dVarSd.getLast());
        rangeableLabelSeekbar2.setValue(Ld());
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57270v.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_ths_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        BaseALIoTDevice mCurrentDevice;
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        Object localIoTDevice = (deviceTriggerContainerFragmentRd == null || (mCurrentDevice = deviceTriggerContainerFragmentRd.getMCurrentDevice()) == null) ? null : mCurrentDevice.getLocalIoTDevice();
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        EnumTemperatureUnit enumTempUnit = ioTSubDevice != null ? ioTSubDevice.getEnumTempUnit() : null;
        if (enumTempUnit == null) {
            enumTempUnit = EnumTemperatureUnit.CELSIUS;
        }
        le(enumTempUnit);
        ((FragmentThsTriggerBinding) getMBinding()).f35892a.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                THSTriggerFragment.de(this.f57272a, radioGroup, i11);
            }
        });
        FragmentThsTriggerBinding fragmentThsTriggerBinding = (FragmentThsTriggerBinding) getMBinding();
        fragmentThsTriggerBinding.f35899i.setValueTextTransformer(this.mTemperatureTransformer);
        fragmentThsTriggerBinding.f35900k.setValueTextTransformer(this.mTemperatureTransformer);
        RangeableLabelSeekbar rangeableLabelSeekbar = fragmentThsTriggerBinding.f35897f;
        d dVar = f57265x;
        rangeableLabelSeekbar.setMinAndMaxValue(dVar.getFirst(), dVar.getLast());
        rangeableLabelSeekbar.setValue(80);
        rangeableLabelSeekbar.setValueTextTransformer(this.mHumidityTransformer);
        RangeableLabelSeekbar rangeableLabelSeekbar2 = fragmentThsTriggerBinding.f35898g;
        d dVar2 = f57266y;
        rangeableLabelSeekbar2.setMinAndMaxValue(dVar2.getFirst(), dVar2.getLast());
        rangeableLabelSeekbar2.setValue(20);
        rangeableLabelSeekbar2.setValueTextTransformer(this.mHumidityTransformer);
        ce();
        RadioGroup radioGroup = ((FragmentThsTriggerBinding) getMBinding()).f35892a;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public void jd(SmartThingTrigger thingTrigger) {
        j.h(thingTrigger, "thingTrigger");
        switch (((FragmentThsTriggerBinding) getMBinding()).f35892a.getCheckedRadioButtonId()) {
            case R.id.rb_humidity_above /* 2131367338 */:
                thingTrigger.setStateReported(Dd(((FragmentThsTriggerBinding) getMBinding()).f35897f.getValue(), StateOperator.GT));
                thingTrigger.setEvent(null);
                break;
            case R.id.rb_humidity_below /* 2131367339 */:
                thingTrigger.setStateReported(Dd(((FragmentThsTriggerBinding) getMBinding()).f35898g.getValue(), StateOperator.LT));
                thingTrigger.setEvent(null);
                break;
            case R.id.rb_temp_above /* 2131367377 */:
                thingTrigger.setStateReported(Ed(((FragmentThsTriggerBinding) getMBinding()).f35899i.getValue(), StateOperator.GT));
                thingTrigger.setEvent(null);
                break;
            case R.id.rb_temp_below /* 2131367378 */:
                thingTrigger.setStateReported(Ed(((FragmentThsTriggerBinding) getMBinding()).f35900k.getValue(), StateOperator.LT));
                thingTrigger.setEvent(null);
                break;
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    protected void sd(SmartThingTrigger smartThingTrigger) {
        SmartThingStateReported stateReported;
        List<SmartThingTriggerState> stateList;
        Object next;
        String data;
        Object next2;
        Object next3;
        Integer numK;
        String data2;
        String data3;
        SmartThingTriggerStateValue value;
        if (smartThingTrigger == null || (stateReported = smartThingTrigger.getStateReported()) == null || (stateList = stateReported.getStateList()) == null) {
            return;
        }
        Integer numK2 = null;
        if (!SmartThingTriggerUtils.x(stateReported)) {
            if (SmartThingTriggerUtils.t(stateReported)) {
                Iterator<T> it = stateList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (j.c(((SmartThingTriggerState) next).getKey(), "current_humidity")) {
                            break;
                        }
                    }
                }
                SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next;
                if (smartThingTriggerState != null) {
                    SmartThingTriggerStateValue value2 = smartThingTriggerState.getValue();
                    if (value2 != null && (data = value2.getData()) != null) {
                        j.g(data, "data");
                        numK2 = s.k(data);
                    }
                    StateOperator op2 = smartThingTriggerState.getOp();
                    if (op2 == StateOperator.GT) {
                        ((FragmentThsTriggerBinding) getMBinding()).f35897f.setValue(numK2 != null ? numK2.intValue() : 80);
                        ((FragmentThsTriggerBinding) getMBinding()).f35892a.check(R.id.rb_humidity_above);
                        return;
                    } else {
                        if (op2 == StateOperator.LT) {
                            ((FragmentThsTriggerBinding) getMBinding()).f35898g.setValue(numK2 != null ? numK2.intValue() : 20);
                            ((FragmentThsTriggerBinding) getMBinding()).f35892a.check(R.id.rb_humidity_below);
                            return;
                        }
                        return;
                    }
                }
                return;
            }
            return;
        }
        EnumTemperatureUnit.Companion companion = EnumTemperatureUnit.INSTANCE;
        List<SmartThingTriggerState> list = stateList;
        Iterator<T> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (j.c(((SmartThingTriggerState) next2).getKey(), "temp_unit")) {
                    break;
                }
            }
        }
        SmartThingTriggerState smartThingTriggerState2 = (SmartThingTriggerState) next2;
        le(companion.a((smartThingTriggerState2 == null || (value = smartThingTriggerState2.getValue()) == null) ? null : value.getData()));
        Iterator<T> it3 = list.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next3 = null;
                break;
            } else {
                next3 = it3.next();
                if (j.c(((SmartThingTriggerState) next3).getKey(), "current_temp")) {
                    break;
                }
            }
        }
        SmartThingTriggerState smartThingTriggerState3 = (SmartThingTriggerState) next3;
        if (smartThingTriggerState3 != null) {
            SmartThingTriggerStateValue value3 = smartThingTriggerState3.getValue();
            if (value3 == null || (data3 = value3.getData()) == null) {
                numK = null;
            } else {
                j.g(data3, "data");
                numK = s.k(data3);
            }
            if (numK == null) {
                SmartThingTriggerStateValue value4 = smartThingTriggerState3.getValue();
                if (value4 != null && (data2 = value4.getData()) != null) {
                    j.g(data2, "data");
                    Float fJ = kotlin.text.r.j(data2);
                    if (fJ != null) {
                        numK2 = Integer.valueOf(c.b(fJ.floatValue()));
                    }
                }
                numK = numK2;
            }
            StateOperator op3 = smartThingTriggerState3.getOp();
            if (op3 == StateOperator.GT) {
                ((FragmentThsTriggerBinding) getMBinding()).f35899i.setValue(numK != null ? numK.intValue() : Gd());
                ((FragmentThsTriggerBinding) getMBinding()).f35892a.check(R.id.rb_temp_above);
            } else if (op3 == StateOperator.LT) {
                ((FragmentThsTriggerBinding) getMBinding()).f35900k.setValue(numK != null ? numK.intValue() : Ld());
                ((FragmentThsTriggerBinding) getMBinding()).f35892a.check(R.id.rb_temp_below);
            }
        }
    }
}
