package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotEditBindingImpl extends LayoutRobotEditBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37923f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37924g = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    private final FrameLayout f37925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f37926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f37927e;

    public LayoutRobotEditBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 2, f37923f, f37924g));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        View.OnClickListener onClickListener = this.f37922b;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutRobotEditBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37922b = onClickListener;
        synchronized (this) {
            this.f37927e |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37927e;
            this.f37927e = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f37921a.setOnClickListener(this.f37926d);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37927e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37927e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private LayoutRobotEditBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (AppCompatImageView) objArr[1]);
        this.f37927e = -1L;
        this.f37921a.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f37925c = frameLayout;
        frameLayout.setTag(null);
        setRootTag(view);
        this.f37926d = new a(this, 1);
        invalidateAll();
    }
}
