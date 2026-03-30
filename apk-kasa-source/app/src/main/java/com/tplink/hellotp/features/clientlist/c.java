package com.tplink.hellotp.features.clientlist;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.clientlist.view.ClientViewModel;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.NetworkType;
import com.tplinkra.iot.devices.rangeextender.impl.AddACLRuleRequest;
import com.tplinkra.iot.devices.rangeextender.impl.Client;
import com.tplinkra.iot.devices.rangeextender.impl.DeleteACLRuleRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLSettingsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetACLSettingsResponse;
import com.tplinkra.iot.devices.rangeextender.impl.GetClientsRequest;
import com.tplinkra.iot.devices.rangeextender.impl.GetClientsResponse;
import com.tplinkra.iot.devices.rangeextender.model.AccessControlInfo;
import com.tplinkra.iot.devices.rangeextender.model.AccessControlMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ClientListPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.clientlist.b> implements com.tplink.hellotp.features.clientlist.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f12322e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f12323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f12324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    List<ClientViewModel> f12325d = new ArrayList();

    /* JADX INFO: compiled from: ClientListPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetClientsResponse)) {
                return;
            }
            GetClientsResponse getClientsResponse = (GetClientsResponse) iOTResponse.getData();
            c.this.f12325d.clear();
            for (Client client : getClientsResponse.getClients()) {
                if (!client.getNetworkType().equals(NetworkType.ETHERNET)) {
                    c.this.f12325d.add(ClientViewModel.fromClient(client));
                }
            }
            if (c.this.C8()) {
                c.this.B8().P0(c.this.f12325d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: ClientListPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetACLResponse)) {
                return;
            }
            GetACLResponse getACLResponse = (GetACLResponse) iOTResponse.getData();
            ArrayList arrayList = new ArrayList();
            if (getACLResponse.getBlackList() != null) {
                Iterator<AccessControlInfo> it = getACLResponse.getBlackList().iterator();
                while (it.hasNext()) {
                    arrayList.add(oa.a.a(it.next()));
                }
            }
            if (getACLResponse.getWhiteList() != null) {
                c.this.I8(getACLResponse.getWhiteList());
            }
            if (c.this.C8()) {
                c.this.B8().o1(arrayList);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.clientlist.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientListPresenter.java */
    class C0241c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ClientViewModel f12328c;

        C0241c(ClientViewModel clientViewModel) {
            this.f12328c = clientViewModel;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null && IOTResponseStatus.SUCCESS.equals(iOTResponse.getStatus()) && c.this.C8()) {
                c.this.B8().Hc(this.f12328c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: ClientListPresenter.java */
    class d extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ oa.a f12330c;

        d(oa.a aVar) {
            this.f12330c = aVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null && IOTResponseStatus.SUCCESS.equals(iOTResponse.getStatus()) && c.this.C8()) {
                c.this.B8().va(this.f12330c);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getMsg());
        }
    }

    /* JADX INFO: compiled from: ClientListPresenter.java */
    class e extends AndroidResponseHandler {
        e() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse == null || !IOTResponseStatus.SUCCESS.equals(iOTResponse.getStatus())) {
                return;
            }
            GetACLSettingsResponse getACLSettingsResponse = (GetACLSettingsResponse) iOTResponse.getData();
            for (ClientViewModel clientViewModel : c.this.f12325d) {
                clientViewModel.setInBlackListMode(getACLSettingsResponse.getAccessControlMode().equals(AccessControlMode.BLACK_LIST));
                clientViewModel.setAclEnabled(getACLSettingsResponse.getEnable().booleanValue());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (iOTResponse == null || iOTResponse.getException() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (iOTResponse == null || !c.this.C8()) {
                return;
            }
            c.this.B8().a(iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar, DeviceContext deviceContext) {
        this.f12324c = aVar;
        this.f12323b = deviceContext;
    }

    private void E8() {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f12324c, this.f12323b), new GetACLSettingsRequest());
        AbstractSmartDevice abstractSmartDeviceH8 = H8(this.f12323b);
        if (abstractSmartDeviceH8 == null) {
            return;
        }
        abstractSmartDeviceH8.invoke(iOTRequestL, new e());
    }

    private void F8() {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f12324c, this.f12323b), new GetACLRequest());
        AbstractSmartDevice abstractSmartDeviceH8 = H8(this.f12323b);
        if (abstractSmartDeviceH8 == null) {
            return;
        }
        abstractSmartDeviceH8.invoke(iOTRequestL, new b());
    }

    private void G8() {
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f12324c, this.f12323b), new GetClientsRequest());
        AbstractSmartDevice abstractSmartDeviceH8 = H8(this.f12323b);
        if (abstractSmartDeviceH8 == null) {
            return;
        }
        abstractSmartDeviceH8.invoke(iOTRequestL, new a());
    }

    @Nullable
    private AbstractSmartDevice H8(DeviceContext deviceContext) {
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.c(f12322e, "Failed to resolve device", e11);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(List<AccessControlInfo> list) {
        for (AccessControlInfo accessControlInfo : list) {
            for (ClientViewModel clientViewModel : this.f12325d) {
                if (accessControlInfo.getMacAddress().equalsIgnoreCase(clientViewModel.getMacAddress())) {
                    clientViewModel.setInWhiteList(true);
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.a
    public void A() {
        if (this.f12323b != null) {
            G8();
            F8();
            E8();
        }
    }

    @Override // com.tplink.hellotp.features.clientlist.a
    public void Z0(oa.a aVar) {
        DeleteACLRuleRequest deleteACLRuleRequest = new DeleteACLRuleRequest();
        deleteACLRuleRequest.setMacAddress(aVar.b());
        deleteACLRuleRequest.setType(AccessControlMode.BLACK_LIST);
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f12324c, this.f12323b), deleteACLRuleRequest);
        AbstractSmartDevice abstractSmartDeviceH8 = H8(this.f12323b);
        if (abstractSmartDeviceH8 == null) {
            return;
        }
        abstractSmartDeviceH8.invoke(iOTRequestL, new d(aVar));
    }

    @Override // com.tplink.hellotp.features.clientlist.a
    public void g7(ClientViewModel clientViewModel) {
        AddACLRuleRequest addACLRuleRequest = new AddACLRuleRequest();
        addACLRuleRequest.setMacAddress(clientViewModel.getMacAddress());
        addACLRuleRequest.setType(AccessControlMode.BLACK_LIST);
        addACLRuleRequest.setName(clientViewModel.getHostname());
        IOTRequest iOTRequestL = td0.c.l(td0.c.i(this.f12324c, this.f12323b), addACLRuleRequest);
        AbstractSmartDevice abstractSmartDeviceH8 = H8(this.f12323b);
        if (abstractSmartDeviceH8 == null) {
            return;
        }
        abstractSmartDeviceH8.invoke(iOTRequestL, new C0241c(clientViewModel));
    }
}
