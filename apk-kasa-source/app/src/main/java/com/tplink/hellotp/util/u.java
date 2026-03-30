package com.tplink.hellotp.util;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;

/* JADX INFO: compiled from: ProgressDialogUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class u {
    public static void a(FragmentManager fragmentManager, String str) {
        AlertStyleDialogFragment alertStyleDialogFragment;
        if (fragmentManager == null || (alertStyleDialogFragment = (AlertStyleDialogFragment) fragmentManager.findFragmentByTag(str)) == null) {
            return;
        }
        alertStyleDialogFragment.dismissAllowingStateLoss();
    }

    public static void b(FragmentActivity fragmentActivity, FragmentManager fragmentManager, String str, String str2) {
        if (fragmentManager == null) {
            return;
        }
        AlertDialog.Builder builderRc = AlertStyleDialogFragment.Rc(fragmentActivity);
        View viewInflate = fragmentActivity.getLayoutInflater().inflate(u7.j.progress_alert_dialog, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(u7.i.title)).setText(str);
        builderRc.setView(viewInflate);
        AlertStyleDialogFragment alertStyleDialogFragmentGd = (AlertStyleDialogFragment) fragmentManager.findFragmentByTag(str2);
        if (alertStyleDialogFragmentGd == null) {
            alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd("", "", builderRc);
        }
        if (alertStyleDialogFragmentGd.isVisible()) {
            return;
        }
        if (alertStyleDialogFragmentGd.isAdded()) {
            try {
                fragmentManager.beginTransaction().remove(alertStyleDialogFragmentGd).commitNow();
            } catch (IllegalStateException e11) {
                r.b(str2, r.d(e11));
                return;
            }
        }
        alertStyleDialogFragmentGd.sd(fragmentActivity, str2);
    }
}
