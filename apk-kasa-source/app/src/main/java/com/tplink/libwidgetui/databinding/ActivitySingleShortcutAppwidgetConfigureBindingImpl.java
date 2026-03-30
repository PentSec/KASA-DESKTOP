package com.tplink.libwidgetui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.recyclerview.widget.RecyclerView;
import zc0.d;

/* JADX INFO: loaded from: classes6.dex */
public class ActivitySingleShortcutAppwidgetConfigureBindingImpl extends ActivitySingleShortcutAppwidgetConfigureBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f71491o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f71492p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final FrameLayout f71493g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final FrameLayout f71494i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f71495k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71492p = sparseIntArray;
        sparseIntArray.put(d.layout_empty, 3);
        sparseIntArray.put(d.view_stub_sign_in, 4);
        sparseIntArray.put(d.ll_content, 5);
        sparseIntArray.put(d.rv_shortcuts, 6);
        sparseIntArray.put(d.btn_done, 7);
    }

    public ActivitySingleShortcutAppwidgetConfigureBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f71491o, f71492p));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f71495k = 0L;
        }
        if (this.f71490f.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f71490f.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f71495k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f71495k = 1L;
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

    private ActivitySingleShortcutAppwidgetConfigureBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[7], (View) objArr[3], (LinearLayout) objArr[5], (LinearLayout) objArr[2], (RecyclerView) objArr[6], new ViewStubProxy((ViewStub) objArr[4]));
        this.f71495k = -1L;
        this.f71488d.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f71493g = frameLayout;
        frameLayout.setTag(null);
        FrameLayout frameLayout2 = (FrameLayout) objArr[1];
        this.f71494i = frameLayout2;
        frameLayout2.setTag(null);
        this.f71490f.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
