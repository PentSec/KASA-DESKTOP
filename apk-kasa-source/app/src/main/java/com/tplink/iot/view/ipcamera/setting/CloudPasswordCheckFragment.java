package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.databinding.FragmentCloudPasswordCheckBinding;
import com.tplink.iot.view.ipcamera.widget.topsnackbar.TSnackbar;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;

/* JADX INFO: loaded from: classes5.dex */
public class CloudPasswordCheckFragment extends BaseFragment implements View.OnClickListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private FragmentCloudPasswordCheckBinding f53309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private PasswordSettingViewModel f53310d;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wc(View view) {
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yc() {
        ((PasswordSettingActivity) getActivity()).fh(3);
    }

    private void Zc() {
        com.tplink.iot.Utils.w0.h(getContext(), this.f53309c.f32409a, R.string.forget_password_tips1, getString(R.string.forget_password_tips2), new w0.i() { // from class: com.tplink.iot.view.ipcamera.setting.y2
            @Override // com.tplink.iot.Utils.w0.i
            public final void d() {
                this.f54824a.Yc();
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.f53310d = ((PasswordSettingActivity) context).eh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == R.id.cancel) {
            this.f53310d.f60258e.set(null);
            return;
        }
        if (id2 != R.id.save) {
            return;
        }
        if (!this.f53310d.q(this.f53309c.f32410b.getText().toString())) {
            TSnackbar.B(this, R.string.device_pwd_incorrect, -1).K(getResources().getColor(R.color.common_iot_red)).O();
        } else {
            this.f53309c.f32410b.setError(null);
            ((PasswordSettingActivity) getActivity()).fh(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        FragmentCloudPasswordCheckBinding fragmentCloudPasswordCheckBinding = (FragmentCloudPasswordCheckBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_cloud_password_check, viewGroup, false);
        this.f53309c = fragmentCloudPasswordCheckBinding;
        fragmentCloudPasswordCheckBinding.e(this.f53310d);
        this.f53309c.d(this);
        this.f53309c.f32412d.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54806a.Wc(view);
            }
        });
        Zc();
        return this.f53309c.getRoot();
    }
}
