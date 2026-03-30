package com.tplink.hellotp.features.setup.quicksetup;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.common.i;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class QuickSetupChangeAliasFragment extends AbstractMvpFragment<gm.b, gm.a> implements gm.b, View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private EditText f20888i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Button f20889k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f20890o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceType f20891p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceContext f20892q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d f20893r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextWatcher f20894s = new c();

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            if (QuickSetupChangeAliasFragment.this.Ld()) {
                QuickSetupChangeAliasFragment.this.de();
            }
            return true;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (QuickSetupChangeAliasFragment.this.f20893r != null) {
                QuickSetupChangeAliasFragment.this.f20893r.U6();
            }
        }
    }

    public interface d {
        void P9();

        void U6();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ld() {
        int iB = i.b(this.f20888i.getText().toString().trim());
        switch (iB) {
            case 4000:
                new o8.a(this.f20890o, getActivity()).c(p.setting_name_empty);
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                new o8.a(this.f20890o, getActivity()).c(p.setting_name_allowed_char);
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                new o8.a(this.f20890o, getActivity()).c(p.setting_name_no_special_char);
                break;
        }
        return iB == 0;
    }

    private boolean Sd() {
        Bundle arguments = getArguments();
        if (!arguments.containsKey("QuickSetupChangeAliasFragment.KEY_DEVICE_TYPE") || !arguments.containsKey("QuickSetupChangeAliasFragment.DEVICE_CONTEXT")) {
            return false;
        }
        this.f20891p = (DeviceType) arguments.getSerializable("QuickSetupChangeAliasFragment.KEY_DEVICE_TYPE");
        this.f20892q = (DeviceContext) arguments.getSerializable("QuickSetupChangeAliasFragment.DEVICE_CONTEXT");
        return true;
    }

    public static QuickSetupChangeAliasFragment Wd(DeviceContextImpl deviceContextImpl, DeviceType deviceType) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("QuickSetupChangeAliasFragment.DEVICE_CONTEXT", deviceContextImpl);
        bundle.putSerializable("QuickSetupChangeAliasFragment.KEY_DEVICE_TYPE", deviceType);
        QuickSetupChangeAliasFragment quickSetupChangeAliasFragment = new QuickSetupChangeAliasFragment();
        quickSetupChangeAliasFragment.setArguments(bundle);
        return quickSetupChangeAliasFragment;
    }

    private boolean ce() {
        String deviceAlias = this.f20892q.getDeviceAlias();
        r.e("ChangeLabelFragment", "deviceAlias: " + deviceAlias);
        if (deviceAlias.length() == 0) {
            return false;
        }
        DeviceType deviceType = this.f20891p;
        if (deviceType == DeviceType.SMART_PLUG || deviceType == DeviceType.SMART_PLUG_MINI) {
            return (deviceAlias.length() == 23 && deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Plug_".toLowerCase())) ? false : true;
        }
        if (deviceType != DeviceType.SMART_SWITCH) {
            return deviceType == DeviceType.SMART_BULB ? (deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Bulb_".toLowerCase()) && deviceAlias.length() == 23) ? false : true : deviceType == DeviceType.IP_CAMERA ? !deviceAlias.toLowerCase().startsWith("KC120 1.0".toLowerCase()) : (deviceType == DeviceType.EXTENDER_SMART_PLUG && deviceAlias.startsWith("My Wi-Fi Extender+")) ? false : true;
        }
        if (deviceAlias.toLowerCase().startsWith("TP-LINK_Smart Switch_".toLowerCase()) && deviceAlias.length() == 25) {
            return false;
        }
        return (deviceAlias.toLowerCase().startsWith("TP-LINK_HS210_".toLowerCase()) && deviceAlias.length() == 18) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        Yc(getView());
        qd(getString(p.setting_name_saving), "ChangeLabelFragment.TAG_PROGRESS_FRAGMENT");
        ((gm.a) this.f22611g).Q4();
        ((gm.a) this.f22611g).G();
        ((gm.a) this.f22611g).j3(this.f20888i.getText().toString().trim());
    }

    @Override // gm.b
    public void N7() {
        Rc("ChangeLabelFragment.TAG_PROGRESS_FRAGMENT");
        if (this.f21519c) {
            new o8.a(this.f20890o, getActivity()).d(getString(p.msg_failed_auto));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public gm.a i1() {
        UserContext userContextO = td0.c.o(zd0.a.r());
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(x7.i.e());
        String timezoneId = this.f21517a.d().getTimezoneId();
        return new gm.c(this.f21517a.d(), this.f21517a.i().b(), TextUtils.isEmpty(timezoneId) ? timeZoneInfo.getTimezoneId() : timezoneId, new vm.a(this.f21517a.i().b()), this.f21517a.i().a().g(), zd0.a.t(this.f21517a), userContextO, this.f20892q);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void Rc(String str) {
        if (this.f21519c) {
            u.a(getFragmentManager(), str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof d)) {
            throw new IllegalArgumentException("fragment must implement ChangeAliasNavInterface");
        }
        this.f20893r = (d) activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == u7.i.next_button) {
            if (Ld()) {
                de();
            } else {
                r.e("ChangeLabelFragment", "invalid alias");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0044  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View onCreateView(android.view.LayoutInflater r3, android.view.ViewGroup r4, android.os.Bundle r5) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.setup.quicksetup.QuickSetupChangeAliasFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getWindow().setSoftInputMode(5);
        this.f20888i.requestFocus();
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(this.f20888i, 1);
    }

    @Override // gm.b
    public void q6() {
        Rc("ChangeLabelFragment.TAG_PROGRESS_FRAGMENT");
        this.f20893r.P9();
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void qd(String str, String str2) {
        if (this.f21519c) {
            u.b(getActivity(), getFragmentManager(), str, str2);
        }
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 0) {
                QuickSetupChangeAliasFragment.this.f20889k.setEnabled(true);
            } else {
                QuickSetupChangeAliasFragment.this.f20889k.setEnabled(false);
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
