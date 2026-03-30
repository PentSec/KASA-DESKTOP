package com.tplink.hellotp.features.appsettings.linkieon;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.iot.cloud.bean.account.params.AccountCommonConfigParams;
import com.tplink.iot.cloud.bean.account.result.AccountCommonConfigResult;
import com.tplink.libiotcloud.repository.ThingCloudRepository;
import com.tplink.libtapocameranetwork.model.OptionSwitch;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class LinkieOnSettingViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private i f12189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MutableLiveData<p20.a<Boolean>> f12190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MutableLiveData<Boolean> f12191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final MutableLiveData<p20.a<Boolean>> f12192d;

    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            LinkieOnSettingViewModel.this.f12190b.postValue(new p20.a(Boolean.TRUE));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            LinkieOnSettingViewModel.this.f12190b.postValue(new p20.a(Boolean.FALSE));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            LinkieOnSettingViewModel.this.f12190b.postValue(new p20.a(Boolean.FALSE));
        }
    }

    public LinkieOnSettingViewModel(@NonNull Application application) {
        super(application);
        this.f12189a = i.u();
        this.f12190b = new MutableLiveData<>(null);
        this.f12191c = new MutableLiveData<>();
        this.f12192d = new MutableLiveData<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(AccountCommonConfigResult accountCommonConfigResult) throws Exception {
        boolean zIsOn = OptionSwitch.isOn(accountCommonConfigResult.getHomeAssistantCompatibility());
        this.f12191c.postValue(Boolean.valueOf(zIsOn));
        w10.c.V0(Integer.valueOf(zIsOn ? 1 : 0));
        w10.c.U0(System.currentTimeMillis());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(boolean z11) throws Exception {
        w10.c.V0(Integer.valueOf(z11 ? 1 : 0));
        this.f12191c.postValue(Boolean.valueOf(z11));
        this.f12192d.postValue(new p20.a<>(Boolean.FALSE));
        A(s(), Boolean.valueOf(z11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(Throwable th2) throws Exception {
        this.f12192d.postValue(new p20.a<>(Boolean.TRUE));
    }

    public void A(List<DeviceContext> list, Boolean bool) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            this.f12189a.d().i(list, Integer.valueOf(bool.booleanValue() ? 1 : 0), new a());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    public void B(String str) {
        ThingCloudRepository thingCloudRepository = (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
        AccountCommonConfigParams accountCommonConfigParams = new AccountCommonConfigParams(str);
        final boolean zIsOn = OptionSwitch.isOn(str);
        thingCloudRepository.g1(accountCommonConfigParams).G(jf0.a.c()).l(new df0.a() { // from class: com.tplink.hellotp.features.appsettings.linkieon.g
            @Override // df0.a
            public final void run() throws Exception {
                this.f12202a.y(zIsOn);
            }
        }).m(new df0.g() { // from class: com.tplink.hellotp.features.appsettings.linkieon.h
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f12204a.z((Throwable) obj);
            }
        }).C();
    }

    public List<DeviceContext> s() {
        List<DeviceContext> savedDevices = i.u().c().getSavedDevices();
        ArrayList arrayList = new ArrayList();
        if (savedDevices != null && !savedDevices.isEmpty()) {
            for (DeviceContext deviceContext : savedDevices) {
                if ("IOT.SMARTPLUGSWITCH".equals(deviceContext.getDeviceType()) || "IOT.SMARTBULB".equals(deviceContext.getDeviceType())) {
                    arrayList.add(deviceContext);
                }
            }
        }
        return arrayList;
    }

    public void t() {
        ThingCloudRepository thingCloudRepository = (ThingCloudRepository) s7.b.a(u10.a.g(), ThingCloudRepository.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add("homeAssistantCompatibility");
        thingCloudRepository.P(arrayList).R0(jf0.a.c()).G(new df0.g() { // from class: com.tplink.hellotp.features.appsettings.linkieon.f
            @Override // df0.g
            public final void accept(Object obj) throws Exception {
                this.f12201a.w((AccountCommonConfigResult) obj);
            }
        }).L0();
    }

    public LiveData<p20.a<Boolean>> u() {
        return this.f12192d;
    }

    public LiveData<Boolean> v() {
        return this.f12191c;
    }
}
