package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.robot.detail.viewmodel.RobotDetailViewModel;
import com.tplink.iot.robot.widget.RobotBatteryView;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.PointTextView;
import com.yinglan.scrolllayout.ScrollLayout;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityRobotDetailBinding extends ViewDataBinding {

    @NonNull
    public final ImageView A;

    @NonNull
    public final TextView A4;

    @NonNull
    public final ImageView B;

    @NonNull
    public final TextView B4;

    @NonNull
    public final TextView C4;

    @NonNull
    public final TextView D4;

    @NonNull
    public final TextView E4;

    @NonNull
    public final TextView F4;

    @NonNull
    public final TextView G4;

    @NonNull
    public final ImageView H;

    @NonNull
    public final PointTextView H4;

    @NonNull
    public final ImageView I;

    @NonNull
    public final PointTextView I4;

    @NonNull
    public final PointTextView J4;

    @NonNull
    public final PointTextView K4;

    @NonNull
    public final ImageView L;

    @NonNull
    public final PointTextView L4;

    @NonNull
    public final ImageView M;

    @NonNull
    public final ImageView M1;

    @NonNull
    public final TextView M4;

    @NonNull
    public final TextView N4;

    @NonNull
    public final TextView O4;

    @NonNull
    public final ImageView P;

    @NonNull
    public final TextView P4;

    @NonNull
    public final ImageView Q;

    @NonNull
    public final TextView Q4;

    @NonNull
    public final TextView R4;

    @NonNull
    public final TextView S4;

    @NonNull
    public final TextView T4;

    @NonNull
    public final TextView U4;

    @NonNull
    public final ImageView V1;

    @NonNull
    public final LayoutRobotDetailExtendedPanelBinding V2;

    @NonNull
    public final TextView V4;

    @NonNull
    public final ImageView W;

    @NonNull
    public final TextView W4;

    @NonNull
    public final ImageView X;

    @NonNull
    public final TextView X4;

    @NonNull
    public final ImageView Y;

    @NonNull
    public final TextView Y4;

    @NonNull
    public final ImageView Z;

    @NonNull
    public final TextView Z4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f29059a;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    @NonNull
    public final TextView f29060a5;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29061b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    @NonNull
    public final ImageView f29062b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    @NonNull
    public final ImageView f29063b2;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    @NonNull
    public final View f29064b5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29065c;

    /* JADX INFO: renamed from: c5, reason: collision with root package name */
    @NonNull
    public final View f29066c5;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29067d;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    @NonNull
    public final RobotBatteryView f29068d5;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final CardView f29069e;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    @NonNull
    public final View f29070e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final CardView f29071f;

    /* JADX INFO: renamed from: f5, reason: collision with root package name */
    @Bindable
    protected RobotDetailViewModel f29072f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final CardView f29073g;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f29074g5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final CardView f29075i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    @NonNull
    public final ImageView f29076i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    @NonNull
    public final ImageView f29077i2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final CardView f29078k;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29079m4;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29080n4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final CardView f29081o;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29082o4;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final CardView f29083p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @NonNull
    public final ImageView f29084p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    @NonNull
    public final ImageView f29085p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    @NonNull
    public final ImageView f29086p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29087p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29088p4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final CardView f29089q;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    @NonNull
    public final FrameLayout f29090q4;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NonNull
    public final CardView f29091r;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    @NonNull
    public final ItemRobotScheduleAlarmBinding f29092r4;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NonNull
    public final CardView f29093s;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    @NonNull
    public final PAGView f29094s4;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29095t4;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f29096u4;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NonNull
    public final Group f29097v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    @NonNull
    public final ImageView f29098v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29099v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29100v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    @NonNull
    public final PAGView f29101v4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NonNull
    public final Group f29102w;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    @NonNull
    public final RecyclerView f29103w4;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29104x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    @NonNull
    public final ImageView f29105x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29106x2;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    @NonNull
    public final ScrollLayout f29107x4;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NonNull
    public final AppCompatImageView f29108y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    @NonNull
    public final ImageView f29109y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f29110y2;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    @NonNull
    public final TextView f29111y4;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NonNull
    public final ImageView f29112z;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    @NonNull
    public final TextView f29113z4;

    protected ActivityRobotDetailBinding(Object obj, View view, int i11, Button button, ConstraintLayout constraintLayout, FrameLayout frameLayout, ConstraintLayout constraintLayout2, CardView cardView, CardView cardView2, CardView cardView3, CardView cardView4, CardView cardView5, CardView cardView6, CardView cardView7, CardView cardView8, CardView cardView9, CardView cardView10, Group group, Group group2, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ImageView imageView6, ImageView imageView7, ImageView imageView8, ImageView imageView9, ImageView imageView10, ImageView imageView11, ImageView imageView12, ImageView imageView13, ImageView imageView14, ImageView imageView15, ImageView imageView16, ImageView imageView17, ImageView imageView18, ImageView imageView19, ImageView imageView20, ImageView imageView21, ImageView imageView22, ImageView imageView23, ImageView imageView24, ImageView imageView25, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, LayoutRobotDetailExtendedPanelBinding layoutRobotDetailExtendedPanelBinding, ConstraintLayout constraintLayout6, ConstraintLayout constraintLayout7, ConstraintLayout constraintLayout8, ConstraintLayout constraintLayout9, ConstraintLayout constraintLayout10, ConstraintLayout constraintLayout11, FrameLayout frameLayout2, ItemRobotScheduleAlarmBinding itemRobotScheduleAlarmBinding, PAGView pAGView, ConstraintLayout constraintLayout12, CameraLoadingView cameraLoadingView, PAGView pAGView2, RecyclerView recyclerView, ScrollLayout scrollLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, TextView textView8, TextView textView9, PointTextView pointTextView, PointTextView pointTextView2, PointTextView pointTextView3, PointTextView pointTextView4, PointTextView pointTextView5, TextView textView10, TextView textView11, TextView textView12, TextView textView13, TextView textView14, TextView textView15, TextView textView16, TextView textView17, TextView textView18, TextView textView19, TextView textView20, TextView textView21, TextView textView22, TextView textView23, TextView textView24, View view2, View view3, RobotBatteryView robotBatteryView, View view4) {
        super(obj, view, i11);
        this.f29059a = button;
        this.f29061b = constraintLayout;
        this.f29065c = frameLayout;
        this.f29067d = constraintLayout2;
        this.f29069e = cardView;
        this.f29071f = cardView2;
        this.f29073g = cardView3;
        this.f29075i = cardView4;
        this.f29078k = cardView5;
        this.f29081o = cardView6;
        this.f29083p = cardView7;
        this.f29089q = cardView8;
        this.f29091r = cardView9;
        this.f29093s = cardView10;
        this.f29097v = group;
        this.f29102w = group2;
        this.f29104x = appCompatImageView;
        this.f29108y = appCompatImageView2;
        this.f29112z = imageView;
        this.A = imageView2;
        this.B = imageView3;
        this.H = imageView4;
        this.I = imageView5;
        this.L = imageView6;
        this.M = imageView7;
        this.P = imageView8;
        this.Q = imageView9;
        this.W = imageView10;
        this.X = imageView11;
        this.Y = imageView12;
        this.Z = imageView13;
        this.f29084p0 = imageView14;
        this.f29062b1 = imageView15;
        this.f29076i1 = imageView16;
        this.f29085p1 = imageView17;
        this.f29098v1 = imageView18;
        this.f29105x1 = imageView19;
        this.f29109y1 = imageView20;
        this.M1 = imageView21;
        this.V1 = imageView22;
        this.f29063b2 = imageView23;
        this.f29077i2 = imageView24;
        this.f29086p2 = imageView25;
        this.f29099v2 = constraintLayout3;
        this.f29106x2 = constraintLayout4;
        this.f29110y2 = constraintLayout5;
        this.V2 = layoutRobotDetailExtendedPanelBinding;
        this.f29087p3 = constraintLayout6;
        this.f29100v3 = constraintLayout7;
        this.f29079m4 = constraintLayout8;
        this.f29080n4 = constraintLayout9;
        this.f29082o4 = constraintLayout10;
        this.f29088p4 = constraintLayout11;
        this.f29090q4 = frameLayout2;
        this.f29092r4 = itemRobotScheduleAlarmBinding;
        this.f29094s4 = pAGView;
        this.f29095t4 = constraintLayout12;
        this.f29096u4 = cameraLoadingView;
        this.f29101v4 = pAGView2;
        this.f29103w4 = recyclerView;
        this.f29107x4 = scrollLayout;
        this.f29111y4 = textView;
        this.f29113z4 = textView2;
        this.A4 = textView3;
        this.B4 = textView4;
        this.C4 = textView5;
        this.D4 = textView6;
        this.E4 = textView7;
        this.F4 = textView8;
        this.G4 = textView9;
        this.H4 = pointTextView;
        this.I4 = pointTextView2;
        this.J4 = pointTextView3;
        this.K4 = pointTextView4;
        this.L4 = pointTextView5;
        this.M4 = textView10;
        this.N4 = textView11;
        this.O4 = textView12;
        this.P4 = textView13;
        this.Q4 = textView14;
        this.R4 = textView15;
        this.S4 = textView16;
        this.T4 = textView17;
        this.U4 = textView18;
        this.V4 = textView19;
        this.W4 = textView20;
        this.X4 = textView21;
        this.Y4 = textView22;
        this.Z4 = textView23;
        this.f29060a5 = textView24;
        this.f29064b5 = view2;
        this.f29066c5 = view3;
        this.f29068d5 = robotBatteryView;
        this.f29070e5 = view4;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);

    public abstract void e(@Nullable RobotDetailViewModel robotDetailViewModel);
}
