package com.tplink.iot.view.smart.actionsetup.conditiondevice.energy;

import android.text.Editable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.bean.thing.common.ThingProperty;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.databinding.FragmentThermostatTriggerBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.energy.ThermostatTriggerFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.h;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;
import com.tplinkra.iot.events.EventConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.r;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.s;
import wb0.a;

/* JADX INFO: compiled from: ThermostatTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b)\u0010*J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0002J\b\u0010\u000e\u001a\u00020\u0003H\u0002J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002J\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0014H\u0002J\b\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J\u0012\u0010\u001d\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016R\u0014\u0010!\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/energy/ThermostatTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentThermostatTriggerBinding;", "Lpf0/j;", "Ld", "Lcom/tplink/libtpcontrols/materialnormalcompat/edittext/MaterialEditText;", "et", "Lcom/tplink/iot/cloud/enumerate/StateOperator;", "tempOp", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "Ed", "", "checkId", "ce", "Gd", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "de", "", "text", "", "Sd", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Wd", "getLayoutId", "initView", "onDestroy", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "q", "Z", "mIsTRV", "r", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "Leg0/d;", "s", "Leg0/d;", "mTRVInputTempRange", "<init>", "()V", "w", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThermostatTriggerFragment extends DeviceTriggerBaseFragment<FragmentThermostatTriggerBinding> {

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final eg0.d f57230x = new eg0.d(-9, 60);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final eg0.d f57231y = new eg0.d(16, BR.maybeLater);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Map<Integer, View> f57235v = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final boolean mIsTRV = true;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private eg0.d mTRVInputTempRange = f57230x;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.energy.ThermostatTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThermostatTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/energy/ThermostatTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/energy/ThermostatTriggerFragment;", "a", "Leg0/d;", "trvCelsiusTempRange", "Leg0/d;", "trvFahrenheitTempRange", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ThermostatTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            ThermostatTriggerFragment thermostatTriggerFragment = new ThermostatTriggerFragment();
            thermostatTriggerFragment.Wc(deviceIdMD5);
            return thermostatTriggerFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ThermostatTriggerFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57236a;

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
            f57236a = iArr;
        }
    }

    /* JADX INFO: compiled from: ThermostatTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/smart/actionsetup/conditiondevice/energy/ThermostatTriggerFragment$c", "Lx50/b;", "", "text", "", "isEmpty", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends x50.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ThermostatTriggerFragment f57237b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, ThermostatTriggerFragment thermostatTriggerFragment) {
            super(str);
            this.f57237b = thermostatTriggerFragment;
        }

        @Override // x50.b
        public boolean b(CharSequence text, boolean isEmpty) {
            j.h(text, "text");
            boolean zSd = this.f57237b.Sd(text);
            this.f57237b.Wd(zSd);
            return !isEmpty && zSd;
        }
    }

    /* JADX INFO: compiled from: ThermostatTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/smart/actionsetup/conditiondevice/energy/ThermostatTriggerFragment$d", "Lx50/b;", "", "text", "", "isEmpty", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends x50.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ThermostatTriggerFragment f57238b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, ThermostatTriggerFragment thermostatTriggerFragment) {
            super(str);
            this.f57238b = thermostatTriggerFragment;
        }

        @Override // x50.b
        public boolean b(CharSequence text, boolean isEmpty) {
            j.h(text, "text");
            boolean zSd = this.f57238b.Sd(text);
            this.f57238b.Wd(zSd);
            return !isEmpty && zSd;
        }
    }

    private final SmartThingStateReported Ed(MaterialEditText et2, StateOperator tempOp) {
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        Editable text = et2.getText();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue(text != null ? text.toString() : null));
        ThingProperty thingPropertyU = pd().u("current_temp");
        smartThingTriggerState.setDataType(h.F(thingPropertyU != null ? thingPropertyU.getDataType() : null));
        smartThingTriggerState.setOp(tempOp);
        smartThingTriggerState.setKey("current_temp");
        SmartThingTriggerState smartThingTriggerState2 = new SmartThingTriggerState();
        smartThingTriggerState2.setValue(new SmartThingTriggerStateValue(this.mTempUnit.getValue()));
        smartThingTriggerState2.setDataType(StateValueDataType.STRING);
        smartThingTriggerState2.setOp(StateOperator.EQ);
        smartThingTriggerState2.setKey("temp_unit");
        smartThingStateReported.setStateList(r.l(smartThingTriggerState, smartThingTriggerState2));
        smartThingStateReported.setPending(SmartThingTriggerUtils.f57747a.a());
        return smartThingStateReported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Gd() {
        FragmentThermostatTriggerBinding fragmentThermostatTriggerBinding = (FragmentThermostatTriggerBinding) getMBinding();
        MaterialEditText metTempAbove = fragmentThermostatTriggerBinding.f35820a;
        j.g(metTempAbove, "metTempAbove");
        metTempAbove.setVisibility(8);
        MaterialEditText metTempBelow = fragmentThermostatTriggerBinding.f35821b;
        j.g(metTempBelow, "metTempBelow");
        metTempBelow.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ld() {
        RadioButton radioButton = ((FragmentThermostatTriggerBinding) getMBinding()).f35825f;
        j.g(radioButton, "mBinding.rbWindowOpen");
        radioButton.setVisibility(8);
        boolean z11 = pd().w("current_temp") && pd().w("temp_unit");
        RadioButton radioButton2 = ((FragmentThermostatTriggerBinding) getMBinding()).f35823d;
        j.g(radioButton2, "mBinding.rbTempAbove");
        radioButton2.setVisibility(z11 ? 0 : 8);
        RadioButton radioButton3 = ((FragmentThermostatTriggerBinding) getMBinding()).f35824e;
        j.g(radioButton3, "mBinding.rbTempBelow");
        radioButton3.setVisibility(z11 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Od(ThermostatTriggerFragment this$0, RadioGroup radioGroup, int i11) {
        j.h(this$0, "this$0");
        this$0.ce(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Sd(CharSequence text) {
        String string;
        Integer numK = (text == null || (string = text.toString()) == null) ? null : s.k(string);
        return numK != null && this.mTRVInputTempRange.g(numK.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd(boolean z11) {
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.fe(z11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void ce(int i11) {
        Gd();
        switch (i11) {
            case R.id.rb_temp_above /* 2131367377 */:
                MaterialEditText materialEditText = ((FragmentThermostatTriggerBinding) getMBinding()).f35820a;
                j.g(materialEditText, "mBinding.metTempAbove");
                materialEditText.setVisibility(0);
                ((FragmentThermostatTriggerBinding) getMBinding()).f35820a.requestFocus();
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    z.u(activity);
                }
                Wd(Sd(((FragmentThermostatTriggerBinding) getMBinding()).f35820a.getText()));
                break;
            case R.id.rb_temp_below /* 2131367378 */:
                MaterialEditText materialEditText2 = ((FragmentThermostatTriggerBinding) getMBinding()).f35821b;
                j.g(materialEditText2, "mBinding.metTempBelow");
                materialEditText2.setVisibility(0);
                ((FragmentThermostatTriggerBinding) getMBinding()).f35821b.requestFocus();
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    z.u(activity2);
                }
                Wd(Sd(((FragmentThermostatTriggerBinding) getMBinding()).f35821b.getText()));
                break;
            case R.id.rb_window_open /* 2131367386 */:
                FragmentActivity activity3 = getActivity();
                if (activity3 != null) {
                    z.j(activity3, 0, 1, null);
                }
                ((FragmentThermostatTriggerBinding) getMBinding()).f35820a.clearFocus();
                ((FragmentThermostatTriggerBinding) getMBinding()).f35821b.clearFocus();
                Wd(true);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void de(EnumTemperatureUnit enumTemperatureUnit) {
        eg0.d dVar;
        this.mTempUnit = enumTemperatureUnit;
        int i11 = b.f57236a[enumTemperatureUnit.ordinal()];
        if (i11 == 1) {
            dVar = f57230x;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            dVar = f57231y;
        }
        this.mTRVInputTempRange = dVar;
        ((FragmentThermostatTriggerBinding) getMBinding()).f35821b.setPostfixText(enumTemperatureUnit.getUnitText());
        ((FragmentThermostatTriggerBinding) getMBinding()).f35820a.setPostfixText(enumTemperatureUnit.getUnitText());
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57235v.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_thermostat_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        BaseALIoTDevice mCurrentDevice;
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        Object localIoTDevice = (deviceTriggerContainerFragmentRd == null || (mCurrentDevice = deviceTriggerContainerFragmentRd.getMCurrentDevice()) == null) ? null : mCurrentDevice.getLocalIoTDevice();
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        if (ioTSubDevice != null) {
            EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
            j.g(enumTempUnit, "subDevice.enumTempUnit");
            de(enumTempUnit);
        }
        ((FragmentThermostatTriggerBinding) getMBinding()).f35822c.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: xx.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                ThermostatTriggerFragment.Od(this.f92945a, radioGroup, i11);
            }
        });
        String string = getString(R.string.smart_trigger_input_temperature_hint, Integer.valueOf(this.mTRVInputTempRange.getFirst()), Integer.valueOf(this.mTRVInputTempRange.getLast()));
        j.g(string, "getString(R.string.smart… mTRVInputTempRange.last)");
        MaterialEditText materialEditText = ((FragmentThermostatTriggerBinding) getMBinding()).f35821b;
        materialEditText.setHint(string);
        materialEditText.p(new c(string, this));
        MaterialEditText materialEditText2 = ((FragmentThermostatTriggerBinding) getMBinding()).f35820a;
        materialEditText2.setHint(string);
        materialEditText2.p(new d(string, this));
        Ld();
        RadioGroup radioGroup = ((FragmentThermostatTriggerBinding) getMBinding()).f35822c;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public void jd(SmartThingTrigger thingTrigger) {
        SmartThingStateReported smartThingStateReportedEd;
        j.h(thingTrigger, "thingTrigger");
        ThingEventParams thingEventParams = null;
        switch (((FragmentThermostatTriggerBinding) getMBinding()).f35822c.getCheckedRadioButtonId()) {
            case R.id.rb_temp_above /* 2131367377 */:
                MaterialEditText materialEditText = ((FragmentThermostatTriggerBinding) getMBinding()).f35820a;
                j.g(materialEditText, "mBinding.metTempAbove");
                smartThingStateReportedEd = Ed(materialEditText, StateOperator.GT);
                break;
            case R.id.rb_temp_below /* 2131367378 */:
                MaterialEditText materialEditText2 = ((FragmentThermostatTriggerBinding) getMBinding()).f35821b;
                j.g(materialEditText2, "mBinding.metTempBelow");
                smartThingStateReportedEd = Ed(materialEditText2, StateOperator.LT);
                break;
            case R.id.rb_window_open /* 2131367386 */:
                thingEventParams = new ThingEventParams("windowOpen", null);
                smartThingStateReportedEd = null;
                break;
            default:
                smartThingStateReportedEd = null;
                break;
        }
        thingTrigger.setEvent(thingEventParams);
        thingTrigger.setStateReported(smartThingStateReportedEd);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            a.g(activity);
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
        Object next;
        Object next2;
        Integer numK;
        String data;
        if (smartThingTrigger == null) {
            return;
        }
        if (smartThingTrigger.getEvent() != null) {
            if (j.c(smartThingTrigger.getEvent().getName(), "windowOpen")) {
                ((FragmentThermostatTriggerBinding) getMBinding()).f35822c.check(R.id.rb_window_open);
                return;
            }
            return;
        }
        if (smartThingTrigger.getStateReported() != null) {
            List<SmartThingTriggerState> stateList = smartThingTrigger.getStateReported().getStateList();
            if (stateList != null) {
                Iterator<T> it = stateList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    } else {
                        next2 = it.next();
                        if (j.c(((SmartThingTriggerState) next2).getKey(), "current_temp")) {
                            break;
                        }
                    }
                }
                SmartThingTriggerState smartThingTriggerState = (SmartThingTriggerState) next2;
                if (smartThingTriggerState != null) {
                    SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
                    if (value == null || (data = value.getData()) == null) {
                        numK = null;
                    } else {
                        j.g(data, "data");
                        numK = s.k(data);
                    }
                    StateOperator op2 = smartThingTriggerState.getOp();
                    if (numK != null && op2 == StateOperator.GT) {
                        ((FragmentThermostatTriggerBinding) getMBinding()).f35820a.setText(numK.toString());
                        ((FragmentThermostatTriggerBinding) getMBinding()).f35822c.check(R.id.rb_temp_above);
                    } else if (numK != null && op2 == StateOperator.LT) {
                        ((FragmentThermostatTriggerBinding) getMBinding()).f35821b.setText(numK.toString());
                        ((FragmentThermostatTriggerBinding) getMBinding()).f35822c.check(R.id.rb_temp_below);
                    }
                }
            }
            if (stateList != null) {
                Iterator<T> it2 = stateList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it2.next();
                        if (j.c(((SmartThingTriggerState) next).getKey(), "temp_unit")) {
                            break;
                        }
                    }
                }
                SmartThingTriggerState smartThingTriggerState2 = (SmartThingTriggerState) next;
                if (smartThingTriggerState2 != null) {
                    EnumTemperatureUnit.Companion companion = EnumTemperatureUnit.INSTANCE;
                    SmartThingTriggerStateValue value2 = smartThingTriggerState2.getValue();
                    de(companion.a(value2 != null ? value2.getData() : null));
                }
            }
        }
    }
}
