package com.tplink.iot.view.ipcamera.onboardingv2;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProviders;
import com.tplink.iot.databinding.FragmentCameraAutoUpdateHintBinding;
import com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog;
import com.tplink.iot.viewmodel.ipcamera.onboardingv2.CameraAutoUpdateHintViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class CameraAutoUpdateHintFragment extends OnBoardingFragment<FragmentCameraAutoUpdateHintBinding, CameraAutoUpdateHintViewModel> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AutoUpdateTimePickerDialog f51882e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51883f = 180;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f51884g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f51885i;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(int i11) {
        this.f51883f = i11 * 60;
        ((FragmentCameraAutoUpdateHintBinding) this.f52014a).f31574a.setText(this.f51884g[i11]);
    }

    private void cd() {
        AutoUpdateTimePickerDialog autoUpdateTimePickerDialog = this.f51882e;
        if (autoUpdateTimePickerDialog == null || !autoUpdateTimePickerDialog.isVisible()) {
            AutoUpdateTimePickerDialog autoUpdateTimePickerDialogJc = AutoUpdateTimePickerDialog.Jc(this.f51883f, this.f51885i);
            this.f51882e = autoUpdateTimePickerDialogJc;
            autoUpdateTimePickerDialogJc.Lc(new AutoUpdateTimePickerDialog.a() { // from class: com.tplink.iot.view.ipcamera.onboardingv2.a
                @Override // com.tplink.iot.view.ipcamera.setting.firmware.AutoUpdateTimePickerDialog.a
                public final void J2(int i11) {
                    this.f52022a.Zc(i11);
                }
            });
            this.f51882e.show(getParentFragmentManager(), (String) null);
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    /* JADX INFO: renamed from: Yc, reason: merged with bridge method [inline-methods] */
    public CameraAutoUpdateHintViewModel Tc() {
        return (CameraAutoUpdateHintViewModel) ViewModelProviders.of(this).get(CameraAutoUpdateHintViewModel.class);
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.OnBoardingFragment
    public int getLayoutId() {
        return R.layout.fragment_camera_auto_update_hint;
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.auto_update_time) {
            cd();
        } else {
            if (id2 != R.id.btn_got_it) {
                return;
            }
            Rc();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f52016c.Le();
        boolean zU = com.tplink.libbaseui.base.utils.y.u(getActivity());
        this.f51885i = zU;
        String[] strArrF = zU ? com.tplink.libbaseui.base.widget.v.f() : com.tplink.libbaseui.base.widget.v.e();
        this.f51884g = strArrF;
        ((FragmentCameraAutoUpdateHintBinding) this.f52014a).f31574a.setText(strArrF[this.f51883f / 60]);
    }
}
