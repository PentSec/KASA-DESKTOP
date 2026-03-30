package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.ImageViewBindingAdapter;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.material.card.MaterialCardView;
import com.tplink.kasa_android.R;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ItemPatrolMarkPointBindingImpl extends ItemPatrolMarkPointBinding {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36480x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36481y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    private final LinearLayout f36482r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36483s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    private final TextView f36484v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f36485w;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36481y = sparseIntArray;
        sparseIntArray.put(R.id.tv_id, 6);
        sparseIntArray.put(R.id.mcv, 7);
        sparseIntArray.put(R.id.iv_bg_mark_point, 8);
        sparseIntArray.put(R.id.iv_fg_mark_point, 9);
    }

    public ItemPatrolMarkPointBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f36480x, f36481y));
    }

    private boolean j(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36485w |= 4;
        }
        return true;
    }

    private boolean l(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36485w |= 8;
        }
        return true;
    }

    private boolean m(ObservableField<String> observableField, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36485w |= 1;
        }
        return true;
    }

    private boolean o(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f36485w |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ItemPatrolMarkPointBinding
    public void d(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(2, observableBoolean);
        this.f36477o = observableBoolean;
        synchronized (this) {
            this.f36485w |= 4;
        }
        notifyPropertyChanged(48);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemPatrolMarkPointBinding
    public void e(@Nullable ObservableField<String> observableField) {
        updateRegistration(3, observableField);
        this.f36479q = observableField;
        synchronized (this) {
            this.f36485w |= 8;
        }
        notifyPropertyChanged(116);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean z11;
        boolean z12;
        boolean z13;
        Drawable drawable;
        synchronized (this) {
            j11 = this.f36485w;
            this.f36485w = 0L;
        }
        ObservableField<String> observableField = this.f36478p;
        ObservableBoolean observableBoolean = this.f36476k;
        ObservableBoolean observableBoolean2 = this.f36477o;
        View.OnClickListener onClickListener = this.f36475i;
        ObservableField<String> observableField2 = this.f36479q;
        String str = ((j11 & 33) == 0 || observableField == null) ? null : observableField.get();
        if ((54 & j11) != 0) {
            z11 = observableBoolean != null ? observableBoolean.get() : false;
            if ((j11 & 50) != 0) {
                j11 |= z11 ? 512L : 256L;
            }
            if ((j11 & 38) != 0) {
                j11 = z11 ? j11 | PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : j11 | PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
        } else {
            z11 = false;
        }
        if ((j11 & 36) != 0) {
            z = observableBoolean2 != null ? observableBoolean2.get() : false;
            if ((j11 & PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) != 0) {
                j11 = z ? j11 | 128 : j11 | 64;
            }
            z12 = !z;
        } else {
            z12 = false;
        }
        String str2 = ((j11 & 40) == 0 || observableField2 == null) ? null : observableField2.get();
        long j12 = j11 & PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
        if (j12 != 0) {
            if (observableBoolean2 != null) {
                z = observableBoolean2.get();
            }
            if (j12 != 0) {
                j11 = z ? j11 | 128 : j11 | 64;
            }
            drawable = AppCompatResources.getDrawable(this.f36470c.getContext(), z ? 2131233191 : 2131233190);
            z13 = z;
        } else {
            z13 = z;
            drawable = null;
        }
        long j13 = j11 & 50;
        if (j13 == 0 || z11) {
            onClickListener = null;
        }
        long j14 = 38 & j11;
        Drawable drawable2 = j14 != 0 ? z11 ? AppCompatResources.getDrawable(this.f36470c.getContext(), 2131233229) : drawable : null;
        if (j14 != 0) {
            ImageViewBindingAdapter.setImageDrawable(this.f36470c, drawable2);
        }
        if (j13 != 0) {
            this.f36483s.setOnClickListener(onClickListener);
        }
        if ((j11 & 33) != 0) {
            TextViewBindingAdapter.setText(this.f36484v, str);
            TextViewBindingAdapter.setText(this.f36474g, str);
        }
        if ((j11 & 36) != 0) {
            b.f0(this.f36484v, z12);
            b.f0(this.f36473f, z13);
            b.f0(this.f36474g, z13);
        }
        if ((j11 & 40) != 0) {
            TextViewBindingAdapter.setText(this.f36473f, str2);
        }
    }

    @Override // com.tplink.iot.databinding.ItemPatrolMarkPointBinding
    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f36475i = onClickListener;
        synchronized (this) {
            this.f36485w |= 16;
        }
        notifyPropertyChanged(BR.listener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ItemPatrolMarkPointBinding
    public void h(@Nullable ObservableField<String> observableField) {
        updateRegistration(0, observableField);
        this.f36478p = observableField;
        synchronized (this) {
            this.f36485w |= 1;
        }
        notifyPropertyChanged(BR.markPointName);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36485w != 0;
        }
    }

    @Override // com.tplink.iot.databinding.ItemPatrolMarkPointBinding
    public void i(@Nullable ObservableBoolean observableBoolean) {
        updateRegistration(1, observableBoolean);
        this.f36476k = observableBoolean;
        synchronized (this) {
            this.f36485w |= 2;
        }
        notifyPropertyChanged(BR.sortMode);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36485w = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return m((ObservableField) obj, i12);
        }
        if (i11 == 1) {
            return o((ObservableBoolean) obj, i12);
        }
        if (i11 == 2) {
            return j((ObservableBoolean) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return l((ObservableField) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (139 == i11) {
            h((ObservableField) obj);
        } else if (188 == i11) {
            i((ObservableBoolean) obj);
        } else if (48 == i11) {
            d((ObservableBoolean) obj);
        } else if (125 == i11) {
            f((View.OnClickListener) obj);
        } else {
            if (116 != i11) {
                return false;
            }
            e((ObservableField) obj);
        }
        return true;
    }

    private ItemPatrolMarkPointBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (ImageView) objArr[8], (ImageView) objArr[9], (ImageView) objArr[5], (MaterialCardView) objArr[7], (TextView) objArr[6], (TextView) objArr[4], (TextView) objArr[3]);
        this.f36485w = -1L;
        this.f36470c.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f36482r = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[1];
        this.f36483s = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) objArr[2];
        this.f36484v = textView;
        textView.setTag(null);
        this.f36473f.setTag(null);
        this.f36474g.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
