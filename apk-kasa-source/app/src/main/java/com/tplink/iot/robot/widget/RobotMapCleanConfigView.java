package com.tplink.iot.robot.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.databinding.LayoutRobotCleanSettingBinding;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.widget.SmoothSeekbar;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.h0;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotCleanTimesType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotMopLevelType;
import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotSweepLevelType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: RobotMapCleanConfigView.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002 #B'\b\u0007\u0012\u0006\u0010Q\u001a\u00020P\u0012\n\b\u0002\u0010S\u001a\u0004\u0018\u00010R\u0012\b\b\u0002\u0010T\u001a\u00020\u0004¢\u0006\u0004\bU\u0010VJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tJ\b\u0010\f\u001a\u00020\u0006H\u0014J\u000e\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rJ\u000e\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\rJ\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\rJ\u000e\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\rJ\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u001aJ\u000e\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\rJ\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\rR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010%\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010-R\u0016\u00102\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010-R\u0016\u00104\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010-R0\u0010:\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020605j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000206`78\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R \u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020D0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010BR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020D0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010FR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020@0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010BR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020D0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010F¨\u0006W"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "progressValue", "Lpf0/j;", "K", "M", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setRobotCleanConfigChangedListener", "onAttachedToWindow", "", "gray", "setSettingItemGrayBackground", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "setRobotCleanConfig", "inCleanTask", "setRobotInCleanTask", "support", "setRobotSupportMop", "equipped", "setRobotMopEquipped", "show", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "setShowMopQuestionIcon", "visibility", "setCleanTimesSettingTipsVisibility", "setCleanTimesVisibility", "Lcom/tplink/iot/databinding/LayoutRobotCleanSettingBinding;", "a", "Lcom/tplink/iot/databinding/LayoutRobotCleanSettingBinding;", "mBinding", "b", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "mCleanConfigChangedListener", "c", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "mShowMopLevelGuidanceListener", "d", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "mRobotCleanConfig", "e", "Z", "mRobotInCleanTask", "f", "mRobotSupportMop", "g", "mRobotMopEquipped", "i", "mProgressChanging", "Ljava/util/HashMap;", "Lcom/tplink/iot/widget/SmoothSeekbar;", "Lkotlin/collections/HashMap;", "k", "Ljava/util/HashMap;", "mConfigSeekbarMap", "", "o", "Ljava/util/Map;", "mConfigSeekbarOldValueMap", "", "Landroid/widget/LinearLayout;", "p", "[Landroid/widget/LinearLayout;", "mSweepLevelLayoutList", "Landroid/view/View;", "q", "[Landroid/view/View;", "mSweepLevelSpotViewList", "r", "mMopLevelLayoutList", "s", "mMopLevelSpotViewList", "v", "mCleanTimesLayoutList", "w", "mCleanTimesSpotViewList", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapCleanConfigView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutRobotCleanSettingBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private a mCleanConfigChangedListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private b mShowMopLevelGuidanceListener;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private RobotCleanConfig mRobotCleanConfig;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mRobotInCleanTask;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean mRobotSupportMop;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean mRobotMopEquipped;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mProgressChanging;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final HashMap<RobotCleanConfigType, SmoothSeekbar> mConfigSeekbarMap;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final Map<RobotCleanConfigType, Integer> mConfigSeekbarOldValueMap;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout[] mSweepLevelLayoutList;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final View[] mSweepLevelSpotViewList;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout[] mMopLevelLayoutList;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final View[] mMopLevelSpotViewList;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout[] mCleanTimesLayoutList;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final View[] mCleanTimesSpotViewList;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f49034x;

    /* JADX INFO: compiled from: RobotMapCleanConfigView.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¨\u0006\u000b"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void C2(RobotCleanConfigType robotCleanConfigType, int i11);

        void ba(RobotCleanConfig robotCleanConfig);
    }

    /* JADX INFO: compiled from: RobotMapCleanConfigView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "", "Lpf0/j;", "D8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void D8();
    }

    /* JADX INFO: compiled from: RobotMapCleanConfigView.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f49035a;

        static {
            int[] iArr = new int[RobotCleanConfigType.values().length];
            try {
                iArr[RobotCleanConfigType.TYPE_SWEEP_LEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotCleanConfigType.TYPE_MOP_LEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotCleanConfigType.TYPE_CLEAN_TIMES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f49035a = iArr;
        }
    }

    /* JADX INFO: compiled from: RobotMapCleanConfigView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"com/tplink/iot/robot/widget/RobotMapCleanConfigView$d", "Lcom/tplink/iot/widget/SmoothSeekbar$b;", "", "visibleProgress", "Lpf0/j;", "b", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements SmoothSeekbar.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RobotCleanConfigType f49037b;

        /* JADX INFO: compiled from: RobotMapCleanConfigView.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f49038a;

            static {
                int[] iArr = new int[RobotCleanConfigType.values().length];
                try {
                    iArr[RobotCleanConfigType.TYPE_CLEAN_TIMES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RobotCleanConfigType.TYPE_SWEEP_LEVEL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RobotCleanConfigType.TYPE_MOP_LEVEL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f49038a = iArr;
            }
        }

        d(RobotCleanConfigType robotCleanConfigType) {
            this.f49037b = robotCleanConfigType;
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void a(int i11) {
            RobotMapCleanConfigView.this.mProgressChanging = true;
            Integer num = (Integer) RobotMapCleanConfigView.this.mConfigSeekbarOldValueMap.get(this.f49037b);
            if (num != null && i11 == num.intValue()) {
                return;
            }
            RobotMapCleanConfigView.this.mConfigSeekbarOldValueMap.put(this.f49037b, Integer.valueOf(i11));
            RobotMapCleanConfigView.this.K(this.f49037b, i11);
            h0.a(RobotMapCleanConfigView.this.getContext(), 50L);
        }

        @Override // com.tplink.iot.widget.SmoothSeekbar.b
        public void b(int i11) {
            int configValue;
            RobotMapCleanConfigView.this.mProgressChanging = false;
            int i12 = a.f49038a[this.f49037b.ordinal()];
            if (i12 == 1) {
                configValue = RobotCleanTimesType.INSTANCE.fromProgressValue(i11).getConfigValue();
                RobotMapCleanConfigView.this.mRobotCleanConfig.setCleanTimes(configValue);
            } else if (i12 == 2) {
                configValue = RobotSweepLevelType.INSTANCE.fromProgressValue(i11).getConfigValue();
                RobotMapCleanConfigView.this.mRobotCleanConfig.setSweepLevel(configValue);
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                configValue = RobotMopLevelType.INSTANCE.fromProgressValue(i11).getConfigValue();
                RobotMapCleanConfigView.this.mRobotCleanConfig.setMopLevel(configValue);
            }
            a aVar = RobotMapCleanConfigView.this.mCleanConfigChangedListener;
            if (aVar != null) {
                RobotCleanConfigType robotCleanConfigType = this.f49037b;
                RobotMapCleanConfigView robotMapCleanConfigView = RobotMapCleanConfigView.this;
                aVar.C2(robotCleanConfigType, configValue);
                aVar.ba(robotMapCleanConfigView.mRobotCleanConfig);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotMapCleanConfigView(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void K(RobotCleanConfigType robotCleanConfigType, int i11) {
        LayoutRobotCleanSettingBinding layoutRobotCleanSettingBinding = this.mBinding;
        int i12 = c.f49035a[robotCleanConfigType.ordinal()];
        if (i12 == 1) {
            LinearLayout[] linearLayoutArr = this.mSweepLevelLayoutList;
            int length = linearLayoutArr.length;
            int i13 = 0;
            int i14 = 0;
            while (i13 < length) {
                int i15 = i14 + 1;
                linearLayoutArr[i13].setVisibility(i14 == i11 + (-1) ? 0 : 4);
                i13++;
                i14 = i15;
            }
            View[] viewArr = this.mSweepLevelSpotViewList;
            int length2 = viewArr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length2) {
                View view = viewArr[i16];
                int i18 = i17 + 1;
                view.setBackground(i17 >= i11 ? ContextCompat.getDrawable(getContext(), R.drawable.circle_40_black) : ContextCompat.getDrawable(getContext(), R.drawable.circle_bg_white));
                view.setVisibility((i17 == i11 + (-1) || i17 == 0 || i17 == kotlin.collections.m.u(this.mSweepLevelSpotViewList)) ? 4 : 0);
                i16++;
                i17 = i18;
            }
            if (i11 == RobotSweepLevelType.SWEEP_LEVEL_TYPE_5.getProgressValue()) {
                layoutRobotCleanSettingBinding.f37866s4.setVisibility(0);
                return;
            } else {
                layoutRobotCleanSettingBinding.f37866s4.setVisibility(8);
                return;
            }
        }
        if (i12 != 2) {
            if (i12 != 3) {
                return;
            }
            LinearLayout[] linearLayoutArr2 = this.mCleanTimesLayoutList;
            int length3 = linearLayoutArr2.length;
            int i19 = 0;
            int i21 = 0;
            while (i19 < length3) {
                int i22 = i21 + 1;
                linearLayoutArr2[i19].setVisibility(i21 == i11 + (-1) ? 0 : 4);
                i19++;
                i21 = i22;
            }
            View[] viewArr2 = this.mCleanTimesSpotViewList;
            int length4 = viewArr2.length;
            int i23 = 0;
            int i24 = 0;
            while (i23 < length4) {
                View view2 = viewArr2[i23];
                int i25 = i24 + 1;
                view2.setBackground(i24 >= i11 ? ContextCompat.getDrawable(getContext(), R.drawable.circle_40_black) : ContextCompat.getDrawable(getContext(), R.drawable.circle_bg_white));
                view2.setVisibility((i24 == i11 + (-1) || i24 == 0 || i24 == kotlin.collections.m.u(this.mCleanTimesSpotViewList)) ? 4 : 0);
                i23++;
                i24 = i25;
            }
            return;
        }
        if (this.mRobotSupportMop && this.mRobotMopEquipped) {
            LinearLayout[] linearLayoutArr3 = this.mMopLevelLayoutList;
            int length5 = linearLayoutArr3.length;
            int i26 = 0;
            int i27 = 0;
            while (i26 < length5) {
                int i28 = i27 + 1;
                linearLayoutArr3[i26].setVisibility(i27 == i11 + (-1) ? 0 : 4);
                i26++;
                i27 = i28;
            }
            View[] viewArr3 = this.mMopLevelSpotViewList;
            int length6 = viewArr3.length;
            int i29 = 0;
            int i31 = 0;
            while (i29 < length6) {
                View view3 = viewArr3[i29];
                int i32 = i31 + 1;
                view3.setBackground(i31 >= i11 ? ContextCompat.getDrawable(getContext(), R.drawable.circle_40_black) : ContextCompat.getDrawable(getContext(), R.drawable.circle_bg_white));
                view3.setVisibility((i31 == i11 + (-1) || i31 == 0 || i31 == kotlin.collections.m.u(this.mMopLevelSpotViewList)) ? 4 : 0);
                i29++;
                i31 = i32;
            }
            if (i11 == RobotMopLevelType.MOP_LEVEL_TYPE_1.getProgressValue()) {
                layoutRobotCleanSettingBinding.f37851m4.setVisibility(8);
                return;
            }
            if (i11 == RobotMopLevelType.MOP_LEVEL_TYPE_2.getProgressValue()) {
                TextView textView = layoutRobotCleanSettingBinding.f37851m4;
                textView.setText(textView.getContext().getString(R.string.robot_clean_setting_mop_level_2_tips));
                textView.setVisibility(0);
            } else if (i11 == RobotMopLevelType.MOP_LEVEL_TYPE_3.getProgressValue()) {
                TextView textView2 = layoutRobotCleanSettingBinding.f37851m4;
                textView2.setText(textView2.getContext().getString(R.string.robot_clean_setting_mop_level_3_tips));
                textView2.setVisibility(0);
            } else if (i11 == RobotMopLevelType.MOP_LEVEL_TYPE_4.getProgressValue()) {
                TextView textView3 = layoutRobotCleanSettingBinding.f37851m4;
                textView3.setText(textView3.getContext().getString(R.string.robot_clean_setting_mop_level_4_tips));
                textView3.setVisibility(0);
            }
        }
    }

    private final void M() {
        for (Map.Entry<RobotCleanConfigType, SmoothSeekbar> entry : this.mConfigSeekbarMap.entrySet()) {
            entry.getValue().setVisibleProgressListener(new d(entry.getKey()));
        }
        this.mBinding.f37845f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapCleanConfigView.N(this.f49161a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(RobotMapCleanConfigView this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        b bVar = this$0.mShowMopLevelGuidanceListener;
        if (bVar != null) {
            bVar.D8();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setRobotCleanConfig(this.mRobotCleanConfig);
    }

    public final void setCleanTimesSettingTipsVisibility(boolean z11) {
        this.mBinding.f37878x2.setVisibility(z11 ? 0 : 8);
    }

    public final void setCleanTimesVisibility(boolean z11) {
        LayoutRobotCleanSettingBinding layoutRobotCleanSettingBinding = this.mBinding;
        int i11 = z11 ? 0 : 8;
        layoutRobotCleanSettingBinding.f37841b2.setVisibility(i11);
        layoutRobotCleanSettingBinding.B.setVisibility(i11);
        layoutRobotCleanSettingBinding.f37878x2.setVisibility(i11);
    }

    public final void setRobotCleanConfig(RobotCleanConfig cleanConfig) {
        kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        if (this.mProgressChanging) {
            return;
        }
        this.mRobotCleanConfig = cleanConfig;
        for (RobotCleanConfigType robotCleanConfigType : RobotCleanConfigType.values()) {
            int i11 = c.f49035a[robotCleanConfigType.ordinal()];
            if (i11 == 1) {
                int progressValue = RobotSweepLevelType.INSTANCE.fromValue(cleanConfig.getSweepLevel()).getProgressValue();
                SmoothSeekbar smoothSeekbar = this.mConfigSeekbarMap.get(robotCleanConfigType);
                if (smoothSeekbar != null) {
                    smoothSeekbar.setVisibleProgress(progressValue);
                }
                K(robotCleanConfigType, progressValue);
            } else if (i11 != 2) {
                if (i11 == 3) {
                    int progressValue2 = RobotCleanTimesType.INSTANCE.fromValue(cleanConfig.getCleanTimes()).getProgressValue();
                    SmoothSeekbar smoothSeekbar2 = this.mConfigSeekbarMap.get(robotCleanConfigType);
                    if (smoothSeekbar2 != null) {
                        smoothSeekbar2.setVisibleProgress(progressValue2);
                    }
                    K(robotCleanConfigType, progressValue2);
                }
            } else if (this.mRobotSupportMop && this.mRobotMopEquipped) {
                int progressValue3 = RobotMopLevelType.INSTANCE.fromValue(cleanConfig.getMopLevel()).getProgressValue();
                SmoothSeekbar smoothSeekbar3 = this.mConfigSeekbarMap.get(robotCleanConfigType);
                if (smoothSeekbar3 != null) {
                    smoothSeekbar3.setVisibleProgress(progressValue3);
                }
                K(robotCleanConfigType, progressValue3);
            }
        }
    }

    public final void setRobotCleanConfigChangedListener(a aVar) {
        this.mCleanConfigChangedListener = aVar;
    }

    public final void setRobotInCleanTask(boolean z11) {
        this.mRobotInCleanTask = z11;
        LayoutRobotCleanSettingBinding layoutRobotCleanSettingBinding = this.mBinding;
        layoutRobotCleanSettingBinding.f37870v1.setEnabled(!z11);
        layoutRobotCleanSettingBinding.f37878x2.setVisibility(z11 ? 0 : 8);
        layoutRobotCleanSettingBinding.f37867t4.setVisibility(z11 ? 0 : 8);
    }

    public final void setRobotMopEquipped(boolean z11) {
        if (this.mRobotSupportMop) {
            this.mRobotMopEquipped = z11;
            LayoutRobotCleanSettingBinding layoutRobotCleanSettingBinding = this.mBinding;
            if (z11) {
                layoutRobotCleanSettingBinding.f37877x1.setEnabled(true);
                layoutRobotCleanSettingBinding.f37879x4.setVisibility(8);
                setRobotCleanConfig(this.mRobotCleanConfig);
                return;
            }
            SmoothSeekbar smoothSeekbar = layoutRobotCleanSettingBinding.f37877x1;
            smoothSeekbar.setEnabled(false);
            smoothSeekbar.setVisibleProgress(RobotMopLevelType.MOP_LEVEL_TYPE_1.getProgressValue());
            TextView textView = layoutRobotCleanSettingBinding.f37851m4;
            textView.setText(textView.getContext().getString(R.string.robot_clean_setting_mop_not_equipped_tips));
            textView.setVisibility(0);
            LinearLayout[] linearLayoutArr = this.mMopLevelLayoutList;
            int length = linearLayoutArr.length;
            int i11 = 0;
            int i12 = 0;
            while (true) {
                int i13 = 4;
                if (i11 >= length) {
                    break;
                }
                LinearLayout linearLayout = linearLayoutArr[i11];
                int i14 = i12 + 1;
                if (i12 == 0) {
                    i13 = 0;
                }
                linearLayout.setVisibility(i13);
                i11++;
                i12 = i14;
            }
            for (View view : this.mMopLevelSpotViewList) {
                view.setVisibility(4);
            }
            layoutRobotCleanSettingBinding.f37879x4.setVisibility(0);
        }
    }

    public final void setRobotSupportMop(boolean z11) {
        this.mRobotSupportMop = z11;
        this.mBinding.f37838a.setVisibility(z11 ? 0 : 8);
        if (z11) {
            setRobotCleanConfig(this.mRobotCleanConfig);
        }
    }

    public final void setSettingItemGrayBackground(boolean z11) {
        LayoutRobotCleanSettingBinding layoutRobotCleanSettingBinding = this.mBinding;
        if (z11) {
            Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_clean_setting_card);
            if (drawable != null) {
                layoutRobotCleanSettingBinding.B.setBackground(drawable);
                layoutRobotCleanSettingBinding.M.setBackground(drawable);
                layoutRobotCleanSettingBinding.Y.setBackground(drawable);
                layoutRobotCleanSettingBinding.f37879x4.setBackground(drawable);
                layoutRobotCleanSettingBinding.f37867t4.setBackground(drawable);
            }
            Drawable drawable2 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_cleaning_setting_progress);
            if (drawable2 != null) {
                layoutRobotCleanSettingBinding.f37881y1.setProgressDrawable(drawable2);
            }
            Drawable drawable3 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_cleaning_setting_progress);
            if (drawable3 != null) {
                layoutRobotCleanSettingBinding.f37877x1.setProgressDrawable(drawable3);
            }
            Drawable drawable4 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_cleaning_setting_progress);
            if (drawable4 != null) {
                layoutRobotCleanSettingBinding.f37870v1.setProgressDrawable(drawable4);
                return;
            }
            return;
        }
        Drawable drawable5 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_setting);
        if (drawable5 != null) {
            layoutRobotCleanSettingBinding.B.setBackground(drawable5);
            layoutRobotCleanSettingBinding.M.setBackground(drawable5);
            layoutRobotCleanSettingBinding.Y.setBackground(drawable5);
            layoutRobotCleanSettingBinding.f37879x4.setBackground(drawable5);
            layoutRobotCleanSettingBinding.f37867t4.setBackground(drawable5);
        }
        Drawable drawable6 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_cleaning_setting_progress_gray);
        if (drawable6 != null) {
            layoutRobotCleanSettingBinding.f37881y1.setProgressDrawable(drawable6);
        }
        Drawable drawable7 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_cleaning_setting_progress_gray);
        if (drawable7 != null) {
            layoutRobotCleanSettingBinding.f37877x1.setProgressDrawable(drawable7);
        }
        Drawable drawable8 = ContextCompat.getDrawable(getContext(), R.drawable.bg_robot_cleaning_setting_progress_gray);
        if (drawable8 != null) {
            layoutRobotCleanSettingBinding.f37870v1.setProgressDrawable(drawable8);
        }
    }

    public final void setShowMopQuestionIcon(boolean z11, b bVar) {
        this.mBinding.f37845f.setVisibility(z11 ? 0 : 8);
        if (!z11) {
            bVar = null;
        }
        this.mShowMopLevelGuidanceListener = bVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RobotMapCleanConfigView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RobotMapCleanConfigView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        kotlin.jvm.internal.j.h(context, "context");
        this.f49034x = new LinkedHashMap();
        this.mRobotCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);
        this.mRobotSupportMop = true;
        this.mRobotMopEquipped = true;
        this.mConfigSeekbarOldValueMap = new LinkedHashMap();
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(LayoutInflater.from(context), R.layout.layout_robot_clean_setting, this, true);
        LayoutRobotCleanSettingBinding layoutRobotCleanSettingBinding = (LayoutRobotCleanSettingBinding) viewDataBindingInflate;
        HashMap<RobotCleanConfigType, SmoothSeekbar> map = new HashMap<>();
        map.put(RobotCleanConfigType.TYPE_SWEEP_LEVEL, layoutRobotCleanSettingBinding.f37881y1);
        map.put(RobotCleanConfigType.TYPE_MOP_LEVEL, layoutRobotCleanSettingBinding.f37877x1);
        map.put(RobotCleanConfigType.TYPE_CLEAN_TIMES, layoutRobotCleanSettingBinding.f37870v1);
        this.mConfigSeekbarMap = map;
        LinearLayout layoutRobotSweepLevel1 = layoutRobotCleanSettingBinding.Z;
        kotlin.jvm.internal.j.g(layoutRobotSweepLevel1, "layoutRobotSweepLevel1");
        LinearLayout layoutRobotSweepLevel2 = layoutRobotCleanSettingBinding.f37856p0;
        kotlin.jvm.internal.j.g(layoutRobotSweepLevel2, "layoutRobotSweepLevel2");
        LinearLayout layoutRobotSweepLevel3 = layoutRobotCleanSettingBinding.f37840b1;
        kotlin.jvm.internal.j.g(layoutRobotSweepLevel3, "layoutRobotSweepLevel3");
        LinearLayout layoutRobotSweepLevel4 = layoutRobotCleanSettingBinding.f37848i1;
        kotlin.jvm.internal.j.g(layoutRobotSweepLevel4, "layoutRobotSweepLevel4");
        LinearLayout layoutRobotSweepLevel5 = layoutRobotCleanSettingBinding.f37857p1;
        kotlin.jvm.internal.j.g(layoutRobotSweepLevel5, "layoutRobotSweepLevel5");
        this.mSweepLevelLayoutList = new LinearLayout[]{layoutRobotSweepLevel1, layoutRobotSweepLevel2, layoutRobotSweepLevel3, layoutRobotSweepLevel4, layoutRobotSweepLevel5};
        View viewRobotSweepLevelSpot1 = layoutRobotCleanSettingBinding.C4;
        kotlin.jvm.internal.j.g(viewRobotSweepLevelSpot1, "viewRobotSweepLevelSpot1");
        View viewRobotSweepLevelSpot2 = layoutRobotCleanSettingBinding.D4;
        kotlin.jvm.internal.j.g(viewRobotSweepLevelSpot2, "viewRobotSweepLevelSpot2");
        View viewRobotSweepLevelSpot3 = layoutRobotCleanSettingBinding.E4;
        kotlin.jvm.internal.j.g(viewRobotSweepLevelSpot3, "viewRobotSweepLevelSpot3");
        View viewRobotSweepLevelSpot4 = layoutRobotCleanSettingBinding.F4;
        kotlin.jvm.internal.j.g(viewRobotSweepLevelSpot4, "viewRobotSweepLevelSpot4");
        View viewRobotSweepLevelSpot5 = layoutRobotCleanSettingBinding.G4;
        kotlin.jvm.internal.j.g(viewRobotSweepLevelSpot5, "viewRobotSweepLevelSpot5");
        this.mSweepLevelSpotViewList = new View[]{viewRobotSweepLevelSpot1, viewRobotSweepLevelSpot2, viewRobotSweepLevelSpot3, viewRobotSweepLevelSpot4, viewRobotSweepLevelSpot5};
        LinearLayout layoutRobotMopLevel1 = layoutRobotCleanSettingBinding.P;
        kotlin.jvm.internal.j.g(layoutRobotMopLevel1, "layoutRobotMopLevel1");
        LinearLayout layoutRobotMopLevel2 = layoutRobotCleanSettingBinding.Q;
        kotlin.jvm.internal.j.g(layoutRobotMopLevel2, "layoutRobotMopLevel2");
        LinearLayout layoutRobotMopLevel3 = layoutRobotCleanSettingBinding.W;
        kotlin.jvm.internal.j.g(layoutRobotMopLevel3, "layoutRobotMopLevel3");
        LinearLayout layoutRobotMopLevel4 = layoutRobotCleanSettingBinding.X;
        kotlin.jvm.internal.j.g(layoutRobotMopLevel4, "layoutRobotMopLevel4");
        this.mMopLevelLayoutList = new LinearLayout[]{layoutRobotMopLevel1, layoutRobotMopLevel2, layoutRobotMopLevel3, layoutRobotMopLevel4};
        View viewRobotMopLevelSpot1 = layoutRobotCleanSettingBinding.f37883y4;
        kotlin.jvm.internal.j.g(viewRobotMopLevelSpot1, "viewRobotMopLevelSpot1");
        View viewRobotMopLevelSpot2 = layoutRobotCleanSettingBinding.f37885z4;
        kotlin.jvm.internal.j.g(viewRobotMopLevelSpot2, "viewRobotMopLevelSpot2");
        View viewRobotMopLevelSpot3 = layoutRobotCleanSettingBinding.A4;
        kotlin.jvm.internal.j.g(viewRobotMopLevelSpot3, "viewRobotMopLevelSpot3");
        View viewRobotMopLevelSpot4 = layoutRobotCleanSettingBinding.B4;
        kotlin.jvm.internal.j.g(viewRobotMopLevelSpot4, "viewRobotMopLevelSpot4");
        this.mMopLevelSpotViewList = new View[]{viewRobotMopLevelSpot1, viewRobotMopLevelSpot2, viewRobotMopLevelSpot3, viewRobotMopLevelSpot4};
        AppCompatTextView appCompatTextView = layoutRobotCleanSettingBinding.f37849i2;
        kotlin.jvm.internal.p pVar = kotlin.jvm.internal.p.f81172a;
        String str = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{1}, 1));
        kotlin.jvm.internal.j.g(str, "format(format, *args)");
        appCompatTextView.setText(str);
        AppCompatTextView appCompatTextView2 = layoutRobotCleanSettingBinding.f37858p2;
        String str2 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{2}, 1));
        kotlin.jvm.internal.j.g(str2, "format(format, *args)");
        appCompatTextView2.setText(str2);
        AppCompatTextView appCompatTextView3 = layoutRobotCleanSettingBinding.f37871v2;
        String str3 = String.format(TimeModel.NUMBER_FORMAT, Arrays.copyOf(new Object[]{3}, 1));
        kotlin.jvm.internal.j.g(str3, "format(format, *args)");
        appCompatTextView3.setText(str3);
        LinearLayout layoutRobotCleanTimes1 = layoutRobotCleanSettingBinding.H;
        kotlin.jvm.internal.j.g(layoutRobotCleanTimes1, "layoutRobotCleanTimes1");
        LinearLayout layoutRobotCleanTimes2 = layoutRobotCleanSettingBinding.I;
        kotlin.jvm.internal.j.g(layoutRobotCleanTimes2, "layoutRobotCleanTimes2");
        LinearLayout layoutRobotCleanTimes3 = layoutRobotCleanSettingBinding.L;
        kotlin.jvm.internal.j.g(layoutRobotCleanTimes3, "layoutRobotCleanTimes3");
        this.mCleanTimesLayoutList = new LinearLayout[]{layoutRobotCleanTimes1, layoutRobotCleanTimes2, layoutRobotCleanTimes3};
        View viewRobotCleanTimesSpot1 = layoutRobotCleanSettingBinding.f37868u4;
        kotlin.jvm.internal.j.g(viewRobotCleanTimesSpot1, "viewRobotCleanTimesSpot1");
        View viewRobotCleanTimesSpot2 = layoutRobotCleanSettingBinding.f37873v4;
        kotlin.jvm.internal.j.g(viewRobotCleanTimesSpot2, "viewRobotCleanTimesSpot2");
        View viewRobotCleanTimesSpot3 = layoutRobotCleanSettingBinding.f37875w4;
        kotlin.jvm.internal.j.g(viewRobotCleanTimesSpot3, "viewRobotCleanTimesSpot3");
        this.mCleanTimesSpotViewList = new View[]{viewRobotCleanTimesSpot1, viewRobotCleanTimesSpot2, viewRobotCleanTimesSpot3};
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate<LayoutRobotClean…,\n            )\n        }");
        this.mBinding = layoutRobotCleanSettingBinding;
        M();
    }

    public /* synthetic */ RobotMapCleanConfigView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
