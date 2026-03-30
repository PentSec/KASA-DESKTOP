package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutMeNotificationSwitchCloseTipsBindingImpl extends LayoutMeNotificationSwitchCloseTipsBinding {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37602c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37603d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    private final CardView f37604a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f37605b;

    public LayoutMeNotificationSwitchCloseTipsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 1, f37602c, f37603d));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f37605b = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37605b != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37605b = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private LayoutMeNotificationSwitchCloseTipsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0);
        this.f37605b = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f37604a = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
