package com.tplink.iot.devices.iothub.exception;

import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import kotlin.Metadata;

/* JADX INFO: compiled from: HubSubOnboardingException.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/iot/devices/iothub/exception/HubNeedUpgradeException;", "Lcom/tplink/iot/devices/iothub/exception/HubSubOnboardingException;", "()V", HitTask.PushType.MESSAGE, "", "getMessage", "()Ljava/lang/String;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HubNeedUpgradeException extends HubSubOnboardingException {
    public HubNeedUpgradeException() {
        super(-1);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return "The Hub has new firmware! Need to upgrade hub first.";
    }
}
