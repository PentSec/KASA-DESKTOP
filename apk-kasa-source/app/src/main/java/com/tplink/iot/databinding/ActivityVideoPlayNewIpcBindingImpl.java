package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.view.ipcamera.widget.tipsbar.TipsBar;
import com.tplink.iot.viewmodel.ipcamera.play.VideoPlayViewModel;
import com.tplink.iot.widget.viewgroup.ToastTipBarView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityVideoPlayNewIpcBindingImpl extends ActivityVideoPlayNewIpcBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final CameraLoadingView A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 7);
        sparseIntArray.put(R.id.tv_device_alarm_when_stolen, 8);
        sparseIntArray.put(R.id.tips_sdcard_formatting_tv, 9);
        sparseIntArray.put(R.id.toast_container, 10);
        sparseIntArray.put(R.id.patrol_tip_toast, 11);
        sparseIntArray.put(R.id.toast_quick_response, 12);
        sparseIntArray.put(R.id.toast_stop_voice_call, 13);
        sparseIntArray.put(R.id.video_fragment, 14);
        sparseIntArray.put(R.id.quality_tips_bar, 15);
        sparseIntArray.put(R.id.control_fragment, 16);
        sparseIntArray.put(R.id.tv_camera_connection_type, 17);
        sparseIntArray.put(R.id.fl_cloud_storage_fragment, 18);
    }

    public ActivityVideoPlayNewIpcBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, H, I));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 4;
        }
        return true;
    }

    private boolean f(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 32;
        }
        return true;
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 8;
        }
        return true;
    }

    private boolean l(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityVideoPlayNewIpcBinding
    public void d(@Nullable VideoPlayViewModel videoPlayViewModel) {
        this.f30554z = videoPlayViewModel;
        synchronized (this) {
            this.B |= 64;
        }
        notifyPropertyChanged(BR.playVM);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00dd A[PHI: r2
  0x00dd: PHI (r2v12 long) = (r2v11 long), (r2v17 long) binds: [B:50:0x00b7, B:63:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityVideoPlayNewIpcBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.B != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.B = 128L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return l((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return e((ObservableBoolean) obj, i12);
        }
        if (i11 == 3) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 == 4) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 5) {
            return false;
        }
        return f((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (159 != i11) {
            return false;
        }
        d((VideoPlayViewModel) obj);
        return true;
    }

    private ActivityVideoPlayNewIpcBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 6, (FrameLayout) objArr[16], (FrameLayout) objArr[18], (FrameLayout) objArr[6], (ToastTipBarView) objArr[11], (TipsBar) objArr[15], (RelativeLayout) objArr[0], (ConstraintLayout) objArr[1], (ImageView) objArr[3], (TextView) objArr[2], (TextView) objArr[9], (LinearLayout) objArr[10], (ToastTipBarView) objArr[12], (ToastTipBarView) objArr[13], (Toolbar) objArr[7], (TextView) objArr[17], (TextView) objArr[8], (View) objArr[4], (FrameLayout) objArr[14]);
        this.B = -1L;
        this.f30538c.setTag(null);
        CameraLoadingView cameraLoadingView = (CameraLoadingView) objArr[5];
        this.A = cameraLoadingView;
        cameraLoadingView.setTag(null);
        this.f30541f.setTag(null);
        this.f30542g.setTag(null);
        this.f30543i.setTag(null);
        this.f30544k.setTag(null);
        this.f30552x.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
