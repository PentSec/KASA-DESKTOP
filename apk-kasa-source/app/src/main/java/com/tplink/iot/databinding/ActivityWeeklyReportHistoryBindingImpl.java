package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.tplink.iot.weeklyreport.viewmodel.WeeklyReportViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityWeeklyReportHistoryBindingImpl extends ActivityWeeklyReportHistoryBinding {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30580o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30581p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30582i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f30583k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30581p = sparseIntArray;
        sparseIntArray.put(R.id.mtb, 3);
        sparseIntArray.put(R.id.mtb_title, 4);
        sparseIntArray.put(R.id.refresh_container, 5);
        sparseIntArray.put(R.id.loading_view, 6);
    }

    public ActivityWeeklyReportHistoryBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 7, f30580o, f30581p));
    }

    private boolean e(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f30583k |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityWeeklyReportHistoryBinding
    public void d(@Nullable WeeklyReportViewModel weeklyReportViewModel) {
        this.f30579g = weeklyReportViewModel;
        synchronized (this) {
            this.f30583k |= 2;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        synchronized (this) {
            j11 = this.f30583k;
            this.f30583k = 0L;
        }
        WeeklyReportViewModel weeklyReportViewModel = this.f30579g;
        long j12 = j11 & 7;
        if (j12 != 0) {
            ObservableBoolean hasWeeklyHistoryReport = weeklyReportViewModel != null ? weeklyReportViewModel.getHasWeeklyHistoryReport() : null;
            updateRegistration(0, hasWeeklyHistoryReport);
            z = hasWeeklyHistoryReport != null ? hasWeeklyHistoryReport.get() : false;
            z11 = !z;
        } else {
            z11 = false;
        }
        if (j12 != 0) {
            b.f0(this.f30577e, z);
            b.f0(this.f30578f, z11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30583k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30583k = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return e((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (221 != i11) {
            return false;
        }
        d((WeeklyReportViewModel) obj);
        return true;
    }

    private ActivityWeeklyReportHistoryBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (CameraLoadingView) objArr[6], (Toolbar) objArr[3], (TextView) objArr[4], (SwipeRefreshLayout) objArr[5], (RecyclerView) objArr[1], (TextView) objArr[2]);
        this.f30583k = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30582i = constraintLayout;
        constraintLayout.setTag(null);
        this.f30577e.setTag(null);
        this.f30578f.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
