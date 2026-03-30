package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import org.libpag.PAGView;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubGPairingModeGuideBindingImpl extends FragmentSubGPairingModeGuideBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts I = null;

    @Nullable
    private static final SparseIntArray L;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;
    private long H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35252y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35253z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.tv_title, 4);
        sparseIntArray.put(R.id.rl_animation, 5);
        sparseIntArray.put(R.id.pag_view, 6);
        sparseIntArray.put(R.id.iv_device_image, 7);
        sparseIntArray.put(R.id.ll_tag, 8);
        sparseIntArray.put(R.id.tv_point_1, 9);
        sparseIntArray.put(R.id.tv_point_2, 10);
        sparseIntArray.put(R.id.tv_guide, 11);
        sparseIntArray.put(R.id.tv_guide_a, 12);
        sparseIntArray.put(R.id.tv_guide_b, 13);
        sparseIntArray.put(R.id.tv_guide_c, 14);
        sparseIntArray.put(R.id.ll_bottom, 15);
        sparseIntArray.put(R.id.tv_bottom_tip, 16);
    }

    public FragmentSubGPairingModeGuideBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, I, L));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35251x;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35251x;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 3) {
            return;
        }
        f fVar3 = this.f35251x;
        if (fVar3 != null) {
            fVar3.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35251x = fVar;
        synchronized (this) {
            this.H |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.H;
            this.H = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f35235a.setOnClickListener(this.f35253z);
            this.f35236b.setOnClickListener(this.A);
            this.f35237c.setOnClickListener(this.B);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.H != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H = 2L;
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

    private FragmentSubGPairingModeGuideBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[3], (TextView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[7], (LinearLayout) objArr[15], (LinearLayout) objArr[8], (PAGView) objArr[6], (FrameLayout) objArr[5], (TextView) objArr[16], (TextView) objArr[11], (TextView) objArr[12], (TextView) objArr[13], (TextView) objArr[14], (TextView) objArr[9], (TextView) objArr[10], (TextView) objArr[4]);
        this.H = -1L;
        this.f35235a.setTag(null);
        this.f35236b.setTag(null);
        this.f35237c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35252y = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35253z = new a(this, 3);
        this.A = new a(this, 2);
        this.B = new a(this, 1);
        invalidateAll();
    }
}
