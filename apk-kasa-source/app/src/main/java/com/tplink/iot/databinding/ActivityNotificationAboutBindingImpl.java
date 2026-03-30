package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.viewmodel.notification.MessagePushViewModel;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityNotificationAboutBindingImpl extends ActivityNotificationAboutBinding {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f28494i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f28495k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final LinearLayout f28496f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f28497g;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f28495k = sparseIntArray;
        sparseIntArray.put(R.id.ll_toolbar, 3);
    }

    public ActivityNotificationAboutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 4, f28494i, f28495k));
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationAboutBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f28493e = onClickListener;
        synchronized (this) {
            this.f28497g |= 2;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityNotificationAboutBinding
    public void e(@Nullable MessagePushViewModel messagePushViewModel) {
        this.f28492d = messagePushViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        synchronized (this) {
            j11 = this.f28497g;
            this.f28497g = 0L;
        }
        View.OnClickListener onClickListener = this.f28493e;
        if ((j11 & 6) != 0) {
            this.f28489a.setOnClickListener(onClickListener);
            this.f28490b.setOnClickListener(onClickListener);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f28497g != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f28497g = 4L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 == i11) {
            e((MessagePushViewModel) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            d((View.OnClickListener) obj);
        }
        return true;
    }

    private ActivityNotificationAboutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (CardView) objArr[2], (ImageView) objArr[1], (LinearLayout) objArr[3]);
        this.f28497g = -1L;
        this.f28489a.setTag(null);
        this.f28490b.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f28496f = linearLayout;
        linearLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
