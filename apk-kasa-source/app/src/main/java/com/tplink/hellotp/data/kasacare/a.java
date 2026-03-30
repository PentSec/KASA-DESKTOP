package com.tplink.hellotp.data.kasacare;

import com.tplink.hellotp.data.appsetting.KasaCareFreeOfferingPopup;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaCareFreeOfferingPopupSettingRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006J\u0018\u0010\r\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\f\u001a\u00020\u000bR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/data/kasacare/a;", "Ll8/a;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "N0", "", "isShown", "O0", "Lcom/tplink/hellotp/data/appsetting/a;", "l", "Lcom/tplink/hellotp/data/appsetting/a;", "appSettingRepository", "<init>", "(Lcom/tplink/hellotp/data/appsetting/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends l8.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.appsetting.a appSettingRepository;

    public a(com.tplink.hellotp.data.appsetting.a appSettingRepository) {
        j.h(appSettingRepository, "appSettingRepository");
        this.appSettingRepository = appSettingRepository;
    }

    public final p000do.b<IOTResponse<?>> N0(CachePolicy.Type cachePolicyType) {
        j.h(cachePolicyType, "cachePolicyType");
        return this.appSettingRepository.T("freeOfferingPopup", cachePolicyType);
    }

    public final p000do.b<IOTResponse<?>> O0(boolean isShown) {
        AppSetting appSetting = new AppSetting();
        appSetting.setKey("freeOfferingPopup");
        appSetting.setSettings(JsonUtils.q(new KasaCareFreeOfferingPopup(isShown)));
        return this.appSettingRepository.y0(appSetting);
    }

    @Override // l8.a, l8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.appSettingRepository.c(scope);
    }
}
