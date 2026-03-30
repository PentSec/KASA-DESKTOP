package com.tplink.libbaseui.base.view.colorbulb;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import rz.f;
import rz.j;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseBottomSheetDialogFragment extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BottomSheetBehavior<FrameLayout> f64324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f64325b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f64326c = false;

    protected abstract void Lc(View view);

    public void Pc() {
        dismissAllowingStateLoss();
    }

    public void Rc(boolean z11) {
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f64324a;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setHideable(z11);
        }
    }

    protected abstract int getLayoutId();

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        Jc();
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        View viewInflate = View.inflate(getContext(), getLayoutId(), null);
        bottomSheetDialog.setContentView(viewInflate);
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.findViewById(f.design_bottom_sheet).setBackgroundColor(0);
            window.setWindowAnimations(j.CustomBottomSheetDialogAnimation);
            if (this.f64325b) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.dimAmount = 0.0f;
                window.setAttributes(attributes);
            }
        }
        if (!this.f64326c) {
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            int i11 = getResources().getDisplayMetrics().heightPixels;
            layoutParams.height = i11;
            viewInflate.setLayoutParams(layoutParams);
            BottomSheetBehavior<FrameLayout> behavior = bottomSheetDialog.getBehavior();
            this.f64324a = behavior;
            behavior.setPeekHeight(i11);
            this.f64324a.setSkipCollapsed(true);
            this.f64324a.setState(3);
        }
        Lc(viewInflate);
        return bottomSheetDialog;
    }

    public void Jc() {
    }
}
