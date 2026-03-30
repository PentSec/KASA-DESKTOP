package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import gp.f;
import vv.b;
import wr.c;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraPreviewSortBindingImpl extends ItemCameraPreviewSortBinding implements c.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36207s = null;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36208v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36209p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final View.OnTouchListener f36210q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f36211r;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36208v = sparseIntArray;
        sparseIntArray.put(R.id.icon, 4);
    }

    public ItemCameraPreviewSortBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f36207s, f36208v));
    }

    @Override // wr.c.a
    public final boolean b(int i11, View view, MotionEvent motionEvent) {
        RecyclerView.ViewHolder viewHolder = this.f36205k;
        f fVar = this.f36206o;
        if (fVar != null) {
            return fVar.a(view, motionEvent, viewHolder);
        }
        return false;
    }

    public void d(@Nullable String str) {
        this.f36202f = str;
    }

    public void e(@Nullable String str) {
        this.f36204i = str;
        synchronized (this) {
            this.f36211r |= 1;
        }
        notifyPropertyChanged(13);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f36211r;
            this.f36211r = 0L;
        }
        String str = this.f36204i;
        String str2 = this.f36203g;
        long j12 = 96 & j11;
        if ((65 & j11) != 0) {
            TextViewBindingAdapter.setText(this.f36198b, str);
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f36199c, str2);
        }
        if ((j11 & 64) != 0) {
            b.J(this.f36200d, this.f36210q);
        }
    }

    public void f(@Nullable String str) {
        this.f36203g = str;
        synchronized (this) {
            this.f36211r |= 32;
        }
        notifyPropertyChanged(14);
        super.requestRebind();
    }

    public void h(@Nullable f fVar) {
        this.f36206o = fVar;
        synchronized (this) {
            this.f36211r |= 16;
        }
        notifyPropertyChanged(BR.moveListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36211r != 0;
        }
    }

    public void i(@Nullable Integer num) {
        this.f36201e = num;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36211r = 64L;
        }
        requestRebind();
    }

    public void j(@Nullable RecyclerView.ViewHolder viewHolder) {
        this.f36205k = viewHolder;
        synchronized (this) {
            this.f36211r |= 8;
        }
        notifyPropertyChanged(BR.viewHolder);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (13 == i11) {
            e((String) obj);
        } else if (161 == i11) {
            i((Integer) obj);
        } else if (12 == i11) {
            d((String) obj);
        } else if (219 == i11) {
            j((RecyclerView.ViewHolder) obj);
        } else if (145 == i11) {
            h((f) obj);
        } else {
            if (14 != i11) {
                return false;
            }
            f((String) obj);
        }
        return true;
    }

    private ItemCameraPreviewSortBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[4], (TextView) objArr[2], (TextView) objArr[1], (ImageView) objArr[3]);
        this.f36211r = -1L;
        this.f36198b.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36209p = constraintLayout;
        constraintLayout.setTag(null);
        this.f36199c.setTag(null);
        this.f36200d.setTag(null);
        setRootTag(view);
        this.f36210q = new c(this, 1);
        invalidateAll();
    }
}
