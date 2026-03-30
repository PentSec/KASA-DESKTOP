package ul;

import com.tplink.hellotp.data.appsetting.PromotionLastViewed;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.appsetting.model.AppSetting;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.iot.IOTResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.j0;

/* JADX INFO: compiled from: KasaPromotionsAppSettingRepository.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0013\u001a\u00020\u0010\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u0018\u0010\u000f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00062\u0006\u0010\n\u001a\u00020\tR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lul/c;", "Ll8/a;", "Lkotlinx/coroutines/j0;", "scope", "Lpf0/j;", "c", "Ldo/b;", "Lcom/tplinkra/iot/IOTResponse;", "N0", "", "lastViewed", "O0", "Lul/a;", "kasaAppPromotionData", "P0", "Q0", "Lcom/tplink/hellotp/data/appsetting/a;", "l", "Lcom/tplink/hellotp/data/appsetting/a;", "appSettingRepository", "Lul/b;", "m", "Lul/b;", "appPromotionDataPersistence", "<init>", "(Lcom/tplink/hellotp/data/appsetting/a;Lul/b;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c extends l8.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.appsetting.a appSettingRepository;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private b appPromotionDataPersistence;

    public c(com.tplink.hellotp.data.appsetting.a appSettingRepository, b appPromotionDataPersistence) {
        j.h(appSettingRepository, "appSettingRepository");
        j.h(appPromotionDataPersistence, "appPromotionDataPersistence");
        this.appSettingRepository = appSettingRepository;
        this.appPromotionDataPersistence = appPromotionDataPersistence;
    }

    public final p000do.b<IOTResponse<?>> N0() {
        return this.appSettingRepository.T("promotions.v1", CachePolicy.Type.NETWORK_ONLY);
    }

    public final void O0(long j11) {
        this.appPromotionDataPersistence.d(b.f90932d, Long.valueOf(j11));
    }

    public final void P0(a kasaAppPromotionData) {
        j.h(kasaAppPromotionData, "kasaAppPromotionData");
        if (kasaAppPromotionData.a() == null || kasaAppPromotionData.b() == null) {
            return;
        }
        this.appPromotionDataPersistence.d(b.f90930b, kasaAppPromotionData.a());
        this.appPromotionDataPersistence.d(b.f90931c, kasaAppPromotionData.b());
    }

    public final p000do.b<IOTResponse<?>> Q0(long lastViewed) {
        AppSetting appSetting = new AppSetting();
        appSetting.setKey("promotions.v1");
        appSetting.setSettings(JsonUtils.q(new PromotionLastViewed(lastViewed)));
        this.appPromotionDataPersistence.d(b.f90932d, Long.valueOf(lastViewed));
        return this.appSettingRepository.y0(appSetting);
    }

    @Override // l8.a, l8.b, io.a
    public void c(j0 scope) {
        j.h(scope, "scope");
        super.c(scope);
        this.appSettingRepository.c(scope);
    }
}
