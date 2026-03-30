package com.tplink.iot.view.smart.actionsetup.taskdevice.kasa;

import android.view.View;
import android.widget.RadioButton;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentKasaSwitchTriggerBinding;
import com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.i0;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import pf0.h;

/* JADX INFO: compiled from: KasaAutoOffTimerActionFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000eB\u0007¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/kasa/KasaAutoOffTimerActionFragment;", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/DeviceControlBaseFragment;", "Lcom/tplink/iot/databinding/FragmentKasaSwitchTriggerBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingAction;", "thingAction", "qd", "gd", "<init>", "()V", "q", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaAutoOffTimerActionFragment extends DeviceControlBaseFragment<FragmentKasaSwitchTriggerBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f57562p = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.view.smart.actionsetup.taskdevice.kasa.KasaAutoOffTimerActionFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: KasaAutoOffTimerActionFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/kasa/KasaAutoOffTimerActionFragment$a;", "", "", "deviceIdMD5", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/kasa/KasaAutoOffTimerActionFragment;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final KasaAutoOffTimerActionFragment a(String deviceIdMD5) {
            j.h(deviceIdMD5, "deviceIdMD5");
            KasaAutoOffTimerActionFragment kasaAutoOffTimerActionFragment = new KasaAutoOffTimerActionFragment();
            kasaAutoOffTimerActionFragment.Wc(deviceIdMD5);
            return kasaAutoOffTimerActionFragment;
        }

        private Companion() {
        }
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57562p.clear();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    public void gd(SmartThingAction thingAction) {
        j.h(thingAction, "thingAction");
        thingAction.setStateDesired(i0.g(h.a("on", Boolean.FALSE)));
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_kasa_switch_trigger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33218a.setChecked(true);
        RadioButton radioButton = ((FragmentKasaSwitchTriggerBinding) getMBinding()).f33219b;
        j.g(radioButton, "mBinding.rbTurnOn");
        radioButton.setVisibility(8);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.taskdevice.DeviceControlBaseFragment
    protected void qd(SmartThingAction smartThingAction) {
    }
}
