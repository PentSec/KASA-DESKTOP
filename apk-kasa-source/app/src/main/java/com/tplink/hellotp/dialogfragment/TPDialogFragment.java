package com.tplink.hellotp.dialogfragment;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.util.r;

/* JADX INFO: loaded from: classes3.dex */
public class TPDialogFragment extends DialogFragment {
    public static boolean Jc(Dialog dialog) {
        if (dialog == null || !dialog.isShowing()) {
            return false;
        }
        return Pc(dialog);
    }

    private static boolean Pc(Dialog dialog) {
        Context baseContext = ((ContextWrapper) dialog.getContext()).getBaseContext();
        if (!(baseContext instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) baseContext;
        return (activity.isFinishing() ^ true) && (activity.isDestroyed() ^ true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void Lc(View view) {
        if (view == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager.isActive()) {
            inputMethodManager.hideSoftInputFromWindow(view.getApplicationWindowToken(), 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            if (Jc(getDialog())) {
                super.dismiss();
            }
        } catch (IllegalArgumentException e11) {
            r.b(getClass().getSimpleName(), Log.getStackTraceString(e11));
        } catch (Exception e12) {
            r.b(getClass().getSimpleName(), Log.getStackTraceString(e12));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (IllegalArgumentException e11) {
            r.b(str, Log.getStackTraceString(e11));
        } catch (Exception e12) {
            r.b(str, Log.getStackTraceString(e12));
        }
    }
}
