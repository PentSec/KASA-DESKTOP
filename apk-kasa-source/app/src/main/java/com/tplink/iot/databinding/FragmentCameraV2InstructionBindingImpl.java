package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2InstructionBindingImpl extends FragmentCameraV2InstructionBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32051k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32052o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f32053g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32054i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32052o = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 2);
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.tv_connect_device_ap, 4);
        sparseIntArray.put(R.id.iv_connect_ap, 5);
    }

    public FragmentCameraV2InstructionBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f32051k, f32052o));
    }

    public void d(@Nullable f fVar) {
        this.f32050f = fVar;
        synchronized (this) {
            this.f32054i |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32054i;
            this.f32054i = 0L;
        }
        f fVar = this.f32050f;
        if ((j11 & 3) != 0) {
            this.f32048d.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32054i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32054i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (163 != i11) {
            return false;
        }
        d((f) obj);
        return true;
    }

    private FragmentCameraV2InstructionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (LinearLayout) objArr[3], (Toolbar) objArr[2], (TextView) objArr[1], (TextView) objArr[4]);
        this.f32054i = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f32053g = linearLayout;
        linearLayout.setTag(null);
        this.f32048d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
