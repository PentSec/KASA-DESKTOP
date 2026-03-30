package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.widget.trv.CircleScheduleEditView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentScheduleRuleClockBindingImpl extends FragmentScheduleRuleClockBinding {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34666r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34667s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    private final CardView f34668p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f34669q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34667s = sparseIntArray;
        sparseIntArray.put(R.id.rule_select_ll, 1);
        sparseIntArray.put(R.id.rule_select_tv, 2);
        sparseIntArray.put(R.id.rule_select_iv, 3);
        sparseIntArray.put(R.id.trv_sync_ll, 4);
        sparseIntArray.put(R.id.circle_schedule_edit_fl, 5);
        sparseIntArray.put(R.id.circle_schedule_edit_view, 6);
        sparseIntArray.put(R.id.not_full_schedule_tips_tv, 7);
        sparseIntArray.put(R.id.edit_rules_ll, 8);
        sparseIntArray.put(R.id.tv_edit_rules, 9);
    }

    public FragmentScheduleRuleClockBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 10, f34666r, f34667s));
    }

    public void d(@Nullable TRVSmartControlScheduleViewModel tRVSmartControlScheduleViewModel) {
        this.f34665o = tRVSmartControlScheduleViewModel;
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        synchronized (this) {
            this.f34669q = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f34669q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f34669q = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (227 != i11) {
            return false;
        }
        d((TRVSmartControlScheduleViewModel) obj);
        return true;
    }

    private FragmentScheduleRuleClockBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (FrameLayout) objArr[5], (CircleScheduleEditView) objArr[6], (LinearLayout) objArr[8], (TextViewPlus) objArr[7], (ImageView) objArr[3], (LinearLayout) objArr[1], (TextViewPlus) objArr[2], (LinearLayout) objArr[4], (TextViewPlus) objArr[9]);
        this.f34669q = -1L;
        CardView cardView = (CardView) objArr[0];
        this.f34668p = cardView;
        cardView.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
