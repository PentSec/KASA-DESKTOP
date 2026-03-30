package com.tplink.hellotp.features.devicesettings;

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
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.common.i;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.p;
import ve.d;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceSettingSetNameFragment extends AbstractMvpFragment<ve.c, ve.b> implements ve.c, View.OnClickListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f15798y = "DeviceSettingSetNameFragment";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f15799i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EditText f15800k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f15801o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ButtonWithProgressView f15802p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private DeviceContext f15803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f15804r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f15805s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f15806v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextWatcher f15807w = new a();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView.OnEditorActionListener f15808x = new b();

    class b implements TextView.OnEditorActionListener {
        b() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            DeviceSettingSetNameFragment.this.de();
            return true;
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15811a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f15811a = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15811a[DeviceType.MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15811a[DeviceType.CONTACT_SENSOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15811a[DeviceType.SMART_SWITCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15811a[DeviceType.SMART_PLUG_MINI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15811a[DeviceType.SMART_PLUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15811a[DeviceType.SMART_BULB.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15811a[DeviceType.IOT_ROUTER_SMART_BULB.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private void Gd() {
        getActivity().getWindow().setSoftInputMode(16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Ld() {
        String strTrim = this.f15800k.getText().toString().trim();
        this.f15806v = strTrim;
        int iB = i.b(strTrim);
        switch (iB) {
            case 4000:
                new o8.a(this.f15801o, getActivity()).c(p.setting_name_empty);
                break;
            case PlaybackException.ERROR_CODE_DECODER_INIT_FAILED /* 4001 */:
                new o8.a(this.f15801o, getActivity()).c(p.setting_name_allowed_char);
                break;
            case PlaybackException.ERROR_CODE_DECODER_QUERY_FAILED /* 4002 */:
                new o8.a(this.f15801o, getActivity()).c(p.setting_name_no_special_char);
                break;
        }
        return iB == 0;
    }

    private void Sd() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) arguments.getSerializable("EXTRA_KEY_DEVICE_CONTEXT");
            this.f15803q = deviceContextImpl;
            if (deviceContextImpl != null) {
                this.f15804r = deviceContextImpl.getDeviceType();
                this.f15805s = this.f15803q.getDeviceId();
            }
        }
    }

    public static DeviceSettingSetNameFragment Wd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        DeviceSettingSetNameFragment deviceSettingSetNameFragment = new DeviceSettingSetNameFragment();
        deviceSettingSetNameFragment.setArguments(bundle);
        return deviceSettingSetNameFragment;
    }

    private void ce(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void de() {
        if (Ld()) {
            this.f15802p.c();
            ce(this.f15800k);
            getPresenter().setName(this.f15806v);
        }
    }

    private void fe() {
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(this.f15803q);
        int i11 = p.device_name_message_bulb;
        switch (c.f15811a[deviceTypeFrom.ordinal()]) {
            case 1:
                i11 = p.device_name_message_kc;
                break;
            case 2:
                i11 = p.motion_sensor_set_name_detail_text;
                break;
            case 3:
                i11 = p.contact_sensor_set_name_detail_text;
                break;
        }
        this.f15799i.setText(i11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Od, reason: merged with bridge method [inline-methods] */
    public ve.b i1() {
        return new d(this.f15803q, zd0.a.t(this.f21517a), this.f21517a.c());
    }

    @Override // ve.c
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = getString(p.error_fail_to_control) + this.f15803q.getDeviceAlias();
        }
        new o8.a(this.f15801o, getActivity()).d(str);
        this.f15802p.a();
    }

    public void initView() {
        this.f15799i = (TextView) this.f21518b.findViewById(u7.i.change_label_message);
        EditText editText = (EditText) this.f21518b.findViewById(u7.i.device_label_edit_text);
        this.f15800k = editText;
        editText.setText(this.f15803q.getDeviceAlias());
        this.f15801o = (TextView) this.f21518b.findViewById(u7.i.change_label_error_message);
        ButtonWithProgressView buttonWithProgressView = (ButtonWithProgressView) this.f21518b.findViewById(u7.i.button_save);
        this.f15802p = buttonWithProgressView;
        buttonWithProgressView.setButtonText(getString(p.button_save_uppercase));
        this.f21518b.findViewById(u7.i.back_exit).setOnClickListener(this);
        this.f15802p.setOnClickListener(this);
        Editable text = this.f15800k.getText();
        if (text instanceof Spannable) {
            Selection.setSelection(text, text.length());
        }
        this.f15800k.addTextChangedListener(this.f15807w);
        this.f15800k.setOnEditorActionListener(this.f15808x);
        fe();
    }

    @Override // ve.c
    public void j() {
        this.f15802p.a();
        ((DeviceContextImpl) this.f15803q).setDeviceAlias(this.f15806v);
        getActivity().onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == u7.i.back_exit) {
            ce(view);
            getActivity().onBackPressed();
        } else if (id2 == u7.i.button_view) {
            de();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f21518b = layoutInflater.inflate(j.fragment_device_setting_set_name, viewGroup, false);
        Sd();
        initView();
        return this.f21518b;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Gd();
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            DeviceSettingSetNameFragment.this.f15802p.setEnabled(DeviceSettingSetNameFragment.this.Ld());
            if (editable.length() > 0) {
                DeviceSettingSetNameFragment.this.f15802p.setEnabled(true);
            } else {
                DeviceSettingSetNameFragment.this.f15802p.setEnabled(false);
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
