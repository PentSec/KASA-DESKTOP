package com.tplink.libbaseui.base.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;

/* JADX INFO: compiled from: TPLoadingDialog.java */
/* JADX INFO: loaded from: classes6.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f65206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Dialog f65207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f65208c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TPCircleProgressBar f65209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f65210e;

    /* JADX INFO: compiled from: TPLoadingDialog.java */
    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (p.this.f65209d != null) {
                p.this.f65209d.i();
                p.this.f65209d = null;
            }
        }
    }

    public p(Activity activity) {
        this(activity, rz.e.shape_circle, rz.d.white);
    }

    public void c() {
        Activity activity;
        Dialog dialog = this.f65207b;
        if (dialog == null || !dialog.isShowing() || (activity = this.f65206a) == null || activity.isDestroyed() || this.f65206a.isFinishing()) {
            return;
        }
        this.f65207b.dismiss();
    }

    public Activity d() {
        return this.f65206a;
    }

    public boolean e() {
        Dialog dialog = this.f65207b;
        return dialog != null && dialog.isShowing();
    }

    public void f(boolean z11) {
        Dialog dialog = this.f65207b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65207b.setCancelable(z11);
    }

    public void g(String str) {
        if (this.f65210e == null) {
            return;
        }
        if (str != null && !str.isEmpty()) {
            this.f65210e.setText(str);
            this.f65210e.setVisibility(0);
        } else if (com.tplink.libbaseui.base.core.m.i()) {
            this.f65210e.setVisibility(8);
        } else {
            this.f65210e.setVisibility(0);
        }
    }

    public void h() {
        Dialog dialog = this.f65207b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65207b.show();
    }

    public p(Activity activity, int i11, int i12) {
        this.f65206a = activity;
        if (!com.tplink.libbaseui.base.core.m.i()) {
            Dialog dialog = new Dialog(activity, rz.j.TPLoadingDialogNVI);
            this.f65207b = dialog;
            dialog.setContentView(rz.g.tp_loading_dialog_nvi);
            this.f65207b.setCancelable(false);
            TextView textView = (TextView) this.f65207b.findViewById(rz.f.message);
            this.f65210e = textView;
            if (textView != null) {
                textView.setVisibility(0);
                this.f65210e.setText(d().getString(rz.i.tip_device_loading));
                return;
            }
            return;
        }
        Dialog dialog2 = new Dialog(activity, rz.j.TPLoadingDialog);
        this.f65207b = dialog2;
        dialog2.setContentView(rz.g.tp_loading_dialog);
        this.f65207b.setCancelable(false);
        this.f65207b.getWindow().setDimAmount(0.0f);
        RelativeLayout relativeLayout = (RelativeLayout) this.f65207b.findViewById(rz.f.rl_dialog);
        this.f65208c = relativeLayout;
        if (relativeLayout != null) {
            relativeLayout.setBackgroundResource(i11);
        }
        TPCircleProgressBar tPCircleProgressBar = (TPCircleProgressBar) this.f65207b.findViewById(rz.f.progress);
        this.f65209d = tPCircleProgressBar;
        if (tPCircleProgressBar != null) {
            tPCircleProgressBar.setProgressBarColor(ContextCompat.getColor(activity, i12));
            this.f65209d.h();
        }
        TextView textView2 = (TextView) this.f65207b.findViewById(rz.f.message);
        this.f65210e = textView2;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
        this.f65207b.setOnDismissListener(new a());
    }
}
