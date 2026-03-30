package com.tplink.iot.view.quicksetup.sub.camerainstallguide;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.StringRes;
import com.tplink.iot.databinding.FragmentSubCameraFinalCompleteBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SubCameraInstallCompleteFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0003J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\u001a\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallCompleteFragment;", "Lcom/tplink/iot/view/quicksetup/sub/camerainstallguide/SubCameraInstallBaseFragment;", "Lcom/tplink/iot/databinding/FragmentSubCameraFinalCompleteBinding;", "", "Wc", "Landroid/view/View;", "v", "Lpf0/j;", "onClick", "getLayoutId", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SubCameraInstallCompleteFragment extends SubCameraInstallBaseFragment<FragmentSubCameraFinalCompleteBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f56652k = new LinkedHashMap();

    @StringRes
    private final int Wc() {
        return sx.e.a(Vc().getSubDeviceModel()) ? R.string.onboarding_sub_camera_doorbell_mount_successfully : R.string.onboarding_sub_camera_ready_for_use;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f56652k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_sub_camera_final_complete;
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_done) {
            getMStepShowCallback().L9();
        } else {
            super.onClick(view);
        }
    }

    @Override // com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallBaseFragment, com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.iot.devicecommon.view.base.DataBindingBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        ((FragmentSubCameraFinalCompleteBinding) getMBinding()).f34926b.setImageResource(Vc().getCameraSetupResources().v());
        ((FragmentSubCameraFinalCompleteBinding) getMBinding()).f34930f.setText(Wc());
    }
}
