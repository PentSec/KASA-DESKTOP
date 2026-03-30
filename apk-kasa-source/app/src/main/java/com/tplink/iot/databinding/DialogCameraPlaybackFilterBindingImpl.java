package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.InnerTimePicker;

/* JADX INFO: loaded from: classes4.dex */
public class DialogCameraPlaybackFilterBindingImpl extends DialogCameraPlaybackFilterBinding {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30782y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30783z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f30784w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f30785x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30783z = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 1);
        sparseIntArray.put(R.id.tv_close, 2);
        sparseIntArray.put(R.id.tv_tempo, 3);
        sparseIntArray.put(R.id.tv_save, 4);
        sparseIntArray.put(R.id.ll_time_picker, 5);
        sparseIntArray.put(R.id.rl_start_time, 6);
        sparseIntArray.put(R.id.tv_start_time, 7);
        sparseIntArray.put(R.id.inner_start_time_select_view, 8);
        sparseIntArray.put(R.id.rl_end_time, 9);
        sparseIntArray.put(R.id.tv_end_time, 10);
        sparseIntArray.put(R.id.inner_end_time_select_view, 11);
        sparseIntArray.put(R.id.ll_type_picker, 12);
        sparseIntArray.put(R.id.rv_detection_types, 13);
        sparseIntArray.put(R.id.rl_clear, 14);
        sparseIntArray.put(R.id.iv_clear, 15);
    }

    public DialogCameraPlaybackFilterBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, f30782y, f30783z));
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f30785x = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30785x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30785x = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        return true;
    }

    private DialogCameraPlaybackFilterBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (InnerTimePicker) objArr[11], (InnerTimePicker) objArr[8], (ImageView) objArr[15], (LinearLayout) objArr[5], (LinearLayout) objArr[12], (RelativeLayout) objArr[14], (RelativeLayout) objArr[9], (RelativeLayout) objArr[6], (RecyclerView) objArr[13], (RelativeLayout) objArr[1], (TextView) objArr[2], (TextView) objArr[10], (TextView) objArr[4], (TextView) objArr[7], (TextView) objArr[3]);
        this.f30785x = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f30784w = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
