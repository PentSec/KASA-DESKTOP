package com.tplink.libbaseui.base.utils;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.tplink.libbaseui.base.widget.q;
import com.tplink.libbaseui.base.widget.r;
import com.tplink.libbaseui.base.widget.s;

/* JADX INFO: compiled from: UIUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static com.tplink.libbaseui.base.widget.p f64251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static com.tplink.libbaseui.base.widget.s f64252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.tplink.libbaseui.base.widget.q f64253c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static com.tplink.libbaseui.base.widget.r f64254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static com.tplink.libbaseui.base.widget.p f64255e;

    /* JADX INFO: compiled from: UIUtils.java */
    class a implements r.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f64256a;

        a(g gVar) {
            this.f64256a = gVar;
        }

        @Override // com.tplink.libbaseui.base.widget.r.b
        public void onDismiss() {
            com.tplink.libbaseui.base.widget.r unused = f0.f64254d = null;
            this.f64256a.onDismiss();
        }
    }

    /* JADX INFO: compiled from: UIUtils.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f0.f64254d != null) {
                f0.f64254d.b();
                com.tplink.libbaseui.base.widget.r unused = f0.f64254d = null;
            }
        }
    }

    /* JADX INFO: compiled from: UIUtils.java */
    class c implements s.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f64257a;

        c(g gVar) {
            this.f64257a = gVar;
        }

        @Override // com.tplink.libbaseui.base.widget.s.b
        public void onDismiss() {
            com.tplink.libbaseui.base.widget.s unused = f0.f64252b = null;
            this.f64257a.onDismiss();
        }
    }

    /* JADX INFO: compiled from: UIUtils.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f0.f64252b != null) {
                f0.f64252b.b();
                com.tplink.libbaseui.base.widget.s unused = f0.f64252b = null;
            }
        }
    }

    /* JADX INFO: compiled from: UIUtils.java */
    class e implements q.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f64258a;

        e(g gVar) {
            this.f64258a = gVar;
        }

        @Override // com.tplink.libbaseui.base.widget.q.b
        public void onDismiss() {
            com.tplink.libbaseui.base.widget.q unused = f0.f64253c = null;
            this.f64258a.onDismiss();
        }
    }

    /* JADX INFO: compiled from: UIUtils.java */
    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f0.f64253c != null) {
                f0.f64253c.b();
                com.tplink.libbaseui.base.widget.q unused = f0.f64253c = null;
            }
        }
    }

    /* JADX INFO: compiled from: UIUtils.java */
    public interface g {
        void onDismiss();
    }

    /* JADX INFO: compiled from: UIUtils.java */
    public interface h {
        void a();

        void b();
    }

    public static void A(Activity activity, int i11) {
        N(activity, false, activity.getString(i11), null);
    }

    public static void B(Activity activity, int i11, g gVar) {
        N(activity, false, activity.getString(i11), gVar);
    }

    public static void C(Activity activity, CharSequence charSequence) {
        N(activity, false, charSequence, null);
    }

    public static void D(Activity activity, CharSequence charSequence, g gVar) {
        N(activity, false, charSequence, gVar);
    }

    public static void E(Activity activity, CharSequence charSequence, long j11) {
        M(activity, false, charSequence, 0, null, j11);
    }

    public static void F(Activity activity, int i11) {
        J(activity, activity.getString(i11), null);
    }

    public static void G(Activity activity, int i11, g gVar) {
        K(activity, activity.getString(i11), gVar, 2000L);
    }

    public static void H(Activity activity, int i11, g gVar, long j11) {
        K(activity, activity.getString(i11), gVar, j11);
    }

    public static void I(Activity activity, String str) {
        J(activity, str, null);
    }

    public static void J(Activity activity, String str, g gVar) {
        K(activity, str, gVar, 2000L);
    }

    public static void K(Activity activity, String str, g gVar, long j11) {
        com.tplink.libbaseui.base.widget.r rVar = f64254d;
        if (rVar != null) {
            rVar.b();
            f64254d = null;
        }
        com.tplink.libbaseui.base.widget.r rVar2 = new com.tplink.libbaseui.base.widget.r(activity, str);
        f64254d = rVar2;
        rVar2.d();
        if (gVar != null) {
            f64254d.c(new a(gVar));
        }
        new Handler().postDelayed(new b(), j11);
    }

    public static boolean L(Activity activity, String str) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return false;
        }
        com.tplink.libbaseui.base.widget.p pVar = f64255e;
        if (pVar != null && pVar.e() && activity == f64255e.d()) {
            f64255e.g(str);
            return true;
        }
        com.tplink.libbaseui.base.widget.p pVar2 = new com.tplink.libbaseui.base.widget.p(activity);
        f64255e = pVar2;
        pVar2.g(str);
        f64255e.f(false);
        f64255e.h();
        return true;
    }

    private static void M(Activity activity, boolean z11, CharSequence charSequence, int i11, g gVar, long j11) {
        com.tplink.libbaseui.base.widget.p pVar = f64251a;
        String str = null;
        if (pVar != null) {
            pVar.c();
            f64251a = null;
        }
        com.tplink.libbaseui.base.widget.s sVar = f64252b;
        if (sVar != null) {
            sVar.b();
            f64252b = null;
        }
        com.tplink.libbaseui.base.widget.q qVar = f64253c;
        if (qVar != null) {
            qVar.b();
            f64253c = null;
        }
        com.tplink.libbaseui.base.widget.r rVar = f64254d;
        if (rVar != null) {
            rVar.b();
            f64254d = null;
        }
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return;
        }
        if (z11) {
            com.tplink.libbaseui.base.widget.s sVar2 = new com.tplink.libbaseui.base.widget.s(activity, ((Object) charSequence) + "");
            f64252b = sVar2;
            sVar2.d(((Object) charSequence) + "");
            f64252b.c(false);
            f64252b.f();
            if (gVar != null) {
                f64252b.e(new c(gVar));
            }
            new Handler().postDelayed(new d(), j11);
            return;
        }
        com.tplink.libbaseui.base.widget.q qVar2 = new com.tplink.libbaseui.base.widget.q(activity, ((Object) charSequence) + "");
        f64253c = qVar2;
        if (!TextUtils.isEmpty(charSequence)) {
            str = ((Object) charSequence) + "";
        }
        qVar2.e(str);
        if (i11 > 0) {
            f64253c.d(i11);
        }
        f64253c.c(false);
        f64253c.g();
        if (gVar != null) {
            f64253c.f(new e(gVar));
        }
        new Handler().postDelayed(new f(), j11);
    }

    private static void N(Activity activity, boolean z11, CharSequence charSequence, g gVar) {
        M(activity, z11, charSequence, 0, gVar, 2000L);
    }

    public static void O(Activity activity, int i11, g gVar) {
        N(activity, true, activity.getString(i11), gVar);
    }

    public static void P(Activity activity, g gVar) {
        N(activity, true, activity != null ? activity.getString(rz.i.wss_success) : "", gVar);
    }

    public static void Q(Activity activity, CharSequence charSequence, g gVar) {
        N(activity, true, charSequence, gVar);
    }

    public static void j() {
        com.tplink.libbaseui.base.widget.p pVar = f64251a;
        if (pVar != null) {
            pVar.c();
            f64251a = null;
        }
    }

    public static void k() {
        com.tplink.libbaseui.base.widget.r rVar = f64254d;
        if (rVar != null) {
            rVar.b();
            f64254d = null;
        }
    }

    public static void l() {
        com.tplink.libbaseui.base.widget.p pVar = f64255e;
        if (pVar != null) {
            pVar.c();
            f64255e = null;
        }
    }

    public static void m() {
        com.tplink.libbaseui.base.widget.s sVar = f64252b;
        if (sVar != null) {
            sVar.b();
            f64252b = null;
        }
        com.tplink.libbaseui.base.widget.q qVar = f64253c;
        if (qVar != null) {
            qVar.b();
            f64253c = null;
        }
    }

    public static Activity n() {
        com.tplink.libbaseui.base.widget.p pVar = f64251a;
        if (pVar != null) {
            return pVar.d();
        }
        return null;
    }

    public static boolean o() {
        com.tplink.libbaseui.base.widget.p pVar = f64251a;
        return pVar != null && pVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void q(Dialog dialog, h hVar, View view) {
        dialog.dismiss();
        hVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void r(Dialog dialog, h hVar, View view) {
        dialog.dismiss();
        hVar.a();
    }

    public static void s(Context context, int i11, boolean z11, boolean z12, h hVar) {
        v(context, -1, false, false, i11, z11, z12, hVar);
    }

    public static void t(Context context, int i11, h hVar) {
        u(context, i11, false, hVar);
    }

    public static void u(Context context, int i11, boolean z11, h hVar) {
        v(context, i11, z11, true, -1, false, true, hVar);
    }

    public static void v(Context context, int i11, boolean z11, boolean z12, int i12, boolean z13, boolean z14, final h hVar) {
        final Dialog dialog = new Dialog(context, rz.j.ActionSheetDialogStyle);
        View viewInflate = LayoutInflater.from(context).inflate(rz.g.fragment_delete_viewpoint, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(rz.f.tv_bottom_dialog_title);
        TextView textView2 = (TextView) viewInflate.findViewById(rz.f.tv_cancel);
        TextView textView3 = (TextView) viewInflate.findViewById(rz.f.tv_remove);
        TextView textView4 = (TextView) viewInflate.findViewById(rz.f.tv_action);
        textView3.setVisibility(z14 ? 0 : 8);
        textView.setVisibility(z12 ? 0 : 8);
        if (z12) {
            textView.setText(i11);
        }
        textView4.setVisibility(z13 ? 0 : 8);
        if (z13) {
            textView4.setText(i12);
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libbaseui.base.utils.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                dialog.dismiss();
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libbaseui.base.utils.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f0.q(dialog, hVar, view);
            }
        });
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libbaseui.base.utils.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                f0.r(dialog, hVar, view);
            }
        });
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.y = 0;
        window.setAttributes(attributes);
        dialog.show();
    }

    public static boolean w(Activity activity) {
        return y(activity, null);
    }

    public static boolean x(Activity activity, int i11) {
        return y(activity, activity.getString(i11));
    }

    public static boolean y(Activity activity, String str) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return false;
        }
        com.tplink.libbaseui.base.widget.p pVar = f64251a;
        if (pVar != null && pVar.e() && activity == f64251a.d()) {
            f64251a.g(str);
            return true;
        }
        com.tplink.libbaseui.base.widget.p pVar2 = new com.tplink.libbaseui.base.widget.p(activity);
        f64251a = pVar2;
        pVar2.g(str);
        f64251a.f(false);
        f64251a.h();
        return true;
    }

    public static boolean z(Activity activity, String str, boolean z11) {
        if (activity == null || activity.isDestroyed() || activity.isFinishing()) {
            return false;
        }
        com.tplink.libbaseui.base.widget.p pVar = f64251a;
        if (pVar != null && pVar.e() && activity == f64251a.d()) {
            f64251a.g(str);
            return true;
        }
        com.tplink.libbaseui.base.widget.p pVar2 = new com.tplink.libbaseui.base.widget.p(activity);
        f64251a = pVar2;
        pVar2.g(str);
        f64251a.f(z11);
        f64251a.h();
        return true;
    }
}
