package com.tplink.hellotp.features.onboarding.presetupvalidation;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment;
import com.tplink.hellotp.util.r;
import u7.h;
import u7.j;
import u7.p;
import u7.q;
import xk.b;

/* JADX INFO: loaded from: classes3.dex */
public class NoInternetFragment extends AbstractMvpDialogFragment<com.tplink.hellotp.features.onboarding.presetupvalidation.b, com.tplink.hellotp.features.onboarding.presetupvalidation.a> implements com.tplink.hellotp.features.onboarding.presetupvalidation.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f19306g = "NoInternetFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f19307i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19308k;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f19309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private d f19310d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnClickListener f19311e = new a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View.OnClickListener f19312f = new b();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (NoInternetFragment.this.f19309c != null) {
                NoInternetFragment.this.f19309c.onBackPressed();
            }
            AnalyticsUtil.b(null, false);
            NoInternetFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NoInternetFragment.this.pb(false);
            if (com.tplink.hellotp.features.onboarding.presetupvalidation.d.a(NoInternetFragment.this.getContext())) {
                NoInternetFragment.this.getPresenter().w3(NoInternetFragment.this.getContext());
            } else {
                NoInternetFragment.this.pb(true);
            }
        }
    }

    public interface c {
        void a();

        void onBackPressed();
    }

    public interface d {
        void Z4(AddDeviceViewType addDeviceViewType);
    }

    static {
        String simpleName = NoInternetFragment.class.getSimpleName();
        f19307i = simpleName + ".EXTRA_ADD_DEVICE_TYPE";
        f19308k = simpleName + ".TAG_PROGRESS_DIALOG";
    }

    public static NoInternetFragment Wc(Bundle bundle) {
        NoInternetFragment noInternetFragment = new NoInternetFragment();
        noInternetFragment.setArguments(bundle);
        return noInternetFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pb(boolean z11) {
        if (z11) {
            ln.b.g((AppCompatActivity) getActivity(), f19308k);
        } else {
            ln.b.b((AppCompatActivity) getActivity(), f19308k);
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.b
    public void M3(boolean z11) {
        pb(true);
        if (z11) {
            if (this.f19310d != null && getArguments() != null) {
                Bundle arguments = getArguments();
                String str = f19307i;
                if (arguments.containsKey(str)) {
                    this.f19310d.Z4(AddDeviceViewType.fromValue(getArguments().getString(str)));
                    dismiss();
                    return;
                }
            }
            c cVar = this.f19309c;
            if (cVar != null) {
                cVar.a();
            }
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, q4.e
    /* JADX INFO: renamed from: Vc, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.presetupvalidation.a i1() {
        return new com.tplink.hellotp.features.onboarding.presetupvalidation.c();
    }

    public void Yc(c cVar) {
        this.f19309c = cVar;
    }

    public void Zc(d dVar) {
        this.f19310d = dVar;
    }

    @Override // com.tplink.hellotp.features.onboarding.presetupvalidation.b
    public void h0() {
        pb(true);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, q.full_screen_dialog_theme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_common_page_with_svg_template, viewGroup, false);
        new xk.a(viewInflate).d(new b.C0802b().f0(getString(p.device_list_no_internet)).c0(getString(p.kc200_presetup_no_internet_msg)).W("svg/onboardingpresetup/no_internet.svg").V(getString(p.button_rescan)).T(this.f19312f).S(h.close).R(this.f19311e).E());
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.getWindow().setLayout(-1, -1);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        try {
            super.show(fragmentManager, str);
        } catch (IllegalStateException e11) {
            r.a(f19306g, e11.getMessage());
        }
    }
}
