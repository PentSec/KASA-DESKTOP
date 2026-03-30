package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.robot.setting.viewmodel.RobotRemoteControlViewModel;
import com.tplink.iot.robot.widget.remotecontrol.ButtonsWithoutDownControlView;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotRemoteControlBindingImpl extends ActivityRobotRemoteControlBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final ConstraintLayout A;
    private long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.layout_toolbar, 13);
        sparseIntArray.put(R.id.tv_local_only, 14);
        sparseIntArray.put(R.id.tv_msg, 15);
        sparseIntArray.put(R.id.switch_clean_while_moving, 16);
    }

    public ActivityRobotRemoteControlBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, H, I));
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 2;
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

    @Override // com.tplink.iot.databinding.ActivityRobotRemoteControlBinding
    public void d(@Nullable Integer num) {
        this.f29343z = num;
        synchronized (this) {
            this.B |= 8;
        }
        notifyPropertyChanged(118);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotRemoteControlBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f29341x = onClickListener;
        synchronized (this) {
            this.B |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011a  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotRemoteControlBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityRobotRemoteControlBinding
    public void f(@Nullable RobotRemoteControlViewModel robotRemoteControlViewModel) {
        this.f29342y = robotRemoteControlViewModel;
        synchronized (this) {
            this.B |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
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
            this.B = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            e((View.OnClickListener) obj);
        } else if (118 == i11) {
            d((Integer) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((RobotRemoteControlViewModel) obj);
        }
        return true;
    }

    private ActivityRobotRemoteControlBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Button) objArr[10], (ButtonsWithoutDownControlView) objArr[8], (CardView) objArr[1], (AppCompatImageView) objArr[9], (AppCompatImageView) objArr[11], (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[6], (FrameLayout) objArr[4], (FrameLayout) objArr[3], (FrameLayout) objArr[2], (ToolBar) objArr[13], (CameraLoadingView) objArr[12], (SwitchCompat) objArr[16], (AppCompatTextView) objArr[14], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[5]);
        this.B = -1L;
        this.f29325a.setTag(null);
        this.f29326b.setTag(null);
        this.f29327c.setTag(null);
        this.f29328d.setTag(null);
        this.f29329e.setTag(null);
        this.f29330f.setTag(null);
        this.f29331g.setTag(null);
        this.f29332i.setTag(null);
        this.f29333k.setTag(null);
        this.f29334o.setTag(null);
        this.f29336q.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        this.f29340w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
