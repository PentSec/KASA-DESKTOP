package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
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
public class FragmentSubgRemoveBatteryInsulationTabBindingImpl extends FragmentSubgRemoveBatteryInsulationTabBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35529w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35530x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35533s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35534v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35530x = sparseIntArray;
        sparseIntArray.put(R.id.layout_bulb_install, 3);
        sparseIntArray.put(R.id.ll_info, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip, 6);
        sparseIntArray.put(R.id.iv_enable_pairing, 7);
        sparseIntArray.put(R.id.tv_tip2, 8);
        sparseIntArray.put(R.id.tv_bottom_tip, 9);
    }

    public FragmentSubgRemoveBatteryInsulationTabBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f35529w, f35530x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35528p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35528p;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35528p = fVar;
        synchronized (this) {
            this.f35534v |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35527o = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35534v;
            this.f35534v = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35518a.setOnClickListener(this.f35533s);
            this.f35519b.setOnClickListener(this.f35532r);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35534v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35534v = 4L;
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

    private FragmentSubgRemoveBatteryInsulationTabBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[7], (RelativeLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[8], (TextView) objArr[5]);
        this.f35534v = -1L;
        this.f35518a.setTag(null);
        this.f35519b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35531q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35532r = new a(this, 1);
        this.f35533s = new a(this, 2);
        invalidateAll();
    }
}
