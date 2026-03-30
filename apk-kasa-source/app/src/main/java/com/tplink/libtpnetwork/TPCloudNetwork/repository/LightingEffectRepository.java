package com.tplink.libtpnetwork.TPCloudNetwork.repository;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.cloud.bean.common.PageListResult;
import com.tplink.iot.cloud.bean.thing.params.ThingLightingEffectParams;
import com.tplink.iot.cloud.repository.AbstractIoTCloudRepository;
import com.tplink.libiotcloud.bean.ThingListPageParams;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: LightingEffectRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 Y2\u00020\u0001:\u0001ZB\u000f\u0012\u0006\u0010V\u001a\u00020U¢\u0006\u0004\bW\u0010XJ\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002J\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u0006J\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00030\u0002J\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u000e\u001a\u00020\u0006J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0006J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00022\u0006\u0010\u0007\u001a\u00020\u0006J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0013\u001a\u00020\fJ\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00022\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000e\u001a\u00020\u0006J\u001c\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002J\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0002JB\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00030\u00022\u0006\u0010\u0019\u001a\u00020\u00182$\u0010\u001f\u001a \u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0018\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001e0\u00020\u001dH\u0002J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00022\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\"H\u0002J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00022\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\"H\u0002J\u0018\u0010&\u001a\u00020\u00162\u0006\u0010!\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u0006H\u0002J>\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001e0\u00022\u0006\u0010!\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020+H\u0002J>\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001e0\u00022\u0006\u0010!\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020+H\u0002J>\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u001e0\u00022\u0006\u0010!\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u00062\u0006\u0010,\u001a\u00020+H\u0002J\u000e\u00100\u001a\u0004\u0018\u00010\u0004*\u00020\u001aH\u0002J\u000e\u00101\u001a\u0004\u0018\u00010\f*\u00020\u001aH\u0002J\u000e\u00102\u001a\u0004\u0018\u00010\u0011*\u00020\u001aH\u0002J\u0018\u00103\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002J\u0018\u00104\u001a\b\u0012\u0004\u0012\u00020\f0\u0003*\b\u0012\u0004\u0012\u00020\f0\u0003H\u0002R\u001c\u00109\u001a\n 6*\u0004\u0018\u000105058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R \u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\"\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00030>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R%\u0010G\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00030B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR \u0010I\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010<R\"\u0010K\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010@R%\u0010N\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030B8\u0006¢\u0006\f\n\u0004\bL\u0010D\u001a\u0004\bM\u0010FR\u0016\u0010R\u001a\u00020O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR \u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010<¨\u0006["}, d2 = {"Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "Lcom/tplink/iot/cloud/repository/AbstractIoTCloudRepository;", "Lze0/q;", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "x0", "", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "r0", "v0", "predefinedEffectName", "w0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "o0", "effectId", "j0", "n0", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffectTemplate;", "A0", "effect", "U", "M0", "Lze0/a;", "a0", "Lcom/tplink/libiotcloud/bean/ThingListPageParams;", "params", "Lcom/google/gson/h;", "i0", "f0", "Lkotlin/Function2;", "Lcom/tplink/iot/cloud/bean/common/PageListResult;", StreamControlType.REQUEST, "g0", "url", "Lcom/tplink/iot/cloud/bean/thing/params/ThingLightingEffectParams;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "N0", "id", "b0", "", "page", "pageSize", "effectIds", "", "versions", "E0", "G0", "F0", "K0", "J0", "L0", "I0", "H0", "Lyp/p;", "kotlin.jvm.PlatformType", "j", "Lyp/p;", "mThingApi", "", "k", "Ljava/util/Map;", "mCustomizedEffectMap", "Landroidx/lifecycle/MutableLiveData;", "l", "Landroidx/lifecycle/MutableLiveData;", "mCustomizedEffectListLiveData", "Landroidx/lifecycle/LiveData;", "m", "Landroidx/lifecycle/LiveData;", "q0", "()Landroidx/lifecycle/LiveData;", "customizedEffectListLiveData", "n", "mPredefinedEffectMap", "o", "mPredefinedEffectListLiveData", "p", "z0", "predefinedEffectListLiveData", "", "q", "Z", "mHasLoadedAllPredefinedEffect", "r", "mPredefinedEffectTemplateMap", "Lzp/a;", "accountContext", "<init>", "(Lzp/a;)V", "s", "a", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectRepository extends AbstractIoTCloudRepository {

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f70672t = {1, 2};

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final yp.p mThingApi;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final Map<String, CustomizedEffect> mCustomizedEffectMap;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<CustomizedEffect>> mCustomizedEffectListLiveData;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<CustomizedEffect>> customizedEffectListLiveData;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final Map<String, PredefinedEffect> mPredefinedEffectMap;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<PredefinedEffect>> mPredefinedEffectListLiveData;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final LiveData<List<PredefinedEffect>> predefinedEffectListLiveData;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mHasLoadedAllPredefinedEffect;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final Map<String, PredefinedEffectTemplate> mPredefinedEffectTemplateMap;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightingEffectRepository.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository$a;", "", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "", "byteLen", "a", "CLOUD_ERROR_CODE_RETRY", "I", "CLOUD_ERROR_MSG_RETRY", "Ljava/lang/String;", "DEFAULT_PAGE_SIZE", "", "ENABLE_LOG", "Z", "LIGHTING_EFFECT_NAME_MAX_LENGTH", "", "LightingEffectVersions", "[I", "TAG", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ String b(Companion companion, String str, int i11, int i12, Object obj) {
            if ((i12 & 2) != 0) {
                i11 = 32;
            }
            return companion.a(str, i11);
        }

        public final String a(String name, int byteLen) {
            kotlin.jvm.internal.j.h(name, "name");
            byte[] bytes = name.getBytes(kotlin.text.d.UTF_8);
            kotlin.jvm.internal.j.g(bytes, "this as java.lang.String).getBytes(charset)");
            if (bytes.length <= byteLen) {
                return name;
            }
            while (-1 < byteLen) {
                Charset charset = kotlin.text.d.UTF_8;
                String str = new String(bytes, 0, byteLen, charset);
                byte[] bytes2 = str.getBytes(charset);
                kotlin.jvm.internal.j.g(bytes2, "this as java.lang.String).getBytes(charset)");
                if (bytes2.length == byteLen) {
                    return str;
                }
                byteLen--;
            }
            return name;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return rf0.b.a(((CustomizedEffect) t11).getCreatedOn(), ((CustomizedEffect) t12).getCreatedOn());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            LightingEffectMeta meta = ((PredefinedEffect) t11).getMeta();
            String alias = meta != null ? meta.getAlias() : null;
            LightingEffectMeta meta2 = ((PredefinedEffect) t12).getMeta();
            return rf0.b.a(alias, meta2 != null ? meta2.getAlias() : null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectRepository(zp.a accountContext) {
        super(accountContext);
        kotlin.jvm.internal.j.h(accountContext, "accountContext");
        this.mThingApi = (yp.p) accountContext.p().w1(yp.p.class);
        this.mCustomizedEffectMap = new LinkedHashMap();
        MutableLiveData<List<CustomizedEffect>> mutableLiveData = new MutableLiveData<>();
        this.mCustomizedEffectListLiveData = mutableLiveData;
        this.customizedEffectListLiveData = mutableLiveData;
        this.mPredefinedEffectMap = new LinkedHashMap();
        MutableLiveData<List<PredefinedEffect>> mutableLiveData2 = new MutableLiveData<>();
        this.mPredefinedEffectListLiveData = mutableLiveData2;
        this.predefinedEffectListLiveData = mutableLiveData2;
        this.mPredefinedEffectTemplateMap = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t B0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t C0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<PageListResult<com.google.gson.h>> E0(String url, int page, int pageSize, String effectIds, int[] versions) {
        ze0.q<PageListResult<com.google.gson.h>> qVarR0 = this.mThingApi.e1(url, page, pageSize, effectIds, kotlin.collections.m.B(versions, SSLClient.COMMA, null, null, 0, null, null, 62, null)).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "mThingApi.retrieveCustom…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<PageListResult<com.google.gson.h>> F0(String url, int page, int pageSize, String effectIds, int[] versions) {
        ze0.q<PageListResult<com.google.gson.h>> qVarR0 = this.mThingApi.J(url, page, pageSize, effectIds, kotlin.collections.m.B(versions, SSLClient.COMMA, null, null, 0, null, null, 62, null)).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "mThingApi.retrievePredef…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<PageListResult<com.google.gson.h>> G0(String url, int page, int pageSize, String effectIds, int[] versions) {
        ze0.q<PageListResult<com.google.gson.h>> qVarR0 = this.mThingApi.n1(url, page, pageSize, effectIds, kotlin.collections.m.B(versions, SSLClient.COMMA, null, null, 0, null, null, 62, null)).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "mThingApi.retrievePredef…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<CustomizedEffect> H0(List<? extends CustomizedEffect> list) {
        return CollectionsKt___CollectionsKt.i0(list, new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<PredefinedEffect> I0(List<? extends PredefinedEffect> list) {
        return CollectionsKt___CollectionsKt.i0(list, new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CustomizedEffect J0(com.google.gson.h hVar) {
        String alias;
        try {
            CustomizedEffect customizedEffect = (CustomizedEffect) xc0.b.a(hVar, CustomizedEffect.class);
            String id2 = customizedEffect != null ? customizedEffect.getId() : null;
            if (!(id2 == null || id2.length() == 0)) {
                LightingEffectMeta meta = customizedEffect.getMeta();
                if (meta != null) {
                    LightingEffectMeta meta2 = customizedEffect.getMeta();
                    meta.setAlias((meta2 == null || (alias = meta2.getAlias()) == null) ? null : Companion.b(INSTANCE, alias, 0, 2, null));
                }
                return customizedEffect;
            }
        } catch (Exception e11) {
            qb0.a.f("LightingEffectRepository", "Parse JsonElement to CustomizedEffect Error: " + e11);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PredefinedEffect K0(com.google.gson.h hVar) {
        String alias;
        try {
            PredefinedEffect predefinedEffect = (PredefinedEffect) xc0.b.a(hVar, PredefinedEffect.class);
            String id2 = predefinedEffect != null ? predefinedEffect.getId() : null;
            if (!(id2 == null || id2.length() == 0)) {
                LightingEffectMeta meta = predefinedEffect.getMeta();
                if (meta != null) {
                    LightingEffectMeta meta2 = predefinedEffect.getMeta();
                    meta.setAlias((meta2 == null || (alias = meta2.getAlias()) == null) ? null : Companion.b(INSTANCE, alias, 0, 2, null));
                }
                return predefinedEffect;
            }
        } catch (Exception e11) {
            qb0.a.f("LightingEffectRepository", "Parse JsonElement to PredefinedEffect Error: " + e11);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate L0(com.google.gson.h r4) {
        /*
            r3 = this;
            r0 = 0
            java.lang.Class<com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate> r1 = com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate.class
            java.lang.Object r4 = xc0.b.a(r4, r1)     // Catch: java.lang.Exception -> L20
            com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate r4 = (com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate) r4     // Catch: java.lang.Exception -> L20
            if (r4 == 0) goto L10
            java.lang.String r1 = r4.getPredefinedEffectId()     // Catch: java.lang.Exception -> L20
            goto L11
        L10:
            r1 = r0
        L11:
            if (r1 == 0) goto L1c
            int r1 = r1.length()     // Catch: java.lang.Exception -> L20
            if (r1 != 0) goto L1a
            goto L1c
        L1a:
            r1 = 0
            goto L1d
        L1c:
            r1 = 1
        L1d:
            if (r1 != 0) goto L37
            return r4
        L20:
            r4 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Parse JsonElement to PredefinedEffectTemplate Error: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "LightingEffectRepository"
            qb0.a.f(r1, r4)
        L37:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository.L0(com.google.gson.h):com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<com.google.gson.h> N0(String url, ThingLightingEffectParams effect) {
        ze0.q<com.google.gson.h> qVarR0 = this.mThingApi.m0(url, effect).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "mThingApi.updateCustomiz…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t O0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomizedEffect P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (CustomizedEffect) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.q<com.google.gson.h> V(String url, ThingLightingEffectParams effect) {
        ze0.q<com.google.gson.h> qVarR0 = this.mThingApi.d1(url, effect).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "mThingApi.createCustomiz…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t W(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomizedEffect X(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (CustomizedEffect) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ze0.a b0(String url, String id2) {
        ze0.a aVarG = this.mThingApi.s(url, id2).G(jf0.a.c());
        kotlin.jvm.internal.j.g(aVarG, "mThingApi.deleteCustomiz…scribeOn(Schedulers.io())");
        return aVarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e c0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d0(LightingEffectRepository this$0, String effectId) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(effectId, "$effectId");
        this$0.mCustomizedEffectMap.remove(effectId);
        this$0.mCustomizedEffectListLiveData.postValue(this$0.H0(new ArrayList(this$0.mCustomizedEffectMap.values())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final ze0.q<List<com.google.gson.h>> f0(ThingListPageParams params) {
        return g0(params, new LightingEffectRepository$getAllCustomizedEffectsByPage$1(this));
    }

    private final ze0.q<List<com.google.gson.h>> g0(ThingListPageParams thingListPageParams, yf0.p<? super String, ? super ThingListPageParams, ? extends ze0.q<PageListResult<com.google.gson.h>>> pVar) {
        ArrayList arrayList = new ArrayList();
        ze0.q<String> qVarE = e();
        final LightingEffectRepository$getAllEffectsByPage$1 lightingEffectRepository$getAllEffectsByPage$1 = new LightingEffectRepository$getAllEffectsByPage$1(pVar, thingListPageParams, arrayList);
        ze0.q qVarP = qVarE.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.e
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.h0(lightingEffectRepository$getAllEffectsByPage$1, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarP, "params: ThingListPagePar…          }\n            }");
        return qVarP;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t h0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final ze0.q<List<com.google.gson.h>> i0(ThingListPageParams params) {
        return g0(params, new LightingEffectRepository$getAllPredefinedEffectsByPage$1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t k0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t l0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List p0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t t0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (List) tmp0.invoke(obj);
    }

    public final ze0.q<PredefinedEffectTemplate> A0(final String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        PredefinedEffectTemplate predefinedEffectTemplate = this.mPredefinedEffectTemplateMap.get(predefinedEffectId);
        if (predefinedEffectTemplate != null) {
            ze0.q<PredefinedEffectTemplate> qVarH0 = ze0.q.h0(predefinedEffectTemplate);
            kotlin.jvm.internal.j.g(qVarH0, "{\n            logLightin….just(template)\n        }");
            return qVarH0;
        }
        ze0.q<String> qVarE = e();
        final yf0.l<String, ze0.t<? extends PageListResult<com.google.gson.h>>> lVar = new yf0.l<String, ze0.t<? extends PageListResult<com.google.gson.h>>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffectTemplate$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends PageListResult<com.google.gson.h>> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.F0(it, 0, 10, predefinedEffectId, LightingEffectRepository.f70672t);
            }
        };
        ze0.q<R> qVarP = qVarE.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.i
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.B0(lVar, obj);
            }
        });
        final yf0.l<PageListResult<com.google.gson.h>, ze0.t<? extends PredefinedEffectTemplate>> lVar2 = new yf0.l<PageListResult<com.google.gson.h>, ze0.t<? extends PredefinedEffectTemplate>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffectTemplate$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends PredefinedEffectTemplate> invoke(PageListResult<com.google.gson.h> pageResult) {
                kotlin.jvm.internal.j.h(pageResult, "pageResult");
                List<com.google.gson.h> data = pageResult.getData();
                List<com.google.gson.h> list = data;
                if (list == null || list.isEmpty()) {
                    return ze0.q.L(new Throwable("Null PredefinedEffectTemplate"));
                }
                for (com.google.gson.h t11 : data) {
                    LightingEffectRepository lightingEffectRepository = this.this$0;
                    kotlin.jvm.internal.j.g(t11, "t");
                    PredefinedEffectTemplate predefinedEffectTemplateL0 = lightingEffectRepository.L0(t11);
                    if (predefinedEffectTemplateL0 != null && kotlin.jvm.internal.j.c(predefinedEffectTemplateL0.getPredefinedEffectId(), predefinedEffectId)) {
                        return ze0.q.h0(predefinedEffectTemplateL0);
                    }
                }
                return ze0.q.L(new Throwable("Null PredefinedEffectTemplate"));
            }
        };
        ze0.q qVarP2 = qVarP.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.j
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.C0(lVar2, obj);
            }
        });
        final yf0.l<PredefinedEffectTemplate, pf0.j> lVar3 = new yf0.l<PredefinedEffectTemplate, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffectTemplate$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PredefinedEffectTemplate predefinedEffectTemplate2) {
                invoke2(predefinedEffectTemplate2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PredefinedEffectTemplate it) {
                Map map = this.this$0.mPredefinedEffectTemplateMap;
                String predefinedEffectId2 = it.getPredefinedEffectId();
                kotlin.jvm.internal.j.g(predefinedEffectId2, "it.predefinedEffectId");
                kotlin.jvm.internal.j.g(it, "it");
                map.put(predefinedEffectId2, it);
            }
        };
        ze0.q<PredefinedEffectTemplate> qVarG = qVarP2.G(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.k
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.D0(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getPredefinedEffectT…        }\n        }\n    }");
        return qVarG;
    }

    public final ze0.q<CustomizedEffect> M0(CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(effect, "effect");
        String id2 = effect.getId();
        if (id2 == null || id2.length() == 0) {
            ze0.q<CustomizedEffect> qVarL = ze0.q.L(new Throwable("The CustomizedEffect id is null or empty."));
            kotlin.jvm.internal.j.g(qVarL, "error(Throwable(\"The Cus…t id is null or empty.\"))");
            return qVarL;
        }
        final ThingLightingEffectParams thingLightingEffectParams = new ThingLightingEffectParams(xc0.b.j(effect));
        ze0.q<String> qVarE = e();
        final yf0.l<String, ze0.t<? extends com.google.gson.h>> lVar = new yf0.l<String, ze0.t<? extends com.google.gson.h>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$updateCustomizedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends com.google.gson.h> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.N0(it, thingLightingEffectParams);
            }
        };
        ze0.q<R> qVarP = qVarE.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.O0(lVar, obj);
            }
        });
        final LightingEffectRepository$updateCustomizedEffect$2 lightingEffectRepository$updateCustomizedEffect$2 = new yf0.l<com.google.gson.h, CustomizedEffect>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$updateCustomizedEffect$2
            @Override // yf0.l
            public final CustomizedEffect invoke(com.google.gson.h it) {
                kotlin.jvm.internal.j.h(it, "it");
                return (CustomizedEffect) xc0.b.a(it, CustomizedEffect.class);
            }
        };
        ze0.q qVarI0 = qVarP.i0(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.w
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.P0(lightingEffectRepository$updateCustomizedEffect$2, obj);
            }
        });
        final yf0.l<CustomizedEffect, pf0.j> lVar2 = new yf0.l<CustomizedEffect, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$updateCustomizedEffect$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomizedEffect customizedEffect) {
                invoke2(customizedEffect);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomizedEffect customizedEffect) {
                String id3 = customizedEffect.getId();
                if (id3 == null || id3.length() == 0) {
                    id3 = null;
                }
                if (id3 != null) {
                    Map map = this.this$0.mCustomizedEffectMap;
                    kotlin.jvm.internal.j.g(customizedEffect, "customizedEffect");
                    map.put(id3, customizedEffect);
                }
                this.this$0.mCustomizedEffectListLiveData.postValue(this.this$0.H0(new ArrayList(this.this$0.mCustomizedEffectMap.values())));
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.b
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.Q0(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$updateCustomizedEffect$4
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.q<CustomizedEffect> qVarE2 = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.c
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.R0(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE2, "fun updateCustomizedEffe…)}\" }\n            }\n    }");
        return qVarE2;
    }

    public final ze0.q<CustomizedEffect> U(CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(effect, "effect");
        final ThingLightingEffectParams thingLightingEffectParams = new ThingLightingEffectParams(xc0.b.j(effect));
        ze0.q<String> qVarE = e();
        final yf0.l<String, ze0.t<? extends com.google.gson.h>> lVar = new yf0.l<String, ze0.t<? extends com.google.gson.h>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$createCustomizedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends com.google.gson.h> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.V(it, thingLightingEffectParams);
            }
        };
        ze0.q<R> qVarP = qVarE.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.l
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.W(lVar, obj);
            }
        });
        final LightingEffectRepository$createCustomizedEffect$2 lightingEffectRepository$createCustomizedEffect$2 = new yf0.l<com.google.gson.h, CustomizedEffect>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$createCustomizedEffect$2
            @Override // yf0.l
            public final CustomizedEffect invoke(com.google.gson.h it) {
                kotlin.jvm.internal.j.h(it, "it");
                return (CustomizedEffect) xc0.b.a(it, CustomizedEffect.class);
            }
        };
        ze0.q qVarI0 = qVarP.i0(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.p
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.X(lightingEffectRepository$createCustomizedEffect$2, obj);
            }
        });
        final yf0.l<CustomizedEffect, pf0.j> lVar2 = new yf0.l<CustomizedEffect, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$createCustomizedEffect$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomizedEffect customizedEffect) {
                invoke2(customizedEffect);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomizedEffect customizedEffect) {
                String id2 = customizedEffect.getId();
                if (id2 == null || id2.length() == 0) {
                    id2 = null;
                }
                if (id2 != null) {
                    Map map = this.this$0.mCustomizedEffectMap;
                    kotlin.jvm.internal.j.g(customizedEffect, "customizedEffect");
                    map.put(id2, customizedEffect);
                }
                this.this$0.mCustomizedEffectListLiveData.postValue(this.this$0.H0(new ArrayList(this.this$0.mCustomizedEffectMap.values())));
            }
        };
        ze0.q qVarG = qVarI0.G(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.q
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.Y(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$createCustomizedEffect$4
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.q<CustomizedEffect> qVarE2 = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.r
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.Z(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE2, "fun createCustomizedEffe…)}\" }\n            }\n    }");
        return qVarE2;
    }

    public final ze0.a a0(final String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        if (effectId.length() == 0) {
            ze0.a aVarP = ze0.a.p(new Throwable("The CustomizedEffect id is empty."));
            kotlin.jvm.internal.j.g(aVarP, "error(Throwable(\"The Cus…zedEffect id is empty.\"))");
            return aVarP;
        }
        ze0.q<String> qVarE = e();
        final yf0.l<String, ze0.e> lVar = new yf0.l<String, ze0.e>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$deleteCustomizedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.b0(it, effectId);
            }
        };
        ze0.a aVarL = qVarE.T(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.s
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.c0(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.t
            @Override // df0.a
            public final void run() {
                LightingEffectRepository.d0(this.f70715a, effectId);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$deleteCustomizedEffect$3
            {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        ze0.a aVarM = aVarL.m(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.u
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.e0(lVar2, obj);
            }
        });
        kotlin.jvm.internal.j.g(aVarM, "fun deleteCustomizedEffe…)}\" }\n            }\n    }");
        return aVarM;
    }

    public final ze0.q<CustomizedEffect> j0(final String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        if (effectId.length() == 0) {
            ze0.q<CustomizedEffect> qVarK = ze0.q.K();
            kotlin.jvm.internal.j.g(qVarK, "empty()");
            return qVarK;
        }
        CustomizedEffect customizedEffect = this.mCustomizedEffectMap.get(effectId);
        if (customizedEffect != null) {
            ze0.q<CustomizedEffect> qVarH0 = ze0.q.h0(customizedEffect);
            kotlin.jvm.internal.j.g(qVarH0, "{\n            logLightin…le.just(effect)\n        }");
            return qVarH0;
        }
        ze0.q<String> qVarE = e();
        final yf0.l<String, ze0.t<? extends PageListResult<com.google.gson.h>>> lVar = new yf0.l<String, ze0.t<? extends PageListResult<com.google.gson.h>>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getCustomizedEffect$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends PageListResult<com.google.gson.h>> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.E0(it, 0, 10, effectId, LightingEffectRepository.f70672t);
            }
        };
        ze0.q<R> qVarP = qVarE.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.f
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.k0(lVar, obj);
            }
        });
        final yf0.l<PageListResult<com.google.gson.h>, ze0.t<? extends CustomizedEffect>> lVar2 = new yf0.l<PageListResult<com.google.gson.h>, ze0.t<? extends CustomizedEffect>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getCustomizedEffect$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CustomizedEffect> invoke(PageListResult<com.google.gson.h> pageResult) {
                kotlin.jvm.internal.j.h(pageResult, "pageResult");
                List<com.google.gson.h> data = pageResult.getData();
                List<com.google.gson.h> list = data;
                if (list == null || list.isEmpty()) {
                    return ze0.q.L(new Throwable("Null CustomizedEffect"));
                }
                for (com.google.gson.h e11 : data) {
                    LightingEffectRepository lightingEffectRepository = this.this$0;
                    kotlin.jvm.internal.j.g(e11, "e");
                    CustomizedEffect customizedEffectJ0 = lightingEffectRepository.J0(e11);
                    if (customizedEffectJ0 != null && kotlin.jvm.internal.j.c(customizedEffectJ0.getId(), effectId)) {
                        return ze0.q.h0(customizedEffectJ0);
                    }
                }
                return ze0.q.L(new Throwable("Null CustomizedEffect"));
            }
        };
        ze0.q qVarP2 = qVarP.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.g
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.l0(lVar2, obj);
            }
        });
        final yf0.l<CustomizedEffect, pf0.j> lVar3 = new yf0.l<CustomizedEffect, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getCustomizedEffect$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(CustomizedEffect customizedEffect2) {
                invoke2(customizedEffect2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(CustomizedEffect it) {
                Map map = this.this$0.mCustomizedEffectMap;
                String id2 = it.getId();
                kotlin.jvm.internal.j.g(id2, "it.id");
                kotlin.jvm.internal.j.g(it, "it");
                map.put(id2, it);
                this.this$0.mCustomizedEffectListLiveData.postValue(this.this$0.H0(new ArrayList(this.this$0.mCustomizedEffectMap.values())));
            }
        };
        ze0.q<CustomizedEffect> qVarG = qVarP2.G(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.h
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.m0(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getCustomizedEffect(…        }\n        }\n    }");
        return qVarG;
    }

    public final CustomizedEffect n0(String effectId) {
        kotlin.jvm.internal.j.h(effectId, "effectId");
        return this.mCustomizedEffectMap.get(effectId);
    }

    public final ze0.q<List<CustomizedEffect>> o0() {
        ze0.q<List<com.google.gson.h>> qVarF0 = f0(new ThingListPageParams(0, 10));
        final yf0.l<List<? extends com.google.gson.h>, List<? extends CustomizedEffect>> lVar = new yf0.l<List<? extends com.google.gson.h>, List<? extends CustomizedEffect>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getCustomizedEffectList$1
            {
                super(1);
            }

            @Override // yf0.l
            public final List<CustomizedEffect> invoke(List<? extends com.google.gson.h> effects) {
                kotlin.jvm.internal.j.h(effects, "effects");
                if (effects.isEmpty()) {
                    this.this$0.mCustomizedEffectListLiveData.postValue(kotlin.collections.r.i());
                    return kotlin.collections.r.i();
                }
                ArrayList arrayList = new ArrayList();
                Iterator<? extends com.google.gson.h> it = effects.iterator();
                while (it.hasNext()) {
                    CustomizedEffect customizedEffectJ0 = this.this$0.J0(it.next());
                    if (customizedEffectJ0 != null) {
                        arrayList.add(customizedEffectJ0);
                    }
                }
                this.this$0.mCustomizedEffectMap.clear();
                Map map = this.this$0.mCustomizedEffectMap;
                for (Object obj : arrayList) {
                    map.put(((CustomizedEffect) obj).getId(), obj);
                }
                this.this$0.mCustomizedEffectListLiveData.postValue(this.this$0.H0(new ArrayList(this.this$0.mCustomizedEffectMap.values())));
                return arrayList;
            }
        };
        ze0.q qVarI0 = qVarF0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.d
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.p0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun getCustomizedEffectL…tList\n            }\n    }");
        return qVarI0;
    }

    public final LiveData<List<CustomizedEffect>> q0() {
        return this.customizedEffectListLiveData;
    }

    public final ze0.q<PredefinedEffect> r0(final String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        if (predefinedEffectId.length() == 0) {
            ze0.q<PredefinedEffect> qVarK = ze0.q.K();
            kotlin.jvm.internal.j.g(qVarK, "empty()");
            return qVarK;
        }
        PredefinedEffect predefinedEffect = this.mPredefinedEffectMap.get(predefinedEffectId);
        if (predefinedEffect != null) {
            ze0.q<PredefinedEffect> qVarH0 = ze0.q.h0(predefinedEffect);
            kotlin.jvm.internal.j.g(qVarH0, "{\n            logLightin…le.just(effect)\n        }");
            return qVarH0;
        }
        ze0.q<String> qVarE = e();
        final yf0.l<String, ze0.t<? extends PageListResult<com.google.gson.h>>> lVar = new yf0.l<String, ze0.t<? extends PageListResult<com.google.gson.h>>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffect$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends PageListResult<com.google.gson.h>> invoke(String it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.G0(it, 0, 10, predefinedEffectId, LightingEffectRepository.f70672t);
            }
        };
        ze0.q<R> qVarP = qVarE.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.m
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.s0(lVar, obj);
            }
        });
        final yf0.l<PageListResult<com.google.gson.h>, ze0.t<? extends PredefinedEffect>> lVar2 = new yf0.l<PageListResult<com.google.gson.h>, ze0.t<? extends PredefinedEffect>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffect$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends PredefinedEffect> invoke(PageListResult<com.google.gson.h> pageResult) {
                kotlin.jvm.internal.j.h(pageResult, "pageResult");
                List<com.google.gson.h> data = pageResult.getData();
                List<com.google.gson.h> list = data;
                if (list == null || list.isEmpty()) {
                    return ze0.q.L(new Throwable("Null PredefinedEffect"));
                }
                for (com.google.gson.h e11 : data) {
                    LightingEffectRepository lightingEffectRepository = this.this$0;
                    kotlin.jvm.internal.j.g(e11, "e");
                    PredefinedEffect predefinedEffectK0 = lightingEffectRepository.K0(e11);
                    if (predefinedEffectK0 != null && kotlin.jvm.internal.j.c(predefinedEffectK0.getId(), predefinedEffectId)) {
                        return ze0.q.h0(predefinedEffectK0);
                    }
                }
                return ze0.q.L(new Throwable("Null PredefinedEffect"));
            }
        };
        ze0.q qVarP2 = qVarP.P(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.n
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.t0(lVar2, obj);
            }
        });
        final yf0.l<PredefinedEffect, pf0.j> lVar3 = new yf0.l<PredefinedEffect, pf0.j>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffect$4
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PredefinedEffect predefinedEffect2) {
                invoke2(predefinedEffect2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PredefinedEffect it) {
                Map map = this.this$0.mPredefinedEffectMap;
                String id2 = it.getId();
                kotlin.jvm.internal.j.g(id2, "it.id");
                kotlin.jvm.internal.j.g(it, "it");
                map.put(id2, it);
                this.this$0.mPredefinedEffectListLiveData.postValue(this.this$0.I0(new ArrayList(this.this$0.mPredefinedEffectMap.values())));
            }
        };
        ze0.q<PredefinedEffect> qVarG = qVarP2.G(new df0.g() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.o
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectRepository.u0(lVar3, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarG, "fun getPredefinedEffect(…        }\n        }\n    }");
        return qVarG;
    }

    public final PredefinedEffect v0(String predefinedEffectId) {
        kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
        return this.mPredefinedEffectMap.get(predefinedEffectId);
    }

    public final PredefinedEffect w0(String predefinedEffectName) {
        Map.Entry<String, PredefinedEffect> next;
        LightingEffectMeta meta;
        kotlin.jvm.internal.j.h(predefinedEffectName, "predefinedEffectName");
        Iterator<Map.Entry<String, PredefinedEffect>> it = this.mPredefinedEffectMap.entrySet().iterator();
        do {
            if (!it.hasNext()) {
                return null;
            }
            next = it.next();
            meta = next.getValue().getMeta();
        } while (!kotlin.text.t.r(predefinedEffectName, meta != null ? meta.getAlias() : null, true));
        return next.getValue();
    }

    public final ze0.q<List<PredefinedEffect>> x0() {
        List<PredefinedEffect> listI0 = I0(new ArrayList(this.mPredefinedEffectMap.values()));
        if ((!listI0.isEmpty()) && this.mHasLoadedAllPredefinedEffect) {
            this.mPredefinedEffectListLiveData.postValue(listI0);
            ze0.q<List<PredefinedEffect>> qVarH0 = ze0.q.h0(listI0);
            kotlin.jvm.internal.j.g(qVarH0, "just(predefinedEffects)");
            return qVarH0;
        }
        ze0.q<List<com.google.gson.h>> qVarI0 = i0(new ThingListPageParams(0, 10));
        final yf0.l<List<? extends com.google.gson.h>, List<? extends PredefinedEffect>> lVar = new yf0.l<List<? extends com.google.gson.h>, List<? extends PredefinedEffect>>() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository$getPredefinedEffectList$1
            {
                super(1);
            }

            @Override // yf0.l
            public final List<PredefinedEffect> invoke(List<? extends com.google.gson.h> effects) {
                kotlin.jvm.internal.j.h(effects, "effects");
                if (effects.isEmpty()) {
                    this.this$0.mPredefinedEffectListLiveData.postValue(kotlin.collections.r.i());
                    return kotlin.collections.r.i();
                }
                ArrayList arrayList = new ArrayList();
                Iterator<? extends com.google.gson.h> it = effects.iterator();
                while (it.hasNext()) {
                    PredefinedEffect predefinedEffectK0 = this.this$0.K0(it.next());
                    if (predefinedEffectK0 != null) {
                        arrayList.add(predefinedEffectK0);
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("getAllPredefinedEffectsByPage peList: ");
                ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((PredefinedEffect) it2.next()).getMeta().getAlias());
                }
                sb2.append(arrayList2);
                qb0.a.q("LightStrip", sb2.toString());
                this.this$0.mPredefinedEffectMap.clear();
                Map map = this.this$0.mPredefinedEffectMap;
                for (Object obj : arrayList) {
                    map.put(((PredefinedEffect) obj).getId(), obj);
                }
                this.this$0.mPredefinedEffectListLiveData.postValue(this.this$0.I0(new ArrayList(this.this$0.mPredefinedEffectMap.values())));
                this.this$0.mHasLoadedAllPredefinedEffect = true;
                return arrayList;
            }
        };
        ze0.q qVarI02 = qVarI0.i0(new df0.l() { // from class: com.tplink.libtpnetwork.TPCloudNetwork.repository.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightingEffectRepository.y0(lVar, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI02, "fun getPredefinedEffectL…tList\n            }\n    }");
        return qVarI02;
    }

    public final LiveData<List<PredefinedEffect>> z0() {
        return this.predefinedEffectListLiveData;
    }
}
