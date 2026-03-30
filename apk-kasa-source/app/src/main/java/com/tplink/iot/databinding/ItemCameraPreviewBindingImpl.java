package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.widget.camerapreview.PreviewDisplayView;
import com.tplink.iot.widget.camerapreview.b0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.RoundImageView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraPreviewBindingImpl extends ItemCameraPreviewBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36185i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36186k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36188g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36186k = sparseIntArray;
        sparseIntArray.put(R.id.video_container, 3);
    }

    public ItemCameraPreviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36185i, f36186k));
    }

    @Override // com.tplink.iot.databinding.ItemCameraPreviewBinding
    public void e(@Nullable String str) {
        this.f36183d = str;
        synchronized (this) {
            this.f36188g |= 1;
        }
        notifyPropertyChanged(12);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36188g;
            this.f36188g = 0L;
        }
        String str = this.f36183d;
        CameraPreviewInfo cameraPreviewInfo = this.f36184e;
        long j12 = 5 & j11;
        long j13 = j11 & 6;
        String imageUrl = (j13 == 0 || cameraPreviewInfo == null) ? null : cameraPreviewInfo.getImageUrl();
        if (j13 != 0) {
            b.N(this.f36180a, imageUrl, false);
            b0.b(this.f36181b, cameraPreviewInfo);
        }
        if (j12 != 0) {
            b0.a(this.f36181b, str);
        }
    }

    @Override // com.tplink.iot.databinding.ItemCameraPreviewBinding
    public void f(@Nullable CameraPreviewInfo cameraPreviewInfo) {
        this.f36184e = cameraPreviewInfo;
        synchronized (this) {
            this.f36188g |= 2;
        }
        notifyPropertyChanged(15);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36188g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36188g = 4L;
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
            e((String) obj);
        } else {
            if (15 != i11) {
                return false;
            }
            f((CameraPreviewInfo) obj);
        }
        return true;
    }

    private ItemCameraPreviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[1], (PreviewDisplayView) objArr[2], (FrameLayout) objArr[3]);
        this.f36188g = -1L;
        this.f36180a.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36187f = constraintLayout;
        constraintLayout.setTag(null);
        this.f36181b.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
