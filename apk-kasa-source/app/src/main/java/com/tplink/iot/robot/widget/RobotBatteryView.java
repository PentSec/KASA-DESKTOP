package com.tplink.iot.robot.widget;

import android.content.Context;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.databinding.LayoutRobotBatteryViewBinding;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotBatteryView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 &2\u00020\u0001:\u0001\u0003B'\b\u0007\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\b\u0002\u0010#\u001a\u00020\u0004¢\u0006\u0004\b$\u0010%J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006R\u0017\u0010\u000f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\"\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006'"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotBatteryView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "a", "", "percent", "", "charging", "setBatteryStatus", "setBatteryPercent", "setChargingStatus", "Lcom/tplink/iot/databinding/LayoutRobotBatteryViewBinding;", "Lcom/tplink/iot/databinding/LayoutRobotBatteryViewBinding;", "getMBinding", "()Lcom/tplink/iot/databinding/LayoutRobotBatteryViewBinding;", "mBinding", "b", "Z", "getMCharging", "()Z", "setMCharging", "(Z)V", "mCharging", "value", "c", "I", "getMBatteryPercent", "()I", "setMBatteryPercent", "(I)V", "mBatteryPercent", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "e", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotBatteryView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutRobotBatteryViewBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean mCharging;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int mBatteryPercent;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f48970d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotBatteryView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    private final void a() {
        int i11;
        LayoutRobotBatteryViewBinding layoutRobotBatteryViewBinding = this.mBinding;
        if (this.mCharging) {
            layoutRobotBatteryViewBinding.f37832a.setVisibility(0);
            i11 = R.drawable.clip_robot_battery_green;
        } else {
            layoutRobotBatteryViewBinding.f37832a.setVisibility(8);
            int i12 = this.mBatteryPercent;
            i11 = i12 >= 30 ? R.drawable.clip_robot_battery_black : i12 >= 20 ? R.drawable.clip_robot_battery_yellow : R.drawable.clip_robot_battery_red;
        }
        layoutRobotBatteryViewBinding.f37833b.setImageResource(i11);
        Drawable drawable = layoutRobotBatteryViewBinding.f37833b.getDrawable();
        ClipDrawable clipDrawable = drawable instanceof ClipDrawable ? (ClipDrawable) drawable : null;
        if (clipDrawable == null) {
            return;
        }
        clipDrawable.setLevel(this.mBatteryPercent * 100);
    }

    public final int getMBatteryPercent() {
        return this.mBatteryPercent;
    }

    public final LayoutRobotBatteryViewBinding getMBinding() {
        return this.mBinding;
    }

    public final boolean getMCharging() {
        return this.mCharging;
    }

    public final void setBatteryPercent(int i11) {
        setMBatteryPercent(i11);
        a();
    }

    public final void setBatteryStatus(int i11, boolean z11) {
        setMBatteryPercent(i11);
        this.mCharging = z11;
        a();
    }

    public final void setChargingStatus(boolean z11) {
        this.mCharging = z11;
        a();
    }

    public final void setMBatteryPercent(int i11) {
        this.mBatteryPercent = Math.max(0, Math.min(100, i11));
    }

    public final void setMCharging(boolean z11) {
        this.mCharging = z11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotBatteryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotBatteryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f48970d = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_robot_battery_view, this, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(\n        LayoutI…ry_view, this, true\n    )");
        this.mBinding = (LayoutRobotBatteryViewBinding) viewDataBindingInflate;
        this.mBatteryPercent = 100;
    }

    public /* synthetic */ RobotBatteryView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
