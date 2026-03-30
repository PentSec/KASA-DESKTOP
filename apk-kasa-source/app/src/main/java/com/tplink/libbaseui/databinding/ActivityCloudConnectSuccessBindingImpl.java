package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityCloudConnectSuccessBindingImpl extends ActivityCloudConnectSuccessBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65276g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65277i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final LinearLayout f65278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f65279f;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65277i = sparseIntArray;
        sparseIntArray.put(f.img_back, 1);
        sparseIntArray.put(f.ll_content, 2);
        sparseIntArray.put(f.iv_connect_cloud_success, 3);
        sparseIntArray.put(f.btn_done, 4);
    }

    public ActivityCloudConnectSuccessBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f65276g, f65277i));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65279f = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65279f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65279f = 1L;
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

    private ActivityCloudConnectSuccessBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[4], (ImageView) objArr[1], (ImageView) objArr[3], (LinearLayout) objArr[2]);
        this.f65279f = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f65278e = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
