package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.Converters;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import bu.a;
import com.tplink.kasa_android.R;
import cu.b;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotCleanSettingCardBindingImpl extends ItemRobotCleanSettingCardBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36537i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36538k = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f36539g;

    public ItemRobotCleanSettingCardBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 5, f36537i, f36538k));
    }

    @Override // com.tplink.iot.databinding.ItemRobotCleanSettingCardBinding
    public void d(@Nullable b bVar) {
        this.f36536f = bVar;
        synchronized (this) {
            this.f36539g |= 1;
        }
        notifyPropertyChanged(32);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String mText;
        int i11;
        int colorFromResource;
        int colorFromResource2;
        Integer mIconResId;
        boolean mEnable;
        boolean mSelected;
        TextView textView;
        int i12;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f36539g;
            this.f36539g = 0L;
        }
        b bVar = this.f36536f;
        long j14 = j11 & 3;
        Integer num = null;
        if (j14 != 0) {
            if (bVar != null) {
                mEnable = bVar.getMEnable();
                mSelected = bVar.getMSelected();
                mText = bVar.getMText();
                mIconResId = bVar.getMIconResId();
            } else {
                mIconResId = null;
                mText = null;
                mEnable = false;
                mSelected = false;
            }
            if (j14 != 0) {
                j11 |= mEnable ? 8L : 4L;
            }
            if ((j11 & 3) != 0) {
                if (mSelected) {
                    j12 = j11 | 32;
                    j13 = 512;
                } else {
                    j12 = j11 | 16;
                    j13 = 256;
                }
                j11 = j12 | j13;
            }
            int i13 = mEnable ? 8 : 0;
            colorFromResource2 = ViewDataBinding.getColorFromResource(this.f36533c, mSelected ? R.color.common_iot_main_blue_8 : R.color.white);
            if (mSelected) {
                textView = this.f36534d;
                i12 = R.color.common_iot_main_blue;
            } else {
                textView = this.f36534d;
                i12 = R.color.text_black;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(textView, i12);
            boolean z11 = mIconResId == null;
            if ((j11 & 3) != 0) {
                j11 |= z11 ? 128L : 64L;
            }
            i = z11 ? 8 : 0;
            int i14 = i13;
            num = mIconResId;
            i11 = i14;
        } else {
            mText = null;
            i11 = 0;
            colorFromResource = 0;
            colorFromResource2 = 0;
        }
        if ((j11 & 3) != 0) {
            this.f36532b.setVisibility(i);
            a.a(this.f36532b, num);
            ViewBindingAdapter.setBackground(this.f36533c, Converters.convertColorToDrawable(colorFromResource2));
            TextViewBindingAdapter.setText(this.f36534d, mText);
            this.f36534d.setTextColor(colorFromResource);
            this.f36535e.setVisibility(i11);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36539g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36539g = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (32 != i11) {
            return false;
        }
        d((b) obj);
        return true;
    }

    private ItemRobotCleanSettingCardBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[0], (ImageView) objArr[2], (ConstraintLayout) objArr[1], (TextView) objArr[3], (View) objArr[4]);
        this.f36539g = -1L;
        this.f36531a.setTag(null);
        this.f36532b.setTag(null);
        this.f36533c.setTag(null);
        this.f36534d.setTag(null);
        this.f36535e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
