package com.tplink.iot.databinding;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.customclean.viewmodel.RobotCustomCleanListViewModel;
import com.tplink.kasa_android.R;
import cu.RobotCustomCleanItem;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotCustomCleanListBindingImpl extends ActivityRobotCustomCleanListBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts A = null;

    @Nullable
    private static final SparseIntArray B;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    private final ConstraintLayout f29056x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    private final Group f29057y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f29058z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.tv_robot_custom_clean_title, 11);
        sparseIntArray.put(R.id.tv_robot_resort_custom_clean_title, 12);
        sparseIntArray.put(R.id.barrier_toolbar, 13);
        sparseIntArray.put(R.id.iv_robot_custom_clean_empty, 14);
        sparseIntArray.put(R.id.tv_robot_custom_clean_empty, 15);
    }

    public ActivityRobotCustomCleanListBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, A, B));
    }

    private boolean f(LiveData<List<RobotCustomCleanItem>> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29058z |= 1;
        }
        return true;
    }

    private boolean h(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.f29058z |= 2;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotCustomCleanListBinding
    public void d(@Nullable View.OnClickListener onClickListener) {
        this.f29054v = onClickListener;
        synchronized (this) {
            this.f29058z |= 4;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotCustomCleanListBinding
    public void e(@Nullable RobotCustomCleanListViewModel robotCustomCleanListViewModel) {
        this.f29055w = robotCustomCleanListViewModel;
        synchronized (this) {
            this.f29058z |= 8;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.f29058z;
            this.f29058z = 0L;
        }
        View.OnClickListener onClickListener = this.f29054v;
        RobotCustomCleanListViewModel robotCustomCleanListViewModel = this.f29055w;
        if ((27 & j11) != 0) {
            long j14 = j11 & 25;
            if (j14 != 0) {
                LiveData<List<RobotCustomCleanItem>> liveDataS = robotCustomCleanListViewModel != null ? robotCustomCleanListViewModel.s() : null;
                updateLiveDataRegistration(0, liveDataS);
                List<RobotCustomCleanItem> value = liveDataS != null ? liveDataS.getValue() : null;
                int size = value != null ? value.size() : 0;
                boolean z11 = size > 0;
                boolean z12 = size == 0;
                boolean z13 = size > 1;
                if (j14 != 0) {
                    j11 |= z11 ? 16384L : 8192L;
                }
                if ((j11 & 25) != 0) {
                    j11 |= z12 ? 64L : 32L;
                }
                if ((j11 & 25) != 0) {
                    j11 |= z13 ? PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM : PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                }
                i12 = z11 ? 0 : 8;
                i16 = z12 ? 0 : 8;
                i15 = z13 ? 0 : 8;
            } else {
                i12 = 0;
                i15 = 0;
                i16 = 0;
            }
            long j15 = j11 & 26;
            if (j15 != 0) {
                LiveData<Boolean> liveDataY = robotCustomCleanListViewModel != null ? robotCustomCleanListViewModel.y() : null;
                updateLiveDataRegistration(1, liveDataY);
                boolean zSafeUnbox = ViewDataBinding.safeUnbox(liveDataY != null ? liveDataY.getValue() : null);
                if (j15 != 0) {
                    if (zSafeUnbox) {
                        j12 = j11 | 256;
                        j13 = PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                    } else {
                        j12 = j11 | 128;
                        j13 = 512;
                    }
                    j11 = j12 | j13;
                }
                i14 = zSafeUnbox ? 0 : 8;
                i = zSafeUnbox ? 8 : 0;
                i11 = i16;
                int i17 = i15;
                i13 = i;
                i = i17;
            } else {
                i14 = 0;
                i11 = i16;
                i = i15;
                i13 = 0;
            }
        } else {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if ((j11 & 20) != 0) {
            this.f29041b.setOnClickListener(onClickListener);
            this.f29043d.setOnClickListener(onClickListener);
            this.f29044e.setOnClickListener(onClickListener);
            this.f29048k.setOnClickListener(onClickListener);
            this.f29051q.setOnClickListener(onClickListener);
            this.f29052r.setOnClickListener(onClickListener);
        }
        if ((25 & j11) != 0) {
            this.f29044e.setVisibility(i);
            this.f29057y.setVisibility(i11);
            this.f29047i.setVisibility(i12);
        }
        if ((j11 & 26) != 0) {
            this.f29045f.setVisibility(i13);
            this.f29046g.setVisibility(i14);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.f29058z != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.f29058z = 16L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return f((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((LiveData) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (151 == i11) {
            d((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            e((RobotCustomCleanListViewModel) obj);
        }
        return true;
    }

    private ActivityRobotCustomCleanListBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (Barrier) objArr[13], (ImageView) objArr[2], (ImageView) objArr[14], (ImageView) objArr[3], (ImageView) objArr[4], (ConstraintLayout) objArr[1], (ConstraintLayout) objArr[5], (RecyclerView) objArr[10], (TextView) objArr[9], (TextView) objArr[15], (TextView) objArr[11], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[12]);
        this.f29058z = -1L;
        this.f29041b.setTag(null);
        this.f29043d.setTag(null);
        this.f29044e.setTag(null);
        this.f29045f.setTag(null);
        this.f29046g.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.f29056x = constraintLayout;
        constraintLayout.setTag(null);
        Group group = (Group) objArr[8];
        this.f29057y = group;
        group.setTag(null);
        this.f29047i.setTag(null);
        this.f29048k.setTag(null);
        this.f29051q.setTag(null);
        this.f29052r.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
