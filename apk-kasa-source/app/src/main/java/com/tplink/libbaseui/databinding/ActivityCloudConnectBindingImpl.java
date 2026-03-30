package com.tplink.libbaseui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;
import rz.f;

/* JADX INFO: loaded from: classes6.dex */
public class ActivityCloudConnectBindingImpl extends ActivityCloudConnectBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f65263k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f65264o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f65265g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f65266i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f65264o = sparseIntArray;
        sparseIntArray.put(f.img_back, 1);
        sparseIntArray.put(f.ll_content, 2);
        sparseIntArray.put(f.tv_tip2, 3);
        sparseIntArray.put(f.tv_error_code, 4);
        sparseIntArray.put(f.btn_cloud_connect, 5);
        sparseIntArray.put(f.tv_contact_us, 6);
    }

    public ActivityCloudConnectBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f65263k, f65264o));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f65266i = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f65266i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f65266i = 1L;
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

    private ActivityCloudConnectBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TPRefreshableButton2) objArr[5], (ImageView) objArr[1], (LinearLayout) objArr[2], (TextView) objArr[6], (TextView) objArr[4], (PointTextView) objArr[3]);
        this.f65266i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f65265g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
