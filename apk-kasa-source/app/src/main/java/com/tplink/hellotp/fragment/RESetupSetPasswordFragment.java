package com.tplink.hellotp.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.databinding.library.baseAdapters.BR;
import cn.f;
import com.tplink.hellotp.activity.REDetailActivity;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.model.HostInfo;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import java.util.Date;
import org.json.JSONException;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RESetupSetPasswordFragment extends TPFragment {

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RESetupSetPasswordFragment.this.Ed(view);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            RESetupSetPasswordFragment.this.Gd();
        }
    }

    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21441a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f21441a = iArr;
            try {
                iArr[SubTaskEnum.SET_CREDENTIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private void Ad() {
        org.json.b currentDevice = this.f21517a.l().getCurrentDevice();
        if (currentDevice == null) {
            currentDevice = new org.json.b();
            try {
                currentDevice.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
        }
        org.json.b bVar = this.f21517a.l().f21718s;
        HostInfo pendingDownlinkHostInfo = this.f21517a.l().getPendingDownlinkHostInfo();
        try {
            if (!TextUtils.isEmpty(bVar.optString("KEY_DOWNLINK_2G_SSID", ""))) {
                currentDevice.put("KEY_RE_SSID_2G", bVar.optString("KEY_DOWNLINK_2G_SSID", ""));
                currentDevice.put("KEY_RE_PASSPHRASE_2G", bVar.optString("KEY_DOWNLINK_2G_PASSPHRASE", ""));
                if (pendingDownlinkHostInfo.hasWireless24()) {
                    currentDevice.put("KEY_DEVICE_BSSID_2G", pendingDownlinkHostInfo.getWireless24().getBSSID());
                }
            }
            if (!TextUtils.isEmpty(bVar.optString("KEY_DOWNLINK_5G_SSID", ""))) {
                currentDevice.put("KEY_RE_SSID_5G", bVar.optString("KEY_DOWNLINK_5G_SSID", ""));
                currentDevice.put("KEY_RE_PASSPHRASE_5G", bVar.optString("KEY_DOWNLINK_5G_PASSPHRASE", ""));
                if (pendingDownlinkHostInfo.hasWireless5()) {
                    currentDevice.put("KEY_DEVICE_BSSID_5G", pendingDownlinkHostInfo.getWireless5().getBSSID());
                }
            }
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        try {
            currentDevice.put("KEY_RE_USERNAME", "admin");
            currentDevice.put("KEY_RE_PASSWORD", this.f21517a.l().getPassword());
            currentDevice.put("KEY_DEVICE_NAME", this.f21517a.l().f21718s.optString("KEY_DEVICE_NAME", ""));
        } catch (JSONException e13) {
            e13.printStackTrace();
        }
        this.f21517a.l().setDevice(currentDevice);
        startActivity(new Intent(getActivity(), (Class<?>) REDetailActivity.class));
        getActivity().finish();
    }

    private void Cd() {
        TextView textView = (TextView) this.f21518b.findViewById(i.password_error);
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        textView.setText("");
        editText.setBackgroundResource(h.edittext_white_rect_background);
    }

    private void Dd(StatusType statusType, String str) {
        Rc("RESetupSetPasswordFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (statusType == StatusType.SUCCESS) {
            r.f("RESetupSetPasswordFragment", "on set login credentials success");
            Wd();
            Ad();
            Toast.makeText(getActivity(), "Change password successful", 0).show();
            return;
        }
        r.f("RESetupSetPasswordFragment", "on set login credentials error: " + str);
        Od("Change Password", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gd() {
        String string = ((EditText) this.f21518b.findViewById(i.password_edit)).getText().toString();
        if (TextUtils.isEmpty(string)) {
            Toast.makeText(getActivity(), "Please enter a password.", 0).show();
        } else {
            qd(getString(p.text_saving_your_changes), "RESetupSetPasswordFragment.TAG_PROGRESS_DIALOG_FRAGMENT");
            this.f21517a.q().C("admin", string);
        }
    }

    private void Ld() {
        ((TPActivity) getActivity()).getSupportActionBar().setTitle(p.setup_change_password);
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        String strOptString = this.f21517a.l().f21718s.optString("KEY_DEVICE_PASSWORD", "");
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = this.f21517a.l().getPassword();
        }
        editText.setText(strOptString);
        editText.setSelection(editText.getText().length());
        editText.addTextChangedListener(new a());
        ((CheckBox) this.f21518b.findViewById(i.password_show_view)).setOnClickListener(new b());
        ((Button) this.f21518b.findViewById(i.save_device_button)).setOnClickListener(new c());
    }

    private void Od(String str, String str2) {
        r.e("RESetupSetPasswordFragment", "error encountered: " + str2);
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.show(getChildFragmentManager(), "RESetupSetPasswordFragment.TAG_ERROR_DIALOG_FRAGMENT");
    }

    private void Sd(String str) {
        TextView textView = (TextView) this.f21518b.findViewById(i.password_error);
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        textView.setText(str);
        editText.setBackgroundResource(h.edittext_white_rect_background_error);
    }

    private void Wd() {
        String password = this.f21517a.l().getPassword();
        View view = this.f21518b;
        int i11 = i.password_edit;
        ((EditText) view.findViewById(i11)).setText(password);
        boolean zIsChecked = ((CheckBox) this.f21518b.findViewById(i.save_password_checkbox)).isChecked();
        org.json.b currentDevice = null;
        try {
            currentDevice = this.f21517a.l().getCurrentDevice();
            if (currentDevice == null) {
                org.json.b bVar = new org.json.b();
                try {
                    bVar.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
                    currentDevice = bVar;
                } catch (JSONException e11) {
                    e = e11;
                    currentDevice = bVar;
                    e.printStackTrace();
                }
            }
            if (zIsChecked) {
                currentDevice.put("KEY_RE_PASSWORD", ((EditText) this.f21518b.findViewById(i11)).getText().toString());
            } else {
                currentDevice.put("KEY_RE_PASSWORD", "");
            }
        } catch (JSONException e12) {
            e = e12;
        }
        this.f21517a.l().setDevice(currentDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean yd(String str) {
        String string;
        boolean z11;
        if (str.length() <= 0 || str.length() > f.f2090a.intValue()) {
            string = getString(p.re_change_admin_password_length_error);
            int length = str.length();
            Integer num = f.f2090a;
            if (length > num.intValue()) {
                EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
                editText.setText(str.substring(0, num.intValue()));
                editText.setSelection(editText.getText().length());
            }
            z11 = false;
        } else {
            z11 = true;
            string = "";
        }
        if (z11) {
            Cd();
        } else {
            Sd(string);
        }
        return z11;
    }

    public void Ed(View view) {
        EditText editText = (EditText) this.f21518b.findViewById(i.password_edit);
        if (((CheckBox) view).isChecked()) {
            editText.setInputType(BR.moveListener);
        } else {
            editText.setInputType(BR.location);
        }
        editText.setSelection(editText.getText().length());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_re_setup_set_password, viewGroup, false);
        Ld();
        return this.f21518b;
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("RESetupSetPasswordFragment", "on event");
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        if (d.f21441a[pVar.f2164b.ordinal()] != 1) {
            return;
        }
        Dd(statusType, str);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ve0.c.b().n(this);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        ve0.c.b().s(this);
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            RESetupSetPasswordFragment.this.yd(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
