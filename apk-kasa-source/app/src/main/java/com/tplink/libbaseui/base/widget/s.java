package com.tplink.libbaseui.base.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: TPLoadingSuccessDialog.java */
/* JADX INFO: loaded from: classes6.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Activity f65249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Dialog f65250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RelativeLayout f65251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f65252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private b f65253e = null;

    /* JADX INFO: compiled from: TPLoadingSuccessDialog.java */
    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (s.this.f65253e != null) {
                s.this.f65253e.onDismiss();
            }
        }
    }

    /* JADX INFO: compiled from: TPLoadingSuccessDialog.java */
    public interface b {
        void onDismiss();
    }

    public s(Activity activity, String str) {
        this.f65249a = activity;
        this.f65250b = new Dialog(activity, rz.j.TPLoadingDialog);
        if (str == null || str.isEmpty() || str.length() <= 14) {
            this.f65250b.setContentView(rz.g.tp_loading_dialog_success);
        } else {
            this.f65250b.setContentView(rz.g.tp_loading_dialog_success_240);
        }
        this.f65250b.setCancelable(false);
        this.f65251c = (RelativeLayout) this.f65250b.findViewById(rz.f.rl_dialog);
        TextView textView = (TextView) this.f65250b.findViewById(rz.f.message);
        this.f65252d = textView;
        textView.setVisibility(8);
        this.f65250b.setOnDismissListener(new a());
    }

    public void b() {
        Activity activity;
        Dialog dialog = this.f65250b;
        if (dialog == null || !dialog.isShowing() || (activity = this.f65249a) == null || activity.isDestroyed() || this.f65249a.isFinishing()) {
            return;
        }
        this.f65250b.dismiss();
    }

    public void c(boolean z11) {
        Dialog dialog = this.f65250b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65250b.setCancelable(z11);
    }

    public void d(String str) {
        if (str == null || str.isEmpty()) {
            this.f65252d.setVisibility(8);
        } else {
            this.f65252d.setText(str);
            this.f65252d.setVisibility(0);
        }
    }

    public void e(b bVar) {
        this.f65253e = bVar;
    }

    public void f() {
        Dialog dialog = this.f65250b;
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        this.f65250b.show();
    }
}
