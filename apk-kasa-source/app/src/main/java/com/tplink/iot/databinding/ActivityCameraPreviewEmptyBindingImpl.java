package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraPreviewEmptyBindingImpl extends ActivityCameraPreviewEmptyBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26130i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26131k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f26133g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26131k = sparseIntArray;
        sparseIntArray.put(R.id.camera_preview_iac, 1);
        sparseIntArray.put(R.id.camera_preview_empty_image, 2);
        sparseIntArray.put(R.id.camera_preview_empty, 3);
        sparseIntArray.put(R.id.camera_preview_empty_hint, 4);
        sparseIntArray.put(R.id.camera_preview_add_device, 5);
    }

    public ActivityCameraPreviewEmptyBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f26130i, f26131k));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f26133g = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26133g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26133g = 1L;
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

    private ActivityCameraPreviewEmptyBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[5], (TextView) objArr[3], (TextView) objArr[4], (PAGView) objArr[2], (LinearLayout) objArr[1]);
        this.f26133g = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26132f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
