package com.tplink.hellotp.features.setup.quicksetup;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.features.setup.smartre.SmartREReconfigActivity;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.softapconfig.TPScanResult;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import gm.g;
import gm.k;
import gm.l;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class QuickSetupManualSetWifiFragment extends AbstractMvpFragment<l, k> implements l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EditText f20912o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditText f20913p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private g f20914q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WirelessBand f20915r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DeviceContext f20916s;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SecurityTypes f20910i = SecurityTypes.WPA2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AccessPointKeyType f20911k = AccessPointKeyType.WPA2PSK;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private RadioGroup.OnCheckedChangeListener f20917v = new d();

    public enum SecurityTypes {
        WPA2,
        WPA,
        WEP
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupManualSetWifiFragment.this.de();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            QuickSetupManualSetWifiFragment.this.fe(view);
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
            QuickSetupManualSetWifiFragment.this.de();
            return false;
        }
    }

    class d implements RadioGroup.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            if (i11 == i.wpa2_tab) {
                QuickSetupManualSetWifiFragment.this.f20910i = SecurityTypes.WPA2;
                QuickSetupManualSetWifiFragment.this.f20911k = AccessPointKeyType.WPA2PSK;
                return;
            }
            if (i11 == i.wpa_tab) {
                QuickSetupManualSetWifiFragment.this.f20910i = SecurityTypes.WPA;
                QuickSetupManualSetWifiFragment.this.f20911k = AccessPointKeyType.WPAPSK;
                return;
            }
            if (i11 == i.wep_tab) {
                QuickSetupManualSetWifiFragment.this.f20910i = SecurityTypes.WEP;
                QuickSetupManualSetWifiFragment.this.f20911k = AccessPointKeyType.WEP;
            }
        }
    }

    static /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20922a;

        static {
            int[] iArr = new int[SecurityTypes.values().length];
            f20922a = iArr;
            try {
                iArr[SecurityTypes.WPA2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20922a[SecurityTypes.WPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20922a[SecurityTypes.WEP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private boolean Gd(TPScanResult tPScanResult) {
        if (tPScanResult == null) {
            return false;
        }
        String string = ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString();
        if (tPScanResult.getKeyType() == 1) {
            if (string.length() != 5 && string.length() != 13 && string.length() != 10 && string.length() != 26) {
                Toast.makeText(getActivity(), p.error_incorrect_wep_password_length_4_5_ob3, 1).show();
                return false;
            }
        } else if ((tPScanResult.getKeyType() == 2 || tPScanResult.getKeyType() == 3) && (string.length() < 8 || string.length() > 64)) {
            Toast.makeText(getActivity(), p.error_incorrect_wpa_password_length_4_4_ob3, 1).show();
            return false;
        }
        return true;
    }

    private AccessPoint Ld(String str, String str2) {
        AccessPoint accessPoint = new AccessPoint();
        if (this.f20915r.equals(WirelessBand.BAND_2G)) {
            accessPoint.setWirelessBand(com.tplinkra.iot.devices.common.WirelessBand.BAND_2G.getValue());
        } else {
            accessPoint.setWirelessBand(com.tplinkra.iot.devices.common.WirelessBand.BAND_5G.getValue());
        }
        accessPoint.setEnabled(Boolean.TRUE);
        accessPoint.setSsid(str);
        accessPoint.setCipherType(AccessPointCipherType.AUTO);
        accessPoint.setKeyType(this.f20911k);
        accessPoint.setPassword(str2);
        accessPoint.setSsidHidden(Boolean.FALSE);
        return accessPoint;
    }

    private void Sd() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        if (arguments.containsKey("QuickSetupManualSetWifiFragment.EXTRA_WIRELESS_BAND")) {
            this.f20915r = (WirelessBand) arguments.getSerializable("QuickSetupManualSetWifiFragment.EXTRA_WIRELESS_BAND");
        }
        if (arguments.containsKey("QuickSetupManualSetWifiFragment.EXTRA_DEVICE_CONTEXT")) {
            String string = arguments.getString("QuickSetupManualSetWifiFragment.EXTRA_DEVICE_CONTEXT");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.f20916s = (DeviceContext) Utils.C(string, DeviceContextImpl.class);
        }
    }

    public static QuickSetupManualSetWifiFragment Wd(WirelessBand wirelessBand, DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("QuickSetupManualSetWifiFragment.EXTRA_WIRELESS_BAND", wirelessBand);
        bundle.putString("QuickSetupManualSetWifiFragment.EXTRA_DEVICE_CONTEXT", Utils.A0(deviceContext));
        QuickSetupManualSetWifiFragment quickSetupManualSetWifiFragment = new QuickSetupManualSetWifiFragment();
        quickSetupManualSetWifiFragment.setArguments(bundle);
        return quickSetupManualSetWifiFragment;
    }

    private int ce() {
        int i11 = e.f20922a[this.f20910i.ordinal()];
        if (i11 != 2) {
            return i11 != 3 ? 3 : 1;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        if (TextUtils.isEmpty(this.f20912o.getText().toString().trim())) {
            Toast.makeText(getActivity(), getString(p.error_empty_ssid_4_7_qse211), 0).show();
            return;
        }
        String strTrim = this.f20912o.getText().toString().trim();
        zd0.a aVarS = zd0.a.s(getActivity());
        View view = this.f21518b;
        int i11 = i.password_edit;
        aVarS.G0(strTrim, ((EditText) view.findViewById(i11)).getText().toString());
        TPScanResult tPScanResult = new TPScanResult(strTrim, ce());
        if (Gd(tPScanResult)) {
            Yc(this.f21518b);
            String string = ((EditText) this.f21518b.findViewById(i11)).getText().toString();
            if (!(getActivity() instanceof SmartREReconfigActivity)) {
                qd(getString(p.setting_your_network), "QuickSetupManualSetWifiFragment.TAG_PROGRESS_DIALOG");
                getPresenter().U(tPScanResult, string);
            } else {
                ((SmartREReconfigActivity) getActivity()).Kh("SmartREReconfigActivity.TAG_MANUAL_SET_WIFI_FRAGMENT");
                ((SmartREReconfigActivity) getActivity()).Ih(Ld(strTrim, string));
            }
        }
    }

    private void je() {
        ((RadioGroup) this.f21518b.findViewById(i.wifi_security_type_group)).setOnCheckedChangeListener(this.f20917v);
        this.f20913p = (EditText) this.f21518b.findViewById(i.password_edit);
        this.f20912o = (EditText) this.f21518b.findViewById(i.ssid_edit);
        this.f21518b.findViewById(i.save_device_button).setOnClickListener(new a());
        ((CheckBox) this.f21518b.findViewById(i.password_show_view)).setOnClickListener(new b());
        this.f20913p.setOnEditorActionListener(new c());
        getActivity().getWindow().setSoftInputMode(16);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public k i1() {
        return new hm.a(zd0.a.t(this.f21517a), this.f20916s, getResources());
    }

    @Override // gm.l
    public void R3(String str) {
        Rc("QuickSetupManualSetWifiFragment.TAG_PROGRESS_DIALOG");
        DeviceContext deviceContext = this.f20916s;
        if (deviceContext != null && deviceContext.getDeviceState() != null) {
            this.f20916s.getDeviceState().setIgnoreConnectionUnavailableTracking(Boolean.FALSE);
        }
        Toast.makeText(getActivity(), "Set network failed: " + str, 1).show();
    }

    @Override // gm.l
    public void Ra(TPScanResult tPScanResult, String str) {
        Rc("QuickSetupManualSetWifiFragment.TAG_PROGRESS_DIALOG");
        g gVar = this.f20914q;
        if (gVar != null) {
            gVar.a(tPScanResult, str);
        }
    }

    public void fe(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof g) {
            this.f20914q = (g) activity;
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_manual_set_wifi, viewGroup, false);
        Sd();
        je();
        return this.f21518b;
    }
}
