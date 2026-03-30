package com.tplink.iot.view.smart.actionsetup.taskdevice.energy;

import android.text.Editable;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentThermostatControlBinding;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlContainerFragment;
import com.tplink.iot.view.smart.actionsetup.taskdevice.energy.ThermostatControlFragment;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.sub.IoTSubDevice;
import com.tplink.libtapoiotnetwork.enumerate.EnumTemperatureUnit;
import com.tplink.libtpcontrols.materialnormalcompat.edittext.MaterialEditText;
import com.tplinkra.iot.events.EventConstants;
import eg0.d;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.s;
import wb0.a;

/* JADX INFO: compiled from: ThermostatControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b!\u0010\"J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0003H\u0002J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u0012\u0010\u0018\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0016H\u0016R\u0016\u0010\u001c\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006%"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/energy/ThermostatControlFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentThermostatControlBinding;", "Lpf0/j;", "Cd", "", "checkId", "Ld", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "unit", "Od", "Ad", "yd", "", "text", "", "Ed", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "Gd", "getLayoutId", "initView", "onDestroy", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "p", "Lcom/tplink/libtapoiotnetwork/enumerate/EnumTemperatureUnit;", "mTempUnit", "Leg0/d;", "q", "Leg0/d;", "mTRVInputTempRange", "<init>", "()V", "s", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ThermostatControlFragment extends DeviceControlBaseFragment<FragmentThermostatControlBinding> {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final d f57546v = new d(5, 30);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final d f57547w = new d(41, 86);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f57550r = new LinkedHashMap();

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private EnumTemperatureUnit mTempUnit = EnumTemperatureUnit.CELSIUS;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private d mTRVInputTempRange = f57546v;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.energy.ThermostatControlFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ThermostatControlFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\f"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/energy/ThermostatControlFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/energy/ThermostatControlFragment;", "a", "Leg0/d;", "trvCelsiusTempRange", "Leg0/d;", "trvFahrenheitTempRange", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final ThermostatControlFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            ThermostatControlFragment thermostatControlFragment = new ThermostatControlFragment();
            thermostatControlFragment.Wc(deviceIdMD5);
            return thermostatControlFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: ThermostatControlFragment.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57551a;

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
            f57551a = iArr;
        }
    }

    /* JADX INFO: compiled from: ThermostatControlFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/view/smart/actionsetup/taskdevice/energy/ThermostatControlFragment$c", "Lx50/b;", "", "text", "", "isEmpty", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends x50.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ThermostatControlFragment f57552b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, ThermostatControlFragment thermostatControlFragment) {
            super(str);
            this.f57552b = thermostatControlFragment;
        }

        @Override // x50.b
        public boolean b(CharSequence text, boolean isEmpty) {
            j.h(text, "text");
            boolean zEd = this.f57552b.Ed(text);
            this.f57552b.Gd(zEd);
            return !isEmpty && zEd;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ad() {
        MaterialEditText metTemp = ((FragmentThermostatControlBinding) getMBinding()).f35812a;
        j.g(metTemp, "metTemp");
        metTemp.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd() {
        FragmentThermostatControlBinding fragmentThermostatControlBinding = (FragmentThermostatControlBinding) getMBinding();
        RadioButton rbHeatingTo = fragmentThermostatControlBinding.f35814c;
        j.g(rbHeatingTo, "rbHeatingTo");
        rbHeatingTo.setVisibility(jd().s("target_temp") && jd().s("temp_unit") ? 0 : 8);
        RadioButton rbOff = fragmentThermostatControlBinding.f35815d;
        j.g(rbOff, "rbOff");
        rbOff.setVisibility(jd().s("frost_protection_on") ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Dd(ThermostatControlFragment this$0, RadioGroup radioGroup, int i11) {
        j.h(this$0, "this$0");
        this$0.Ld(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Ed(CharSequence text) {
        String string;
        Integer numK = (text == null || (string = text.toString()) == null) ? null : s.k(string);
        return numK != null && this.mTRVInputTempRange.g(numK.intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Gd(boolean z11) {
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        if (deviceControlContainerFragmentPd != null) {
            deviceControlContainerFragmentPd.Sd(z11);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Ld(int i11) {
        Ad();
        if (i11 == R.id.rb_heating_to) {
            MaterialEditText materialEditText = ((FragmentThermostatControlBinding) getMBinding()).f35812a;
            j.g(materialEditText, "mBinding.metTemp");
            materialEditText.setVisibility(0);
            ((FragmentThermostatControlBinding) getMBinding()).f35812a.requestFocus();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                z.u(activity);
            }
        } else if (i11 == R.id.rb_off) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                MaterialEditText materialEditText2 = ((FragmentThermostatControlBinding) getMBinding()).f35812a;
                j.g(materialEditText2, "mBinding.metTemp");
                z.l(activity2, materialEditText2, 0, 2, null);
            }
            ((FragmentThermostatControlBinding) getMBinding()).f35812a.clearFocus();
        }
        yd();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Od(EnumTemperatureUnit enumTemperatureUnit) {
        d dVar;
        this.mTempUnit = enumTemperatureUnit;
        int i11 = b.f57551a[enumTemperatureUnit.ordinal()];
        if (i11 == 1) {
            dVar = f57546v;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            dVar = f57547w;
        }
        this.mTRVInputTempRange = dVar;
        ((FragmentThermostatControlBinding) getMBinding()).f35812a.setPostfixText(enumTemperatureUnit.getUnitText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void yd() {
        int checkedRadioButtonId = ((FragmentThermostatControlBinding) getMBinding()).f35813b.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.rb_heating_to) {
            Gd(Ed(((FragmentThermostatControlBinding) getMBinding()).f35812a.getText()));
        } else if (checkedRadioButtonId != R.id.rb_off) {
            Gd(false);
        } else {
            Gd(true);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57550r.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        String string;
        Integer numK;
        j.h(thingAction, "thingAction");
        HashMap map = new HashMap();
        int checkedRadioButtonId = ((FragmentThermostatControlBinding) getMBinding()).f35813b.getCheckedRadioButtonId();
        if (checkedRadioButtonId == R.id.rb_heating_to) {
            map.put("temp_unit", this.mTempUnit.getValue());
            Editable text = ((FragmentThermostatControlBinding) getMBinding()).f35812a.getText();
            if (text != null && (string = text.toString()) != null && (numK = s.k(string)) != null) {
                map.put("target_temp", Integer.valueOf(numK.intValue()));
            }
            map.put("frost_protection_on", Boolean.FALSE);
        } else if (checkedRadioButtonId == R.id.rb_off) {
            map.put("frost_protection_on", Boolean.TRUE);
        }
        thingAction.setStateDesired(map);
        thingAction.setService(null);
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_thermostat_control;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        BaseALIoTDevice mCurrentDevice;
        DeviceControlContainerFragment deviceControlContainerFragmentPd = pd();
        Object localIoTDevice = (deviceControlContainerFragmentPd == null || (mCurrentDevice = deviceControlContainerFragmentPd.getMCurrentDevice()) == null) ? null : mCurrentDevice.getLocalIoTDevice();
        IoTSubDevice ioTSubDevice = localIoTDevice instanceof IoTSubDevice ? (IoTSubDevice) localIoTDevice : null;
        if (ioTSubDevice != null) {
            EnumTemperatureUnit enumTempUnit = ioTSubDevice.getEnumTempUnit();
            j.g(enumTempUnit, "subDevice.enumTempUnit");
            Od(enumTempUnit);
        }
        ((FragmentThermostatControlBinding) getMBinding()).f35813b.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: yx.a
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i11) {
                ThermostatControlFragment.Dd(this.f93487a, radioGroup, i11);
            }
        });
        String string = getString(R.string.smart_trigger_input_temperature_hint, Integer.valueOf(this.mTRVInputTempRange.getFirst()), Integer.valueOf(this.mTRVInputTempRange.getLast()));
        j.g(string, "getString(R.string.smart… mTRVInputTempRange.last)");
        ((FragmentThermostatControlBinding) getMBinding()).f35812a.setHint(string);
        ((FragmentThermostatControlBinding) getMBinding()).f35812a.p(new c(string, this));
        Cd();
        RadioGroup radioGroup = ((FragmentThermostatControlBinding) getMBinding()).f35813b;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            a.g(activity);
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
        Map<String, Object> stateDesired = smartThingAction != null ? smartThingAction.getStateDesired() : null;
        if (stateDesired == null) {
            ((FragmentThermostatControlBinding) getMBinding()).f35813b.check(R.id.rb_heating_to);
            return;
        }
        Object obj = stateDesired.get("frost_protection_on");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        if (bool != null) {
            if (bool.booleanValue()) {
                ((FragmentThermostatControlBinding) getMBinding()).f35813b.check(R.id.rb_off);
            } else {
                ((FragmentThermostatControlBinding) getMBinding()).f35813b.check(R.id.rb_heating_to);
                Object obj2 = stateDesired.get("temp_unit");
                Od(EnumTemperatureUnit.INSTANCE.a(obj2 instanceof String ? (String) obj2 : null));
                Object obj3 = stateDesired.get("target_temp");
                Number number = obj3 instanceof Number ? (Number) obj3 : null;
                Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
                if (numValueOf != null) {
                    ((FragmentThermostatControlBinding) getMBinding()).f35812a.setText(numValueOf.toString());
                }
            }
        }
        yd();
    }
}
