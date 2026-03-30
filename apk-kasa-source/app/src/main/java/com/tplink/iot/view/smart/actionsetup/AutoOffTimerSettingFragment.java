package com.tplink.iot.view.smart.actionsetup;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.tplink.iot.cloud.bean.smart.common.SmartAction;
import com.tplink.iot.cloud.bean.smart.common.SmartInfo;
import com.tplink.iot.cloud.bean.smart.common.SmartThingAction;
import com.tplink.iot.cloud.bean.thing.common.ThingInfo;
import com.tplink.iot.databinding.FragmentAutoOffTimerSettingBinding;
import com.tplink.iot.viewmodel.smart.ActionSetupViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libbaseui.base.widget.InnerTimeSelectView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoOffTimerSettingFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010\u0004\u001a\u00020\u0003H\u0002J\b\u0010\u0005\u001a\u00020\u0003H\u0002J\b\u0010\u0006\u001a\u00020\u0003H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/AutoOffTimerSettingFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentAutoOffTimerSettingBinding;", "Lpf0/j;", "rd", "sd", "jd", "", "getLayoutId", "initView", "", "onBackPressed", "Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "i", "Lpf0/f;", "kd", "()Lcom/tplink/iot/viewmodel/smart/ActionSetupViewModel;", "mActionSetupViewModel", "<init>", "()V", "o", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class AutoOffTimerSettingFragment extends IoTMVVMBaseFragment<FragmentAutoOffTimerSettingBinding> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f57008k = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mActionSetupViewModel = FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.m.b(ActionSetupViewModel.class), new yf0.a<ViewModelStore>() { // from class: com.tplink.iot.view.smart.actionsetup.AutoOffTimerSettingFragment$special$$inlined$activityViewModels$default$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelStore invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelStore viewModelStore = fragmentActivityRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.d(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }, new yf0.a<ViewModelProvider.Factory>() { // from class: com.tplink.iot.view.smart.actionsetup.AutoOffTimerSettingFragment$special$$inlined$activityViewModels$default$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final ViewModelProvider.Factory invoke() {
            FragmentActivity fragmentActivityRequireActivity = this.requireActivity();
            kotlin.jvm.internal.j.d(fragmentActivityRequireActivity, "requireActivity()");
            ViewModelProvider.Factory defaultViewModelProviderFactory = fragmentActivityRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.d(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    });

    private final void jd() {
        int minutesOfDay = getMBinding().f31209a.getMinutesOfDay();
        qb0.a.q("Smart", "AutoOffTimerSettingFragment time: " + minutesOfDay);
        if (minutesOfDay < 1) {
            getMBinding().f31209a.setMinutesOfDay(1);
        } else if (minutesOfDay > 180) {
            getMBinding().f31209a.setMinutesOfDay(180);
        }
    }

    private final ActionSetupViewModel kd() {
        return (ActionSetupViewModel) this.mActionSetupViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pd(AutoOffTimerSettingFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.sd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qd(AutoOffTimerSettingFragment this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.jd();
    }

    private final void rd() {
        SmartInfo smartInfoZ;
        SmartAction actionSetting;
        List<SmartThingAction> things;
        Object next;
        BaseALIoTDevice baseALIoTDevice = kd().getBaseALIoTDevice();
        if (baseALIoTDevice == null || (smartInfoZ = kd().Z()) == null || (actionSetting = smartInfoZ.getActionSetting()) == null || (things = actionSetting.getThings()) == null) {
            return;
        }
        Iterator<T> it = things.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.j.c(((SmartThingAction) next).getThingName(), baseALIoTDevice.getDeviceId())) {
                    break;
                }
            }
        }
        SmartThingAction smartThingAction = (SmartThingAction) next;
        if (smartThingAction != null) {
            getMBinding().f31209a.setMinutesOfDay(smartThingAction.getDelaySeconds() / 60);
        }
    }

    private final void sd() {
        BaseALIoTDevice baseALIoTDevice = kd().getBaseALIoTDevice();
        if (baseALIoTDevice == null) {
            Lc();
            return;
        }
        SmartInfo smartInfoZ = kd().Z();
        SmartThingAction smartThingAction = new SmartThingAction();
        smartThingAction.setThingName(baseALIoTDevice.getDeviceId());
        smartThingAction.setDelaySeconds(getMBinding().f31209a.getMinutesOfDay() * 60);
        ThingInfo thingInfoR = kd().R(baseALIoTDevice.getDeviceId());
        if (thingInfoR != null) {
            kotlin.jvm.internal.j.g(thingInfoR, "findThingInfoByName(device.deviceId)");
            smartThingAction.setNickname(thingInfoR.getNickname());
            smartThingAction.setAvatarUrl(thingInfoR.getAvatarUrl());
            smartThingAction.setSubThing(thingInfoR.isSubThing());
            smartThingAction.setCategory(thingInfoR.getCategory());
            smartThingAction.setDeviceType(thingInfoR.getDeviceType());
            smartThingAction.setModel(thingInfoR.getModel());
            smartThingAction.setHwVer(baseALIoTDevice.getDeviceHwVer());
        }
        smartThingAction.setStateDesired(kotlin.collections.h0.d(pf0.h.a("on", Boolean.FALSE)));
        SmartAction smartAction = new SmartAction();
        smartAction.setThings(kotlin.collections.r.n(smartThingAction));
        smartInfoZ.setActionSetting(smartAction);
        kd().N1(smartInfoZ);
        Lc();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57008k.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_auto_off_timer_setting;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        TextView textView = (TextView) getMBinding().getRoot().findViewById(R.id.toolbar_title);
        if (textView != null) {
            textView.setText(R.string.auto_off);
        }
        Toolbar toolbar = (Toolbar) getMBinding().getRoot().findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setNavigationIcon(R.mipmap.back);
            toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.smart.actionsetup.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AutoOffTimerSettingFragment.pd(this.f57395a, view);
                }
            });
            com.tplink.iot.view.quicksetup.base.j.P(getActivity(), toolbar);
        }
        InnerTimeSelectView innerTimeSelectView = getMBinding().f31209a;
        innerTimeSelectView.a(true);
        innerTimeSelectView.setHourRange(0, 3);
        innerTimeSelectView.setOnTimePickerChangeListener(new InnerTimeSelectView.a() { // from class: com.tplink.iot.view.smart.actionsetup.o
            @Override // com.tplink.libbaseui.base.widget.InnerTimeSelectView.a
            public final void R1() {
                AutoOffTimerSettingFragment.qd(this.f57398a);
            }
        });
        innerTimeSelectView.setMinutesOfDay(1);
        rd();
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        sd();
        return true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }
}
