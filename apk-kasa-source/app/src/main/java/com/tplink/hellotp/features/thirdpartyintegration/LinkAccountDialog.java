package com.tplink.hellotp.features.thirdpartyintegration;

import android.app.Dialog;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.tplink.hellotp.dialogfragment.ActionDialogFragment;
import com.tplink.hellotp.ui.h;
import l1.c;

/* JADX INFO: loaded from: classes3.dex */
public class LinkAccountDialog extends ActionDialogFragment {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View.OnClickListener f21158i = null;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.ActionDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        View.OnClickListener onClickListener;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if ((dialogOnCreateDialog instanceof h) && (onClickListener = this.f21158i) != null) {
            h hVar = (h) dialogOnCreateDialog;
            hVar.i(onClickListener);
            hVar.setCancelable(false);
            hVar.findViewById(c.dialog_rootView).setOnTouchListener(new a());
        }
        setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }
}
