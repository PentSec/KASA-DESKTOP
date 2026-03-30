package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.appbar.AppBarLayout;
import com.tplink.iot.view.ipcamera.setting.RecordCustomSettingView;
import com.tplink.iot.viewmodel.ipcamera.setting.RecordPlanViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityScheduleSettingBindingImpl extends ActivityScheduleSettingBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L = null;

    @Nullable
    private static final SparseIntArray M;

    @NonNull
    private final ConstraintLayout B;

    @NonNull
    private final View H;
    private long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_layout, 12);
        sparseIntArray.put(R.id.toolbar, 13);
        sparseIntArray.put(R.id.record_plan_custom_setting_view, 14);
        sparseIntArray.put(R.id.record_plan_custom_type_layout, 15);
        sparseIntArray.put(R.id.record_custom_type_move_tv, 16);
        sparseIntArray.put(R.id.record_custom_type_none_tv, 17);
        sparseIntArray.put(R.id.item_motion, 18);
    }

    public ActivityScheduleSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, L, M));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 2;
        }
        return true;
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 4;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityScheduleSettingBinding
    public void d(@Nullable RadioGroup.OnCheckedChangeListener onCheckedChangeListener) {
        this.A = onCheckedChangeListener;
        synchronized (this) {
            this.I |= 8;
        }
        notifyPropertyChanged(18);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityScheduleSettingBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f29601z = onClickListener;
        synchronized (this) {
            this.I |= 16;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0047 A[PHI: r2
  0x0047: PHI (r2v6 long) = (r2v0 long), (r2v15 long) binds: [B:9:0x0024, B:22:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.ActivityScheduleSettingBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.ActivityScheduleSettingBinding
    public void f(@Nullable RecordPlanViewModel recordPlanViewModel) {
        this.f29600y = recordPlanViewModel;
        synchronized (this) {
            this.I |= 32;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.I != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 == 1) {
            return h((ObservableBoolean) obj, i12);
        }
        if (i11 != 2) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (18 == i11) {
            d((RadioGroup.OnCheckedChangeListener) obj);
        } else if (125 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((RecordPlanViewModel) obj);
        }
        return true;
    }

    private ActivityScheduleSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 3, (TextView) objArr[2], (AppCompatRadioButton) objArr[18], (AppCompatRadioButton) objArr[8], (CameraLoadingView) objArr[11], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[16], (TextView) objArr[17], (TextView) objArr[5], (RecordCustomSettingView) objArr[14], (LinearLayout) objArr[3], (LinearLayout) objArr[6], (LinearLayout) objArr[15], (RadioGroup) objArr[7], (AppCompatImageView) objArr[1], (Toolbar) objArr[13], (AppBarLayout) objArr[12]);
        this.I = -1L;
        this.f29583a.setTag(null);
        this.f29585c.setTag(null);
        this.f29586d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.B = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[4];
        this.H = view2;
        view2.setTag(null);
        this.f29587e.setTag(null);
        this.f29588f.setTag(null);
        this.f29591k.setTag(null);
        this.f29593p.setTag(null);
        this.f29594q.setTag(null);
        this.f29596s.setTag(null);
        this.f29597v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
