package com.tplink.hellotp.features.lightingeffects.createedit.colorpainting;

import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.domain.lightingeffects.createedit.CustomEffectViewModelData;
import com.tplink.hellotp.domain.lightingeffects.createedit.c;
import com.tplink.hellotp.features.device.e;
import com.tplink.hellotp.features.lightingeffects.createedit.CreateEditSharedViewModel;
import com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter;
import com.tplink.hellotp.features.lightingeffects.createedit.base.e;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplink.hellotp.util.r;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import com.tplinkra.iot.events.EventConstants;
import com.tplinkra.lightingeffects.model.AbstractLightingEffect;
import com.tplinkra.lightingeffects.model.ExpansionStrategy;
import com.tplinkra.lightingeffects.model.LightingEffectMeta;
import com.tplinkra.lightingeffects.model.Segment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;
import org.simpleframework.xml.strategy.Name;
import pf0.f;

/* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 i2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001jBq\u0012\u0006\u00101\u001a\u00020.\u0012\u0006\u00105\u001a\u000202\u0012\u0006\u00109\u001a\u000206\u0012\u0006\u0010=\u001a\u00020:\u0012\u0006\u0010A\u001a\u00020>\u0012\u0006\u0010E\u001a\u00020B\u0012\u0006\u0010I\u001a\u00020F\u0012\u0006\u0010M\u001a\u00020J\u0012\u0006\u0010P\u001a\u00020\u001a\u0012\u0006\u0010T\u001a\u00020Q\u0012\u0006\u0010'\u001a\u00020U\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\\\u001a\u00020\u000f¢\u0006\u0004\bg\u0010hJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\bH\u0002J8\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002J'\u0010\u001b\u001a\u00020\u001a2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u001e\u0010!\u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010 \u001a\u00020\u000fH\u0002J#\u0010#\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001a\u0010%\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J\"\u0010(\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J(\u0010*\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\u0015H\u0016J*\u0010+\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016J2\u0010-\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010'\u001a\u00020&2\u0006\u0010,\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0015H\u0016R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010'\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\\\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u001b\u0010f\u001a\u00020a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006k"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/CreateEditColorPaintingEffectPresenter;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/base/CreateEditCustomEffectCommonPresenter;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/b;", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/a;", "Lpf0/j;", "d9", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", "effect", "", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "W8", "", Name.LENGTH, "Lcom/tplinkra/iot/devices/common/LightState;", "c9", MigrationParams.Trait.LIGHTING_EFFECT, "Z8", "start", "lightStates", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "V8", "Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;", "editMode", "", "g9", "(Lcom/tplinkra/lightingeffects/model/AbstractLightingEffect;ZLkotlin/coroutines/c;)Ljava/lang/Object;", "effectId", "e9", "colorSegments", "paintToolValue", "a9", "colorPaintingSegment", "f9", "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;Lkotlin/coroutines/c;)Ljava/lang/Object;", "a5", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "viewModelData", "q0", "force", "s1", "S6", "defaultPaintValue", "b3", "Lzd0/a;", "k", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/data/lightingeffects/b;", "o", "Lcom/tplink/hellotp/data/lightingeffects/b;", "lightingEffectsRepository", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/b;", "p", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/b;", "previewColorPaintingEffectInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/c;", "q", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/c;", "saveColorPaintingEffectInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "r", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;", "sanitizeEffectNameInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "s", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;", "syncDeviceEffectsInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "v", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;", "lightingEffectUsageInteractor", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/a;", "w", "Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/a;", "compareColorPaintingSegmentsInteractor", "x", "Ljava/lang/String;", "defaultName", "Lcom/tplink/hellotp/features/device/e;", "y", "Lcom/tplink/hellotp/features/device/e;", "rateLimiter", "Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", "z", "Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/tplinkra/iot/devices/DeviceContext;", "B", "Lcom/tplinkra/iot/devices/common/LightState;", "paintTool", "Lkotlinx/coroutines/sync/b;", "H", "Lkotlinx/coroutines/sync/b;", "previewMutex", "Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "I", "Lpf0/f;", "b9", "()Lcom/tplinkra/iot/devices/lightingeffects/DeviceLightingEffectsHelper;", "deviceLightingEffectsHelper", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/data/lightingeffects/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/c;Lcom/tplink/hellotp/domain/lightingeffects/createedit/c;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/b;Lcom/tplink/hellotp/domain/lightingeffects/createedit/syncdevice/a;Lcom/tplink/hellotp/domain/lightingeffects/createedit/colorpainting/a;Ljava/lang/String;Lcom/tplink/hellotp/features/device/e;Lcom/tplink/hellotp/features/lightingeffects/createedit/CreateEditSharedViewModel;Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;)V", "L", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CreateEditColorPaintingEffectPresenter extends CreateEditCustomEffectCommonPresenter<b> implements a {

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String M;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final LightState paintTool;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final kotlinx.coroutines.sync.b previewMutex;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final f deviceLightingEffectsHelper;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b previewColorPaintingEffectInteractor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c saveColorPaintingEffectInteractor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.c sanitizeEffectNameInteractor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a compareColorPaintingSegmentsInteractor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final String defaultName;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final e rateLimiter;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final CreateEditSharedViewModel viewModelData;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreateEditColorPaintingEffectPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/CreateEditColorPaintingEffectPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "DEFAULT_STRIP_LENGTH", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return CreateEditColorPaintingEffectPresenter.M;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CreateEditColorPaintingEffectPresenter.class.getSimpleName();
        j.g(simpleName, "CreateEditColorPaintingE…er::class.java.simpleName");
        M = simpleName;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateEditColorPaintingEffectPresenter(zd0.a appConfig, com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository, com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.b previewColorPaintingEffectInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.c saveColorPaintingEffectInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.c sanitizeEffectNameInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.b syncDeviceEffectsInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.syncdevice.a lightingEffectUsageInteractor, com.tplink.hellotp.domain.lightingeffects.createedit.colorpainting.a compareColorPaintingSegmentsInteractor, String defaultName, e rateLimiter, CreateEditSharedViewModel viewModelData, DeviceContext deviceContext, LightState paintTool) {
        super(appConfig, lightingEffectsRepository, lightingEffectUsageInteractor, syncDeviceEffectsInteractor);
        j.h(appConfig, "appConfig");
        j.h(lightingEffectsRepository, "lightingEffectsRepository");
        j.h(previewColorPaintingEffectInteractor, "previewColorPaintingEffectInteractor");
        j.h(saveColorPaintingEffectInteractor, "saveColorPaintingEffectInteractor");
        j.h(sanitizeEffectNameInteractor, "sanitizeEffectNameInteractor");
        j.h(syncDeviceEffectsInteractor, "syncDeviceEffectsInteractor");
        j.h(lightingEffectUsageInteractor, "lightingEffectUsageInteractor");
        j.h(compareColorPaintingSegmentsInteractor, "compareColorPaintingSegmentsInteractor");
        j.h(defaultName, "defaultName");
        j.h(rateLimiter, "rateLimiter");
        j.h(viewModelData, "viewModelData");
        j.h(paintTool, "paintTool");
        this.appConfig = appConfig;
        this.lightingEffectsRepository = lightingEffectsRepository;
        this.previewColorPaintingEffectInteractor = previewColorPaintingEffectInteractor;
        this.saveColorPaintingEffectInteractor = saveColorPaintingEffectInteractor;
        this.sanitizeEffectNameInteractor = sanitizeEffectNameInteractor;
        this.syncDeviceEffectsInteractor = syncDeviceEffectsInteractor;
        this.lightingEffectUsageInteractor = lightingEffectUsageInteractor;
        this.compareColorPaintingSegmentsInteractor = compareColorPaintingSegmentsInteractor;
        this.defaultName = defaultName;
        this.rateLimiter = rateLimiter;
        this.viewModelData = viewModelData;
        this.deviceContext = deviceContext;
        this.paintTool = paintTool;
        this.previewMutex = kotlinx.coroutines.sync.c.b(false, 1, null);
        this.deviceLightingEffectsHelper = kotlin.b.b(new yf0.a<DeviceLightingEffectsHelper>() { // from class: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter$deviceLightingEffectsHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final DeviceLightingEffectsHelper invoke() {
                return new DeviceLightingEffectsHelper();
            }
        });
        lightingEffectsRepository.c(this);
        previewColorPaintingEffectInteractor.c(this);
        saveColorPaintingEffectInteractor.c(this);
        sanitizeEffectNameInteractor.c(this);
        syncDeviceEffectsInteractor.c(this);
        lightingEffectUsageInteractor.c(this);
        compareColorPaintingSegmentsInteractor.c(this);
    }

    private final List<ColorPaintingSegment> V8(int start, int length, List<? extends LightState> lightStates, boolean enabled) {
        ArrayList arrayList = new ArrayList();
        while (start < length) {
            LightState lightState = lightStates.get(start);
            lightState.setStartIndex(Integer.valueOf(start));
            lightState.setEndIndex(Integer.valueOf(start));
            arrayList.add(new ColorPaintingSegment(lightState, start, enabled));
            start++;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ColorPaintingSegment> W8(DeviceContext deviceContext, DeviceLightingEffect effect) {
        List<Segment> segments;
        LightDeviceState lightDeviceState = (LightDeviceState) td0.b.e(deviceContext, LightDeviceState.class);
        Integer length = lightDeviceState != null ? lightDeviceState.getLength() : null;
        int iIntValue = length == null ? 8 : length.intValue();
        int size = (effect == null || (segments = effect.getSegments()) == null) ? 0 : segments.size();
        List<LightState> listC9 = c9(Math.max(iIntValue, size), effect);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(X8(this, 0, iIntValue, listC9, false, 8, null));
        if (iIntValue < size) {
            arrayList.addAll(V8(iIntValue, size, listC9, false));
        }
        return arrayList;
    }

    static /* synthetic */ List X8(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, int i11, int i12, List list, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            z11 = true;
        }
        return createEditColorPaintingEffectPresenter.V8(i11, i12, list, z11);
    }

    static /* synthetic */ List Y8(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, DeviceContext deviceContext, DeviceLightingEffect deviceLightingEffect, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            deviceLightingEffect = null;
        }
        return createEditColorPaintingEffectPresenter.W8(deviceContext, deviceLightingEffect);
    }

    private final DeviceLightingEffect Z8(int length, DeviceLightingEffect lightingEffect) {
        return com.tplink.hellotp.domain.lightingeffects.c.r(com.tplink.hellotp.domain.lightingeffects.c.f(lightingEffect, length, ExpansionStrategy.REPEAT));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a9(List<ColorPaintingSegment> colorSegments, LightState paintToolValue) {
        Integer brightness;
        Object next;
        LightState lightState;
        Iterator<T> it = colorSegments.iterator();
        while (true) {
            brightness = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((ColorPaintingSegment) next).f()) {
                break;
            }
        }
        ColorPaintingSegment colorPaintingSegment = (ColorPaintingSegment) next;
        if (colorPaintingSegment != null && (lightState = colorPaintingSegment.getLightState()) != null) {
            brightness = lightState.getBrightness();
        }
        if (brightness != null) {
            return brightness.intValue();
        }
        Integer brightness2 = paintToolValue.getBrightness();
        j.g(brightness2, "paintToolValue.brightness");
        return brightness2.intValue();
    }

    private final DeviceLightingEffectsHelper b9() {
        return (DeviceLightingEffectsHelper) this.deviceLightingEffectsHelper.getValue();
    }

    private final List<LightState> c9(int length, DeviceLightingEffect effect) {
        ArrayList arrayList = new ArrayList();
        if (effect != null) {
            if (length > effect.getSegments().size()) {
                Z8(length, effect);
            }
            List<LightState> lightStates = b9().convertFromStaticEffect(effect).getLightStates();
            j.g(lightStates, "lightStateGroup.lightStates");
            return lightStates;
        }
        for (int i11 = 0; i11 < length; i11++) {
            LightState ls2 = LightState.builder().hue(this.paintTool.getHue()).saturation(this.paintTool.getSaturation()).brightness(this.paintTool.getBrightness()).relayState(this.paintTool.getRelayState()).build();
            j.g(ls2, "ls");
            arrayList.add(ls2);
        }
        return arrayList;
    }

    private final void d9() {
        l.d(this, null, null, new CreateEditColorPaintingEffectPresenter$loadEffectForCreation$1(this, null), 3, null);
    }

    private final void e9(String str) {
        l.d(this, null, null, new CreateEditColorPaintingEffectPresenter$loadEffectForEdit$1(this, str, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.tplinkra.iot.devices.DeviceContext, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [kotlinx.coroutines.sync.b] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2, types: [kotlinx.coroutines.sync.b] */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.tplinkra.iot.devices.DeviceContext, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [com.tplinkra.iot.devices.DeviceContext] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.hellotp.features.device.e] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f9(com.tplinkra.iot.devices.DeviceContext r11, com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment r12, kotlin.coroutines.c<? super pf0.j> r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.CreateEditColorPaintingEffectPresenter.f9(com.tplinkra.iot.devices.DeviceContext, com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment, kotlin.coroutines.c):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g9(AbstractLightingEffect abstractLightingEffect, boolean z11, kotlin.coroutines.c<? super String> cVar) {
        LightingEffectMeta meta;
        if (!z11) {
            return c.a.a(this.sanitizeEffectNameInteractor, null, this.defaultName, cVar, 1, null);
        }
        String alias = (abstractLightingEffect == null || (meta = abstractLightingEffect.getMeta()) == null) ? null : meta.getAlias();
        return alias == null ? "" : alias;
    }

    static /* synthetic */ Object h9(CreateEditColorPaintingEffectPresenter createEditColorPaintingEffectPresenter, AbstractLightingEffect abstractLightingEffect, boolean z11, kotlin.coroutines.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            abstractLightingEffect = null;
        }
        return createEditColorPaintingEffectPresenter.g9(abstractLightingEffect, z11, cVar);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter, com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void S6(DeviceContext deviceContext, String str, CustomEffectViewModelData viewModelData, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(viewModelData, "viewModelData");
        l.d(this, null, null, new CreateEditColorPaintingEffectPresenter$previewEffect$2(str, viewModelData, deviceContext, this, z11, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter, com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void a5(String str, boolean z11) {
        pf0.j jVar;
        if (!z11) {
            d9();
            return;
        }
        if (str != null) {
            e9(str);
            jVar = pf0.j.f86523a;
        } else {
            jVar = null;
        }
        if (jVar == null) {
            r.g(M, "Trying to edit a effect with no id");
        }
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.a
    public void b3(DeviceContext deviceContext, String str, CustomEffectViewModelData viewModelData, LightState defaultPaintValue, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(viewModelData, "viewModelData");
        j.h(defaultPaintValue, "defaultPaintValue");
        l.d(this, null, null, new CreateEditColorPaintingEffectPresenter$checkUnsavedEffect$1(deviceContext, viewModelData, this, str, defaultPaintValue, z11, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.base.CreateEditCustomEffectCommonPresenter, com.tplink.hellotp.features.lightingeffects.createedit.base.a
    public void q0(String str, CustomEffectViewModelData viewModelData, boolean z11) {
        j.h(viewModelData, "viewModelData");
        b bVar = (b) B8();
        if (bVar != null) {
            bVar.X3(new e.LoadingState(true));
        }
        l.d(this, null, null, new CreateEditColorPaintingEffectPresenter$saveEffect$1(this, str, viewModelData, z11, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.a
    public void s1(DeviceContext deviceContext, ColorPaintingSegment colorPaintingSegment, LightState paintToolValue, boolean z11) {
        j.h(deviceContext, "deviceContext");
        j.h(colorPaintingSegment, "colorPaintingSegment");
        j.h(paintToolValue, "paintToolValue");
        l.d(this, null, null, new CreateEditColorPaintingEffectPresenter$previewEffect$1(colorPaintingSegment, paintToolValue, z11, this, deviceContext, null), 3, null);
    }
}
