package com.tplink.hellotp.features.legalconsent.returninguser;

import android.content.Intent;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.accountmanagement.createaccount.TermsOfUseWebViewFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iotclient.ClientFactory;
import u7.i;
import u7.j;
import u7.p;
import zn.c;

/* JADX INFO: loaded from: classes3.dex */
public class TermsOfUseUpdatedFragment extends AbstractMvpFragment<e, d> implements e, pn.d, CompoundButton.OnCheckedChangeListener {
    public static final String A = TermsOfUseUpdatedFragment.class.getSimpleName() + "._EXTRA_IS_DEVICE_ONBOARDING";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f17937z = "TermsOfUseUpdatedFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AddDeviceViewType f17938i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f17939k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f17940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f17941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f17942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CheckBox f17943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private CheckBox f17944s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f17945v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f17946w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f17947x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    View.OnClickListener f17948y = new a();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            com.tplink.hellotp.tpanalytics.a.d(((TPFragment) TermsOfUseUpdatedFragment.this).f21517a, TermsOfUseUpdatedFragment.this.f17943r.isChecked());
            TermsOfUseUpdatedFragment.this.getPresenter().V0(TermsOfUseUpdatedFragment.this.f17943r.isChecked());
            if (TermsOfUseUpdatedFragment.this.f17946w) {
                zd0.a.r().C0(true);
            }
            if (TermsOfUseUpdatedFragment.this.f17945v) {
                zd0.a.r().D0(true);
            } else {
                TermsOfUseUpdatedFragment.this.requireActivity().finish();
            }
        }
    }

    private void De() {
        if (getActivity() != null) {
            Intent intent = new Intent();
            intent.putExtra(A, this.f17938i.getValue());
            getActivity().setResult(-1, intent);
            getActivity().finish();
        }
    }

    private void Fe() {
        if (me()) {
            this.f17940o.setText(p.gdpr_terms_of_use_desc_1);
            return;
        }
        boolean z11 = this.f17946w;
        if (z11 && this.f17945v) {
            this.f17940o.setText(getString(p.account_privacy_update_sub_title_1, getString(p.about_privacy_policy), getString(p.about_terms_of_use)));
        } else if (z11) {
            this.f17940o.setText(getString(p.account_pp_tou_update_desc_1, getString(p.about_privacy_policy)));
        } else {
            this.f17940o.setText(getString(p.account_pp_tou_update_desc_1, getString(p.about_terms_of_use)));
        }
        this.f17941p.setVisibility(this.f17947x ? 0 : 8);
        this.f17941p.setText(getString(p.account_privacy_update_sub_title_2, getString(p.check_experience_improvement_sub_str)));
    }

    private void Ke() {
        String string;
        boolean z11 = this.f17947x;
        int i11 = z11 ? p.account_pp_tou_ueip_update_title_1 : p.account_pp_tou_update_title_1;
        boolean z12 = this.f17946w;
        if (z12 && this.f17945v) {
            string = getString(z11 ? p.account_privacy_update_title_2 : p.account_privacy_update_title);
        } else {
            string = z12 ? getString(i11, getString(p.about_privacy_policy)) : getString(i11, getString(p.about_terms_of_use));
        }
        this.f17939k.setText(string);
    }

    private void Le(View view) {
        CheckBox checkBox = (CheckBox) view.findViewById(i.checkbox_agree_pp_tou);
        this.f17944s = checkBox;
        checkBox.setOnCheckedChangeListener(this);
        TextView textView = (TextView) view.findViewById(i.tv_agree_pp_tou);
        if (this.f17946w && this.f17945v) {
            zn.c.i(getContext(), textView, p.check_pp_tou, getString(p.about_item_title_privacy), getString(p.about_item_title_terms), u7.f.common_iot_main_blue, new c.e() { // from class: sh.c
                @Override // zn.c.e
                public final void d() {
                    this.f88966a.ne();
                }
            }, new c.d() { // from class: sh.d
                @Override // zn.c.d
                public final void a() {
                    this.f88967a.pe();
                }
            });
        } else if (this.f17945v) {
            int i11 = p.i_accept_terms_of_use;
            int i12 = p.cloud_terms_of_use_title;
            zn.c.f(textView, getString(i11, getString(i12)), getString(i12), getResources().getColor(u7.f.text_body_highlight), new c.e() { // from class: sh.e
                @Override // zn.c.e
                public final void d() {
                    this.f88968a.re();
                }
            });
        } else {
            int i13 = p.i_comfirm_privacy_policy;
            int i14 = p.about_item_title_privacy;
            zn.c.f(textView, getString(i13, getString(i14)), getString(i14), getResources().getColor(u7.f.text_body_highlight), new c.e() { // from class: sh.f
                @Override // zn.c.e
                public final void d() {
                    this.f88969a.ve();
                }
            });
        }
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        view.findViewById(i.layout_pp_and_tou).setVisibility((this.f17946w || this.f17945v) ? 0 : 8);
        CheckBox checkBox2 = (CheckBox) view.findViewById(i.checkbox_join_ueip);
        this.f17943r = checkBox2;
        checkBox2.setOnCheckedChangeListener(this);
        TextView textView2 = (TextView) view.findViewById(i.tv_join_ueip);
        int i15 = p.check_experience_improvement;
        int i16 = p.check_experience_improvement_sub_str;
        zn.c.f(textView2, getString(i15, getString(i16)), getString(i16), getResources().getColor(u7.f.text_body_highlight), new c.e() { // from class: sh.g
            @Override // zn.c.e
            public final void d() {
                this.f88970a.le();
            }
        });
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        view.findViewById(i.layout_join_ueip).setVisibility(this.f17947x ? 0 : 8);
    }

    private void fe() {
        if (getArguments() != null) {
            this.f17938i = AddDeviceViewType.fromValue(getArguments().getString(A));
            this.f17945v = requireActivity().getIntent().getBooleanExtra(LegalUpdatesActivity.f17928i, true);
            this.f17946w = requireActivity().getIntent().getBooleanExtra(LegalUpdatesActivity.f17929k, false);
        }
    }

    private void je(boolean z11) {
        TermsOfUseWebViewFragment.Pc(z11 ? TermsOfUseWebViewFragment.UrlType.TOU : TermsOfUseWebViewFragment.UrlType.PP).show(getChildFragmentManager(), TermsOfUseWebViewFragment.f11451c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le() {
        TermsOfUseWebViewFragment.Pc(TermsOfUseWebViewFragment.UrlType.UEIP).show(getChildFragmentManager(), TermsOfUseWebViewFragment.f11451c);
    }

    private boolean me() {
        return this.f17938i != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ne() {
        je(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pe() {
        je(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void re() {
        je(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ve() {
        je(false);
    }

    public static TermsOfUseUpdatedFragment xe(String str) {
        TermsOfUseUpdatedFragment termsOfUseUpdatedFragment = new TermsOfUseUpdatedFragment();
        Bundle bundle = new Bundle();
        bundle.putString(A, str);
        termsOfUseUpdatedFragment.setArguments(bundle);
        return termsOfUseUpdatedFragment;
    }

    @Override // com.tplink.hellotp.features.legalconsent.returninguser.e
    public void W4() {
        if (me()) {
            De();
        } else {
            requireActivity().finish();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: de, reason: merged with bridge method [inline-methods] */
    public d i1() {
        return new f(zd0.a.s(getActivity()), ClientFactory.getLegaleseClient(), rh.b.f(getActivity()), e9.c.d(getActivity()));
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        this.f17942q.setEnabled(this.f17944s.isChecked());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        fe();
        return layoutInflater.inflate(j.fragment_terms_of_use_updated, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f17947x = com.tplink.hellotp.tpanalytics.a.b(x7.i.u());
        TextView textView = (TextView) view.findViewById(i.button_i_agree);
        this.f17942q = textView;
        textView.setOnClickListener(this.f17948y);
        this.f17942q.setEnabled(false);
        this.f17939k = (TextView) view.findViewById(i.guide_title);
        this.f17940o = (TextView) view.findViewById(i.guide_text);
        this.f17941p = (TextView) view.findViewById(i.guide_text_2);
        Ke();
        Fe();
        Le(view);
    }

    @Override // com.tplink.hellotp.features.legalconsent.returninguser.e
    public void y7() {
        if (getActivity() != null) {
            Toast.makeText(getActivity(), getString(p.error_performing_request), 0).show();
            getActivity().finish();
        }
    }
}
