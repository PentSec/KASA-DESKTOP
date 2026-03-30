package com.tplink.iot.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.ipcamera.play.SelectDeviceViewModel;
import gp.d;
import vv.b;
import wr.a;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraSelectDeviceBindingImpl extends ItemCameraSelectDeviceBinding implements a.InterfaceC0791a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36219q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36220r = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36221i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final View f36222k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final View.OnClickListener f36223o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f36224p;

    public ItemCameraSelectDeviceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36219q, f36220r));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36224p |= 1;
        }
        return true;
    }

    @Override // wr.a.InterfaceC0791a
    public final void a(int i11, View view) {
        d dVar = this.f36217f;
        Integer num = this.f36218g;
        if (dVar != null) {
            dVar.c(view, ViewDataBinding.safeUnbox(num));
        }
    }

    public void e(@Nullable d dVar) {
        this.f36217f = dVar;
        synchronized (this) {
            this.f36224p |= 8;
        }
        notifyPropertyChanged(23);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        Drawable drawable;
        String str;
        String str2;
        boolean z13;
        String str3;
        String str4;
        Context context;
        int i11;
        boolean z14;
        String str5;
        synchronized (this) {
            j11 = this.f36224p;
            this.f36224p = 0L;
        }
        SelectDeviceViewModel.a aVar = this.f36216e;
        Integer num = this.f36218g;
        float f11 = 0.0f;
        if ((j11 & 19) != 0) {
            long j12 = j11 & 18;
            if (j12 != 0) {
                if (aVar != null) {
                    str5 = aVar.f59382d;
                    z14 = aVar.f59381c;
                    z13 = aVar.f59380b;
                    str3 = aVar.f59383e;
                } else {
                    z13 = false;
                    z14 = false;
                    str3 = null;
                    str5 = null;
                }
                if (j12 != 0) {
                    j11 |= z14 ? 256L : 128L;
                }
                z12 = !z14;
                String str6 = str5;
                f11 = z14 ? 0.4f : 1.0f;
                str4 = str6;
            } else {
                z12 = false;
                z13 = false;
                str3 = null;
                str4 = null;
            }
            ObservableBoolean observableBoolean = aVar != null ? aVar.f59385g : null;
            updateRegistration(0, observableBoolean);
            boolean z15 = observableBoolean != null ? observableBoolean.get() : false;
            if ((j11 & 19) != 0) {
                j11 |= z15 ? 64L : 32L;
            }
            if (z15) {
                context = this.f36212a.getContext();
                i11 = 2131235597;
            } else {
                context = this.f36212a.getContext();
                i11 = 2131235095;
            }
            String str7 = str3;
            drawable = AppCompatResources.getDrawable(context, i11);
            z11 = z13;
            str2 = str4;
            str = str7;
        } else {
            z11 = false;
            z12 = false;
            drawable = null;
            str = null;
            str2 = null;
        }
        long j13 = 20 & j11;
        boolean z16 = (j13 == 0 || ViewDataBinding.safeUnbox(num) == 0) ? false : true;
        if ((j11 & 18) != 0) {
            if (ViewDataBinding.getBuildSdkInt() >= 11) {
                this.f36212a.setAlpha(f11);
            }
            TextViewBindingAdapter.setText(this.f36213b, str);
            b.N(this.f36214c, str2, false);
            this.f36221i.setEnabled(z12);
            b.f0(this.f36215d, z11);
        }
        if ((j11 & 19) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f36212a, drawable);
        }
        if ((j11 & 16) != 0) {
            this.f36221i.setOnClickListener(this.f36223o);
        }
        if (j13 != 0) {
            b.f0(this.f36222k, z16);
        }
    }

    public void f(@Nullable SelectDeviceViewModel.a aVar) {
        this.f36216e = aVar;
        synchronized (this) {
            this.f36224p |= 2;
        }
        notifyPropertyChanged(63);
        super.requestRebind();
    }

    public void h(@Nullable Integer num) {
        this.f36218g = num;
        synchronized (this) {
            this.f36224p |= 4;
        }
        notifyPropertyChanged(BR.position);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36224p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36224p = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return d((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (63 == i11) {
            f((SelectDeviceViewModel.a) obj);
        } else if (161 == i11) {
            h((Integer) obj);
        } else {
            if (23 != i11) {
                return false;
            }
            e((d) obj);
        }
        return true;
    }

    private ItemCameraSelectDeviceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[5], (TextView) objArr[3], (ImageView) objArr[2], (TextView) objArr[4]);
        this.f36224p = -1L;
        this.f36212a.setTag(null);
        this.f36213b.setTag(null);
        this.f36214c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36221i = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[1];
        this.f36222k = view2;
        view2.setTag(null);
        this.f36215d.setTag(null);
        setRootTag(view);
        this.f36223o = new a(this, 1);
        invalidateAll();
    }
}
