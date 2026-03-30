package com.tplink.iot.view.smart.actionsetup.taskgroup;

import android.content.Context;
import android.view.MenuItem;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.Utils.iot.t;
import com.tplink.iot.cloud.bean.group.common.GroupInfo;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartGroupAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartReferAction;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.databinding.FragmentGroupControlBinding;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import g80.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.i0;
import kotlin.jvm.internal.j;
import pf0.f;
import pf0.h;

/* JADX INFO: compiled from: GroupControlFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001AB\u0007¢\u0006\u0004\b?\u0010@J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u0014\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0002J\u0014\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016J\u0012\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u001b\u001a\u00020\u0019H\u0016J\u000e\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010%\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010%\u001a\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010>\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskgroup/GroupControlFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentGroupControlBinding;", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", MigrationParams.Trait.GROUP, "Lpf0/j;", "yd", "Ad", "Lcom/tplink/iot/cloud/bean/smart/common/SmartGroupAction;", "groupAction", "kd", "", "", "", "sd", "td", "", "getLayoutId", "Landroid/content/Context;", "context", "onAttach", "initView", "Landroid/view/MenuItem;", "item", "", "onMenuItemClick", "onBackPressed", "Lcom/tplink/iot/view/smart/actionsetup/taskgroup/GroupControlFragment$a;", "callback", "Cd", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "i", "Lcom/tplink/iot/view/smart/actionsetup/SmartActionDetailActivity;", "mActivity", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "k", "Lpf0/f;", "pd", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "o", "Lcom/tplink/iot/cloud/bean/group/common/GroupInfo;", "mCurrentGroup", "p", "Lcom/tplink/iot/view/smart/actionsetup/taskgroup/GroupControlFragment$a;", "mGroupControlSaveCallback", "Landroidx/appcompat/widget/Toolbar;", "q", "qd", "()Landroidx/appcompat/widget/Toolbar;", "mToolbar", "Landroid/widget/TextView;", "r", "rd", "()Landroid/widget/TextView;", "mToolbarTitle", "s", "Landroid/view/MenuItem;", "mDoneMenuBtn", "v", "Ljava/lang/String;", "mGroupName", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GroupControlFragment extends IoTMVVMBaseFragment<FragmentGroupControlBinding> implements Toolbar.OnMenuItemClickListener {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private SmartActionDetailActivity mActivity;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private GroupInfo mCurrentGroup;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private a mGroupControlSaveCallback;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private MenuItem mDoneMenuBtn;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f57583w = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final f mActionSetupViewModel = b.b(new yf0.a<ActionSetupViewModel>() { // from class: com.tplink.iot.view.smart.actionsetup.taskgroup.GroupControlFragment$mActionSetupViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ActionSetupViewModel invoke() {
            SmartActionDetailActivity smartActionDetailActivity = this.this$0.mActivity;
            if (smartActionDetailActivity == null) {
                j.y("mActivity");
                smartActionDetailActivity = null;
            }
            return (ActionSetupViewModel) new ViewModelProvider(smartActionDetailActivity).get(ActionSetupViewModel.class);
        }
    });

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f mToolbar = b.b(new yf0.a<Toolbar>() { // from class: com.tplink.iot.view.smart.actionsetup.taskgroup.GroupControlFragment$mToolbar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final Toolbar invoke() {
            return (Toolbar) this.this$0.getMBinding().getRoot().findViewById(R.id.toolbar);
        }
    });

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final f mToolbarTitle = b.b(new yf0.a<TextView>() { // from class: com.tplink.iot.view.smart.actionsetup.taskgroup.GroupControlFragment$mToolbarTitle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TextView invoke() {
            return (TextView) this.this$0.getMBinding().getRoot().findViewById(R.id.toolbar_title);
        }
    });

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private String mGroupName = "";

    /* JADX INFO: compiled from: GroupControlFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/taskgroup/GroupControlFragment$a;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a();
    }

    private final void Ad() {
        String name;
        String avatarUrl;
        GroupInfo groupInfo = this.mCurrentGroup;
        if (groupInfo == null) {
            return;
        }
        SmartGroupAction smartGroupAction = new SmartGroupAction();
        smartGroupAction.setId(groupInfo.getId());
        smartGroupAction.setDelaySeconds(pd().A0());
        GroupInfo groupInfoP = pd().P(groupInfo.getId());
        if ((groupInfoP == null || (name = groupInfoP.getName()) == null) && (name = groupInfo.getName()) == null) {
            name = "";
        }
        smartGroupAction.setName(name);
        smartGroupAction.setAvatarUrl(((groupInfoP == null || (avatarUrl = groupInfoP.getAvatarUrl()) == null) && (avatarUrl = groupInfo.getAvatarUrl()) == null) ? "" : avatarUrl);
        kd(smartGroupAction);
        SmartInfo smartInfoZ = pd().Z();
        j.g(smartInfoZ, "mActionSetupViewModel.cachedSmartInfo");
        SmartAction actionSetting = smartInfoZ.getActionSetting();
        if (actionSetting == null) {
            actionSetting = new SmartAction();
        }
        List<SmartGroupAction> groups = actionSetting.getGroups();
        if (groups == null) {
            groups = new ArrayList<>();
        }
        String id2 = groupInfo.getId();
        boolean z11 = true;
        for (SmartGroupAction smartGroupAction2 : groups) {
            if (j.c(smartGroupAction2.getId(), id2)) {
                smartGroupAction2.setStateDesired(smartGroupAction.getStateDesired());
                smartGroupAction2.setService(smartGroupAction.getService());
                smartGroupAction2.setDelaySeconds(smartGroupAction.getDelaySeconds());
                z11 = false;
            }
        }
        if (z11) {
            groups.add(0, smartGroupAction);
        }
        actionSetting.setGroups(groups);
        List<SmartReferAction> smarts = actionSetting.getSmarts();
        if (smarts != null && smarts.isEmpty()) {
            actionSetting.setSmarts(null);
        }
        List<SmartThingAction> things = actionSetting.getThings();
        if (things != null && things.isEmpty()) {
            actionSetting.setThings(null);
        }
        smartInfoZ.setActionSetting(actionSetting);
        pd().N1(smartInfoZ);
    }

    private final void kd(SmartGroupAction smartGroupAction) {
        switch (getMBinding().f32890c.getCheckedRadioButtonId()) {
            case R.id.rb_turn_off /* 2131367381 */:
                smartGroupAction.setStateDesired(sd());
                break;
            case R.id.rb_turn_on /* 2131367382 */:
                smartGroupAction.setStateDesired(td());
                break;
        }
    }

    private final ActionSetupViewModel pd() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    private final Toolbar qd() {
        Object value = this.mToolbar.getValue();
        j.g(value, "<get-mToolbar>(...)");
        return (Toolbar) value;
    }

    private final TextView rd() {
        Object value = this.mToolbarTitle.getValue();
        j.g(value, "<get-mToolbarTitle>(...)");
        return (TextView) value;
    }

    private final Map<String, Object> sd() {
        return e.D(this.mCurrentGroup) ? i0.j(h.a("frost_protection_on", Boolean.TRUE)) : i0.j(h.a("on", Boolean.FALSE));
    }

    private final Map<String, Object> td() {
        return e.D(this.mCurrentGroup) ? i0.j(h.a("frost_protection_on", Boolean.FALSE)) : i0.j(h.a("on", Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ud(GroupControlFragment this$0, View view) {
        j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    private final void yd(GroupInfo groupInfo) {
        SmartAction actionSetting;
        List<SmartGroupAction> groups;
        Object next;
        Map<String, Object> stateDesired;
        SmartInfo smartInfoZ = pd().Z();
        if (smartInfoZ == null || (actionSetting = smartInfoZ.getActionSetting()) == null || (groups = actionSetting.getGroups()) == null) {
            return;
        }
        Iterator<T> it = groups.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (j.c(((SmartGroupAction) next).getId(), groupInfo.getId())) {
                    break;
                }
            }
        }
        SmartGroupAction smartGroupAction = (SmartGroupAction) next;
        if (smartGroupAction == null || (stateDesired = smartGroupAction.getStateDesired()) == null) {
            return;
        }
        Object obj = stateDesired.get("on");
        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
        int i11 = R.id.rb_turn_on;
        if (bool != null) {
            getMBinding().f32890c.check(bool.booleanValue() ? R.id.rb_turn_on : R.id.rb_turn_off);
        }
        Object obj2 = stateDesired.get("frost_protection_on");
        Boolean bool2 = obj2 instanceof Boolean ? (Boolean) obj2 : null;
        if (bool2 != null) {
            RadioGroup radioGroup = getMBinding().f32890c;
            if (bool2.booleanValue()) {
                i11 = R.id.rb_turn_off;
            }
            radioGroup.check(i11);
        }
    }

    public final void Cd(a callback) {
        j.h(callback, "callback");
        this.mGroupControlSaveCallback = callback;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57583w.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_group_control;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        SmartActionDetailActivity smartActionDetailActivity = this.mActivity;
        SmartActionDetailActivity smartActionDetailActivity2 = null;
        if (smartActionDetailActivity == null) {
            j.y("mActivity");
            smartActionDetailActivity = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(smartActionDetailActivity, qd());
        setHasOptionsMenu(true);
        GroupInfo groupInfoS0 = pd().s0();
        this.mCurrentGroup = groupInfoS0;
        if (groupInfoS0 == null) {
            Lc();
            return;
        }
        Toolbar toolbarQd = qd();
        toolbarQd.inflateMenu(R.menu.menu_done);
        toolbarQd.setOnMenuItemClickListener(this);
        toolbarQd.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.taskgroup.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GroupControlFragment.ud(this.f57584a, view);
            }
        });
        this.mDoneMenuBtn = toolbarQd.getMenu().findItem(R.id.action_done);
        TextView textViewRd = rd();
        SmartActionDetailActivity smartActionDetailActivity3 = this.mActivity;
        if (smartActionDetailActivity3 == null) {
            j.y("mActivity");
        } else {
            smartActionDetailActivity2 = smartActionDetailActivity3;
        }
        textViewRd.setText(t.d(smartActionDetailActivity2, groupInfoS0.getName()));
        yd(groupInfoS0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        j.h(context, "context");
        super.onAttach(context);
        if (context instanceof SmartActionDetailActivity) {
            this.mActivity = (SmartActionDetailActivity) context;
        } else {
            Lc();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        getParentFragmentManager().popBackStackImmediate();
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        boolean z11 = false;
        if (item != null && item.getItemId() == R.id.action_done) {
            z11 = true;
        }
        if (z11 && this.mGroupControlSaveCallback != null) {
            Ad();
            a aVar = this.mGroupControlSaveCallback;
            if (aVar != null) {
                aVar.a();
            }
        }
        return true;
    }
}
