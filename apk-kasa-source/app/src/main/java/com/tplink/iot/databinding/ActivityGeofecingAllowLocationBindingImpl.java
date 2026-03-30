package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityGeofecingAllowLocationBindingImpl extends ActivityGeofecingAllowLocationBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26922k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26923o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f26924g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f26925i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26923o = sparseIntArray;
        sparseIntArray.put(R.id.svg_image_view, 1);
        sparseIntArray.put(R.id.image_nav_back, 2);
        sparseIntArray.put(R.id.text_title, 3);
        sparseIntArray.put(R.id.text_subtitle, 4);
        sparseIntArray.put(R.id.view_stub_content, 5);
        sparseIntArray.put(R.id.button_allow, 6);
    }

    public ActivityGeofecingAllowLocationBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f26922k, f26923o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26925i = 0L;
        }
        if (this.f26921f.getBinding() != null) {
            ViewDataBinding.executeBindingsOn(this.f26921f.getBinding());
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26925i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26925i = 1L;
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

    private ActivityGeofecingAllowLocationBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextViewPlus) objArr[6], (ImageView) objArr[2], (AppSVGImageView) objArr[1], (TextViewPlus) objArr[4], (TextViewPlus) objArr[3], new ViewStubProxy((ViewStub) objArr[5]));
        this.f26925i = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f26924g = constraintLayout;
        constraintLayout.setTag(null);
        this.f26921f.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
