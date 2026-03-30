package q4;

import androidx.annotation.NonNull;
import p4.a;
import p4.b;

/* JADX INFO: compiled from: BaseMvpDelegateCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public interface e<V extends p4.b, P extends p4.a<V>> {
    V getMvpView();

    P getPresenter();

    @NonNull
    P i1();

    void setPresenter(P p11);

    boolean ug();
}
