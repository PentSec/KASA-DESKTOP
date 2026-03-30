package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.view.ipcamera.preview.CameraPreviewInfo;
import com.tplink.iot.view.ipcamera.preview.KasaPreviewDisplayView;
import com.tplink.iot.view.ipcamera.preview.v0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public class ItemKasaCameraPreviewBindingImpl extends ItemKasaCameraPreviewBinding {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36393f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36394g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f36396e;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36394g = sparseIntArray;
        sparseIntArray.put(R.id.defaultBgImageView, 2);
    }

    public ItemKasaCameraPreviewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36393f, f36394g));
    }

    @Override // com.tplink.iot.databinding.ItemKasaCameraPreviewBinding
    public void d(@Nullable CameraPreviewInfo cameraPreviewInfo) {
        this.f36392c = cameraPreviewInfo;
        synchronized (this) {
            this.f36396e |= 1;
        }
        notifyPropertyChanged(15);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36396e;
            this.f36396e = 0L;
        }
        CameraPreviewInfo cameraPreviewInfo = this.f36392c;
        if ((j11 & 3) != 0) {
            v0.a(this.f36391b, cameraPreviewInfo);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36396e != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36396e = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (15 != i11) {
            return false;
        }
        d((CameraPreviewInfo) obj);
        return true;
    }

    private ItemKasaCameraPreviewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[2], (KasaPreviewDisplayView) objArr[1]);
        this.f36396e = -1L;
        this.f36391b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36395d = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
