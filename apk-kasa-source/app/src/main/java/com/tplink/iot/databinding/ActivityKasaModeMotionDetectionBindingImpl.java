package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.viewport.ViewPortLayout;
import com.tplink.iot.viewmodel.ipcamera.play.kasa.KasaModeMotionDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityKasaModeMotionDetectionBindingImpl extends ActivityKasaModeMotionDetectionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts X = null;

    @Nullable
    private static final SparseIntArray Y;

    @NonNull
    private final LinearLayout Q;
    private long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Y = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 7);
        sparseIntArray.put(R.id.title, 8);
        sparseIntArray.put(R.id.iv_md_photo, 9);
        sparseIntArray.put(R.id.ll_video_tampering, 10);
        sparseIntArray.put(R.id.video_motion_switch, 11);
        sparseIntArray.put(R.id.layout_motion_content, 12);
        sparseIntArray.put(R.id.sensitivity_text, 13);
        sparseIntArray.put(R.id.tv_current_motion_sensitivity, 14);
        sparseIntArray.put(R.id.seekbar_motion_sensitivityV2, 15);
        sparseIntArray.put(R.id.motion_seekbar_divider, 16);
        sparseIntArray.put(R.id.tv_sensitivity_hint, 17);
        sparseIntArray.put(R.id.motion_seekbar_hint_divider, 18);
        sparseIntArray.put(R.id.ll_region_edit, 19);
        sparseIntArray.put(R.id.setting_md_region_setting_entrance_layout, 20);
        sparseIntArray.put(R.id.setting_area_container, 21);
        sparseIntArray.put(R.id.iv_snapshot, 22);
        sparseIntArray.put(R.id.layout_viewport, 23);
        sparseIntArray.put(R.id.tv__activity_zone_hint, 24);
    }

    public ActivityKasaModeMotionDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 25, X, Y));
    }

    private boolean f(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.W |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityKasaModeMotionDetectionBinding
    public void d(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.P = onStopTrackingTouch;
        synchronized (this) {
            this.W |= 4;
        }
        notifyPropertyChanged(BR.stopTrackingListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityKasaModeMotionDetectionBinding
    public void e(@Nullable KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel) {
        this.M = kasaModeMotionDetectionViewModel;
        synchronized (this) {
            this.W |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int iSafeUnbox;
        boolean z11;
        int colorFromResource;
        int colorFromResource2;
        int colorFromResource3;
        boolean z12;
        boolean z13;
        synchronized (this) {
            j11 = this.W;
            this.W = 0L;
        }
        SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch = this.P;
        KasaModeMotionDetectionViewModel kasaModeMotionDetectionViewModel = this.M;
        if ((27 & j11) != 0) {
            if ((j11 & 25) != 0) {
                ObservableBoolean observableBoolean = kasaModeMotionDetectionViewModel != null ? kasaModeMotionDetectionViewModel.f59581e : null;
                updateRegistration(0, observableBoolean);
                z11 = observableBoolean != null ? observableBoolean.get() : false;
                z13 = !z11;
            } else {
                z11 = false;
                z13 = false;
            }
            long j12 = j11 & 26;
            if (j12 != 0) {
                ObservableInt observableInt = kasaModeMotionDetectionViewModel != null ? kasaModeMotionDetectionViewModel.f59579c : null;
                updateRegistration(1, observableInt);
                int i11 = observableInt != null ? observableInt.get() : 0;
                boolean z14 = i11 == 60;
                boolean z15 = i11 == 0;
                boolean z16 = i11 == 30;
                iSafeUnbox = ViewDataBinding.safeUnbox(Integer.valueOf(i11));
                if (j12 != 0) {
                    j11 |= z14 ? PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID : 512L;
                }
                if ((j11 & 26) != 0) {
                    j11 |= z15 ? 256L : 128L;
                }
                if ((j11 & 26) != 0) {
                    j11 |= z16 ? 64L : 32L;
                }
                TextView textView = this.f27464s;
                colorFromResource3 = z14 ? ViewDataBinding.getColorFromResource(textView, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView, R.color.transparent_grey);
                TextView textView2 = this.f27465v;
                colorFromResource = z15 ? ViewDataBinding.getColorFromResource(textView2, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView2, R.color.transparent_grey);
                colorFromResource2 = z16 ? ViewDataBinding.getColorFromResource(this.f27466w, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(this.f27466w, R.color.transparent_grey);
                z12 = z13;
            } else {
                z12 = z13;
                iSafeUnbox = 0;
                colorFromResource = 0;
                colorFromResource2 = 0;
                colorFromResource3 = 0;
            }
        } else {
            iSafeUnbox = 0;
            z11 = false;
            colorFromResource = 0;
            colorFromResource2 = 0;
            colorFromResource3 = 0;
            z12 = false;
        }
        if ((25 & j11) != 0) {
            b.f0(this.f27460o, z12);
            b.f0(this.f27461p, z11);
        }
        if ((16 & j11) != 0) {
            this.f27463r.setMax(60);
        }
        if ((26 & j11) != 0) {
            SeekBarBindingAdapter.setProgress(this.f27463r, iSafeUnbox);
            this.f27464s.setTextColor(colorFromResource3);
            this.f27465v.setTextColor(colorFromResource);
            this.f27466w.setTextColor(colorFromResource2);
        }
        if ((j11 & 20) != 0) {
            SeekBarBindingAdapter.setOnSeekBarChangeListener(this.f27463r, null, onStopTrackingTouch, null, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.W != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.W = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return f((ObservableInt) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (196 == i11) {
            d((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((KasaModeMotionDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityKasaModeMotionDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[9], (ImageView) objArr[22], (ConstraintLayout) objArr[12], (ViewPortLayout) objArr[23], (LinearLayout) objArr[19], (LinearLayout) objArr[10], (View) objArr[16], (View) objArr[18], (Toolbar) objArr[7], (RelativeLayout) objArr[1], (RelativeLayout) objArr[6], (SmoothSeekbar) objArr[15], (SeekBar) objArr[5], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[13], (ConstraintLayout) objArr[21], (LinearLayout) objArr[20], (TextView) objArr[8], (TextView) objArr[24], (TextView) objArr[14], (TextView) objArr[17], (CheckBox) objArr[11]);
        this.W = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.Q = linearLayout;
        linearLayout.setTag(null);
        this.f27460o.setTag(null);
        this.f27461p.setTag(null);
        this.f27463r.setTag(null);
        this.f27464s.setTag(null);
        this.f27465v.setTag(null);
        this.f27466w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
