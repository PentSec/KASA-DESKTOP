package com.tplink.libbaseui.base.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tplink.libtpcontrols.TPLoadingFailView;

/* JADX INFO: compiled from: TPLoadingFailDialog.java */
/* JADX INFO: loaded from: classes6.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f65230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Dialog f65231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f65232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f65233d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ImageView f65234e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TPLoadingFailView f65235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f65236g = null;

    /* JADX INFO: compiled from: TPLoadingFailDialog.java */
    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (q.this.f65236g != null) {
                q.this.f65236g.onDismiss();
            }
        }
    }

    /* JADX INFO: compiled from: TPLoadingFailDialog.java */
    public interface b {
        void onDismiss();
    }

    public q(Activity activity, String str) {
        this.f65230a = activity;
        this.f65231b = new Dialog(activity, rz.j.TPLoadingDialog);
        if (str == null || str.isEmpty() || str.length() <= 14) {
            this.f65231b.setContentView(rz.g.tp_loading_dialog_fail);
        } else {
            this.f65231b.setContentView(rz.g.tp_loading_dialog_fail_240);
        }
        this.f65231b.setCancelable(false);
        this.f65232c = (RelativeLayout) this.f65231b.findViewById(rz.f.rl_dialog);
        this.f65234e = (ImageView) this.f65231b.findViewById(rz.f.img_tips);
        this.f65235f = (TPLoadingFailView) this.f65231b.findViewById(rz.f.img_error);
        TextView textView = (TextView) this.f65231b.findViewById(rz.f.message);
        this.f65233d = textView;
        textView.setVisibility(8);
        this.f65231b.setOnDismissListener(new a());
    }

    public void b() {
        Activity activity;
        Dialog dialog = this.f65231b;
        if (dialog == null || !dialog.isShowing() || (activity = this.f65230a) == null || activity.isDestroyed() || this.f65230a.isFinishing()) {
            return;
        }
        this.f65231b.dismiss();
    }

    public void c(boolean z11) {
        Dialog dialog = this.f65231b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65231b.setCancelable(z11);
    }

    public void d(int i11) {
        if (i11 > 0) {
            this.f65235f.setVisibility(8);
            this.f65234e.setImageResource(i11);
        }
    }

    public void e(String str) {
        if (str == null || str.isEmpty()) {
            this.f65233d.setVisibility(8);
        } else {
            this.f65233d.setText(str);
            this.f65233d.setVisibility(0);
        }
    }

    public void f(b bVar) {
        this.f65236g = bVar;
    }

    public void g() {
        Dialog dialog = this.f65231b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65231b.show();
    }
}
