package com.tplink.hellotp.service;

import android.location.Location;
import android.text.TextUtils;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.geo.Geolocation;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.App;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.authentication.impl.CreateAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.HelloIotCloudRequest;
import com.tplinkra.iot.authentication.impl.HelloIotCloudResponse;
import com.tplinkra.iot.authentication.impl.UpdateAccountSettingRequest;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iotclient.ClientFactory;
import com.tplinkra.iotclient.CloudClient;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: HelloIOTCloudandAccountSettingInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 >2\u00020\u0001:\u0001?B?\u0012\u0006\u0010#\u001a\u00020 \u0012\u0006\u0010'\u001a\u00020$\u0012\u0006\u0010+\u001a\u00020(\u0012\u0006\u0010/\u001a\u00020,\u0012\u0006\u00103\u001a\u000200\u0012\u0006\u00107\u001a\u000204\u0012\u0006\u0010;\u001a\u000208¢\u0006\u0004\b<\u0010=J\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\u0012\u0010\u0016\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0017\u001a\u00020\bH\u0002J$\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\b2\b\u0010\u0019\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0002J\u001f\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u001e2\u0006\u0010\u0003\u001a\u00020\u0002R\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006@"}, d2 = {"Lcom/tplink/hellotp/service/HelloIOTCloudandAccountSettingInteractor;", "Lv8/a;", "", "checkAppForceUpdate", "Lcom/tplinkra/iot/IOTResponse;", "S0", "Lcom/tplinkra/iot/UserContext;", "X0", "", "W0", "T0", "U0", "Lcom/tplinkra/iot/context/UserContextImpl;", "userContextImpl", "Lpf0/j;", "b1", "Lcom/google/gson/j;", "cloudForceUpdateJson", "P0", "Y0", "Lcom/tplinkra/iot/authentication/impl/HelloIotCloudResponse;", "helloIotCloudResponse", "a1", "V0", "countryCode", AuthenticationConstants.FACET_LOCALE, "isCreateAccountSetting", "Z0", "Q0", "(ZLkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "R0", "Lbn/a;", "l", "Lbn/a;", "helloIOTCloudPersistence", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "Lcom/tplinkra/iot/App;", "n", "Lcom/tplinkra/iot/App;", "app", "Lvm/h;", "o", "Lvm/h;", "locationServicesProvider", "Le9/c;", "p", "Le9/c;", "accountSettingPersistence", "Lpa/c;", "q", "Lpa/c;", "cloudLocaleSettingPersistence", "Ljo/a;", "r", "Ljo/a;", "downloadableConfigPersistence", "<init>", "(Lbn/a;Lzd0/a;Lcom/tplinkra/iot/App;Lvm/h;Le9/c;Lpa/c;Ljo/a;)V", "s", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class HelloIOTCloudandAccountSettingInteractor extends v8.a {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f21875t = HelloIOTCloudandAccountSettingInteractor.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final bn.a helloIOTCloudPersistence;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final App app;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final vm.h locationServicesProvider;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final e9.c accountSettingPersistence;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final pa.c cloudLocaleSettingPersistence;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final jo.a downloadableConfigPersistence;

    public HelloIOTCloudandAccountSettingInteractor(bn.a helloIOTCloudPersistence, zd0.a appConfig, App app, vm.h locationServicesProvider, e9.c accountSettingPersistence, pa.c cloudLocaleSettingPersistence, jo.a downloadableConfigPersistence) {
        j.h(helloIOTCloudPersistence, "helloIOTCloudPersistence");
        j.h(appConfig, "appConfig");
        j.h(app, "app");
        j.h(locationServicesProvider, "locationServicesProvider");
        j.h(accountSettingPersistence, "accountSettingPersistence");
        j.h(cloudLocaleSettingPersistence, "cloudLocaleSettingPersistence");
        j.h(downloadableConfigPersistence, "downloadableConfigPersistence");
        this.helloIOTCloudPersistence = helloIOTCloudPersistence;
        this.appConfig = appConfig;
        this.app = app;
        this.locationServicesProvider = locationServicesProvider;
        this.accountSettingPersistence = accountSettingPersistence;
        this.cloudLocaleSettingPersistence = cloudLocaleSettingPersistence;
        this.downloadableConfigPersistence = downloadableConfigPersistence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOTResponse<?> S0(boolean checkAppForceUpdate) {
        HelloIotCloudResponse helloIotCloudResponse;
        String str = f21875t;
        r.a(str, "doing hello IOT Cloud");
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(new HelloIotCloudRequest()).userContext(X0()).build();
        try {
            CloudClient authenticationClient = ClientFactory.getAuthenticationClient();
            iOTRequestBuild.setRequestId(Utils.H(str));
            IOTResponse<?> iotResponse = authenticationClient.invoke(iOTRequestBuild);
            com.google.gson.j config = null;
            if (td0.c.c(iotResponse, HelloIotCloudResponse.class)) {
                Object data = iotResponse.getData();
                helloIotCloudResponse = data instanceof HelloIotCloudResponse ? (HelloIotCloudResponse) data : null;
                if (TextUtils.isEmpty(this.helloIOTCloudPersistence.c())) {
                    this.helloIOTCloudPersistence.d(helloIotCloudResponse != null ? helloIotCloudResponse.getTerminalId() : null);
                }
                if (helloIotCloudResponse != null) {
                    config = helloIotCloudResponse.getConfig();
                }
            } else {
                helloIotCloudResponse = null;
            }
            if (checkAppForceUpdate) {
                P0(config);
            }
            Y0();
            a1(helloIotCloudResponse);
            j.g(iotResponse, "iotResponse");
            return iotResponse;
        } catch (Exception e11) {
            r.b(f21875t, e11.getMessage());
            e11.printStackTrace();
            IOTResponse<?> iOTResponseClone = iOTRequestBuild.clone(e11);
            j.g(iOTResponseClone, "iotRequest.clone<HelloIotCloudResponse>(ex)");
            return iOTResponseClone;
        }
    }

    private final String T0() {
        String clientId = Configuration.getConfig().getIot().getIotCloud().getClientId();
        j.g(clientId, "getConfig()\n                .iot.iotCloud.clientId");
        return clientId;
    }

    private final String U0() {
        Locale localeB = com.tplink.common.h.b();
        return localeB.getLanguage() + '_' + localeB.getCountry();
    }

    private final String V0() {
        String strG = new pa.b(this.cloudLocaleSettingPersistence).g(com.tplink.common.h.d(), com.tplink.common.h.c());
        j.g(strG, "cloudLocaleRepository.ge…honeLocale, languageCode)");
        return strG;
    }

    private final String W0() {
        String id2 = TimeZone.getDefault().getID();
        j.g(id2, "timeZone.id");
        return id2;
    }

    private final UserContext X0() {
        UserContextImpl userContextImpl;
        if (TextUtils.isEmpty(this.appConfig.E()) || TextUtils.isEmpty(this.appConfig.Y())) {
            UserContext userContextC = ContextFactory.c(null, null, td0.c.p());
            j.f(userContextC, "null cannot be cast to non-null type com.tplinkra.iot.context.UserContextImpl");
            userContextImpl = (UserContextImpl) userContextC;
        } else {
            UserContext userContextC2 = ContextFactory.c(this.appConfig.E(), this.appConfig.Y(), td0.c.p());
            j.f(userContextC2, "null cannot be cast to non-null type com.tplinkra.iot.context.UserContextImpl");
            userContextImpl = (UserContextImpl) userContextC2;
            userContextImpl.setPassword(this.appConfig.P());
        }
        userContextImpl.setApp(this.app);
        userContextImpl.setTimezoneId(W0());
        userContextImpl.setClientId(T0());
        userContextImpl.setLocale(U0());
        b1(userContextImpl);
        if (!TextUtils.isEmpty(this.helloIOTCloudPersistence.c())) {
            userContextImpl.setTerminalId(this.helloIOTCloudPersistence.c());
        }
        return userContextImpl;
    }

    private final void Y0() {
        r.a(f21875t, "Loading Locale List");
        new pa.a(this.downloadableConfigPersistence).h(new pa.b(this.cloudLocaleSettingPersistence));
    }

    private final void Z0(String str, String str2, boolean z11) {
        Object obj;
        r.a(f21875t, "syncing Account settings");
        CloudClient authenticationClient = ClientFactory.getAuthenticationClient();
        AccountSetting accountSettingBuild = AccountSetting.builder().build();
        if (str != null) {
            accountSettingBuild.setCountryCode(str);
        }
        if (str2 != null) {
            accountSettingBuild.setLocale(str2);
        }
        if (z11) {
            CreateAccountSettingRequest createAccountSettingRequest = new CreateAccountSettingRequest();
            createAccountSettingRequest.setAccountSetting(accountSettingBuild);
            obj = createAccountSettingRequest;
        } else {
            UpdateAccountSettingRequest updateAccountSettingRequest = new UpdateAccountSettingRequest();
            updateAccountSettingRequest.setAccountSetting(accountSettingBuild);
            obj = updateAccountSettingRequest;
        }
        authenticationClient.invoke(IOTRequest.builder().request(obj).userContext(td0.c.o(this.appConfig)).build());
    }

    private final void a1(HelloIotCloudResponse helloIotCloudResponse) {
        r.a(f21875t, "setting User Country");
        if (this.appConfig.c0() && helloIotCloudResponse != null) {
            if (helloIotCloudResponse.getAccount() == null) {
                Z0(zd0.b.f(), V0(), true);
                return;
            }
            String strB = TextUtils.isEmpty(helloIotCloudResponse.getAccount().getCountry()) ? this.accountSettingPersistence.b() : "";
            String strV0 = TextUtils.isEmpty(helloIotCloudResponse.getAccount().getLocale()) ? V0() : "";
            if (TextUtils.isEmpty(strB) && TextUtils.isEmpty(strV0)) {
                return;
            }
            Z0(strB, strV0, false);
        }
    }

    private final void b1(UserContextImpl userContextImpl) {
        Location locationU;
        try {
            if (!this.locationServicesProvider.k() || (locationU = this.locationServicesProvider.u()) == null) {
                return;
            }
            Geolocation geolocation = new Geolocation();
            geolocation.setLat(Double.valueOf(locationU.getLatitude()));
            geolocation.setLng(Double.valueOf(locationU.getLongitude()));
            userContextImpl.setGeolocation(geolocation);
        } catch (Exception e11) {
            r.c(f21875t, "Failed to get location", e11);
        }
    }

    public final Object Q0(boolean z11, kotlin.coroutines.c<? super IOTResponse<?>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloud$2(this, z11, null), cVar);
    }

    public final p000do.b<IOTResponse<?>> R0(boolean checkAppForceUpdate) {
        return io.b.b(M0(), null, null, new HelloIOTCloudandAccountSettingInteractor$doHelloIOTCloudCompat$1(this, checkAppForceUpdate, null), 3, null);
    }

    private final void P0(com.google.gson.j jVar) {
    }
}
