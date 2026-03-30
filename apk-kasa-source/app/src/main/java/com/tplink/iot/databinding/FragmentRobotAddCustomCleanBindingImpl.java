package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotAddCustomCleanBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotAddCustomCleanBindingImpl extends FragmentRobotAddCustomCleanBinding {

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
        sparseIntArray.put(R.id.layout_robot_add_custom_clean_toolbar, 10);
        sparseIntArray.put(R.id.tv_robot_add_custom_clean_intro_title, 11);
        sparseIntArray.put(R.id.tv_robot_add_custom_clean_subtitle, 12);
        sparseIntArray.put(R.id.iv_robot_add_custom_clean_guidance, 13);
        sparseIntArray.put(R.id.group_robot_add_custom_clean_config, 14);
        sparseIntArray.put(R.id.tv_robot_add_custom_clean_room_name, 15);
        sparseIntArray.put(R.id.scroll_view_robot_add_custom_clean_config, 16);
        sparseIntArray.put(R.id.view_robot_add_custom_clean_config, 17);
    }

    public FragmentRobotAddCustomCleanBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 18, H, I));
    }

    private boolean f(LiveData<RobotAddCustomCleanBottomFragment.RobotCustomCleanOperation> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding
    public void d(@Nullable RobotAddCustomCleanBottomFragment robotAddCustomCleanBottomFragment) {
        this.f33962z = robotAddCustomCleanBottomFragment;
        synchronized (this) {
            this.B |= 2;
        }
        notifyPropertyChanged(53);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentRobotAddCustomCleanBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f33961y = onClickListener;
        synchronized (this) {
            this.B |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014f  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentRobotAddCustomCleanBindingImpl.executeBindings():void");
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
            this.B = 8L;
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
        if (53 == i11) {
            d((RobotAddCustomCleanBottomFragment) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentRobotAddCustomCleanBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[5], (DrawableEditText) objArr[9], (Group) objArr[14], (Group) objArr[4], (ImageView) objArr[1], (ImageView) objArr[13], (FrameLayout) objArr[7], (ConstraintLayout) objArr[10], (RecyclerView) objArr[8], (NestedScrollView) objArr[16], (TextView) objArr[11], (TextView) objArr[3], (TextView) objArr[15], (TextView) objArr[12], (TextView) objArr[6], (TextView) objArr[2], (RobotMapCleanConfigView) objArr[17]);
        this.B = -1L;
        this.f33944a.setTag(null);
        this.f33945b.setTag(null);
        this.f33947d.setTag(null);
        this.f33948e.setTag(null);
        this.f33950g.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.A = constraintLayout;
        constraintLayout.setTag(null);
        this.f33952k.setTag(null);
        this.f33955q.setTag(null);
        this.f33958v.setTag(null);
        this.f33959w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
