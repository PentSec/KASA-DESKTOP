package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotAdvancedCleanConfigViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotAdvancedCleanConfigBindingImpl extends ActivityRobotAdvancedCleanConfigBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28971r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28972s;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f28973q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28972s = sparseIntArray;
        sparseIntArray.put(R.id.layout_robot_map_clean_config_opration_container, 8);
    }

    public ActivityRobotAdvancedCleanConfigBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f28971r, f28972s));
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28973q |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28973q |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotAdvancedCleanConfigBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28969o = onClickListener;
        synchronized (this) {
            this.f28973q |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotAdvancedCleanConfigBinding
    public void e(@Nullable RobotAdvancedCleanConfigViewModel robotAdvancedCleanConfigViewModel) {
        this.f28970p = robotAdvancedCleanConfigViewModel;
        synchronized (this) {
            this.f28973q |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotAdvancedCleanConfigBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28973q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28973q = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotAdvancedCleanConfigViewModel) obj);
        }
        return true;
    }

    private ActivityRobotAdvancedCleanConfigBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (ImageView) objArr[1], (ConstraintLayout) objArr[0], (FrameLayout) objArr[8], (RecyclerView) objArr[7], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[2], (RobotMapCleanConfigView) objArr[6]);
        this.f28973q = -1L;
        this.f28960a.setTag(null);
        this.f28961b.setTag(null);
        this.f28963d.setTag(null);
        this.f28964e.setTag(null);
        this.f28965f.setTag(null);
        this.f28966g.setTag(null);
        this.f28967i.setTag(null);
        this.f28968k.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
