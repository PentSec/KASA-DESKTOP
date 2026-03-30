package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanDetailViewModel;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotCustomCleanDetailBindingImpl extends ActivityRobotCustomCleanDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts P = null;

    @Nullable
    private static final SparseIntArray Q;

    @NonNull
    private final ConstraintLayout H;

    @NonNull
    private final Group I;

    @NonNull
    private final Group L;
    private long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.layout_robot_custom_clean_detail_toolbar, 14);
        sparseIntArray.put(R.id.layout_robot_custom_clean_edit, 15);
        sparseIntArray.put(R.id.layout_robot_custom_clean_edit_toolbar, 16);
        sparseIntArray.put(R.id.barrier_robot_map_container_top, 17);
        sparseIntArray.put(R.id.layout_robot_map_container, 18);
        sparseIntArray.put(R.id.group_robot_custom_clean_config, 19);
        sparseIntArray.put(R.id.scroll_view_robot_custom_clean_config, 20);
        sparseIntArray.put(R.id.view_robot_custom_clean_setting, 21);
    }

    public ActivityRobotCustomCleanDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 22, P, Q));
    }

    private boolean f(LiveData<Integer> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 8;
        }
        return true;
    }

    private boolean h(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 2;
        }
        return true;
    }

    private boolean j(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotCustomCleanDetailBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.A = onClickListener;
        synchronized (this) {
            this.M |= 16;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotCustomCleanDetailBinding
    public void e(@Nullable RobotCustomCleanDetailViewModel robotCustomCleanDetailViewModel) {
        this.B = robotCustomCleanDetailViewModel;
        synchronized (this) {
            this.M |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0194 A[PHI: r2
  0x0194: PHI (r2v2 long) = (r2v1 long), (r2v5 long) binds: [B:95:0x017e, B:104:0x018e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0177  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityRobotCustomCleanDetailBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.M != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.M = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return j((LiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotCustomCleanDetailViewModel) obj);
        }
        return true;
    }

    private ActivityRobotCustomCleanDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (Barrier) objArr[17], (Group) objArr[19], (ImageView) objArr[9], (ImageView) objArr[2], (ConstraintLayout) objArr[14], (LinearLayout) objArr[15], (ConstraintLayout) objArr[16], (ConstraintLayout) objArr[5], (ConstraintLayout) objArr[6], (FrameLayout) objArr[18], (RecyclerView) objArr[13], (NestedScrollView) objArr[20], (TextView) objArr[4], (TextView) objArr[3], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[11], (TextView) objArr[10], (RobotMapCleanConfigView) objArr[21]);
        this.M = -1L;
        this.f29023c.setTag(null);
        this.f29024d.setTag(null);
        this.f29028i.setTag(null);
        this.f29029k.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.H = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[1];
        this.I = group;
        group.setTag(null);
        Group group2 = (Group) objArr[8];
        this.L = group2;
        group2.setTag(null);
        this.f29031p.setTag(null);
        this.f29033r.setTag(null);
        this.f29034s.setTag(null);
        this.f29035v.setTag(null);
        this.f29036w.setTag(null);
        this.f29037x.setTag(null);
        this.f29038y.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
