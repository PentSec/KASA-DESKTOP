package com.tplink.iot.view.smart.actionsetup.conditiondevice;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.cloud.bean.smart.common.SmartThingTrigger;
import com.tplink.iot.viewmodel.iotplug.factory.TPBaseDeviceViewModelFactory;
import com.tplink.iot.viewmodel.smart.conditiondevice.DeviceTriggerBaseViewModel;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.jvm.internal.j;
import pf0.f;

/* JADX INFO: compiled from: DeviceTriggerBaseFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b1\u00102J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004J\u0014\u0010\n\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bJ\u0018\u0010\u000f\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rJ\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014J\u0016\u0010\u0011\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0014J\u0010\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0015H\u0016J\b\u0010\u0019\u001a\u00020\u0018H\u0016R\u001b\u0010\u001f\u001a\u00020\u001a8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010&\u001a\u0004\u0018\u00010\u00048\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R \u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040'8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0016\u00100\u001a\u0004\u0018\u00010-8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00063"}, d2 = {"Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerBaseFragment;", "Landroidx/databinding/ViewDataBinding;", "VDB", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "thingTrigger", "Lpf0/j;", "ud", "", "thingTriggers", "yd", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "sd", "td", "jd", "", "kd", "Lkotlin/Function0;", "thingTriggerInitializer", "gd", "", "onBackPressed", "Lcom/tplink/iot/viewmodel/smart/conditiondevice/DeviceTriggerBaseViewModel;", "i", "Lpf0/f;", "pd", "()Lcom/tplink/iot/viewmodel/smart/conditiondevice/DeviceTriggerBaseViewModel;", "mBaseViewModel", "k", "Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "qd", "()Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;", "setMCachedThingTrigger", "(Lcom/tplink/iot/cloud/bean/smart/common/SmartThingTrigger;)V", "mCachedThingTrigger", "", "o", "Ljava/util/List;", "getMCachedThingTriggerList", "()Ljava/util/List;", "mCachedThingTriggerList", "Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment;", "rd", "()Lcom/tplink/iot/view/smart/actionsetup/conditiondevice/DeviceTriggerContainerFragment;", "mContainerFragment", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class DeviceTriggerBaseFragment<VDB extends ViewDataBinding> extends IoTMVVMBaseFragment<VDB> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SmartThingTrigger mCachedThingTrigger;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Map<Integer, View> f57191p = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final f mBaseViewModel = b.b(new yf0.a<DeviceTriggerBaseViewModel>(this) { // from class: com.tplink.iot.view.smart.actionsetup.conditiondevice.DeviceTriggerBaseFragment$mBaseViewModel$2
        final /* synthetic */ DeviceTriggerBaseFragment<VDB> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(0);
            this.this$0 = this;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final DeviceTriggerBaseViewModel invoke() {
            DeviceTriggerBaseFragment<VDB> deviceTriggerBaseFragment = this.this$0;
            return (DeviceTriggerBaseViewModel) ((AndroidViewModel) new ViewModelProvider(deviceTriggerBaseFragment, new TPBaseDeviceViewModelFactory(deviceTriggerBaseFragment, deviceTriggerBaseFragment.getMDeviceIdMD5())).get(DeviceTriggerBaseViewModel.class));
        }
    });

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final List<SmartThingTrigger> mCachedThingTriggerList = new ArrayList();

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.f57191p.clear();
    }

    public List<SmartThingTrigger> gd(yf0.a<? extends SmartThingTrigger> thingTriggerInitializer) {
        j.h(thingTriggerInitializer, "thingTriggerInitializer");
        return null;
    }

    public void jd(SmartThingTrigger thingTrigger) {
        j.h(thingTrigger, "thingTrigger");
    }

    public String kd() {
        return null;
    }

    @Override // com.tplink.libbaseui.base.core.BaseFragment, com.tplink.libbaseui.base.core.o
    public boolean onBackPressed() {
        return false;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        sd(this.mCachedThingTrigger);
        td(this.mCachedThingTriggerList);
    }

    protected DeviceTriggerBaseViewModel pd() {
        return (DeviceTriggerBaseViewModel) this.mBaseViewModel.getValue();
    }

    /* JADX INFO: renamed from: qd, reason: from getter */
    protected final SmartThingTrigger getMCachedThingTrigger() {
        return this.mCachedThingTrigger;
    }

    protected final DeviceTriggerContainerFragment rd() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof DeviceTriggerContainerFragment) {
            return (DeviceTriggerContainerFragment) parentFragment;
        }
        return null;
    }

    protected void td(List<? extends SmartThingTrigger> thingTriggers) {
        j.h(thingTriggers, "thingTriggers");
    }

    public final void ud(SmartThingTrigger smartThingTrigger) {
        this.mCachedThingTrigger = smartThingTrigger;
    }

    public final void yd(List<? extends SmartThingTrigger> thingTriggers) {
        j.h(thingTriggers, "thingTriggers");
        this.mCachedThingTriggerList.clear();
        this.mCachedThingTriggerList.addAll(thingTriggers);
    }

    protected void sd(SmartThingTrigger smartThingTrigger) {
    }
}
