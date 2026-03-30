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
import com.tplink.libtpcontrols.TPHookView;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentCameraWiredConnectingBindingImpl extends FragmentCameraWiredConnectingBinding implements a.InterfaceC0791a {

    @Nullable
    private static final SparseIntArray A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32393z = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32394x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f32395y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.image_star, 2);
        sparseIntArray.put(R.id.arrow_line, 3);
        sparseIntArray.put(R.id.image_arrow_down, 4);
        sparseIntArray.put(R.id.image_arrow_up, 5);
        sparseIntArray.put(R.id.qs_m5_ripple_bg_move, 6);
        sparseIntArray.put(R.id.qs_m5_move, 7);
        sparseIntArray.put(R.id.qs_mobile_ripple_bg, 8);
        sparseIntArray.put(R.id.qs_phone, 9);
        sparseIntArray.put(R.id.qs_phone_wifi, 10);
        sparseIntArray.put(R.id.qs_phone_move, 11);
        sparseIntArray.put(R.id.hook_view_phone, 12);
        sparseIntArray.put(R.id.hook_view, 13);
        sparseIntArray.put(R.id.qs_tv_status, 14);
    }

    public FragmentCameraWiredConnectingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 15, f32393z, A));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f32392w;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f32392w = fVar;
        synchronized (this) {
            this.f32395y |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32395y;
            this.f32395y = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f32383g.setOnClickListener(this.f32394x);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32395y != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32395y = 2L;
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

    private FragmentCameraWiredConnectingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (TPHookView) objArr[13], (TPHookView) objArr[12], (ImageView) objArr[4], (ImageView) objArr[5], (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[7], (TPRippleBackground) objArr[6], (TPRippleBackground) objArr[8], (ImageView) objArr[9], (ImageView) objArr[11], (ImageView) objArr[10], (TextView) objArr[14], (RelativeLayout) objArr[0]);
        this.f32395y = -1L;
        this.f32383g.setTag(null);
        this.f32391v.setTag(null);
        setRootTag(view);
        this.f32394x = new a(this, 1);
        invalidateAll();
    }
}
