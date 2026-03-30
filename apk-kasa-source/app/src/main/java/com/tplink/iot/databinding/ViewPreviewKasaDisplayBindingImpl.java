package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.hellotp.features.device.camera.livestream.LiveStreamComponentView;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.iot.widget.camerapreview.DisplayViewState;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.RoundImageView;

/* JADX INFO: loaded from: classes4.dex */
public class ViewPreviewKasaDisplayBindingImpl extends ViewPreviewKasaDisplayBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f38777y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final ImageView f38778z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.preview_cover, 7);
        sparseIntArray.put(R.id.live_stream_component_view, 8);
        sparseIntArray.put(R.id.fl_live_container, 9);
        sparseIntArray.put(R.id.live_view, 10);
        sparseIntArray.put(R.id.iv_snapshot, 11);
        sparseIntArray.put(R.id.camera_play_btn, 12);
        sparseIntArray.put(R.id.offline_tag, 13);
        sparseIntArray.put(R.id.camera_offline_mask, 14);
        sparseIntArray.put(R.id.device_info, 15);
        sparseIntArray.put(R.id.progress_indicator, 16);
    }

    public ViewPreviewKasaDisplayBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, B, H));
    }

    private boolean f(MutableLiveData<DisplayViewState> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ViewPreviewKasaDisplayBinding
    public void d(@Nullable Boolean bool) {
        this.f38776x = bool;
        synchronized (this) {
            this.A |= 2;
        }
        notifyPropertyChanged(BR.liveTagVisible);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewPreviewKasaDisplayBinding
    public void e(@Nullable MutableLiveData<DisplayViewState> mutableLiveData) {
        updateLiveDataRegistration(0, mutableLiveData);
        this.f38775w = mutableLiveData;
        synchronized (this) {
            this.A |= 1;
        }
        notifyPropertyChanged(BR.viewState);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ViewPreviewKasaDisplayBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (222 == i11) {
            e((MutableLiveData) obj);
        } else {
            if (127 != i11) {
                return false;
            }
            d((Boolean) obj);
        }
        return true;
    }

    private ViewPreviewKasaDisplayBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (LinearLayout) objArr[6], (RoundImageView) objArr[14], (ImageView) objArr[12], (TextView) objArr[15], (TextView) objArr[4], (FrameLayout) objArr[9], (ImageView) objArr[3], (CameraSnapshotBlurImageView) objArr[11], (LiveStreamComponentView) objArr[8], (TextureView) objArr[10], (TextView) objArr[2], (TextView) objArr[13], (View) objArr[7], (View) objArr[16], (ImageView) objArr[1]);
        this.A = -1L;
        this.f38760a.setTag(null);
        this.f38764e.setTag(null);
        this.f38766g.setTag(null);
        this.f38770p.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f38777y = constraintLayout;
        constraintLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[5];
        this.f38778z = imageView;
        imageView.setTag(null);
        this.f38774v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
