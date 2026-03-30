package com.tplink.iot.view.smart.actionsetup.conditiondevice.common;

import android.view.View;
import android.widget.RadioGroup;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.databinding.FragmentKasaSwitchTriggerBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceOnOffTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0014J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceOnOffTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSwitchTriggerBinding;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTriggerState;", DefaultStatesBean.KEY_STATE, "", "Dd", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "Cd", "Ad", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "q", "I", "mTurnOnId", "r", "mTurnOffId", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DeviceOnOffTriggerFragment extends DeviceTriggerBaseFragment<FragmentKasaSwitchTriggerBinding> {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57219s = new LinkedHashMap();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final int mTurnOnId = R.id.rb_turn_on;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final int mTurnOffId = R.id.rb_turn_off;

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceOnOffTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceOnOffTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceOnOffTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceOnOffTriggerFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final DeviceOnOffTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            DeviceOnOffTriggerFragment deviceOnOffTriggerFragment = new DeviceOnOffTriggerFragment();
            deviceOnOffTriggerFragment.Wc(deviceIdMD5);
            return deviceOnOffTriggerFragment;
        }

        private Companion() {
        }
    }

    private final SmartThingStateReported Ad() {
        return SmartThingTriggerUtils.c();
    }

    private final SmartThingStateReported Cd() {
        return SmartThingTriggerUtils.d();
    }

    private final boolean Dd(SmartThingTriggerState state) {
        return j.c(state.getKey(), "on") && state.getDataType() == StateValueDataType.BOOL && state.getOp() == StateOperator.EQ;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57219s.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_switch_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        RadioGroup radioGroup = ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c;
        j.g(radioGroup, "mBinding.rgTurnDevice");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public void jd(SmartThingTrigger thingTrigger) {
        j.h(thingTrigger, "thingTrigger");
        switch (((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c.getCheckedRadioButtonId()) {
            case R.id.rb_turn_off /* 2131367381 */:
                thingTrigger.setStateReported(Ad());
                break;
            case R.id.rb_turn_on /* 2131367382 */:
                thingTrigger.setStateReported(Cd());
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
        SmartThingTriggerState smartThingTriggerState;
        if (smartThingTrigger == null || (stateReported = smartThingTrigger.getStateReported()) == null || (stateList = stateReported.getStateList()) == null || (smartThingTriggerState = (SmartThingTriggerState) CollectionsKt___CollectionsKt.O(stateList, 0)) == null || !Dd(smartThingTriggerState)) {
            return;
        }
        SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
        ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c.check(Boolean.parseBoolean(value != null ? value.getData() : null) ? this.mTurnOnId : this.mTurnOffId);
    }
}
