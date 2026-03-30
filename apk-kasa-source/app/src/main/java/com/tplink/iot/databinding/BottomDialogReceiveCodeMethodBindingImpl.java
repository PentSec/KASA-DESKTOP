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
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class BottomDialogReceiveCodeMethodBindingImpl extends BottomDialogReceiveCodeMethodBinding {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f30763p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f30764q;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    private final LinearLayout f30765k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f30766o;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f30764q = sparseIntArray;
        sparseIntArray.put(R.id.layout_tool_bar, 3);
        sparseIntArray.put(R.id.icon, 4);
        sparseIntArray.put(R.id.title_text, 5);
        sparseIntArray.put(R.id.middle_icon, 6);
        sparseIntArray.put(R.id.subtitle_text, 7);
    }

    public BottomDialogReceiveCodeMethodBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, f30763p, f30764q));
    }

    @Override // com.tplink.iot.databinding.BottomDialogReceiveCodeMethodBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f30762i = onClickListener;
        synchronized (this) {
            this.f30766o |= 1;
        }
        notifyPropertyChanged(42);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f30766o;
            this.f30766o = 0L;
        }
        View.OnClickListener onClickListener = this.f30762i;
        if ((j11 & 3) != 0) {
            this.f30755a.setOnClickListener(onClickListener);
            this.f30756b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f30766o != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f30766o = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (42 != i11) {
            return false;
        }
        d((View.OnClickListener) obj);
        return true;
    }

    private BottomDialogReceiveCodeMethodBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (TextView) objArr[2], (ImageView) objArr[1], (ImageView) objArr[4], (LinearLayout) objArr[3], (ImageView) objArr[6], (TextView) objArr[7], (TextView) objArr[5]);
        this.f30766o = -1L;
        this.f30755a.setTag(null);
        this.f30756b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f30765k = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
