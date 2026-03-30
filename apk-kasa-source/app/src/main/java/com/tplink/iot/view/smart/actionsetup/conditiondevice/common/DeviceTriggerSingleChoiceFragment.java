package com.tplink.iot.view.smart.actionsetup.conditiondevice.common;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.tplink.iot.adapter.smart.DeviceTriggerSingleChoiceAdapter;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTriggerState;
import com.tplink.iot.cloud.bean.thing.params.ThingEventParams;
import com.tplink.iot.databinding.FragmentDeviceTriggerSingleChoiceBinding;
import com.tplink.iot.model.smart.DeviceTriggerSingleChoiceBean;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment;
import com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerContainerFragment;
import com.tplink.iot.view.smart.utils.SmartThingTriggerUtils;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.enumerate.EnumRotateDirection;
import com.tplinkra.iot.events.EventConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DeviceTriggerSingleChoiceFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b \u0010!J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH&JH\u0010\u001b\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0004R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/common/DeviceTriggerSingleChoiceFragment;", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Lcom/tplink/iot/databinding/FragmentDeviceTriggerSingleChoiceBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "sd", "jd", "Lcom/tplink/iot/model/smart/a;", "triggerItem", "", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTriggerState;", "Dd", "Ed", "", "beanList", "", "triggerId", "text", "", "data", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "subTitle", "Ad", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "q", "Lcom/tplink/iot/adapter/smart/DeviceTriggerSingleChoiceAdapter;", "mAdapter", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class DeviceTriggerSingleChoiceFragment extends DeviceTriggerBaseFragment<FragmentDeviceTriggerSingleChoiceBinding> {

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private DeviceTriggerSingleChoiceAdapter mAdapter;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<Integer, View> f57227r = new LinkedHashMap();

    public static /* synthetic */ void Cd(DeviceTriggerSingleChoiceFragment deviceTriggerSingleChoiceFragment, List list, String str, String str2, Object obj, boolean z11, String str3, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addTriggerItemBean");
        }
        deviceTriggerSingleChoiceFragment.Ad(list, str, str2, (i11 & 8) != 0 ? null : obj, (i11 & 16) != 0 ? true : z11, (i11 & 32) != 0 ? null : str3);
    }

    protected final void Ad(List<DeviceTriggerSingleChoiceBean> beanList, String triggerId, String text, Object obj, boolean z11, String str) {
        j.h(beanList, "beanList");
        j.h(triggerId, "triggerId");
        j.h(text, "text");
        if (pd().v(triggerId)) {
            beanList.add(new DeviceTriggerSingleChoiceBean(triggerId, text, obj, z11, str));
        }
    }

    public List<SmartThingTriggerState> Dd(DeviceTriggerSingleChoiceBean triggerItem) {
        j.h(triggerItem, "triggerItem");
        return null;
    }

    public abstract List<DeviceTriggerSingleChoiceBean> Ed();

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57227r.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public int getLayoutId() {
        return R.layout.fragment_device_trigger_single_choice;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        RecyclerView recyclerView = ((FragmentDeviceTriggerSingleChoiceBinding) getMBinding()).f32649a;
        Context contextRequireContext = requireContext();
        j.g(contextRequireContext, "requireContext()");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = new DeviceTriggerSingleChoiceAdapter(contextRequireContext, Ed());
        this.mAdapter = deviceTriggerSingleChoiceAdapter;
        DeviceTriggerContainerFragment deviceTriggerContainerFragmentRd = rd();
        if (deviceTriggerContainerFragmentRd != null) {
            deviceTriggerContainerFragmentRd.fe(deviceTriggerSingleChoiceAdapter.getItemCount() > 0);
        }
        recyclerView.setAdapter(deviceTriggerSingleChoiceAdapter);
        RecyclerView.ItemAnimator itemAnimator = ((FragmentDeviceTriggerSingleChoiceBinding) getMBinding()).f32649a.getItemAnimator();
        SimpleItemAnimator simpleItemAnimator = itemAnimator instanceof SimpleItemAnimator ? (SimpleItemAnimator) itemAnimator : null;
        if (simpleItemAnimator == null) {
            return;
        }
        simpleItemAnimator.setSupportsChangeAnimations(false);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    public void jd(SmartThingTrigger thingTrigger) {
        DeviceTriggerSingleChoiceBean deviceTriggerSingleChoiceBeanT;
        j.h(thingTrigger, "thingTrigger");
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.mAdapter;
        if (deviceTriggerSingleChoiceAdapter == null || (deviceTriggerSingleChoiceBeanT = deviceTriggerSingleChoiceAdapter.t()) == null) {
            return;
        }
        ThingEventParams thingEventParams = new ThingEventParams();
        thingEventParams.setName(deviceTriggerSingleChoiceBeanT.getTriggerId());
        thingEventParams.setParamList(Dd(deviceTriggerSingleChoiceBeanT));
        thingTrigger.setEvent(thingEventParams);
        thingTrigger.setStateReported(null);
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment, com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment
    protected void sd(SmartThingTrigger smartThingTrigger) {
        if (smartThingTrigger == null || smartThingTrigger.getEvent() == null) {
            return;
        }
        EnumRotateDirection enumRotateDirectionF = j.c(smartThingTrigger.getEvent().getName(), "rotation") ? SmartThingTriggerUtils.f(smartThingTrigger) : null;
        DeviceTriggerSingleChoiceAdapter deviceTriggerSingleChoiceAdapter = this.mAdapter;
        if (deviceTriggerSingleChoiceAdapter != null) {
            String name = smartThingTrigger.getEvent().getName();
            j.g(name, "thingTrigger.event.name");
            deviceTriggerSingleChoiceAdapter.A(name, enumRotateDirectionF);
        }
    }
}
