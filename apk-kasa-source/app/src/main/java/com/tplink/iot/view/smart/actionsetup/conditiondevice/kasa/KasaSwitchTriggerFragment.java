package com.tplink.iot.view.smart.actionsetup.conditiondevice.kasa;

import android.view.View;
import android.widget.RadioButton;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.databinding.FragmentKasaSwitchTriggerBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.iot.view.smart.utils.e;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaSwitchTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0015\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/kasa/KasaSwitchTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSwitchTriggerBinding;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "Dd", "selfAction", "", "Ld", "Gd", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTriggerState;", DefaultStatesBean.KEY_STATE, "Ed", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "Cd", "Ad", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaSwitchTriggerFragment extends DeviceTriggerBaseFragment<FragmentKasaSwitchTriggerBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57246q = new LinkedHashMap();

    private final SmartThingStateReported Ad() {
        return SmartThingTriggerUtils.c();
    }

    private final SmartThingStateReported Cd() {
        return SmartThingTriggerUtils.d();
    }

    private final SmartThingAction Dd() {
        ActionSetupViewModel actionSetupViewModelUd;
        SmartInfo smartInfoZ;
        SmartAction actionSetting;
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        Object obj = null;
        List<SmartThingAction> things = (deviceTriggerContainerFragmentRd == null || (actionSetupViewModelUd = deviceTriggerContainerFragmentRd.ud()) == null || (smartInfoZ = actionSetupViewModelUd.Z()) == null || (actionSetting = smartInfoZ.getActionSetting()) == null) ? null : actionSetting.getThings();
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd2 = rd();
        BaseALIoTDevice mCurrentDevice = deviceTriggerContainerFragmentRd2 != null ? deviceTriggerContainerFragmentRd2.getMCurrentDevice() : null;
        List<SmartThingAction> list = things;
        if ((list == null || list.isEmpty()) || mCurrentDevice == null) {
            return null;
        }
        Iterator<T> it = things.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (j.c(((SmartThingAction) next).getThingName(), mCurrentDevice.getDeviceId())) {
                obj = next;
                break;
            }
        }
        return (SmartThingAction) obj;
    }

    private final boolean Ed(SmartThingTriggerState state) {
        return j.c(state.getKey(), "on") && state.getDataType() == StateValueDataType.BOOL && state.getOp() == StateOperator.EQ;
    }

    private final boolean Gd(SmartThingAction selfAction) {
        return selfAction == null;
    }

    private final boolean Ld(SmartThingAction selfAction) {
        return selfAction == null || e.B(selfAction);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57246q.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_switch_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c.check(R.id.rb_turn_on);
        SmartThingAction smartThingActionDd = Dd();
        RadioButton radioButton = ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33219b;
        j.g(radioButton, "mBinding.rbTurnOn");
        radioButton.setVisibility(Ld(smartThingActionDd) ? 0 : 8);
        RadioButton radioButton2 = ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33218a;
        j.g(radioButton2, "mBinding.rbTurnOff");
        radioButton2.setVisibility(Gd(smartThingActionDd) ? 0 : 8);
        int childCount = ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c.getChildAt(i11);
            if (childAt instanceof RadioButton) {
                if (childAt.getVisibility() == 0) {
                    ((RadioButton) childAt).setChecked(true);
                    return;
                }
            }
        }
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
        if (smartThingTrigger == null || (stateReported = smartThingTrigger.getStateReported()) == null || (stateList = stateReported.getStateList()) == null || (smartThingTriggerState = (SmartThingTriggerState) CollectionsKt___CollectionsKt.O(stateList, 0)) == null || !Ed(smartThingTriggerState)) {
            return;
        }
        SmartThingTriggerStateValue value = smartThingTriggerState.getValue();
        ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33220c.check(Boolean.parseBoolean(value != null ? value.getData() : null) ? R.id.rb_turn_on : R.id.rb_turn_off);
    }
}
