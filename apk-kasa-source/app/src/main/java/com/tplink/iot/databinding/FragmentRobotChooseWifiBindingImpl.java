package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.setting.viewmodel.RobotNetworkViewModel;
import com.tplink.iot.widget.springview.widget.PullToRefreshContainer;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotChooseWifiBindingImpl extends FragmentRobotChooseWifiBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34057p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34058q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34059k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f34060o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34058q = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.tv_title, 3);
        sparseIntArray.put(R.id.tv_title_msg, 4);
        sparseIntArray.put(R.id.layout_refresh, 5);
        sparseIntArray.put(R.id.ssid_recycle_view, 6);
    }

    public FragmentRobotChooseWifiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f34057p, f34058q));
    }

    @Override // com.tplink.iot.databinding.FragmentRobotChooseWifiBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f34056i = onClickListener;
        synchronized (this) {
            this.f34060o |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void e(@Nullable RobotNetworkViewModel robotNetworkViewModel) {
        this.f34055g = robotNetworkViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34060o;
            this.f34060o = 0L;
        }
        View.OnClickListener onClickListener = this.f34056i;
        if ((j11 & 5) != 0) {
            this.f34052d.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34060o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34060o = 4L;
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
            e((RobotNetworkViewModel) obj);
        }
        return true;
    }

    private FragmentRobotChooseWifiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (PullToRefreshContainer) objArr[5], (RecyclerView) objArr[6], (Toolbar) objArr[2], (AppCompatTextView) objArr[1], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[4]);
        this.f34060o = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f34059k = constraintLayout;
        constraintLayout.setTag(null);
        this.f34052d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
