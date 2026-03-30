package com.tplink.iot.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewStubProxy;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class LayoutRobotScheduleCleanSettingsBindingImpl extends LayoutRobotScheduleCleanSettingsBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts Q;

    @Nullable
    private static final SparseIntArray W;

    @NonNull
    private final LinearLayout L;

    @NonNull
    private final LinearLayout M;
    private long P;

    static {
        ViewDataBinding.IncludedLayouts includedLayouts = new ViewDataBinding.IncludedLayouts(20);
        Q = includedLayouts;
        includedLayouts.setIncludes(2, new String[]{"item_radio_list_with_explain", "item_radio_list_with_explain"}, new int[]{12, 13}, new int[]{R.layout.item_radio_list_with_explain, R.layout.item_radio_list_with_explain});
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.bottom_divider, 14);
        sparseIntArray.put(R.id.tv_map_name, 15);
        sparseIntArray.put(R.id.iv_map_narrow, 16);
        sparseIntArray.put(R.id.tv_preset_cleaning, 17);
        sparseIntArray.put(R.id.rv_custom_clean_config, 18);
        sparseIntArray.put(R.id.view_stub_empty, 19);
    }

    public LayoutRobotScheduleCleanSettingsBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 20, Q, W));
    }

    private boolean j(ItemRadioListWithExplainBinding itemRadioListWithExplainBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    private boolean l(ItemRadioListWithExplainBinding itemRadioListWithExplainBinding, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding
    public void d(@Nullable Integer num) {
        this.A = num;
        synchronized (this) {
            this.P |= 64;
        }
        notifyPropertyChanged(20);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding
    public void e(@Nullable Integer num) {
        this.I = num;
        synchronized (this) {
            this.P |= 8;
        }
        notifyPropertyChanged(BR.mapNumber);
        super.requestRebind();
    }

    /* JADX WARN: Removed duplicated region for block: B:176:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x031b A[PHI: r2
  0x031b: PHI (r2v9 long) = (r2v8 long), (r2v34 long) binds: [B:205:0x0301, B:214:0x0315] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0332 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03e4 A[PHI: r2
  0x03e4: PHI (r2v12 long) = (r2v11 long), (r2v15 long) binds: [B:275:0x03ce, B:284:0x03de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0488  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:330:? A[RETURN, SYNTHETIC] */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void executeBindings() {
        /*
            Method dump skipped, instruction units count: 1216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBindingImpl.executeBindings():void");
    }

    @Override // com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding
    public void f(@Nullable View.OnClickListener onClickListener) {
        this.f37969z = onClickListener;
        synchronized (this) {
            this.P |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding
    public void h(@Nullable Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.P |= 32;
        }
        notifyPropertyChanged(BR.supportMap);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return this.f37959k.hasPendingBindings() || this.f37957g.hasPendingBindings();
        }
    }

    @Override // com.tplink.iot.databinding.LayoutRobotScheduleCleanSettingsBinding
    public void i(@Nullable Integer num) {
        this.B = num;
        synchronized (this) {
            this.P |= 16;
        }
        notifyPropertyChanged(BR.tabIndex);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.P = 128L;
        }
        this.f37959k.invalidateAll();
        this.f37957g.invalidateAll();
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return j((ItemRadioListWithExplainBinding) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return l((ItemRadioListWithExplainBinding) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public void setLifecycleOwner(@Nullable LifecycleOwner lifecycleOwner) {
        super.setLifecycleOwner(lifecycleOwner);
        this.f37959k.setLifecycleOwner(lifecycleOwner);
        this.f37957g.setLifecycleOwner(lifecycleOwner);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            f((View.OnClickListener) obj);
        } else if (137 == i11) {
            e((Integer) obj);
        } else if (203 == i11) {
            i((Integer) obj);
        } else if (202 == i11) {
            h((Boolean) obj);
        } else {
            if (20 != i11) {
                return false;
            }
            d((Integer) obj);
        }
        return true;
    }

    private LayoutRobotScheduleCleanSettingsBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (View) objArr[14], (FrameLayout) objArr[6], (AppCompatImageView) objArr[7], (AppCompatImageView) objArr[16], (LinearLayout) objArr[1], (ConstraintLayout) objArr[10], (ItemRadioListWithExplainBinding) objArr[13], (LinearLayout) objArr[5], (ItemRadioListWithExplainBinding) objArr[12], (RecyclerView) objArr[18], (AppCompatTextView) objArr[3], (AppCompatTextView) objArr[4], (TextView) objArr[8], (TextView) objArr[9], (AppCompatTextView) objArr[15], (AppCompatTextView) objArr[17], (RobotMapCleanConfigView) objArr[11], new ViewStubProxy((ViewStub) objArr[19]));
        this.P = -1L;
        this.f37952b.setTag(null);
        this.f37953c.setTag(null);
        this.f37955e.setTag(null);
        this.f37956f.setTag(null);
        setContainedBinding(this.f37957g);
        this.f37958i.setTag(null);
        setContainedBinding(this.f37959k);
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.L = linearLayout;
        linearLayout.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArr[2];
        this.M = linearLayout2;
        linearLayout2.setTag(null);
        this.f37961p.setTag(null);
        this.f37962q.setTag(null);
        this.f37963r.setTag(null);
        this.f37964s.setTag(null);
        this.f37967x.setTag(null);
        this.f37968y.setContainingBinding(this);
        setRootTag(view);
        invalidateAll();
    }
}
