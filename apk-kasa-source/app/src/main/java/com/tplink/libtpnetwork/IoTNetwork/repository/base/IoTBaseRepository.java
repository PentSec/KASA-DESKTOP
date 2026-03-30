package com.tplink.libtpnetwork.IoTNetwork.repository.base;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtapoiotnetwork.ThingContext;
import d80.j;

/* JADX INFO: loaded from: classes6.dex */
public class IoTBaseRepository extends b<ThingContext> {

    @NonNull
    private g30.b mIoTClient;

    public IoTBaseRepository(ThingContext thingContext) {
        super(thingContext);
        if (thingContext.getIoTDevice() != null && thingContext.getIoTDevice().isTapoSubDevice() && !TextUtils.isEmpty(thingContext.getIoTDevice().getParentDeviceIDMD5())) {
            String parentDeviceIDMD5 = thingContext.getIoTDevice().getParentDeviceIDMD5();
            BaseALIoTDevice baseALIoTDeviceS1 = this.mClientManager.s1(parentDeviceIDMD5);
            if (baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isCameraHub()) {
                this.mIoTClient = new j(this.mClientManager.X0(parentDeviceIDMD5));
            } else {
                this.mIoTClient = this.mClientManager.r1(parentDeviceIDMD5);
            }
        } else if (thingContext.getIoTDevice() == null || (!(thingContext.getIoTDevice().isTapoPowerStrip() || thingContext.getIoTDevice().isTapoSwitchStrip()) || TextUtils.isEmpty(thingContext.getIoTDevice().getOriginalDeviceId()))) {
            this.mIoTClient = this.mClientManager.r1(thingContext.getDeviceIdMD5());
        } else {
            this.mIoTClient = this.mClientManager.r1(ac0.a.h(thingContext.getIoTDevice().getOriginalDeviceId()));
        }
        if (this.mIoTClient == null) {
            this.mIoTClient = new g30.b();
        }
    }

    public g30.b getIoTClient() {
        updateSubIoTParentClientIfNeeded();
        return this.mIoTClient;
    }

    public void updateSubIoTParentClientIfNeeded() {
        if (((ThingContext) this.mThingContext).isSubDevice()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String parentDeviceIDMD5 = ((ThingContext) this.mThingContext).getIoTDevice() != null ? ((ThingContext) this.mThingContext).getIoTDevice().getParentDeviceIDMD5() : null;
            if (TextUtils.isEmpty(parentDeviceIDMD5)) {
                return;
            }
            BaseALIoTDevice baseALIoTDeviceS1 = this.mClientManager.s1(parentDeviceIDMD5);
            boolean z11 = baseALIoTDeviceS1 != null && baseALIoTDeviceS1.isCameraHub();
            String str = "PreClient: " + this.mIoTClient;
            if (z11) {
                g30.b bVar = this.mIoTClient;
                if (bVar instanceof j) {
                    ((j) bVar).J(this.mClientManager.X0(parentDeviceIDMD5));
                } else {
                    this.mIoTClient = new j(this.mClientManager.X0(parentDeviceIDMD5));
                }
            } else {
                this.mIoTClient = this.mClientManager.r1(parentDeviceIDMD5);
            }
            qb0.a.d("IoTBaseRepository", "updateSubIoTParentClientIfNeeded DeviceId: " + ((ThingContext) this.mThingContext).getDeviceId() + ". PreClient: " + str + " Updated Client: " + ("Updated Client: " + this.mIoTClient) + ". Cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms.");
        }
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void loadCacheData() {
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
    }
}
