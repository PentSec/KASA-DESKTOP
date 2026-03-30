package com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor;

import android.view.View;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumRotateDirection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SensorEventTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016J\u0018\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/sensor/SensorEventTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerSingleChoiceFragment;", "", "isClockwise", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTriggerState;", "Gd", "", "Lcom/tplink/iot/model/smart/a;", "Ed", "triggerItem", "Dd", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SensorEventTriggerFragment extends DeviceTriggerSingleChoiceFragment {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57263s = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.sensor.SensorEventTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SensorEventTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/sensor/SensorEventTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/sensor/SensorEventTriggerFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SensorEventTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            SensorEventTriggerFragment sensorEventTriggerFragment = new SensorEventTriggerFragment();
            sensorEventTriggerFragment.Wc(deviceIdMD5);
            return sensorEventTriggerFragment;
        }

        private Companion() {
        }
    }

    private final SmartThingTriggerState Gd(boolean isClockwise) {
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue("0"));
        smartThingTriggerState.setDataType(StateValueDataType.INT);
        smartThingTriggerState.setKey("rotate_deg");
        smartThingTriggerState.setOp(isClockwise ? StateOperator.GT : StateOperator.LT);
        return smartThingTriggerState;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment
    public List<SmartThingTriggerState> Dd(DeviceTriggerSingleChoiceBean triggerItem) {
        j.h(triggerItem, "triggerItem");
        if (j.c(triggerItem.getTriggerId(), "rotation")) {
            return q.d(Gd(triggerItem.getData() != EnumRotateDirection.ANTICLOCKWISE));
        }
        return null;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment
    public List<DeviceTriggerSingleChoiceBean> Ed() {
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.smart_trigger_motion_detected);
        j.g(string, "getString(R.string.smart_trigger_motion_detected)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "motion", string, null, false, null, 56, null);
        String string2 = getString(R.string.smart_trigger_open);
        j.g(string2, "getString(R.string.smart_trigger_open)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "open", string2, null, false, null, 56, null);
        String string3 = getString(R.string.smart_trigger_close);
        j.g(string3, "getString(R.string.smart_trigger_close)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "close", string3, null, false, null, 56, null);
        String string4 = getString(R.string.smart_trigger_keep_open_one_minute_v2);
        j.g(string4, "getString(R.string.smart…_keep_open_one_minute_v2)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "keepOpen", string4, null, false, null, 56, null);
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "singleClick", SmartThingTriggerUtils.j(pd().q()), null, false, null, 56, null);
        boolean zP = SmartThingTriggerUtils.f57747a.p(getMDeviceIdMD5());
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "doubleClick", SmartThingTriggerUtils.e(pd().q()), null, zP, !zP ? getString(R.string.smart_action_double_click_disabled) : null, 8, null);
        String string5 = getString(R.string.smart_trigger_rotate_clockwise_full_title);
        j.g(string5, "getString(R.string.smart…ate_clockwise_full_title)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "rotation", string5, EnumRotateDirection.CLOCKWISE, false, null, 48, null);
        String string6 = getString(R.string.smart_trigger_rotate_anticlockwise_full_title);
        j.g(string6, "getString(R.string.smart…anticlockwise_full_title)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "rotation", string6, EnumRotateDirection.ANTICLOCKWISE, false, null, 48, null);
        String string7 = getString(R.string.water_leak_detected);
        j.g(string7, "getString(R.string.water_leak_detected)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "waterLeak", string7, null, false, null, 56, null);
        String string8 = getString(R.string.water_leak_solved);
        j.g(string8, "getString(R.string.water_leak_solved)");
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "waterDry", string8, null, false, null, 56, null);
        return arrayList;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment, com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57263s.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment, com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
