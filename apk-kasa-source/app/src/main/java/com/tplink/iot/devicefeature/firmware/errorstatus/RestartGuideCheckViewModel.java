package com.tplink.iot.devicefeature.firmware.errorstatus;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import com.tplink.iot.cloud.bean.thing.common.FirmwareDownloadState;
import com.tplink.libtapoiotapi.repository.child.AbstractSubThingRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import ze0.q;

/* JADX INFO: compiled from: RestartGuideCheckViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devicefeature/firmware/errorstatus/RestartGuideCheckViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lze0/q;", "Lcom/tplink/iot/cloud/bean/thing/common/FirmwareDownloadState;", "o", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "a", "Lcom/tplink/libtapoiotapi/repository/child/AbstractSubThingRepository;", "mSubRepository", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "thingContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RestartGuideCheckViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final AbstractSubThingRepository mSubRepository;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestartGuideCheckViewModel(Application application, ThingContext thingContext) {
        super(application);
        j.h(application, "application");
        j.h(thingContext, "thingContext");
        this.mSubRepository = c30.b.a(thingContext);
    }

    public final q<FirmwareDownloadState> o() {
        q<FirmwareDownloadState> qVarCheckFirmwareDownloadState = this.mSubRepository.checkFirmwareDownloadState();
        j.g(qVarCheckFirmwareDownloadState, "mSubRepository.checkFirmwareDownloadState()");
        return qVarCheckFirmwareDownloadState;
    }
}
