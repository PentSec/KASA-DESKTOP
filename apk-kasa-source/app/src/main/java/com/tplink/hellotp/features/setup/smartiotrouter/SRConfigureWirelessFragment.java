package com.tplink.hellotp.features.setup.smartiotrouter;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.common.i;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplinkra.iot.devices.router.impl.OnboardingStatus;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRConfigureWirelessFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f20968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f20969g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ButtonPlus f20970i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f20971k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EditText f20972o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f20973p;

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 == 6) {
                SRConfigureWirelessFragment sRConfigureWirelessFragment = SRConfigureWirelessFragment.this;
                if (sRConfigureWirelessFragment.Ed(sRConfigureWirelessFragment.f20971k.getText().toString())) {
                    SRConfigureWirelessFragment sRConfigureWirelessFragment2 = SRConfigureWirelessFragment.this;
                    if (sRConfigureWirelessFragment2.Gd(sRConfigureWirelessFragment2.f20972o.getText().toString())) {
                        SRConfigureWirelessFragment.this.Ld();
                        return true;
                    }
                }
            }
            return false;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRConfigureWirelessFragment.this.Od(view);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRConfigureWirelessFragment sRConfigureWirelessFragment = SRConfigureWirelessFragment.this;
            if (sRConfigureWirelessFragment.Ed(sRConfigureWirelessFragment.f20971k.getText().toString())) {
                SRConfigureWirelessFragment sRConfigureWirelessFragment2 = SRConfigureWirelessFragment.this;
                if (sRConfigureWirelessFragment2.Gd(sRConfigureWirelessFragment2.f20972o.getText().toString())) {
                    SRConfigureWirelessFragment.this.Ld();
                }
            }
        }
    }

    public interface d {
        void If(String str, String str2);
    }

    private void Dd() {
        this.f20968f = ((SRQuickSetupActivity) getActivity()).getPresenter().N3();
        this.f20969g = ((SRQuickSetupActivity) getActivity()).getPresenter().u7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ed(String str) {
        if (!i.i(str)) {
            return true;
        }
        Toast.makeText(getActivity(), p.err_msg_empty_netowrk_name, 1).show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Gd(String str) {
        if (str.length() >= 8) {
            return true;
        }
        Toast.makeText(getActivity(), p.error_incorrect_wpa_password_length_4_4_ob3, 1).show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ld() {
        String string = this.f20971k.getText().toString();
        String string2 = this.f20972o.getText().toString();
        this.f20973p.If(string, string2);
        zd0.a.s(getActivity()).G0(string, string2);
        ((SRQuickSetupActivity) getActivity()).Ch(OnboardingStatus.BUILDING_NETWORK);
    }

    private void Sd() {
        this.f20971k = (EditText) this.f21518b.findViewById(u7.i.network_name_edit);
        this.f20972o = (EditText) this.f21518b.findViewById(u7.i.password_edit);
        this.f20970i = (ButtonPlus) this.f21518b.findViewById(u7.i.next_button);
        if (!TextUtils.isEmpty(this.f20968f) && !TextUtils.isEmpty(this.f20969g)) {
            this.f20971k.setText(this.f20968f);
            this.f20972o.setText(this.f20969g);
        }
        this.f20972o.setOnEditorActionListener(new a());
        ((CheckBox) this.f21518b.findViewById(u7.i.password_show_view)).setOnClickListener(new b());
        this.f20970i.setOnClickListener(new c());
    }

    public void Od(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(u7.i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f20973p = (d) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_sr_configure_wireless, viewGroup, false);
        getActivity().getWindow().setSoftInputMode(18);
        Dd();
        Sd();
        return this.f21518b;
    }
}
