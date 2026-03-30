package s4;

import androidx.annotation.NonNull;
import t4.d;
import u4.b;

/* JADX INFO: compiled from: MviDelegateCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public interface f<V extends u4.b, P extends t4.d<V, ?>> {
    @NonNull
    V getMvpView();

    @NonNull
    P i1();

    void setRestoringViewState(boolean z11);
}
