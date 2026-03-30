package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import vv.f;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2ConnectToPairBindingImpl extends FragmentCameraV2ConnectToPairBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f31959k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f31960o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final LinearLayout f31961g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f31962i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f31960o = sparseIntArray;
        sparseIntArray.put(R.id.ll_content, 3);
        sparseIntArray.put(R.id.tv_ssid, 4);
        sparseIntArray.put(R.id.iv_device_loading, 5);
    }

    public FragmentCameraV2ConnectToPairBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f31959k, f31960o));
    }

    public void d(@Nullable f fVar) {
        this.f31958f = fVar;
        synchronized (this) {
            this.f31962i |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f31962i;
            this.f31962i = 0L;
        }
        f fVar = this.f31958f;
        if ((j11 & 3) != 0) {
            this.f31953a.setOnClickListener(fVar);
            this.f31956d.setOnClickListener(fVar);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f31962i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f31962i = 2L;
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

    private FragmentCameraV2ConnectToPairBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[1], (ImageView) objArr[5], (LinearLayout) objArr[3], (TextView) objArr[2], (TextView) objArr[4]);
        this.f31962i = -1L;
        this.f31953a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f31961g = linearLayout;
        linearLayout.setTag(null);
        this.f31956d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
