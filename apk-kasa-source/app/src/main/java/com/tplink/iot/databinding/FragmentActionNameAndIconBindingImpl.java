package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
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
public class FragmentActionNameAndIconBindingImpl extends FragmentActionNameAndIconBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts I = null;

    @Nullable
    private static final SparseIntArray L;

    @NonNull
    private final Group A;

    @NonNull
    private final Group B;
    private long H;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f31162y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final Group f31163z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.toolbar_action_name_and_icon, 8);
        sparseIntArray.put(R.id.btn_action_name_and_icon_done, 9);
        sparseIntArray.put(R.id.toolbar_action_name_and_icon_title, 10);
        sparseIntArray.put(R.id.divider_toolbar, 11);
        sparseIntArray.put(R.id.tv_action_icon_title, 12);
        sparseIntArray.put(R.id.recycler_view_action_icon, 13);
        sparseIntArray.put(R.id.tv_action_effective_time_title, 14);
        sparseIntArray.put(R.id.layout_effective_time_item, 15);
        sparseIntArray.put(R.id.iv_effective_time_more, 16);
        sparseIntArray.put(R.id.guideline_effective_time_item, 17);
        sparseIntArray.put(R.id.divider_effective_time, 18);
        sparseIntArray.put(R.id.tv_effective_time_tips, 19);
    }

    public FragmentActionNameAndIconBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, I, L));
    }

    private boolean d(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 4;
        }
        return true;
    }

    private boolean e(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 2;
        }
        return true;
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 8;
        }
        return true;
    }

    private boolean h(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentActionNameAndIconBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.H != 0;
        }
    }

    public void i(@Nullable ActionSetupViewModel actionSetupViewModel) {
        this.f31161x = actionSetupViewModel;
        synchronized (this) {
            this.H |= 16;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.H = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((LiveData) obj, i12);
        }
        if (i11 == 1) {
            return e((LiveData) obj, i12);
        }
        if (i11 == 2) {
            return d((MutableLiveData) obj, i12);
        }
        if (i11 != 3) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (2 != i11) {
            return false;
        }
        i((ActionSetupViewModel) obj);
        return true;
    }

    private FragmentActionNameAndIconBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 4, (TextView) objArr[9], (View) objArr[18], (View) objArr[11], (DrawableEditText) objArr[1], (Guideline) objArr[17], (ImageView) objArr[16], (ConstraintLayout) objArr[15], (RecyclerView) objArr[13], (Toolbar) objArr[8], (TextView) objArr[10], (TextView) objArr[14], (TextView) objArr[12], (TextView) objArr[7], (TextView) objArr[19], (TextView) objArr[4], (TextView) objArr[6]);
        this.H = -1L;
        this.f31148d.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f31162y = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[2];
        this.f31163z = group;
        group.setTag(null);
        Group group2 = (Group) objArr[3];
        this.A = group2;
        group2.setTag(null);
        Group group3 = (Group) objArr[5];
        this.B = group3;
        group3.setTag(null);
        this.f31157r.setTag(null);
        this.f31159v.setTag(null);
        this.f31160w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
