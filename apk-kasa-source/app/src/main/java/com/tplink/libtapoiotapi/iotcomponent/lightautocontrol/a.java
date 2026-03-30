package com.tplink.libtapoiotapi.iotcomponent.lightautocontrol;

import androidx.lifecycle.LiveData;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlCapability;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoLightControlConfig;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.BrightnessBean;
import kotlin.Metadata;
import ze0.q;

/* JADX INFO: compiled from: AutoLightControlComponentProxy.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0003H&J\u000e\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002H&R\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u000eR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\fR\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\f¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapoiotapi/iotcomponent/lightautocontrol/a;", "", "Lze0/q;", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "e", "configLight", "Lze0/a;", "h", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "b", "Landroidx/lifecycle/LiveData;", "q", "()Landroidx/lifecycle/LiveData;", "autoLightControlConfigLiveData", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlConfig;", "autoLightControlConfig", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/BrightnessBean;", "surroundingBrightness", "u", "surroundingBrightnessLiveData", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "g", "()Lcom/tplink/libtpnetwork/IoTNetwork/bean/iotcomponent/AutoLightControlCapability;", "autoLightControlCapability", "j", "autoLightControlCapabilityLiveData", "libtapoiotapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a {
    /* JADX INFO: renamed from: b */
    BrightnessBean getMSurroundingBrightness();

    /* JADX INFO: renamed from: b */
    q<BrightnessBean> mo98b();

    /* JADX INFO: renamed from: e */
    AutoLightControlConfig getMAutoLightControlConfig();

    /* JADX INFO: renamed from: e */
    q<AutoLightControlConfig> mo99e();

    /* JADX INFO: renamed from: g */
    AutoLightControlCapability getMAutoLightControlCapability();

    ze0.a h(AutoLightControlConfig configLight);

    LiveData<AutoLightControlCapability> j();

    LiveData<AutoLightControlConfig> q();

    LiveData<BrightnessBean> u();
}
