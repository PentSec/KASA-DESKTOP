package com.tplink.hellotp.features.setup.smartre;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.WirelessBand;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import u7.f;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class WifiInfoDetailFragment extends TPFragment implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    jm.a A;
    private RadioGroup.OnCheckedChangeListener B = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f21100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f21101g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f21102i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ImageView f21103k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f21104o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditText f21105p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EditText f21106q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CheckBox f21107r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private LinearLayout f21108s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f21109v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private CheckBox f21110w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RadioGroup f21111x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f21112y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView.OnEditorActionListener f21113z;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!WifiInfoDetailFragment.this.f21100f) {
                return false;
            }
            WifiInfoDetailFragment.this.Ed();
            return false;
        }
    }

    class b implements RadioGroup.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            AccessPointKeyType accessPointKeyTypeGd = WifiInfoDetailFragment.this.Gd(i11);
            if (accessPointKeyTypeGd == null || WifiInfoDetailFragment.this.ce() == null) {
                return;
            }
            WifiInfoDetailFragment.this.ce().setKeyType(accessPointKeyTypeGd);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21116a;

        static {
            int[] iArr = new int[AccessPointKeyType.values().length];
            f21116a = iArr;
            try {
                iArr[AccessPointKeyType.WPA2PSK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f21116a[AccessPointKeyType.WPAPSK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f21116a[AccessPointKeyType.WEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private void Ad() {
        this.f21106q.setFocusable(false);
        this.f21106q.setFocusableInTouchMode(false);
        this.f21106q.setAlpha(0.2f);
        this.f21107r.setVisibility(4);
        this.f21112y.setAlpha(0.2f);
        this.f21108s.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AccessPointKeyType Gd(int i11) {
        if (i11 == i.wpa2_tab) {
            return AccessPointKeyType.WPA2PSK;
        }
        if (i11 == i.wpa_tab) {
            return AccessPointKeyType.WPAPSK;
        }
        if (i11 == i.wep_tab) {
            return AccessPointKeyType.WEP;
        }
        return null;
    }

    private int Ld(AccessPointKeyType accessPointKeyType) {
        int i11 = c.f21116a[accessPointKeyType.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i.wpa2_tab : i.wep_tab : i.wpa_tab : i.wpa2_tab;
    }

    public static WifiInfoDetailFragment le(boolean z11, boolean z12, AccessPoint accessPoint) {
        WifiInfoDetailFragment wifiInfoDetailFragment = new WifiInfoDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("WifiInfoDetailFragment.ARG_IS_FIVE_GHZ", z11);
        bundle.putBoolean("WifiInfoDetailFragment.ARG_IS_MANUAL", z12);
        bundle.putSerializable("WifiInfoDetailFragment.ARG_HOST_AP", accessPoint);
        wifiInfoDetailFragment.setArguments(bundle);
        return wifiInfoDetailFragment;
    }

    private void pe() {
        AccessPoint accessPointDe = de();
        if (accessPointDe == null) {
            return;
        }
        accessPointDe.setEnabled(Boolean.valueOf(this.f21102i.isChecked()));
        accessPointDe.setPassword(this.f21106q.getText().toString());
        if (this.f21100f) {
            this.A.H5(accessPointDe);
            this.A.qc(this.f21101g);
        } else {
            this.A.Ve(accessPointDe);
            this.A.rd(this.f21101g);
        }
    }

    private void xe() {
        if (this.f21100f) {
            this.f21104o.setText(getActivity().getResources().getString(p.text_five_g_label));
            if (ce() == null || ce().getEnabled() == null || !ce().getEnabled().booleanValue()) {
                Cd();
            } else {
                Ed();
            }
        } else if (ce() == null || ce().getEnabled() == null || ce().getEnabled().booleanValue()) {
            Ed();
        } else {
            Cd();
        }
        if (ce() != null && ce().getKeyType() == AccessPointKeyType.NONE) {
            Ad();
        }
        if (this.f21101g) {
            Dd();
            De();
        }
        if (ce() != null) {
            this.f21105p.setText(ce().getSsid());
        }
        if (!TextUtils.isEmpty(Wd())) {
            this.f21106q.setText(Wd());
        }
        this.f21102i.setOnCheckedChangeListener(this);
        this.f21107r.setOnCheckedChangeListener(this);
        this.f21110w.setOnCheckedChangeListener(this);
        this.f21111x.setOnCheckedChangeListener(this.B);
        this.f21518b.findViewById(i.expand_networks).setOnClickListener(this);
        this.f21105p.setOnClickListener(this);
        this.f21106q.setOnClickListener(this);
        this.f21106q.setOnTouchListener(new a());
        this.f21106q.setOnEditorActionListener(this.f21113z);
    }

    public void Cd() {
        CheckBox checkBox = this.f21102i;
        if (checkBox != null) {
            checkBox.setChecked(false);
        }
        TextView textView = this.f21104o;
        if (textView != null) {
            textView.setTextColor(getActivity().getResources().getColor(f.mid_gray));
        }
        ImageView imageView = this.f21103k;
        if (imageView != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(getActivity(), h.wifi_gray_64));
        }
        CheckBox checkBox2 = this.f21107r;
        if (checkBox2 != null) {
            checkBox2.setVisibility(4);
        }
        EditText editText = this.f21105p;
        if (editText != null) {
            editText.setTextColor(getActivity().getResources().getColor(f.mid_gray));
        }
        TextView textView2 = this.f21109v;
        if (textView2 != null && !this.f21101g) {
            textView2.setVisibility(0);
        }
        EditText editText2 = this.f21106q;
        if (editText2 != null) {
            editText2.setText("");
        }
        LinearLayout linearLayout = this.f21108s;
        if (linearLayout == null || this.f21101g) {
            return;
        }
        linearLayout.setVisibility(4);
    }

    public void Dd() {
        this.f21105p.setClickable(true);
        this.f21105p.setCursorVisible(true);
        this.f21105p.setFocusable(true);
        this.f21105p.setFocusableInTouchMode(true);
    }

    public void De() {
        if (this.f21100f) {
            this.f21104o.setText(getString(p.five_g_manual_setup_label));
        } else {
            this.f21104o.setText(getString(p.two_g_manual_setup_label));
        }
        this.f21104o.setTextColor(getActivity().getResources().getColor(f.muted_blue));
        this.f21111x.setVisibility(0);
        if (ce() != null && ce().getKeyType() != null) {
            this.f21111x.check(Ld(ce().getKeyType()));
        }
        this.f21107r.setVisibility(0);
        this.f21102i.setChecked(true);
        this.f21103k.setVisibility(8);
        this.f21109v.setVisibility(8);
        this.f21108s.setVisibility(8);
    }

    public void Ed() {
        CheckBox checkBox = this.f21102i;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        TextView textView = this.f21104o;
        if (textView != null) {
            textView.setTextColor(getActivity().getResources().getColor(f.muted_blue));
        }
        ImageView imageView = this.f21103k;
        if (imageView != null) {
            imageView.setImageDrawable(ContextCompat.getDrawable(getActivity(), h.wifi_good_64));
        }
        if (this.f21107r != null && ce() != null && ce().getKeyType() != AccessPointKeyType.NONE) {
            this.f21107r.setVisibility(0);
        }
        EditText editText = this.f21105p;
        if (editText != null) {
            editText.setTextColor(getActivity().getResources().getColor(f.light_blue));
        }
        TextView textView2 = this.f21109v;
        if (textView2 != null && !this.f21101g) {
            textView2.setVisibility(4);
        }
        if (this.f21108s == null || this.f21101g || ce() == null || ce().getKeyType() == AccessPointKeyType.NONE) {
            return;
        }
        this.f21108s.setVisibility(0);
    }

    public EditText Od() {
        return this.f21105p;
    }

    public EditText Sd() {
        return this.f21106q;
    }

    public String Wd() {
        String strX = zd0.a.s(getActivity()).x();
        String strY = zd0.a.s(getActivity()).y();
        return ce() != null ? ce().getPassword() != null ? ce().getPassword() : (TextUtils.isEmpty(strX) || !strX.equals(ce().getSsid())) ? (TextUtils.isEmpty(strY) || !strY.equals(ce().getSsid())) ? "" : zd0.a.s(getActivity()).S() : zd0.a.s(getActivity()).R() : "";
    }

    @Nullable
    public AccessPoint ce() {
        if (getArguments() != null) {
            return (AccessPoint) getArguments().getSerializable("WifiInfoDetailFragment.ARG_HOST_AP");
        }
        return null;
    }

    public AccessPoint de() {
        AccessPointKeyType accessPointKeyTypeGd;
        AccessPoint accessPointCe = ce();
        if (accessPointCe == null) {
            accessPointCe = new AccessPoint();
        }
        CheckBox checkBox = this.f21102i;
        if (checkBox != null) {
            accessPointCe.setEnabled(Boolean.valueOf(checkBox.isChecked()));
        }
        if (this.f21101g) {
            RadioGroup radioGroup = this.f21111x;
            if (radioGroup != null && (accessPointKeyTypeGd = Gd(radioGroup.getCheckedRadioButtonId())) != null) {
                accessPointCe.setKeyType(accessPointKeyTypeGd);
            }
            accessPointCe.setCipherType(AccessPointCipherType.AUTO);
            EditText editText = this.f21105p;
            if (editText != null) {
                accessPointCe.setSsid(editText.getText().toString());
            }
            EditText editText2 = this.f21106q;
            if (editText2 != null) {
                accessPointCe.setPassword(editText2.getText().toString());
            }
        }
        return accessPointCe;
    }

    public boolean fe() {
        CheckBox checkBox = this.f21102i;
        return checkBox != null && checkBox.isChecked();
    }

    public boolean je() {
        return this.f21110w.getVisibility() == 0 && this.f21106q.getText().length() > 0 && this.f21110w.isChecked();
    }

    public void me(boolean z11) {
        if (z11) {
            Ed();
            return;
        }
        if (this.f21100f && !((SetupWifiInfoFragment) getParentFragment()).Wd().fe()) {
            ((SetupWifiInfoFragment) getParentFragment()).Sd(0);
        } else if (!((SetupWifiInfoFragment) getParentFragment()).ce().fe()) {
            ((SetupWifiInfoFragment) getParentFragment()).Sd(1);
        }
        Cd();
    }

    public void ne(boolean z11) {
        if (z11) {
            this.f21106q.setInputType(BR.moveListener);
        } else {
            this.f21106q.setInputType(BR.location);
        }
        EditText editText = this.f21106q;
        editText.setSelection(editText.getText().length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof jm.a)) {
            throw new IllegalArgumentException("must implement INetworkInfoReceivedListener");
        }
        this.A = (jm.a) activity;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        int id2 = compoundButton.getId();
        if (id2 == i.cb_enable) {
            me(z11);
        } else if (id2 == i.cb_eye) {
            ne(z11);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        WirelessBand wirelessBand;
        int id2 = view.getId();
        if (id2 != i.expand_networks) {
            if (id2 == i.et_network_name || id2 == i.et_password) {
                Ed();
                return;
            }
            return;
        }
        if (getActivity() instanceof SmartREQuickSetupActivity) {
            if (this.f21100f) {
                wirelessBand = WirelessBand.BAND_5G;
                ((SmartREQuickSetupActivity) getActivity()).Vh(ce());
            } else {
                wirelessBand = WirelessBand.BAND_2G;
                ((SmartREQuickSetupActivity) getActivity()).Uh(ce());
            }
            ((SmartREQuickSetupActivity) getActivity()).Rh(wirelessBand);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (getArguments() != null) {
            this.f21100f = getArguments().getBoolean("WifiInfoDetailFragment.ARG_IS_FIVE_GHZ");
            this.f21101g = getArguments().getBoolean("WifiInfoDetailFragment.ARG_IS_MANUAL");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_wifi_info_detail, viewGroup, false);
        this.f21518b = viewInflate;
        this.f21102i = (CheckBox) viewInflate.findViewById(i.cb_enable);
        this.f21103k = (ImageView) this.f21518b.findViewById(i.iv_wifi_signal);
        this.f21104o = (TextView) this.f21518b.findViewById(i.tv_network_width);
        this.f21105p = (EditText) this.f21518b.findViewById(i.et_network_name);
        this.f21106q = (EditText) this.f21518b.findViewById(i.et_password);
        this.f21107r = (CheckBox) this.f21518b.findViewById(i.cb_eye);
        this.f21108s = (LinearLayout) this.f21518b.findViewById(i.layout_save_password);
        this.f21109v = (TextView) this.f21518b.findViewById(i.tv_not_extended_label);
        this.f21110w = (CheckBox) this.f21518b.findViewById(i.cb_save_password);
        this.f21111x = (RadioGroup) this.f21518b.findViewById(i.wifi_security_type_group);
        this.f21112y = (TextView) this.f21518b.findViewById(i.tv_passsword);
        xe();
        return this.f21518b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        pe();
    }

    public void re(TextView.OnEditorActionListener onEditorActionListener) {
        this.f21113z = onEditorActionListener;
    }

    public void ve() {
        this.f21112y.setTextColor(getResources().getColor(f.scarlet));
        this.f21106q.setBackground(getResources().getDrawable(h.edittext_background_red, null));
    }

    public void yd() {
        this.f21112y.setTextColor(getResources().getColor(f.black));
        this.f21106q.setBackground(getResources().getDrawable(h.edittext_background_white, null));
    }
}
