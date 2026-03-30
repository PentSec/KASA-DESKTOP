package s4;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.BackstackAccessor;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.UUID;
import t4.d;
import u4.b;

/* JADX INFO: compiled from: FragmentMviDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class e<V extends u4.b, P extends t4.d<V, ?>> implements d<V, P> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f88718i = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f88719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f<V, P> f88720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Fragment f88721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f88722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f88723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f88724f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private P f88725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f88726h;

    public e(@NonNull f<V, P> fVar, @NonNull Fragment fragment) {
        this(fVar, fragment, true, true);
    }

    private P g() {
        P p11 = (P) this.f88720b.i1();
        if (p11 == null) {
            throw new NullPointerException("Presenter returned from createPresenter() is null. Fragment is " + this.f88721c);
        }
        if (this.f88723e || this.f88724f) {
            Activity activityH = h();
            String string = UUID.randomUUID().toString();
            this.f88719a = string;
            g.g(activityH, string, p11);
        }
        return p11;
    }

    @NonNull
    private Activity h() {
        FragmentActivity activity = this.f88721c.getActivity();
        if (activity != null) {
            return activity;
        }
        throw new NullPointerException("Activity returned by Fragment.getActivity() is null. Fragment is " + this.f88721c);
    }

    private boolean i(boolean z11, Activity activity, Fragment fragment) {
        if (activity.isChangingConfigurations()) {
            return this.f88723e;
        }
        if (activity.isFinishing()) {
            return false;
        }
        if (z11 && BackstackAccessor.isFragmentOnBackStack(fragment)) {
            return true;
        }
        return !fragment.isRemoving();
    }

    @Override // s4.d
    public void c(View view, @Nullable Bundle bundle) {
        this.f88722d = true;
    }

    @Override // s4.d
    public void d(Bundle bundle) {
        if (!this.f88722d) {
            throw new IllegalStateException("It seems that onCreateView() has never been called (or has returned null). This means that your fragment is headless (no UI). That is not allowed because it doesn't make sense to use Mosby with a Fragment without View.");
        }
    }

    @Override // s4.d
    public void onCreate(@Nullable Bundle bundle) {
        if ((this.f88723e || this.f88724f) && bundle != null) {
            this.f88719a = bundle.getString("com.hannesdorfmann.mosby3.fragment.mvi.id");
        }
        if (f88718i) {
            Log.d("FragmentMviDelegateImpl", "MosbyView ID = " + this.f88719a + " for MvpView: " + this.f88720b.getMvpView());
        }
        if (this.f88719a == null) {
            this.f88725g = (P) g();
            this.f88726h = false;
            if (f88718i) {
                Log.d("FragmentMviDelegateImpl", "new Presenter instance created: " + this.f88725g);
            }
        } else {
            P p11 = (P) g.f(h(), this.f88719a);
            this.f88725g = p11;
            if (p11 == null) {
                this.f88725g = (P) g();
                this.f88726h = false;
                if (f88718i) {
                    Log.d("FragmentMviDelegateImpl", "No Presenter instance found in cache, although MosbyView ID present. This was caused by process death, therefore new Presenter instance created: " + this.f88725g);
                }
            } else {
                this.f88726h = true;
                if (f88718i) {
                    Log.d("FragmentMviDelegateImpl", "Presenter instance reused from internal cache: " + this.f88725g);
                }
            }
        }
        if (this.f88725g == null) {
            throw new IllegalStateException("Oops, Presenter is null. This seems to be a Mosby internal bug. Please report this issue here: https://github.com/sockeqwe/mosby/issues");
        }
    }

    @Override // s4.d
    public void onDestroy() {
        Activity activityH = h();
        boolean zI = i(this.f88724f, activityH, this.f88721c);
        if (!zI) {
            this.f88725g.destroy();
            String str = this.f88719a;
            if (str != null) {
                g.h(activityH, str);
            }
            if (f88718i) {
                Log.d("FragmentMviDelegateImpl", "Presenter destroyed");
            }
        } else if (f88718i) {
            Log.d("FragmentMviDelegateImpl", "Retaining presenter instance: " + Boolean.toString(zI) + SSLClient.WHITE_SPACE + this.f88725g);
        }
        this.f88725g = null;
        this.f88720b = null;
        this.f88721c = null;
    }

    @Override // s4.d
    public void onDestroyView() {
        this.f88722d = false;
    }

    @Override // s4.d
    public void onSaveInstanceState(Bundle bundle) {
        if ((this.f88723e || this.f88724f) && bundle != null) {
            bundle.putString("com.hannesdorfmann.mosby3.fragment.mvi.id", this.f88719a);
            i(this.f88724f, h(), this.f88721c);
            if (f88718i) {
                Log.d("FragmentMviDelegateImpl", "Saving MosbyViewId into Bundle. ViewId: " + this.f88719a);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // s4.d
    public void onStart() {
        u4.b mvpView = this.f88720b.getMvpView();
        if (mvpView == null) {
            throw new NullPointerException("MvpView returned from getMvpView() is null. Returned by " + this.f88721c);
        }
        if (this.f88725g == null) {
            throw new IllegalStateException("Oops, Presenter is null. This seems to be a Mosby internal bug. Please report this issue here: https://github.com/sockeqwe/mosby/issues");
        }
        if (this.f88726h) {
            this.f88720b.setRestoringViewState(true);
        }
        this.f88725g.a(mvpView);
        if (this.f88726h) {
            this.f88720b.setRestoringViewState(false);
        }
        if (f88718i) {
            Log.d("FragmentMviDelegateImpl", "MvpView attached to Presenter. MvpView: " + mvpView + "   Presenter: " + this.f88725g);
        }
    }

    @Override // s4.d
    public void onStop() {
        this.f88725g.b();
        this.f88726h = true;
        if (f88718i) {
            Log.d("FragmentMviDelegateImpl", "detached MvpView from Presenter. MvpView " + this.f88720b.getMvpView() + "   Presenter: " + this.f88725g);
        }
    }

    public e(@NonNull f<V, P> fVar, @NonNull Fragment fragment, boolean z11, boolean z12) {
        this.f88719a = null;
        this.f88722d = false;
        if (fVar == null) {
            throw new NullPointerException("delegateCallback == null");
        }
        if (fragment == null) {
            throw new NullPointerException("fragment == null");
        }
        if (!z11 && z12) {
            throw new IllegalArgumentException("It is not possible to keep the presenter on backstack, but NOT keep presenter through screen orientation changes. Keep presenter on backstack also requires keep presenter through screen orientation changes to be enabled");
        }
        this.f88720b = fVar;
        this.f88721c = fragment;
        this.f88723e = z11;
        this.f88724f = z12;
    }

    @Override // s4.d
    public void b() {
    }

    @Override // s4.d
    public void onPause() {
    }

    @Override // s4.d
    public void onResume() {
    }

    @Override // s4.d
    public void a(Activity activity) {
    }

    @Override // s4.d
    public void e(Context context) {
    }

    @Override // s4.d
    public void f(Fragment fragment) {
    }

    @Override // s4.d
    public void onConfigurationChanged(Configuration configuration) {
    }
}
