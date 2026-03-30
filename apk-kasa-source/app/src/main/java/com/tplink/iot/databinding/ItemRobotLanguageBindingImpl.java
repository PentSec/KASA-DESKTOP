package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.VoicePackage;

/* JADX INFO: loaded from: classes4.dex */
public class ItemRobotLanguageBindingImpl extends ItemRobotLanguageBinding {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f36582k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f36583o;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f36584g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f36585i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f36583o = sparseIntArray;
        sparseIntArray.put(R.id.iv_check, 3);
        sparseIntArray.put(R.id.iv_loading, 4);
        sparseIntArray.put(R.id.bottom_divider, 5);
    }

    public ItemRobotLanguageBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 6, f36582k, f36583o));
    }

    @Override // com.tplink.iot.databinding.ItemRobotLanguageBinding
    public void d(@Nullable VoicePackage voicePackage) {
        this.f36581f = voicePackage;
        synchronized (this) {
            this.f36585i |= 1;
        }
        notifyPropertyChanged(113);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String title;
        String name;
        synchronized (this) {
            j11 = this.f36585i;
            this.f36585i = 0L;
        }
        VoicePackage voicePackage = this.f36581f;
        long j12 = j11 & 3;
        if (j12 == 0 || voicePackage == null) {
            title = null;
            name = null;
        } else {
            title = voicePackage.getTitle();
            name = voicePackage.getName();
        }
        if (j12 != 0) {
            TextViewBindingAdapter.setText(this.f36579d, name);
            TextViewBindingAdapter.setText(this.f36580e, title);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f36585i != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f36585i = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (113 != i11) {
            return false;
        }
        d((VoicePackage) obj);
        return true;
    }

    private ItemRobotLanguageBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (View) objArr[5], (AppCompatImageView) objArr[3], (AppCompatImageView) objArr[4], (AppCompatTextView) objArr[2], (AppCompatTextView) objArr[1]);
        this.f36585i = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f36584g = constraintLayout;
        constraintLayout.setTag(null);
        this.f36579d.setTag(null);
        this.f36580e.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
