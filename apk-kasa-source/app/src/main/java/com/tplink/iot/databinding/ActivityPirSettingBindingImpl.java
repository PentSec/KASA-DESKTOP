package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel;
import com.tplink.iot.widget.PirRangeView;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPirSettingBindingImpl extends ActivityPirSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts M = null;

    @Nullable
    private static final SparseIntArray P;

    @NonNull
    private final ConstraintLayout I;
    private long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.ll_pir_img, 8);
        sparseIntArray.put(R.id.tv_detection_area_hint, 9);
        sparseIntArray.put(R.id.fl_detection_range_view, 10);
        sparseIntArray.put(R.id.ll_wakeup_option, 11);
        sparseIntArray.put(R.id.wakeup_setting_divider, 12);
        sparseIntArray.put(R.id.tv_detect_wakeup_option, 13);
        sparseIntArray.put(R.id.tv_doorbell_wakeup_option, 14);
        sparseIntArray.put(R.id.ll_sensitivity, 15);
        sparseIntArray.put(R.id.tv_sensitivity_title, 16);
        sparseIntArray.put(R.id.rl_sensitivity, 17);
        sparseIntArray.put(R.id.tv_current_sensitivity, 18);
        sparseIntArray.put(R.id.seekbar_sensitivity, 19);
        sparseIntArray.put(R.id.tv_sensitivity_desc, 20);
    }

    public ActivityPirSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, M, P));
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 2;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityPirSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.H = onClickListener;
        synchronized (this) {
            this.L |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityPirSettingBinding
    public void e(@Nullable PirSettingViewModel pirSettingViewModel) {
        this.B = pirSettingViewModel;
        synchronized (this) {
            this.L |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r21 = this;
            r1 = r21
            monitor-enter(r21)
            long r2 = r1.L     // Catch: java.lang.Throwable -> Lb8
            r4 = 0
            r1.L = r4     // Catch: java.lang.Throwable -> Lb8
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lb8
            android.view.View$OnClickListener r0 = r1.H
            com.tplink.iot.viewmodel.ipcamera.setting.pir.PirSettingViewModel r6 = r1.B
            r7 = 40
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 55
            long r8 = r8 & r2
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r9 = 52
            r11 = 49
            r13 = 50
            r15 = 0
            if (r8 == 0) goto L78
            long r16 = r2 & r11
            int r8 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            r16 = 0
            if (r8 == 0) goto L3c
            if (r6 == 0) goto L30
            androidx.databinding.ObservableBoolean r8 = r6.getDoorbellWakeUp()
            goto L32
        L30:
            r8 = r16
        L32:
            r1.updateRegistration(r15, r8)
            if (r8 == 0) goto L3c
            boolean r8 = r8.get()
            goto L3d
        L3c:
            r8 = r15
        L3d:
            long r17 = r2 & r13
            int r17 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r17 == 0) goto L59
            if (r6 == 0) goto L4c
            androidx.databinding.ObservableBoolean r17 = r6.getDetectionWakeUp()
            r15 = r17
            goto L4e
        L4c:
            r15 = r16
        L4e:
            r11 = 1
            r1.updateRegistration(r11, r15)
            if (r15 == 0) goto L59
            boolean r11 = r15.get()
            goto L5a
        L59:
            r11 = 0
        L5a:
            long r19 = r2 & r9
            int r12 = (r19 > r4 ? 1 : (r19 == r4 ? 0 : -1))
            if (r12 == 0) goto L76
            if (r6 == 0) goto L66
            androidx.databinding.ObservableBoolean r16 = r6.getIsLoading()
        L66:
            r6 = r16
            r12 = 2
            r1.updateRegistration(r12, r6)
            if (r6 == 0) goto L76
            boolean r15 = r6.get()
            r17 = r15
            r15 = r11
            goto L7c
        L76:
            r15 = r11
            goto L7a
        L78:
            r8 = 0
            r15 = 0
        L7a:
            r17 = 0
        L7c:
            long r11 = r2 & r13
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L8c
            android.widget.ImageView r6 = r1.f28704b
            vv.b.f0(r6, r15)
            android.widget.TextView r6 = r1.f28715r
            vv.b.f0(r6, r15)
        L8c:
            r11 = 49
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L9d
            android.widget.ImageView r6 = r1.f28705c
            vv.b.f0(r6, r8)
            android.widget.TextView r6 = r1.f28718w
            vv.b.f0(r6, r8)
        L9d:
            long r2 = r2 & r9
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto Lab
            com.tplink.libbaseui.base.widget.CameraLoadingView r2 = r1.f28706d
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r17)
            vv.b.V(r2, r3)
        Lab:
            if (r7 == 0) goto Lb7
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f28707e
            r2.setOnClickListener(r0)
            androidx.constraintlayout.widget.ConstraintLayout r2 = r1.f28708f
            r2.setOnClickListener(r0)
        Lb7:
            return
        Lb8:
            r0 = move-exception
            monitor-exit(r21)     // Catch: java.lang.Throwable -> Lb8
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityPirSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.L != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.L = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return f((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((PirSettingViewModel) obj);
        }
        return true;
    }

    private ActivityPirSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (PirRangeView) objArr[10], (ImageView) objArr[2], (ImageView) objArr[5], (CameraLoadingView) objArr[7], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[4], (LinearLayout) objArr[8], (LinearLayout) objArr[15], (LinearLayout) objArr[11], (RelativeLayout) objArr[17], (SmoothSeekbar) objArr[19], (TextView) objArr[18], (TextView) objArr[3], (TextView) objArr[13], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[14], (TextView) objArr[20], (TextView) objArr[16], (TextView) objArr[12]);
        this.L = -1L;
        this.f28704b.setTag(null);
        this.f28705c.setTag(null);
        this.f28706d.setTag(null);
        this.f28707e.setTag(null);
        this.f28708f.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        this.f28715r.setTag(null);
        this.f28718w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
