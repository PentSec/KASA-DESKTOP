package rn;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.util.a0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import lo.a;
import u7.p;

/* JADX INFO: compiled from: AbstractObservableProxyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b&\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001\u0011B\u0017\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\u000e\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lrn/a;", "LISTENER", "Llo/a;", "Lrn/b;", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lpf0/j;", "Va", "(Ljava/lang/Object;)V", "fc", "", "getListeners", "", "show", "L6", FirebaseAnalytics.Param.SUCCESS, "N", "a", "Llo/a;", "observableDelegate", "<init>", "(Llo/a;)V", "b", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class a<LISTENER> extends b implements lo.a<LISTENER> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f88417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88418d;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final lo.a<LISTENER> observableDelegate;

    static {
        String simpleName = a.class.getSimpleName();
        j.g(simpleName, "AbstractObservableProxyView::class.java.simpleName");
        f88417c = simpleName;
        f88418d = simpleName + "_EFFECTS_COMMON_PROGRESS_DIALOG";
    }

    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void L6(boolean z11) {
        Activity activityG = a0.g(K());
        if (z11) {
            ln.b.d((AppCompatActivity) activityG, f88418d, true);
        } else {
            ln.b.g((AppCompatActivity) activityG, f88418d);
        }
    }

    public final void N(boolean z11) {
        if (z11) {
            View rootView = getRootView();
            if (rootView != null) {
                Snackbar.make(rootView, K().getResources().getString(p.toast_success), -1).show();
                return;
            }
            return;
        }
        View rootView2 = getRootView();
        if (rootView2 != null) {
            Snackbar.make(rootView2, K().getResources().getString(p.effect_set_failed), -1).show();
        }
    }

    public void Va(LISTENER listener) {
        this.observableDelegate.Va(listener);
    }

    public void fc(LISTENER listener) {
        this.observableDelegate.fc(listener);
    }

    @Override // lo.a
    public Set<LISTENER> getListeners() {
        return this.observableDelegate.getListeners();
    }

    public /* synthetic */ a(lo.a aVar, int i11, f fVar) {
        this((i11 & 1) != 0 ? a.InterfaceC0601a.INSTANCE.a() : aVar);
    }

    public a(lo.a<LISTENER> observableDelegate) {
        j.h(observableDelegate, "observableDelegate");
        this.observableDelegate = observableDelegate;
    }
}
