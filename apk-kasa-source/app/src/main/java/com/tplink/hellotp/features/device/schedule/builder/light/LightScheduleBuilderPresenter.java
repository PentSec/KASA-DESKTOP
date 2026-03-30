package com.tplink.hellotp.features.device.schedule.builder.light;

import com.tplink.hellotp.data.lightingeffects.b;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import oe.c;

/* JADX INFO: compiled from: LightScheduleBuilderPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0012\u001a\u00020\r\u0012\u0006\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J&\u0010\f\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/LightScheduleBuilderPresenter;", "Loe/c;", "Lcom/tplinkra/iot/devices/common/Schedule;", "schedule", "Lpf0/j;", "N8", "(Lcom/tplinkra/iot/devices/common/Schedule;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "action", "r7", "r0", "Lzd0/a;", "e", "Lzd0/a;", "getAppConfig", "()Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "f", "Lcom/tplink/hellotp/data/lightingeffects/b;", "getLightingEffectsRepository", "()Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightScheduleBuilderPresenter extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f15527i;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final b lightingEffectsRepository;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.schedule.builder.light.LightScheduleBuilderPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightScheduleBuilderPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/LightScheduleBuilderPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return LightScheduleBuilderPresenter.f15527i;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = LightScheduleBuilderPresenter.class.getSimpleName();
        j.g(simpleName, "LightScheduleBuilderPres…er::class.java.simpleName");
        f15527i = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightScheduleBuilderPresenter(zd0.a appConfig, b lightingEffectsRepository) {
        super(appConfig);
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        lightingEffectsRepository.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N8(com.tplinkra.iot.devices.common.Schedule r10, kotlin.coroutines.c<? super pf0.j> r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.schedule.builder.light.LightScheduleBuilderPresenter.N8(com.tplinkra.iot.devices.common.Schedule, kotlin.coroutines.c):java.lang.Object");
    }

    @Override // oe.c, oe.a
    public void r0(DeviceContext deviceContext, Schedule schedule, String str) {
        l.d(this, null, null, new LightScheduleBuilderPresenter$editRule$1(this, schedule, deviceContext, str, null), 3, null);
    }

    @Override // oe.c, oe.a
    public void r7(DeviceContext deviceContext, Schedule schedule, String str) {
        l.d(this, null, null, new LightScheduleBuilderPresenter$addRule$1(this, schedule, deviceContext, str, null), 3, null);
    }
}
