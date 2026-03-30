package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.iot.widget.viewgroup.InnerTimeHMSPicker;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentSmartActionDetailCardUiBindingImpl extends FragmentSmartActionDetailCardUiBinding {

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @Nullable
    private static final ViewDataBinding.IncludedLayouts f34769b2 = null;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @Nullable
    private static final SparseIntArray f34770i2;

    @NonNull
    private final Group M1;
    private long V1;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    private final LinearLayout f34771p1;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34772v1;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f34773x1;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    private final TextView f34774y1;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f34770i2 = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 13);
        sparseIntArray.put(R.id.toolbar_title, 14);
        sparseIntArray.put(R.id.cv_local_smart_disabled_hint, 15);
        sparseIntArray.put(R.id.tv_local_smart_offline_hint, 16);
        sparseIntArray.put(R.id.ll_detail_content, 17);
        sparseIntArray.put(R.id.tv_condition_met_all_warning, 18);
        sparseIntArray.put(R.id.tv_smart_action_name, 19);
        sparseIntArray.put(R.id.condition_type_tv, 20);
        sparseIntArray.put(R.id.iv_add_conditions_in_head, 21);
        sparseIntArray.put(R.id.condition_type_spinner, 22);
        sparseIntArray.put(R.id.iv_warning, 23);
        sparseIntArray.put(R.id.tv_condition_add_tips, 24);
        sparseIntArray.put(R.id.rl_add_conditions, 25);
        sparseIntArray.put(R.id.iv_add_actions_in_head, 26);
        sparseIntArray.put(R.id.cy_action_tasks, 27);
        sparseIntArray.put(R.id.rl_add_tasks, 28);
        sparseIntArray.put(R.id.layout_action_tasks_delay, 29);
        sparseIntArray.put(R.id.iv_action_tasks_delay, 30);
        sparseIntArray.put(R.id.tv_action_tasks_delay_title, 31);
        sparseIntArray.put(R.id.switch_action_tasks_delay, 32);
        sparseIntArray.put(R.id.guideline, 33);
        sparseIntArray.put(R.id.divider_time_picker, 34);
        sparseIntArray.put(R.id.time_picker, 35);
        sparseIntArray.put(R.id.tv_local_smart_hint, 36);
        sparseIntArray.put(R.id.view_detail_mask, 37);
    }

    public FragmentSmartActionDetailCardUiBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 38, f34769b2, f34770i2));
    }

    private boolean e(MutableLiveData<Integer> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 8;
        }
        return true;
    }

    private boolean f(LiveData<String> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 16;
        }
        return true;
    }

    private boolean h(MutableLiveData<Boolean> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 1;
        }
        return true;
    }

    private boolean i(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 4;
        }
        return true;
    }

    private boolean j(MutableLiveData<String> mutableLiveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.V1 |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentSmartActionDetailCardUiBinding
    public void d(@Nullable ActionSetupViewModel actionSetupViewModel) {
        this.f34756i1 = actionSetupViewModel;
        synchronized (this) {
            this.V1 |= 32;
        }
        notifyPropertyChanged(2);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[PHI: r2
  0x0057: PHI (r2v11 long) = (r2v0 long), (r2v36 long) binds: [B:9:0x0023, B:23:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c  */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.FragmentSmartActionDetailCardUiBindingImpl.executeBindings():void");
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.V1 != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.V1 = 64L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return h((MutableLiveData) obj, i12);
        }
        if (i11 == 1) {
            return j((MutableLiveData) obj, i12);
        }
        if (i11 == 2) {
            return i((MutableLiveData) obj, i12);
        }
        if (i11 == 3) {
            return e((MutableLiveData) obj, i12);
        }
        if (i11 != 4) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (2 != i11) {
            return false;
        }
        d((ActionSetupViewModel) obj);
        return true;
    }

    private FragmentSmartActionDetailCardUiBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 5, (Button) objArr[12], (AppCompatSpinner) objArr[22], (TextView) objArr[20], (CardView) objArr[15], (RecyclerView) objArr[6], (RecyclerView) objArr[27], (View) objArr[34], (View) objArr[33], (ImageView) objArr[30], (ImageView) objArr[26], (ImageView) objArr[21], (ImageView) objArr[23], (ConstraintLayout) objArr[29], (ConstraintLayout) objArr[3], (LinearLayout) objArr[17], (ItemSmartSettingLayout) objArr[25], (ItemSmartSettingLayout) objArr[28], (SwitchCompat) objArr[32], (InnerTimeHMSPicker) objArr[35], (Toolbar) objArr[13], (TextView) objArr[14], (TextView) objArr[10], (TextView) objArr[11], (TextView) objArr[31], (TextView) objArr[24], (TextView) objArr[18], (TextView) objArr[36], (TextView) objArr[16], (TextView) objArr[2], (TextView) objArr[1], (TextView) objArr[4], (TextView) objArr[19], (View) objArr[37]);
        this.V1 = -1L;
        this.f34747a.setTag(null);
        this.f34752e.setTag(null);
        this.f34763s.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.f34771p1 = linearLayout;
        linearLayout.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[5];
        this.f34772v1 = constraintLayout;
        constraintLayout.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArr[7];
        this.f34773x1 = constraintLayout2;
        constraintLayout2.setTag(null);
        TextView textView = (TextView) objArr[8];
        this.f34774y1 = textView;
        textView.setTag(null);
        Group group = (Group) objArr[9];
        this.M1 = group;
        group.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.X.setTag(null);
        this.Y.setTag(null);
        this.Z.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
