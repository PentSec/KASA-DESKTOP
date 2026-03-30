package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel;
import com.tplink.iot.widget.NoninteractiveCheckBox;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityHumanDetectionSettingBindingImpl extends ActivityHumanDetectionSettingBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27141q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27142r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27143k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final LinearLayout f27144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f27145p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27142r = sparseIntArray;
        sparseIntArray.put(R.id.iv_md_photo, 4);
        sparseIntArray.put(R.id.rl_sensitivity_v3, 5);
        sparseIntArray.put(R.id.tv_current_human_detect_sensitivity, 6);
        sparseIntArray.put(R.id.seekbar_human_detect_sensitivityV2, 7);
    }

    public ActivityHumanDetectionSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f27141q, f27142r));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27145p |= 1;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27145p |= 4;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27145p |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityHumanDetectionSettingBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27140i = onClickListener;
        synchronized (this) {
            this.f27145p |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityHumanDetectionSettingBinding
    public void e(@Nullable AIDetectionViewModel aIDetectionViewModel) {
        this.f27139g = aIDetectionViewModel;
        synchronized (this) {
            this.f27145p |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            r19 = this;
            r1 = r19
            monitor-enter(r19)
            long r2 = r1.f27145p     // Catch: java.lang.Throwable -> Lbf
            r4 = 0
            r1.f27145p = r4     // Catch: java.lang.Throwable -> Lbf
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lbf
            android.view.View$OnClickListener r0 = r1.f27140i
            com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AIDetectionViewModel r6 = r1.f27139g
            r7 = 55
            long r7 = r7 & r2
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            r8 = 52
            r10 = 51
            r12 = 128(0x80, double:6.3E-322)
            r15 = 0
            if (r7 == 0) goto L6c
            long r16 = r2 & r10
            int r7 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r7 == 0) goto L48
            if (r6 == 0) goto L2b
            androidx.lifecycle.MutableLiveData r16 = r6.g0()
            r14 = r16
            goto L2c
        L2b:
            r14 = 0
        L2c:
            r1.updateLiveDataRegistration(r15, r14)
            if (r14 == 0) goto L38
            java.lang.Object r14 = r14.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            goto L39
        L38:
            r14 = 0
        L39:
            boolean r14 = androidx.databinding.ViewDataBinding.safeUnbox(r14)
            if (r7 == 0) goto L49
            if (r14 == 0) goto L43
            long r2 = r2 | r12
            goto L49
        L43:
            r17 = 64
            long r2 = r2 | r17
            goto L49
        L48:
            r14 = r15
        L49:
            long r17 = r2 & r8
            int r7 = (r17 > r4 ? 1 : (r17 == r4 ? 0 : -1))
            if (r7 == 0) goto L6a
            if (r6 == 0) goto L56
            androidx.lifecycle.MutableLiveData r7 = r6.y0()
            goto L57
        L56:
            r7 = 0
        L57:
            r15 = 2
            r1.updateLiveDataRegistration(r15, r7)
            if (r7 == 0) goto L64
            java.lang.Object r7 = r7.getValue()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            goto L65
        L64:
            r7 = 0
        L65:
            boolean r7 = androidx.databinding.ViewDataBinding.safeUnbox(r7)
            goto L6e
        L6a:
            r7 = 0
            goto L6e
        L6c:
            r7 = 0
            r14 = 0
        L6e:
            long r12 = r12 & r2
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L86
            if (r6 == 0) goto L7a
            androidx.databinding.ObservableBoolean r6 = r6.getSupportHumanDetectSensitivityRangeTen()
            goto L7b
        L7a:
            r6 = 0
        L7b:
            r12 = 1
            r1.updateRegistration(r12, r6)
            if (r6 == 0) goto L86
            boolean r6 = r6.get()
            goto L87
        L86:
            r6 = 0
        L87:
            long r10 = r10 & r2
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L90
            if (r14 == 0) goto L90
            r15 = r6
            goto L91
        L90:
            r15 = 0
        L91:
            r11 = 49
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto L9d
            com.tplink.iot.widget.NoninteractiveCheckBox r6 = r1.f27133a
            androidx.databinding.adapters.CompoundButtonBindingAdapter.setChecked(r6, r14)
        L9d:
            r11 = 40
            long r11 = r11 & r2
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 == 0) goto La9
            com.tplink.iot.widget.NoninteractiveCheckBox r6 = r1.f27133a
            r6.setOnClickListener(r0)
        La9:
            long r2 = r2 & r8
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 == 0) goto Lb7
            com.tplink.libbaseui.base.widget.CameraLoadingView r0 = r1.f27135c
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r7)
            vv.b.V(r0, r2)
        Lb7:
            if (r10 == 0) goto Lbe
            android.widget.LinearLayout r0 = r1.f27144o
            vv.b.f0(r0, r15)
        Lbe:
            return
        Lbf:
            r0 = move-exception
            monitor-exit(r19)     // Catch: java.lang.Throwable -> Lbf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityHumanDetectionSettingBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27145p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27145p = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return h((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((AIDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityHumanDetectionSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (NoninteractiveCheckBox) objArr[1], (ImageView) objArr[4], (CameraLoadingView) objArr[3], (RelativeLayout) objArr[5], (SmoothSeekbar) objArr[7], (TextView) objArr[6]);
        this.f27145p = -1L;
        this.f27133a.setTag(null);
        this.f27135c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f27143k = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.f27144o = linearLayout2;
        linearLayout2.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
