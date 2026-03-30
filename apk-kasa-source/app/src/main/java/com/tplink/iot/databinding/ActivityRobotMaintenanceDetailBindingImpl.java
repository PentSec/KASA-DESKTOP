package com.tplink.iot.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.robot.setting.model.Maintenance;
import com.tplink.iot.robot.setting.viewmodel.RobotMaintenanceViewModel;
import com.tplink.iot.widget.ItemSettingLayoutNew;
import com.tplink.iot.widget.ToolBar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import ku.a;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotMaintenanceDetailBindingImpl extends ActivityRobotMaintenanceDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts H = null;

    @Nullable
    private static final SparseIntArray I;

    @NonNull
    private final AppCompatImageView A;
    private long B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29264z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.layout_remaining_detail, 10);
        sparseIntArray.put(R.id.iv_remaining_label, 11);
        sparseIntArray.put(R.id.iv_used_label, 12);
        sparseIntArray.put(R.id.layout_state, 13);
        sparseIntArray.put(R.id.layout_reset, 14);
        sparseIntArray.put(R.id.item_reset, 15);
    }

    public ActivityRobotMaintenanceDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, H, I));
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

    @Override // com.tplink.iot.databinding.ActivityRobotMaintenanceDetailBinding
    public void d(@Nullable Maintenance maintenance) {
        this.f29260v = maintenance;
        synchronized (this) {
            this.B |= 2;
        }
        notifyPropertyChanged(BR.maintenance);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMaintenanceDetailBinding
    public void e(@Nullable Integer num) {
        this.f29261w = num;
        synchronized (this) {
            this.B |= 8;
        }
        notifyPropertyChanged(BR.maintenanceImgId);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int progress;
        String explain;
        String str;
        String str2;
        String str3;
        int i11;
        String string;
        Resources resources;
        int i12;
        long j12;
        long j13;
        double d11;
        double d12;
        String str4;
        synchronized (this) {
            j11 = this.B;
            this.B = 0L;
        }
        Maintenance maintenance = this.f29260v;
        Boolean bool = this.f29262x;
        Integer num = this.f29261w;
        RobotMaintenanceViewModel robotMaintenanceViewModel = this.f29263y;
        boolean z11 = false;
        if ((j11 & 34) != 0) {
            if (maintenance != null) {
                progress = maintenance.getProgress();
                String name = maintenance.getName();
                double used = maintenance.getUsed();
                double remaining = maintenance.getRemaining();
                explain = maintenance.getExplain();
                d11 = remaining;
                str4 = name;
                d12 = used;
            } else {
                progress = 0;
                d11 = 0.0d;
                d12 = 0.0d;
                explain = null;
                str4 = null;
            }
            str2 = d12 + this.f29251f.getResources().getString(R.string.hours);
            str = d11 + this.f29249d.getResources().getString(R.string.hours);
            str3 = str4;
        } else {
            progress = 0;
            explain = null;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j14 = j11 & 36;
        if (j14 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j14 != 0) {
                if (zSafeUnbox) {
                    j12 = j11 | 128;
                    j13 = 512;
                } else {
                    j12 = j11 | 64;
                    j13 = 256;
                }
                j11 = j12 | j13;
            }
            i11 = zSafeUnbox ? R.drawable.shape_robot_maintenance_state_need_replace : R.drawable.shape_robot_maintenance_state_enough;
            if (zSafeUnbox) {
                resources = this.f29259s.getResources();
                i12 = R.string.robot_maintenance_advice_cleaning;
            } else {
                resources = this.f29259s.getResources();
                i12 = R.string.robot_maintenance_works_well;
            }
            string = resources.getString(i12);
        } else {
            i11 = 0;
            string = null;
        }
        long j15 = 40 & j11;
        int iSafeUnbox = j15 != 0 ? ViewDataBinding.safeUnbox(num) : 0;
        long j16 = j11 & 49;
        if (j16 != 0) {
            ObservableBoolean isLoading = robotMaintenanceViewModel != null ? robotMaintenanceViewModel.getIsLoading() : null;
            updateRegistration(0, isLoading);
            if (isLoading != null) {
                z11 = isLoading.get();
            }
        }
        if (j15 != 0) {
            a.b(this.f29247b, iSafeUnbox);
        }
        if ((34 & j11) != 0) {
            TextViewBindingAdapter.setText(this.f29249d, str);
            TextViewBindingAdapter.setText(this.f29251f, str2);
            this.f29255o.setToolBarTitle(str3);
            this.f29257q.setProgress(progress);
            TextViewBindingAdapter.setText(this.f29258r, explain);
        }
        if (j16 != 0) {
            b.V(this.f29256p, Boolean.valueOf(z11));
        }
        if ((j11 & 36) != 0) {
            a.b(this.A, i11);
            TextViewBindingAdapter.setText(this.f29259s, string);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMaintenanceDetailBinding
    public void f(@Nullable Boolean bool) {
        this.f29262x = bool;
        synchronized (this) {
            this.B |= 4;
        }
        notifyPropertyChanged(BR.needCleaning);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotMaintenanceDetailBinding
    public void h(@Nullable RobotMaintenanceViewModel robotMaintenanceViewModel) {
        this.f29263y = robotMaintenanceViewModel;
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
        if (i11 != 0) {
            return false;
        }
        return i((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (133 == i11) {
            d((Maintenance) obj);
        } else if (148 == i11) {
            f((Boolean) obj);
        } else if (134 == i11) {
            e((Integer) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            h((RobotMaintenanceViewModel) obj);
        }
        return true;
    }

    private ActivityRobotMaintenanceDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ItemSettingLayoutNew) objArr[15], (AppCompatImageView) objArr[2], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[4], (AppCompatTextView) objArr[12], (AppCompatTextView) objArr[5], (ConstraintLayout) objArr[10], (FrameLayout) objArr[14], (LinearLayout) objArr[13], (ToolBar) objArr[1], (CameraLoadingView) objArr[9], (ProgressBar) objArr[6], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[8]);
        this.B = -1L;
        this.f29247b.setTag(null);
        this.f29249d.setTag(null);
        this.f29251f.setTag(null);
        this.f29255o.setTag(null);
        this.f29256p.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29264z = constraintLayout;
        constraintLayout.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArr[7];
        this.A = appCompatImageView;
        appCompatImageView.setTag(null);
        this.f29257q.setTag(null);
        this.f29258r.setTag(null);
        this.f29259s.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
