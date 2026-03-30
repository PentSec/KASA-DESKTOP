package q4;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import p4.a;
import p4.b;

/* JADX INFO: compiled from: FragmentMvpDelegateImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class g<V extends p4.b, P extends p4.a<V>> implements f<V, P> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e<V, P> f87005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected h<V, P> f87006b;

    public g(e<V, P> eVar) {
        if (eVar == null) {
            throw new NullPointerException("MvpDelegateCallback is null!");
        }
        this.f87005a = eVar;
    }

    @Override // q4.f
    public void c(View view, @Nullable Bundle bundle) {
        e().b();
        e().a();
    }

    protected h<V, P> e() {
        if (this.f87006b == null) {
            this.f87006b = new h<>(this.f87005a);
        }
        return this.f87006b;
    }

    @Override // q4.f
    public void onDestroyView() {
        e().c();
    }

    @Override // q4.f
    public void b() {
    }

    @Override // q4.f
    public void onDestroy() {
    }

    @Override // q4.f
    public void onPause() {
    }

    @Override // q4.f
    public void onResume() {
    }

    @Override // q4.f
    public void onStart() {
    }

    @Override // q4.f
    public void onStop() {
    }

    @Override // q4.f
    public void a(Activity activity) {
    }

    @Override // q4.f
    public void d(Bundle bundle) {
    }

    @Override // q4.f
    public void onCreate(Bundle bundle) {
    }

    @Override // q4.f
    public void onSaveInstanceState(Bundle bundle) {
    }
}
