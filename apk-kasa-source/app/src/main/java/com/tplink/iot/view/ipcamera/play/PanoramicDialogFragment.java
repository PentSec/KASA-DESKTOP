package com.tplink.iot.view.ipcamera.play;

import android.app.Dialog;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.tplink.iot.databinding.DialogFragmentPanoramaBinding;
import com.tplink.iot.viewmodel.ipcamera.play.PanoramaViewModel;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class PanoramicDialogFragment extends DialogFragment implements vv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final PanoramaViewModel f52305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final VideoPlayViewModel f52306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f52307c;

    private PanoramicDialogFragment(PanoramaViewModel panoramaViewModel, VideoPlayViewModel videoPlayViewModel, int i11) {
        this.f52305a = panoramaViewModel;
        this.f52306b = videoPlayViewModel;
        this.f52307c = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Lc() {
        dismiss();
        if (this.f52305a.f59241x.get()) {
            this.f52305a.v0();
        } else {
            this.f52305a.x0(true);
        }
    }

    public static PanoramicDialogFragment Pc(PanoramaViewModel panoramaViewModel, VideoPlayViewModel videoPlayViewModel, int i11) {
        return new PanoramicDialogFragment(panoramaViewModel, videoPlayViewModel, i11);
    }

    private void Rc() {
        new UniversalDialog.a().r(getString(R.string.panorama_disable_block_zone)).v(getString(R.string.common_continue)).t(getString(R.string.common_cancel)).u(new UniversalDialog.d() { // from class: com.tplink.iot.view.ipcamera.play.h2
            @Override // com.tplink.iot.widget.UniversalDialog.d
            public final void a() {
                this.f52640a.Lc();
            }
        }).m().show(getParentFragmentManager(), "");
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.cancel_btn /* 2131362854 */:
            case R.id.nav_close /* 2131366617 */:
                dismiss();
                break;
            case R.id.panorama_180_btn /* 2131366863 */:
                this.f52305a.f59236q.set(180);
                break;
            case R.id.panorama_270_btn /* 2131366864 */:
                this.f52305a.f59236q.set(SubsamplingScaleImageView.ORIENTATION_270);
                break;
            case R.id.panorama_360_btn /* 2131366865 */:
                this.f52305a.f59236q.set(360);
                break;
            case R.id.reset_btn /* 2131367522 */:
                if (!this.f52305a.f59242y.get()) {
                    Lc();
                } else {
                    Rc();
                }
                break;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dialog dialog = getDialog();
        Objects.requireNonNull(dialog);
        dialog.requestWindowFeature(1);
        DialogFragmentPanoramaBinding dialogFragmentPanoramaBinding = (DialogFragmentPanoramaBinding) DataBindingUtil.inflate(layoutInflater, R.layout.dialog_fragment_panorama, viewGroup, true);
        dialogFragmentPanoramaBinding.setLifecycleOwner(this);
        dialogFragmentPanoramaBinding.e(this);
        dialogFragmentPanoramaBinding.f(this.f52305a);
        dialogFragmentPanoramaBinding.d(this.f52306b);
        return dialogFragmentPanoramaBinding.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            getDialog().setCancelable(false);
            getDialog().setCanceledOnTouchOutside(false);
            Window window = getDialog().getWindow();
            if (window != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) requireContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                window.setDimAmount(0.0f);
                window.setBackgroundDrawable(ContextCompat.getDrawable(requireContext(), R.drawable.bg_round_corner_white));
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.windowAnimations = R.style.CustomBottomSheetDialogAnimation;
                attributes.width = -1;
                int i11 = this.f52307c;
                attributes.height = i11 > 0 ? (displayMetrics.heightPixels - i11) + a30.d.a(56, requireContext()) : -2;
                window.setAttributes(attributes);
            }
        }
    }
}
