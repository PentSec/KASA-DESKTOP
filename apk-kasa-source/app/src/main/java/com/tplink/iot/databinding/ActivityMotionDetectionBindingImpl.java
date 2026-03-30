package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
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
import com.tplink.iot.viewmodel.ipcamera.setting.MotionDetectionViewModel;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityMotionDetectionBindingImpl extends ActivityMotionDetectionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Z = null;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28348p0;

    @NonNull
    private final LinearLayout X;
    private long Y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28348p0 = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 7);
        sparseIntArray.put(R.id.title, 8);
        sparseIntArray.put(R.id.iv_md_photo, 9);
        sparseIntArray.put(R.id.ll_video_tampering, 10);
        sparseIntArray.put(R.id.video_motion_switch, 11);
        sparseIntArray.put(R.id.motion_switch_divider, 12);
        sparseIntArray.put(R.id.tv_motion_switch, 13);
        sparseIntArray.put(R.id.layout_motion_content, 14);
        sparseIntArray.put(R.id.sensitivity_text, 15);
        sparseIntArray.put(R.id.tv_current_motion_sensitivity, 16);
        sparseIntArray.put(R.id.seekbar_motion_sensitivityV2, 17);
        sparseIntArray.put(R.id.motion_seekbar_divider, 18);
        sparseIntArray.put(R.id.tv_sensitivity_hint, 19);
        sparseIntArray.put(R.id.motion_seekbar_hint_divider, 20);
        sparseIntArray.put(R.id.ll_region_edit, 21);
        sparseIntArray.put(R.id.setting_md_region_setting_entrance_layout, 22);
        sparseIntArray.put(R.id.setting_area_container, 23);
        sparseIntArray.put(R.id.setting_cover_iv, 24);
        sparseIntArray.put(R.id.no_preview_note, 25);
        sparseIntArray.put(R.id.tv__activity_zone_hint, 26);
    }

    public ActivityMotionDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 27, Z, f28348p0));
    }

    private boolean f(ObservableInt observableInt, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Y |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityMotionDetectionBinding
    public void d(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.W = onStopTrackingTouch;
        synchronized (this) {
            this.Y |= 4;
        }
        notifyPropertyChanged(BR.stopTrackingListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityMotionDetectionBinding
    public void e(@Nullable MotionDetectionViewModel motionDetectionViewModel) {
        this.Q = motionDetectionViewModel;
        synchronized (this) {
            this.Y |= 8;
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
            j11 = this.Y;
            this.Y = 0L;
        }
        SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch = this.W;
        MotionDetectionViewModel motionDetectionViewModel = this.Q;
        if ((27 & j11) != 0) {
            if ((j11 & 25) != 0) {
                ObservableBoolean observableBoolean = motionDetectionViewModel != null ? motionDetectionViewModel.f60141q : null;
                updateRegistration(0, observableBoolean);
                z11 = observableBoolean != null ? observableBoolean.get() : false;
                z13 = !z11;
            } else {
                z11 = false;
                z13 = false;
            }
            long j12 = j11 & 26;
            if (j12 != 0) {
                ObservableInt observableInt = motionDetectionViewModel != null ? motionDetectionViewModel.f60133d : null;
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
                TextView textView = this.f28342s;
                colorFromResource3 = z14 ? ViewDataBinding.getColorFromResource(textView, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView, R.color.transparent_grey);
                TextView textView2 = this.f28343v;
                colorFromResource = z15 ? ViewDataBinding.getColorFromResource(textView2, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(textView2, R.color.transparent_grey);
                colorFromResource2 = z16 ? ViewDataBinding.getColorFromResource(this.f28344w, R.color.common_iot_dark_black) : ViewDataBinding.getColorFromResource(this.f28344w, R.color.transparent_grey);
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
            b.f0(this.f28338o, z12);
            b.f0(this.f28339p, z11);
        }
        if ((16 & j11) != 0) {
            this.f28341r.setMax(60);
        }
        if ((26 & j11) != 0) {
            SeekBarBindingAdapter.setProgress(this.f28341r, iSafeUnbox);
            this.f28342s.setTextColor(colorFromResource3);
            this.f28343v.setTextColor(colorFromResource);
            this.f28344w.setTextColor(colorFromResource2);
        }
        if ((j11 & 20) != 0) {
            SeekBarBindingAdapter.setOnSeekBarChangeListener(this.f28341r, null, onStopTrackingTouch, null, null);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Y = 16L;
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
            e((MotionDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityMotionDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[9], (ConstraintLayout) objArr[14], (LinearLayout) objArr[21], (LinearLayout) objArr[10], (View) objArr[18], (View) objArr[20], (View) objArr[12], (Toolbar) objArr[7], (TextView) objArr[25], (RelativeLayout) objArr[1], (RelativeLayout) objArr[6], (SmoothSeekbar) objArr[17], (SeekBar) objArr[5], (TextView) objArr[4], (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[15], (FrameLayout) objArr[23], (ImageView) objArr[24], (LinearLayout) objArr[22], (TextView) objArr[8], (TextView) objArr[26], (TextView) objArr[16], (TextView) objArr[13], (TextView) objArr[19], (CheckBox) objArr[11]);
        this.Y = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.X = linearLayout;
        linearLayout.setTag(null);
        this.f28338o.setTag(null);
        this.f28339p.setTag(null);
        this.f28341r.setTag(null);
        this.f28342s.setTag(null);
        this.f28343v.setTag(null);
        this.f28344w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
