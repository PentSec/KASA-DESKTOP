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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.HprDetectionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityHprDetectionBindingImpl extends ActivityHprDetectionBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f27084x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f27085y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f27086v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f27087w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f27085y = sparseIntArray;
        sparseIntArray.put(R.id.hpr_detection_toolbar, 2);
        sparseIntArray.put(R.id.hpr_detection_title, 3);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.hpr_detection_area_content, 5);
        sparseIntArray.put(R.id.hpr_detection_area_layout, 6);
        sparseIntArray.put(R.id.hpr_detection_area_container, 7);
        sparseIntArray.put(R.id.hpr_detection_area_image, 8);
        sparseIntArray.put(R.id.hpr_detection_switch_layout, 9);
        sparseIntArray.put(R.id.hpr_detection_switch_description, 10);
        sparseIntArray.put(R.id.divider1, 11);
        sparseIntArray.put(R.id.hpr_detection_description, 12);
    }

    public ActivityHprDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f27084x, f27085y));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f27087w |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityHprDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f27083s = onClickListener;
        synchronized (this) {
            this.f27087w |= 2;
        }
        notifyPropertyChanged(BR.viewListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityHprDetectionBinding
    public void e(@Nullable HprDetectionViewModel hprDetectionViewModel) {
        this.f27082r = hprDetectionViewModel;
        synchronized (this) {
            this.f27087w |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f27087w;
            this.f27087w = 0L;
        }
        View.OnClickListener onClickListener = this.f27083s;
        HprDetectionViewModel hprDetectionViewModel = this.f27082r;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        boolean zSafeUnbox = false;
        if (j13 != 0) {
            MutableLiveData<Boolean> mutableLiveData = hprDetectionViewModel != null ? hprDetectionViewModel.f60488f : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        }
        if (j13 != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f27077i, zSafeUnbox);
        }
        if (j12 != 0) {
            this.f27077i.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f27087w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f27087w = 8L;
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
            e((HprDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityHprDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[4], (View) objArr[11], (FrameLayout) objArr[7], (ConstraintLayout) objArr[5], (ImageView) objArr[8], (LinearLayout) objArr[6], (TextView) objArr[12], (CheckBox) objArr[1], (TextView) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[3], (Toolbar) objArr[2]);
        this.f27087w = -1L;
        this.f27077i.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f27086v = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
