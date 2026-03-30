package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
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
import androidx.databinding.adapters.SeekBarBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.PackageDetectionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityPackageDetectionBindingImpl extends ActivityPackageDetectionBinding {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28642w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28643x;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f28644s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f28645v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28643x = sparseIntArray;
        sparseIntArray.put(R.id.detection_toolbar, 2);
        sparseIntArray.put(R.id.detection_title, 3);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.detection_area_content, 5);
        sparseIntArray.put(R.id.detection_area_image, 6);
        sparseIntArray.put(R.id.detection_switch_layout, 7);
        sparseIntArray.put(R.id.detection_switch_description, 8);
        sparseIntArray.put(R.id.divider1, 9);
        sparseIntArray.put(R.id.detection_description, 10);
    }

    public ActivityPackageDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, f28642w, f28643x));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f28645v |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityPackageDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28640q = onClickListener;
        synchronized (this) {
            this.f28645v |= 2;
        }
        notifyPropertyChanged(BR.viewListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityPackageDetectionBinding
    public void e(@Nullable PackageDetectionViewModel packageDetectionViewModel) {
        this.f28639p = packageDetectionViewModel;
        synchronized (this) {
            this.f28645v |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28645v;
            this.f28645v = 0L;
        }
        View.OnClickListener onClickListener = this.f28640q;
        PackageDetectionViewModel packageDetectionViewModel = this.f28639p;
        long j12 = 18 & j11;
        long j13 = j11 & 25;
        boolean zSafeUnbox = false;
        if (j13 != 0) {
            MutableLiveData<Boolean> mutableLiveData = packageDetectionViewModel != null ? packageDetectionViewModel.f60522f : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        }
        if (j13 != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f28638o, zSafeUnbox);
        }
        if (j12 != 0) {
            this.f28638o.setOnClickListener(onClickListener);
        }
    }

    public void h(@Nullable SeekBarBindingAdapter.OnStopTrackingTouch onStopTrackingTouch) {
        this.f28641r = onStopTrackingTouch;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28645v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28645v = 16L;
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
        } else if (196 == i11) {
            h((SeekBarBindingAdapter.OnStopTrackingTouch) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((PackageDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityPackageDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ConstraintLayout) objArr[5], (ImageView) objArr[6], (TextView) objArr[10], (TextView) objArr[8], (LinearLayout) objArr[7], (TextView) objArr[3], (Toolbar) objArr[2], (View) objArr[4], (View) objArr[9], (CheckBox) objArr[1]);
        this.f28645v = -1L;
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f28644s = nestedScrollView;
        nestedScrollView.setTag(null);
        this.f28638o.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
