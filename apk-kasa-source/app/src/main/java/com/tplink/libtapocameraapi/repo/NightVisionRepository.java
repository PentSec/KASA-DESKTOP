package com.tplink.libtapocameraapi.repo;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapocameraapi.repo.base.CameraRepository;
import com.tplink.libtapocameranetwork.TPCameraDeviceContext;
import com.tplink.libtapocameranetwork.model.BatCamWhiteLampConfig;
import com.tplink.libtapocameranetwork.model.DnSwitchCapability;
import com.tplink.libtapocameranetwork.model.DnSwitchMode;
import com.tplink.libtapocameranetwork.model.DnSwitchModeConfig;
import com.tplink.libtapocameranetwork.model.ImageFlip;
import com.tplink.libtapocameranetwork.model.InfLampIntensityConfig;
import com.tplink.libtapocameranetwork.model.InfLampType;
import com.tplink.libtapocameranetwork.model.InfLampTypeBean;
import com.tplink.libtapocameranetwork.model.InfLampTypeCapability;
import com.tplink.libtapocameranetwork.model.NightVisionCapability;
import com.tplink.libtapocameranetwork.model.NightVisionMode;
import com.tplink.libtapocameranetwork.model.NightVisionModeType;
import com.tplink.libtapocameranetwork.model.WhiteLampConfig;
import com.tplink.libtapocameranetwork.model.WhiteLampConfigV3;
import com.tplink.libtapocameranetwork.model.WhiteLampStatus;
import com.tplink.libtapocameranetwork.model.WhitelampCapability;
import com.tplink.libtapocameranetwork.model.WhitelampState;
import com.tplink.libtapocameranetwork.model.camerahub.EmptyMap;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NightVisionRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\n\b\u0001\u0010 \u0001\u001a\u00030\u009f\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0014\u0010\u0006\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00030\u00030\u0002J\u0010\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bJ\u0010\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011J\u0010\u0010\u0014\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u0017\u001a\u00020\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\u0010\u0010\u001a\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018J\u0010\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010 \u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eJ\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030!2\u0006\u0010#\u001a\u00020\u0003J\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030!2\u0006\u0010'\u001a\u00020&J\f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030!J\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030!J\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030!2\u0006\u0010-\u001a\u00020,J\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020\u00030!2\u0006\u00100\u001a\u00020/J\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00030!J\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0014\u00104\u001a\b\u0012\u0004\u0012\u00020\u00030!2\u0006\u0010-\u001a\u00020,J\u000e\u00105\u001a\b\u0012\u0004\u0012\u00020\u00030!H\u0007J\u000e\u00107\u001a\b\u0012\u0004\u0012\u0002060!H\u0007J\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0016\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00030!2\b\u00109\u001a\u0004\u0018\u00010\u0018J\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00030!2\u0006\u0010'\u001a\u00020<J\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00030!J\u0006\u0010?\u001a\u00020\u0003R\"\u0010F\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER$\u0010M\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR'\u0010T\u001a\u0012\u0012\u0004\u0012\u00020&0Nj\b\u0012\u0004\u0012\u00020&`O8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR$\u0010[\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001d\u0010`\u001a\b\u0012\u0004\u0012\u00020,0\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R(\u0010e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\ba\u0010]\u001a\u0004\bb\u0010_\"\u0004\bc\u0010dR(\u0010i\u001a\b\u0012\u0004\u0012\u00020&0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bf\u0010]\u001a\u0004\bg\u0010_\"\u0004\bh\u0010dR#\u0010m\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020&0j0\u00028\u0006¢\u0006\f\n\u0004\bk\u0010]\u001a\u0004\bl\u0010_R(\u0010q\u001a\b\u0012\u0004\u0012\u00020/0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bn\u0010]\u001a\u0004\bo\u0010_\"\u0004\bp\u0010dR\"\u0010x\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR(\u0010}\u001a\b\u0012\u0004\u0012\u00020y0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bz\u0010]\u001a\u0004\b{\u0010_\"\u0004\b|\u0010dR*\u0010\u0081\u0001\u001a\b\u0012\u0004\u0012\u00020,0\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b~\u0010]\u001a\u0004\b\u007f\u0010_\"\u0005\b\u0080\u0001\u0010dR*\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R+\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R*\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010]R$\u0010\u009e\u0001\u001a\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010]¨\u0006£\u0001"}, d2 = {"Lcom/tplink/libtapocameraapi/repo/NightVisionRepository;", "Lcom/tplink/libtapocameraapi/repo/base/CameraRepository;", "Landroidx/lifecycle/MutableLiveData;", "", "V0", "kotlin.jvm.PlatformType", "W0", "Lcom/tplink/libtapocameranetwork/model/ImageFlip;", "imageFlip", "Lpf0/j;", "e2", "Lcom/tplink/libtapocameranetwork/model/BatCamWhiteLampConfig;", "batCamWhiteLampConfig", "X1", "", "nightVisionModeStr", "c2", "Lcom/tplink/libtapocameranetwork/model/NightVisionCapability;", "nightVisionCapability", "d2", "f2", "Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;", "infLampTypeCapability", "b2", "Lcom/tplink/libtapocameranetwork/model/InfLampType;", "infLampType", "a2", "Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;", "dnSwitchModeConfig", "Z1", "Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;", "dnSwitchCapability", "Y1", "Lze0/q;", "J0", "isOn", "x1", "x0", "Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;", RtspHeaders.Values.MODE, "K1", "O0", "a1", "e1", "", FirebaseAnalytics.Param.LEVEL, "Q1", "Lcom/tplink/libtapocameranetwork/model/WhiteLampConfigV3;", "whiteLampConfig", "T1", "C0", "l1", "B1", "p1", "Lcom/tplink/libtapocameranetwork/model/WhitelampCapability;", "j1", "H0", "type", "F1", "v0", "Lcom/tplink/libtapocameranetwork/model/DnSwitchMode;", "t1", "r0", "o1", "b", "Z", "k1", "()Z", "W1", "(Z)V", "whitelampOn", "c", "Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;", "N0", "()Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;", "J1", "(Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;)V", "nightVisionMode", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "T0", "()Ljava/util/ArrayList;", "nightVisionModeTypes", "e", "Ljava/lang/String;", "Y0", "()Ljava/lang/String;", "P1", "(Ljava/lang/String;)V", "whitLampLevel", "f", "Landroidx/lifecycle/MutableLiveData;", "p0", "()Landroidx/lifecycle/MutableLiveData;", "batCamInfIntensityLevelForSeekbar", "g", "Z0", "setWhitLampLevelLiveData", "(Landroidx/lifecycle/MutableLiveData;)V", "whitLampLevelLiveData", "h", "S0", "setNightVisionModeLiveData", "nightVisionModeLiveData", "", "i", "U0", "nightVisionModeTypesLiveData", "j", "d1", "setWhiteLampConfigLiveData", "whiteLampConfigLiveData", "k", "I", "X0", "()I", "O1", "(I)V", "temporaryTime", "Lcom/tplink/libtapocameranetwork/model/WhiteLampStatus;", "l", "i1", "setWhiteLampStatusLiveData", "whiteLampStatusLiveData", "m", "h1", "setWhiteLampLightStatusLiveData", "whiteLampLightStatusLiveData", "n", "Lcom/tplink/libtapocameranetwork/model/InfLampType;", "G0", "()Lcom/tplink/libtapocameranetwork/model/InfLampType;", "G1", "(Lcom/tplink/libtapocameranetwork/model/InfLampType;)V", "o", "Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;", "B0", "()Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;", "setInfLampCapability", "(Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;)V", "infLampCapability", "p", "Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;", "u0", "()Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;", "u1", "(Lcom/tplink/libtapocameranetwork/model/DnSwitchModeConfig;)V", "q", "Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;", "q0", "()Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;", "setDnSwitchCapability", "(Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;)V", "r", "supportInfLampIntensity", "s", "supportIntLampType", "Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;", "deviceContext", "<init>", "(Lcom/tplink/libtapocameranetwork/TPCameraDeviceContext;)V", "libtapocameraapi_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NightVisionRepository extends CameraRepository {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean whitelampOn;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private NightVisionModeType nightVisionMode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<NightVisionModeType> nightVisionModeTypes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String whitLampLevel;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Integer> batCamInfIntensityLevelForSeekbar;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<String> whitLampLevelLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<NightVisionModeType> nightVisionModeLiveData;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<List<NightVisionModeType>> nightVisionModeTypesLiveData;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<WhiteLampConfigV3> whiteLampConfigLiveData;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int temporaryTime;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<WhiteLampStatus> whiteLampStatusLiveData;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private MutableLiveData<Integer> whiteLampLightStatusLiveData;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private InfLampType infLampType;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private InfLampTypeCapability infLampCapability;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private DnSwitchModeConfig dnSwitchModeConfig;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private DnSwitchCapability dnSwitchCapability;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> supportInfLampIntensity;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<Boolean> supportIntLampType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NightVisionRepository(@NonNull TPCameraDeviceContext deviceContext) {
        super(deviceContext);
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        this.nightVisionModeTypes = new ArrayList<>();
        this.batCamInfIntensityLevelForSeekbar = new MutableLiveData<>();
        this.whitLampLevelLiveData = new MutableLiveData<>();
        this.nightVisionModeLiveData = new MutableLiveData<>();
        this.nightVisionModeTypesLiveData = new MutableLiveData<>();
        this.whiteLampConfigLiveData = new MutableLiveData<>();
        this.temporaryTime = 300;
        this.whiteLampStatusLiveData = new MutableLiveData<>();
        this.whiteLampLightStatusLiveData = new MutableLiveData<>();
        this.infLampType = InfLampType.NEAR;
        this.infLampCapability = new InfLampTypeCapability(null, null, null, null);
        this.dnSwitchModeConfig = new DnSwitchModeConfig(DnSwitchMode.NORMAL.getValue());
        this.dnSwitchCapability = new DnSwitchCapability(null);
        Boolean bool = Boolean.FALSE;
        this.supportInfLampIntensity = new MutableLiveData<>(bool);
        this.supportIntLampType = new MutableLiveData<>(bool);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean F0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean I0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L1(NightVisionRepository this$0, NightVisionModeType mode, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(mode, "$mode");
        this$0.nightVisionMode = mode;
        this$0.nightVisionModeLiveData.postValue(mode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean M1(Object it) {
        kotlin.jvm.internal.j.h(it, "it");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean Q0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R1(NightVisionRepository this$0, int i11, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.whitLampLevel = String.valueOf(i11);
        this$0.whitLampLevelLiveData.postValue(String.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean S1(Object it) {
        kotlin.jvm.internal.j.h(it, "it");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void U1(NightVisionRepository this$0, WhiteLampConfigV3 whiteLampConfig, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(whiteLampConfig, "$whiteLampConfig");
        this$0.whiteLampConfigLiveData.postValue(whiteLampConfig);
        String wtlForceTime = whiteLampConfig.getWtlForceTime();
        Integer numValueOf = wtlForceTime != null ? Integer.valueOf(Integer.parseInt(wtlForceTime)) : null;
        kotlin.jvm.internal.j.e(numValueOf);
        this$0.temporaryTime = numValueOf.intValue();
        this$0.whitLampLevelLiveData.postValue(whiteLampConfig.getWtlIntensityLevel());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean V1(Object it) {
        kotlin.jvm.internal.j.h(it, "it");
        return Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean c1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean g1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean n1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean r1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean t0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w1(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean y0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (Boolean) tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y1(NightVisionRepository this$0, boolean z11, Object obj) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.whitelampOn = z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z0(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean z1(Object it) {
        kotlin.jvm.internal.j.h(it, "it");
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    public final InfLampTypeCapability getInfLampCapability() {
        return this.infLampCapability;
    }

    public final ze0.q<Boolean> B1(final int level) {
        ze0.q<R> qVarK = t().F2().e(String.valueOf(level)).k(t20.m.i());
        final yf0.l<EmptyMap, pf0.j> lVar = new yf0.l<EmptyMap, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setInfLampIntensity$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(EmptyMap emptyMap) {
                invoke2(emptyMap);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EmptyMap emptyMap) {
                this.this$0.p0().postValue(Integer.valueOf(level));
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ra
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.C1(lVar, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setInfLampIntensity$2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                this.this$0.p0().postValue(this.this$0.p0().getValue());
                qb0.a.e("setInfraredlampConfig failed: " + th2.getMessage());
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.sa
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.D1(lVar2, obj);
            }
        });
        final NightVisionRepository$setInfLampIntensity$3 nightVisionRepository$setInfLampIntensity$3 = new yf0.l<EmptyMap, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setInfLampIntensity$3
            @Override // yf0.l
            public final Boolean invoke(EmptyMap it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ta
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.E1(nightVisionRepository$setInfLampIntensity$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun setInfLampIntensity(…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final ze0.q<Boolean> C0() {
        ze0.q<R> qVarK = t().F2().r().k(t20.m.i());
        final yf0.l<InfLampIntensityConfig, pf0.j> lVar = new yf0.l<InfLampIntensityConfig, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getInfLampIntensity$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(InfLampIntensityConfig infLampIntensityConfig) {
                invoke2(infLampIntensityConfig);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(InfLampIntensityConfig infLampIntensityConfig) {
                if (infLampIntensityConfig != null) {
                    MutableLiveData<Integer> mutableLiveDataP0 = this.this$0.p0();
                    String infIntensityLevel = infLampIntensityConfig.getInfIntensityLevel();
                    mutableLiveDataP0.postValue(infIntensityLevel != null ? Integer.valueOf(Integer.parseInt(infIntensityLevel)) : null);
                }
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ka
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.D0(lVar, obj);
            }
        });
        final NightVisionRepository$getInfLampIntensity$2 nightVisionRepository$getInfLampIntensity$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getInfLampIntensity$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                qb0.a.e("getInfraredlampConfig failed: " + th2.getMessage());
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.la
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.E0(nightVisionRepository$getInfLampIntensity$2, obj);
            }
        });
        final NightVisionRepository$getInfLampIntensity$3 nightVisionRepository$getInfLampIntensity$3 = new yf0.l<InfLampIntensityConfig, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getInfLampIntensity$3
            @Override // yf0.l
            public final Boolean invoke(InfLampIntensityConfig it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ma
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.F0(nightVisionRepository$getInfLampIntensity$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getInfLampIntensity(…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final ze0.q<Boolean> F1(final InfLampType type) {
        ze0.q qVarR0 = t().f8(type).k(t20.m.o()).R0(jf0.a.c());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setInfLampType$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                kotlin.jvm.internal.j.g(it, "it");
                if (it.booleanValue()) {
                    this.this$0.G1(type);
                }
            }
        };
        ze0.q qVarO0 = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.bb
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.H1(lVar, obj);
            }
        }).o0(bf0.a.a());
        final NightVisionRepository$setInfLampType$2 nightVisionRepository$setInfLampType$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setInfLampType$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.getLocalizedMessage();
            }
        };
        ze0.q<Boolean> qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.cb
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.I1(nightVisionRepository$setInfLampType$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setInfLampType(type:…e\n                }\n    }");
        return qVarE;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public final InfLampType getInfLampType() {
        return this.infLampType;
    }

    public final void G1(InfLampType infLampType) {
        this.infLampType = infLampType;
    }

    public final ze0.q<Boolean> H0() {
        ze0.q qVarR0 = t().n3().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<InfLampTypeBean, Boolean> lVar = new yf0.l<InfLampTypeBean, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getInfLampTypeC220$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(InfLampTypeBean infLampTypeBean) {
                kotlin.jvm.internal.j.h(infLampTypeBean, "<name for destructuring parameter 0>");
                String type = infLampTypeBean.getType();
                NightVisionRepository nightVisionRepository = this.this$0;
                InfLampType infLampType = InfLampType.NEAR;
                if (!kotlin.text.t.s(type, infLampType.getValue(), false, 2, null)) {
                    infLampType = InfLampType.FAR;
                }
                nightVisionRepository.G1(infLampType);
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.na
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.I0(lVar, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getInfLampTypeC220()…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<Boolean> J0() {
        ze0.q<R> qVarK = t().E3().k(t20.m.i());
        final yf0.l<NightVisionCapability, pf0.j> lVar = new yf0.l<NightVisionCapability, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getNightVisionCapability$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(NightVisionCapability nightVisionCapability) {
                invoke2(nightVisionCapability);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(NightVisionCapability nightVisionCapability) {
                this.this$0.T0().clear();
                this.this$0.T0().addAll(nightVisionCapability.getNightVisionModeTypes());
                this.this$0.U0().postValue(nightVisionCapability.getNightVisionModeTypes());
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.pa
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.K0(lVar, obj);
            }
        });
        final NightVisionRepository$getNightVisionCapability$2 nightVisionRepository$getNightVisionCapability$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getNightVisionCapability$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q qVarE = qVarG.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ab
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.L0(nightVisionRepository$getNightVisionCapability$2, obj);
            }
        });
        final NightVisionRepository$getNightVisionCapability$3 nightVisionRepository$getNightVisionCapability$3 = new yf0.l<NightVisionCapability, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getNightVisionCapability$3
            @Override // yf0.l
            public final Boolean invoke(NightVisionCapability it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarE.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.db
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.M0(nightVisionRepository$getNightVisionCapability$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getNightVisionCapabi…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final void J1(NightVisionModeType nightVisionModeType) {
        this.nightVisionMode = nightVisionModeType;
    }

    public final ze0.q<Boolean> K1(final NightVisionModeType mode) {
        kotlin.jvm.internal.j.h(mode, "mode");
        ze0.q qVarI0 = t().y8(new NightVisionMode(mode)).k(t20.m.i()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.xa
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.L1(this.f66717a, mode, obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ya
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.M1(obj);
            }
        });
        final NightVisionRepository$setNightVisionModeConfig$3 nightVisionRepository$setNightVisionModeConfig$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setNightVisionModeConfig$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q<Boolean> qVarR0 = qVarI0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.za
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.N1(nightVisionRepository$setNightVisionModeConfig$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "cameraClient.setNightVis…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: renamed from: N0, reason: from getter */
    public final NightVisionModeType getNightVisionMode() {
        return this.nightVisionMode;
    }

    public final ze0.q<Boolean> O0() {
        ze0.q<R> qVarK = t().F3().k(t20.m.i());
        final yf0.l<ImageFlip, pf0.j> lVar = new yf0.l<ImageFlip, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getNightVisionModeConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ImageFlip imageFlip) {
                invoke2(imageFlip);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ImageFlip imageFlip) {
                if (imageFlip != null) {
                    NightVisionRepository nightVisionRepository = this.this$0;
                    nightVisionRepository.J1(imageFlip.getNightVisionModeType());
                    nightVisionRepository.S0().postValue(nightVisionRepository.getNightVisionMode());
                }
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.x9
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.P0(lVar, obj);
            }
        });
        final NightVisionRepository$getNightVisionModeConfig$2 nightVisionRepository$getNightVisionModeConfig$2 = new yf0.l<ImageFlip, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getNightVisionModeConfig$2
            @Override // yf0.l
            public final Boolean invoke(ImageFlip it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.y9
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.Q0(nightVisionRepository$getNightVisionModeConfig$2, obj);
            }
        });
        final NightVisionRepository$getNightVisionModeConfig$3 nightVisionRepository$getNightVisionModeConfig$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getNightVisionModeConfig$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q<Boolean> qVarR0 = qVarI0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.z9
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.R0(nightVisionRepository$getNightVisionModeConfig$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getNightVisionModeCo…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final void O1(int i11) {
        this.temporaryTime = i11;
    }

    public final void P1(String str) {
        this.whitLampLevel = str;
    }

    public final ze0.q<Boolean> Q1(final int level) {
        ze0.q<Boolean> qVarR0 = t().b9(new WhiteLampConfig(level)).k(t20.m.i()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ia
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.R1(this.f66438a, level, obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ja
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.S1(obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "cameraClient.setWhiteLam…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final MutableLiveData<NightVisionModeType> S0() {
        return this.nightVisionModeLiveData;
    }

    public final ArrayList<NightVisionModeType> T0() {
        return this.nightVisionModeTypes;
    }

    public final ze0.q<Boolean> T1(final WhiteLampConfigV3 whiteLampConfig) {
        kotlin.jvm.internal.j.h(whiteLampConfig, "whiteLampConfig");
        ze0.q<Boolean> qVarR0 = t().c9(whiteLampConfig).k(t20.m.i()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.t9
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.U1(this.f66639a, whiteLampConfig, obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ea
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.V1(obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "cameraClient.setWhiteLam…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    public final MutableLiveData<List<NightVisionModeType>> U0() {
        return this.nightVisionModeTypesLiveData;
    }

    public final MutableLiveData<Boolean> V0() {
        return this.supportInfLampIntensity;
    }

    public final MutableLiveData<Boolean> W0() {
        return this.supportIntLampType;
    }

    public final void W1(boolean z11) {
        this.whitelampOn = z11;
    }

    /* JADX INFO: renamed from: X0, reason: from getter */
    public final int getTemporaryTime() {
        return this.temporaryTime;
    }

    public final void X1(BatCamWhiteLampConfig batCamWhiteLampConfig) {
        String wtlIntensityLevel;
        this.batCamInfIntensityLevelForSeekbar.postValue((batCamWhiteLampConfig == null || (wtlIntensityLevel = batCamWhiteLampConfig.getWtlIntensityLevel()) == null) ? null : Integer.valueOf(Integer.parseInt(wtlIntensityLevel)));
    }

    /* JADX INFO: renamed from: Y0, reason: from getter */
    public final String getWhitLampLevel() {
        return this.whitLampLevel;
    }

    public final void Y1(DnSwitchCapability dnSwitchCapability) {
        this.dnSwitchCapability = dnSwitchCapability;
    }

    public final MutableLiveData<String> Z0() {
        return this.whitLampLevelLiveData;
    }

    public final void Z1(DnSwitchModeConfig dnSwitchModeConfig) {
        this.dnSwitchModeConfig = dnSwitchModeConfig;
    }

    public final ze0.q<Boolean> a1() {
        ze0.q<R> qVarK = t().s4().k(t20.m.i());
        final yf0.l<ImageFlip, pf0.j> lVar = new yf0.l<ImageFlip, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhiteLampConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ImageFlip imageFlip) {
                invoke2(imageFlip);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ImageFlip imageFlip) {
                if (imageFlip != null) {
                    NightVisionRepository nightVisionRepository = this.this$0;
                    nightVisionRepository.P1(imageFlip.getWtlIntensityLevel());
                    nightVisionRepository.Z0().postValue(imageFlip.getWtlIntensityLevel());
                }
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.v9
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.b1(lVar, obj);
            }
        });
        final NightVisionRepository$getWhiteLampConfig$2 nightVisionRepository$getWhiteLampConfig$2 = new yf0.l<ImageFlip, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhiteLampConfig$2
            @Override // yf0.l
            public final Boolean invoke(ImageFlip it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.w9
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.c1(nightVisionRepository$getWhiteLampConfig$2, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getWhiteLampConfig()…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final void a2(InfLampType infLampType) {
        this.infLampType = infLampType;
    }

    public final void b2(InfLampTypeCapability infLampTypeCapability) {
        this.infLampCapability = infLampTypeCapability;
        boolean zC = kotlin.jvm.internal.j.c("1", infLampTypeCapability != null ? infLampTypeCapability.getIntensitySupport() : null);
        boolean zC2 = kotlin.jvm.internal.j.c("1", infLampTypeCapability != null ? infLampTypeCapability.getInfLampTypeSupport() : null);
        this.supportInfLampIntensity.postValue(Boolean.valueOf(zC));
        this.supportIntLampType.postValue(Boolean.valueOf(zC2));
        if (zC) {
            C0().L0();
        }
        if (zC2) {
            H0().L0();
        }
    }

    public final void c2(String str) {
        if (str != null) {
            NightVisionModeType nightVisionModeTypeFromString = NightVisionModeType.INSTANCE.fromString(str);
            this.nightVisionMode = nightVisionModeTypeFromString;
            this.nightVisionModeLiveData.postValue(nightVisionModeTypeFromString);
        }
    }

    public final MutableLiveData<WhiteLampConfigV3> d1() {
        return this.whiteLampConfigLiveData;
    }

    public final void d2(NightVisionCapability nightVisionCapability) {
        kotlin.jvm.internal.j.h(nightVisionCapability, "nightVisionCapability");
        this.nightVisionModeTypes.clear();
        this.nightVisionModeTypes.addAll(nightVisionCapability.getNightVisionModeTypes());
        this.nightVisionModeTypesLiveData.postValue(nightVisionCapability.getNightVisionModeTypes());
    }

    public final ze0.q<Boolean> e1() {
        ze0.q<R> qVarK = t().s4().k(t20.m.i());
        final yf0.l<ImageFlip, pf0.j> lVar = new yf0.l<ImageFlip, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhiteLampConfigV3$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ImageFlip imageFlip) {
                invoke2(imageFlip);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ImageFlip imageFlip) {
                if (imageFlip != null) {
                    NightVisionRepository nightVisionRepository = this.this$0;
                    nightVisionRepository.d1().postValue(new WhiteLampConfigV3(imageFlip.getWtlIntensityLevel(), imageFlip.getWtlForceTime()));
                    String wtlForceTime = imageFlip.getWtlForceTime();
                    Integer numValueOf = wtlForceTime != null ? Integer.valueOf(Integer.parseInt(wtlForceTime)) : null;
                    kotlin.jvm.internal.j.e(numValueOf);
                    nightVisionRepository.O1(numValueOf.intValue());
                    nightVisionRepository.Z0().postValue(imageFlip.getWtlIntensityLevel());
                }
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.da
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.f1(lVar, obj);
            }
        });
        final NightVisionRepository$getWhiteLampConfigV3$2 nightVisionRepository$getWhiteLampConfigV3$2 = new yf0.l<ImageFlip, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhiteLampConfigV3$2
            @Override // yf0.l
            public final Boolean invoke(ImageFlip it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.fa
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.g1(nightVisionRepository$getWhiteLampConfigV3$2, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getWhiteLampConfigV3…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final void e2(ImageFlip imageFlip) {
        if (imageFlip != null) {
            this.whitelampOn = imageFlip.isWhiteLampOn();
            NightVisionModeType nightVisionModeType = imageFlip.getNightVisionModeType();
            if (nightVisionModeType != null) {
                this.nightVisionMode = nightVisionModeType;
            }
            this.nightVisionModeLiveData.postValue(this.nightVisionMode);
        }
    }

    public final void f2(ImageFlip imageFlip) {
        this.whitLampLevel = imageFlip != null ? imageFlip.getWtlIntensityLevel() : null;
        this.whitLampLevelLiveData.postValue(imageFlip != null ? imageFlip.getWtlIntensityLevel() : null);
    }

    public final MutableLiveData<Integer> h1() {
        return this.whiteLampLightStatusLiveData;
    }

    public final MutableLiveData<WhiteLampStatus> i1() {
        return this.whiteLampStatusLiveData;
    }

    @SuppressLint({"CheckResult"})
    public final ze0.q<WhitelampCapability> j1() {
        ze0.q<WhitelampCapability> qVarR0 = t().t4().k(t20.m.i()).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "cameraClient.whitelampCa…scribeOn(Schedulers.io())");
        return qVarR0;
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public final boolean getWhitelampOn() {
        return this.whitelampOn;
    }

    public final ze0.q<Boolean> l1() {
        ze0.q<R> qVarK = t().u4().k(t20.m.i());
        final yf0.l<WhiteLampStatus, pf0.j> lVar = new yf0.l<WhiteLampStatus, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhitelampStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WhiteLampStatus whiteLampStatus) {
                invoke2(whiteLampStatus);
                return pf0.j.f86523a;
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.tplink.libtapocameranetwork.model.WhiteLampStatus r4) {
                /*
                    r3 = this;
                    if (r4 == 0) goto L33
                    com.tplink.libtapocameraapi.repo.NightVisionRepository r0 = r3.this$0
                    androidx.lifecycle.MutableLiveData r1 = r0.i1()
                    r1.postValue(r4)
                    androidx.lifecycle.MutableLiveData r1 = r0.h1()
                    java.lang.Integer r2 = r4.getStatus()
                    r1.postValue(r2)
                    java.lang.Integer r4 = r4.getStatus()
                    if (r4 != 0) goto L1d
                    goto L25
                L1d:
                    int r4 = r4.intValue()
                    r1 = 1
                    if (r4 != r1) goto L25
                    goto L26
                L25:
                    r1 = 0
                L26:
                    r0.W1(r1)
                    r0.getTemporaryTime()
                    ze0.q r4 = r0.e1()
                    r4.L0()
                L33:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhitelampStatus$1.invoke2(com.tplink.libtapocameranetwork.model.WhiteLampStatus):void");
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ga
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.m1(lVar, obj);
            }
        });
        final NightVisionRepository$getWhitelampStatus$2 nightVisionRepository$getWhitelampStatus$2 = new yf0.l<WhiteLampStatus, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getWhitelampStatus$2
            @Override // yf0.l
            public final Boolean invoke(WhiteLampStatus it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarR0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ha
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.n1(nightVisionRepository$getWhitelampStatus$2, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getWhitelampStatus()…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final boolean o1() {
        String value = DnSwitchMode.NORMAL.getValue();
        DnSwitchModeConfig dnSwitchModeConfig = this.dnSwitchModeConfig;
        return kotlin.jvm.internal.j.c(value, dnSwitchModeConfig != null ? dnSwitchModeConfig.getDnSwitchMode() : null);
    }

    public final MutableLiveData<Integer> p0() {
        return this.batCamInfIntensityLevelForSeekbar;
    }

    @SuppressLint({"CheckResult"})
    public final ze0.q<Boolean> p1() {
        ze0.q<R> qVarK = t().x7().k(t20.m.i());
        final yf0.l<WhiteLampStatus, pf0.j> lVar = new yf0.l<WhiteLampStatus, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$reverseWhitelampStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(WhiteLampStatus whiteLampStatus) {
                invoke2(whiteLampStatus);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WhiteLampStatus whiteLampStatus) {
                this.this$0.i1().postValue(whiteLampStatus);
                int i11 = 0;
                Integer num = (Integer) g80.i.f(this.this$0.h1(), 0);
                if (num != null && num.intValue() == 0) {
                    i11 = 1;
                }
                this.this$0.h1().postValue(Integer.valueOf(i11));
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.hb
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.q1(lVar, obj);
            }
        });
        final NightVisionRepository$reverseWhitelampStatus$2 nightVisionRepository$reverseWhitelampStatus$2 = new yf0.l<WhiteLampStatus, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$reverseWhitelampStatus$2
            @Override // yf0.l
            public final Boolean invoke(WhiteLampStatus it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ib
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.r1(nightVisionRepository$reverseWhitelampStatus$2, obj);
            }
        });
        final yf0.l<Boolean, pf0.j> lVar2 = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$reverseWhitelampStatus$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                this.this$0.W1(!r2.getWhitelampOn());
            }
        };
        ze0.q<Boolean> qVarR0 = qVarI0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.u9
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.s1(lVar2, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "@SuppressLint(\"CheckResu…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    /* JADX INFO: renamed from: q0, reason: from getter */
    public final DnSwitchCapability getDnSwitchCapability() {
        return this.dnSwitchCapability;
    }

    public final ze0.q<Boolean> r0() {
        ze0.q qVarO0 = t().X2().k(t20.m.i()).R0(jf0.a.c()).o0(bf0.a.a());
        final yf0.l<DnSwitchCapability, pf0.j> lVar = new yf0.l<DnSwitchCapability, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getDnSwitchModeCapability$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(DnSwitchCapability dnSwitchCapability) {
                invoke2(dnSwitchCapability);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DnSwitchCapability dnSwitchCapability) {
                DnSwitchCapability dnSwitchCapability2 = this.this$0.getDnSwitchCapability();
                if (dnSwitchCapability2 == null) {
                    return;
                }
                dnSwitchCapability2.setDnSwitchModeRange(dnSwitchCapability.getDnSwitchModeRange());
            }
        };
        ze0.q qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.oa
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.s0(lVar, obj);
            }
        });
        final NightVisionRepository$getDnSwitchModeCapability$2 nightVisionRepository$getDnSwitchModeCapability$2 = new yf0.l<DnSwitchCapability, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getDnSwitchModeCapability$2
            @Override // yf0.l
            public final Boolean invoke(DnSwitchCapability it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.qa
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.t0(nightVisionRepository$getDnSwitchModeCapability$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarI0, "fun getDnSwitchModeCapab…     }.map { true }\n    }");
        return qVarI0;
    }

    public final ze0.q<Boolean> t1(final DnSwitchMode mode) {
        kotlin.jvm.internal.j.h(mode, "mode");
        ze0.q qVarR0 = t().R7(mode).k(t20.m.o()).R0(jf0.a.c());
        final yf0.l<Boolean, pf0.j> lVar = new yf0.l<Boolean, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setDnSwitchModeConfig$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Boolean bool) {
                invoke2(bool);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean it) {
                DnSwitchModeConfig dnSwitchModeConfig;
                kotlin.jvm.internal.j.g(it, "it");
                if (!it.booleanValue() || (dnSwitchModeConfig = this.this$0.getDnSwitchModeConfig()) == null) {
                    return;
                }
                dnSwitchModeConfig.setDnSwitchMode(mode.getValue());
            }
        };
        ze0.q qVarO0 = qVarR0.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ua
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.v1(lVar, obj);
            }
        }).o0(bf0.a.a());
        final NightVisionRepository$setDnSwitchModeConfig$2 nightVisionRepository$setDnSwitchModeConfig$2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setDnSwitchModeConfig$2
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.getLocalizedMessage();
            }
        };
        ze0.q<Boolean> qVarE = qVarO0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.va
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.w1(nightVisionRepository$setDnSwitchModeConfig$2, obj);
            }
        });
        kotlin.jvm.internal.j.g(qVarE, "fun setDnSwitchModeConfi…e\n                }\n    }");
        return qVarE;
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public final DnSwitchModeConfig getDnSwitchModeConfig() {
        return this.dnSwitchModeConfig;
    }

    public final void u1(DnSwitchModeConfig dnSwitchModeConfig) {
        this.dnSwitchModeConfig = dnSwitchModeConfig;
    }

    public final ze0.q<Boolean> v0() {
        ze0.q qVarR0 = t().Y2().k(t20.m.i()).R0(jf0.a.c());
        final yf0.l<DnSwitchModeConfig, Boolean> lVar = new yf0.l<DnSwitchModeConfig, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getDnSwitchModeConfig$1
            {
                super(1);
            }

            @Override // yf0.l
            public final Boolean invoke(DnSwitchModeConfig it) {
                kotlin.jvm.internal.j.h(it, "it");
                this.this$0.u1(it);
                return Boolean.TRUE;
            }
        };
        ze0.q<Boolean> qVarO0 = qVarR0.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.wa
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.w0(lVar, obj);
            }
        }).o0(bf0.a.a());
        kotlin.jvm.internal.j.g(qVarO0, "fun getDnSwitchModeConfi…ulers.mainThread())\n    }");
        return qVarO0;
    }

    public final ze0.q<Boolean> x0() {
        ze0.q<R> qVarK = t().h3().k(t20.m.i());
        final yf0.l<ImageFlip, pf0.j> lVar = new yf0.l<ImageFlip, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getForceWhitelampState$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(ImageFlip imageFlip) {
                invoke2(imageFlip);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(ImageFlip imageFlip) {
                this.this$0.W1(imageFlip != null ? imageFlip.isWhiteLampOn() : false);
            }
        };
        ze0.q qVarG = qVarK.G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.eb
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.A0(lVar, obj);
            }
        });
        final NightVisionRepository$getForceWhitelampState$2 nightVisionRepository$getForceWhitelampState$2 = new yf0.l<ImageFlip, Boolean>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getForceWhitelampState$2
            @Override // yf0.l
            public final Boolean invoke(ImageFlip it) {
                kotlin.jvm.internal.j.h(it, "it");
                return Boolean.TRUE;
            }
        };
        ze0.q qVarI0 = qVarG.i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.fb
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.y0(nightVisionRepository$getForceWhitelampState$2, obj);
            }
        });
        final NightVisionRepository$getForceWhitelampState$3 nightVisionRepository$getForceWhitelampState$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$getForceWhitelampState$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q<Boolean> qVarR0 = qVarI0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.gb
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.z0(nightVisionRepository$getForceWhitelampState$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "fun getForceWhitelampSta…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final ze0.q<Boolean> x1(final boolean isOn) {
        ze0.q qVarI0 = t().U7(new WhitelampState(isOn)).k(t20.m.i()).G(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.aa
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.y1(this.f66200a, isOn, obj);
            }
        }).i0(new df0.l() { // from class: com.tplink.libtapocameraapi.repo.ba
            @Override // df0.l
            public final Object apply(Object obj) {
                return NightVisionRepository.z1(obj);
            }
        });
        final NightVisionRepository$setForceWhitelampState$3 nightVisionRepository$setForceWhitelampState$3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.libtapocameraapi.repo.NightVisionRepository$setForceWhitelampState$3
            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
                th2.printStackTrace();
            }
        };
        ze0.q<Boolean> qVarR0 = qVarI0.E(new df0.g() { // from class: com.tplink.libtapocameraapi.repo.ca
            @Override // df0.g
            public final void accept(Object obj) {
                NightVisionRepository.A1(nightVisionRepository$setForceWhitelampState$3, obj);
            }
        }).R0(jf0.a.c());
        kotlin.jvm.internal.j.g(qVarR0, "cameraClient.setForceWhi…scribeOn(Schedulers.io())");
        return qVarR0;
    }
}
