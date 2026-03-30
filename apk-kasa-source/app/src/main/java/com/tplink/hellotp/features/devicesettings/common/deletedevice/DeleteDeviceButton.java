package com.tplink.hellotp.features.devicesettings.common.deletedevice;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteDeviceButton extends AbstractMvpFrameLayout<hg.b, hg.a> implements hg.b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f16809k = "DeleteDeviceButton";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f16810o = DeleteDeviceButton.class.getSimpleName() + "_ERROR_DIALOG";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f16812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f16813g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private AlertStyleDialogFragment f16814i;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeleteDeviceBottomSheet f16815a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16816b;

        a(DeleteDeviceBottomSheet deleteDeviceBottomSheet, DeviceContext deviceContext) {
            this.f16815a = deleteDeviceBottomSheet;
            this.f16816b = deviceContext;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f16815a.dismiss();
            DeleteDeviceButton.this.p(this.f16816b);
            DeleteDeviceButton.this.M0(true);
        }
    }

    public interface b {
        void a();

        void b(boolean z11);
    }

    public DeleteDeviceButton(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(DeviceContext deviceContext) {
        if (getPresenter() != null) {
            getPresenter().n6(deviceContext);
        }
    }

    @Override // hg.b
    public void K8() {
        b bVar = this.f16813g;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // hg.b
    public void M0(boolean z11) {
        this.f16811e.setVisibility(z11 ? 4 : 0);
        this.f16812f.setVisibility(z11 ? 0 : 4);
        setClickable(!z11);
        b bVar = this.f16813g;
        if (bVar != null) {
            bVar.b(z11);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public hg.a i1() {
        i iVarU = i.u();
        return new com.tplink.hellotp.features.devicesettings.common.deletedevice.a(iVarU.c(), (d) iVarU.h().get(d.class));
    }

    @Override // hg.b
    public void l(IOTResponse iOTResponse) {
        if (this.f16814i == null) {
            this.f16814i = AlertStyleDialogFragment.gd(getResources().getString(p.unable_to_connect_to_server_title), getResources().getString(p.error_server_connection_failed), AlertStyleDialogFragment.Tc(getContext()));
        }
        if (this.f16814i.isVisible()) {
            return;
        }
        try {
            this.f16814i.sd((FragmentActivity) getContext(), f16810o);
        } catch (ClassCastException e11) {
            r.b(f16809k, Log.getStackTraceString(e11));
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
        this.f16811e = (TextView) findViewById(u7.i.delete_button_text);
        this.f16812f = findViewById(u7.i.progress_indicator);
    }

    public void setDeleteDeviceListener(b bVar) {
        this.f16813g = bVar;
    }

    public void w(DeviceContext deviceContext, AppCompatActivity appCompatActivity) {
        if (mb.a.q(deviceContext)) {
            BoundDeviceRemovePromptActivity.sh(appCompatActivity, deviceContext);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString(DeleteDeviceBottomSheet.f16807d, getResources().getString(p.alert_prompt_delete_device, DeviceType.getDeviceTypeFrom(deviceContext).getDisplayString(getContext())));
        DeleteDeviceBottomSheet deleteDeviceBottomSheetJc = DeleteDeviceBottomSheet.Jc(bundle);
        deleteDeviceBottomSheetJc.Lc(new a(deleteDeviceBottomSheetJc, deviceContext));
        deleteDeviceBottomSheetJc.show(appCompatActivity.getSupportFragmentManager(), DeleteDeviceBottomSheet.f16805b);
    }

    public DeleteDeviceButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeleteDeviceButton(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
