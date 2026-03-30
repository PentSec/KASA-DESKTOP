package com.tplink.hellotp.features.devicesettings.smartre.password;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREChangePasswordFragment extends AbstractMvpFragment<com.tplink.hellotp.features.devicesettings.smartre.password.b, com.tplink.hellotp.features.devicesettings.smartre.password.a> implements com.tplink.hellotp.features.devicesettings.smartre.password.b {
    public static final String H = "SmartREChangePasswordFragment";
    private static final String I = SmartREChangePasswordFragment.class.getSimpleName() + "_TAG_PROGRESS_DIALOG";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DeviceContext f17631i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Toolbar f17632k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EditText f17633o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CheckBox f17634p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private EditText f17635q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CheckBox f17636r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f17637s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Button f17638v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextWatcher f17639w = new b();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextWatcher f17640x = new c();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17641y = new d();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f17642z = new e();
    private TextView.OnEditorActionListener A = new f();
    private View.OnClickListener B = new g();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREChangePasswordFragment.this.Yc(view);
            SmartREChangePasswordFragment.this.getActivity().onBackPressed();
        }
    }

    class d implements CompoundButton.OnCheckedChangeListener {
        d() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SmartREChangePasswordFragment.this.f17633o.setInputType(z11 ? BR.monthSelectedListener : BR.location);
            Editable text = SmartREChangePasswordFragment.this.f17633o.getText();
            Selection.setSelection(text, text.length());
        }
    }

    class e implements CompoundButton.OnCheckedChangeListener {
        e() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SmartREChangePasswordFragment.this.f17635q.setInputType(z11 ? BR.monthSelectedListener : BR.location);
            Editable text = SmartREChangePasswordFragment.this.f17635q.getText();
            Selection.setSelection(text, text.length());
        }
    }

    class f implements TextView.OnEditorActionListener {
        f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
            if (i11 != 6) {
                return false;
            }
            SmartREChangePasswordFragment.this.Yc(textView);
            SmartREChangePasswordFragment.this.re();
            return true;
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREChangePasswordFragment.this.Yc(view);
            SmartREChangePasswordFragment.this.re();
        }
    }

    private void je() {
        if (getArguments() != null) {
            this.f17631i = (DeviceContext) getArguments().getSerializable("EXTRA_KEY_DEVICE_CONTEXT");
        }
        if (this.f17631i == null) {
            this.f17631i = new DeviceContextImpl();
        }
    }

    private boolean le(String str) {
        return (TextUtils.isEmpty(str) ^ true) && str.equals(this.f17631i.getPassword());
    }

    private boolean me() {
        if (!le(this.f17633o.getText().toString())) {
            new o8.a(this.f17637s, getContext()).c(p.error_admin_password_incorrect_7_4_na32);
            return false;
        }
        String string = this.f17635q.getText().toString();
        if (!(!TextUtils.isEmpty(string))) {
            new o8.a(this.f17637s, getContext()).c(p.device_setting_pwd_empty);
            return false;
        }
        if (ne(string)) {
            new o8.a(this.f17637s, getContext()).c(p.device_setting_old_pwd_and_new_pwd_same);
            return false;
        }
        if (!getResources().getString(p.admin_hint).equalsIgnoreCase(string)) {
            return true;
        }
        new o8.a(this.f17637s, getContext()).c(p.error_password_admin);
        return false;
    }

    private boolean ne(String str) {
        return str.equals(this.f17631i.getPassword());
    }

    public static SmartREChangePasswordFragment pe(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("EXTRA_KEY_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        SmartREChangePasswordFragment smartREChangePasswordFragment = new SmartREChangePasswordFragment();
        smartREChangePasswordFragment.setArguments(bundle);
        return smartREChangePasswordFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        if (me()) {
            H1(true);
            getPresenter().L3(this.f17631i, this.f17635q.getText().toString());
        }
    }

    private void ve() {
        Toolbar toolbar = this.f17632k;
        if (toolbar != null) {
            toolbar.setTitle(p.re_change_admin_password_title);
            this.f17632k.setNavigationIcon(h.icon_back);
            this.f17632k.setNavigationOnClickListener(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xe(String str, EditText editText) {
        int length = str.length();
        if (!(length > 0) || length > cn.f.f2090a.intValue()) {
            new o8.a(this.f17637s, getContext()).d(getString(p.re_change_admin_password_length_error));
            Integer num = cn.f.f2090a;
            if (length > num.intValue()) {
                editText.setText(str.substring(0, num.intValue()));
                editText.setSelection(editText.getText().length());
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.password.b
    public void H1(boolean z11) {
        if (z11) {
            qd(getString(p.toast_processing), I);
        } else {
            Rc(I);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.password.b
    public void Sg() {
        getActivity().onBackPressed();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: fe, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.smartre.password.a i1() {
        return new com.tplink.hellotp.features.devicesettings.smartre.password.c(zd0.a.s(getContext()), i.u().c());
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartre.password.b
    public void h(IOTResponse iOTResponse) {
        if (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) {
            new o8.a(this.f17637s, getActivity()).c(p.error_performing_request);
        } else {
            new o8.a(this.f17637s, getActivity()).d(iOTResponse.getMsg());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = layoutInflater.inflate(j.fragment_smartre_change_password, viewGroup, false);
        je();
        return viewInflate;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f17632k = (Toolbar) view.findViewById(u7.i.toolbar);
        EditText editText = (EditText) view.findViewById(u7.i.change_password_current_password_edit);
        this.f17633o = editText;
        editText.addTextChangedListener(this.f17639w);
        CheckBox checkBox = (CheckBox) view.findViewById(u7.i.change_password_current_password_clear);
        this.f17634p = checkBox;
        checkBox.setOnCheckedChangeListener(this.f17641y);
        EditText editText2 = (EditText) view.findViewById(u7.i.change_password_new_password_edit);
        this.f17635q = editText2;
        editText2.addTextChangedListener(this.f17640x);
        this.f17635q.setOnEditorActionListener(this.A);
        CheckBox checkBox2 = (CheckBox) view.findViewById(u7.i.change_password_new_password_clear);
        this.f17636r = checkBox2;
        checkBox2.setOnCheckedChangeListener(this.f17642z);
        this.f17637s = (TextView) view.findViewById(u7.i.error_message);
        Button button = (Button) view.findViewById(u7.i.button_change_password);
        this.f17638v = button;
        button.setOnClickListener(this.B);
        ve();
    }

    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z11 = !TextUtils.isEmpty(SmartREChangePasswordFragment.this.f17633o.getText());
            boolean z12 = !TextUtils.isEmpty(SmartREChangePasswordFragment.this.f17635q.getText());
            SmartREChangePasswordFragment.this.f17634p.setVisibility(z11 ? 0 : 4);
            SmartREChangePasswordFragment.this.f17638v.setEnabled(z11 && z12);
            SmartREChangePasswordFragment.this.xe(editable.toString(), SmartREChangePasswordFragment.this.f17633o);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    class c implements TextWatcher {
        c() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            boolean z11 = !TextUtils.isEmpty(SmartREChangePasswordFragment.this.f17635q.getText());
            boolean z12 = !TextUtils.isEmpty(SmartREChangePasswordFragment.this.f17633o.getText());
            SmartREChangePasswordFragment.this.f17636r.setVisibility(z11 ? 0 : 4);
            SmartREChangePasswordFragment.this.f17638v.setEnabled(z12 && z11);
            SmartREChangePasswordFragment.this.xe(editable.toString(), SmartREChangePasswordFragment.this.f17635q);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
