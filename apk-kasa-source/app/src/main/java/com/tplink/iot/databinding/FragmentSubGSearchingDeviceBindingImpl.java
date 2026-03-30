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
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtpcontrols.TPRippleBackground;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGSearchingDeviceBindingImpl extends FragmentSubGSearchingDeviceBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35290y = null;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35291z;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35292w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f35293x;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35291z = sparseIntArray;
        sparseIntArray.put(R.id.image_star, 2);
        sparseIntArray.put(R.id.arrow_line, 3);
        sparseIntArray.put(R.id.image_arrow_down, 4);
        sparseIntArray.put(R.id.image_arrow_up, 5);
        sparseIntArray.put(R.id.qs_m5_ripple_bg_move, 6);
        sparseIntArray.put(R.id.qs_m5_move, 7);
        sparseIntArray.put(R.id.qs_m5_led, 8);
        sparseIntArray.put(R.id.qs_mobile_ripple_bg, 9);
        sparseIntArray.put(R.id.qs_phone_wifi, 10);
        sparseIntArray.put(R.id.qs_phone_wifi_led, 11);
        sparseIntArray.put(R.id.qs_tv_status, 12);
    }

    public FragmentSubGSearchingDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, f35290y, f35291z));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f35289v;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35289v = fVar;
        synchronized (this) {
            this.f35293x |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35288s = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35293x;
            this.f35293x = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35279e.setOnClickListener(this.f35292w);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35293x != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35293x = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (198 == i11) {
            e((SubGViewModel) obj);
        } else {
            if (163 != i11) {
                return false;
            }
            d((f) obj);
        }
        return true;
    }

    private FragmentSubGSearchingDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[4], (ImageView) objArr[5], (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[8], (ImageView) objArr[7], (TPRippleBackground) objArr[6], (TPRippleBackground) objArr[9], (ImageView) objArr[10], (ImageView) objArr[11], (TextView) objArr[12], (RelativeLayout) objArr[0]);
        this.f35293x = -1L;
        this.f35279e.setTag(null);
        this.f35287r.setTag(null);
        setRootTag(view);
        this.f35292w = new a(this, 1);
        invalidateAll();
    }
}
