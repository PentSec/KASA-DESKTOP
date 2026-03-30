package com.tplink.hellotp.features.setup.quicksetup;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.model.AccountManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import gm.o;
import gm.p;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class QuickSetupSetPasswordFragment extends AbstractMvpFragment<p, o> implements p {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Button f20943i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f20944k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SmartREAuthenticationDialogFragment f20945o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextWatcher f20946p = new c();

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 == 5) {
                QuickSetupSetPasswordFragment quickSetupSetPasswordFragment = QuickSetupSetPasswordFragment.this;
                if (quickSetupSetPasswordFragment.de(quickSetupSetPasswordFragment.f20944k.getText().toString())) {
                    QuickSetupSetPasswordFragment.this.Yc(textView);
                    QuickSetupSetPasswordFragment.this.getPresenter().b2(QuickSetupSetPasswordFragment.this.f20944k.getText().toString());
                    return true;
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
            QuickSetupSetPasswordFragment quickSetupSetPasswordFragment = QuickSetupSetPasswordFragment.this;
            if (quickSetupSetPasswordFragment.de(quickSetupSetPasswordFragment.f20944k.getText().toString())) {
                QuickSetupSetPasswordFragment.this.Yc(view);
                QuickSetupSetPasswordFragment.this.getPresenter().b2(QuickSetupSetPasswordFragment.this.f20944k.getText().toString());
            }
        }
    }

    class d implements SmartREAuthenticationDialogFragment.d {
        d() {
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void a() {
            r.g("QuickSetupSetPasswordFragment.TAG_PROGRESS_DIALOG_FRAGMENT", "RE270: Cancel admin authentication");
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void b(String str) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) QuickSetupSetPasswordFragment.this.Wd();
            deviceContextImpl.setUsername("admin");
            deviceContextImpl.setPassword(str);
            QuickSetupSetPasswordFragment.this.ce();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ce() {
        getPresenter().m3();
        getPresenter().J0();
        getPresenter().G();
        if (getActivity() instanceof SmartREQuickSetupActivity) {
            ((SmartREQuickSetupActivity) getActivity()).Qh(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean de(String str) {
        if (!str.equalsIgnoreCase(getString(u7.p.admin_hint))) {
            return true;
        }
        Toast.makeText(getActivity(), getString(u7.p.error_password_admin), 1).show();
        return false;
    }

    public static QuickSetupSetPasswordFragment fe(DeviceContextImpl deviceContextImpl, DeviceType deviceType) {
        QuickSetupSetPasswordFragment quickSetupSetPasswordFragment = new QuickSetupSetPasswordFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("QuickSetupSetPasswordFragment.ARG_DEVICE_CONTEXT", deviceContextImpl);
        bundle.putString("QuickSetupSetPasswordFragment.ARG_DEVICE_TYPE", deviceType.name());
        quickSetupSetPasswordFragment.setArguments(bundle);
        return quickSetupSetPasswordFragment;
    }

    private void je() {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        this.f20944k = editText;
        Editable text = editText.getText();
        if (text instanceof Spannable) {
            Selection.setSelection(text, text.length());
        }
        this.f20944k.setSelectAllOnFocus(true);
        this.f20944k.requestFocus();
        this.f20944k.addTextChangedListener(this.f20946p);
        this.f20944k.setOnEditorActionListener(new a());
        Button button = (Button) this.f21518b.findViewById(i.next_button);
        this.f20943i = button;
        button.setOnClickListener(new b());
    }

    private void le() {
        if (this.f20945o == null) {
            SmartREAuthenticationDialogFragment smartREAuthenticationDialogFragmentKd = SmartREAuthenticationDialogFragment.kd(Wd());
            this.f20945o = smartREAuthenticationDialogFragmentKd;
            smartREAuthenticationDialogFragmentKd.pd(new d());
        }
        this.f20945o.sd((AppCompatActivity) getActivity());
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    public void Rc(String str) {
        if (this.f21519c) {
            u.a(getFragmentManager(), str);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Sd, reason: merged with bridge method [inline-methods] */
    public o i1() {
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(x7.i.e());
        String timezoneId = this.f21517a.d().getTimezoneId();
        if (TextUtils.isEmpty(timezoneId)) {
            timezoneId = timeZoneInfo.getTimezoneId();
        }
        return new jm.d(this.f21517a.d(), zd0.c.i(), zd0.a.s(getActivity()), Wd(), timeZoneInfo, timezoneId, AccountManager.getInstance(), new vm.a(this.f21517a.i().b()), this.f21517a.i().b());
    }

    public DeviceContext Wd() {
        if (getArguments() != null) {
            return (DeviceContextImpl) getArguments().getSerializable("QuickSetupSetPasswordFragment.ARG_DEVICE_CONTEXT");
        }
        return null;
    }

    @Override // gm.p
    public void X7(IOTResponse iOTResponse) {
        if (wa.a.a(iOTResponse)) {
            le();
        } else {
            if (TextUtils.isEmpty(iOTResponse.getMsg())) {
                return;
            }
            Toast.makeText(getActivity(), iOTResponse.getMsg(), 0).show();
        }
    }

    @Override // gm.p
    public void Xe() {
        ce();
    }

    @Override // gm.p
    public void Z0() {
        Rc("QuickSetupSetPasswordFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_admin_setup_password, viewGroup, false);
        je();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment
    protected void qd(String str, String str2) {
        if (this.f21519c) {
            u.b(getActivity(), getFragmentManager(), str, str2);
        }
    }

    @Override // gm.p
    public void t() {
        qd(getString(u7.p.text_saving_your_changes), "QuickSetupSetPasswordFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 0) {
                QuickSetupSetPasswordFragment.this.f20943i.setEnabled(true);
            } else {
                QuickSetupSetPasswordFragment.this.f20943i.setEnabled(false);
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
