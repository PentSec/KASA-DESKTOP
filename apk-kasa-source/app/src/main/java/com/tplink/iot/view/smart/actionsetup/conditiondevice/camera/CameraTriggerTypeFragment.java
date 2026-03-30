package com.tplink.iot.view.smart.actionsetup.conditiondevice.camera;

import android.view.View;
import com.tplink.iot.databinding.FragmentCameraTriggerTypeBinding;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.model.CameraTriggerClassifyType;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraTriggerTypeFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\r\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/camera/CameraTriggerTypeFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentCameraTriggerTypeBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "", "hidden", "onHiddenChanged", "Landroid/view/View;", "v", "onClick", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraTriggerTypeFragment extends DeviceTriggerBaseFragment<FragmentCameraTriggerTypeBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Map<Integer, View> f57213q = new LinkedHashMap();

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57213q.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_trigger_type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        ((FragmentCameraTriggerTypeBinding) getMBinding()).d(this);
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.je(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.item_event_detected || (deviceTriggerContainerFragmentRd = rd()) == null) {
            return;
        }
        deviceTriggerContainerFragmentRd.rd(CameraTriggerClassifyType.EVENT_DETECTED);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.je(false);
        }
    }
}
