package com.tplink.hellotp.features.devicesettings.common.remotecontrol;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.github.rahatarmanahmed.cpv.CircularProgressView;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InfoDialogFragment;
import com.tplink.hellotp.ui.SilentSwitch;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteControlComponentView extends AbstractMvpLinearLayout<com.tplink.hellotp.features.devicesettings.common.remotecontrol.b, com.tplink.hellotp.features.devicesettings.common.remotecontrol.a> implements com.tplink.hellotp.features.devicesettings.common.remotecontrol.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f16898q = RemoteControlComponentView.class.getSimpleName() + ".TAG_INFO_DIALOG_FRAGMENT";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f16899e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SilentSwitch f16900f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f16901g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CircularProgressView f16902i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f16903k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f16904o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16905p;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RemoteControlComponentView.this.f16899e.getVisibility() != 0) {
                AppCompatActivity appCompatActivity = (AppCompatActivity) RemoteControlComponentView.this.getContext();
                zd0.a aVarS = zd0.a.s(appCompatActivity.getApplicationContext());
                appCompatActivity.getSupportFragmentManager();
                if (RemoteControlComponentView.this.f16903k == null || mb.a.f(RemoteControlComponentView.this.f16903k, aVarS.E())) {
                    Toast.makeText(appCompatActivity, "check your environment", 0).show();
                } else {
                    RemoteControlComponentView.this.A(appCompatActivity.getString(p.alert_remote_control_disabled_title), appCompatActivity.getString(p.remote_disabled_dialog_message));
                }
            }
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (RemoteControlComponentView.this.f16903k == null || RemoteControlComponentView.this.getPresenter() == null) {
                return;
            }
            RemoteControlComponentView.this.B();
            if (z11) {
                RemoteControlComponentView.this.getPresenter().n7(RemoteControlComponentView.this.f16903k);
            } else {
                RemoteControlComponentView.this.getPresenter().L6(RemoteControlComponentView.this.f16903k);
            }
        }
    }

    public interface c {
    }

    public RemoteControlComponentView(Context context) {
        super(context);
        this.f16904o = new a();
        this.f16905p = new b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A(String str, String str2) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) getContext();
        InfoDialogFragment infoDialogFragment = new InfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("InfoDialogFragment.ARGS_TITLE", str);
        bundle.putString("InfoDialogFragment.ARGS_MESSAGE", str2);
        infoDialogFragment.setArguments(bundle);
        infoDialogFragment.setCancelable(false);
        infoDialogFragment.show(appCompatActivity.getSupportFragmentManager(), f16898q);
    }

    private void setDeviceContext(DeviceContext deviceContext) {
        this.f16903k = deviceContext;
    }

    private void x(int i11) {
        mb.a.e(i11, (TPActivity) getContext(), this.f16903k, zd0.a.s(getContext()));
    }

    public void B() {
        this.f16901g.setVisibility(4);
        this.f16899e.setVisibility(4);
        this.f16902i.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.b
    public void Wb(boolean z11) {
        this.f16901g.setVisibility(4);
        this.f16902i.setVisibility(4);
        this.f16900f.setChecked(z11, true);
        this.f16899e.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.b
    public void h(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            Toast.makeText(getContext(), p.request_failed_dialog_message, 0).show();
            return;
        }
        Integer errorCode = iOTResponse.getErrorCode();
        if (errorCode == null) {
            x(-21);
        } else if (mb.a.i(errorCode)) {
            x(errorCode.intValue());
        } else {
            Toast.makeText(getContext(), getResources().getString(p.text_failed_placeholder, iOTResponse.getMsg()), 0).show();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        B();
        y(this.f16903k);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f16899e = findViewById(i.switch_container);
        SilentSwitch silentSwitch = (SilentSwitch) findViewById(i.bind_switch);
        this.f16900f = silentSwitch;
        silentSwitch.setOnCheckedChangeListener(this.f16905p);
        View viewFindViewById = findViewById(i.disable_text);
        this.f16901g = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f16904o);
        this.f16902i = (CircularProgressView) findViewById(i.switch_progress);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.b
    public void p5() {
        this.f16899e.setVisibility(4);
        this.f16902i.setVisibility(4);
        this.f16901g.setVisibility(0);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.devicesettings.common.remotecontrol.a i1() {
        return new com.tplink.hellotp.features.devicesettings.common.remotecontrol.c(zd0.a.s(getContext()), x7.i.u().c());
    }

    public void y(DeviceContext deviceContext) {
        setDeviceContext(deviceContext);
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        getPresenter().c4(deviceContext);
    }

    public RemoteControlComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16904o = new a();
        this.f16905p = new b();
    }

    public RemoteControlComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16904o = new a();
        this.f16905p = new b();
    }

    public void setRemoteControlListener(c cVar) {
    }
}
