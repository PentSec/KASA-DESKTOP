package com.tplink.iot.view.smart.actionsetup.taskdevice;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.iot.Utils.iot.q;
import com.tplink.iot.adapter.smart.SmartAvatarAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.databinding.FragmentActionNameAndIconCardUiBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.widget.UniversalDialog;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplink.libbaseui.base.utils.f0;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libtpnetwork.IoTNetwork.repository.SmartRepository;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import uo.w;

/* JADX INFO: compiled from: ActionNameAndIconFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0003H\u0002J\b\u0010\n\u001a\u00020\u0003H\u0002J\b\u0010\u000b\u001a\u00020\u0003H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0007H\u0002J$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u0012\u0010\u0017\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\b\u0010\u0019\u001a\u00020\u0003H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\u000e\u0010 \u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u001eR\u0016\u0010#\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010D\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010\"R\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006K"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Lcom/tplink/iot/adapter/smart/SmartAvatarAdapter$b;", "Lpf0/j;", "kd", "Ad", "m", "", "yd", "pd", "initView", "qd", "ud", "editMode", "Dd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "onViewStateRestored", "onStart", "onDestroyView", "onBackPressed", "", "avatar", "H4", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment$a;", "actionNameAndIconCallback", "Cd", "c", "Landroid/view/View;", "mRootView", "Lcom/tplink/iot/databinding/FragmentActionNameAndIconCardUiBinding;", "d", "Lcom/tplink/iot/databinding/FragmentActionNameAndIconCardUiBinding;", "mBinding", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "e", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "mActivity", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "f", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "", "g", "I", "mActionEditType", "i", "Ljava/lang/String;", "mAvatarUrl", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "k", "Lcom/tplink/iot/cloud/bean/smart/common/SmartInfo;", "mSmartInfo", "Lcom/tplink/iot/adapter/smart/SmartAvatarAdapter;", "o", "Lcom/tplink/iot/adapter/smart/SmartAvatarAdapter;", "mAdapter", "Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "p", "Lcom/tplink/libbaseui/base/widget/DrawableEditText;", "mNameEt", "q", "mDoneBtn", "r", "Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment$a;", "mActionNameAndIconCallback", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ActionNameAndIconFragment extends BaseFragment implements SmartAvatarAdapter.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View mRootView;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private FragmentActionNameAndIconCardUiBinding mBinding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private SmartActionDetailActivity mActivity;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ActionSetupViewModel mActionSetupViewModel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SmartInfo mSmartInfo;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private SmartAvatarAdapter mAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DrawableEditText mNameEt;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private View mDoneBtn;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private a mActionNameAndIconCallback;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<Integer, View> f57426s = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mActionEditType = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String mAvatarUrl = "";

    /* JADX INFO: compiled from: ActionNameAndIconFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment$a;", "", "Lpf0/j;", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void b();
    }

    private final void Ad() {
        String string;
        Dd(false);
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        ActionSetupViewModel actionSetupViewModel2 = null;
        if (actionSetupViewModel == null) {
            j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        SmartInfo smartInfoZ = actionSetupViewModel.Z();
        DrawableEditText drawableEditText = this.mNameEt;
        if (drawableEditText == null) {
            j.y("mNameEt");
            drawableEditText = null;
        }
        Editable text = drawableEditText.getText();
        if (text != null && (string = text.toString()) != null) {
            smartInfoZ.setName(string);
            ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
            if (actionSetupViewModel3 == null) {
                j.y("mActionSetupViewModel");
                actionSetupViewModel3 = null;
            }
            actionSetupViewModel3.l1(string);
        }
        if (smartInfoZ.getTriggerSetting() == null) {
            smartInfoZ.setTriggerSetting(new SmartTrigger());
        }
        ActionSetupViewModel actionSetupViewModel4 = this.mActionSetupViewModel;
        if (actionSetupViewModel4 == null) {
            j.y("mActionSetupViewModel");
            actionSetupViewModel4 = null;
        }
        if (actionSetupViewModel4.R0()) {
            smartInfoZ.getTriggerSetting().setSchedules(null);
            smartInfoZ.getTriggerSetting().setThings(null);
        } else {
            SmartTrigger triggerSetting = smartInfoZ.getTriggerSetting();
            ActionSetupViewModel actionSetupViewModel5 = this.mActionSetupViewModel;
            if (actionSetupViewModel5 == null) {
                j.y("mActionSetupViewModel");
                actionSetupViewModel5 = null;
            }
            triggerSetting.setCondition(Byte.valueOf(actionSetupViewModel5.G0()));
        }
        smartInfoZ.setAvatarUrl(this.mAvatarUrl);
        ActionSetupViewModel actionSetupViewModel6 = this.mActionSetupViewModel;
        if (actionSetupViewModel6 == null) {
            j.y("mActionSetupViewModel");
            actionSetupViewModel6 = null;
        }
        actionSetupViewModel6.N1(smartInfoZ);
        this.mSmartInfo = smartInfoZ;
        if (ud()) {
            Lc();
            return;
        }
        SmartActionDetailActivity smartActionDetailActivity = this.mActivity;
        if (smartActionDetailActivity == null) {
            j.y("mActivity");
            smartActionDetailActivity = null;
        }
        f0.w(smartActionDetailActivity);
        w.d();
        ActionSetupViewModel actionSetupViewModel7 = this.mActionSetupViewModel;
        if (actionSetupViewModel7 == null) {
            j.y("mActionSetupViewModel");
        } else {
            actionSetupViewModel2 = actionSetupViewModel7;
        }
        actionSetupViewModel2.C1(smartInfoZ, false);
    }

    private final void Dd(boolean z11) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            if (!z11) {
                wb0.a.g(activity);
                return;
            }
            DrawableEditText drawableEditText = this.mNameEt;
            if (drawableEditText == null) {
                j.y("mNameEt");
                drawableEditText = null;
            }
            drawableEditText.m();
            wb0.a.i(activity);
        }
    }

    private final void initView() {
        SmartActionDetailActivity smartActionDetailActivity = this.mActivity;
        View view = null;
        if (smartActionDetailActivity == null) {
            j.y("mActivity");
            smartActionDetailActivity = null;
        }
        View view2 = this.mRootView;
        if (view2 == null) {
            j.y("mRootView");
            view2 = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, view2.findViewById(R.id.toolbar_action_name_and_icon));
        int i11 = this.mActionEditType;
        String string = i11 != 1 ? i11 != 2 ? i11 != 3 ? getString(R.string.common_details) : getString(R.string.smart_action_name_and_icon_title) : getString(R.string.add_smart_automation_title) : getString(R.string.add_smart_shortcut_title);
        j.g(string, "when (mActionEditType) {…common_details)\n        }");
        View view3 = this.mRootView;
        if (view3 == null) {
            j.y("mRootView");
            view3 = null;
        }
        ((TextView) view3.findViewById(R.id.toolbar_action_name_and_icon_title)).setText(string);
        SmartAvatarAdapter smartAvatarAdapter = new SmartAvatarAdapter(this.mAvatarUrl);
        smartAvatarAdapter.r(this);
        this.mAdapter = smartAvatarAdapter;
        View view4 = this.mRootView;
        if (view4 == null) {
            j.y("mRootView");
            view4 = null;
        }
        RecyclerView recyclerView = (RecyclerView) view4.findViewById(R.id.recycler_view_action_icon);
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), 4));
        SmartAvatarAdapter smartAvatarAdapter2 = this.mAdapter;
        if (smartAvatarAdapter2 == null) {
            j.y("mAdapter");
            smartAvatarAdapter2 = null;
        }
        recyclerView.setAdapter(smartAvatarAdapter2);
        View view5 = this.mRootView;
        if (view5 == null) {
            j.y("mRootView");
            view5 = null;
        }
        View viewFindViewById = view5.findViewById(R.id.btn_action_name_and_icon_done);
        j.g(viewFindViewById, "mRootView.findViewById<V…ction_name_and_icon_done)");
        this.mDoneBtn = viewFindViewById;
        View view6 = this.mRootView;
        if (view6 == null) {
            j.y("mRootView");
        } else {
            view = view6;
        }
        View viewFindViewById2 = view.findViewById(R.id.et_action_name);
        DrawableEditText drawableEditText = (DrawableEditText) viewFindViewById2;
        q.a(drawableEditText, 64);
        j.g(viewFindViewById2, "mRootView.findViewById<D…tText(this, 64)\n        }");
        this.mNameEt = drawableEditText;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void jd(ActionNameAndIconFragment this$0) {
        j.h(this$0, "this$0");
        this$0.Lc();
    }

    private final void kd() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        ActionSetupViewModel actionSetupViewModel2 = null;
        if (actionSetupViewModel == null) {
            j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        actionSetupViewModel.l1(actionSetupViewModel.Z().getName());
        DrawableEditText drawableEditText = this.mNameEt;
        if (drawableEditText == null) {
            j.y("mNameEt");
            drawableEditText = null;
        }
        ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
        if (actionSetupViewModel3 == null) {
            j.y("mActionSetupViewModel");
        } else {
            actionSetupViewModel2 = actionSetupViewModel3;
        }
        String actionName = actionSetupViewModel2.U();
        if (actionName != null) {
            j.g(actionName, "actionName");
            drawableEditText.setText(actionName);
            drawableEditText.setSelection(actionName.length());
        }
    }

    private final void m() {
        Dd(false);
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        View view = null;
        if (actionSetupViewModel == null) {
            j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        SmartInfo smartInfoZ = actionSetupViewModel.Z();
        DrawableEditText drawableEditText = this.mNameEt;
        if (drawableEditText == null) {
            j.y("mNameEt");
            drawableEditText = null;
        }
        Editable text = drawableEditText.getText();
        if ((j.c(text != null ? text.toString() : null, smartInfoZ.getName()) && j.c(this.mAvatarUrl, smartInfoZ.getAvatarUrl())) ? false : true) {
            View view2 = this.mDoneBtn;
            if (view2 == null) {
                j.y("mDoneBtn");
            } else {
                view = view2;
            }
            if (view.isEnabled()) {
                new UniversalDialog.a().r(getString(R.string.camera_alarm_leave_message)).v(getString(R.string.camera_alarm_stay)).t(getString(R.string.camera_alarm_leave)).s(new UniversalDialog.c() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.a
                    @Override // com.tplink.iot.widget.UniversalDialog.c
                    public final void a() {
                        ActionNameAndIconFragment.jd(this.f57443a);
                    }
                }).m().show(getChildFragmentManager(), "");
                return;
            }
        }
        Lc();
    }

    private final void pd() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        ActionSetupViewModel actionSetupViewModel2 = null;
        if (actionSetupViewModel == null) {
            j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        this.mActionEditType = actionSetupViewModel.S();
        SmartInfo smartInfoZ = actionSetupViewModel.Z();
        this.mSmartInfo = smartInfoZ;
        String avatarUrl = smartInfoZ.getAvatarUrl();
        j.g(avatarUrl, "smartInfo.avatarUrl");
        this.mAvatarUrl = avatarUrl;
        actionSetupViewModel.l1(smartInfoZ.getName());
        if (this.mActionEditType == 1) {
            SmartTrigger smartTrigger = new SmartTrigger();
            smartTrigger.setManual(true);
            smartInfoZ.setTriggerSetting(smartTrigger);
            ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
            if (actionSetupViewModel3 == null) {
                j.y("mActionSetupViewModel");
            } else {
                actionSetupViewModel2 = actionSetupViewModel3;
            }
            actionSetupViewModel2.v1(true);
            if (TextUtils.isEmpty(this.mAvatarUrl) || j.c("avatarUrl", this.mAvatarUrl)) {
                String str = SmartRepository.G[0];
                j.g(str, "SmartRepository.SHORTCUT_AVATARS[0]");
                this.mAvatarUrl = str;
            }
            smartInfoZ.setAvatarUrl(this.mAvatarUrl);
        }
    }

    private final void qd() {
        View view = this.mRootView;
        DrawableEditText drawableEditText = null;
        if (view == null) {
            j.y("mRootView");
            view = null;
        }
        ((Toolbar) view.findViewById(R.id.toolbar_action_name_and_icon)).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ActionNameAndIconFragment.rd(this.f57444a, view2);
            }
        });
        View view2 = this.mDoneBtn;
        if (view2 == null) {
            j.y("mDoneBtn");
            view2 = null;
        }
        view2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                ActionNameAndIconFragment.sd(this.f57445a, view3);
            }
        });
        View view3 = this.mRootView;
        if (view3 == null) {
            j.y("mRootView");
            view3 = null;
        }
        view3.findViewById(R.id.layout_effective_time_item).setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskdevice.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ActionNameAndIconFragment.td(this.f57543a, view4);
            }
        });
        DrawableEditText drawableEditText2 = this.mNameEt;
        if (drawableEditText2 == null) {
            j.y("mNameEt");
        } else {
            drawableEditText = drawableEditText2;
        }
        drawableEditText.f(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(ActionNameAndIconFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sd(ActionNameAndIconFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.Ad();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void td(ActionNameAndIconFragment this$0, View view) {
        String string;
        j.h(this$0, "this$0");
        this$0.Dd(false);
        DrawableEditText drawableEditText = this$0.mNameEt;
        ActionSetupViewModel actionSetupViewModel = null;
        if (drawableEditText == null) {
            j.y("mNameEt");
            drawableEditText = null;
        }
        Editable text = drawableEditText.getText();
        if (text != null && (string = text.toString()) != null) {
            ActionSetupViewModel actionSetupViewModel2 = this$0.mActionSetupViewModel;
            if (actionSetupViewModel2 == null) {
                j.y("mActionSetupViewModel");
            } else {
                actionSetupViewModel = actionSetupViewModel2;
            }
            actionSetupViewModel.l1(string);
        }
        a aVar = this$0.mActionNameAndIconCallback;
        if (aVar != null) {
            aVar.b();
        }
    }

    private final boolean ud() {
        int i11 = this.mActionEditType;
        return i11 == 3 || i11 == 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean yd() {
        if (this.mSmartInfo == null) {
            return false;
        }
        DrawableEditText drawableEditText = this.mNameEt;
        if (drawableEditText == null) {
            j.y("mNameEt");
            drawableEditText = null;
        }
        boolean z11 = !TextUtils.isEmpty(drawableEditText.getText());
        return this.mActionEditType == 1 ? z11 && (!TextUtils.isEmpty(this.mAvatarUrl) && !j.c(this.mAvatarUrl, "avatarUrl")) : z11;
    }

    public final void Cd(a actionNameAndIconCallback) {
        j.h(actionNameAndIconCallback, "actionNameAndIconCallback");
        this.mActionNameAndIconCallback = actionNameAndIconCallback;
    }

    @Override // com.tplink.iot.adapter.smart.SmartAvatarAdapter.b
    public void H4(String avatar) {
        j.h(avatar, "avatar");
        this.mAvatarUrl = avatar;
        View view = this.mDoneBtn;
        if (view == null) {
            j.y("mDoneBtn");
            view = null;
        }
        view.setEnabled(yd());
    }

    public void _$_clearFindViewByIdCache() {
        this.f57426s.clear();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        m();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_action_name_and_icon_card_ui, container, false);
        j.g(viewInflate, "inflater.inflate(R.layou…        container, false)");
        this.mRootView = viewInflate;
        FragmentActivity activity = getActivity();
        j.f(activity, "null cannot be cast to non-null type com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity");
        SmartActionDetailActivity smartActionDetailActivity = (SmartActionDetailActivity) activity;
        this.mActivity = smartActionDetailActivity;
        if (smartActionDetailActivity == null) {
            j.y("mActivity");
            smartActionDetailActivity = null;
        }
        this.mActionSetupViewModel = (ActionSetupViewModel) new ViewModelProvider(smartActionDetailActivity).get(ActionSetupViewModel.class);
        View view = this.mRootView;
        if (view == null) {
            j.y("mRootView");
            view = null;
        }
        FragmentActionNameAndIconCardUiBinding fragmentActionNameAndIconCardUiBinding = (FragmentActionNameAndIconCardUiBinding) DataBindingUtil.bind(view);
        if (fragmentActionNameAndIconCardUiBinding != null) {
            fragmentActionNameAndIconCardUiBinding.setLifecycleOwner(this);
            ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
            if (actionSetupViewModel == null) {
                j.y("mActionSetupViewModel");
                actionSetupViewModel = null;
            }
            fragmentActionNameAndIconCardUiBinding.d(actionSetupViewModel);
        } else {
            fragmentActionNameAndIconCardUiBinding = null;
        }
        this.mBinding = fragmentActionNameAndIconCardUiBinding;
        pd();
        initView();
        qd();
        View view2 = this.mRootView;
        if (view2 != null) {
            return view2;
        }
        j.y("mRootView");
        return null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Dd(false);
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dd(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        kd();
    }

    /* JADX INFO: compiled from: ActionNameAndIconFragment.kt */
    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016J*\u0010\u000b\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\fH\u0016¨\u0006\u000e"}, d2 = {"com/tplink/iot/view/smart/actionsetup/taskdevice/ActionNameAndIconFragment$b", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Lpf0/j;", "beforeTextChanged", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ActionSetupViewModel actionSetupViewModel = ActionNameAndIconFragment.this.mActionSetupViewModel;
            View view = null;
            if (actionSetupViewModel == null) {
                j.y("mActionSetupViewModel");
                actionSetupViewModel = null;
            }
            actionSetupViewModel.l1(String.valueOf(editable));
            View view2 = ActionNameAndIconFragment.this.mDoneBtn;
            if (view2 == null) {
                j.y("mDoneBtn");
            } else {
                view = view2;
            }
            view.setEnabled(ActionNameAndIconFragment.this.yd());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
