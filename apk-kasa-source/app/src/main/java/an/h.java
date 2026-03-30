package an;

import android.app.Activity;
import android.content.Context;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: compiled from: AppPermissionUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: compiled from: AppPermissionUtils.java */
    class a extends an.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f657a;

        a(c cVar) {
            this.f657a = cVar;
        }

        @Override // an.c
        public void b(an.b bVar) {
            super.b(bVar);
            c cVar = this.f657a;
            if (cVar != null) {
                cVar.we();
            }
        }
    }

    /* JADX INFO: compiled from: AppPermissionUtils.java */
    class b extends an.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f658a;

        b(c cVar) {
            this.f658a = cVar;
        }

        @Override // an.c
        public void b(an.b bVar) {
            super.b(bVar);
            c cVar = this.f658a;
            if (cVar != null) {
                cVar.we();
            }
        }
    }

    /* JADX INFO: compiled from: AppPermissionUtils.java */
    public interface c {
        void we();
    }

    public static void a(Activity activity, String str, String str2, c cVar) {
        if (c(activity)) {
            if (cVar != null) {
                cVar.we();
            }
        } else if (z70.b.f()) {
            if (cVar != null) {
                cVar.we();
            }
        } else if (z70.b.e()) {
            f.c("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO").h(activity).j(str2).k(str).i(new a(cVar)).f();
        } else {
            f.c("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE").h(activity).j(str2).k(str).i(new b(cVar)).f();
        }
    }

    public static boolean b(Context context) {
        if (z70.b.e()) {
            return EasyPermissions.a(context, "android.permission.NEARBY_WIFI_DEVICES");
        }
        return true;
    }

    public static boolean c(Context context) {
        if (context == null) {
            return false;
        }
        if (z70.b.f()) {
            return true;
        }
        return z70.b.e() ? i.g(context, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO") : i.g(context, "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE");
    }

    public static boolean d(int[] iArr, String[] strArr) {
        if (iArr.length < strArr.length) {
            return false;
        }
        for (int i11 : iArr) {
            if (Integer.valueOf(i11).intValue() != 0) {
                return false;
            }
        }
        return true;
    }
}
