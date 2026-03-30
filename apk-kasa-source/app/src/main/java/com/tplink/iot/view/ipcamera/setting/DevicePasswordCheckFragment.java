package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.databinding.FragmentDevicePasswordCheckBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtapocameranetwork.net.CameraException;

/* JADX INFO: loaded from: classes5.dex */
public class DevicePasswordCheckFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentDevicePasswordCheckBinding f53344c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PasswordSettingViewModel f53345d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc(View view) {
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zc(Boolean bool) throws Exception {
        this.f53345d.f60254a.set(false);
        ((PasswordSettingActivity) getActivity()).fh(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cd(Throwable th2) throws Exception {
        this.f53345d.f60254a.set(false);
        if (((CameraException) th2).getErrorCode() == -50925) {
            TSnackbar.B(this, R.string.device_pwd_incorrect, -1).K(getResources().getColor(R.color.common_iot_red)).O();
        } else {
            TSnackbar.B(this, R.string.general_failed, -1).O();
        }
    }

    public void gd(String str, String str2) {
        this.f53345d.f60254a.set(true);
        this.f53345d.v(str, str2).N0(new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.v3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54762a.Zc((Boolean) obj);
            }
        }, new df0.g() { // from class: com.tplink.iot.view.ipcamera.setting.w3
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f54791a.cd((Throwable) obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f53345d = ((PasswordSettingActivity) context).eh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.cancel) {
            this.f53345d.f60258e.set(null);
            return;
        }
        if (id2 == R.id.forget_password) {
            ((PasswordSettingActivity) getActivity()).fh(2);
            return;
        }
        if (id2 != R.id.save) {
            return;
        }
        String strP = this.f53345d.p(this.f53344c.f32571c.getText().toString());
        if (strP != null) {
            this.f53344c.f32571c.setError(strP);
        } else {
            this.f53344c.f32571c.setError(null);
            gd(this.f53344c.f32574f.getText().toString(), this.f53344c.f32571c.getText().toString());
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentDevicePasswordCheckBinding fragmentDevicePasswordCheckBinding = (FragmentDevicePasswordCheckBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_device_password_check, viewGroup, false);
        this.f53344c = fragmentDevicePasswordCheckBinding;
        fragmentDevicePasswordCheckBinding.e(this.f53345d);
        this.f53344c.d(this);
        this.f53344c.f32573e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.u3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54747a.Yc(view);
            }
        });
        return this.f53344c.getRoot();
    }
}
