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
import com.tplink.iot.viewmodel.ipcamera.setting.aidetection.ExpressionDetectionViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityExpressionDetectionBindingImpl extends ActivityExpressionDetectionBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26775x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26776y;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final NestedScrollView f26777v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f26778w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26776y = sparseIntArray;
        sparseIntArray.put(R.id.expression_detection_toolbar, 2);
        sparseIntArray.put(R.id.expression_detection_title, 3);
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.expression_detection_area_content, 5);
        sparseIntArray.put(R.id.expression_detection_area_layout, 6);
        sparseIntArray.put(R.id.expression_detection_area_container, 7);
        sparseIntArray.put(R.id.expression_detection_area_image, 8);
        sparseIntArray.put(R.id.expression_detection_switch_layout, 9);
        sparseIntArray.put(R.id.expression_detection_switch_description, 10);
        sparseIntArray.put(R.id.divider1, 11);
        sparseIntArray.put(R.id.expression_detection_description, 12);
    }

    public ActivityExpressionDetectionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f26775x, f26776y));
    }

    private boolean f(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f26778w |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityExpressionDetectionBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26774s = onClickListener;
        synchronized (this) {
            this.f26778w |= 2;
        }
        notifyPropertyChanged(BR.viewListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityExpressionDetectionBinding
    public void e(@Nullable ExpressionDetectionViewModel expressionDetectionViewModel) {
        this.f26773r = expressionDetectionViewModel;
        synchronized (this) {
            this.f26778w |= 4;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26778w;
            this.f26778w = 0L;
        }
        View.OnClickListener onClickListener = this.f26774s;
        ExpressionDetectionViewModel expressionDetectionViewModel = this.f26773r;
        long j12 = 10 & j11;
        long j13 = j11 & 13;
        boolean zSafeUnbox = false;
        if (j13 != 0) {
            MutableLiveData<Boolean> mutableLiveData = expressionDetectionViewModel != null ? expressionDetectionViewModel.f60454f : null;
            updateLiveDataRegistration(0, mutableLiveData);
            zSafeUnbox = ViewDataBinding.safeUnbox(mutableLiveData != null ? mutableLiveData.getValue() : null);
        }
        if (j13 != 0) {
            CompoundButtonBindingAdapter.setChecked(this.f26768i, zSafeUnbox);
        }
        if (j12 != 0) {
            this.f26768i.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26778w != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26778w = 8L;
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
            e((ExpressionDetectionViewModel) obj);
        }
        return true;
    }

    private ActivityExpressionDetectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (View) objArr[4], (View) objArr[11], (FrameLayout) objArr[7], (ConstraintLayout) objArr[5], (ImageView) objArr[8], (LinearLayout) objArr[6], (TextView) objArr[12], (CheckBox) objArr[1], (TextView) objArr[10], (LinearLayout) objArr[9], (TextView) objArr[3], (Toolbar) objArr[2]);
        this.f26778w = -1L;
        this.f26768i.setTag(null);
        NestedScrollView nestedScrollView = (NestedScrollView) objArr[0];
        this.f26777v = nestedScrollView;
        nestedScrollView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
