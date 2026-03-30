package com.tplink.hellotp.features.onboarding.presetupvalidation;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.service.SendVerificationEmailService;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import u7.f;
import u7.h;
import u7.j;
import u7.p;
import u7.q;
import x7.i;
import xk.b;
import zn.d;

/* JADX INFO: loaded from: classes3.dex */
public class VerifyAccountFragment extends DialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19322f = VerifyAccountFragment.class.getSimpleName() + "TAG_ERROR_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f19323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private View.OnClickListener f19324b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f19325c = new b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f19326d = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f19327e = new d();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VerifyAccountFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SendVerificationEmailService.a(VerifyAccountFragment.this.getActivity(), zd0.a.t(VerifyAccountFragment.this.f19323a).E());
            VerifyAccountFragment verifyAccountFragment = VerifyAccountFragment.this;
            verifyAccountFragment.Pc(verifyAccountFragment.getContext(), VerifyAccountFragment.this.getFragmentManager());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VerifyAccountFragment.this.dismiss();
            if (VerifyAccountFragment.this.getActivity() instanceof TPActivity) {
                ((TPActivity) VerifyAccountFragment.this.getActivity()).hh();
            }
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VerifyAccountFragment.this.dismiss();
            if (VerifyAccountFragment.this.getActivity() instanceof TPActivity) {
                ((TPActivity) VerifyAccountFragment.this.getActivity()).hh();
            }
            VerifyAccountFragment.this.getActivity().finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Pc(Context context, FragmentManager fragmentManager) {
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", context.getString(p.alert_verfication_email_title));
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", context.getString(p.cloud_verification_resend_dialog_message));
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.Jc(this.f19327e);
        infoDialogFragment.show(fragmentManager, f19322f);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f19323a = i.u();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
        String strE = zd0.a.r().E();
        new xk.a(viewInflate).d(new b.C0802b().f0(getString(p.verify_account_title)).W("svg/onboardingpresetup/verify_account.svg").e0(zn.c.b(getContext(), new d.b().d(Integer.valueOf(f.text_body_highlight)).c(), getString(p.smart_router_verify_account_message_2, strE), strE)).V(getString(p.cloud_verification_resend_email)).L(getString(p.account_required_not_now)).T(this.f19325c).J(this.f19326d).S(h.close).R(this.f19324b).E());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AnalyticsUtil.b(null, false);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        super.show(fragmentManager, str);
    }
}
