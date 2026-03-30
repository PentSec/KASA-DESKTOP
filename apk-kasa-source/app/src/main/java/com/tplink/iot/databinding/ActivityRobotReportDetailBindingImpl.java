package com.tplink.iot.databinding;

import android.graphics.drawable.Drawable;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.databinding.adapters.ViewBindingAdapter;
import androidx.databinding.library.baseAdapters.BR;
import androidx.lifecycle.LiveData;
import com.tplink.iot.robot.setting.viewmodel.RobotReportViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import vv.b;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRobotReportDetailBindingImpl extends ActivityRobotReportDetailBinding {

    @Nullable
    private static final ViewDataBinding.IncludedLayouts W = null;

    @Nullable
    private static final SparseIntArray X;

    @NonNull
    private final ConstraintLayout M;

    @NonNull
    private final View P;
    private long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.layout_robot_clean_report_toolbar, 7);
        sparseIntArray.put(R.id.tv_robot_clean_report_title, 8);
        sparseIntArray.put(R.id.layout_clean_record_info, 9);
        sparseIntArray.put(R.id.tv_task_type, 10);
        sparseIntArray.put(R.id.tv_day_time, 11);
        sparseIntArray.put(R.id.layout_area, 12);
        sparseIntArray.put(R.id.tv_area_label, 13);
        sparseIntArray.put(R.id.tv_area, 14);
        sparseIntArray.put(R.id.layout_time, 15);
        sparseIntArray.put(R.id.tv_time_label, 16);
        sparseIntArray.put(R.id.tv_time, 17);
        sparseIntArray.put(R.id.iv_start_type, 18);
        sparseIntArray.put(R.id.tv_start_type, 19);
        sparseIntArray.put(R.id.layout_bin_emptied, 20);
        sparseIntArray.put(R.id.iv_dust_collected, 21);
        sparseIntArray.put(R.id.tv_dust_collected, 22);
    }

    public ActivityRobotReportDetailBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        this(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 23, W, X));
    }

    private boolean h(ObservableBoolean observableBoolean, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 2;
        }
        return true;
    }

    private boolean i(LiveData<Boolean> liveData, int i11) {
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }

    @Override // com.tplink.iot.databinding.ActivityRobotReportDetailBinding
    public void d(@Nullable Integer num) {
        this.L = num;
        synchronized (this) {
            this.Q |= 4;
        }
        notifyPropertyChanged(47);
        super.requestRebind();
    }

    @Override // com.tplink.iot.databinding.ActivityRobotReportDetailBinding
    public void e(@Nullable View.OnClickListener onClickListener) {
        this.H = onClickListener;
        synchronized (this) {
            this.Q |= 8;
        }
        notifyPropertyChanged(BR.onClickListener);
        super.requestRebind();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [androidx.databinding.ViewDataBinding, com.tplink.iot.databinding.ActivityRobotReportDetailBinding, com.tplink.iot.databinding.ActivityRobotReportDetailBindingImpl] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // androidx.databinding.ViewDataBinding
    protected void executeBindings() {
        long j11;
        int iSafeUnbox;
        String string;
        int i11;
        int colorFromResource;
        Drawable drawable;
        boolean z11;
        boolean z12;
        boolean z13;
        String string2;
        int i12;
        boolean zSafeUnbox;
        String str;
        long j12;
        long j13;
        synchronized (this) {
            j11 = this.Q;
            this.Q = 0L;
        }
        Integer num = this.L;
        View.OnClickListener onClickListener = this.H;
        RobotReportViewModel robotReportViewModel = this.I;
        long j14 = j11 & 36;
        if (j14 != 0) {
            iSafeUnbox = ViewDataBinding.safeUnbox(num);
            z11 = iSafeUnbox == 1;
            boolean z14 = iSafeUnbox == 0;
            if (j14 != 0) {
                j11 = z11 ? j11 | PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE : j11 | PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            if ((j11 & 36) != 0) {
                if (z14) {
                    j12 = j11 | 128 | 512 | 8192;
                    j13 = PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
                } else {
                    j12 = j11 | 64 | 256 | PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                    j13 = PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                }
                j11 = j12 | j13;
            }
            colorFromResource = ViewDataBinding.getColorFromResource(this.f29359w, z14 ? R.color.common_iot_main_blue : R.color.common_iot_orange);
            string = z14 ? this.f29359w.getResources().getString(R.string.robot_cleaning_complete) : this.f29359w.getResources().getString(R.string.robot_incomplete);
            i11 = z14 ? 8 : 0;
            drawable = z14 ? AppCompatResources.getDrawable(this.f29359w.getContext(), R.drawable.bg_robot_report_complete) : AppCompatResources.getDrawable(this.f29359w.getContext(), R.drawable.bg_robot_report_incomplete);
        } else {
            iSafeUnbox = 0;
            string = null;
            i11 = 0;
            colorFromResource = 0;
            drawable = null;
            z11 = false;
        }
        long j15 = j11 & 51;
        if (j15 != 0) {
            ObservableBoolean isLoading = robotReportViewModel != null ? robotReportViewModel.getIsLoading() : null;
            updateRegistration(1, isLoading);
            z12 = isLoading != null ? isLoading.get() : false;
            z13 = !z12;
            if (j15 != 0) {
                j11 = z13 ? j11 | PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID : j11 | 16384;
            }
        } else {
            z12 = false;
            z13 = false;
        }
        long j16 = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED & j11;
        if (j16 != 0) {
            boolean z15 = iSafeUnbox == 2;
            if (j16 != 0) {
                j11 |= z15 ? PlaybackStateCompat.ACTION_PREPARE_FROM_URI : PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
            }
            string2 = this.f29358v.getResources().getString(z15 ? R.string.robot_cleaning_jobs_stopped_automatically : R.string.robot_ended_other_reasons);
        } else {
            string2 = null;
        }
        if ((j11 & PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) != 0) {
            LiveData<Boolean> liveDataK1 = robotReportViewModel != null ? robotReportViewModel.K1() : null;
            i12 = 0;
            updateLiveDataRegistration(0, liveDataK1);
            zSafeUnbox = ViewDataBinding.safeUnbox(liveDataK1 != null ? liveDataK1.getValue() : null);
        } else {
            i12 = 0;
            zSafeUnbox = false;
        }
        long j17 = j11 & 51;
        ?? r72 = zSafeUnbox;
        if (j17 != 0) {
            if (!z13) {
                r72 = i12;
            }
            if (j17 != 0) {
                j11 |= r72 != 0 ? PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH : PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
            }
            i12 = r72 != 0 ? i12 : 8;
        }
        long j18 = 36 & j11;
        if (j18 != 0) {
            if (z11) {
                string2 = this.f29358v.getResources().getString(R.string.robot_cleaning_job_stopped_manually);
            }
            str = string2;
        } else {
            str = null;
        }
        if ((40 & j11) != 0) {
            this.f29345b.setOnClickListener(onClickListener);
        }
        if ((j11 & 51) != 0) {
            this.f29350g.setVisibility(i12);
            this.P.setVisibility(i12);
        }
        if ((j11 & 50) != 0) {
            b.V(this.f29353o, Boolean.valueOf(z12));
        }
        if (j18 != 0) {
            TextViewBindingAdapter.setText(this.f29358v, str);
            this.f29358v.setVisibility(i11);
            ViewBindingAdapter.setBackground(this.f29359w, drawable);
            TextViewBindingAdapter.setText(this.f29359w, string);
            this.f29359w.setTextColor(colorFromResource);
        }
    }

    @Override // com.tplink.iot.databinding.ActivityRobotReportDetailBinding
    public void f(@Nullable RobotReportViewModel robotReportViewModel) {
        this.I = robotReportViewModel;
        synchronized (this) {
            this.Q |= 16;
        }
        notifyPropertyChanged(BR.viewModel);
        super.requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.Q != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.Q = 32L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    protected boolean onFieldChange(int i11, Object obj, int i12) {
        if (i11 == 0) {
            return i((LiveData) obj, i12);
        }
        if (i11 != 1) {
            return false;
        }
        return h((ObservableBoolean) obj, i12);
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i11, @Nullable Object obj) {
        if (47 == i11) {
            d((Integer) obj);
        } else if (151 == i11) {
            e((View.OnClickListener) obj);
        } else {
            if (221 != i11) {
                return false;
            }
            f((RobotReportViewModel) obj);
        }
        return true;
    }

    private ActivityRobotReportDetailBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 2, (AppCompatImageView) objArr[21], (ImageView) objArr[1], (AppCompatImageView) objArr[18], (ConstraintLayout) objArr[12], (LinearLayout) objArr[20], (ConstraintLayout) objArr[9], (FrameLayout) objArr[2], (ConstraintLayout) objArr[7], (ConstraintLayout) objArr[15], (CameraLoadingView) objArr[6], (AppCompatTextView) objArr[14], (AppCompatTextView) objArr[13], (AppCompatTextView) objArr[11], (AppCompatTextView) objArr[22], (AppCompatTextView) objArr[5], (AppCompatTextView) objArr[4], (TextView) objArr[8], (AppCompatTextView) objArr[19], (AppCompatTextView) objArr[10], (AppCompatTextView) objArr[17], (AppCompatTextView) objArr[16]);
        this.Q = -1L;
        this.f29345b.setTag(null);
        this.f29350g.setTag(null);
        this.f29353o.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) objArr[3];
        this.P = view2;
        view2.setTag(null);
        this.f29358v.setTag(null);
        this.f29359w.setTag(null);
        setRootTag(view);
        invalidateAll();
    }
}
