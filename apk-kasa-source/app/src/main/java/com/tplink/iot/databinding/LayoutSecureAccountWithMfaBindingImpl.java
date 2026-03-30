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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutSecureAccountWithMfaBindingImpl extends LayoutSecureAccountWithMfaBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f38053p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f38054q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final RelativeLayout f38055k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f38056o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f38054q = sparseIntArray;
        sparseIntArray.put(R.id.close, 2);
        sparseIntArray.put(R.id.center_image, 3);
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.subtitle_1, 5);
        sparseIntArray.put(R.id.subtitle_2, 6);
        sparseIntArray.put(R.id.btn_turn_on_off_mfa, 7);
    }

    public LayoutSecureAccountWithMfaBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f38053p, f38054q));
    }

    @Override // com.tplink.iot.databinding.LayoutSecureAccountWithMfaBinding
    public void d(@Nullable Boolean bool) {
        this.f38052i = bool;
        synchronized (this) {
            this.f38056o |= 1;
        }
        notifyPropertyChanged(83);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int colorFromResource;
        TextView textView;
        int i11;
        synchronized (this) {
            j11 = this.f38056o;
            this.f38056o = 0L;
        }
        Boolean bool = this.f38052i;
        long j12 = j11 & 3;
        if (j12 != 0) {
            boolean zSafeUnbox = ViewDataBinding.safeUnbox(bool);
            if (j12 != 0) {
                j11 |= zSafeUnbox ? 8L : 4L;
            }
            if (zSafeUnbox) {
                textView = this.f38045a;
                i11 = R.color.common_iot_main_blue;
            } else {
                textView = this.f38045a;
                i11 = R.color.color_3742FA;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(textView, i11);
        } else {
            colorFromResource = 0;
        }
        if ((j11 & 3) != 0) {
            this.f38045a.setTextColor(colorFromResource);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f38056o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f38056o = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (83 != i11) {
            return false;
        }
        d((Boolean) obj);
        return true;
    }

    private LayoutSecureAccountWithMfaBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[1], (TextView) objArr[7], (ImageView) objArr[3], (ImageView) objArr[2], (TextView) objArr[5], (TextView) objArr[6], (TextView) objArr[4]);
        this.f38056o = -1L;
        this.f38045a.setTag(null);
        RelativeLayout relativeLayout = (RelativeLayout) objArr[0];
        this.f38055k = relativeLayout;
        relativeLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
