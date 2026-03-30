package com.tplink.iot.view.smart.actionsetup;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.iot.widget.ItemSmartSettingLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConditionTerminalChooseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u001f\u0010 J&\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001a\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\""}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/ConditionTerminalChooseFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "Lpf0/j;", "onViewCreated", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTerminalChooseFragment$a;", "arriveOrLeaveClickCallback", "gd", "", "onBackPressed", "Lcom/tplink/iot/widget/ItemSmartSettingLayout;", "c", "Lcom/tplink/iot/widget/ItemSmartSettingLayout;", "triggerTerminalArrive", "d", "triggerTerminalLeave", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "e", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "f", "Lcom/tplink/iot/view/smart/actionsetup/ConditionTerminalChooseFragment$a;", "mArriveOrLeaveClickCallback", "<init>", "()V", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConditionTerminalChooseFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private ItemSmartSettingLayout triggerTerminalArrive;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ItemSmartSettingLayout triggerTerminalLeave;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private ActionSetupViewModel mActionSetupViewModel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a mArriveOrLeaveClickCallback;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<Integer, View> f57029g = new LinkedHashMap();

    /* JADX INFO: compiled from: ConditionTerminalChooseFragment.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/ConditionTerminalChooseFragment$a;", "", "", "isArrive", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface a {
        void a(boolean z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Yc(ConditionTerminalChooseFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zc(ConditionTerminalChooseFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mArriveOrLeaveClickCallback;
        if (aVar != null) {
            aVar.a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cd(ConditionTerminalChooseFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        a aVar = this$0.mArriveOrLeaveClickCallback;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    public void _$_clearFindViewByIdCache() {
        this.f57029g.clear();
    }

    public final void gd(a arriveOrLeaveClickCallback) {
        kotlin.jvm.internal.j.h(arriveOrLeaveClickCallback, "arriveOrLeaveClickCallback");
        this.mArriveOrLeaveClickCallback = arriveOrLeaveClickCallback;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return true;
        }
        fragmentManager.popBackStackImmediate();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fragment_condition_terminal_choose, container, false);
        FragmentActivity activity = getActivity();
        if (!(activity instanceof SmartActionDetailActivity)) {
            Lc();
            return null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(activity, viewInflate.findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.mActionSetupViewModel = (ActionSetupViewModel) new ViewModelProvider(activity).get(ActionSetupViewModel.class);
        return viewInflate;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        View viewFindViewById = view.findViewById(R.id.toolbar_title);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.toolbar_title)");
        ((TextView) viewFindViewById).setText(R.string.geofencing_smart_trigger_title);
        View viewFindViewById2 = view.findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById2, "view.findViewById(R.id.toolbar)");
        ((Toolbar) viewFindViewById2).setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConditionTerminalChooseFragment.Yc(this.f57373a, view2);
            }
        });
        View viewFindViewById3 = view.findViewById(R.id.rl_trigger_terminal_arrive);
        kotlin.jvm.internal.j.g(viewFindViewById3, "view.findViewById(R.id.rl_trigger_terminal_arrive)");
        ItemSmartSettingLayout itemSmartSettingLayout = (ItemSmartSettingLayout) viewFindViewById3;
        this.triggerTerminalArrive = itemSmartSettingLayout;
        ItemSmartSettingLayout itemSmartSettingLayout2 = null;
        if (itemSmartSettingLayout == null) {
            kotlin.jvm.internal.j.y("triggerTerminalArrive");
            itemSmartSettingLayout = null;
        }
        itemSmartSettingLayout.setItemIcon(R.drawable.ic_geofencing_location_arrive);
        ItemSmartSettingLayout itemSmartSettingLayout3 = this.triggerTerminalArrive;
        if (itemSmartSettingLayout3 == null) {
            kotlin.jvm.internal.j.y("triggerTerminalArrive");
            itemSmartSettingLayout3 = null;
        }
        itemSmartSettingLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.g0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConditionTerminalChooseFragment.Zc(this.f57376a, view2);
            }
        });
        View viewFindViewById4 = view.findViewById(R.id.rl_trigger_terminal_leave);
        kotlin.jvm.internal.j.g(viewFindViewById4, "view.findViewById(R.id.rl_trigger_terminal_leave)");
        ItemSmartSettingLayout itemSmartSettingLayout4 = (ItemSmartSettingLayout) viewFindViewById4;
        this.triggerTerminalLeave = itemSmartSettingLayout4;
        if (itemSmartSettingLayout4 == null) {
            kotlin.jvm.internal.j.y("triggerTerminalLeave");
            itemSmartSettingLayout4 = null;
        }
        itemSmartSettingLayout4.setItemIcon(R.drawable.ic_geofencing_location_leave);
        ItemSmartSettingLayout itemSmartSettingLayout5 = this.triggerTerminalLeave;
        if (itemSmartSettingLayout5 == null) {
            kotlin.jvm.internal.j.y("triggerTerminalLeave");
        } else {
            itemSmartSettingLayout2 = itemSmartSettingLayout5;
        }
        itemSmartSettingLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.h0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ConditionTerminalChooseFragment.cd(this.f57379a, view2);
            }
        });
    }
}
