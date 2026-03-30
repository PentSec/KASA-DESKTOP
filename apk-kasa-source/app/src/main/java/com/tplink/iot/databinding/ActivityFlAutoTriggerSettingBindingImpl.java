package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.tabs.TabLayout;
import com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel;
import com.tplink.iot.widget.BrightnessWhiteSeekBar;
import com.tplink.iot.widget.FloodLightDetectionRangeView;
import com.tplink.iot.widget.viewgroup.AutoWrapLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityFlAutoTriggerSettingBindingImpl extends ActivityFlAutoTriggerSettingBinding {

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26804p1 = null;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26805v1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f26806b1;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private long f26807i1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26805v1 = sparseIntArray;
        sparseIntArray.put(R.id.tv_detection_area_hint, 4);
        sparseIntArray.put(R.id.text_motion_detection_area, 5);
        sparseIntArray.put(R.id.text_image_detection_area, 6);
        sparseIntArray.put(R.id.fl_detection_range_view, 7);
        sparseIntArray.put(R.id.tab_layout, 8);
        sparseIntArray.put(R.id.tv_pir_move_detection_trigger_area, 9);
        sparseIntArray.put(R.id.layout_area_select, 10);
        sparseIntArray.put(R.id.trigger_left_area, 11);
        sparseIntArray.put(R.id.img_check_select_left, 12);
        sparseIntArray.put(R.id.tv_left_text, 13);
        sparseIntArray.put(R.id.trigger_front_area, 14);
        sparseIntArray.put(R.id.img_check_select_front, 15);
        sparseIntArray.put(R.id.tv_front_text, 16);
        sparseIntArray.put(R.id.trigger_right_area, 17);
        sparseIntArray.put(R.id.img_check_select_right, 18);
        sparseIntArray.put(R.id.tv_right_text, 19);
        sparseIntArray.put(R.id.tv_detection_pir_sensitivity, 20);
        sparseIntArray.put(R.id.seekbar_sensitivity, 21);
        sparseIntArray.put(R.id.tv_sensitivity_distance, 22);
        sparseIntArray.put(R.id.sensor_group, 23);
        sparseIntArray.put(R.id.camera_group, 24);
        sparseIntArray.put(R.id.tv_image_detect_switch, 25);
        sparseIntArray.put(R.id.view_line_divider, 26);
        sparseIntArray.put(R.id.detection_types, 27);
        sparseIntArray.put(R.id.tv_detection_type, 28);
        sparseIntArray.put(R.id.ll_detections_icon, 29);
        sparseIntArray.put(R.id.iv_more, 30);
    }

    public ActivityFlAutoTriggerSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 31, f26804p1, f26805v1));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26807i1 |= 1;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26807i1 |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.Z = onClickListener;
        synchronized (this) {
            this.f26807i1 |= 4;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBinding
    public void e(@Nullable FloodLightAutoTriggerViewModel floodLightAutoTriggerViewModel) {
        this.f26795p0 = floodLightAutoTriggerViewModel;
        synchronized (this) {
            this.f26807i1 |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r17 = this;
            r1 = r17
            monitor-enter(r17)
            long r2 = r1.f26807i1     // Catch: java.lang.Throwable -> L7a
            r4 = 0
            r1.f26807i1 = r4     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L7a
            android.view.View$OnClickListener r0 = r1.Z
            com.tplink.iot.viewmodel.ipcamera.setting.floodlight.FloodLightAutoTriggerViewModel r6 = r1.f26795p0
            r7 = 20
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 27
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 26
            r11 = 25
            r13 = 0
            if (r8 == 0) goto L58
            long r14 = r2 & r11
            int r8 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            r14 = 0
            if (r8 == 0) goto L38
            if (r6 == 0) goto L2d
            androidx.databinding.ObservableBoolean r8 = r6.getImageDetectionChecked()
            goto L2e
        L2d:
            r8 = r14
        L2e:
            r1.updateRegistration(r13, r8)
            if (r8 == 0) goto L38
            boolean r8 = r8.get()
            goto L39
        L38:
            r8 = r13
        L39:
            long r15 = r2 & r9
            int r15 = (r15 > r4 ? 1 : (r15 == r4 ? 0 : -1))
            if (r15 == 0) goto L59
            if (r6 == 0) goto L45
            androidx.databinding.ObservableBoolean r14 = r6.getIsLoading()
        L45:
            r6 = 1
            r1.updateRegistration(r6, r14)
            if (r14 == 0) goto L4f
            boolean r13 = r14.get()
        L4f:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r13)
            boolean r13 = androidx.databinding.ViewDataBinding.safeUnbox(r6)
            goto L59
        L58:
            r8 = r13
        L59:
            if (r7 == 0) goto L60
            android.widget.ImageView r6 = r1.f26787d
            r6.setOnClickListener(r0)
        L60:
            long r6 = r2 & r9
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 == 0) goto L6f
            com.tplink.libbaseui.base.widget.CameraLoadingView r0 = r1.f26793o
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r13)
            vv.b.V(r0, r6)
        L6f:
            long r2 = r2 & r11
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto L79
            com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat r0 = r1.f26798s
            androidx.databinding.adapters.CompoundButtonBindingAdapter.setChecked(r0, r8)
        L79:
            return
        L7a:
            r0 = move-exception
            monitor-exit(r17)     // Catch: java.lang.Throwable -> L7a
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityFlAutoTriggerSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26807i1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26807i1 = 16L;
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
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((FloodLightAutoTriggerViewModel) obj);
        }
        return true;
    }

    private ActivityFlAutoTriggerSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Group) objArr[24], (ConstraintLayout) objArr[27], (FloodLightDetectionRangeView) objArr[7], (ImageView) objArr[1], (ImageView) objArr[15], (ImageView) objArr[12], (ImageView) objArr[18], (ImageView) objArr[30], (AutoWrapLayout) objArr[10], (CameraLoadingView) objArr[3], (ImageView) objArr[29], (BrightnessWhiteSeekBar) objArr[21], (Group) objArr[23], (TPSwitchCompat) objArr[2], (TabLayout) objArr[8], (TextView) objArr[6], (TextView) objArr[5], (RelativeLayout) objArr[14], (RelativeLayout) objArr[11], (RelativeLayout) objArr[17], (TextView) objArr[4], (TextView) objArr[20], (TextView) objArr[28], (TextView) objArr[16], (TextView) objArr[25], (TextView) objArr[13], (TextView) objArr[9], (TextView) objArr[19], (TextView) objArr[22], (View) objArr[26]);
        this.f26807i1 = -1L;
        this.f26787d.setTag(null);
        this.f26793o.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f26806b1 = relativeLayout;
        relativeLayout.setTag(null);
        this.f26798s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
