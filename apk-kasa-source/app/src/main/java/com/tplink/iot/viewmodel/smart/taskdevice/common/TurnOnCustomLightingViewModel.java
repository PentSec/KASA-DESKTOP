package com.tplink.iot.viewmodel.smart.taskdevice.common;

import android.app.Application;
import com.tplink.iot.viewmodel.smart.taskdevice.DeviceControlBaseViewModel;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TurnOnCustomLightingViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/tplink/iot/viewmodel/smart/taskdevice/common/TurnOnCustomLightingViewModel;", "Lcom/tplink/iot/viewmodel/smart/taskdevice/DeviceControlBaseViewModel;", "", "e", "Z", "u", "()Z", "isSupportBrightness", "Landroid/app/Application;", "application", "Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;", "baseDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libbasenetwork/base/TPBaseDeviceContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TurnOnCustomLightingViewModel extends DeviceControlBaseViewModel {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final boolean isSupportBrightness;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TurnOnCustomLightingViewModel(Application application, TPBaseDeviceContext<?> baseDeviceContext) {
        super(application, baseDeviceContext);
        j.h(application, "application");
        j.h(baseDeviceContext, "baseDeviceContext");
        this.isSupportBrightness = s(DefaultStatesBean.KEY_BRIGHTNESS);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsSupportBrightness() {
        return this.isSupportBrightness;
    }
}
