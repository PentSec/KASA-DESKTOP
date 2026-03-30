package com.tplink.iot.kasaapprating.presentation;

import android.app.Activity;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.feedback.FeedbackActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.iot.kasaapprating.tracking.Event;
import com.tplink.iot.kasaapprating.tracking.PromptInteraction;
import com.tplink.kasa_android.R;

/* JADX INFO: compiled from: AppFeedbackPrompt.java */
/* JADX INFO: loaded from: classes4.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f42105a = "a";

    /* JADX INFO: renamed from: com.tplink.iot.kasaapprating.presentation.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppFeedbackPrompt.java */
    class DialogInterfaceOnClickListenerC0375a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f42106a;

        DialogInterfaceOnClickListenerC0375a(Activity activity) {
            this.f42106a = activity;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            FeedbackActivity.Hh(this.f42106a, true);
            xr.a.a().f(Event.PROMPT_INTERACTION_EVENT, PromptInteraction.USER_GAVE_FEEDBACK.getValue());
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: compiled from: AppFeedbackPrompt.java */
    class b implements DialogInterface.OnClickListener {
        b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            xr.a.a().f(Event.PROMPT_INTERACTION_EVENT, PromptInteraction.USER_DECLINED_FEEDBACK.getValue());
            dialogInterface.dismiss();
        }
    }

    a() {
    }

    private AlertStyleDialogFragment a(Activity activity) {
        AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(activity);
        builderLc.setPositiveButton(R.string.button_send_feedback_uppercase, new DialogInterfaceOnClickListenerC0375a(activity));
        builderLc.setNegativeButton(R.string.button_no_thanks_uppercase, new b());
        AlertStyleDialogFragment alertStyleDialogFragmentGd = AlertStyleDialogFragment.gd(activity.getString(R.string.alert_give_feedback_title), activity.getString(R.string.alert_give_feedback_message), builderLc);
        alertStyleDialogFragmentGd.setCancelable(false);
        alertStyleDialogFragmentGd.pd(true);
        return alertStyleDialogFragmentGd;
    }

    public void b(Activity activity) {
        a(activity).sd((FragmentActivity) activity, f42105a);
    }
}
