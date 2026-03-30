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
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemCameraSsidLayoutBindingImpl extends ItemCameraSsidLayoutBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36244k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36245o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f36246g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36247i;

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f36248a;

        public a a(View.OnClickListener onClickListener) {
            this.f36248a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f36248a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36245o = sparseIntArray;
        sparseIntArray.put(R.id.img_type, 2);
        sparseIntArray.put(R.id.img_signal, 3);
    }

    public ItemCameraSsidLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f36244k, f36245o));
    }

    @Override // com.tplink.iot.databinding.ItemCameraSsidLayoutBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f36243f = onClickListener;
        synchronized (this) {
            this.f36247i |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemCameraSsidLayoutBinding
    public void e(@Nullable String str) {
        this.f36242e = str;
        synchronized (this) {
            this.f36247i |= 2;
        }
        notifyPropertyChanged(BR.ssid);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        a aVarA;
        synchronized (this) {
            j11 = this.f36247i;
            this.f36247i = 0L;
        }
        View.OnClickListener onClickListener = this.f36243f;
        String str = this.f36242e;
        long j12 = 5 & j11;
        if (j12 == 0 || onClickListener == null) {
            aVarA = null;
        } else {
            a aVar = this.f36246g;
            if (aVar == null) {
                aVar = new a();
                this.f36246g = aVar;
            }
            aVarA = aVar.a(onClickListener);
        }
        if ((j11 & 6) != 0) {
            TextViewBindingAdapter.setText(this.f36240c, str);
        }
        if (j12 != 0) {
            this.f36241d.setOnClickListener(aVarA);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36247i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36247i = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (194 != i11) {
                return false;
            }
            e((String) obj);
        }
        return true;
    }

    private ItemCameraSsidLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[3], (ImageView) objArr[2], (TextView) objArr[1], (RelativeLayout) objArr[0]);
        this.f36247i = -1L;
        this.f36240c.setTag(null);
        this.f36241d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
