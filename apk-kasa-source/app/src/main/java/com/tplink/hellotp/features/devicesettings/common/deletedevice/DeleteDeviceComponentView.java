package com.tplink.hellotp.features.devicesettings.common.deletedevice;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.tplink.hellotp.features.device.devicedeleter.BoundDeviceRemovePromptActivity;
import com.tplink.hellotp.features.device.devicedeleter.d;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeleteDeviceComponentView extends AbstractMvpLinearLayout<hg.b, hg.a> implements hg.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f16818o = "DeleteDeviceComponentView";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f16819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f16820q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AlertStyleDialogFragment f16821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AlertStyleDialogFragment f16822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f16823g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f16824i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f16825k;

    class a implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f16826a;

        a(DeviceContext deviceContext) {
            this.f16826a = deviceContext;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i11) {
            if (!td0.b.g0(this.f16826a) && mb.a.q(this.f16826a)) {
                BoundDeviceRemovePromptActivity.sh((Activity) DeleteDeviceComponentView.this.getContext(), this.f16826a);
                dialogInterface.dismiss();
            } else {
                DeleteDeviceComponentView.this.x(this.f16826a);
                DeleteDeviceComponentView.this.w(this.f16826a);
                dialogInterface.dismiss();
            }
        }
    }

    public interface b {
        void a();
    }

    static {
        String simpleName = DeleteDeviceComponentView.class.getSimpleName();
        f16819p = simpleName + "_DELETE_DIALOG";
        f16820q = simpleName + "_ERROR_DIALOG";
    }

    public DeleteDeviceComponentView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(DeviceContext deviceContext) {
        if (getPresenter() != null) {
            getPresenter().n6(deviceContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(DeviceContext deviceContext) {
        if (deviceContext != null) {
            ((DeviceContextImpl) deviceContext).mergeFrom((DeviceContextImpl) i.u().c().z(deviceContext.getDeviceId()));
        }
    }

    @Override // hg.b
    public void K8() {
        b bVar = this.f16823g;
        if (bVar != null) {
            bVar.a();
        }
    }

    @Override // hg.b
    public void M0(boolean z11) {
        if (z11) {
            this.f16825k.setVisibility(0);
            this.f16824i.setVisibility(8);
            this.f16824i.setEnabled(false);
        } else {
            this.f16825k.setVisibility(8);
            this.f16824i.setVisibility(0);
            this.f16824i.setEnabled(true);
        }
    }

    @Override // hg.b
    public void l(IOTResponse iOTResponse) {
        if (this.f16822f == null) {
            this.f16822f = AlertStyleDialogFragment.gd(getResources().getString(p.unable_to_connect_to_server_title), getResources().getString(p.error_server_connection_failed), AlertStyleDialogFragment.Tc(getContext()));
        }
        if (this.f16822f.isVisible()) {
            return;
        }
        try {
            this.f16822f.sd((FragmentActivity) getContext(), f16820q);
        } catch (ClassCastException e11) {
            r.b(f16818o, Log.getStackTraceString(e11));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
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
        this.f16824i = (TextView) findViewById(u7.i.delete_button_text);
        this.f16825k = findViewById(u7.i.progress_indicator);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public hg.a i1() {
        i iVarU = i.u();
        return new com.tplink.hellotp.features.devicesettings.common.deletedevice.a(iVarU.c(), (d) iVarU.h().get(d.class));
    }

    public void setDeleteDeviceListener(b bVar) {
        this.f16823g = bVar;
    }

    public void y(AppCompatActivity appCompatActivity, DeviceContext deviceContext) {
        if (this.f16821e == null) {
            String string = getResources().getString(p.alert_confirm_delete_device);
            AlertDialog.Builder builderLc = AlertStyleDialogFragment.Lc(getContext());
            builderLc.setPositiveButton(p.button_delete, new a(deviceContext));
            this.f16821e = AlertStyleDialogFragment.gd(null, string, builderLc);
        }
        if (this.f16821e.isVisible()) {
            return;
        }
        this.f16821e.sd(appCompatActivity, f16819p);
    }

    public DeleteDeviceComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeleteDeviceComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
