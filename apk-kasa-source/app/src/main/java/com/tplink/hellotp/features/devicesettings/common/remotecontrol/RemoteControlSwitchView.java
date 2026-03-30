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
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class RemoteControlSwitchView extends AbstractMvpFrameLayout<com.tplink.hellotp.features.devicesettings.common.remotecontrol.b, com.tplink.hellotp.features.devicesettings.common.remotecontrol.a> implements com.tplink.hellotp.features.devicesettings.common.remotecontrol.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f16908r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f16909s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f16910v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f16911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SilentSwitch f16912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f16913g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CircularProgressView f16914i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private DeviceContext f16915k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f16916o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View.OnClickListener f16917p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CompoundButton.OnCheckedChangeListener f16918q;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (RemoteControlSwitchView.this.f16911e.getVisibility() != 0) {
                AppCompatActivity appCompatActivity = (AppCompatActivity) RemoteControlSwitchView.this.getContext();
                zd0.a aVarS = zd0.a.s(appCompatActivity.getApplicationContext());
                if (RemoteControlSwitchView.this.f16915k == null || mb.a.f(RemoteControlSwitchView.this.f16915k, aVarS.E())) {
                    Toast.makeText(appCompatActivity, "check your environment", 0).show();
                } else {
                    RemoteControlSwitchView.this.A(appCompatActivity.getString(p.alert_remote_control_disabled_title), appCompatActivity.getString(p.remote_disabled_dialog_message));
                }
            }
        }
    }

    class b implements CompoundButton.OnCheckedChangeListener {
        b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
            if (RemoteControlSwitchView.this.f16915k == null || RemoteControlSwitchView.this.getPresenter() == null) {
                return;
            }
            RemoteControlSwitchView.this.B();
            if (z11) {
                RemoteControlSwitchView.this.getPresenter().n7(RemoteControlSwitchView.this.f16915k);
            } else {
                RemoteControlSwitchView.this.getPresenter().L6(RemoteControlSwitchView.this.f16915k);
            }
        }
    }

    public interface c {
        void zc(boolean z11);
    }

    static {
        String simpleName = RemoteControlSwitchView.class.getSimpleName();
        f16908r = simpleName + ".TAG_NEED_ACTIVATE_DIALOG_FRAGMENT";
        f16909s = simpleName + ".TAG_NEED_SIGN_IN_DIALOG_FRAGMENT";
        f16910v = simpleName + ".TAG_INFO_DIALOG_FRAGMENT";
    }

    public RemoteControlSwitchView(Context context) {
        super(context);
        this.f16917p = new a();
        this.f16918q = new b();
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
        infoDialogFragment.show(appCompatActivity.getSupportFragmentManager(), f16910v);
    }

    private void setDeviceContext(DeviceContext deviceContext) {
        this.f16915k = deviceContext;
    }

    private void x(int i11) {
        mb.a.e(i11, (TPActivity) getContext(), this.f16915k, zd0.a.s(getContext()));
    }

    public void B() {
        this.f16913g.setVisibility(4);
        this.f16911e.setVisibility(4);
        this.f16914i.setVisibility(0);
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.b
    public void Wb(boolean z11) {
        this.f16913g.setVisibility(4);
        this.f16914i.setVisibility(4);
        this.f16912f.setChecked(z11, true);
        this.f16911e.setVisibility(0);
        c cVar = this.f16916o;
        if (cVar != null) {
            cVar.zc(z11);
        }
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

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f16911e = findViewById(i.switch_container);
        SilentSwitch silentSwitch = (SilentSwitch) findViewById(i.bind_switch);
        this.f16912f = silentSwitch;
        silentSwitch.setOnCheckedChangeListener(this.f16918q);
        View viewFindViewById = findViewById(i.disable_text);
        this.f16913g = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f16917p);
        this.f16914i = (CircularProgressView) findViewById(i.switch_progress);
        setPresenter(td());
    }

    @Override // com.tplink.hellotp.features.devicesettings.common.remotecontrol.b
    public void p5() {
        this.f16911e.setVisibility(4);
        this.f16914i.setVisibility(4);
        this.f16913g.setVisibility(0);
        c cVar = this.f16916o;
        if (cVar != null) {
            cVar.zc(false);
        }
    }

    public void setRemoteControlListener(c cVar) {
        this.f16916o = cVar;
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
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

    public RemoteControlSwitchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16917p = new a();
        this.f16918q = new b();
    }

    public RemoteControlSwitchView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16917p = new a();
        this.f16918q = new b();
    }
}
