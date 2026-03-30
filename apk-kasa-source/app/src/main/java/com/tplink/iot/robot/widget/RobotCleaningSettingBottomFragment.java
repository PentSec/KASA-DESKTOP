package com.tplink.iot.robot.widget;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.FragmentRobotRemoteControlCleanSettingsBinding;
import com.tplink.iot.robot.widget.RobotMapCleanConfigView;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotCleaningSettingBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u000e\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\u000e\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nJ\b\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0010\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u000e\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotCleaningSettingBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotRemoteControlCleanSettingsBinding;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "Lpf0/j;", "jd", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "cleanConfigChangedListener", "kd", "", "isSupportMop", "qd", "pd", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "rd", "g", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", "<init>", "()V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotCleaningSettingBottomFragment extends BaseBottomSheetFragment<FragmentRobotRemoteControlCleanSettingsBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private RobotMapCleanConfigView.a cleanConfigChangedListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map<Integer, View> f48988i = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotCleaningSettingBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotCleaningSettingBottomFragment.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotCleaningSettingBottomFragment$a;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanConfig;", "cleanConfig", "", "isSupportMop", "mopEquipped", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/tplink/iot/robot/widget/RobotCleaningSettingBottomFragment;", "a", "", "KEY_CLEAN_CONFIG", "Ljava/lang/String;", "KEY_MOP_EQUIPPED", "KEY_SUPPORT_MOP", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ RobotCleaningSettingBottomFragment b(Companion companion, RobotCleanConfig robotCleanConfig, boolean z11, boolean z12, RobotMapCleanConfigView.a aVar, int i11, Object obj) {
            if ((i11 & 8) != 0) {
                aVar = null;
            }
            return companion.a(robotCleanConfig, z11, z12, aVar);
        }

        public final RobotCleaningSettingBottomFragment a(RobotCleanConfig cleanConfig, boolean isSupportMop, boolean mopEquipped, RobotMapCleanConfigView.a listener) {
            kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
            RobotCleaningSettingBottomFragment robotCleaningSettingBottomFragment = new RobotCleaningSettingBottomFragment();
            robotCleaningSettingBottomFragment.cleanConfigChangedListener = listener;
            Bundle bundle = new Bundle();
            bundle.putSerializable("KEY_CLEAN_CONFIG", cleanConfig);
            bundle.putSerializable("KEY_SUPPORT_MOP", Boolean.valueOf(isSupportMop));
            bundle.putSerializable("KEY_MOP_EQUIPPED", Boolean.valueOf(mopEquipped));
            robotCleaningSettingBottomFragment.setArguments(bundle);
            robotCleaningSettingBottomFragment.kd(listener);
            return robotCleaningSettingBottomFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: RobotCleaningSettingBottomFragment.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/iot/robot/widget/RobotCleaningSettingBottomFragment$b", "Lcom/tplink/iot/robot/widget/RobotMapCleanConfigView$b;", "Lpf0/j;", "D8", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements RobotMapCleanConfigView.b {
        b() {
        }

        @Override // com.tplink.iot.robot.widget.RobotMapCleanConfigView.b
        public void D8() {
            FragmentManager supportFragmentManager;
            FragmentActivity activity = RobotCleaningSettingBottomFragment.this.getActivity();
            if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
                return;
            }
            RobotMopLevelGuidanceBottomFragment.INSTANCE.a().Zc(supportFragmentManager);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gd(RobotCleaningSettingBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48988i.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_remote_control_clean_settings;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(false).skipCollapsed(true);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("KEY_CLEAN_CONFIG");
            kotlin.jvm.internal.j.f(serializable, "null cannot be cast to non-null type com.tplink.libtpnetwork.robotnetwork.datamodel.RobotCleanConfig");
            boolean z11 = arguments.getBoolean("KEY_SUPPORT_MOP", false);
            boolean z12 = arguments.getBoolean("KEY_MOP_EQUIPPED", false);
            RobotMapCleanConfigView robotMapCleanConfigView = getMBinding().f34463d;
            robotMapCleanConfigView.setRobotCleanConfig((RobotCleanConfig) serializable);
            robotMapCleanConfigView.setRobotSupportMop(z11);
            robotMapCleanConfigView.setRobotMopEquipped(z12);
        }
        RobotMapCleanConfigView robotMapCleanConfigView2 = getMBinding().f34463d;
        robotMapCleanConfigView2.setRobotCleanConfigChangedListener(this.cleanConfigChangedListener);
        robotMapCleanConfigView2.setCleanTimesSettingTipsVisibility(false);
        robotMapCleanConfigView2.setCleanTimesVisibility(false);
        robotMapCleanConfigView2.setShowMopQuestionIcon(true, new b());
        getMBinding().f34460a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotCleaningSettingBottomFragment.gd(this.f49157a, view);
            }
        });
    }

    public final void jd(RobotCleanConfig cleanConfig) {
        kotlin.jvm.internal.j.h(cleanConfig, "cleanConfig");
        getMBinding().f34463d.setRobotCleanConfig(cleanConfig);
    }

    public final void kd(RobotMapCleanConfigView.a aVar) {
        this.cleanConfigChangedListener = aVar;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pd(boolean z11) {
        getMBinding().f34463d.setRobotMopEquipped(z11);
    }

    public final void qd(boolean z11) {
        getMBinding().f34463d.setRobotSupportMop(z11);
    }

    public final void rd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        showSingle(fm2);
    }
}
