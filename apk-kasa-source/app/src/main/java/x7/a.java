package x7;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: AppLifecycleAnalyticsDelegate.java */
/* JADX INFO: loaded from: classes3.dex */
class a implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f92511e = "a";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f92512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f92513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f92514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f92515d;

    /* JADX INFO: compiled from: AppLifecycleAnalyticsDelegate.java */
    private static class b extends FragmentManager.FragmentLifecycleCallbacks implements on.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f92516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private i f92517b;

        @Nullable
        private DeviceContext a(Fragment fragment) {
            if (fragment == null || fragment.getArguments() == null || !fragment.getArguments().containsKey("EXTRA_KEY_DEVICE_ID")) {
                return null;
            }
            String string = fragment.getArguments().getString("EXTRA_KEY_DEVICE_ID");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return this.f92517b.c().z(string);
        }

        @Override // on.d
        public void L2(Fragment fragment, boolean z11) {
            if (AnalyticsUtil.h(fragment.getClass().getName())) {
                return;
            }
            if (z11 && !this.f92516a) {
                r.f(a.f92511e, "onFragmentVisibilityChange - " + fragment.getClass().getSimpleName() + " isVisible = true");
                return;
            }
            if (z11) {
                return;
            }
            boolean z12 = fragment.getActivity() != null && fragment.getActivity().isChangingConfigurations();
            this.f92516a = z12;
            if (z12) {
                return;
            }
            r.f(a.f92511e, "onFragmentVisibilityChange - " + fragment.getClass().getSimpleName() + " isVisible = false");
            a(fragment);
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            super.onFragmentCreated(fragmentManager, fragment, bundle);
            if (fragment instanceof TPFragment) {
                ((TPFragment) fragment).jd(this);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            if (fragment instanceof TPFragment) {
                ((TPFragment) fragment).jd(null);
            }
            super.onFragmentDestroyed(fragmentManager, fragment);
        }

        private b(i iVar) {
            this.f92517b = iVar;
        }
    }

    a(i iVar) {
        this.f92512a = iVar;
        this.f92515d = new b(iVar);
    }

    private void b(Activity activity, @Nullable DeviceContext deviceContext) {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("app_screen_end").e(AppMeasurementSdk.ConditionalUserProperty.NAME, activity.getClass().getSimpleName()).e("package_name", activity.getClass().getPackage().getName()).g(AnalyticsUtil.a(deviceContext)).h());
    }

    @Nullable
    private DeviceContext c(Activity activity) {
        if (activity == null || activity.getIntent() == null || !activity.getIntent().hasExtra("EXTRA_KEY_DEVICE_ID")) {
            return null;
        }
        String stringExtra = activity.getIntent().getStringExtra("EXTRA_KEY_DEVICE_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            return null;
        }
        return this.f92512a.c().z(stringExtra);
    }

    private void d(Activity activity) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("app_screen_begin").e(AppMeasurementSdk.ConditionalUserProperty.NAME, activity.getClass().getSimpleName()).e("package_name", activity.getClass().getPackage().getName()).h());
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("app_screen_end").h());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof AppCompatActivity) {
            ((AppCompatActivity) activity).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.f92515d, true);
            g.a().b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity instanceof AppCompatActivity) {
            ((AppCompatActivity) activity).getSupportFragmentManager().unregisterFragmentLifecycleCallbacks(this.f92515d);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f92514c = activity.isChangingConfigurations();
        if (activity.getClass().getName().equalsIgnoreCase(this.f92513b) || this.f92514c) {
            return;
        }
        r.f(f92511e, "onActivityPaused: " + activity.getClass().getSimpleName());
        this.f92513b = activity.getClass().getName();
        b(activity, c(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        if (this.f92514c) {
            return;
        }
        r.f(f92511e, "onActivityResumed: " + activity.getClass().getSimpleName());
        d(activity);
        g.a().b(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
