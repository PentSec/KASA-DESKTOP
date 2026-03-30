package com.tplink.iot.musicphonerhythm.views;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MusicRhymeBaseSheetDialog extends BottomSheetDialogFragment implements View.OnClickListener {
    protected abstract void Jc(View view);

    public void Lc() {
        dismissAllowingStateLoss();
    }

    protected abstract int getLayoutId();

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    public Dialog onCreateDialog(Bundle bundle) {
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) super.onCreateDialog(bundle);
        View viewInflate = View.inflate(getContext(), getLayoutId(), null);
        bottomSheetDialog.setContentView(viewInflate);
        Window window = bottomSheetDialog.getWindow();
        if (window != null) {
            window.findViewById(R.id.design_bottom_sheet).setBackgroundColor(0);
            window.setWindowAnimations(R.style.CustomBottomSheetDialogAnimation);
        }
        Jc(viewInflate);
        return bottomSheetDialog;
    }
}
