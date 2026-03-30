package com.tplink.hellotp.features.device.authentication.smartre;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.library.baseAdapters.BR;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment;
import com.tplink.hellotp.util.a0;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.j;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREAuthenticationDialogFragment extends AbstractMvpDialogFragment<com.tplink.hellotp.features.device.authentication.smartre.b, com.tplink.hellotp.features.device.authentication.smartre.a> implements com.tplink.hellotp.features.device.authentication.smartre.b {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f12576s = "SmartREAuthenticationDialogFragment";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f12577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f12578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f12579e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f12580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private EditText f12581g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckBox f12582i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f12583k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f12584o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f12585p = new a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private View.OnClickListener f12586q = new b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f12587r = new c();

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SmartREAuthenticationDialogFragment.this.f12584o != null) {
                SmartREAuthenticationDialogFragment.this.f12584o.a();
            }
            SmartREAuthenticationDialogFragment.this.dismiss();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREAuthenticationDialogFragment.this.jd();
            SmartREAuthenticationDialogFragment.this.ud(true);
            Editable text = SmartREAuthenticationDialogFragment.this.f12581g.getText();
            SmartREAuthenticationDialogFragment.this.getPresenter().c1(SmartREAuthenticationDialogFragment.this.f12583k, text != null ? text.toString() : "");
        }
    }

    class c implements CompoundButton.OnCheckedChangeListener {
        c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            SmartREAuthenticationDialogFragment.this.td(z11);
        }
    }

    public interface d {
        void a();

        void b(String str);
    }

    private void gd() {
        DeviceContext deviceContext = getArguments() != null ? (DeviceContext) Utils.C(getArguments().getString("EXTRA_KEY_DEVICE_CONTEXT"), DeviceContextImpl.class) : null;
        if (this.f12583k == null) {
            this.f12583k = deviceContext;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jd() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.f12581g.getWindowToken(), 2);
    }

    public static SmartREAuthenticationDialogFragment kd(DeviceContext deviceContext) {
        Bundle bundle = new Bundle();
        bundle.putString("EXTRA_KEY_DEVICE_CONTEXT", Utils.A0(deviceContext));
        SmartREAuthenticationDialogFragment smartREAuthenticationDialogFragment = new SmartREAuthenticationDialogFragment();
        smartREAuthenticationDialogFragment.setArguments(bundle);
        return smartREAuthenticationDialogFragment;
    }

    private void rd() {
        getDialog().getWindow().setLayout(-1, (int) a0.a(338.0f, getContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void td(boolean z11) {
        if (z11) {
            this.f12581g.setInputType(BR.moveListener);
        } else {
            this.f12581g.setInputType(BR.location);
        }
        EditText editText = this.f12581g;
        editText.setSelection(editText.getText().length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ud(boolean z11) {
        if (z11) {
            this.f12578d.setVisibility(0);
            this.f12577c.setVisibility(4);
            this.f12580f.setVisibility(4);
        } else {
            this.f12578d.setVisibility(4);
            this.f12577c.setVisibility(0);
            this.f12580f.setVisibility(0);
        }
    }

    @Override // com.tplink.hellotp.features.device.authentication.smartre.b
    public void T5(String str) {
        d dVar = this.f12584o;
        if (dVar != null) {
            dVar.b(str);
        }
        dismiss();
    }

    @Override // com.tplink.hellotp.features.device.authentication.smartre.b
    public void Z6(boolean z11) {
        ud(false);
        if (z11) {
            Toast.makeText(getContext(), p.error_admin_password_incorrect_7_4_na32, 0).show();
        } else {
            Toast.makeText(getContext(), p.unable_to_connect_to_server_title, 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, q4.e
    /* JADX INFO: renamed from: cd, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.device.authentication.smartre.a i1() {
        return new com.tplink.hellotp.features.device.authentication.smartre.c(zd0.a.s(getContext()), i.u().c());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        super.onCancel(dialogInterface);
        d dVar = this.f12584o;
        if (dVar != null) {
            dVar.a();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.getWindow().requestFeature(1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        gd();
        return layoutInflater.inflate(j.dialog_smartre_device_authentication, viewGroup);
    }

    @Override // com.tplink.hellotp.features.device.authentication.smartre.b
    public void onFinish() {
        ud(false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.Fragment
    public void onResume() {
        rd();
        super.onResume();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f12577c = view.findViewById(u7.i.mainView);
        this.f12578d = view.findViewById(u7.i.progressView);
        this.f12581g = (EditText) view.findViewById(u7.i.password_edit);
        this.f12582i = (CheckBox) view.findViewById(u7.i.password_show_view);
        this.f12579e = view.findViewById(u7.i.action_button);
        View viewFindViewById = view.findViewById(u7.i.close);
        this.f12580f = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f12585p);
        this.f12579e.setOnClickListener(this.f12586q);
        this.f12582i.setOnCheckedChangeListener(this.f12587r);
        td(this.f12582i.isChecked());
    }

    public void pd(d dVar) {
        this.f12584o = dVar;
    }

    public void qd(DeviceContext deviceContext) {
        this.f12583k = deviceContext;
    }

    public void sd(AppCompatActivity appCompatActivity) {
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        try {
            if (isAdded() || isVisible()) {
                return;
            }
            show(supportFragmentManager, f12576s);
        } catch (IllegalStateException e11) {
            r.g(f12576s, Log.getStackTraceString(e11));
        }
    }
}
