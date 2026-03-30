package com.tplink.hellotp.features.legalconsent.returninguser;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import com.tplink.hellotp.dialogfragment.SignOutDialogFragment;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class SelectCountryIntroFragment extends AbstractMvpFragment<com.tplink.hellotp.features.legalconsent.returninguser.b, com.tplink.hellotp.features.legalconsent.returninguser.a> implements com.tplink.hellotp.features.legalconsent.returninguser.b, pn.d, SignOutDialogFragment.c {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f17931p = "SelectCountryIntroFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private sh.a f17932i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    View.OnClickListener f17933k = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    View.OnClickListener f17934o = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelectCountryIntroFragment.this.f17932i != null) {
                SelectCountryIntroFragment.this.f17932i.Kb();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SignOutDialogFragment signOutDialogFragment = new SignOutDialogFragment();
            signOutDialogFragment.Lc(SelectCountryIntroFragment.this);
            signOutDialogFragment.show(SelectCountryIntroFragment.this.getChildFragmentManager(), "SignOutDialogFragment");
        }
    }

    public static SelectCountryIntroFragment Ed() {
        return new SelectCountryIntroFragment();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.legalconsent.returninguser.a i1() {
        return new c(AccountManager.getInstance(), zd0.a.s(getActivity()));
    }

    @Override // com.tplink.hellotp.dialogfragment.SignOutDialogFragment.c
    public void bc() {
        getPresenter().v6(getContext());
    }

    @Override // com.tplink.hellotp.features.legalconsent.returninguser.b
    public void ef() {
        w00.a.g(getContext());
        if (getActivity() != null) {
            getActivity().finish();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof sh.a) {
            this.f17932i = (sh.a) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement LegalUpdatesInterface");
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(j.fragment_select_country_intro, viewGroup, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f17932i = null;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((AppSVGImageView) view.findViewById(i.image_device_background)).setImageAsset("svg/common/kasa_updates.svg");
        view.findViewById(i.button_select_country).setOnClickListener(this.f17933k);
        view.findViewById(i.button_sign_out).setOnClickListener(this.f17934o);
    }
}
