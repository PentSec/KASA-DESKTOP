package com.tplink.iot.view.smart.actionsetup.conditionterminal;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.Place;
import com.tplink.iot.cloud.bean.smart.common.PlaceCondition;
import com.tplink.iot.cloud.bean.smart.common.PlaceInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartTerminalTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartTrigger;
import com.tplink.iot.databinding.FragmentTerminalTriggerContainerBinding;
import com.tplink.iot.kasame.geofencing.dialog.GeofencingEnableIntroduceActivity;
import com.tplink.iot.kasame.geofencing.dialog.GeofencingLearnMoreDialog;
import com.tplink.iot.view.smart.actionsetup.SmartActionDetailActivity;
import com.tplink.iot.view.smart.actionsetup.conditionterminal.ChooseLocationActivity;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.BaseFragment;
import com.tplinkra.iot.events.EventConstants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TerminalTriggerContainerFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 >2\u00020\u00012\u00020\u00022\u00020\u0003:\u0002?@B\u0007¢\u0006\u0004\b<\u0010=J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u001a\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0006\u0010\u0014\u001a\u00020\u0006J\u000e\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\nJ\u000e\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017J\b\u0010\u001a\u001a\u00020\nH\u0016J\u0012\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016J\"\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010'\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010&\u001a\u00020\nH\u0016R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006A"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/TerminalTriggerContainerFragment;", "Lcom/tplink/libbaseui/base/core/BaseFragment;", "Landroidx/appcompat/widget/Toolbar$OnMenuItemClickListener;", "Landroid/widget/CompoundButton$OnCheckedChangeListener;", "Landroid/view/View;", "view", "Lpf0/j;", "kd", "Ad", "td", "", "sd", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "onViewCreated", "X", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "ud", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/TerminalTriggerContainerFragment$b;", "onClickCallBack", "yd", "onBackPressed", "Landroid/view/MenuItem;", "item", "onMenuItemClick", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/widget/CompoundButton;", "buttonView", "isChecked", "onCheckedChanged", "Lcom/tplink/iot/databinding/FragmentTerminalTriggerContainerBinding;", "c", "Lcom/tplink/iot/databinding/FragmentTerminalTriggerContainerBinding;", "mBinding", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "d", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "e", "Landroid/view/MenuItem;", "mDoneMenuBtn", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "f", "Lcom/tplink/iot/cloud/bean/smart/common/Place;", "place", "g", "Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/TerminalTriggerContainerFragment$b;", "i", "Z", "backFromIntroduce", "<init>", "()V", "o", "a", "b", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TerminalTriggerContainerFragment extends BaseFragment implements Toolbar.OnMenuItemClickListener, CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private FragmentTerminalTriggerContainerBinding mBinding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ActionSetupViewModel mActionSetupViewModel;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private MenuItem mDoneMenuBtn;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Place place;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private b onClickCallBack;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean backFromIntroduce;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f57315k = new LinkedHashMap();

    /* JADX INFO: compiled from: TerminalTriggerContainerFragment.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditionterminal/TerminalTriggerContainerFragment$b;", "", "Lpf0/j;", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a();
    }

    private final void Ad() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        MutableLiveData<Boolean> mutableLiveDataR0 = actionSetupViewModel.r0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.TerminalTriggerContainerFragment$subscribeViewModel$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean enabled) {
                FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding = this.this$0.mBinding;
                FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding2 = null;
                ActionSetupViewModel actionSetupViewModel2 = null;
                if (fragmentTerminalTriggerContainerBinding == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    fragmentTerminalTriggerContainerBinding = null;
                }
                TextView textView = fragmentTerminalTriggerContainerBinding.f35805p;
                kotlin.jvm.internal.j.g(textView, "mBinding.tvGeofencingDisabled");
                boolean z11 = true;
                textView.setVisibility(enabled.booleanValue() ^ true ? 0 : 8);
                kotlin.jvm.internal.j.g(enabled, "enabled");
                if (!enabled.booleanValue()) {
                    FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding3 = this.this$0.mBinding;
                    if (fragmentTerminalTriggerContainerBinding3 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        fragmentTerminalTriggerContainerBinding3 = null;
                    }
                    fragmentTerminalTriggerContainerBinding3.f35801g.setAlpha(0.8f);
                    FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding4 = this.this$0.mBinding;
                    if (fragmentTerminalTriggerContainerBinding4 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                        fragmentTerminalTriggerContainerBinding4 = null;
                    }
                    fragmentTerminalTriggerContainerBinding4.f35802i.setText(this.this$0.getString(R.string.geofencing_disabled_this_device_switch_description));
                    FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding5 = this.this$0.mBinding;
                    if (fragmentTerminalTriggerContainerBinding5 == null) {
                        kotlin.jvm.internal.j.y("mBinding");
                    } else {
                        fragmentTerminalTriggerContainerBinding2 = fragmentTerminalTriggerContainerBinding5;
                    }
                    fragmentTerminalTriggerContainerBinding2.f35801g.setChecked(false);
                    return;
                }
                FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding6 = this.this$0.mBinding;
                if (fragmentTerminalTriggerContainerBinding6 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    fragmentTerminalTriggerContainerBinding6 = null;
                }
                fragmentTerminalTriggerContainerBinding6.f35801g.setAlpha(1.0f);
                FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding7 = this.this$0.mBinding;
                if (fragmentTerminalTriggerContainerBinding7 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    fragmentTerminalTriggerContainerBinding7 = null;
                }
                fragmentTerminalTriggerContainerBinding7.f35802i.setText(this.this$0.getString(R.string.geofencing_this_device_switch_description));
                FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding8 = this.this$0.mBinding;
                if (fragmentTerminalTriggerContainerBinding8 == null) {
                    kotlin.jvm.internal.j.y("mBinding");
                    fragmentTerminalTriggerContainerBinding8 = null;
                }
                SwitchCompat switchCompat = fragmentTerminalTriggerContainerBinding8.f35801g;
                if (!this.this$0.backFromIntroduce) {
                    ActionSetupViewModel actionSetupViewModel3 = this.this$0.mActionSetupViewModel;
                    if (actionSetupViewModel3 == null) {
                        kotlin.jvm.internal.j.y("mActionSetupViewModel");
                    } else {
                        actionSetupViewModel2 = actionSetupViewModel3;
                    }
                    if (actionSetupViewModel2.E0() != -1 && !this.this$0.sd()) {
                        z11 = false;
                    }
                }
                switchCompat.setChecked(z11);
            }
        };
        mutableLiveDataR0.observe(viewLifecycleOwner, new Observer() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.s
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                TerminalTriggerContainerFragment.Cd(lVar, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void kd(View view) {
        View viewFindViewById = view.findViewById(R.id.toolbar);
        kotlin.jvm.internal.j.g(viewFindViewById, "view.findViewById(R.id.toolbar)");
        Toolbar toolbar = (Toolbar) viewFindViewById;
        toolbar.inflateMenu(R.menu.menu_done);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TerminalTriggerContainerFragment.pd(this.f57364a, view2);
            }
        });
        this.mDoneMenuBtn = toolbar.getMenu().findItem(R.id.action_done);
        toolbar.setOnMenuItemClickListener(this);
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding = null;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        if (actionSetupViewModel.O0()) {
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding2 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding2 = null;
            }
            fragmentTerminalTriggerContainerBinding2.f35806q.setText(getString(R.string.geofencing_smart_trigger_arrive_title));
        } else {
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding3 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding3 = null;
            }
            fragmentTerminalTriggerContainerBinding3.f35806q.setText(getString(R.string.geofencing_smart_trigger_leave_title));
        }
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding4 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding4 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            fragmentTerminalTriggerContainerBinding4 = null;
        }
        fragmentTerminalTriggerContainerBinding4.f35801g.setOnCheckedChangeListener(this);
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding5 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding5 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            fragmentTerminalTriggerContainerBinding5 = null;
        }
        fragmentTerminalTriggerContainerBinding5.f35798d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TerminalTriggerContainerFragment.qd(this.f57365a, view2);
            }
        });
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding6 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            fragmentTerminalTriggerContainerBinding = fragmentTerminalTriggerContainerBinding6;
        }
        fragmentTerminalTriggerContainerBinding.f35804o.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.conditionterminal.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TerminalTriggerContainerFragment.rd(this.f57366a, view2);
            }
        });
        X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(TerminalTriggerContainerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(TerminalTriggerContainerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        ChooseLocationActivity.Companion aVar = ChooseLocationActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = this$0.requireActivity();
        kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
        aVar.a(fragmentActivityRequireActivity, this$0.place, 16);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rd(TerminalTriggerContainerFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        GeofencingLearnMoreDialog.Companion aVar = GeofencingLearnMoreDialog.INSTANCE;
        FragmentManager childFragmentManager = this$0.getChildFragmentManager();
        kotlin.jvm.internal.j.g(childFragmentManager, "childFragmentManager");
        aVar.a(childFragmentManager);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean sd() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        ActionSetupViewModel actionSetupViewModel2 = null;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        if (actionSetupViewModel.E0() == -1) {
            return true;
        }
        ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
        if (actionSetupViewModel3 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel3 = null;
        }
        SmartInfo smartInfoZ = actionSetupViewModel3.Z();
        kotlin.jvm.internal.j.g(smartInfoZ, "mActionSetupViewModel.cachedSmartInfo");
        List<SmartTerminalTrigger> terminals = smartInfoZ.getTriggerSetting().getTerminals();
        ActionSetupViewModel actionSetupViewModel4 = this.mActionSetupViewModel;
        if (actionSetupViewModel4 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
        } else {
            actionSetupViewModel2 = actionSetupViewModel4;
        }
        List<String> terminalIds = terminals.get(actionSetupViewModel2.E0()).getPlaceCondition().getTerminalIds();
        if (terminalIds == null) {
            terminalIds = kotlin.collections.r.i();
        }
        return terminalIds.contains(com.tplink.libbaseui.base.core.h.f64140b);
    }

    private final void td() {
        boolean z11;
        Place place = this.place;
        if (place == null) {
            return;
        }
        SmartTerminalTrigger smartTerminalTrigger = new SmartTerminalTrigger();
        smartTerminalTrigger.setAlias(com.tplink.libbaseui.base.core.h.f64146h);
        smartTerminalTrigger.setTerminalId(com.tplink.libbaseui.base.core.h.f64140b);
        smartTerminalTrigger.setPlaceCondition(new PlaceCondition());
        smartTerminalTrigger.getPlaceCondition().setPlaceId(place.getPlaceId());
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        ActionSetupViewModel actionSetupViewModel2 = null;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        if (actionSetupViewModel.O0()) {
            smartTerminalTrigger.getPlaceCondition().setEventType("ENTER");
        } else {
            smartTerminalTrigger.getPlaceCondition().setEventType("EXIT");
        }
        smartTerminalTrigger.getPlaceCondition().setPlaceInfo(new PlaceInfo());
        smartTerminalTrigger.getPlaceCondition().getPlaceInfo().setName(place.getName());
        smartTerminalTrigger.getPlaceCondition().getPlaceInfo().setLatitude(place.getLatitude());
        smartTerminalTrigger.getPlaceCondition().getPlaceInfo().setLongitude(place.getLongitude());
        smartTerminalTrigger.getPlaceCondition().getPlaceInfo().setRadix(place.getRadix());
        smartTerminalTrigger.getPlaceCondition().getPlaceInfo().setVersion(place.getVersion());
        smartTerminalTrigger.getPlaceCondition().setTerminalIds(new ArrayList());
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            fragmentTerminalTriggerContainerBinding = null;
        }
        if (fragmentTerminalTriggerContainerBinding.f35801g.isChecked()) {
            smartTerminalTrigger.getPlaceCondition().getTerminalIds().add(com.tplink.libbaseui.base.core.h.f64140b);
        }
        ActionSetupViewModel actionSetupViewModel3 = this.mActionSetupViewModel;
        if (actionSetupViewModel3 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel3 = null;
        }
        SmartInfo smartInfoZ = actionSetupViewModel3.Z();
        kotlin.jvm.internal.j.g(smartInfoZ, "mActionSetupViewModel.cachedSmartInfo");
        SmartTrigger triggerSetting = smartInfoZ.getTriggerSetting();
        if (triggerSetting == null) {
            triggerSetting = new SmartTrigger();
        } else {
            kotlin.jvm.internal.j.g(triggerSetting, "smartInfo.triggerSetting ?: SmartTrigger()");
        }
        List<SmartTerminalTrigger> terminals = triggerSetting.getTerminals();
        if (terminals == null) {
            terminals = new ArrayList<>();
        }
        ActionSetupViewModel actionSetupViewModel4 = this.mActionSetupViewModel;
        if (actionSetupViewModel4 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel4 = null;
        }
        if (actionSetupViewModel4.E0() != -1) {
            ActionSetupViewModel actionSetupViewModel5 = this.mActionSetupViewModel;
            if (actionSetupViewModel5 == null) {
                kotlin.jvm.internal.j.y("mActionSetupViewModel");
                actionSetupViewModel5 = null;
            }
            SmartTerminalTrigger smartTerminalTrigger2 = terminals.get(actionSetupViewModel5.E0());
            smartTerminalTrigger2.getPlaceCondition().setPlaceId(smartTerminalTrigger.getPlaceCondition().getPlaceId());
            smartTerminalTrigger2.getPlaceCondition().setPlaceInfo(smartTerminalTrigger.getPlaceCondition().getPlaceInfo());
            List<String> terminalIds = smartTerminalTrigger2.getPlaceCondition().getTerminalIds();
            if (terminalIds == null) {
                terminalIds = new ArrayList<>();
            }
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding2 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding2 = null;
            }
            if (fragmentTerminalTriggerContainerBinding2.f35801g.isChecked()) {
                if (!terminalIds.contains(com.tplink.libbaseui.base.core.h.f64140b)) {
                    terminalIds.add(com.tplink.libbaseui.base.core.h.f64140b);
                }
            } else if (terminalIds.contains(com.tplink.libbaseui.base.core.h.f64140b)) {
                terminalIds.remove(com.tplink.libbaseui.base.core.h.f64140b);
            }
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            terminals.add(0, smartTerminalTrigger);
        }
        triggerSetting.setTerminals(terminals);
        triggerSetting.setManual(false);
        smartInfoZ.setTriggerSetting(triggerSetting);
        ActionSetupViewModel actionSetupViewModel6 = this.mActionSetupViewModel;
        if (actionSetupViewModel6 == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
        } else {
            actionSetupViewModel2 = actionSetupViewModel6;
        }
        actionSetupViewModel2.N1(smartInfoZ);
        pf0.j jVar = pf0.j.f86523a;
    }

    public final void X() {
        ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding = null;
        if (actionSetupViewModel == null) {
            kotlin.jvm.internal.j.y("mActionSetupViewModel");
            actionSetupViewModel = null;
        }
        Place placeX0 = actionSetupViewModel.x0();
        this.place = placeX0;
        if (placeX0 != null) {
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding2 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding2 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding2 = null;
            }
            fragmentTerminalTriggerContainerBinding2.f35795a.setVisibility(0);
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding3 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding3 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding3 = null;
            }
            fragmentTerminalTriggerContainerBinding3.f35800f.setVisibility(0);
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding4 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding4 = null;
            }
            fragmentTerminalTriggerContainerBinding4.f35796b.setVisibility(8);
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding5 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding5 = null;
            }
            TextView textView = fragmentTerminalTriggerContainerBinding5.f35800f;
            Place place = this.place;
            textView.setText(place != null ? place.getName() : null);
        } else {
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding6 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding6 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding6 = null;
            }
            fragmentTerminalTriggerContainerBinding6.f35796b.setVisibility(0);
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding7 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding7 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding7 = null;
            }
            fragmentTerminalTriggerContainerBinding7.f35800f.setVisibility(8);
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding8 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding8 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding8 = null;
            }
            fragmentTerminalTriggerContainerBinding8.f35795a.setVisibility(8);
        }
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding9 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding9 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            fragmentTerminalTriggerContainerBinding = fragmentTerminalTriggerContainerBinding9;
        }
        ImageView imageView = fragmentTerminalTriggerContainerBinding.f35797c;
        kotlin.jvm.internal.j.g(imageView, "mBinding.endArrow");
        imageView.setVisibility(this.place != null ? 0 : 8);
        ud(this.place != null);
    }

    public void _$_clearFindViewByIdCache() {
        this.f57315k.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 16 && i12 == -1 && intent != null) {
            Serializable serializableExtra = intent.getSerializableExtra("EXTRA_KEY_USER_PLACE");
            kotlin.jvm.internal.j.f(serializableExtra, "null cannot be cast to non-null type com.tplink.iot.cloud.bean.smart.common.Place");
            Place place = (Place) serializableExtra;
            ActionSetupViewModel actionSetupViewModel = this.mActionSetupViewModel;
            if (actionSetupViewModel == null) {
                kotlin.jvm.internal.j.y("mActionSetupViewModel");
                actionSetupViewModel = null;
            }
            actionSetupViewModel.E1(place);
            this.place = place;
            X();
        }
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

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding = this.mBinding;
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding2 = null;
        if (fragmentTerminalTriggerContainerBinding == null) {
            kotlin.jvm.internal.j.y("mBinding");
            fragmentTerminalTriggerContainerBinding = null;
        }
        fragmentTerminalTriggerContainerBinding.f35801g.setOnCheckedChangeListener(null);
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding3 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            fragmentTerminalTriggerContainerBinding3 = null;
        }
        TextView textView = fragmentTerminalTriggerContainerBinding3.f35805p;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvGeofencingDisabled");
        if ((textView.getVisibility() == 0) && z11) {
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding4 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding4 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding4 = null;
            }
            fragmentTerminalTriggerContainerBinding4.f35801g.setChecked(false);
            this.backFromIntroduce = true;
            GeofencingEnableIntroduceActivity.Companion aVar = GeofencingEnableIntroduceActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            kotlin.jvm.internal.j.g(fragmentActivityRequireActivity, "requireActivity()");
            aVar.a(fragmentActivityRequireActivity);
        } else {
            FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding5 = this.mBinding;
            if (fragmentTerminalTriggerContainerBinding5 == null) {
                kotlin.jvm.internal.j.y("mBinding");
                fragmentTerminalTriggerContainerBinding5 = null;
            }
            fragmentTerminalTriggerContainerBinding5.f35801g.setChecked(z11);
        }
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding6 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding6 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            fragmentTerminalTriggerContainerBinding2 = fragmentTerminalTriggerContainerBinding6;
        }
        fragmentTerminalTriggerContainerBinding2.f35801g.setOnCheckedChangeListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.h(inflater, "inflater");
        ViewDataBinding viewDataBindingInflate = DataBindingUtil.inflate(inflater, R.layout.fragment_terminal_trigger_container, container, false);
        kotlin.jvm.internal.j.g(viewDataBindingInflate, "inflate(inflater, R.layo…tainer, container, false)");
        this.mBinding = (FragmentTerminalTriggerContainerBinding) viewDataBindingInflate;
        FragmentActivity activity = getActivity();
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding = null;
        if (!(activity instanceof SmartActionDetailActivity)) {
            Lc();
            return null;
        }
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding2 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding2 == null) {
            kotlin.jvm.internal.j.y("mBinding");
            fragmentTerminalTriggerContainerBinding2 = null;
        }
        com.tplink.iot.view.quicksetup.base.j.P(activity, fragmentTerminalTriggerContainerBinding2.getRoot().findViewById(R.id.toolbar));
        setHasOptionsMenu(true);
        this.mActionSetupViewModel = (ActionSetupViewModel) new ViewModelProvider(activity).get(ActionSetupViewModel.class);
        FragmentTerminalTriggerContainerBinding fragmentTerminalTriggerContainerBinding3 = this.mBinding;
        if (fragmentTerminalTriggerContainerBinding3 == null) {
            kotlin.jvm.internal.j.y("mBinding");
        } else {
            fragmentTerminalTriggerContainerBinding = fragmentTerminalTriggerContainerBinding3;
        }
        return fragmentTerminalTriggerContainerBinding.getRoot();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        Integer numValueOf = item != null ? Integer.valueOf(item.getItemId()) : null;
        if (numValueOf == null || numValueOf.intValue() != R.id.action_done) {
            return false;
        }
        td();
        b bVar = this.onClickCallBack;
        if (bVar == null) {
            return false;
        }
        bVar.a();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.j.h(view, "view");
        super.onViewCreated(view, bundle);
        kd(view);
        Ad();
    }

    public final void ud(boolean z11) {
        MenuItem menuItem = this.mDoneMenuBtn;
        if (menuItem == null) {
            return;
        }
        menuItem.setEnabled(z11);
    }

    public final void yd(b onClickCallBack) {
        kotlin.jvm.internal.j.h(onClickCallBack, "onClickCallBack");
        this.onClickCallBack = onClickCallBack;
    }
}
