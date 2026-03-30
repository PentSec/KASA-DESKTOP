package s4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.hannesdorfmann.mosby3.MosbySavedState;
import java.util.UUID;
import t4.d;
import u4.b;

/* JADX INFO: compiled from: ViewGroupMviDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class j<V extends u4.b, P extends t4.d<V, ?>> implements h<V, P>, Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f88731o = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i<V, P> f88732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f88733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f88734c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f88735d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private P f88736e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Activity f88737f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f88738g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f88739i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f88740k = false;

    public j(@NonNull View view, @NonNull i<V, P> iVar, boolean z11) {
        if (view == null) {
            throw new NullPointerException("View is null!");
        }
        if (iVar == null) {
            throw new NullPointerException("MvpDelegateCallback is null!");
        }
        this.f88732a = iVar;
        this.f88734c = z11;
        boolean zIsInEditMode = view.isInEditMode();
        this.f88735d = zIsInEditMode;
        if (zIsInEditMode) {
            this.f88737f = null;
            return;
        }
        Activity activityC = g.c(iVar.getContext());
        this.f88737f = activityC;
        activityC.getApplication().registerActivityLifecycleCallbacks(this);
    }

    private P a() {
        P pI1 = this.f88732a.i1();
        if (pI1 == null) {
            throw new NullPointerException("Presenter returned from createPresenter() is null.");
        }
        if (this.f88734c) {
            Context context = this.f88732a.getContext();
            this.f88733b = UUID.randomUUID().toString();
            g.g(g.c(context), this.f88733b, pI1);
        }
        return pI1;
    }

    private void b() {
        if (this.f88740k) {
            return;
        }
        this.f88736e.destroy();
        this.f88740k = true;
        if (f88731o) {
            Log.d("ViewGroupMviDelegateImp", "Presenter destroyed: " + this.f88736e);
        }
        String str = this.f88733b;
        if (str != null) {
            g.h(this.f88737f, str);
        }
        this.f88733b = null;
    }

    private void c() {
        if (this.f88739i) {
            return;
        }
        this.f88736e.b();
        this.f88739i = true;
        if (f88731o) {
            Log.d("ViewGroupMviDelegateImp", "view " + this.f88732a.getMvpView() + " detached from Presenter " + this.f88736e);
        }
    }

    @NonNull
    private Context d() {
        Context context = this.f88732a.getContext();
        if (context != null) {
            return context;
        }
        throw new NullPointerException("Context returned from " + this.f88732a + " is null");
    }

    private void e(MosbySavedState mosbySavedState) {
        this.f88733b = mosbySavedState.a();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == this.f88737f) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
            this.f88738g = true;
            if (!b.e(this.f88734c, activity)) {
                c();
                b();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    @Override // s4.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onAttachedToWindow() {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s4.j.onAttachedToWindow():void");
    }

    @Override // s4.h
    public void onDetachedFromWindow() {
        if (this.f88735d) {
            return;
        }
        c();
        if (this.f88738g) {
            return;
        }
        if (!b.e(this.f88734c, this.f88737f)) {
            b();
        } else {
            if (this.f88737f.isFinishing()) {
                return;
            }
            b();
        }
    }

    @Override // s4.h
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (this.f88735d) {
            return;
        }
        if (!(parcelable instanceof MosbySavedState)) {
            this.f88732a.qe(parcelable);
            return;
        }
        MosbySavedState mosbySavedState = (MosbySavedState) parcelable;
        e(mosbySavedState);
        this.f88732a.qe(mosbySavedState.getSuperState());
    }

    @Override // s4.h
    public Parcelable onSaveInstanceState() {
        if (this.f88735d) {
            return null;
        }
        Parcelable parcelableO2 = this.f88732a.o2();
        return this.f88734c ? new MosbySavedState(parcelableO2, this.f88733b) : parcelableO2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
