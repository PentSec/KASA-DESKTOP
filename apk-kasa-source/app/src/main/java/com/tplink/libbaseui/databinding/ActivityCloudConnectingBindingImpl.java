package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityCloudConnectingBindingImpl extends ActivityCloudConnectingBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65286k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65287o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f65288g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f65289i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65287o = sparseIntArray;
        sparseIntArray.put(f.img_back, 1);
        sparseIntArray.put(f.ll_content, 2);
        sparseIntArray.put(f.img_device, 3);
        sparseIntArray.put(f.connect_line, 4);
        sparseIntArray.put(f.img_cloud, 5);
        sparseIntArray.put(f.btn_cloud_connect, 6);
    }

    public ActivityCloudConnectingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f65286k, f65287o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65289i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65289i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65289i = 1L;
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

    private ActivityCloudConnectingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[6], (ImageView) objArr[4], (ImageView) objArr[1], (ImageView) objArr[5], (ImageView) objArr[3], (LinearLayout) objArr[2]);
        this.f65289i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f65288g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
