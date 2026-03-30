package com.tplink.iot.robot.widget;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.tplink.iot.databinding.FragmentRobotCleanSettingBinding;
import com.tplink.iot.robot.detail.model.RobotCleanConfigType;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCleanConfigBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0016\u0010\u000b\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotCleanConfigBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotCleanSettingBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "Landroid/widget/FrameLayout;", "behavior", "customBehavior", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroid/view/View;", "v", "onClick", "", "g", "Ljava/lang/String;", "mMapName", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView;", "i", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView;", "mRobotMapCleanConfigView", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "k", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "mCleanConfig", "<init>", "()V", "p", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleanConfigBottomFragment extends BaseBottomSheetFragment<FragmentRobotCleanSettingBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private RobotMapCleanConfigView mRobotMapCleanConfigView;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f48979o = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mMapName = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private RobotCleanConfig mCleanConfig = new RobotCleanConfig(0, 0, 0, null, 15, null);

    /* JADX INFO: compiled from: RobotCleanConfigBottomFragment.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u000b"}, d2 = {"com/tplink/iot/robot/widget/RobotCleanConfigBottomFragment$b", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "Lcom/tplink/iot/robot/detail/model/RobotCleanConfigType;", "configType", "", "configValue", "Lpf0/j;", "C2", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "ba", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapCleanConfigView.a {

        /* JADX INFO: compiled from: RobotCleanConfigBottomFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f48981a;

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
                f48981a = iArr;
            }
        }

        b() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void C2(RobotCleanConfigType configType, int i11) {
            kotlin.jvm.internal.j.h(configType, "configType");
            int i12 = a.f48981a[configType.ordinal()];
            if (i12 == 1) {
                RobotCleanConfigBottomFragment.this.mCleanConfig.setCleanTimes(i11);
            } else if (i12 == 2) {
                RobotCleanConfigBottomFragment.this.mCleanConfig.setSweepLevel(i11);
            } else {
                if (i12 != 3) {
                    return;
                }
                RobotCleanConfigBottomFragment.this.mCleanConfig.setMopLevel(i11);
            }
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.a
        public void ba(RobotCleanConfig cleanConfig) {
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48979o.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void customBehavior(BottomSheetBehavior<FrameLayout> behavior) {
        kotlin.jvm.internal.j.h(behavior, "behavior");
        behavior.setState(3);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_clean_setting;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        FragmentRobotCleanSettingBinding mBinding = getMBinding();
        mBinding.setLifecycleOwner(this);
        mBinding.d(this);
        mBinding.f34071b.setText(this.mMapName);
        RobotMapCleanConfigView robotMapCleanConfigView = mBinding.f34072c;
        robotMapCleanConfigView.setRobotSupportMop(true);
        robotMapCleanConfigView.setRobotMopEquipped(true);
        robotMapCleanConfigView.setRobotInCleanTask(false);
        robotMapCleanConfigView.setRobotCleanConfig(this.mCleanConfig);
        robotMapCleanConfigView.setRobotCleanConfigChangedListener(new b());
        this.mRobotMapCleanConfigView = robotMapCleanConfigView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.tv_edit_robot_custom_clean_done) {
            dismissAllowingStateLoss();
        }
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
