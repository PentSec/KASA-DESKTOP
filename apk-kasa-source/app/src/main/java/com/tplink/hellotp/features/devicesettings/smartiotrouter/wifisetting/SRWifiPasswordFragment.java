package com.tplink.hellotp.features.devicesettings.smartiotrouter.wifisetting;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.ButtonPlus;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.e;
import com.tplink.hellotp.ui.g;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import dh.f;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SRWifiPasswordFragment extends TPFragment implements View.OnClickListener {
    private ButtonPlus A;
    private TextView.OnEditorActionListener B = new a();
    private CompoundButton.OnCheckedChangeListener H = new b();
    private TextWatcher I = new c();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f17508f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImageView f17509g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RadioButtonPlus f17510i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioButtonPlus f17511k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private g f17512o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f17513p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f17514q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f17515r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f17516s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f17517v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f17518w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private EditText f17519x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextViewPlus f17520y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextViewPlus f17521z;

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            SRWifiPasswordFragment sRWifiPasswordFragment = SRWifiPasswordFragment.this;
            if (!sRWifiPasswordFragment.je(sRWifiPasswordFragment.f17513p, SRWifiPasswordFragment.this.f17515r, true)) {
                return false;
            }
            SRWifiPasswordFragment sRWifiPasswordFragment2 = SRWifiPasswordFragment.this;
            if (!sRWifiPasswordFragment2.je(sRWifiPasswordFragment2.f17514q, SRWifiPasswordFragment.this.f17516s, false)) {
                return false;
            }
            SRWifiPasswordFragment.this.ne();
            return true;
        }
    }

    class b extends e {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            int iC = SRWifiPasswordFragment.this.f17512o.c();
            if (iC == i.radio_btn_2_4g) {
                if (SRWifiPasswordFragment.this.f17508f != null) {
                    SRWifiPasswordFragment.this.f17508f.gd(true);
                }
                SRWifiPasswordFragment.this.re(true);
            } else if (iC == i.radio_btn_5g) {
                if (SRWifiPasswordFragment.this.f17508f != null) {
                    SRWifiPasswordFragment.this.f17508f.gd(false);
                }
                SRWifiPasswordFragment.this.re(false);
            }
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17525a;

        static {
            int[] iArr = new int[AccessPointKeyType.values().length];
            f17525a = iArr;
            try {
                iArr[AccessPointKeyType.WEP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17525a[AccessPointKeyType.WEP128.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17525a[AccessPointKeyType.WEP64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17525a[AccessPointKeyType.WPA2PSK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f17525a[AccessPointKeyType.WPAPSK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f17525a[AccessPointKeyType.WPAAUTO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private String ce(AccessPointKeyType accessPointKeyType) {
        int i11 = p.network_security_wpa;
        String string = getString(i11);
        switch (d.f17525a[accessPointKeyType.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return getString(p.network_security_wep);
            case 4:
                return getString(p.network_security_wpa2);
            case 5:
            case 6:
                return getString(i11);
            default:
                return string;
        }
    }

    private void de() {
        if (getArguments() != null) {
            if (getArguments().containsKey("2gPassword")) {
                this.f17513p = getArguments().getString("2gPassword");
            }
            if (getArguments().containsKey("5gPassword")) {
                this.f17514q = getArguments().getString("5gPassword");
            }
            if (getArguments().containsKey("2gSecurity")) {
                String string = getArguments().getString("2gSecurity");
                this.f17515r = string;
                this.f17517v = ce(AccessPointKeyType.fromValue(string));
            }
            if (getArguments().containsKey("5gSecurity")) {
                String string2 = getArguments().getString("5gSecurity");
                this.f17516s = string2;
                this.f17518w = ce(AccessPointKeyType.fromValue(string2));
            }
            if (getArguments().containsKey("isEditing2g")) {
                re(getArguments().getBoolean("isEditing2g"));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fe() {
        return this.f17512o.c() == i.radio_btn_2_4g;
    }

    private void initView() {
        this.f17509g = (ImageView) this.f21518b.findViewById(i.iv_back_arrow);
        View view = this.f21518b;
        int i11 = i.radio_btn_2_4g;
        int i12 = i.radio_btn_5g;
        this.f17512o = new g(view, i11, i12);
        this.f17510i = (RadioButtonPlus) this.f21518b.findViewById(i11);
        this.f17511k = (RadioButtonPlus) this.f21518b.findViewById(i12);
        this.f17519x = (EditText) this.f21518b.findViewById(i.password_edit);
        this.f17520y = (TextViewPlus) this.f21518b.findViewById(i.tv_security_type);
        this.f17521z = (TextViewPlus) this.f21518b.findViewById(i.tv_password_hint);
        this.A = (ButtonPlus) this.f21518b.findViewById(i.next_button);
        this.f21518b.findViewById(i.password_show_view).setOnClickListener(this);
        this.f17512o.d(this.H);
        this.f17509g.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.f21518b.findViewById(i.security_layout).setOnClickListener(this);
        this.f17519x.setOnEditorActionListener(this.B);
        this.f17519x.addTextChangedListener(this.I);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean je(String str, String str2, boolean z11) {
        boolean z12;
        boolean z13 = false;
        if (AccessPointKeyType.fromValue(str2) == AccessPointKeyType.WEP || AccessPointKeyType.fromValue(str2) == AccessPointKeyType.WEP64 || AccessPointKeyType.fromValue(str2) == AccessPointKeyType.WEP128) {
            if (str.length() >= 28) {
                Toast.makeText(getActivity(), p.error_incorrect_wep_password_type_4_6_ob3, 1).show();
                z12 = false;
            } else {
                z12 = true;
            }
            if (str.length() != 13) {
                Toast.makeText(getActivity(), p.error_incorrect_wep_password_length_4_5_ob3, 1).show();
            } else {
                z13 = z12;
            }
        } else if (AccessPointKeyType.fromValue(str2) == AccessPointKeyType.NONE || str.length() >= 8) {
            z13 = true;
        } else {
            Toast.makeText(getActivity(), p.error_incorrect_wpa_password_length_4_4_ob3, 1).show();
        }
        if (!z13) {
            this.f17512o.e(z11 ? this.f17510i : this.f17511k);
        }
        return z13;
    }

    public static SRWifiPasswordFragment le(String str, String str2, String str3, String str4, boolean z11) {
        SRWifiPasswordFragment sRWifiPasswordFragment = new SRWifiPasswordFragment();
        Bundle bundle = new Bundle();
        bundle.putString("2gPassword", str);
        bundle.putString("5gPassword", str2);
        bundle.putString("2gSecurity", str3);
        bundle.putString("5gSecurity", str4);
        bundle.putBoolean("isEditing2g", z11);
        sRWifiPasswordFragment.setArguments(bundle);
        return sRWifiPasswordFragment;
    }

    private void me(View view) {
        if (((CheckBox) view).isChecked()) {
            this.f17519x.setInputType(BR.moveListener);
        } else {
            this.f17519x.setInputType(BR.location);
        }
        EditText editText = this.f17519x;
        editText.setSelection(editText.getText().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ne() {
        f fVar = this.f17508f;
        if (fVar != null) {
            fVar.mb(WirelessBand.BAND_2G, this.f17513p);
            this.f17508f.mb(WirelessBand.BAND_5G, this.f17514q);
            this.f17508f.A5();
        }
    }

    private void pe(AccessPointKeyType accessPointKeyType) {
        if (accessPointKeyType == AccessPointKeyType.WEP || accessPointKeyType == AccessPointKeyType.WEP64 || accessPointKeyType == AccessPointKeyType.WEP128) {
            this.f17521z.setVisibility(0);
            this.f17521z.setText(getString(p.wifi_password_hint_wep));
        } else {
            this.f17521z.setVisibility(0);
            this.f17521z.setText(getString(p.wifi_password_hint_wpa2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re(boolean z11) {
        if (z11) {
            this.f17510i.setChecked(true);
            this.f17520y.setText(this.f17517v);
            this.f17519x.setText(this.f17513p);
            pe(AccessPointKeyType.fromValue(this.f17515r));
            return;
        }
        this.f17511k.setChecked(true);
        this.f17520y.setText(this.f17518w);
        this.f17519x.setText(this.f17514q);
        pe(AccessPointKeyType.fromValue(this.f17516s));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f21517a = x7.i.u();
        if (activity instanceof f) {
            this.f17508f = (f) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        f fVar;
        int id2 = view.getId();
        if (id2 == i.password_show_view) {
            me(view);
            return;
        }
        if (id2 == i.next_button) {
            if (je(this.f17513p, this.f17515r, true) && je(this.f17514q, this.f17516s, false)) {
                ne();
                return;
            }
            return;
        }
        if (id2 == i.iv_back_arrow) {
            f fVar2 = this.f17508f;
            if (fVar2 != null) {
                fVar2.m();
                return;
            }
            return;
        }
        if (id2 != i.security_layout || (fVar = this.f17508f) == null) {
            return;
        }
        fVar.fb();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_wifi_password, viewGroup, false);
        getActivity().getWindow().setSoftInputMode(18);
        initView();
        de();
        return this.f21518b;
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (SRWifiPasswordFragment.this.fe()) {
                SRWifiPasswordFragment.this.f17513p = editable.toString();
            } else {
                SRWifiPasswordFragment.this.f17514q = editable.toString();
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
