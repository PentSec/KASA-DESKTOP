package com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.textfield.TextInputLayout;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork.ui.WifiPasswordInputView;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplink.hellotp.ui.RadioButtonPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointCipherType;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import org.eclipse.paho.client.mqttv3.MqttTopic;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ManualJoinNetworkFragment extends AbstractMvpFragment<al.b, al.a> implements al.b, yk.d {
    public static final String B = "ManualJoinNetworkFragment";
    private static final String H = ManualJoinNetworkFragment.class.getSimpleName() + ".TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private yk.c f19859i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private RadioGroup f19860k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EditText f19861o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private EditText f19862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextInputLayout f19863q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WifiPasswordInputView f19864r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ButtonWithProgress f19865s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c f19866v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private DeviceContext f19867w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private AddDeviceViewType f19868x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View.OnClickListener f19869y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextWatcher f19870z = new e();
    private RadioGroup.OnCheckedChangeListener A = new f();

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 == 5) {
                if (!ManualJoinNetworkFragment.this.Ke()) {
                    ManualJoinNetworkFragment.this.f19861o.requestFocus();
                    return true;
                }
                ManualJoinNetworkFragment.this.f19862p.setFocusableInTouchMode(true);
                ManualJoinNetworkFragment.this.f19862p.requestFocus();
            }
            return false;
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ManualJoinNetworkFragment manualJoinNetworkFragment = ManualJoinNetworkFragment.this;
            manualJoinNetworkFragment.Yc(((TPFragment) manualJoinNetworkFragment).f21518b);
            ManualJoinNetworkFragment.this.getActivity().onBackPressed();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ManualJoinNetworkFragment.this.Ke() && ManualJoinNetworkFragment.this.Fe()) {
                if (!td0.b.u(ManualJoinNetworkFragment.this.f19868x) && !ManualJoinNetworkFragment.this.f19859i.z9() && !i.u().c().L()) {
                    ManualJoinNetworkFragment.this.f19859i.g5();
                    return;
                }
                ManualJoinNetworkFragment.this.pb(false);
                ManualJoinNetworkFragment.this.f19865s.c(true);
                ManualJoinNetworkFragment.this.f19866v.d(ManualJoinNetworkFragment.this.f19867w);
                ManualJoinNetworkFragment.this.getPresenter().e2(ManualJoinNetworkFragment.this.f19867w, ManualJoinNetworkFragment.this.De());
                ManualJoinNetworkFragment manualJoinNetworkFragment = ManualJoinNetworkFragment.this;
                manualJoinNetworkFragment.Yc(((TPFragment) manualJoinNetworkFragment).f21518b);
            }
        }
    }

    class f implements RadioGroup.OnCheckedChangeListener {
        f() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i11) {
            ManualJoinNetworkFragment.this.f19864r.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AccessPoint De() {
        AccessPointKeyType accessPointKeyTypeXe;
        AccessPoint accessPoint = new AccessPoint();
        RadioGroup radioGroup = this.f19860k;
        if (radioGroup != null && (accessPointKeyTypeXe = xe(radioGroup.getCheckedRadioButtonId())) != null) {
            accessPoint.setKeyType(accessPointKeyTypeXe);
        }
        accessPoint.setCipherType(AccessPointCipherType.AUTO);
        EditText editText = this.f19861o;
        if (editText != null) {
            accessPoint.setSsid(editText.getText().toString());
        }
        EditText editText2 = this.f19862p;
        if (editText2 != null) {
            accessPoint.setPassword(editText2.getText().toString());
        }
        return accessPoint;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Fe() {
        this.f19864r.setAccessPoint(De());
        WifiPasswordInputView wifiPasswordInputView = this.f19864r;
        return wifiPasswordInputView != null && wifiPasswordInputView.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ke() {
        this.f19863q.setErrorEnabled(false);
        if (!TextUtils.isEmpty(this.f19861o.getText().toString().trim())) {
            return true;
        }
        this.f19863q.setError(getString(p.error_empty_ssid_4_7_qse211));
        return false;
    }

    private void Le(View view) {
        ScanNetwork network;
        if (this.f19859i == null || view == null) {
            return;
        }
        RadioButtonPlus radioButtonPlus = (RadioButtonPlus) view.findViewById(u7.i.wpa3_tab);
        RadioButtonPlus radioButtonPlus2 = (RadioButtonPlus) view.findViewById(u7.i.wpa2_tab);
        TextView textView = (TextView) view.findViewById(u7.i.text_2G_hint);
        if (radioButtonPlus == null || radioButtonPlus2 == null || textView == null || (network = this.f19859i.getNetwork()) == null || network.getWpa3Support() == null) {
            return;
        }
        if (!network.getWpa3Support().booleanValue()) {
            radioButtonPlus.setVisibility(8);
            radioButtonPlus2.setText(getString(p.manual_set_up_wpa2));
            textView.setText(getString(p.support_24g_not_support_wpa3));
            return;
        }
        radioButtonPlus.setVisibility(0);
        radioButtonPlus2.setText(getString(p.manual_set_up_wpa2) + MqttTopic.TOPIC_LEVEL_SEPARATOR + getString(p.wpa3));
        textView.setText(getString(p.manual_setup_2G_band_support_msg));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pb(boolean z11) {
        if (z11) {
            ln.b.g((AppCompatActivity) getActivity(), H);
        } else {
            ln.b.b((AppCompatActivity) getActivity(), H);
        }
    }

    private void re() {
        ((InputMethodManager) getContext().getSystemService("input_method")).toggleSoftInput(2, 1);
    }

    private AccessPointKeyType xe(int i11) {
        if (i11 == u7.i.wpa3_tab) {
            return AccessPointKeyType.WPA3;
        }
        if (i11 == u7.i.wpa2_tab) {
            return AccessPointKeyType.WPA2PSK;
        }
        if (i11 == u7.i.wpa_tab) {
            return AccessPointKeyType.WPAPSK;
        }
        if (i11 == u7.i.wep_tab) {
            return AccessPointKeyType.WEP;
        }
        return null;
    }

    @Override // al.b
    public void Sb(boolean z11) {
        pb(true);
        if (z11) {
            this.f19859i.h4(De());
        } else {
            this.f19865s.b();
            Toast.makeText(getContext(), getString(p.request_failed_dialog_message), 1).show();
        }
    }

    @Override // yk.d
    public void Xb(yk.c cVar) {
        this.f19859i = cVar;
    }

    @Override // yk.d
    public String f() {
        return B;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (activity instanceof yk.c) {
            yk.c cVar = (yk.c) activity;
            this.f19859i = cVar;
            this.f19867w = cVar.getDeviceContext();
            this.f19868x = this.f19859i.e0();
        }
    }

    @Override // pn.d
    public boolean onBackPressed() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_manual_join_network, viewGroup, false);
        this.f21518b = viewInflate;
        viewInflate.setOnTouchListener(new a());
        this.f19866v = new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c(zd0.a.t(this.f21517a));
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.f19865s.getWindowToken(), 0);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f19860k = (RadioGroup) view.findViewById(u7.i.wifi_security_type_group);
        Le(view);
        this.f19863q = (TextInputLayout) view.findViewById(u7.i.layout_network_name);
        EditText editText = (EditText) view.findViewById(u7.i.et_network_name);
        this.f19861o = editText;
        editText.setOnEditorActionListener(new b());
        this.f19861o.addTextChangedListener(this.f19870z);
        this.f19861o.requestFocus();
        re();
        WifiPasswordInputView wifiPasswordInputView = (WifiPasswordInputView) view.findViewById(u7.i.layout_password_manual_join);
        this.f19864r = wifiPasswordInputView;
        wifiPasswordInputView.setExternalOnClickListener(this.f19869y);
        this.f19864r.d(this.f19870z);
        this.f19864r.f();
        this.f19862p = (EditText) view.findViewById(u7.i.et_password);
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(u7.i.button_join);
        this.f19865s = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this.f19869y);
        this.f19865s.setEnabled(false);
        view.findViewById(u7.i.image_nav_back).setOnClickListener(new c());
        this.f19860k.setOnCheckedChangeListener(this.A);
        DeviceContext deviceContext = this.f19867w;
        if (deviceContext == null || !td0.b.C(deviceContext)) {
            return;
        }
        view.findViewById(u7.i.text_2G_hint).setVisibility(0);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: ve, reason: merged with bridge method [inline-methods] */
    public al.a i1() {
        UserContext userContextO = td0.c.o(zd0.a.t(this.f21517a));
        if (td0.b.J(this.f19867w)) {
            ((UserContextImpl) userContextO).setEmail("kasa@tp-link.net");
        }
        return new al.c(userContextO);
    }

    class e implements TextWatcher {
        e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ManualJoinNetworkFragment.this.f19865s.setEnabled((TextUtils.isEmpty(ManualJoinNetworkFragment.this.f19861o.getText().toString().trim()) || TextUtils.isEmpty(ManualJoinNetworkFragment.this.f19862p.getText().toString().trim())) ? false : true);
            ManualJoinNetworkFragment.this.f19864r.e();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
