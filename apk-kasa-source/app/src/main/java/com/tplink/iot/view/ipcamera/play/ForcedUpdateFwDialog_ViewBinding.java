package com.tplink.iot.view.ipcamera.play;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ForcedUpdateFwDialog_ViewBinding implements Unbinder {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ForcedUpdateFwDialog f52212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f52213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f52214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View f52215e;

    class a extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ForcedUpdateFwDialog f52216c;

        a(ForcedUpdateFwDialog forcedUpdateFwDialog) {
            this.f52216c = forcedUpdateFwDialog;
        }

        @Override // b.b
        public void b(View view) {
            this.f52216c.doUpdateLater();
        }
    }

    class b extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ForcedUpdateFwDialog f52218c;

        b(ForcedUpdateFwDialog forcedUpdateFwDialog) {
            this.f52218c = forcedUpdateFwDialog;
        }

        @Override // b.b
        public void b(View view) {
            this.f52218c.detailClick();
        }
    }

    class c extends b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ForcedUpdateFwDialog f52220c;

        c(ForcedUpdateFwDialog forcedUpdateFwDialog) {
            this.f52220c = forcedUpdateFwDialog;
        }

        @Override // b.b
        public void b(View view) {
            this.f52220c.doUpdate();
        }
    }

    @UiThread
    public ForcedUpdateFwDialog_ViewBinding(ForcedUpdateFwDialog forcedUpdateFwDialog, View view) {
        this.f52212b = forcedUpdateFwDialog;
        View viewC = b.c.c(view, R.id.update_fw_later, "field 'laterTv' and method 'doUpdateLater'");
        forcedUpdateFwDialog.laterTv = (TextView) b.c.b(viewC, R.id.update_fw_later, "field 'laterTv'", TextView.class);
        this.f52213c = viewC;
        viewC.setOnClickListener(new a(forcedUpdateFwDialog));
        forcedUpdateFwDialog.deviceName = (TextView) b.c.d(view, R.id.device_name_tv, "field 'deviceName'", TextView.class);
        forcedUpdateFwDialog.fwInfoTv = (TextView) b.c.d(view, R.id.device_fw_info_tv1, "field 'fwInfoTv'", TextView.class);
        View viewC2 = b.c.c(view, R.id.detail_url, "field 'detail' and method 'detailClick'");
        forcedUpdateFwDialog.detail = (TextView) b.c.b(viewC2, R.id.detail_url, "field 'detail'", TextView.class);
        this.f52214d = viewC2;
        viewC2.setOnClickListener(new b(forcedUpdateFwDialog));
        View viewC3 = b.c.c(view, R.id.update_fw_update, "method 'doUpdate'");
        this.f52215e = viewC3;
        viewC3.setOnClickListener(new c(forcedUpdateFwDialog));
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void j() {
        ForcedUpdateFwDialog forcedUpdateFwDialog = this.f52212b;
        if (forcedUpdateFwDialog == null) {
            throw new IllegalStateException("Bindings already cleared.");
        }
        this.f52212b = null;
        forcedUpdateFwDialog.laterTv = null;
        forcedUpdateFwDialog.deviceName = null;
        forcedUpdateFwDialog.fwInfoTv = null;
        forcedUpdateFwDialog.detail = null;
        this.f52213c.setOnClickListener(null);
        this.f52213c = null;
        this.f52214d.setOnClickListener(null);
        this.f52214d = null;
        this.f52215e.setOnClickListener(null);
        this.f52215e = null;
    }
}
