package com.tplink.libbaseui.base.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: TPLoadingMessageDialog.java */
/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f65238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Dialog f65239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f65240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f65241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f65242e = null;

    /* JADX INFO: compiled from: TPLoadingMessageDialog.java */
    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (r.this.f65242e != null) {
                r.this.f65242e.onDismiss();
            }
        }
    }

    /* JADX INFO: compiled from: TPLoadingMessageDialog.java */
    public interface b {
        void onDismiss();
    }

    public r(Activity activity, String str) {
        this.f65238a = activity;
        Dialog dialog = new Dialog(activity, rz.j.TPLoadingDialog);
        this.f65239b = dialog;
        dialog.setContentView(rz.g.tp_loading_dialog_message);
        this.f65239b.setCancelable(false);
        this.f65240c = (RelativeLayout) this.f65239b.findViewById(rz.f.rl_dialog);
        TextView textView = (TextView) this.f65239b.findViewById(rz.f.message);
        this.f65241d = textView;
        textView.setText(str);
        this.f65239b.setOnDismissListener(new a());
    }

    public void b() {
        Activity activity;
        Dialog dialog = this.f65239b;
        if (dialog == null || !dialog.isShowing() || (activity = this.f65238a) == null || activity.isDestroyed() || this.f65238a.isFinishing()) {
            return;
        }
        this.f65239b.dismiss();
    }

    public void c(b bVar) {
        this.f65242e = bVar;
    }

    public void d() {
        Dialog dialog = this.f65239b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65239b.show();
    }
}
