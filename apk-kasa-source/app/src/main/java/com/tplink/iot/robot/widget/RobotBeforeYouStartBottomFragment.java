package com.tplink.iot.robot.widget;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.FragmentManager;
import com.tplink.iot.databinding.FragmentRobotBeforeYouStartBinding;
import com.tplink.iot.widget.bottomsheet.BottomSheetOptions;
import com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: RobotBeforeYouStartBottomFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\u0016\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotBeforeYouStartBottomFragment;", "Lcom/tplink/iot/widget/bottomsheet/fragment/BaseBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentRobotBeforeYouStartBinding;", "Lpf0/j;", "gd", "Lkotlin/Function0;", "startMappingListener", "pd", "", "getLayoutId", "initView", "Lcom/tplink/iot/widget/bottomsheet/BottomSheetOptions;", "getOptions", "Landroidx/fragment/app/FragmentManager;", "fm", "qd", "", "g", "Ljava/lang/String;", "actionText", "i", "Lyf0/a;", "actionListener", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotBeforeYouStartBottomFragment extends BaseBottomSheetFragment<FragmentRobotBeforeYouStartBinding> {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> actionListener;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f48974k = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String actionText = "";

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotBeforeYouStartBottomFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotBeforeYouStartBottomFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001e\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotBeforeYouStartBottomFragment$a;", "", "", "actionText", "Lkotlin/Function0;", "Lpf0/j;", "actionListener", "Lcom/tplink/iot/robot/widget/RobotBeforeYouStartBottomFragment;", "a", "KEY_ACTION_TEXT", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotBeforeYouStartBottomFragment a(String actionText, yf0.a<pf0.j> aVar) {
            kotlin.jvm.internal.j.h(actionText, "actionText");
            RobotBeforeYouStartBottomFragment robotBeforeYouStartBottomFragment = new RobotBeforeYouStartBottomFragment();
            Bundle bundle = new Bundle();
            bundle.putString("KEY_ACTION_TEXT", actionText);
            robotBeforeYouStartBottomFragment.setArguments(bundle);
            robotBeforeYouStartBottomFragment.pd(aVar);
            return robotBeforeYouStartBottomFragment;
        }

        private Companion() {
        }
    }

    private final void gd() {
        String string = getString(R.string.robot_start_build_map);
        kotlin.jvm.internal.j.g(string, "getString(R.string.robot_start_build_map)");
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("KEY_ACTION_TEXT", string) : null;
        if (string2 != null) {
            string = string2;
        }
        this.actionText = string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(RobotBeforeYouStartBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kd(RobotBeforeYouStartBottomFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.actionListener;
        if (aVar != null) {
            aVar.invoke();
        }
        this$0.dismissAllowingStateLoss();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f48974k.clear();
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_robot_before_you_start;
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    /* JADX INFO: renamed from: getOptions */
    public BottomSheetOptions getMOptions() {
        return new BottomSheetOptions().topRoundCorner(true).fullscreen(true).skipCollapsed(true).cancelable(true).hideable(true).draggable(false);
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment
    public void initView() {
        gd();
        getMBinding().f34003b.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotBeforeYouStartBottomFragment.jd(this.f49151a, view);
            }
        });
        Button button = getMBinding().f34002a;
        button.setText(this.actionText);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotBeforeYouStartBottomFragment.kd(this.f49152a, view);
            }
        });
    }

    @Override // com.tplink.iot.widget.bottomsheet.fragment.BaseBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pd(yf0.a<pf0.j> aVar) {
        this.actionListener = aVar;
    }

    public final void qd(FragmentManager fm2) {
        kotlin.jvm.internal.j.h(fm2, "fm");
        showSingle(fm2);
    }
}
