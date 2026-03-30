package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityBleResetHintBindingImpl extends ActivityBleResetHintBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f25988f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f25989g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f25990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f25991e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f25989g = sparseIntArray;
        sparseIntArray.put(R.id.view_stub_reset_hint, 2);
    }

    public ActivityBleResetHintBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f25988f, f25989g));
    }

    @Override // com.tplink.iot.databinding.ActivityBleResetHintBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f25987c = onClickListener;
        synchronized (this) {
            this.f25991e |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f25991e;
            this.f25991e = 0L;
        }
        View.OnClickListener onClickListener = this.f25987c;
        if ((j11 & 3) != 0) {
            this.f25985a.setOnClickListener(onClickListener);
        }
        if (this.f25986b.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f25986b.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f25991e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f25991e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ActivityBleResetHintBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], new ViewStubProxy((ViewStub) objArr[2]));
        this.f25991e = -1L;
        this.f25985a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f25990d = linearLayout;
        linearLayout.setTag(null);
        this.f25986b.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
