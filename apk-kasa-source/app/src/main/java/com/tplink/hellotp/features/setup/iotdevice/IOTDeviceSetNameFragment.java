package com.tplink.hellotp.features.setup.iotdevice;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.util.r;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class IOTDeviceSetNameFragment extends TPFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.setup.iotdevice.a f20783f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f20784g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f20785i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Button f20786k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f20787o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceType f20788p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextWatcher f20789q = new b();

    class a implements TextView.OnEditorActionListener {
        a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 5) {
                return false;
            }
            IOTDeviceSetNameFragment.this.Cd();
            return true;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20792a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20792a = iArr;
            try {
                iArr[DeviceType.DOOR_LOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20792a[DeviceType.CONTACT_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20792a[DeviceType.MOTION_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20792a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static IOTDeviceSetNameFragment Ad() {
        return new IOTDeviceSetNameFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Cd() {
        com.tplink.hellotp.features.setup.iotdevice.a aVar;
        if (!yd() || (aVar = this.f20783f) == null) {
            r.a("IOTDeviceSetNameFragment", "invalid device name");
        } else {
            aVar.e4(this.f20784g.getText().toString());
        }
    }

    private void Dd() {
        DeviceType deviceType = this.f20788p;
        if (deviceType != null) {
            int i11 = c.f20792a[deviceType.ordinal()];
            if (i11 == 1 || i11 == 2) {
                this.f20785i.setText(p.contact_sensor_set_name_detail_text);
                this.f20784g.setText(p.contact_sensor_set_name_hint_text);
            } else if (i11 == 3) {
                this.f20785i.setText(p.motion_sensor_set_name_detail_text);
                this.f20784g.setText(p.motion_sensor_set_name_hint_text);
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f20785i.setText(p.smart_bulb_zigbee_install_guide_give_a_name);
                this.f20784g.setText(p.z_light_bulb_set_name_hint_text);
            }
        }
    }

    private void Ed() {
        this.f20785i = (TextView) this.f21518b.findViewById(i.change_label_message);
        EditText editText = (EditText) this.f21518b.findViewById(i.device_label_edit_text);
        this.f20784g = editText;
        editText.setSelectAllOnFocus(true);
        EditText editText2 = this.f20784g;
        editText2.setSelection(editText2.getText().length());
        this.f20784g.setOnEditorActionListener(new a());
        this.f20784g.addTextChangedListener(this.f20789q);
        Button button = (Button) this.f21518b.findViewById(i.next_button);
        this.f20786k = button;
        button.setOnClickListener(this);
        this.f20787o = (TextView) this.f21518b.findViewById(i.change_label_error_message);
    }

    private boolean yd() {
        int iB = com.tplink.common.i.b(this.f20784g.getText().toString().trim());
        switch (iB) {
            case 4000:
                new o8.a(this.f20787o, getActivity()).c(p.setting_name_empty);
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                new o8.a(this.f20787o, getActivity()).c(p.setting_name_allowed_char);
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                new o8.a(this.f20787o, getActivity()).c(p.setting_name_no_special_char);
                break;
        }
        return iB == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (!(activity instanceof com.tplink.hellotp.features.setup.iotdevice.a)) {
            throw new IllegalArgumentException("fragment must implement IOTDeviceSetupInterface");
        }
        this.f20783f = (com.tplink.hellotp.features.setup.iotdevice.a) activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.next_button) {
            Cd();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_setup_name, viewGroup, false);
        this.f20788p = this.f20783f.getDeviceType();
        Ed();
        Dd();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getActivity().getWindow().setSoftInputMode(5);
        this.f20784g.requestFocus();
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(this.f20784g, 1);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        Yc(this.f21518b);
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable.length() > 0) {
                IOTDeviceSetNameFragment.this.f20786k.setEnabled(true);
            } else {
                IOTDeviceSetNameFragment.this.f20786k.setEnabled(false);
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
