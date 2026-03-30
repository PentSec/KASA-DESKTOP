package com.tplink.iot.kasaapprating.presentation;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.t;
import com.tplink.iot.kasaapprating.tracking.Event;
import com.tplink.iot.kasaapprating.tracking.PromptInteraction;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: AppStoreRatingPrompt.java */
/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f42109a = "b";

    /* JADX INFO: compiled from: AppStoreRatingPrompt.java */
    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f42110a;

        a(Activity activity) {
            this.f42110a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            t.g(this.f42110a, this.f42110a.getApplicationInfo().packageName);
            xr.a.a().f(Event.PROMPT_INTERACTION_EVENT, PromptInteraction.USER_GAVE_APP_STORE_RATING.getValue());
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.kasaapprating.presentation.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppStoreRatingPrompt.java */
    class DialogInterfaceOnClickListenerC0376b implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC0376b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            xr.a.a().f(Event.PROMPT_INTERACTION_EVENT, PromptInteraction.USER_DECLINED_APP_STORE_RATING.getValue());
            dialogInterface.dismiss();
        }
    }

    b() {
    }

    private AlertStyleDialogFragment a(Activity activity) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setPositiveButton(R.string.app_feedback_rate_kasa, new a(activity));
        builderLc.setNegativeButton(R.string.button_no_thanks_uppercase, new DialogInterfaceOnClickListenerC0376b());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(activity.getString(R.string.alert_glad_you_enjoy_kasa_title), activity.getString(R.string.alert_glad_you_enjoy_kasa_message), builderLc);
        alertStyleDialogFragmentGd.setCancelable(false);
        alertStyleDialogFragmentGd.pd(true);
        return alertStyleDialogFragmentGd;
    }

    public void b(Activity activity) {
        a(activity).sd((FragmentActivity) activity, f42109a);
    }
}
