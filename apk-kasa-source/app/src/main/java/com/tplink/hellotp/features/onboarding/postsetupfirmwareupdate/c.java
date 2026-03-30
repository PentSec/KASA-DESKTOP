package com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Firmware;
import com.tplinkra.iot.devices.common.GetFirmwareListRequest;
import com.tplinkra.iot.devices.common.GetFirmwareListResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.tplink.appserver.AppServer;
import com.tplinkra.tplink.appserver.AppServerFactory;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListRequest;
import com.tplinkra.tplink.appserver.impl.GetIntlFwListResponse;
import java.util.List;

/* JADX INFO: compiled from: PostSetupFirmwareUpdateAgent.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f19268d = "c";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private zd0.a f19269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f19270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AndroidResponseHandler f19271c;

    /* JADX INFO: compiled from: PostSetupFirmwareUpdateAgent.java */
    class a extends d {
        a(AddDeviceViewType addDeviceViewType) {
            super(addDeviceViewType);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            Firmware firmwareJ = c.this.j(iOTResponse);
            if (firmwareJ == null) {
                return;
            }
            c.this.a(firmwareJ.getFwUrl(), this.f19277c);
        }
    }

    /* JADX INFO: compiled from: PostSetupFirmwareUpdateAgent.java */
    class b extends d {
        b(AddDeviceViewType addDeviceViewType) {
            super(addDeviceViewType);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            Firmware firmwareJ = c.this.j(iOTResponse);
            if (firmwareJ == null) {
                return;
            }
            c.this.a(firmwareJ.getFwUrl(), this.f19277c);
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PostSetupFirmwareUpdateAgent.java */
    private class C0322c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b f19274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private jk.b f19275d;

        C0322c(com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b bVar) {
            this.f19274c = bVar;
            this.f19275d = jk.c.a(c.this.f19270b, td0.c.o(c.this.f19269a));
        }

        private void j() {
            jk.b bVar = this.f19275d;
            if (bVar != null) {
                bVar.a();
            }
            this.f19274c.b();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            Firmware firmwareJ = c.this.j(iOTResponse);
            if (firmwareJ == null || TextUtils.isEmpty(firmwareJ.getFwUrl()) || firmwareJ.getFwType() == null) {
                j();
            } else {
                this.f19274c.a();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            j();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            j();
        }
    }

    /* JADX INFO: compiled from: PostSetupFirmwareUpdateAgent.java */
    private abstract class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected AddDeviceViewType f19277c;

        d(AddDeviceViewType addDeviceViewType) {
            this.f19277c = addDeviceViewType;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (c.this.f19271c != null) {
                c.this.f19271c.handle(iOTResponse);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.f19271c != null) {
                c.this.f19271c.handle(iOTResponse);
            }
        }
    }

    public c(zd0.a aVar) {
        this.f19269a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, @Nullable AddDeviceViewType addDeviceViewType) {
        DeviceContext deviceContext = this.f19270b;
        if (deviceContext == null || this.f19271c == null || m(deviceContext) == null) {
            return;
        }
        UpdateFwRequest updateFwRequest = new UpdateFwRequest();
        updateFwRequest.setFwUrl(str);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(updateFwRequest).withDeviceContext(this.f19270b).withUserContext(td0.c.o(this.f19269a)).build();
        lk.c cVarC = lk.d.c(this.f19270b, addDeviceViewType);
        if (cVarC != null) {
            cVarC.a(iOTRequestBuild, this.f19271c);
        } else {
            this.f19271c.handle(iOTRequestBuild.clone(IOTResponseStatus.FAILED, "No firmware update impl found"));
        }
    }

    private void h(AndroidResponseHandler androidResponseHandler) {
        if (this.f19270b == null) {
            return;
        }
        AppServer appServerFactory = AppServerFactory.getInstance();
        GetIntlFwListRequest getIntlFwListRequest = new GetIntlFwListRequest();
        getIntlFwListRequest.setDeviceId(this.f19270b.getDeviceId());
        getIntlFwListRequest.setOemId(this.f19270b.getOemId());
        getIntlFwListRequest.setCurrentFirmwareVersion(td0.b.h(this.f19270b.getSoftwareVersion()));
        getIntlFwListRequest.setHardwareId(this.f19270b.getHardwareId());
        getIntlFwListRequest.setFirmwareId(this.f19270b.getFirmwareId());
        appServerFactory.invoke(IOTRequest.builder().withUserContext(td0.c.o(this.f19269a)).withRequest(getIntlFwListRequest).build(), androidResponseHandler);
    }

    private void i(AndroidResponseHandler androidResponseHandler) {
        if (this.f19270b == null) {
            return;
        }
        GetFirmwareListRequest getFirmwareListRequest = new GetFirmwareListRequest();
        AbstractSmartDevice abstractSmartDeviceM = m(this.f19270b);
        if (abstractSmartDeviceM == null) {
            return;
        }
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f19270b.m129clone();
        deviceContextImpl.setIsBoundToCloud(Boolean.FALSE);
        abstractSmartDeviceM.invoke(IOTRequest.builder().withRequest(getFirmwareListRequest).withIotContext(ContextFactory.b(td0.c.o(this.f19269a), deviceContextImpl)).build(), androidResponseHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Firmware j(IOTResponse iOTResponse) {
        List<Firmware> fwList;
        List<Firmware> listing;
        if (td0.c.c(iOTResponse, GetIntlFwListResponse.class) && (listing = ((GetIntlFwListResponse) iOTResponse.getData()).getListing()) != null && !listing.isEmpty()) {
            return listing.get(0);
        }
        if (!td0.c.c(iOTResponse, GetFirmwareListResponse.class) || (fwList = ((GetFirmwareListResponse) iOTResponse.getData()).getFwList()) == null || fwList.isEmpty()) {
            return null;
        }
        return fwList.get(0);
    }

    private boolean k(DeviceContext deviceContext) {
        return PostSetupFirmwareUpdateHelper.b(deviceContext);
    }

    private boolean l() {
        return this.f19269a.c0() && this.f19269a.k0();
    }

    @Nullable
    private AbstractSmartDevice m(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f19268d, "Failed to resolve device", e11);
            return null;
        }
    }

    private void n(AddDeviceViewType addDeviceViewType) {
        if (l()) {
            h(new a(addDeviceViewType));
        } else {
            i(new b(addDeviceViewType));
        }
    }

    public void g(DeviceContext deviceContext, com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b bVar) {
        this.f19270b = deviceContext;
        if (!k(deviceContext)) {
            bVar.b();
        }
        C0322c c0322c = new C0322c(bVar);
        if (l()) {
            h(c0322c);
        } else {
            i(c0322c);
        }
    }

    public void o(DeviceContext deviceContext, @Nullable AddDeviceViewType addDeviceViewType, AndroidResponseHandler androidResponseHandler) {
        this.f19270b = deviceContext;
        this.f19271c = androidResponseHandler;
        n(addDeviceViewType);
    }
}
