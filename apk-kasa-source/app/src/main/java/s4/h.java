package s4;

import android.os.Parcelable;
import u4.a;
import u4.b;

/* JADX INFO: compiled from: ViewGroupMviDelegate.java */
/* JADX INFO: loaded from: classes2.dex */
public interface h<V extends u4.b, P extends u4.a<V>> {
    void onAttachedToWindow();

    void onDetachedFromWindow();

    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();
}
