package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.widget.VariousImageViewLayout;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSubCameraEnablePairingModeBindingImpl extends FragmentSubCameraEnablePairingModeBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34919v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34920w;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34921p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34922q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f34923r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f34924s;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34920w = sparseIntArray;
        sparseIntArray.put(R.id.tv_step1, 3);
        sparseIntArray.put(R.id.iv_image1, 4);
        sparseIntArray.put(R.id.tv_step2, 5);
        sparseIntArray.put(R.id.iv_enable_pairing, 6);
        sparseIntArray.put(R.id.tv_step3, 7);
        sparseIntArray.put(R.id.iv_enable_pairing_reset, 8);
    }

    public FragmentSubCameraEnablePairingModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f34919v, f34920w));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f34918o;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f34918o;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f34918o = fVar;
        synchronized (this) {
            this.f34924s |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f34917k = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f34924s;
            this.f34924s = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f34909a.setOnClickListener(this.f34923r);
            this.f34910b.setOnClickListener(this.f34922q);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34924s != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34924s = 4L;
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

    private FragmentSubCameraEnablePairingModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[6], (VariousImageViewLayout) objArr[8], (ImageView) objArr[4], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[7]);
        this.f34924s = -1L;
        this.f34909a.setTag(null);
        this.f34910b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34921p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f34922q = new a(this, 1);
        this.f34923r = new a(this, 2);
        invalidateAll();
    }
}
