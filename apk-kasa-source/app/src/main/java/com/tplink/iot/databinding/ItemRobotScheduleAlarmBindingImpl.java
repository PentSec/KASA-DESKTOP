package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MediatorLiveData;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotScheduleAlarmBindingImpl extends ItemRobotScheduleAlarmBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36673i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36674k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36676g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36674k = sparseIntArray;
        sparseIntArray.put(R.id.iv_robot_schedule_alarm_icon, 3);
    }

    public ItemRobotScheduleAlarmBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36673i, f36674k));
    }

    private boolean f(MediatorLiveData<String> mediatorLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36676g |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ItemRobotScheduleAlarmBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36671d = onClickListener;
        synchronized (this) {
            this.f36676g |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemRobotScheduleAlarmBinding
    public void e(@Nullable RobotDetailViewModel robotDetailViewModel) {
        this.f36672e = robotDetailViewModel;
        synchronized (this) {
            this.f36676g |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36676g;
            this.f36676g = 0L;
        }
        View.OnClickListener onClickListener = this.f36671d;
        RobotDetailViewModel robotDetailViewModel = this.f36672e;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        String value = null;
        if (j13 != 0) {
            MediatorLiveData<String> mediatorLiveDataG5 = robotDetailViewModel != null ? robotDetailViewModel.G5() : null;
            updateLiveDataRegistration(0, mediatorLiveDataG5);
            if (mediatorLiveDataG5 != null) {
                value = mediatorLiveDataG5.getValue();
            }
        }
        if (j12 != 0) {
            this.f36669b.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            TextViewBindingAdapter.setText(this.f36670c, value);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36676g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36676g = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((MediatorLiveData) obj, i12);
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

    private ItemRobotScheduleAlarmBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (AppCompatImageView) objArr[3], (AppCompatTextView) objArr[2], (AppCompatTextView) objArr[1]);
        this.f36676g = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36675f = constraintLayout;
        constraintLayout.setTag(null);
        this.f36669b.setTag(null);
        this.f36670c.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
