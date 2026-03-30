package com.tplink.hellotp.features.setup.smartre;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupPresenter;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WirelessBand;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RESetupSuccessFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d f21033f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SmartREQuickSetupPresenter.SuccessType f21034g;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RESetupSuccessFragment.this.f21033f.s2();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RESetupSuccessFragment.this.f21034g == SmartREQuickSetupPresenter.SuccessType.FAILED_2G_SETUP) {
                RESetupSuccessFragment.this.f21033f.dc(WirelessBand.BAND_2G);
            } else if (RESetupSuccessFragment.this.f21034g == SmartREQuickSetupPresenter.SuccessType.FAILED_5G_SETUP) {
                RESetupSuccessFragment.this.f21033f.dc(WirelessBand.BAND_5G);
            }
            ((TPFragment) RESetupSuccessFragment.this).f21517a.c().getDiscoveryManager().z(((com.tplink.hellotp.features.setup.smartre.a) ((SmartREQuickSetupActivity) RESetupSuccessFragment.this.getActivity()).getPresenter()).getDeviceContext());
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RESetupSuccessFragment.this.f21033f.s2();
            ((TPFragment) RESetupSuccessFragment.this).f21517a.c().getDiscoveryManager().z(((com.tplink.hellotp.features.setup.smartre.a) ((SmartREQuickSetupActivity) RESetupSuccessFragment.this.getActivity()).getPresenter()).getDeviceContext());
        }
    }

    public interface d {
        void dc(WirelessBand wirelessBand);

        void s2();
    }

    private void Cd(View view) {
        if (getArguments() != null) {
            SmartREQuickSetupPresenter.SuccessType successType = SmartREQuickSetupPresenter.SuccessType.TWO_BANDS_DIFF_SSID;
            this.f21034g = successType;
            String string = getArguments().getString("RESetupSuccessDialogFragment.ARG_SUCCESS_TYPE");
            if (string != null) {
                this.f21034g = SmartREQuickSetupPresenter.SuccessType.valueOf(string);
            }
            String string2 = getArguments().getString("RESetupSuccessDialogFragment.ARG_2G_SSID");
            String string3 = getArguments().getString("RESetupSuccessDialogFragment.ARG_5G_SSID");
            SmartREQuickSetupPresenter.SuccessType successType2 = this.f21034g;
            if (successType2 == SmartREQuickSetupPresenter.SuccessType.TWO_BANDS_SAME_SSID) {
                Ed(view, getString(p.re_setup_success_extended_network_label), string2, string3);
            } else if (successType2 == successType) {
                Gd(view, string2, string3);
            } else if (successType2 == SmartREQuickSetupPresenter.SuccessType.ONE_BAND_2G) {
                Ed(view, getString(p.re_setup_success_extended_network_message1, getString(p.network_2_4ghz)), string2, string3);
            } else if (successType2 == SmartREQuickSetupPresenter.SuccessType.ONE_BAND_5G) {
                Ed(view, getString(p.re_setup_success_extended_network_message1, getString(p.network_5ghz)), string2, string3);
            } else if (successType2 == SmartREQuickSetupPresenter.SuccessType.FAILED_2G_SETUP) {
                String string4 = getString(p.re_setup_success_extended_network_message1, getString(p.network_5ghz));
                int i11 = p.re_setup_success_2g_failed_message1;
                int i12 = p.network_2_4ghz;
                Dd(view, string4, string3, getString(i11, getString(i12)), getString(p.re_setup_success_2g_failed_message2, getString(i12)), getString(p.re_setup_success_2g_failed_message3, getString(i12)));
            } else if (successType2 == SmartREQuickSetupPresenter.SuccessType.FAILED_5G_SETUP) {
                String string5 = getString(p.re_setup_success_extended_network_message1, getString(p.network_2_4ghz));
                int i13 = p.re_setup_success_2g_failed_message1;
                int i14 = p.network_5ghz;
                Dd(view, string5, string2, getString(i13, getString(i14)), getString(p.re_setup_success_2g_failed_message2, getString(i14)), getString(p.re_setup_success_2g_failed_message3, getString(i14)));
            }
            view.findViewById(i.btn_done).setOnClickListener(new a());
            view.findViewById(i.configure_failed_configure_button).setOnClickListener(new b());
            view.findViewById(i.configure_failed_finish_button).setOnClickListener(new c());
        }
    }

    private void Dd(View view, String str, String str2, String str3, String str4, String str5) {
        view.findViewById(i.content_ose4ad).setVisibility(0);
        view.findViewById(i.content_ose4b).setVisibility(8);
        view.findViewById(i.content_failed).setVisibility(0);
        view.findViewById(i.btn_done).setVisibility(8);
        view.findViewById(i.network_name_5g_a).setVisibility(8);
        ((TextView) view.findViewById(i.network_label)).setText(str);
        ((TextView) view.findViewById(i.network_name_2g_a)).setText(str2);
        ((TextView) view.findViewById(i.configure_failed_text)).setText(str3);
        ((TextView) view.findViewById(i.configure_failed_configure_button)).setText(str4);
        ((TextView) view.findViewById(i.configure_failed_finish_button)).setText(str5);
    }

    private void Ed(View view, String str, String str2, String str3) {
        view.findViewById(i.content_ose4ad).setVisibility(0);
        view.findViewById(i.content_ose4b).setVisibility(8);
        view.findViewById(i.content_failed).setVisibility(8);
        view.findViewById(i.btn_done).setVisibility(0);
        ((TextView) view.findViewById(i.network_label)).setText(str);
        ((TextView) view.findViewById(i.network_name_2g_a)).setText(str2);
        ((TextView) view.findViewById(i.network_name_5g_a)).setText(str3);
    }

    private void Gd(View view, String str, String str2) {
        view.findViewById(i.content_ose4ad).setVisibility(8);
        view.findViewById(i.content_ose4b).setVisibility(0);
        view.findViewById(i.content_failed).setVisibility(8);
        view.findViewById(i.btn_done).setVisibility(0);
        int i11 = p.re_setup_success_extended_network_message1;
        String string = getString(i11, getString(p.network_2_4ghz));
        String string2 = getString(i11, getString(p.network_5ghz));
        ((TextView) view.findViewById(i.network_label_multi_2g)).setText(string);
        ((TextView) view.findViewById(i.network_label_multi_5g)).setText(string2);
        ((TextView) view.findViewById(i.network_name_2g_b)).setText(str);
        ((TextView) view.findViewById(i.network_name_5g_b)).setText(str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof d)) {
            throw new IllegalArgumentException("fragment must implement ChangeAliasNavInterface");
        }
        this.f21033f = (d) activity;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_re_setup_success, viewGroup, false);
        this.f21518b = viewInflate;
        Cd(viewInflate);
        return this.f21518b;
    }
}
