package androidx.databinding;

import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnRebindCallback<T extends ViewDataBinding> {
    public boolean onPreBind(T t11) {
        return true;
    }

    public void onBound(T t11) {
    }

    public void onCanceled(T t11) {
    }
}
