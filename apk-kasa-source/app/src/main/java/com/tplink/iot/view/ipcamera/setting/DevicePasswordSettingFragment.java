package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.FragmentDevicePasswordSettingBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;

/* JADX INFO: loaded from: classes5.dex */
public class DevicePasswordSettingFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentDevicePasswordSettingBinding f53346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PasswordSettingViewModel f53347d;

    private void Zc(EditText editText) {
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.requestFocus();
        ((InputMethodManager) editText.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(Boolean bool) throws Exception {
        this.f53347d.f60254a.set(false);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gd(Throwable th2) throws Exception {
        this.f53347d.f60254a.set(false);
        TSnackbar.B(this, R.string.general_failed, -1).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jd(View view) {
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kd() {
        this.f53346c.f32587f.setText(this.f53347d.f60255b.get());
        this.f53346c.f32583b.setText(this.f53347d.s());
        Zc(this.f53346c.f32583b);
        this.f53346c.f32583b.setSelection(this.f53347d.s().length() - 1);
        this.f53346c.f32583b.selectAll();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f53347d = ((PasswordSettingActivity) context).eh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.cancel) {
            this.f53347d.f60258e.set(null);
            return;
        }
        if (id2 != R.id.save) {
            return;
        }
        qb0.a.f("PasswordSettingFragment", "username:" + this.f53346c.f32587f.getText().toString());
        qb0.a.f("PasswordSettingFragment", "password:" + this.f53346c.f32583b.getText().toString());
        String strP = this.f53347d.p(this.f53346c.f32587f.getText().toString());
        String strP2 = this.f53347d.p(this.f53346c.f32583b.getText().toString());
        if (strP == null && strP2 == null) {
            this.f53346c.f32587f.setError(null);
            this.f53346c.f32583b.setError(null);
            this.f53347d.f60254a.set(true);
            pd(this.f53346c.f32587f.getText().toString(), this.f53346c.f32583b.getText().toString());
            return;
        }
        if (strP != null) {
            this.f53346c.f32587f.setError(strP);
            return;
        }
        this.f53346c.f32587f.setError(null);
        if (strP2 != null) {
            this.f53346c.f32583b.setError(strP2);
        } else {
            this.f53346c.f32583b.setError(null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentDevicePasswordSettingBinding fragmentDevicePasswordSettingBinding = (FragmentDevicePasswordSettingBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_device_password_setting, viewGroup, false);
        this.f53346c = fragmentDevicePasswordSettingBinding;
        fragmentDevicePasswordSettingBinding.e(this.f53347d);
        this.f53346c.d(this);
        this.f53346c.f32586e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.z3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54838a.jd(view);
            }
        });
        PasswordSettingViewModel passwordSettingViewModel = this.f53347d;
        if (passwordSettingViewModel != null && passwordSettingViewModel.s() != null) {
            this.f53346c.f32583b.post(new Runnable() { // from class: com.tplink.iot.view.ipcamera.setting.a4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f53801a.kd();
                }
            });
        }
        return this.f53346c.getRoot();
    }

    public void pd(String str, String str2) {
        this.f53347d.o(str, str2).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.x3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54807a.cd((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.y3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54825a.gd((Throwable) obj);
            }
        });
    }
}
