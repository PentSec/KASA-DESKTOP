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
public class FragmentSubGSaveSettingBindingImpl extends FragmentSubGSaveSettingBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f35270p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f35271q;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f35272i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f35273k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f35274o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f35271q = sparseIntArray;
        sparseIntArray.put(R.id.image_star, 2);
        sparseIntArray.put(R.id.qs_m5_ripple_bg, 3);
        sparseIntArray.put(R.id.qs_device, 4);
        sparseIntArray.put(R.id.qs_tv_status, 5);
    }

    public FragmentSubGSaveSettingBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f35270p, f35271q));
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        f fVar = this.f35269g;
        if (fVar != null) {
            fVar.onClick(view);
        }
    }

    public void d(@Nullable f fVar) {
        this.f35269g = fVar;
        synchronized (this) {
            this.f35274o |= 2;
        }
        notifyPropertyChanged(BR.presenter);
        super.requestRebind();
    }

    public void e(@Nullable SubGViewModel subGViewModel) {
        this.f35268f = subGViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f35274o;
            this.f35274o = 0L;
        }
        if ((j11 & 4) != 0) {
            this.f35264b.setOnClickListener(this.f35273k);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f35274o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f35274o = 4L;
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

    private FragmentSubGSaveSettingBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (TPRippleBackground) objArr[3], (TextView) objArr[5]);
        this.f35274o = -1L;
        this.f35264b.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f35272i = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        this.f35273k = new a(this, 1);
        invalidateAll();
    }
}
