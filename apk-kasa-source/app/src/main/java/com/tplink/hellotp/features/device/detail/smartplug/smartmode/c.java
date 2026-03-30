package com.tplink.hellotp.features.device.detail.smartplug.smartmode;

import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartModeState;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import p000do.f;

/* JADX INFO: compiled from: SmartPlugSmartModePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends hd.c<b> implements com.tplink.hellotp.features.device.detail.smartplug.smartmode.a<b> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final zd0.a f14531g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppManager f14532i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.a f14533k;

    /* JADX INFO: compiled from: SmartPlugSmartModePresenter.java */
    class a implements f<SmartModeState> {
        a() {
        }

        @Override // p000do.f
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(SmartModeState smartModeState) {
            if (c.this.C8()) {
                ((b) c.this.B8()).z1(smartModeState);
            }
        }
    }

    public c(zd0.a aVar, AppManager appManager, com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.a aVar2) {
        super(aVar, appManager);
        this.f14531g = aVar;
        this.f14532i = appManager;
        this.f14533k = aVar2;
        aVar2.c(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.smartplug.smartmode.a
    public void M(DeviceContext deviceContext) {
        this.f14533k.i0(deviceContext).f(new a());
    }
}
