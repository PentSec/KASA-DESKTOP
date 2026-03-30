package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;
import u7.h;

/* JADX INFO: loaded from: classes4.dex */
public class ItemAddPatrolMarkPointBindingImpl extends ItemAddPatrolMarkPointBinding {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36127g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36128i = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    private final TextView f36130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f36131f;

    public ItemAddPatrolMarkPointBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 3, f36127g, f36128i));
    }

    private boolean d(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36131f |= 1;
        }
        return true;
    }

    public void e(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(0, observableBoolean);
        this.f36126c = observableBoolean;
        synchronized (this) {
            this.f36131f |= 1;
        }
        notifyPropertyChanged(111);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        Drawable drawable;
        synchronized (this) {
            j11 = this.f36131f;
            this.f36131f = 0L;
        }
        ObservableBoolean observableBoolean = this.f36126c;
        View.OnClickListener onClickListener = this.f36125b;
        boolean z11 = false;
        int colorFromResource = 0;
        View.OnClickListener onClickListener2 = null;
        if ((j11 & 7) != 0) {
            boolean z12 = observableBoolean != null ? observableBoolean.get() : false;
            if ((j11 & 5) != 0) {
                j11 |= z12 ? 16L : 8L;
            }
            if ((j11 & 7) != 0) {
                j11 |= z12 ? 64L : 32L;
            }
            long j12 = j11 & 5;
            if (j12 != 0) {
                boolean z13 = !z12;
                drawable = AppCompatResources.getDrawable(this.f36124a.getContext(), z12 ? 2131231810 : h.add);
                if (j12 != 0) {
                    j11 |= z13 ? 256L : 128L;
                }
                colorFromResource = ViewDataBinding.getColorFromResource(this.f36130e, z13 ? R.color.common_iot_main_blue : R.color.text_grey);
            } else {
                drawable = null;
            }
            int i12 = colorFromResource;
            z11 = z12;
            i11 = i12;
        } else {
            i11 = 0;
            drawable = null;
        }
        long j13 = 7 & j11;
        if (j13 != 0) {
            if (z11) {
                onClickListener = null;
            }
            onClickListener2 = onClickListener;
        }
        if ((j11 & 5) != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f36124a, drawable);
            this.f36130e.setTextColor(i11);
        }
        if (j13 != 0) {
            this.f36129d.setOnClickListener(onClickListener2);
        }
    }

    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f36125b = onClickListener;
        synchronized (this) {
            this.f36131f |= 2;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36131f != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36131f = 4L;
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
        if (111 == i11) {
            e((ObservableBoolean) obj);
        } else {
            if (125 != i11) {
                return false;
            }
            f((View.OnClickListener) obj);
        }
        return true;
    }

    private ItemAddPatrolMarkPointBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (ImageView) objArr[1]);
        this.f36131f = -1L;
        this.f36124a.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36129d = linearLayout;
        linearLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f36130e = textView;
        textView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
