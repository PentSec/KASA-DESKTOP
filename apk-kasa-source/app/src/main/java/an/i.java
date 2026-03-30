package an;

import an.g;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import com.tplink.hellotp.util.r;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import pub.devrel.easypermissions.EasyPermissions;

/* JADX INFO: compiled from: AppPermissions.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f659a = "i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f660b = pn.a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Queue<an.c> f661c = new ConcurrentLinkedQueue();

    /* JADX INFO: compiled from: AppPermissions.java */
    class a implements EasyPermissions.PermissionCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f662a;

        a(Activity activity) {
            this.f662a = activity;
        }

        @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
        public void hg(int i11, List<String> list) {
            r.a(i.f659a, "onPermissionsGrant requestCode = " + i11);
            an.c cVarK = i.this.k();
            if (cVarK != null) {
                cVarK.b(new an.b(list));
            }
        }

        @Override // androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
        public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
            r.a(i.f659a, "onRequestPermissionsResult requestCode = " + i11);
            an.c cVarK = i.this.k();
            if (cVarK != null) {
                cVarK.d(i11, strArr, iArr);
            }
        }

        @Override // pub.devrel.easypermissions.EasyPermissions.PermissionCallbacks
        public void pa(int i11, List<String> list) {
            r.a(i.f659a, "onPermissionsGranted requestCode = " + i11);
            an.c cVarK = i.this.k();
            if (cVarK != null) {
                cVarK.a(new an.a(i.this.p(this.f662a, list), list));
            }
        }
    }

    /* JADX INFO: compiled from: AppPermissions.java */
    class b implements g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Activity f664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ an.c f666c;

        b(Activity activity, String[] strArr, an.c cVar) {
            this.f664a = activity;
            this.f665b = strArr;
            this.f666c = cVar;
        }

        @Override // an.g.a
        public void a() {
            i.this.k();
            List listAsList = Arrays.asList(this.f665b);
            this.f666c.a(new an.a(i.this.p(this.f664a, listAsList), listAsList));
        }

        @Override // an.g.a
        public void b() {
            ActivityCompat.requestPermissions(this.f664a, this.f665b, i.f660b);
        }
    }

    /* JADX INFO: compiled from: AppPermissions.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f668a = new i();
    }

    public static i e() {
        return c.f668a;
    }

    public static boolean g(Context context, @NonNull String... strArr) {
        for (String str : strArr) {
            if (EasyPermissions.a(context, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(Context context, @NonNull String... strArr) {
        if (context == null) {
            return false;
        }
        return EasyPermissions.a(context, strArr);
    }

    private void i(@NonNull Activity activity, int i11, @NonNull String[] strArr) {
        int[] iArr = new int[strArr.length];
        for (int i12 = 0; i12 < strArr.length; i12++) {
            iArr[i12] = 0;
        }
        f(activity, i11, strArr, iArr);
    }

    private boolean j(Activity activity, @NonNull String str) {
        return !o(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public an.c k() {
        return f661c.poll();
    }

    private void l(an.c cVar) {
        if (cVar == null) {
            return;
        }
        Queue<an.c> queue = f661c;
        if (queue.contains(cVar)) {
            queue.remove(cVar);
        }
        queue.add(cVar);
    }

    private boolean n(Activity activity, @NonNull String... strArr) {
        for (String str : strArr) {
            if (o(activity, str)) {
                return true;
            }
        }
        return false;
    }

    private boolean o(Activity activity, @NonNull String str) {
        return ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean p(Activity activity, @NonNull List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (j(activity, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean q(Activity activity, @NonNull String str) {
        return (d.d(activity, str) || ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) ? false : true;
    }

    public void f(Activity activity, int i11, String[] strArr, int[] iArr) {
        d.e(activity, strArr);
        EasyPermissions.d(i11, strArr, iArr, new a(activity));
    }

    public void m(Activity activity, an.c cVar, String... strArr) {
        l(cVar);
        if (h(activity, strArr)) {
            i(activity, f660b, strArr);
            return;
        }
        if (!n(activity, strArr)) {
            ActivityCompat.requestPermissions(activity, strArr, f660b);
            return;
        }
        r.a(f659a, "onPermissionRationaleShouldBeShown");
        if (cVar != null) {
            cVar.c(new e(strArr), new g(new b(activity, strArr, cVar)));
        } else {
            k();
        }
    }
}
