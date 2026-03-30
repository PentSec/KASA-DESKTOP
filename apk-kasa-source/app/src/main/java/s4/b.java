package s4;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.UUID;
import t4.d;
import u4.b;

/* JADX INFO: compiled from: ActivityMviDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class b<V extends u4.b, P extends t4.d<V, ?>> implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f88710f = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f88711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f<V, P> f88712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f88713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f88714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private P f88715e;

    public b(@NonNull Activity activity, @NonNull f<V, P> fVar) {
        this(activity, fVar, true);
    }

    private P d() {
        P p11 = (P) this.f88712b.i1();
        if (p11 == null) {
            throw new NullPointerException("Presenter returned from createPresenter() is null. Activity is " + this.f88713c);
        }
        if (this.f88714d) {
            String string = UUID.randomUUID().toString();
            this.f88711a = string;
            g.g(this.f88713c, string, p11);
        }
        return p11;
    }

    static boolean e(boolean z11, Activity activity) {
        return z11 && (activity.isChangingConfigurations() || !activity.isFinishing());
    }

    @Override // s4.a
    public Object a() {
        return null;
    }

    @Override // s4.a
    public void onCreate(@Nullable Bundle bundle) {
        if (this.f88714d && bundle != null) {
            this.f88711a = bundle.getString("com.hannesdorfmann.mosby3.activity.mvi.id");
        }
        if (f88710f) {
            Log.d("ActivityMviDelegateImpl", "MosbyView ID = " + this.f88711a + " for MvpView: " + this.f88712b.getMvpView());
        }
    }

    @Override // s4.a
    public void onDestroy() {
        if (this.f88715e != null && !e(this.f88714d, this.f88713c)) {
            this.f88715e.destroy();
            String str = this.f88711a;
            if (str != null) {
                g.h(this.f88713c, str);
            }
            Log.d("ActivityMviDelegateImpl", "Destroying Presenter permanently " + this.f88715e);
        }
        this.f88715e = null;
        this.f88713c = null;
        this.f88712b = null;
    }

    @Override // s4.a
    public void onSaveInstanceState(Bundle bundle) {
        if (!this.f88714d || bundle == null) {
            return;
        }
        bundle.putString("com.hannesdorfmann.mosby3.activity.mvi.id", this.f88711a);
        if (f88710f) {
            Log.d("ActivityMviDelegateImpl", "Saving MosbyViewId into Bundle. ViewId: " + this.f88711a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00be  */
    @Override // s4.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onStart() {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s4.b.onStart():void");
    }

    @Override // s4.a
    public void onStop() {
        this.f88715e.b();
        if (f88710f) {
            Log.d("ActivityMviDelegateImpl", "detached MvpView from Presenter. MvpView " + this.f88712b.getMvpView() + "   Presenter: " + this.f88715e);
        }
    }

    public b(@NonNull Activity activity, @NonNull f<V, P> fVar, boolean z11) {
        this.f88711a = null;
        if (activity == null) {
            throw new NullPointerException("Activity is null");
        }
        if (fVar == null) {
            throw new NullPointerException("MvpDelegateCallback is null!");
        }
        this.f88712b = fVar;
        this.f88713c = activity;
        this.f88714d = z11;
    }

    @Override // s4.a
    public void c() {
    }

    @Override // s4.a
    public void onContentChanged() {
    }

    @Override // s4.a
    public void onPause() {
    }

    @Override // s4.a
    public void onResume() {
    }

    @Override // s4.a
    public void b(Bundle bundle) {
    }
}
