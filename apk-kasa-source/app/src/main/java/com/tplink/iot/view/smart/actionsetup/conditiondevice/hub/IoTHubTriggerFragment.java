package com.tplink.iot.view.smart.actionsetup.conditiondevice.hub;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.tplink.iot.Utils.extension.z;
import com.tplink.iot.cloud.bean.smart.common.SmartThingStateReported;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerStateValue;
import com.tplink.iot.cloud.enumerate.StateOperator;
import com.tplink.iot.cloud.enumerate.StateValueDataType;
import com.tplink.iot.databinding.FragmentIotHubTriggerBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: IoTHubTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/hub/IoTHubTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentIotHubTriggerBinding;", "Lpf0/j;", "Cd", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingStateReported;", "Ad", "", "getLayoutId", "initView", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "<init>", "()V", "r", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class IoTHubTriggerFragment extends DeviceTriggerBaseFragment<FragmentIotHubTriggerBinding> {

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57242q = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.hub.IoTHubTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: IoTHubTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/hub/IoTHubTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/hub/IoTHubTriggerFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final IoTHubTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            IoTHubTriggerFragment ioTHubTriggerFragment = new IoTHubTriggerFragment();
            ioTHubTriggerFragment.Wc(deviceIdMD5);
            return ioTHubTriggerFragment;
        }

        private Companion() {
        }
    }

    private final SmartThingStateReported Ad() {
        SmartThingTriggerState smartThingTriggerState = new SmartThingTriggerState();
        smartThingTriggerState.setKey("in_alarm");
        smartThingTriggerState.setValue(new SmartThingTriggerStateValue("true"));
        smartThingTriggerState.setDataType(StateValueDataType.BOOL);
        smartThingTriggerState.setOp(StateOperator.EQ);
        SmartThingStateReported smartThingStateReported = new SmartThingStateReported();
        smartThingStateReported.setStateList(q.d(smartThingTriggerState));
        return smartThingStateReported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void Cd() {
        RadioButton radioButton = ((FragmentIotHubTriggerBinding) getMBinding()).f32932b;
        j.g(radioButton, "mBinding.rbRingTrigger");
        radioButton.setVisibility(pd().w("in_alarm") ? 0 : 8);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57242q.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_iot_hub_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        Cd();
        RadioGroup radioGroup = ((FragmentIotHubTriggerBinding) getMBinding()).f32931a;
        j.g(radioGroup, "mBinding.radioGroup");
        z.d(radioGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public void jd(SmartThingTrigger thingTrigger) {
        j.h(thingTrigger, "thingTrigger");
        if (((FragmentIotHubTriggerBinding) getMBinding()).f32931a.getCheckedRadioButtonId() == R.id.rb_ring_trigger) {
            thingTrigger.setEvent(null);
            thingTrigger.setStateReported(Ad());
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
        if (smartThingTrigger == null) {
            return;
        }
        if (smartThingTrigger.getStateReported() == null) {
            ((FragmentIotHubTriggerBinding) getMBinding()).f32931a.clearCheck();
        } else if (SmartThingTriggerUtils.f57747a.s(smartThingTrigger)) {
            ((FragmentIotHubTriggerBinding) getMBinding()).f32931a.check(((FragmentIotHubTriggerBinding) getMBinding()).f32932b.getId());
        } else {
            ((FragmentIotHubTriggerBinding) getMBinding()).f32931a.clearCheck();
        }
    }
}
