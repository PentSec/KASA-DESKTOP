package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.tplink.iot.viewmodel.ipcamera.setting.PasswordSettingViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libtapocameranetwork.bean.DeviceModel;

/* JADX INFO: loaded from: classes5.dex */
public class DeviceResetFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DeviceModel f53348c;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vc(View view) {
        getActivity().finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        PasswordSettingViewModel passwordSettingViewModelEh;
        super.onAttach(context);
        if (!(context instanceof PasswordSettingActivity) || (passwordSettingViewModelEh = ((PasswordSettingActivity) context).eh()) == null) {
            return;
        }
        this.f53348c = passwordSettingViewModelEh.r();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(R.layout.fragment_device_reset, viewGroup, false);
        ((Toolbar) viewInflate.findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.ipcamera.setting.b4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f54095a.Vc(view);
            }
        });
        ((ImageView) viewInflate.findViewById(R.id.image)).setImageResource(vv.c.t(this.f53348c));
        ((TextView) viewInflate.findViewById(R.id.text)).setText(vv.c.A(this.f53348c));
        return viewInflate;
    }
}
