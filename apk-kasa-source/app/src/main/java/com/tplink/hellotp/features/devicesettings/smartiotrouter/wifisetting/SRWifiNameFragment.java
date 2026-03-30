package com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.g;
import dh.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiNameFragment extends TPFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f17491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f17492g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioButtonPlus f17493i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioButtonPlus f17494k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private g f17495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditText f17496p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f17497q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f17498r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ButtonPlus f17499s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView.OnEditorActionListener f17500v = new c();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17501w = new d();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextWatcher f17502x = new e();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SRWifiNameFragment sRWifiNameFragment = SRWifiNameFragment.this;
            if (sRWifiNameFragment.ce(sRWifiNameFragment.f17497q, true)) {
                SRWifiNameFragment sRWifiNameFragment2 = SRWifiNameFragment.this;
                if (sRWifiNameFragment2.ce(sRWifiNameFragment2.f17498r, false)) {
                    SRWifiNameFragment.this.fe();
                }
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SRWifiNameFragment.this.f17491f != null) {
                SRWifiNameFragment.this.f17491f.m();
            }
        }
    }

    class c implements TextView.OnEditorActionListener {
        c() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            SRWifiNameFragment sRWifiNameFragment = SRWifiNameFragment.this;
            if (!sRWifiNameFragment.ce(sRWifiNameFragment.f17497q, true)) {
                return false;
            }
            SRWifiNameFragment sRWifiNameFragment2 = SRWifiNameFragment.this;
            if (!sRWifiNameFragment2.ce(sRWifiNameFragment2.f17498r, false)) {
                return false;
            }
            SRWifiNameFragment.this.fe();
            return true;
        }
    }

    class d extends com.tplink.hellotp.ui.e {
        d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int iC = SRWifiNameFragment.this.f17495o.c();
            if (iC == i.radio_btn_2_4g) {
                SRWifiNameFragment.this.je(true);
            } else if (iC == i.radio_btn_5g) {
                SRWifiNameFragment.this.je(false);
            }
        }
    }

    private void Sd() {
        if (getArguments() != null) {
            if (getArguments().containsKey("2gSSID")) {
                this.f17497q = getArguments().getString("2gSSID");
            }
            if (getArguments().containsKey("5gSSID")) {
                this.f17498r = getArguments().getString("5gSSID");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Wd() {
        return this.f17495o.c() == i.radio_btn_2_4g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ce(String str, boolean z11) {
        if (!com.tplink.common.i.i(str)) {
            return true;
        }
        if (z11) {
            this.f17495o.e(this.f17493i);
        } else {
            this.f17495o.e(this.f17494k);
        }
        Toast.makeText(getActivity(), p.err_msg_empty_netowrk_name, 1).show();
        return false;
    }

    public static SRWifiNameFragment de(String str, String str2) {
        SRWifiNameFragment sRWifiNameFragment = new SRWifiNameFragment();
        Bundle bundle = new Bundle();
        bundle.putString("2gSSID", str);
        bundle.putString("5gSSID", str2);
        sRWifiNameFragment.setArguments(bundle);
        return sRWifiNameFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe() {
        f fVar = this.f17491f;
        if (fVar != null) {
            fVar.Ka(WirelessBand.BAND_2G, this.f17497q);
            this.f17491f.Ka(WirelessBand.BAND_5G, this.f17498r);
            this.f17491f.A5();
        }
    }

    private void initView() {
        this.f17492g = (ImageView) this.f21518b.findViewById(i.iv_back_arrow);
        View view = this.f21518b;
        int i11 = i.radio_btn_2_4g;
        int i12 = i.radio_btn_5g;
        this.f17495o = new g(view, i11, i12);
        this.f17493i = (RadioButtonPlus) this.f21518b.findViewById(i11);
        this.f17494k = (RadioButtonPlus) this.f21518b.findViewById(i12);
        this.f17496p = (EditText) this.f21518b.findViewById(i.network_name_edit);
        ButtonPlus buttonPlus = (ButtonPlus) this.f21518b.findViewById(i.next_button);
        this.f17499s = buttonPlus;
        buttonPlus.setOnClickListener(new a());
        this.f17495o.e(this.f17493i);
        this.f17495o.d(this.f17501w);
        this.f17492g.setOnClickListener(new b());
        this.f17496p.setOnEditorActionListener(this.f17500v);
        this.f17496p.addTextChangedListener(this.f17502x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void je(boolean z11) {
        if (z11) {
            this.f17496p.setText(this.f17497q);
        } else {
            this.f17496p.setText(this.f17498r);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        if (activity instanceof f) {
            this.f17491f = (f) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_wifi_name, viewGroup, false);
        getActivity().getWindow().setSoftInputMode(18);
        initView();
        Sd();
        je(true);
        return this.f21518b;
    }

    class e implements TextWatcher {
        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (SRWifiNameFragment.this.Wd()) {
                SRWifiNameFragment.this.f17497q = editable.toString();
            } else {
                SRWifiNameFragment.this.f17498r = editable.toString();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
