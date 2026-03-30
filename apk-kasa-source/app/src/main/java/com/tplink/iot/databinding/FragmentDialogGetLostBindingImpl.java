package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import vv.f;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentDialogGetLostBindingImpl extends FragmentDialogGetLostBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f32660p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f32661q;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f32662g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32663i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f32664k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f32665o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f32661q = sparseIntArray;
        sparseIntArray.put(R.id.onBoarding_get_lost_title, 3);
        sparseIntArray.put(R.id.onBoarding_get_lost_tv, 4);
        sparseIntArray.put(R.id.onBoarding_get_lost_wifi_tv, 5);
    }

    public FragmentDialogGetLostBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f32660p, f32661q));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        if (i11 == 1) {
            f fVar = this.f32659f;
            if (fVar != null) {
                fVar.onClick(view);
                return;
            }
            return;
        }
        if (i11 != 2) {
            return;
        }
        f fVar2 = this.f32659f;
        if (fVar2 != null) {
            fVar2.onClick(view);
        }
    }

    @Override // com.tplink.iot.databinding.FragmentDialogGetLostBinding
    public void d(@Nullable f fVar) {
        this.f32659f = fVar;
        synchronized (this) {
            this.f32665o |= 1;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f32665o;
            this.f32665o = 0L;
        }
        if ((j11 & 2) != 0) {
            this.f32654a.setOnClickListener(this.f32664k);
            this.f32656c.setOnClickListener(this.f32663i);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f32665o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f32665o = 2L;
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

    private FragmentDialogGetLostBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (TextView) objArr[3], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[5]);
        this.f32665o = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f32662g = relativeLayout;
        relativeLayout.setTag(null);
        this.f32654a.setTag(null);
        this.f32656c.setTag(null);
        setRootTag(view);
        this.f32663i = new a(this, 1);
        this.f32664k = new a(this, 2);
        invalidateAll();
    }
}
