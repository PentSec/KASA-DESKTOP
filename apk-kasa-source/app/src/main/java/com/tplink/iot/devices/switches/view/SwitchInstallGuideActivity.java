package com.tplink.iot.devices.switches.view;

import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityFragmentContainerBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.switches.viewmodel.SwitchInstallGuideViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: SwitchInstallGuideActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/switches/view/SwitchInstallGuideActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityFragmentContainerBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/devices/switches/viewmodel/SwitchInstallGuideViewModel;", "a", "Lpf0/f;", "fh", "()Lcom/tplink/iot/devices/switches/viewmodel/SwitchInstallGuideViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SwitchInstallGuideActivity extends IoTMVVMBaseActivity<ActivityFragmentContainerBinding> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41161b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<SwitchInstallGuideViewModel>() { // from class: com.tplink.iot.devices.switches.view.SwitchInstallGuideActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final SwitchInstallGuideViewModel invoke() {
            SwitchInstallGuideActivity switchInstallGuideActivity = this.this$0;
            return (SwitchInstallGuideViewModel) ((AndroidViewModel) new ViewModelProvider(switchInstallGuideActivity, new IoTViewModelFactory(switchInstallGuideActivity, switchInstallGuideActivity.getMDeviceIdMD5())).get(SwitchInstallGuideViewModel.class));
        }
    });

    private final SwitchInstallGuideViewModel fh() {
        return (SwitchInstallGuideViewModel) this.mViewModel.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41161b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41161b;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_fragment_container;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        getSupportFragmentManager().beginTransaction().add(R.id.fragment_container, SwitchInstallGuideFragment.INSTANCE.a(fh().getCom.tplinkra.db.android.model.Device.DEVICE_MODEL java.lang.String()), "SwitchInstallGuideFragment").commit();
    }
}
