package com.tplink.iot.devices.iothub.view;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.tplink.iot.Utils.iot.v;
import com.tplink.iot.databinding.LayoutHubSettingsFeatureExtBinding;
import com.tplink.iot.databinding.LayoutHubSettingsOtherExtBinding;
import com.tplink.iot.devicecommon.feature.LedStatusFeature;
import com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity;
import com.tplink.iot.devices.iothub.viewmodel.HubSettingsViewModel;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: HubSettingsActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/iot/devices/iothub/view/HubSettingsActivity;", "Lcom/tplink/iot/devicecommon/view/IoTSettingsBaseActivity;", "Lcom/tplink/iot/devices/iothub/viewmodel/HubSettingsViewModel;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;", "loadInfo", "Lpf0/j;", "Kh", "Landroid/widget/FrameLayout;", "flFeatureExt", "lh", "flOtherExt", "mh", "initView", "subscribeToViewModel", "loadData", "Lcom/tplink/iot/databinding/LayoutHubSettingsFeatureExtBinding;", "g", "Lcom/tplink/iot/databinding/LayoutHubSettingsFeatureExtBinding;", "mFeatureExtBinding", "Lcom/tplink/iot/databinding/LayoutHubSettingsOtherExtBinding;", "i", "Lcom/tplink/iot/databinding/LayoutHubSettingsOtherExtBinding;", "mOtherExtBinding", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HubSettingsActivity extends IoTSettingsBaseActivity<HubSettingsViewModel> {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private LayoutHubSettingsFeatureExtBinding mFeatureExtBinding;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LayoutHubSettingsOtherExtBinding mOtherExtBinding;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f40094k = new LinkedHashMap();

    /* JADX INFO: renamed from: com.tplink.iot.devices.iothub.view.HubSettingsActivity$subscribeToViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: HubSettingsActivity.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements yf0.l<LoadInfoBean, pf0.j> {
        AnonymousClass1(Object obj) {
            super(1, obj, HubSettingsActivity.class, "handleLoadInfo", "handleLoadInfo(Lcom/tplink/libtpnetwork/IoTNetwork/bean/hub/result/LoadInfoBean;)V", 0);
        }

        @Override // yf0.l
        public /* bridge */ /* synthetic */ pf0.j invoke(LoadInfoBean loadInfoBean) {
            invoke2(loadInfoBean);
            return pf0.j.f86523a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(LoadInfoBean loadInfoBean) {
            ((HubSettingsActivity) this.receiver).Kh(loadInfoBean);
        }
    }

    public HubSettingsActivity() {
        super(HubSettingsViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kh(LoadInfoBean loadInfoBean) {
        if (loadInfoBean != null) {
            String loadLevel = loadInfoBean.getLoadLevel();
            LayoutHubSettingsOtherExtBinding layoutHubSettingsOtherExtBinding = this.mOtherExtBinding;
            LayoutHubSettingsOtherExtBinding layoutHubSettingsOtherExtBinding2 = null;
            if (layoutHubSettingsOtherExtBinding == null) {
                kotlin.jvm.internal.j.y("mOtherExtBinding");
                layoutHubSettingsOtherExtBinding = null;
            }
            layoutHubSettingsOtherExtBinding.f37257a.setItemInfo(getString(v.e(loadLevel)));
            LayoutHubSettingsOtherExtBinding layoutHubSettingsOtherExtBinding3 = this.mOtherExtBinding;
            if (layoutHubSettingsOtherExtBinding3 == null) {
                kotlin.jvm.internal.j.y("mOtherExtBinding");
            } else {
                layoutHubSettingsOtherExtBinding2 = layoutHubSettingsOtherExtBinding3;
            }
            TextView textView = layoutHubSettingsOtherExtBinding2.f37258b;
            kotlin.jvm.internal.j.g(textView, "mOtherExtBinding.tvLoadHighHint");
            textView.setVisibility(v.k(loadLevel) ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Lh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void initView() {
        super.initView();
        LedStatusFeature.Companion companion = LedStatusFeature.INSTANCE;
        String mDeviceIdMD5 = getMDeviceIdMD5();
        LayoutHubSettingsFeatureExtBinding layoutHubSettingsFeatureExtBinding = this.mFeatureExtBinding;
        if (layoutHubSettingsFeatureExtBinding == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutHubSettingsFeatureExtBinding = null;
        }
        companion.a(this, mDeviceIdMD5, layoutHubSettingsFeatureExtBinding.f37250a);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void lh(FrameLayout flFeatureExt) {
        kotlin.jvm.internal.j.h(flFeatureExt, "flFeatureExt");
        LayoutHubSettingsFeatureExtBinding layoutHubSettingsFeatureExtBindingD = LayoutHubSettingsFeatureExtBinding.d(getLayoutInflater(), flFeatureExt, true);
        kotlin.jvm.internal.j.g(layoutHubSettingsFeatureExtBindingD, "inflate(layoutInflater, flFeatureExt, true)");
        this.mFeatureExtBinding = layoutHubSettingsFeatureExtBindingD;
        if (layoutHubSettingsFeatureExtBindingD == null) {
            kotlin.jvm.internal.j.y("mFeatureExtBinding");
            layoutHubSettingsFeatureExtBindingD = null;
        }
        zh(layoutHubSettingsFeatureExtBindingD);
        wh(true);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void loadData() {
        super.loadData();
        qh().x0();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void mh(FrameLayout flOtherExt) {
        kotlin.jvm.internal.j.h(flOtherExt, "flOtherExt");
        LayoutHubSettingsOtherExtBinding layoutHubSettingsOtherExtBindingD = LayoutHubSettingsOtherExtBinding.d(getLayoutInflater(), flOtherExt, true);
        kotlin.jvm.internal.j.g(layoutHubSettingsOtherExtBindingD, "inflate(layoutInflater, flOtherExt, true)");
        this.mOtherExtBinding = layoutHubSettingsOtherExtBindingD;
        if (layoutHubSettingsOtherExtBindingD == null) {
            kotlin.jvm.internal.j.y("mOtherExtBinding");
            layoutHubSettingsOtherExtBindingD = null;
        }
        zh(layoutHubSettingsOtherExtBindingD);
        yh(false);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTSettingsBaseActivity
    public void subscribeToViewModel() {
        super.subscribeToViewModel();
        LiveData<LoadInfoBean> liveDataY0 = qh().y0();
        final AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        liveDataY0.observe(this, new Observer() { // from class: com.tplink.iot.devices.iothub.view.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HubSettingsActivity.Lh(anonymousClass1, obj);
            }
        });
    }
}
