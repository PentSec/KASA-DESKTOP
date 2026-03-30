package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotMapManagerPanelBindingImpl extends LayoutRobotMapManagerPanelBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37936p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37937q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f37938k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f37939o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37937q = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_change_map_title, 4);
        sparseIntArray.put(R.id.tv_robot_map_list_title, 5);
        sparseIntArray.put(R.id.recycler_view_robot_manager_panel_list, 6);
    }

    public LayoutRobotMapManagerPanelBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f37936p, f37937q));
    }

    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f37934g = onClickListener;
        synchronized (this) {
            this.f37939o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void e(@Nullable RobotDetailViewModel robotDetailViewModel) {
        this.f37935i = robotDetailViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f37939o;
            this.f37939o = 0L;
        }
        View.OnClickListener onClickListener = this.f37934g;
        if ((j11 & 5) != 0) {
            this.f37928a.setOnClickListener(onClickListener);
            this.f37929b.setOnClickListener(onClickListener);
            this.f37933f.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37939o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37939o = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotDetailViewModel) obj);
        }
        return true;
    }

    private LayoutRobotMapManagerPanelBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (View) objArr[1], (RecyclerView) objArr[6], (TextView) objArr[4], (TextView) objArr[5], (TextView) objArr[3]);
        this.f37939o = -1L;
        this.f37928a.setTag(null);
        this.f37929b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f37938k = constraintLayout;
        constraintLayout.setTag(null);
        this.f37933f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
