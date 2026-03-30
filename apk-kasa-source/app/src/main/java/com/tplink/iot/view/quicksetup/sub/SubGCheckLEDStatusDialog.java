package com.tplink.iot.view.quicksetup.sub;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.databinding.FragmentSubGCheckLedStatusBinding;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class SubGCheckLEDStatusDialog extends BaseBottomSheetDialog<FragmentSubGCheckLedStatusBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SubGViewModel f56519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h2 f56520b;

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void customBehavior(@NonNull BottomSheetBehavior<FrameLayout> bottomSheetBehavior) {
        super.customBehavior(bottomSheetBehavior);
        bottomSheetBehavior.setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public int getLayoutId() {
        return R.layout.fragment_sub_g_check_led_status;
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().fullscreen(false).noDim(false).skipCollapsed(true).topRoundCorner(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.dialog.BaseBottomSheetDialog
    public void initView() {
        SubGViewModel subGViewModel = (SubGViewModel) new ViewModelProvider(requireActivity()).get(SubGViewModel.class);
        this.f56519a = subGViewModel;
        ((FragmentSubGCheckLedStatusBinding) this.mBinding).f35146c.setDynamicImageResource(this, subGViewModel.Y0().s());
        ((FragmentSubGCheckLedStatusBinding) this.mBinding).d(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (getActivity() instanceof h2) {
            this.f56520b = (h2) getActivity();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.btn_next) {
            if (id2 != R.id.iv_close) {
                return;
            }
            dismiss();
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            this.f56520b.Od("SubGSearchingDeviceKasaFragment.TAG", null);
        } else {
            this.f56520b.Od("SubGSearchingDeviceFragment.TAG", null);
        }
    }
}
