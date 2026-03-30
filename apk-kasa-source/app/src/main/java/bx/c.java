package bx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.FragmentActivity;
import com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NotificationDeviceUtil.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lbx/c;", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: bx.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NotificationDeviceUtil.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¨\u0006\u000b"}, d2 = {"Lbx/c$a;", "", "Landroid/content/Context;", "context", "", "a", "Landroidx/fragment/app/FragmentActivity;", "Lpf0/j;", "b", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean a(Context context) {
            j.h(context, "context");
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(context);
            j.g(notificationManagerCompatFrom, "from(context)");
            return notificationManagerCompatFrom.areNotificationsEnabled();
        }

        public final void b(FragmentActivity context) {
            j.h(context, "context");
            NotificationCloseDialog notificationCloseDialog = new NotificationCloseDialog();
            notificationCloseDialog.Tc(new C0038a(context));
            notificationCloseDialog.show(context.getSupportFragmentManager(), "");
        }

        private Companion() {
        }

        /* JADX INFO: renamed from: bx.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: NotificationDeviceUtil.kt */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\u0005"}, d2 = {"bx/c$a$a", "Lcom/tplink/iot/view/ipcamera/setting/NotificationCloseDialog$a;", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0038a implements NotificationCloseDialog.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ FragmentActivity f1525a;

            C0038a(FragmentActivity fragmentActivity) {
                this.f1525a = fragmentActivity;
            }

            @Override // com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog.a
            public void b() {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", this.f1525a.getPackageName());
                    intent.putExtra(NotificationCompat.EXTRA_CHANNEL_ID, this.f1525a.getApplicationInfo().uid);
                    intent.putExtra("app_package", this.f1525a.getPackageName());
                    intent.putExtra("app_uid", this.f1525a.getApplicationInfo().uid);
                    if (j.c("MI 6", Build.MODEL)) {
                        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                        intent.setData(Uri.fromParts("package", this.f1525a.getPackageName(), null));
                    }
                    this.f1525a.startActivity(intent);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    Intent intent2 = new Intent();
                    intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.fromParts("package", this.f1525a.getPackageName(), null));
                    this.f1525a.startActivity(intent2);
                }
            }

            @Override // com.tplink.iot.view.ipcamera.setting.NotificationCloseDialog.a
            public void a() {
            }
        }
    }
}
