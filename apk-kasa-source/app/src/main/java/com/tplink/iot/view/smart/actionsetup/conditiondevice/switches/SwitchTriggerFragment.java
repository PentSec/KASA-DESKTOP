package com.tplink.iot.view.smart.actionsetup.conditiondevice.switches;

import android.view.View;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SwitchTriggerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00072\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/switches/SwitchTriggerFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerSingleChoiceFragment;", "", "Lcom/tplink/iot/model/smart/a;", "Ed", "<init>", "()V", "v", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchTriggerFragment extends DeviceTriggerSingleChoiceFragment {

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57274s = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.conditiondevice.switches.SwitchTriggerFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SwitchTriggerFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/switches/SwitchTriggerFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/switches/SwitchTriggerFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SwitchTriggerFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            SwitchTriggerFragment switchTriggerFragment = new SwitchTriggerFragment();
            switchTriggerFragment.Wc(deviceIdMD5);
            return switchTriggerFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment
    public List<DeviceTriggerSingleChoiceBean> Ed() {
        ArrayList arrayList = new ArrayList();
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "singleClick", SmartThingTriggerUtils.j(pd().q()), null, false, null, 56, null);
        boolean zP = SmartThingTriggerUtils.f57747a.p(getMDeviceIdMD5());
        DeviceTriggerSingleChoiceFragment.Cd(this, arrayList, "doubleClick", SmartThingTriggerUtils.e(pd().q()), null, zP, !zP ? getString(R.string.smart_action_double_click_disabled) : null, 8, null);
        return arrayList;
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment, com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57274s.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.common.DeviceTriggerSingleChoiceFragment, com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
