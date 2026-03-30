package i8;

import com.tplink.hellotp.data.appsetting.GlobalSiren;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;
import p000do.b;

/* JADX INFO: compiled from: GlobalSirenSettingRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\n\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\bJ\u0018\u0010\u000e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b2\u0006\u0010\r\u001a\u00020\fR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Li8/a;", "Ll8/a;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Lcom/tplink/hellotp/util/cache/CachePolicy$Type;", "cachePolicyType", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "O0", "N0", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "P0", "Lcom/tplink/hellotp/data/appsetting/a;", "l", "Lcom/tplink/hellotp/data/appsetting/a;", "appSettingRepository", "<init>", "(Lcom/tplink/hellotp/data/appsetting/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends l8.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.appsetting.a appSettingRepository;

    public a(com.tplink.hellotp.data.appsetting.a appSettingRepository) {
        j.h(appSettingRepository, "appSettingRepository");
        this.appSettingRepository = appSettingRepository;
    }

    public final b<IOTResponse<?>> N0() {
        return this.appSettingRepository.T("globalSiren", CachePolicy.Type.NETWORK_ONLY);
    }

    public final b<IOTResponse<?>> O0(CachePolicy.Type cachePolicyType) {
        j.h(cachePolicyType, "cachePolicyType");
        return this.appSettingRepository.T("globalSiren", cachePolicyType);
    }

    public final b<IOTResponse<?>> P0(boolean enabled) {
        AppSetting appSetting = new AppSetting();
        appSetting.setKey("globalSiren");
        appSetting.setSettings(JsonUtils.q(new GlobalSiren(enabled)));
        return this.appSettingRepository.y0(appSetting);
    }

    @Override // l8.a, l8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.appSettingRepository.c(scope);
    }
}
