package vl;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.ui.dialog.AlertStyleDialogFragment;
import com.tplink.hellotp.ui.dialog.appstyle.AppStyleDialogFragment;
import java.lang.ref.WeakReference;
import u7.p;

/* JADX INFO: compiled from: RuleCreateResultHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference<Activity> f91643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AppStyleDialogFragment f91644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AlertStyleDialogFragment f91645c;

    /* JADX INFO: compiled from: RuleCreateResultHandler.java */
    public static class b {
        private b() {
        }
    }

    /* JADX INFO: compiled from: RuleCreateResultHandler.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f91646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f91647b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f91648c;

        private c(String str, int i11, int i12) {
            this.f91646a = str;
            this.f91647b = i11;
            this.f91648c = i12;
        }
    }

    public g(Activity activity) {
        this.f91643a = new WeakReference<>(activity);
    }

    public static void a(String str, int i11) {
        b(str, i11, 0);
    }

    public static void b(String str, int i11, int i12) {
        ve0.c.b().l(new c(str, i11, i12));
    }

    public void c() {
        Activity activity = this.f91643a.get();
        if (activity != null) {
            AlertStyleDialogFragment alertStyleDialogFragmentCd = AlertStyleDialogFragment.cd(activity.getResources().getString(p.alert_save_smart_action_error_title), activity.getResources().getString(p.alert_save_smart_action_error_message));
            this.f91645c = alertStyleDialogFragmentCd;
            alertStyleDialogFragmentCd.setCancelable(false);
            this.f91645c.sd((AppCompatActivity) activity, g.class.getSimpleName());
        }
        ve0.c.b().q(b.class);
    }

    public void d(String str, int i11) {
        e(str, i11, null);
    }

    public void e(String str, int i11, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        Activity activity = this.f91643a.get();
        if (activity != null) {
            Resources resources = activity.getResources();
            this.f91644b = AppStyleDialogFragment.Tc(new com.tplink.hellotp.ui.dialog.appstyle.a().c(str).g(resources.getString(p.scene_created_title)).h(resources.getString(p.smart_action_congrats_detail)).e(i11).a());
            AppCompatActivity appCompatActivity = (AppCompatActivity) this.f91643a.get();
            this.f91644b.gd(onDismissListener);
            this.f91644b.kd(appCompatActivity);
        }
        ve0.c.b().q(c.class);
    }
}
