package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubgQsFirmwareDoneBindingImpl extends FragmentSubgQsFirmwareDoneBinding implements a.InterfaceC0791a {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L = null;

    @Nullable
    private static final SparseIntArray M;

    @Nullable
    private final View.OnClickListener A;

    @Nullable
    private final View.OnClickListener B;

    @Nullable
    private final View.OnClickListener H;
    private long I;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35491y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35492z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.layout_content, 5);
        sparseIntArray.put(R.id.ll_content, 6);
        sparseIntArray.put(R.id.tv_title, 7);
        sparseIntArray.put(R.id.tv_tip2, 8);
        sparseIntArray.put(R.id.ll_low_battery, 9);
        sparseIntArray.put(R.id.tv_replace_battery_hint, 10);
        sparseIntArray.put(R.id.tv_update_later_hint, 11);
        sparseIntArray.put(R.id.ll_restart, 12);
        sparseIntArray.put(R.id.tv_restart_device_tip, 13);
        sparseIntArray.put(R.id.image_device, 14);
        sparseIntArray.put(R.id.ll_bottom, 15);
    }

    public FragmentSubgQsFirmwareDoneBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, L, M));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35490x;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 2) {
            f fVar2 = this.f35490x;
            if (fVar2 != null) {
                fVar2.onClick(view);
                return;
            }
            return;
        }
        if (i11 == 3) {
            f fVar3 = this.f35490x;
            if (fVar3 != null) {
                fVar3.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 4) {
            return;
        }
        f fVar4 = this.f35490x;
        if (fVar4 != null) {
            fVar4.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35490x = fVar;
        synchronized (this) {
            this.I |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35489w = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.I;
            this.I = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35474a.setOnClickListener(this.H);
            this.f35475b.setOnClickListener(this.f35492z);
            this.f35482k.setOnClickListener(this.A);
            this.f35484p.setOnClickListener(this.B);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.I != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I = 4L;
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

    private FragmentSubgQsFirmwareDoneBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (Button) objArr[3], (ImageView) objArr[14], (ScrollView) objArr[5], (LinearLayout) objArr[15], (LinearLayout) objArr[6], (LinearLayout) objArr[9], (LinearLayout) objArr[12], (TextView) objArr[4], (TextView) objArr[10], (TextView) objArr[1], (TextView) objArr[13], (TextView) objArr[8], (TextView) objArr[7], (TextView) objArr[11]);
        this.I = -1L;
        this.f35474a.setTag(null);
        this.f35475b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35491y = linearLayout;
        linearLayout.setTag(null);
        this.f35482k.setTag(null);
        this.f35484p.setTag(null);
        setRootTag(view);
        this.f35492z = new a(this, 3);
        this.A = new a(this, 4);
        this.B = new a(this, 1);
        this.H = new a(this, 2);
        invalidateAll();
    }
}
