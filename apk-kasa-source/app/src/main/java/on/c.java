package on;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.util.r;
import java.lang.ref.WeakReference;
import u7.i;

/* JADX INFO: compiled from: FragmentManagingActivityDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f84247e = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f84248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference<Activity> f84249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f84250c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f84251d = new a();

    /* JADX INFO: compiled from: FragmentManagingActivityDelegate.java */
    class a implements FragmentManager.OnBackStackChangedListener {
        a() {
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            if (c.this.h() == null) {
                return;
            }
            int backStackEntryCount = c.this.h().getBackStackEntryCount();
            boolean z11 = c.this.f84250c > backStackEntryCount;
            r.a(c.f84247e, "BackStack count lastKnown = " + c.this.f84250c + " latest = " + backStackEntryCount);
            c.this.f84250c = backStackEntryCount;
            LifecycleOwner lifecycleOwnerG = c.this.g();
            if (lifecycleOwnerG != null && z11 && (lifecycleOwnerG instanceof b)) {
                ((b) lifecycleOwnerG).X();
            }
        }
    }

    public c(Activity activity, @NonNull String str) {
        this.f84249b = new WeakReference<>(activity);
        this.f84248a = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment g() {
        if (h() != null && h().getBackStackEntryCount() == 1) {
            return h().findFragmentByTag(this.f84248a);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FragmentManager h() {
        Activity activity = this.f84249b.get();
        if (activity == null) {
            return null;
        }
        return ((AppCompatActivity) activity).getSupportFragmentManager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean k(@Nullable Fragment fragment) {
        if (fragment == 0 || !(fragment instanceof pn.d)) {
            return false;
        }
        return ((pn.d) fragment).onBackPressed();
    }

    private boolean m() {
        FragmentManager fragmentManagerH = h();
        return fragmentManagerH != null && fragmentManagerH.getBackStackEntryCount() > 1;
    }

    public boolean f() {
        return m();
    }

    public void i() {
        if (h() == null) {
            return;
        }
        h().addOnBackStackChangedListener(this.f84251d);
    }

    public boolean j(int i11) {
        FragmentManager fragmentManagerH = h();
        if (fragmentManagerH == null) {
            return false;
        }
        return k(fragmentManagerH.findFragmentById(i11));
    }

    public boolean l(String str) {
        FragmentManager fragmentManagerH = h();
        if (fragmentManagerH == null) {
            return false;
        }
        return k(fragmentManagerH.findFragmentByTag(str));
    }

    public void n() {
        if (m()) {
            if (h() == null) {
                return;
            }
            h().popBackStackImmediate();
        } else {
            Activity activity = this.f84249b.get();
            if (activity == null) {
                return;
            }
            activity.finish();
        }
    }

    public void o(Fragment fragment, String str) {
        FragmentManager fragmentManagerH = h();
        if (fragmentManagerH == null) {
            r.g(f84247e, "Fragment manager is null!");
        } else if (fragment.isAdded()) {
            fragmentManagerH.beginTransaction().show(fragment).commit();
        } else {
            fragmentManagerH.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
        }
    }
}
