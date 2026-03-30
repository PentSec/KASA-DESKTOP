package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.debug.floatingwindow.DebugBindingAdaptersKt;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutDebugFloatingWindowBindingImpl extends LayoutDebugFloatingWindowBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f37055r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f37056s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final LinearLayout f37057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f37058q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f37056s = sparseIntArray;
        sparseIntArray.put(R.id.iv_show_btn, 5);
        sparseIntArray.put(R.id.tv_debug_info_empty_hint, 6);
        sparseIntArray.put(R.id.rv_info_cards, 7);
        sparseIntArray.put(R.id.rv_setting_cards, 8);
    }

    public LayoutDebugFloatingWindowBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 9, f37055r, f37056s));
    }

    private boolean i(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37058q |= 1;
        }
        return true;
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f37058q |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        synchronized (this) {
            j11 = this.f37058q;
            this.f37058q = 0L;
        }
        ObservableBoolean observableBoolean = this.f37053k;
        ObservableBoolean observableBoolean2 = this.f37054o;
        long j12 = j11 & 7;
        if (j12 != 0) {
            z11 = observableBoolean != null ? observableBoolean.get() : false;
            if (j12 != 0) {
                j11 = z11 ? j11 | 16 | 64 : j11 | 8 | 32;
            }
        } else {
            z11 = false;
        }
        long j13 = 6 & j11;
        if (j13 != 0) {
            z12 = observableBoolean2 != null ? observableBoolean2.get() : false;
            z13 = !z12;
        } else {
            z12 = false;
            z13 = false;
        }
        if ((80 & j11) != 0) {
            if (observableBoolean2 != null) {
                z12 = observableBoolean2.get();
            }
            if ((64 & j11) != 0) {
                z13 = !z12;
            }
        }
        long j14 = j11 & 7;
        if (j14 != 0) {
            z = z11 ? z12 : false;
            z14 = z11 ? z13 : false;
        } else {
            z14 = false;
        }
        if (j14 != 0) {
            DebugBindingAdaptersKt.d(this.f37045a, z);
            DebugBindingAdaptersKt.d(this.f37046b, z14);
        }
        if (j13 != 0) {
            DebugBindingAdaptersKt.c(this.f37045a, z12);
            DebugBindingAdaptersKt.c(this.f37046b, z13);
        }
        if ((j11 & 5) != 0) {
            DebugBindingAdaptersKt.d(this.f37047c, z11);
            DebugBindingAdaptersKt.d(this.f37049e, z11);
        }
    }

    @Override // com.tplink.iot.databinding.LayoutDebugFloatingWindowBinding
    public void f(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f37053k = observableBoolean;
        synchronized (this) {
            this.f37058q |= 1;
        }
        notifyPropertyChanged(72);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutDebugFloatingWindowBinding
    public void h(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f37054o = observableBoolean;
        synchronized (this) {
            this.f37058q |= 2;
        }
        notifyPropertyChanged(82);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f37058q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f37058q = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((ObservableBoolean) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return j((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (72 == i11) {
            f((ObservableBoolean) obj);
        } else {
            if (82 != i11) {
                return false;
            }
            h((ObservableBoolean) obj);
        }
        return true;
    }

    private LayoutDebugFloatingWindowBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (CardView) objArr[3], (CardView) objArr[4], (ImageView) objArr[2], (ImageView) objArr[5], (ImageView) objArr[1], (RecyclerView) objArr[7], (RecyclerView) objArr[8], (TextView) objArr[6]);
        this.f37058q = -1L;
        this.f37045a.setTag(null);
        this.f37046b.setTag(null);
        this.f37047c.setTag(null);
        this.f37049e.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f37057p = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
