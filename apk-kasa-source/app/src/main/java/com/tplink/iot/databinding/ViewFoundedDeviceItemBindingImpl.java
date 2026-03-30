package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ViewFoundedDeviceItemBindingImpl extends ViewFoundedDeviceItemBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38700k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38701o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f38703g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f38704i;

    public static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View.OnClickListener f38705a;

        public a a(View.OnClickListener onClickListener) {
            this.f38705a = onClickListener;
            if (onClickListener == null) {
                return null;
            }
            return this;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f38705a.onClick(view);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38701o = sparseIntArray;
        sparseIntArray.put(R.id.device_photo, 1);
        sparseIntArray.put(R.id.name, 2);
        sparseIntArray.put(R.id.mac, 3);
        sparseIntArray.put(R.id.check_box, 4);
    }

    public ViewFoundedDeviceItemBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f38700k, f38701o));
    }

    @Override // com.tplink.iot.databinding.ViewFoundedDeviceItemBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f38699e = onClickListener;
        synchronized (this) {
            this.f38704i |= 1;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        a aVarA;
        synchronized (this) {
            j11 = this.f38704i;
            this.f38704i = 0L;
        }
        View.OnClickListener onClickListener = this.f38699e;
        long j12 = j11 & 3;
        if (j12 == 0 || onClickListener == null) {
            aVarA = null;
        } else {
            a aVar = this.f38703g;
            if (aVar == null) {
                aVar = new a();
                this.f38703g = aVar;
            }
            aVarA = aVar.a(onClickListener);
        }
        if (j12 != 0) {
            this.f38702f.setOnClickListener(aVarA);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38704i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38704i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (125 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private ViewFoundedDeviceItemBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CheckBox) objArr[4], (ImageView) objArr[1], (TextView) objArr[3], (TextView) objArr[2]);
        this.f38704i = -1L;
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38702f = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
