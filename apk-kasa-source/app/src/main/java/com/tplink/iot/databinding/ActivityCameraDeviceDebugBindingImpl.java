package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.tplink.iot.debug.device.CameraDeviceDebugViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityCameraDeviceDebugBindingImpl extends ActivityCameraDeviceDebugBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f26037k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f26038o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f26039g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f26040i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f26038o = sparseIntArray;
        sparseIntArray.put(R.id.tv_longitude_latitude, 2);
        sparseIntArray.put(R.id.et_longitude, 3);
        sparseIntArray.put(R.id.et_latitude, 4);
    }

    public ActivityCameraDeviceDebugBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f26037k, f26038o));
    }

    @Override // com.tplink.iot.databinding.ActivityCameraDeviceDebugBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f26035e = onClickListener;
        synchronized (this) {
            this.f26040i |= 1;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    public void e(@Nullable CameraDeviceDebugViewModel cameraDeviceDebugViewModel) {
        this.f26036f = cameraDeviceDebugViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f26040i;
            this.f26040i = 0L;
        }
        View.OnClickListener onClickListener = this.f26035e;
        if ((j11 & 5) != 0) {
            this.f26031a.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f26040i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f26040i = 4L;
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
            e((CameraDeviceDebugViewModel) obj);
        }
        return true;
    }

    private ActivityCameraDeviceDebugBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (MaterialButton) objArr[1], (TextInputEditText) objArr[4], (TextInputEditText) objArr[3], (TextView) objArr[2]);
        this.f26040i = -1L;
        this.f26031a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f26039g = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
