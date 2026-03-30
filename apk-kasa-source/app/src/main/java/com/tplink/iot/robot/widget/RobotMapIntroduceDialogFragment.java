package com.tplink.iot.robot.widget;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.DialogFragment;
import com.tplink.iot.databinding.FragmentRobotMapIntroduceBinding;
import com.tplink.iot.devicecommon.feature.PAGViewFeature;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.libpag.PAGView;

/* JADX INFO: compiled from: RobotMapIntroduceDialogFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \"2\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0002H\u0002J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002J\u0012\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0013\u001a\u00020\u0002H\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006#"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapIntroduceDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Lpf0/j;", "Pc", "initView", "Wc", "Vc", "", "pagFilePath", "Uc", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "onStart", "Lcom/tplink/iot/databinding/FragmentRobotMapIntroduceBinding;", "a", "Lcom/tplink/iot/databinding/FragmentRobotMapIntroduceBinding;", "binding", "", "b", "I", "type", "c", "curStep", "d", "stepTotal", "<init>", "()V", "f", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RobotMapIntroduceDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private FragmentRobotMapIntroduceBinding binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int type;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<Integer, View> f49046e = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int curStep = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int stepTotal = 4;

    /* JADX INFO: renamed from: com.tplink.iot.robot.widget.RobotMapIntroduceDialogFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotMapIntroduceDialogFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/robot/widget/RobotMapIntroduceDialogFragment$a;", "", "", "type", "Lcom/tplink/iot/robot/widget/RobotMapIntroduceDialogFragment;", "a", "", "KEY_TYPE", "Ljava/lang/String;", "TYPE_NO_GO_ZONE_MANAGEMENT_STEPS", "I", "TYPE_ROOM_MANAGEMENT", "TYPE_ROOM_MANAGEMENT_STEPS", "TYPE_ZONE_MANAGEMENT", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final RobotMapIntroduceDialogFragment a(int type) {
            RobotMapIntroduceDialogFragment robotMapIntroduceDialogFragment = new RobotMapIntroduceDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_TYPE", type);
            robotMapIntroduceDialogFragment.setArguments(bundle);
            return robotMapIntroduceDialogFragment;
        }

        private Companion() {
        }
    }

    private final void Pc() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i11 = arguments.getInt("KEY_TYPE");
            this.type = i11;
            this.stepTotal = i11 == 0 ? 4 : 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rc(RobotMapIntroduceDialogFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        WssAmazonInstrWebActivity.mh(this$0.getContext(), "https://www.tapo.com/product/robot-vacuum/tapo-rv30-plus/?app=tapo");
        this$0.dismissAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Tc(RobotMapIntroduceDialogFragment this$0, FragmentRobotMapIntroduceBinding this_apply, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(this_apply, "$this_apply");
        int i11 = this$0.curStep;
        if (i11 == this$0.stepTotal) {
            this$0.dismissAllowingStateLoss();
        } else {
            this$0.curStep = i11 + 1;
            this_apply.f34369z.setText(this$0.getString(R.string.action_got_it) + " (" + this$0.curStep + '/' + this$0.stepTotal + ')');
            this_apply.d(Boolean.valueOf(this$0.curStep == this$0.stepTotal));
        }
        this$0.Vc();
        this$0.Wc();
        this_apply.e(Integer.valueOf(this$0.curStep));
    }

    private final void Uc(String str) {
        PAGViewFeature.Companion companion = PAGViewFeature.INSTANCE;
        FragmentRobotMapIntroduceBinding fragmentRobotMapIntroduceBinding = this.binding;
        if (fragmentRobotMapIntroduceBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            fragmentRobotMapIntroduceBinding = null;
        }
        PAGView pAGView = fragmentRobotMapIntroduceBinding.f34368y;
        kotlin.jvm.internal.j.g(pAGView, "binding.pagView");
        PAGViewFeature.Companion.d(companion, this, pAGView, str, null, 8, null);
    }

    private final void Vc() {
        if (this.type != 0) {
            int i11 = this.curStep;
            if (i11 == 1) {
                Uc(du.a.g());
                return;
            } else {
                if (i11 != 2) {
                    return;
                }
                Uc(du.a.f());
                return;
            }
        }
        int i12 = this.curStep;
        if (i12 == 1) {
            Uc(du.a.c());
        } else if (i12 == 2) {
            Uc(du.a.e());
        } else {
            if (i12 != 3) {
                return;
            }
            Uc(du.a.d());
        }
    }

    private final void Wc() {
        String string;
        FragmentRobotMapIntroduceBinding fragmentRobotMapIntroduceBinding = this.binding;
        if (fragmentRobotMapIntroduceBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            fragmentRobotMapIntroduceBinding = null;
        }
        if (this.type == 0) {
            int i11 = this.curStep;
            string = i11 != 1 ? i11 != 2 ? i11 != 3 ? getString(R.string.robot_map_learn_more) : getString(R.string.robot_map_room_management_tip3) : getString(R.string.robot_map_room_management_tip2) : getString(R.string.robot_map_room_management_tip1);
        } else {
            int i12 = this.curStep;
            string = i12 != 1 ? i12 != 2 ? getString(R.string.robot_map_learn_more) : getString(R.string.robot_map_no_go_zone_management_tip2) : getString(R.string.robot_map_no_go_zone_management_tip1);
        }
        fragmentRobotMapIntroduceBinding.f(string);
    }

    private final void initView() {
        final FragmentRobotMapIntroduceBinding fragmentRobotMapIntroduceBinding = this.binding;
        if (fragmentRobotMapIntroduceBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            fragmentRobotMapIntroduceBinding = null;
        }
        fragmentRobotMapIntroduceBinding.d(Boolean.FALSE);
        fragmentRobotMapIntroduceBinding.e(Integer.valueOf(this.curStep));
        fragmentRobotMapIntroduceBinding.h(Integer.valueOf(this.type));
        Vc();
        Wc();
        fragmentRobotMapIntroduceBinding.f34369z.setText(getString(R.string.action_got_it) + " (" + this.curStep + '/' + this.stepTotal + ')');
        fragmentRobotMapIntroduceBinding.A.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapIntroduceDialogFragment.Rc(this.f49164a, view);
            }
        });
        fragmentRobotMapIntroduceBinding.f34351a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.robot.widget.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RobotMapIntroduceDialogFragment.Tc(this.f49165a, fragmentRobotMapIntroduceBinding, view);
            }
        });
    }

    public void _$_clearFindViewByIdCache() {
        this.f49046e.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Pc();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Window window;
        kotlin.jvm.internal.j.h(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, R.layout.fragment_robot_map_introduce, container, true);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater, R.layo…ntroduce, container,true)");
        this.binding = (FragmentRobotMapIntroduceBinding) viewDataBindingInflate;
        initView();
        FragmentRobotMapIntroduceBinding fragmentRobotMapIntroduceBinding = this.binding;
        if (fragmentRobotMapIntroduceBinding == null) {
            kotlin.jvm.internal.j.y("binding");
            fragmentRobotMapIntroduceBinding = null;
        }
        View root = fragmentRobotMapIntroduceBinding.getRoot();
        kotlin.jvm.internal.j.g(root, "binding.root");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (getDialog() != null) {
            Dialog dialog = getDialog();
            kotlin.jvm.internal.j.e(dialog);
            dialog.setCanceledOnTouchOutside(false);
            Dialog dialog2 = getDialog();
            kotlin.jvm.internal.j.e(dialog2);
            Window window = dialog2.getWindow();
            if (window != null) {
                window.setDimAmount(0.4f);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.width = -1;
                attributes.height = (getResources().getDisplayMetrics().heightPixels / 10) * 8;
                window.setAttributes(attributes);
            }
        }
    }
}
