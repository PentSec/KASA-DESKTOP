package com.tplink.iot.databinding;

import android.content.res.Resources;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.widget.RobotAdvancedCleanGuidanceBottomFragment;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes4.dex */
public class FragmentRobotAdvancedCleanGuidanceBindingImpl extends FragmentRobotAdvancedCleanGuidanceBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts B = null;

    @Nullable
    private static final SparseIntArray H;
    private long A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f33990z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.layout_robot_add_custom_clean_toolbar, 9);
        sparseIntArray.put(R.id.tv_robot_advanced_clean_guidance_title, 10);
        sparseIntArray.put(R.id.tv_robot_advanced_clean_guidance_subtitle, 11);
        sparseIntArray.put(R.id.iv_robot_advanced_clean_guidance, 12);
        sparseIntArray.put(R.id.group_robot_advanced_clean_guidance_config, 13);
        sparseIntArray.put(R.id.tv_robot_advanced_clean_guidance_room_name, 14);
        sparseIntArray.put(R.id.scroll_view_robot_advanced_clean_guidance_config, 15);
        sparseIntArray.put(R.id.view_robot_advanced_clean_guidance_config, 16);
    }

    public FragmentRobotAdvancedCleanGuidanceBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, B, H));
    }

    private boolean f(LiveData<RobotAdvancedCleanGuidanceBottomFragment.RobotAdvancedCleanOperation> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.A |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.FragmentRobotAdvancedCleanGuidanceBinding
    public void d(@Nullable RobotAdvancedCleanGuidanceBottomFragment robotAdvancedCleanGuidanceBottomFragment) {
        this.f33989y = robotAdvancedCleanGuidanceBottomFragment;
        synchronized (this) {
            this.A |= 2;
        }
        notifyPropertyChanged(53);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.FragmentRobotAdvancedCleanGuidanceBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.f33988x = onClickListener;
        synchronized (this) {
            this.A |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        String string;
        String string2;
        int i11;
        int i12;
        int i13;
        Resources resources;
        int i14;
        Resources resources2;
        int i15;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        synchronized (this) {
            j11 = this.A;
            this.A = 0L;
        }
        RobotAdvancedCleanGuidanceBottomFragment robotAdvancedCleanGuidanceBottomFragment = this.f33989y;
        View.OnClickListener onClickListener = this.f33988x;
        long j18 = j11 & 11;
        String str = null;
        if (j18 != 0) {
            LiveData<RobotAdvancedCleanGuidanceBottomFragment.RobotAdvancedCleanOperation> liveDataPd = robotAdvancedCleanGuidanceBottomFragment != null ? robotAdvancedCleanGuidanceBottomFragment.pd() : null;
            updateLiveDataRegistration(0, liveDataPd);
            RobotAdvancedCleanGuidanceBottomFragment.RobotAdvancedCleanOperation value = liveDataPd != null ? liveDataPd.getValue() : null;
            byte b11 = value == RobotAdvancedCleanGuidanceBottomFragment.RobotAdvancedCleanOperation.OPERATION_ORDER_CLEAN_ROOM;
            byte b12 = value == RobotAdvancedCleanGuidanceBottomFragment.RobotAdvancedCleanOperation.OPERATION_INTRODUCE;
            boolean z11 = value == RobotAdvancedCleanGuidanceBottomFragment.RobotAdvancedCleanOperation.OPERATION_CONFIGURE_CLEAN_ROOM;
            if (j18 != 0) {
                if (b11 == true) {
                    j16 = j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                    j17 = PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
                } else {
                    j16 = j11 | 16384;
                    j17 = PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                }
                j11 = j16 | j17;
            }
            if ((j11 & 11) != 0) {
                if (b12 == true) {
                    j14 = j11 | 128 | 512;
                    j15 = PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                } else {
                    j14 = j11 | 64 | 256;
                    j15 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                }
                j11 = j14 | j15;
            }
            if ((j11 & 11) != 0) {
                if (z11) {
                    j12 = j11 | 32;
                    j13 = 8192;
                } else {
                    j12 = j11 | 16;
                    j13 = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                }
                j11 = j12 | j13;
            }
            int i16 = b11 != false ? 0 : 8;
            if (b11 == true) {
                resources = this.f33986v.getResources();
                i14 = R.string.robot_cleaning_order;
            } else {
                resources = this.f33986v.getResources();
                i14 = R.string.robot_cleaning_preferences;
            }
            string = resources.getString(i14);
            i12 = b12 != false ? 4 : 0;
            i13 = b12 != false ? 8 : 0;
            i = b12 == true ? 0 : 8;
            String string3 = this.f33981o.getResources().getString(z11 ? R.string.common_done : R.string.common_next);
            if (z11) {
                resources2 = this.f33984r.getResources();
                i15 = R.string.robot_cleaning_preferences_tips;
            } else {
                resources2 = this.f33984r.getResources();
                i15 = R.string.robot_choose_clean_room_tips;
            }
            string2 = resources2.getString(i15);
            int i17 = i16;
            str = string3;
            i11 = i17;
        } else {
            string = null;
            string2 = null;
            i11 = 0;
            i12 = 0;
            i13 = 0;
        }
        if ((j11 & 12) != 0) {
            this.f33972a.setOnClickListener(onClickListener);
            this.f33976e.setOnClickListener(onClickListener);
            this.f33981o.setOnClickListener(onClickListener);
        }
        if ((j11 & 11) != 0) {
            this.f33974c.setVisibility(i);
            this.f33978g.setVisibility(i12);
            this.f33979i.setVisibility(i11);
            TextViewBindingAdapter.setText(this.f33981o, str);
            this.f33981o.setVisibility(i13);
            TextViewBindingAdapter.setText(this.f33984r, string2);
            this.f33984r.setVisibility(i13);
            TextViewBindingAdapter.setText(this.f33986v, string);
            this.f33986v.setVisibility(i13);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.A != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.A = 8L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 != 0) {
            return false;
        }
        return f((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (53 == i11) {
            d((RobotAdvancedCleanGuidanceBottomFragment) obj);
        } else {
            if (151 != i11) {
                return false;
            }
            e((View.OnClickListener) obj);
        }
        return true;
    }

    private FragmentRobotAdvancedCleanGuidanceBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 1, (TextView) objArr[5], (Group) objArr[13], (Group) objArr[4], (ImageView) objArr[12], (ImageView) objArr[1], (ConstraintLayout) objArr[9], (FrameLayout) objArr[7], (RecyclerView) objArr[8], (NestedScrollView) objArr[15], (TextView) objArr[3], (TextView) objArr[14], (TextView) objArr[11], (TextView) objArr[6], (TextView) objArr[10], (AppCompatTextView) objArr[2], (RobotMapCleanConfigView) objArr[16]);
        this.A = -1L;
        this.f33972a.setTag(null);
        this.f33974c.setTag(null);
        this.f33976e.setTag(null);
        this.f33978g.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f33990z = constraintLayout;
        constraintLayout.setTag(null);
        this.f33979i.setTag(null);
        this.f33981o.setTag(null);
        this.f33984r.setTag(null);
        this.f33986v.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
