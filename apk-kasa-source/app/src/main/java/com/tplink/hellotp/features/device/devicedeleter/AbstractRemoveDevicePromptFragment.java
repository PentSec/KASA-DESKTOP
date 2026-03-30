package com.tplink.hellotp.features.device.devicedeleter;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.features.onboarding.template.ButtonWithProgress;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractRemoveDevicePromptFragment extends TPFragment implements View.OnClickListener, d.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected static final String f14840p = "AbstractRemoveDevicePromptFragment";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected static final String f14841q = AbstractRemoveDevicePromptFragment.class.getSimpleName() + "_TAG_ERROR_DIALOG";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected DeviceContext f14842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected d f14843g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected AlertStyleDialogFragment f14844i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected ButtonWithProgress f14845k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f14846o = false;

    private void td() {
        if (getArguments() != null) {
            String string = getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (!TextUtils.isEmpty(string)) {
                this.f14842f = this.f21517a.c().z(string);
            }
        }
        if (this.f14842f == null) {
            this.f14842f = new DeviceContextImpl();
        }
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
    public void jc(IOTResponse iOTResponse, Object obj) {
        this.f14845k.c(false);
        if (this.f21519c) {
            if (this.f14844i == null) {
                this.f14844i = AlertStyleDialogFragment.gd(getString(p.unable_to_connect_to_server_title), getString(p.error_server_connection_failed), AlertStyleDialogFragment.Tc(getContext()));
            }
            if (this.f14844i.isVisible()) {
                return;
            }
            this.f14844i.sd(getActivity(), f14841q);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == i.button_delete_device) {
            if (this.f14842f == null) {
                r.b(f14840p, "Device Context is null");
            } else if (this.f14846o) {
                i00.b.a().c(this.f14842f.getDeviceId());
            } else {
                this.f14845k.c(true);
                this.f14843g.a(this.f14842f).a(this.f14842f, this);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f14843g = (d) this.f21517a.h().get(d.class);
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(ud(), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        td();
        ButtonWithProgress buttonWithProgress = (ButtonWithProgress) view.findViewById(i.button_delete_device);
        this.f14845k = buttonWithProgress;
        buttonWithProgress.setOnClickListener(this);
    }

    protected abstract int ud();

    @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
    public void v1() {
        this.f14845k.c(false);
        if (getActivity() != null) {
            w00.a.i(getActivity());
        }
    }

    public void yd(boolean z11) {
        this.f14846o = z11;
    }

    @Override // com.tplink.hellotp.features.device.devicedeleter.d.a
    public void N9() {
    }
}
