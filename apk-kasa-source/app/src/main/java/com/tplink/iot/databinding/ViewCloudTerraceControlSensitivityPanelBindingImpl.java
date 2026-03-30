package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.view.ipcamera.widget.touchlayout.TouchListenerCardView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewCloudTerraceControlSensitivityPanelBindingImpl extends ViewCloudTerraceControlSensitivityPanelBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38628o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38629p = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private OnStopTrackingTouchImpl f38630i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f38631k;

    public static class OnStopTrackingTouchImpl implements SeekBarBindingAdapter.OnStopTrackingTouch {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SeekBarBindingAdapter.OnStopTrackingTouch f38632a;

        public OnStopTrackingTouchImpl a(SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
            this.f38632a = onStopTrackingTouch;
            if (onStopTrackingTouch == null) {
                return null;
            }
            return this;
        }

        @Override // androidx.databinding.adapters.SeekBarBindingAdapter.OnStopTrackingTouch
        public void onStopTrackingTouch(SeekBar seekBar) {
            this.f38632a.onStopTrackingTouch(seekBar);
        }
    }

    public ViewCloudTerraceControlSensitivityPanelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f38628o, f38629p));
    }

    private boolean f(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f38631k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ViewCloudTerraceControlSensitivityPanelBinding
    public void d(@Nullable LiveData<Integer> liveData) {
        updateLiveDataRegistration(0, liveData);
        this.f38626f = liveData;
        synchronized (this) {
            this.f38631k |= 1;
        }
        notifyPropertyChanged(180);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ViewCloudTerraceControlSensitivityPanelBinding
    public void e(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.f38627g = onStopTrackingTouch;
        synchronized (this) {
            this.f38631k |= 2;
        }
        notifyPropertyChanged(BR.stopTrackingListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int iSafeUnbox;
        int colorFromResource;
        int colorFromResource2;
        OnStopTrackingTouchImpl onStopTrackingTouchImplA;
        synchronized (this) {
            j11 = this.f38631k;
            this.f38631k = 0L;
        }
        LiveData<Integer> liveData = this.f38626f;
        SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch = this.f38627g;
        long j12 = j11 & 5;
        if (j12 != 0) {
            iSafeUnbox = ViewDataBinding.safeUnbox(liveData != null ? liveData.getValue() : null);
            boolean z11 = iSafeUnbox == 50;
            boolean z12 = iSafeUnbox == 0;
            i = iSafeUnbox == 100 ? 1 : 0;
            if (j12 != 0) {
                j11 |= z11 ? 64L : 32L;
            }
            if ((j11 & 5) != 0) {
                j11 |= z12 ? 16L : 8L;
            }
            if ((j11 & 5) != 0) {
                j11 |= i != 0 ? 256L : 128L;
            }
            colorFromResource2 = z11 ? ViewDataBinding.getColorFromResource(this.f38625e, R.color.common_iot_main_blue) : ViewDataBinding.getColorFromResource(this.f38625e, R.color.common_iot_light_gray);
            int colorFromResource3 = z12 ? ViewDataBinding.getColorFromResource(this.f38624d, R.color.common_iot_main_blue) : ViewDataBinding.getColorFromResource(this.f38624d, R.color.common_iot_light_gray);
            colorFromResource = i != 0 ? ViewDataBinding.getColorFromResource(this.f38623c, R.color.common_iot_main_blue) : ViewDataBinding.getColorFromResource(this.f38623c, R.color.common_iot_light_gray);
            i = colorFromResource3;
        } else {
            iSafeUnbox = 0;
            colorFromResource = 0;
            colorFromResource2 = 0;
        }
        long j13 = 6 & j11;
        if (j13 == 0 || onStopTrackingTouch == null) {
            onStopTrackingTouchImplA = null;
        } else {
            OnStopTrackingTouchImpl onStopTrackingTouchImpl = this.f38630i;
            if (onStopTrackingTouchImpl == null) {
                onStopTrackingTouchImpl = new OnStopTrackingTouchImpl();
                this.f38630i = onStopTrackingTouchImpl;
            }
            onStopTrackingTouchImplA = onStopTrackingTouchImpl.a(onStopTrackingTouch);
        }
        if ((j11 & 5) != 0) {
            SeekBarBindingAdapter.setProgress(this.f38622b, iSafeUnbox);
            this.f38623c.setTextColor(colorFromResource);
            this.f38624d.setTextColor(i);
            this.f38625e.setTextColor(colorFromResource2);
        }
        if (j13 != 0) {
            SeekBarBindingAdapter.setOnSeekBarChangeListener(this.f38622b, null, onStopTrackingTouchImplA, null, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38631k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38631k = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (180 == i11) {
            d((LiveData) obj);
        } else {
            if (196 != i11) {
                return false;
            }
            e((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        }
        return true;
    }

    private ViewCloudTerraceControlSensitivityPanelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TouchListenerCardView) objArr[0], (SeekBar) objArr[4], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[2]);
        this.f38631k = -1L;
        this.f38621a.setTag(null);
        this.f38622b.setTag(null);
        this.f38623c.setTag(null);
        this.f38624d.setTag(null);
        this.f38625e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
