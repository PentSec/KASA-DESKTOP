package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.tplink.iot.devices.camerahub.viewmodel.CameraHubDetailViewModel;
import com.tplink.iot.widget.DiffuseViewV2;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutCameraHubDetailContentBindingImpl extends LayoutCameraHubDetailContentBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36907w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36908x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final FrameLayout f36909s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f36910v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36908x = sparseIntArray;
        sparseIntArray.put(R.id.diffuse_view, 10);
        sparseIntArray.put(R.id.iv_alarm_type, 11);
    }

    public LayoutCameraHubDetailContentBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 12, f36907w, f36908x));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36910v |= 1;
        }
        return true;
    }

    private boolean h(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36910v |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutCameraHubDetailContentBinding
    public void d(@Nullable CameraHubDetailViewModel cameraHubDetailViewModel) {
        this.f36905q = cameraHubDetailViewModel;
        synchronized (this) {
            this.f36910v |= 4;
        }
        notifyPropertyChanged(35);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutCameraHubDetailContentBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f36906r = onClickListener;
        synchronized (this) {
            this.f36910v |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutCameraHubDetailContentBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36910v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36910v = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (35 == i11) {
            d((CameraHubDetailViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private LayoutCameraHubDetailContentBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (DiffuseViewV2) objArr[10], (FrameLayout) objArr[1], (ImageView) objArr[11], (ImageView) objArr[3], (ImageView) objArr[2], (ImageView) objArr[4], (LottieAnimationView) objArr[5], (LinearLayout) objArr[8], (TextView) objArr[7], (TextView) objArr[9], (TextView) objArr[6]);
        this.f36910v = -1L;
        this.f36895b.setTag(null);
        this.f36897d.setTag(null);
        this.f36898e.setTag(null);
        this.f36899f.setTag(null);
        this.f36900g.setTag(null);
        this.f36901i.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArr[0];
        this.f36909s = frameLayout;
        frameLayout.setTag(null);
        this.f36902k.setTag(null);
        this.f36903o.setTag(null);
        this.f36904p.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
