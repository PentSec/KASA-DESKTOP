package com.tplink.iot.devices.trv.view;

import android.view.View;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityTrvSetWindowOpenBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: TRVSetWindowOpenActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u000f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\r\u0010\u000eJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016R\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/trv/view/TRVSetWindowOpenActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityTrvSetWindowOpenBinding;", "", "getLayoutId", "Lpf0/j;", "initView", "Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "a", "Lpf0/f;", "getMViewModel", "()Lcom/tplink/iot/devices/trv/viewmodel/TRVSettingsViewModel;", "mViewModel", "<init>", "()V", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TRVSetWindowOpenActivity extends IoTMVVMBaseActivity<ActivityTrvSetWindowOpenBinding> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<Integer> f41662d = CollectionsKt___CollectionsKt.o0(new eg0.d(5, 60));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f41664b = new LinkedHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<TRVSettingsViewModel>() { // from class: com.tplink.iot.devices.trv.view.TRVSetWindowOpenActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final TRVSettingsViewModel invoke() {
            TRVSetWindowOpenActivity tRVSetWindowOpenActivity = this.this$0;
            return (TRVSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(tRVSetWindowOpenActivity, new IoTViewModelFactory(tRVSetWindowOpenActivity, tRVSetWindowOpenActivity.getMDeviceIdMD5())).get(TRVSettingsViewModel.class));
        }
    });

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f41664b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f41664b;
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
        return R.layout.activity_trv_set_window_open;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.trv_window_open_title);
        getMBinding().f30394e.setText(getString(R.string.trv_auto_shutoff_duration_hint, 5, 60));
    }
}
