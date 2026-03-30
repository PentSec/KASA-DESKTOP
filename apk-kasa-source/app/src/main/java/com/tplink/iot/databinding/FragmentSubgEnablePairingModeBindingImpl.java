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
public class FragmentSubgEnablePairingModeBindingImpl extends FragmentSubgEnablePairingModeBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35407w = null;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35408x;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    private final LinearLayout f35409q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35410r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35411s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f35412v;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35408x = sparseIntArray;
        sparseIntArray.put(R.id.layout_bulb_install, 3);
        sparseIntArray.put(R.id.ll_info, 4);
        sparseIntArray.put(R.id.tv_title, 5);
        sparseIntArray.put(R.id.tv_tip, 6);
        sparseIntArray.put(R.id.tv_tip2, 7);
        sparseIntArray.put(R.id.iv_enable_pairing, 8);
        sparseIntArray.put(R.id.tv_bottom_tip, 9);
    }

    public FragmentSubgEnablePairingModeBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f35407w, f35408x));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f35406p;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f35406p;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35406p = fVar;
        synchronized (this) {
            this.f35412v |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35405o = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35412v;
            this.f35412v = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35396a.setOnClickListener(this.f35411s);
            this.f35397b.setOnClickListener(this.f35410r);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35412v != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35412v = 4L;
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

    private FragmentSubgEnablePairingModeBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Button) objArr[2], (ImageView) objArr[1], (VariousImageViewLayout) objArr[8], (RelativeLayout) objArr[3], (LinearLayout) objArr[4], (TextView) objArr[9], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[5]);
        this.f35412v = -1L;
        this.f35396a.setTag(null);
        this.f35397b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f35409q = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        this.f35410r = new a(this, 1);
        this.f35411s = new a(this, 2);
        invalidateAll();
    }
}
