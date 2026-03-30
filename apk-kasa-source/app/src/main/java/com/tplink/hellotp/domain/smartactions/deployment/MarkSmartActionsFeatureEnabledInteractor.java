package com.tplink.hellotp.domain.smartactions.deployment;

import androidx.annotation.Keep;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.tplink.hellotp.data.appsetting.b;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.util.IOTUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import td0.c;
import v8.a;

/* JADX INFO: compiled from: MarkSmartActionsFeatureEnabledInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0017\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0003J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0016\u0010\u000b\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002J\b\u0010\f\u001a\u00020\u0006H\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0012\u0010\u0010\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001f"}, d2 = {"Lcom/tplink/hellotp/domain/smartactions/deployment/MarkSmartActionsFeatureEnabledInteractor;", "Lv8/a;", "", "O0", "Lcom/google/gson/j;", "cloudConfig", "Lpf0/j;", "R0", "", "", "supportedDeviceModels", "S0", "P0", "Lkotlinx/coroutines/j0;", "scope", "c", "Q0", "Lcom/tplink/hellotp/data/appsetting/a;", "l", "Lcom/tplink/hellotp/data/appsetting/a;", "appSettingRepository", "Lcom/tplink/hellotp/model/AppManager;", "m", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "<init>", "(Lcom/tplink/hellotp/data/appsetting/a;Lcom/tplink/hellotp/model/AppManager;)V", "n", "a", "IncrementalRollout", "SmartActions", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MarkSmartActionsFeatureEnabledInteractor extends a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f11421o;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.appsetting.a appSettingRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final AppManager appManager;

    /* JADX INFO: compiled from: MarkSmartActionsFeatureEnabledInteractor.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/domain/smartactions/deployment/MarkSmartActionsFeatureEnabledInteractor$IncrementalRollout;", "", "deviceModels", "", "", "(Ljava/util/List;)V", "getDeviceModels", "()Ljava/util/List;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @VisibleForTesting(otherwise = 2)
    public static final class IncrementalRollout {
        private final List<String> deviceModels;

        public IncrementalRollout(List<String> list) {
            this.deviceModels = list;
        }

        public final List<String> getDeviceModels() {
            return this.deviceModels;
        }
    }

    /* JADX INFO: compiled from: MarkSmartActionsFeatureEnabledInteractor.kt */
    @Keep
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/hellotp/domain/smartactions/deployment/MarkSmartActionsFeatureEnabledInteractor$SmartActions;", "", "incrementalRollout", "Lcom/tplink/hellotp/domain/smartactions/deployment/MarkSmartActionsFeatureEnabledInteractor$IncrementalRollout;", "(Lcom/tplink/hellotp/domain/smartactions/deployment/MarkSmartActionsFeatureEnabledInteractor$IncrementalRollout;)V", "getIncrementalRollout", "()Lcom/tplink/hellotp/domain/smartactions/deployment/MarkSmartActionsFeatureEnabledInteractor$IncrementalRollout;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    @VisibleForTesting(otherwise = 2)
    public static final class SmartActions {
        private final IncrementalRollout incrementalRollout;

        public SmartActions(IncrementalRollout incrementalRollout) {
            this.incrementalRollout = incrementalRollout;
        }

        public final IncrementalRollout getIncrementalRollout() {
            return this.incrementalRollout;
        }
    }

    static {
        String simpleName = MarkSmartActionsFeatureEnabledInteractor.class.getSimpleName();
        j.g(simpleName, "MarkSmartActionsFeatureE…or::class.java.simpleName");
        f11421o = simpleName;
    }

    public MarkSmartActionsFeatureEnabledInteractor(com.tplink.hellotp.data.appsetting.a appSettingRepository, AppManager appManager) {
        j.h(appSettingRepository, "appSettingRepository");
        j.h(appManager, "appManager");
        this.appSettingRepository = appSettingRepository;
        this.appManager = appManager;
    }

    @WorkerThread
    private final boolean O0() throws ExecutionException, InterruptedException {
        IOTResponse<?> iotResponse = this.appSettingRepository.get("smartActions").get();
        if (!IOTUtils.Q(iotResponse)) {
            return false;
        }
        j.g(iotResponse, "iotResponse");
        com.tplink.hellotp.data.appsetting.SmartActions smartActions = (com.tplink.hellotp.data.appsetting.SmartActions) b.b(iotResponse, com.tplink.hellotp.data.appsetting.SmartActions.class);
        return smartActions != null && smartActions.getEnabled();
    }

    private final void P0() {
        com.tplink.hellotp.data.appsetting.SmartActions smartActions = new com.tplink.hellotp.data.appsetting.SmartActions(true);
        AppSetting appSetting = new AppSetting();
        appSetting.setKey("smartActions");
        appSetting.setSettings(JsonUtils.q(smartActions));
        this.appSettingRepository.F(appSetting);
    }

    private final void R0(com.google.gson.j jVar) {
        SmartActions smartActionsConfig;
        if (!jVar.v("smartActions")) {
            P0();
            return;
        }
        com.google.gson.j jVarU = jVar.u("smartActions");
        boolean z11 = false;
        if (jVarU != null && (smartActionsConfig = (SmartActions) JsonUtils.b(jVarU, SmartActions.class)) != null) {
            j.g(smartActionsConfig, "smartActionsConfig");
            IncrementalRollout incrementalRollout = smartActionsConfig.getIncrementalRollout();
            if ((incrementalRollout != null ? incrementalRollout.getDeviceModels() : null) == null || smartActionsConfig.getIncrementalRollout().getDeviceModels().isEmpty() || S0(smartActionsConfig.getIncrementalRollout().getDeviceModels())) {
                z11 = true;
            }
        }
        if (z11) {
            P0();
        }
    }

    private final boolean S0(List<String> supportedDeviceModels) {
        List<DeviceContext> savedDevices = this.appManager.getSavedDevices();
        if (savedDevices == null || savedDevices.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : savedDevices) {
            if (CollectionsKt___CollectionsKt.I(supportedDeviceModels, c.u(((DeviceContext) obj).getModel()))) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    @WorkerThread
    public final void Q0(com.google.gson.j jVar) {
        if (jVar == null) {
            return;
        }
        try {
            if (O0()) {
                return;
            }
            R0(jVar);
        } catch (InterruptedException e11) {
            r.b(f11421o, r.d(e11));
        } catch (ExecutionException e12) {
            r.b(f11421o, r.d(e12));
        }
    }

    @Override // v8.a, v8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.appSettingRepository.c(scope);
    }
}
