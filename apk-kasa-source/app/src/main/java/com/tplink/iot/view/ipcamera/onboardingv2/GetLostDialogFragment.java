package com.tplink.iot.view.ipcamera.onboardingv2;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.DialogFragment;
import com.tplink.iot.databinding.FragmentDialogGetLostBinding;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class GetLostDialogFragment extends DialogFragment implements vv.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FragmentDialogGetLostBinding f52009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f52010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f52011d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Dialog f52012e;

    class a implements DialogInterface.OnKeyListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
            return i11 == 4;
        }
    }

    private void Pc() {
        if (getDialog() != null) {
            getDialog().setOnKeyListener(new a());
        }
    }

    void Jc() {
        dismiss();
        startActivity(new Intent("android.settings.WIFI_SETTINGS"));
    }

    protected void Lc() {
        if (getArguments() != null) {
            this.f52008a = getArguments().getString("soft_ap_wifi_SSID");
        } else {
            this.f52008a = "";
        }
    }

    protected void initView() {
        Dialog dialog = getDialog();
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.fragment_dialog_get_lost);
        this.f52009b.f32658e.setText(this.f52008a);
    }

    @Override // vv.f, android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != R.id.onBoarding_get_lost_goto_wifi_settings_tv) {
            if (id2 != R.id.onBoarding_get_lost_try_agin_tv) {
                return;
            }
            dismiss();
            this.f52010c.onClick(view);
            return;
        }
        View.OnClickListener onClickListener = this.f52011d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        Jc();
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Dialog dialog = getDialog();
        this.f52012e = dialog;
        if (dialog != null) {
            if (dialog.getWindow() != null) {
                this.f52012e.getWindow().requestFeature(1);
            }
            this.f52012e.setCanceledOnTouchOutside(false);
            this.f52012e.setCancelable(false);
        }
        FragmentDialogGetLostBinding fragmentDialogGetLostBinding = (FragmentDialogGetLostBinding) DataBindingUtil.inflate(layoutInflater, R.layout.fragment_dialog_get_lost, viewGroup, false);
        this.f52009b = fragmentDialogGetLostBinding;
        fragmentDialogGetLostBinding.d(this);
        Pc();
        return this.f52009b.getRoot();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Lc();
        initView();
    }
}
