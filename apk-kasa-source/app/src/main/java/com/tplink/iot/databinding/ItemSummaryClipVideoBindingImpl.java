package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.tplink.iot.Utils.extension.b;
import com.tplink.iot.dailysummary.model.SummaryClipItem;
import com.tplink.iot.dailysummary.view.adapter.a;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class ItemSummaryClipVideoBindingImpl extends ItemSummaryClipVideoBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36757k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36758o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final View f36760g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36761i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36758o = sparseIntArray;
        sparseIntArray.put(R.id.iv_no_video, 5);
    }

    public ItemSummaryClipVideoBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36757k, f36758o));
    }

    @Override // com.tplink.iot.databinding.ItemSummaryClipVideoBinding
    public void d(@Nullable SummaryClipItem summaryClipItem) {
        this.f36756e = summaryClipItem;
        synchronized (this) {
            this.f36761i |= 1;
        }
        notifyPropertyChanged(24);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        boolean choosed;
        String durationString;
        synchronized (this) {
            j11 = this.f36761i;
            this.f36761i = 0L;
        }
        SummaryClipItem summaryClipItem = this.f36756e;
        long j12 = j11 & 3;
        if (j12 == 0 || summaryClipItem == null) {
            choosed = false;
            durationString = null;
        } else {
            choosed = summaryClipItem.getChoosed();
            durationString = summaryClipItem.getDurationString();
        }
        if (j12 != 0) {
            b.k(this.f36753b, choosed);
            a.a(this.f36754c, summaryClipItem);
            b.k(this.f36760g, choosed);
            TextViewBindingAdapter.setText(this.f36755d, durationString);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36761i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36761i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (24 != i11) {
            return false;
        }
        d((SummaryClipItem) obj);
        return true;
    }

    private ItemSummaryClipVideoBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[5], (ImageView) objArr[3], (ImageView) objArr[1], (TextView) objArr[4]);
        this.f36761i = -1L;
        this.f36753b.setTag(null);
        this.f36754c.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36759f = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[2];
        this.f36760g = view2;
        view2.setTag(null);
        this.f36755d.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
