package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraV2RescanWifiBindingImpl extends FragmentCameraV2RescanWifiBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32188o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32189p;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32190g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32191i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f32192k;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32189p = sparseIntArray;
        sparseIntArray.put(R.id.image_star, 2);
        sparseIntArray.put(R.id.qs_m5_ripple_bg, 3);
        sparseIntArray.put(R.id.qs_device, 4);
        sparseIntArray.put(R.id.qs_tv_status, 5);
    }

    public FragmentCameraV2RescanWifiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f32188o, f32189p));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32187f;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f32187f = fVar;
        synchronized (this) {
            this.f32192k |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32192k;
            this.f32192k = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f32183b.setOnClickListener(this.f32191i);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32192k != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32192k = 2L;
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

    private FragmentCameraV2RescanWifiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (TPRippleBackground) objArr[3], (TextView) objArr[5]);
        this.f32192k = -1L;
        this.f32183b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32190g = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        this.f32191i = new a(this, 1);
        invalidateAll();
    }
}
