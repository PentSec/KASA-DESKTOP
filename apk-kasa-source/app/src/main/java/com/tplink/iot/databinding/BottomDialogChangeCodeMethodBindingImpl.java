package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class BottomDialogChangeCodeMethodBindingImpl extends BottomDialogChangeCodeMethodBinding {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30734q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30735r;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30736k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    private final ImageView f30737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f30738p;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30735r = sparseIntArray;
        sparseIntArray.put(R.id.icon, 3);
        sparseIntArray.put(R.id.subtitle_text, 4);
        sparseIntArray.put(R.id.alternative_method_title, 5);
        sparseIntArray.put(R.id.alternative_method_subtitle, 6);
        sparseIntArray.put(R.id.tv_support_guide, 7);
    }

    public BottomDialogChangeCodeMethodBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f30734q, f30735r));
    }

    @Override // com.tplink.iot.databinding.BottomDialogChangeCodeMethodBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30732g = onClickListener;
        synchronized (this) {
            this.f30738p |= 2;
        }
        notifyPropertyChanged(26);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.BottomDialogChangeCodeMethodBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f30733i = onClickListener;
        synchronized (this) {
            this.f30738p |= 1;
        }
        notifyPropertyChanged(BR.sendClickListener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30738p;
            this.f30738p = 0L;
        }
        View.OnClickListener onClickListener = this.f30733i;
        View.OnClickListener onClickListener2 = this.f30732g;
        long j12 = 5 & j11;
        long j13 = j11 & 6;
        if (j12 != 0) {
            this.f30728c.setOnClickListener(onClickListener);
        }
        if (j13 != 0) {
            this.f30737o.setOnClickListener(onClickListener2);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30738p != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30738p = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (179 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (26 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private BottomDialogChangeCodeMethodBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[6], (TextView) objArr[5], (TextView) objArr[2], (ImageView) objArr[3], (TextView) objArr[4], (TextView) objArr[7]);
        this.f30738p = -1L;
        this.f30728c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30736k = linearLayout;
        linearLayout.setTag(null);
        ImageView imageView = (ImageView) objArr[1];
        this.f30737o = imageView;
        imageView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
