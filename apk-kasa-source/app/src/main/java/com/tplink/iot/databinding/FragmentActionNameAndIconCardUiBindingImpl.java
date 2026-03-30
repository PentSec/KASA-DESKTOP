package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.constraintlayout.widget.Guideline;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentActionNameAndIconCardUiBindingImpl extends FragmentActionNameAndIconCardUiBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts L = null;

    @Nullable
    private static final SparseIntArray M;

    @NonNull
    private final Group A;

    @NonNull
    private final Group B;

    @NonNull
    private final Group H;
    private long I;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31182z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_action_name_and_icon, 8);
        sparseIntArray.put(R.id.btn_action_name_and_icon_done, 9);
        sparseIntArray.put(R.id.toolbar_action_name_and_icon_title, 10);
        sparseIntArray.put(R.id.cv_action_name, 11);
        sparseIntArray.put(R.id.tv_action_icon_title, 12);
        sparseIntArray.put(R.id.cv_action_icon, 13);
        sparseIntArray.put(R.id.recycler_view_action_icon, 14);
        sparseIntArray.put(R.id.tv_action_effective_time_title, 15);
        sparseIntArray.put(R.id.cv_effective_time_item, 16);
        sparseIntArray.put(R.id.layout_effective_time_item, 17);
        sparseIntArray.put(R.id.iv_effective_time_more, 18);
        sparseIntArray.put(R.id.guideline_effective_time_item, 19);
        sparseIntArray.put(R.id.tv_effective_time_tips, 20);
    }

    public FragmentActionNameAndIconCardUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 21, L, M));
    }

    private boolean e(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 4;
        }
        return true;
    }

    private boolean f(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 2;
        }
        return true;
    }

    private boolean h(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 8;
        }
        return true;
    }

    private boolean i(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentActionNameAndIconCardUiBinding
    public void d(@Nullable ActionSetupViewModel actionSetupViewModel) {
        this.f31181y = actionSetupViewModel;
        synchronized (this) {
            this.I |= 16;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentActionNameAndIconCardUiBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.I != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.I = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return f((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return e((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (2 != i11) {
            return false;
        }
        d((ActionSetupViewModel) obj);
        return true;
    }

    private FragmentActionNameAndIconCardUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[9], (CardView) objArr[13], (CardView) objArr[11], (CardView) objArr[16], (DrawableEditText) objArr[1], (Guideline) objArr[19], (ImageView) objArr[18], (ConstraintLayout) objArr[17], (RecyclerView) objArr[14], (Toolbar) objArr[8], (TextView) objArr[10], (TextView) objArr[15], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[20], (TextView) objArr[4], (TextView) objArr[6]);
        this.I = -1L;
        this.f31168e.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31182z = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[2];
        this.A = group;
        group.setTag(null);
        Group group2 = (Group) objArr[3];
        this.B = group2;
        group2.setTag(null);
        Group group3 = (Group) objArr[5];
        this.H = group3;
        group3.setTag(null);
        this.f31177s.setTag(null);
        this.f31179w.setTag(null);
        this.f31180x.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
