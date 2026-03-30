package com.tplink.iot.view.iothub;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tplink.iot.databinding.ActivityCameraHubSubDeviceManageBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.view.wss.WssAmazonInstrWebActivity;
import com.tplink.iot.viewmodel.ipcamera.factory.CameraViewModelFactory;
import com.tplink.iot.viewmodel.ipcamera.setting.StoreManageViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libtapocameraapi.repo.SdCardRepository;
import com.tplink.libtapocameranetwork.model.MultiChildCameraSDCardInfos;
import com.tplink.libtapocameranetwork.model.SingleChildCameraSDCardInfo;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class CameraHubSubDevicePlaybacksGuideActivity extends IoTMVVMBaseActivity<ActivityCameraHubSubDeviceManageBinding> implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StoreManageViewModel f51039a;

    class a implements Observer<MultiChildCameraSDCardInfos> {
        a() {
        }

        @Override // androidx.lifecycle.Observer
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos) {
            if (multiChildCameraSDCardInfos != null) {
                CameraHubSubDevicePlaybacksGuideActivity.this.mh(multiChildCameraSDCardInfos);
            }
        }
    }

    private void gh(List<SingleChildCameraSDCardInfo> list, @Nullable Float f11) {
        ArrayList arrayList = new ArrayList();
        for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo : list) {
            this.f51039a.e0(ac0.a.h(singleChildCameraSDCardInfo.getDeviceId()));
            arrayList.add(singleChildCameraSDCardInfo.getDeviceId());
        }
        SubCameraStoreAdapter subCameraStoreAdapter = new SubCameraStoreAdapter(arrayList, this.f51039a, this, f11);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 1, false);
        linearLayoutManager.setOrientation(1);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26088e.setLayoutManager(linearLayoutManager);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26088e.setAdapter(subCameraStoreAdapter);
    }

    private void hh() {
        this.f51039a.V().observe(this, new a());
    }

    private void ih() {
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.f37008c.setText(getString(vv.c.m(this.f51039a.X())));
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.f37006a.setImageResource(vv.c.w(this.f51039a.X()));
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.f37009d.setContent(String.format(getString(R.string.camera_onboarding_sd_hint1), Integer.valueOf(vv.c.v(this.f51039a.X()))));
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.f37011f.setVisibility(0);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.f37011f.setPaintFlags(8);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.f37011f.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.view.iothub.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f51091a.jh(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jh(View view) {
        kh();
    }

    private void kh() {
        WssAmazonInstrWebActivity.jh(this, "https://www.tp-link.com/en/support/faq/2592/");
    }

    private MultiChildCameraSDCardInfos lh(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos) {
        MultiChildCameraSDCardInfos multiChildCameraSDCardInfos2 = new MultiChildCameraSDCardInfos(new ArrayList());
        for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo : multiChildCameraSDCardInfos.getDeviceList()) {
            if (TPIoTClientManager.W0(ac0.a.h(singleChildCameraSDCardInfo.getDeviceId())) != null) {
                multiChildCameraSDCardInfos2.getDeviceList().add(new SingleChildCameraSDCardInfo(singleChildCameraSDCardInfo.getDeviceId(), singleChildCameraSDCardInfo.getUsedSpace()));
            }
        }
        return multiChildCameraSDCardInfos2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mh(MultiChildCameraSDCardInfos multiChildCameraSDCardInfos) {
        boolean z11;
        MultiChildCameraSDCardInfos multiChildCameraSDCardInfosLh = lh(multiChildCameraSDCardInfos);
        if (multiChildCameraSDCardInfosLh.getDeviceList().size() <= 0) {
            ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26089f.setVisibility(0);
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (this.f51039a.f60309y.get()) {
            return;
        }
        StoreManageViewModel storeManageViewModel = this.f51039a;
        if (storeManageViewModel.f60308x1) {
            Float f11 = storeManageViewModel.V1;
            Float fValueOf = Float.valueOf(0.0f);
            for (SingleChildCameraSDCardInfo singleChildCameraSDCardInfo : multiChildCameraSDCardInfosLh.getDeviceList()) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + SdCardRepository.Q(singleChildCameraSDCardInfo.getUsedSpace()));
                arrayList.add(Float.valueOf(SdCardRepository.Q(singleChildCameraSDCardInfo.getUsedSpace())));
            }
            float fFloatValue = (this.f51039a.M1.floatValue() - f11.floatValue()) - fValueOf.floatValue();
            boolean z12 = true;
            if (fFloatValue > 0.0f) {
                arrayList.add(Float.valueOf(fFloatValue));
                z11 = true;
            } else {
                z11 = false;
            }
            arrayList.add(f11);
            if (multiChildCameraSDCardInfosLh.getDeviceList().size() <= 0 && !z11) {
                z12 = false;
            }
            ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26087d.setVisibility(z12 ? 0 : 8);
            gh(multiChildCameraSDCardInfosLh.getDeviceList(), null);
        }
    }

    private void nh() {
        if (!this.f51039a.f60311z.get()) {
            ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.getRoot().setVisibility(8);
        } else {
            ih();
            ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26084a.getRoot().setVisibility(0);
        }
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_camera_hub_sub_device_manage;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        setToolbarTitle(R.string.camera_playback);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).f26090g.setVisibility(com.tplink.iot.Utils.iot.m.S(getMDeviceIdMD5()) ? 8 : 0);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).d(this);
        StoreManageViewModel storeManageViewModel = (StoreManageViewModel) ViewModelProviders.of(this, new CameraViewModelFactory(this, getMDeviceIdMD5())).get(StoreManageViewModel.class);
        this.f51039a = storeManageViewModel;
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).e(storeManageViewModel);
        ((ActivityCameraHubSubDeviceManageBinding) this.mBinding).d(this);
        this.f51039a.d0();
        StoreManageViewModel storeManageViewModel2 = this.f51039a;
        storeManageViewModel2.h0(storeManageViewModel2.f60308x1);
        hh();
        nh();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }
}
