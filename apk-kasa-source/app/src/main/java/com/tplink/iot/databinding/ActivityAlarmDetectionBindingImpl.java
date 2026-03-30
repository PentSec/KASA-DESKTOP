package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.CompoundButtonBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.view.ipcamera.setting.aidetection.TPSeekbar;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.AlarmDetectionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityAlarmDetectionBindingImpl extends ActivityAlarmDetectionBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L = null;

    @Nullable
    private static final SparseIntArray M;

    @NonNull
    private final NestedScrollView B;
    private a H;
    private long I;

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f25459a;

        public a a(View.OnClickListener onClickListener) {
            this.f25459a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25459a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.alarm_detection_toolbar, 2);
        sparseIntArray.put(R.id.alarm_detection_title, 3);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.alarm_detection_area_content, 5);
        sparseIntArray.put(R.id.alarm_detection_area_layout, 6);
        sparseIntArray.put(R.id.alarm_detection_area_container, 7);
        sparseIntArray.put(R.id.alarm_detection_area_image, 8);
        sparseIntArray.put(R.id.alarm_detection_switch_layout, 9);
        sparseIntArray.put(R.id.alarm_detection_switch_description, 10);
        sparseIntArray.put(R.id.tv_beta, 11);
        sparseIntArray.put(R.id.divider1, 12);
        sparseIntArray.put(R.id.alarm_detection_description, 13);
        sparseIntArray.put(R.id.alarm_optional_layout, 14);
        sparseIntArray.put(R.id.alarm_detection_option, 15);
        sparseIntArray.put(R.id.alarm_seekbar, 16);
        sparseIntArray.put(R.id.divider2, 17);
        sparseIntArray.put(R.id.alarm_detection_note, 18);
    }

    public ActivityAlarmDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 19, L, M));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.A = onClickListener;
        synchronized (this) {
            this.I |= 2;
        }
        notifyPropertyChanged(BR.viewListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityAlarmDetectionBinding
    public void e(@Nullable AlarmDetectionViewModel alarmDetectionViewModel) {
        this.f25458z = alarmDetectionViewModel;
        synchronized (this) {
            this.I |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        a aVarA;
        synchronized (this) {
            j11 = this.I;
            this.I = 0L;
        }
        View.OnClickListener onClickListener = this.A;
        AlarmDetectionViewModel alarmDetectionViewModel = this.f25458z;
        long j12 = 10 & j11;
        if (j12 == 0 || onClickListener == null) {
            aVarA = null;
        } else {
            a aVar = this.H;
            if (aVar == null) {
                aVar = new a();
                this.H = aVar;
            }
            aVarA = aVar.a(onClickListener);
        }
        long j13 = j11 & 13;
        boolean zSafeUnbox = false;
        if (j13 != 0) {
            MutableLiveData<Boolean> mutableLiveData = alarmDetectionViewModel != null ? alarmDetectionViewModel.f60414i : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        }
        if (j13 != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f25447i, zSafeUnbox);
        }
        if (j12 != 0) {
            this.f25447i.setOnClickListener(aVarA);
        }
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
            this.I = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((MutableLiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (220 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((AlarmDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityAlarmDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (FrameLayout) objArr[7], (ConstraintLayout) objArr[5], (ImageView) objArr[8], (LinearLayout) objArr[6], (TextView) objArr[13], (TextView) objArr[18], (TextView) objArr[15], (CheckBox) objArr[1], (TextView) objArr[10], (ConstraintLayout) objArr[9], (TextView) objArr[3], (Toolbar) objArr[2], (LinearLayout) objArr[14], (TPSeekbar) objArr[16], (View) objArr[4], (View) objArr[12], (View) objArr[17], (TextView) objArr[11]);
        this.I = -1L;
        this.f25447i.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.B = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
