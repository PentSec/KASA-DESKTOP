package com.tplink.iot.view.ipcamera.setting;

import android.view.View;
import androidx.lifecycle.ViewModelProvider;
import com.tplink.iot.databinding.ActivityConnectHubInfoBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.ConnectHubInfoViewModel;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConnectHubInfoActivity.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0012\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/view/ipcamera/setting/ConnectHubInfoActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityConnectHubInfoBinding;", "Landroid/view/View$OnClickListener;", "", "getLayoutId", "Lpf0/j;", "initData", "setupDataBinding", "initView", "Landroid/view/View;", "v", "onClick", "Lcom/tplink/iot/viewmodel/ipcamera/setting/ConnectHubInfoViewModel;", "a", "Lcom/tplink/iot/viewmodel/ipcamera/setting/ConnectHubInfoViewModel;", "mViewModel", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ConnectHubInfoActivity extends IoTMVVMBaseActivity<ActivityConnectHubInfoBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private ConnectHubInfoViewModel mViewModel;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f53312b = new LinkedHashMap();

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f53312b.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f53312b;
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
        return R.layout.activity_connect_hub_info;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        this.mViewModel = (ConnectHubInfoViewModel) new ViewModelProvider(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(ConnectHubInfoViewModel.class);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.hub);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        super.setupDataBinding();
        ActivityConnectHubInfoBinding mBinding = getMBinding();
        ConnectHubInfoViewModel connectHubInfoViewModel = this.mViewModel;
        if (connectHubInfoViewModel == null) {
            kotlin.jvm.internal.j.y("mViewModel");
            connectHubInfoViewModel = null;
        }
        mBinding.e(connectHubInfoViewModel);
        mBinding.d(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
