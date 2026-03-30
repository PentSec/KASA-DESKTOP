package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.widget.camerapreview.PreviewDisplayView;
import com.tplink.iot.widget.camerapreview.b0;
import com.tplink.libbaseui.base.widget.RoundImageView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraPreviewRatio43BindingImpl extends ItemCameraPreviewRatio43Binding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36193g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36194i = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f36196f;

    public ItemCameraPreviewRatio43BindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36193g, f36194i));
    }

    public void d(@Nullable String str) {
        this.f36191c = str;
        synchronized (this) {
            this.f36196f |= 1;
        }
        notifyPropertyChanged(12);
        super.requestRebind();
    }

    public void e(@Nullable CameraPreviewInfo cameraPreviewInfo) {
        this.f36192d = cameraPreviewInfo;
        synchronized (this) {
            this.f36196f |= 2;
        }
        notifyPropertyChanged(15);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36196f;
            this.f36196f = 0L;
        }
        String str = this.f36191c;
        CameraPreviewInfo cameraPreviewInfo = this.f36192d;
        long j12 = 5 & j11;
        long j13 = j11 & 6;
        String imageUrl = (j13 == 0 || cameraPreviewInfo == null) ? null : cameraPreviewInfo.getImageUrl();
        if (j13 != 0) {
            b.N(this.f36189a, imageUrl, false);
            b0.b(this.f36190b, cameraPreviewInfo);
        }
        if (j12 != 0) {
            b0.a(this.f36190b, str);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36196f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36196f = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (12 == i11) {
            d((String) obj);
        } else {
            if (15 != i11) {
                return false;
            }
            e((CameraPreviewInfo) obj);
        }
        return true;
    }

    private ItemCameraPreviewRatio43BindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[1], (PreviewDisplayView) objArr[2]);
        this.f36196f = -1L;
        this.f36189a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36195e = constraintLayout;
        constraintLayout.setTag(null);
        this.f36190b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
