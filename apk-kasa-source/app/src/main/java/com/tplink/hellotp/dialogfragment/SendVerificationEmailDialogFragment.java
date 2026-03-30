package com.tplink.hellotp.dialogfragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment;
import com.tplink.hellotp.service.SendVerificationEmailService;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SendVerificationEmailDialogFragment extends DoubleChoiceDialogFragment {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f11153s = SendVerificationEmailDialogFragment.class.getSimpleName() + "_EXTRA_SUB_TEXT";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f11154p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f11155q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private View.OnClickListener f11156r;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DoubleChoiceDialogFragment.c f11157a;

        a(DoubleChoiceDialogFragment.c cVar) {
            this.f11157a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f11157a.dismiss();
            SendVerificationEmailService.a(SendVerificationEmailDialogFragment.this.getActivity(), zd0.a.t(SendVerificationEmailDialogFragment.this.f10983a).E());
            if (SendVerificationEmailDialogFragment.this.f11155q != null) {
                SendVerificationEmailDialogFragment.this.f11155q.onClick(view);
            } else {
                Toast.makeText(SendVerificationEmailDialogFragment.this.getContext(), p.cloud_verification_resend_dialog_message, 0).show();
                SendVerificationEmailDialogFragment.this.getActivity().finish();
            }
        }
    }

    class b implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DoubleChoiceDialogFragment.c f11159a;

        b(DoubleChoiceDialogFragment.c cVar) {
            this.f11159a = cVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f11159a.dismiss();
            if (SendVerificationEmailDialogFragment.this.f11156r != null) {
                SendVerificationEmailDialogFragment.this.f11156r.onClick(view);
            } else if (SendVerificationEmailDialogFragment.this.getActivity() instanceof TPActivity) {
                ((TPActivity) SendVerificationEmailDialogFragment.this.getActivity()).hh();
            }
        }
    }

    private void Ed() {
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            String str = f11153s;
            if (arguments.containsKey(str)) {
                this.f11154p = getArguments().getString(str);
            }
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment, androidx.fragment.app.DialogFragment
    @NonNull
    /* JADX INFO: renamed from: jd */
    public DoubleChoiceDialogFragment.c onCreateDialog(Bundle bundle) {
        DoubleChoiceDialogFragment.c cVarOnCreateDialog = super.onCreateDialog(bundle);
        Ed();
        yd(getString(p.smart_router_verify_account_title));
        if (TextUtils.isEmpty(this.f11154p)) {
            rd(getString(p.smart_router_verify_account_message));
        } else {
            rd(this.f11154p);
        }
        kd(h.graphic_verify_email);
        qd(getString(p.cloud_verification_resend_email).toUpperCase());
        sd(getString(p.new_devices_not_now));
        gd();
        pd(new a(cVarOnCreateDialog));
        td(new b(cVarOnCreateDialog));
        return cVarOnCreateDialog;
    }
}
