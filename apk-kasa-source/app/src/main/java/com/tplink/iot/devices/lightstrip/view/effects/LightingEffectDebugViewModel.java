package com.tplink.iot.devices.lightstrip.view.effects;

import android.app.Application;
import android.widget.SeekBar;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtapoiotapi.repository.parent.LightStripRepository;
import com.tplink.libtapoiotnetwork.ThingContext;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import v00.HSB;

/* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010!\n\u0002\bD\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ¦\u00012\u00020\u0001:\u0001\u0015B\u001d\u0012\b\u0010¡\u0001\u001a\u00030 \u0001\u0012\b\u0010£\u0001\u001a\u00030¢\u0001¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0014\u0010\t\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0014\u0010\n\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000eR\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u001dR\"\u0010$\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010 0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R%\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020!\u0018\u00010 0%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020/0.8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010:\u001a\u0002058\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010@\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010C\u001a\u0002058\u0006¢\u0006\f\n\u0004\bA\u00107\u001a\u0004\bB\u00109R\u0017\u0010F\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bD\u0010=\u001a\u0004\bE\u0010?R\u0017\u0010I\u001a\u0002058\u0006¢\u0006\f\n\u0004\bG\u00107\u001a\u0004\bH\u00109R\u0017\u0010L\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bJ\u0010=\u001a\u0004\bK\u0010?R\u0017\u0010O\u001a\u0002058\u0006¢\u0006\f\n\u0004\bM\u00107\u001a\u0004\bN\u00109R\u0017\u0010R\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bP\u0010=\u001a\u0004\bQ\u0010?R\u0017\u0010U\u001a\u0002058\u0006¢\u0006\f\n\u0004\bS\u00107\u001a\u0004\bT\u00109R\u0017\u0010X\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bV\u0010=\u001a\u0004\bW\u0010?R\u001d\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00050Y8\u0006¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u0017\u0010a\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b_\u0010=\u001a\u0004\b`\u0010?R\u0017\u0010d\u001a\u0002058\u0006¢\u0006\f\n\u0004\bb\u00107\u001a\u0004\bc\u00109R\u0017\u0010f\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b\u000f\u0010=\u001a\u0004\be\u0010?R\u0017\u0010h\u001a\u0002058\u0006¢\u0006\f\n\u0004\b(\u00107\u001a\u0004\bg\u00109R\u0017\u0010j\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bK\u0010=\u001a\u0004\bi\u0010?R\u0017\u0010l\u001a\u0002058\u0006¢\u0006\f\n\u0004\bT\u00107\u001a\u0004\bk\u00109R\u0017\u0010n\u001a\u0002058\u0006¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\bm\u00109R\u0017\u0010p\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bo\u0010?R\u0017\u0010r\u001a\u0002058\u0006¢\u0006\f\n\u0004\bq\u00107\u001a\u0004\bq\u00109R\u0017\u0010t\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bs\u0010=\u001a\u0004\bs\u0010?R\u001d\u0010v\u001a\b\u0012\u0004\u0012\u00020\u00050Y8\u0006¢\u0006\f\n\u0004\b\u001c\u0010[\u001a\u0004\bu\u0010]R\u0017\u0010y\u001a\u00020;8\u0006¢\u0006\f\n\u0004\bw\u0010=\u001a\u0004\bx\u0010?R\u0017\u0010{\u001a\u0002058\u0006¢\u0006\f\n\u0004\bz\u00107\u001a\u0004\bz\u00109R\u0017\u0010}\u001a\u00020;8\u0006¢\u0006\f\n\u0004\b|\u0010=\u001a\u0004\b|\u0010?R\u0017\u0010\u007f\u001a\u0002058\u0006¢\u0006\f\n\u0004\b\n\u00107\u001a\u0004\b~\u00109R\u001a\u0010\u0082\u0001\u001a\u0002058\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u00107\u001a\u0005\b\u0081\u0001\u00109R\u001a\u0010\u0085\u0001\u001a\u00020;8\u0006¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010=\u001a\u0005\b\u0084\u0001\u0010?R\u001a\u0010\u0088\u0001\u001a\u0002058\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u00107\u001a\u0005\b\u0087\u0001\u00109R\u001a\u0010\u008b\u0001\u001a\u0002058\u0006¢\u0006\u000e\n\u0005\b\u0089\u0001\u00107\u001a\u0005\b\u008a\u0001\u00109R\u001a\u0010\u008e\u0001\u001a\u00020;8\u0006¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010=\u001a\u0005\b\u008d\u0001\u0010?R\u001a\u0010\u0091\u0001\u001a\u0002058\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u00107\u001a\u0005\b\u0090\u0001\u00109R\u001a\u0010\u0094\u0001\u001a\u0002058\u0006¢\u0006\u000e\n\u0005\b\u0092\u0001\u00107\u001a\u0005\b\u0093\u0001\u00109R\u001a\u0010\u0097\u0001\u001a\u00020;8\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010=\u001a\u0005\b\u0096\u0001\u0010?R \u0010\u009a\u0001\u001a\b\u0012\u0004\u0012\u00020\u00050Y8\u0006¢\u0006\u000e\n\u0005\b\u0098\u0001\u0010[\u001a\u0005\b\u0099\u0001\u0010]R\u001a\u0010\u009d\u0001\u001a\u00020;8\u0006¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010=\u001a\u0005\b\u009c\u0001\u0010?R!\u0010\u009f\u0001\u001a\u0011\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030\u009e\u0001\u0018\u00010\u00040%8F¢\u0006\u0006\u001a\u0004\bw\u0010)¨\u0006§\u0001"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Lze0/f;", "u", "", "Lv00/a;", "colors", "Lpf0/j;", "q0", "o0", "p0", "Landroid/widget/SeekBar;", "seekBar", "n0", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "data", "Lze0/a;", "t", "r0", "Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "a", "Lbg0/d;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", "mLightStripRepository", "Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "b", ExifInterface.LONGITUDE_WEST, "()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", "mLightingEffectRepository", "Landroidx/lifecycle/MutableLiveData;", "Lp20/a;", "", "c", "Landroidx/lifecycle/MutableLiveData;", "mApplyLightingEffectEvent", "Landroidx/lifecycle/LiveData;", "d", "Landroidx/lifecycle/LiveData;", "B", "()Landroidx/lifecycle/LiveData;", "applyLightingEffectEvent", "e", "Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "mOriginLightingEffectData", "Landroidx/databinding/ObservableField;", "", "f", "Landroidx/databinding/ObservableField;", "K", "()Landroidx/databinding/ObservableField;", "effectName", "Landroidx/databinding/ObservableInt;", "g", "Landroidx/databinding/ObservableInt;", "L", "()Landroidx/databinding/ObservableInt;", "effectType", "Landroidx/databinding/ObservableBoolean;", "i", "Landroidx/databinding/ObservableBoolean;", "M", "()Landroidx/databinding/ObservableBoolean;", "effectTypeVisible", "k", "a0", "repeatTimes", "o", "b0", "repeatTimesVisible", "p", "G", "direction", "q", "H", "directionVisible", "r", "i0", "transitionInMillis", "s", "m0", "transitionVisible", "v", "I", "durationInMillis", "w", "J", "durationVisible", "", "x", "Ljava/util/List;", "getSequenceColors", "()Ljava/util/List;", "sequenceColors", "y", "f0", "sequenceColorsVisible", "z", "N", LocalDBAbstractLightingEffect.EXPANSIONSTRATEGY, "O", "expansionStrategyVisible", "g0", "spreadNumber", "h0", "spreadNumberVisible", "k0", "transitionRangeStart", "j0", "transitionRangeEnd", "l0", "transitionRangeVisible", "P", "fadeOffInMillis", "Q", "fadeOffVisible", "getBackgroundsColors", "backgroundsColors", "X", "C", "backgroundsColorsVisible", "Y", "randomSeed", "Z", "randomSeedVisible", ExifInterface.LATITUDE_SOUTH, "hueRangeStart", "b1", "R", "hueRangeEnd", "i1", ExifInterface.GPS_DIRECTION_TRUE, "hueRangeVisible", "p1", "d0", "saturationRangeStart", "v1", "c0", "saturationRangeEnd", "x1", "e0", "saturationRangeVisible", "y1", ExifInterface.LONGITUDE_EAST, "brightnessRangeStart", "M1", "D", "brightnessRangeEnd", "V1", "F", "brightnessRangeVisible", "b2", "getInitStatesColors", "initStatesColors", "i2", "U", "initStatesColorsVisible", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "predefinedEffectListLiveData", "Landroid/app/Application;", "application", "Lcom/tplink/libtapoiotnetwork/ThingContext;", "iotDeviceContext", "<init>", "(Landroid/app/Application;Lcom/tplink/libtapoiotnetwork/ThingContext;)V", "p2", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectDebugViewModel extends AndroidViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ObservableBoolean expansionStrategyVisible;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ObservableInt spreadNumber;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ObservableBoolean spreadNumberVisible;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ObservableInt transitionRangeStart;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ObservableInt transitionRangeEnd;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final ObservableBoolean transitionRangeVisible;

    /* JADX INFO: renamed from: M1, reason: from kotlin metadata */
    private final ObservableInt brightnessRangeEnd;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final ObservableInt fadeOffInMillis;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final ObservableBoolean fadeOffVisible;

    /* JADX INFO: renamed from: V1, reason: from kotlin metadata */
    private final ObservableBoolean brightnessRangeVisible;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private final List<HSB> backgroundsColors;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final ObservableBoolean backgroundsColorsVisible;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private final ObservableInt randomSeed;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private final ObservableBoolean randomSeedVisible;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightStripRepository;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final bg0.d mLightingEffectRepository;

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt hueRangeEnd;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private final List<HSB> initStatesColors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<p20.a<Integer>> mApplyLightingEffectEvent;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final LiveData<p20.a<Integer>> applyLightingEffectEvent;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LightingEffectData mOriginLightingEffectData;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final ObservableField<String> effectName;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt effectType;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean effectTypeVisible;

    /* JADX INFO: renamed from: i1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean hueRangeVisible;

    /* JADX INFO: renamed from: i2, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean initStatesColorsVisible;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt repeatTimes;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean repeatTimesVisible;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt direction;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt hueRangeStart;

    /* JADX INFO: renamed from: p1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt saturationRangeStart;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean directionVisible;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt transitionInMillis;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean transitionVisible;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt durationInMillis;

    /* JADX INFO: renamed from: v1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt saturationRangeEnd;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean durationVisible;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final List<HSB> sequenceColors;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean saturationRangeVisible;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final ObservableBoolean sequenceColorsVisible;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt brightnessRangeStart;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final ObservableInt expansionStrategy;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    static final /* synthetic */ fg0.j<Object>[] f40373v2 = {kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightingEffectDebugViewModel.class, "mLightStripRepository", "getMLightStripRepository()Lcom/tplink/libtapoiotapi/repository/parent/LightStripRepository;", 0)), kotlin.jvm.internal.m.h(new PropertyReference1Impl(LightingEffectDebugViewModel.class, "mLightingEffectRepository", "getMLightingEffectRepository()Lcom/tplink/libtpnetwork/TPCloudNetwork/repository/LightingEffectRepository;", 0))};

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugViewModel$b", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Ls7/a;", "a", "Ls7/a;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements bg0.d<Object, LightingEffectRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightingEffectRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v2, types: [com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository, java.lang.Object, s7.a] */
        public b(TPBaseDeviceContext tPBaseDeviceContext) {
            ?? A = s7.b.a(tPBaseDeviceContext.getAccountContext(), LightingEffectRepository.class);
            kotlin.jvm.internal.j.g(A, "create<REPO>(accountContext, REPO::class.java)");
            this.mRepoValue = A;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightingEffectRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX INFO: compiled from: DelegateUtils.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00028\u00000\u0001J$\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightingEffectDebugViewModel$c", "Lbg0/d;", "", "thisRef", "Lfg0/j;", "property", "b", "(Ljava/lang/Object;Lfg0/j;)Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "a", "Lcom/tplink/libtpnetwork/IoTNetwork/repository/base/b;", "mRepoValue", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements bg0.d<Object, LightStripRepository> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final LightStripRepository mRepoValue;

        /* JADX WARN: Type inference failed for: r2v1, types: [com.tplink.libtapoiotapi.repository.parent.LightStripRepository, com.tplink.libtpnetwork.IoTNetwork.repository.base.b, java.lang.Object] */
        public c(ThingContext thingContext) {
            ?? C = com.tplink.libtpnetwork.IoTNetwork.repository.base.d.c(thingContext, LightStripRepository.class);
            kotlin.jvm.internal.j.g(C, "create(this@deviceRepository, REPO::class.java)");
            this.mRepoValue = C;
        }

        @Override // bg0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LightStripRepository getValue(Object thisRef, fg0.j<?> property) {
            kotlin.jvm.internal.j.h(thisRef, "thisRef");
            kotlin.jvm.internal.j.h(property, "property");
            return this.mRepoValue;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectDebugViewModel(Application application, ThingContext iotDeviceContext) {
        super(application);
        kotlin.jvm.internal.j.h(application, "application");
        kotlin.jvm.internal.j.h(iotDeviceContext, "iotDeviceContext");
        this.mLightStripRepository = new c(iotDeviceContext);
        this.mLightingEffectRepository = new b(iotDeviceContext);
        MutableLiveData<p20.a<Integer>> mutableLiveData = new MutableLiveData<>();
        this.mApplyLightingEffectEvent = mutableLiveData;
        this.applyLightingEffectEvent = mutableLiveData;
        this.effectName = new ObservableField<>();
        this.effectType = new ObservableInt(0);
        this.effectTypeVisible = new ObservableBoolean(true);
        this.repeatTimes = new ObservableInt(1);
        this.repeatTimesVisible = new ObservableBoolean(true);
        this.direction = new ObservableInt(0);
        this.directionVisible = new ObservableBoolean(true);
        this.transitionInMillis = new ObservableInt(1000);
        this.transitionVisible = new ObservableBoolean(true);
        this.durationInMillis = new ObservableInt(600);
        this.durationVisible = new ObservableBoolean(true);
        this.sequenceColors = new ArrayList();
        this.sequenceColorsVisible = new ObservableBoolean(true);
        this.expansionStrategy = new ObservableInt(2);
        this.expansionStrategyVisible = new ObservableBoolean(true);
        this.spreadNumber = new ObservableInt(1);
        this.spreadNumberVisible = new ObservableBoolean(true);
        this.transitionRangeStart = new ObservableInt(1);
        this.transitionRangeEnd = new ObservableInt(1000);
        this.transitionRangeVisible = new ObservableBoolean(true);
        this.fadeOffInMillis = new ObservableInt(10);
        this.fadeOffVisible = new ObservableBoolean(true);
        this.backgroundsColors = new ArrayList();
        this.backgroundsColorsVisible = new ObservableBoolean(true);
        this.randomSeed = new ObservableInt(24);
        this.randomSeedVisible = new ObservableBoolean(true);
        this.hueRangeStart = new ObservableInt(0);
        this.hueRangeEnd = new ObservableInt(360);
        this.hueRangeVisible = new ObservableBoolean(true);
        this.saturationRangeStart = new ObservableInt(0);
        this.saturationRangeEnd = new ObservableInt(100);
        this.saturationRangeVisible = new ObservableBoolean(true);
        this.brightnessRangeStart = new ObservableInt(0);
        this.brightnessRangeEnd = new ObservableInt(100);
        this.brightnessRangeVisible = new ObservableBoolean(true);
        this.initStatesColors = new ArrayList();
        this.initStatesColorsVisible = new ObservableBoolean(true);
    }

    private final LightStripRepository V() {
        return (LightStripRepository) this.mLightStripRepository.getValue(this, f40373v2[0]);
    }

    private final LightingEffectRepository W() {
        return (LightingEffectRepository) this.mLightingEffectRepository.getValue(this, f40373v2[1]);
    }

    private final ze0.f u() {
        return new ze0.f() { // from class: com.tplink.iot.devices.lightstrip.view.effects.q0
            @Override // ze0.f
            public final ze0.e a(ze0.a aVar) {
                return LightingEffectDebugViewModel.v(this.f40450a, aVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e v(final LightingEffectDebugViewModel this$0, ze0.a source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugViewModel$buildApplyLightingEffectEventTransformer$1$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(io.reactivex.disposables.b bVar) {
                invoke2(bVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(io.reactivex.disposables.b bVar) {
                this.this$0.mApplyLightingEffectEvent.postValue(new p20.a(100));
            }
        };
        ze0.a aVarL = source.o(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.r0
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectDebugViewModel.w(lVar, obj);
            }
        }).l(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.view.effects.s0
            @Override // df0.a
            public final void run() {
                LightingEffectDebugViewModel.y(this.f40454a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugViewModel$buildApplyLightingEffectEventTransformer$1$3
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
                this.this$0.mApplyLightingEffectEvent.postValue(new p20.a(300));
            }
        };
        return aVarL.m(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.t0
            @Override // df0.g
            public final void accept(Object obj) {
                LightingEffectDebugViewModel.z(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(LightingEffectDebugViewModel this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.mApplyLightingEffectEvent.postValue(new p20.a<>(200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final LightingEffectData A() {
        Integer[][] numArr;
        Integer[][] numArr2;
        LightingEffectData lightingEffectData = this.mOriginLightingEffectData;
        if (lightingEffectData == null) {
            lightingEffectData = new LightingEffectData();
        }
        lightingEffectData.f67957id = "01234567890123456789012345678901";
        String str = lightingEffectData.name;
        if (str == null) {
            str = "DebugLightingEffect";
        }
        lightingEffectData.name = str;
        lightingEffectData.custom = 1;
        String str2 = (String) CollectionsKt___CollectionsKt.O(h0.EffectTypes, this.effectType.get());
        if (str2 == null) {
            str2 = "sequence";
        }
        lightingEffectData.type = str2;
        lightingEffectData.enable = 1;
        Integer[][] numArr3 = null;
        lightingEffectData.repeat_times = this.repeatTimesVisible.get() ? Integer.valueOf(this.repeatTimes.get()) : null;
        lightingEffectData.direction = this.directionVisible.get() ? Integer.valueOf(this.direction.get() + 1) : null;
        lightingEffectData.expansion_strategy = this.expansionStrategyVisible.get() ? Integer.valueOf(this.expansionStrategy.get()) : null;
        lightingEffectData.transition = this.transitionVisible.get() ? Integer.valueOf(this.transitionInMillis.get()) : null;
        lightingEffectData.duration = this.durationVisible.get() ? Integer.valueOf(this.durationInMillis.get()) : null;
        lightingEffectData.spread = this.spreadNumberVisible.get() ? Integer.valueOf(this.spreadNumber.get()) : null;
        if (this.sequenceColorsVisible.get()) {
            List<HSB> list = this.sequenceColors;
            ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
            for (HSB hsb : list) {
                arrayList.add(new Integer[]{Integer.valueOf(hsb.getHue()), Integer.valueOf(hsb.getSaturation()), Integer.valueOf(hsb.getBrightness())});
            }
            numArr = (Integer[][]) arrayList.toArray(new Integer[0][]);
        } else {
            numArr = null;
        }
        lightingEffectData.sequence = numArr;
        lightingEffectData.transition_range = this.transitionRangeVisible.get() ? new Integer[]{Integer.valueOf(this.transitionRangeStart.get()), Integer.valueOf(this.transitionRangeEnd.get())} : null;
        lightingEffectData.fadeoff = this.fadeOffVisible.get() ? Integer.valueOf(this.fadeOffInMillis.get()) : null;
        if (this.backgroundsColorsVisible.get()) {
            List<HSB> list2 = this.backgroundsColors;
            ArrayList arrayList2 = new ArrayList(kotlin.collections.s.s(list2, 10));
            for (HSB hsb2 : list2) {
                arrayList2.add(new Integer[]{Integer.valueOf(hsb2.getHue()), Integer.valueOf(hsb2.getSaturation()), Integer.valueOf(hsb2.getBrightness())});
            }
            numArr2 = (Integer[][]) arrayList2.toArray(new Integer[0][]);
        } else {
            numArr2 = null;
        }
        lightingEffectData.backgrounds = numArr2;
        lightingEffectData.random_seed = this.randomSeedVisible.get() ? Integer.valueOf(this.randomSeed.get()) : null;
        lightingEffectData.hue_range = this.hueRangeVisible.get() ? new Integer[]{Integer.valueOf(this.hueRangeStart.get()), Integer.valueOf(this.hueRangeEnd.get())} : null;
        lightingEffectData.saturation_range = this.saturationRangeVisible.get() ? new Integer[]{Integer.valueOf(this.saturationRangeStart.get()), Integer.valueOf(this.saturationRangeEnd.get())} : null;
        lightingEffectData.brightness_range = this.brightnessRangeVisible.get() ? new Integer[]{Integer.valueOf(this.brightnessRangeStart.get()), Integer.valueOf(this.brightnessRangeEnd.get())} : null;
        if (this.initStatesColorsVisible.get()) {
            List<HSB> list3 = this.initStatesColors;
            ArrayList arrayList3 = new ArrayList(kotlin.collections.s.s(list3, 10));
            for (HSB hsb3 : list3) {
                arrayList3.add(new Integer[]{Integer.valueOf(hsb3.getHue()), Integer.valueOf(hsb3.getSaturation()), Integer.valueOf(hsb3.getBrightness())});
            }
            numArr3 = (Integer[][]) arrayList3.toArray(new Integer[0][]);
        }
        lightingEffectData.init_states = numArr3;
        return lightingEffectData;
    }

    public final LiveData<p20.a<Integer>> B() {
        return this.applyLightingEffectEvent;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final ObservableBoolean getBackgroundsColorsVisible() {
        return this.backgroundsColorsVisible;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final ObservableInt getBrightnessRangeEnd() {
        return this.brightnessRangeEnd;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final ObservableInt getBrightnessRangeStart() {
        return this.brightnessRangeStart;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final ObservableBoolean getBrightnessRangeVisible() {
        return this.brightnessRangeVisible;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final ObservableInt getDirection() {
        return this.direction;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final ObservableBoolean getDirectionVisible() {
        return this.directionVisible;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final ObservableInt getDurationInMillis() {
        return this.durationInMillis;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public final ObservableBoolean getDurationVisible() {
        return this.durationVisible;
    }

    public final ObservableField<String> K() {
        return this.effectName;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final ObservableInt getEffectType() {
        return this.effectType;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final ObservableBoolean getEffectTypeVisible() {
        return this.effectTypeVisible;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final ObservableInt getExpansionStrategy() {
        return this.expansionStrategy;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final ObservableBoolean getExpansionStrategyVisible() {
        return this.expansionStrategyVisible;
    }

    /* JADX INFO: renamed from: P, reason: from getter */
    public final ObservableInt getFadeOffInMillis() {
        return this.fadeOffInMillis;
    }

    /* JADX INFO: renamed from: Q, reason: from getter */
    public final ObservableBoolean getFadeOffVisible() {
        return this.fadeOffVisible;
    }

    /* JADX INFO: renamed from: R, reason: from getter */
    public final ObservableInt getHueRangeEnd() {
        return this.hueRangeEnd;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final ObservableInt getHueRangeStart() {
        return this.hueRangeStart;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public final ObservableBoolean getHueRangeVisible() {
        return this.hueRangeVisible;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final ObservableBoolean getInitStatesColorsVisible() {
        return this.initStatesColorsVisible;
    }

    public final LiveData<List<PredefinedEffect>> X() {
        return W().z0();
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final ObservableInt getRandomSeed() {
        return this.randomSeed;
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final ObservableBoolean getRandomSeedVisible() {
        return this.randomSeedVisible;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final ObservableInt getRepeatTimes() {
        return this.repeatTimes;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final ObservableBoolean getRepeatTimesVisible() {
        return this.repeatTimesVisible;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final ObservableInt getSaturationRangeEnd() {
        return this.saturationRangeEnd;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final ObservableInt getSaturationRangeStart() {
        return this.saturationRangeStart;
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final ObservableBoolean getSaturationRangeVisible() {
        return this.saturationRangeVisible;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final ObservableBoolean getSequenceColorsVisible() {
        return this.sequenceColorsVisible;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final ObservableInt getSpreadNumber() {
        return this.spreadNumber;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final ObservableBoolean getSpreadNumberVisible() {
        return this.spreadNumberVisible;
    }

    /* JADX INFO: renamed from: i0, reason: from getter */
    public final ObservableInt getTransitionInMillis() {
        return this.transitionInMillis;
    }

    /* JADX INFO: renamed from: j0, reason: from getter */
    public final ObservableInt getTransitionRangeEnd() {
        return this.transitionRangeEnd;
    }

    /* JADX INFO: renamed from: k0, reason: from getter */
    public final ObservableInt getTransitionRangeStart() {
        return this.transitionRangeStart;
    }

    /* JADX INFO: renamed from: l0, reason: from getter */
    public final ObservableBoolean getTransitionRangeVisible() {
        return this.transitionRangeVisible;
    }

    /* JADX INFO: renamed from: m0, reason: from getter */
    public final ObservableBoolean getTransitionVisible() {
        return this.transitionVisible;
    }

    public final void n0(SeekBar seekBar) {
        kotlin.jvm.internal.j.h(seekBar, "seekBar");
        switch (seekBar.getId()) {
            case R.id.seekBar_transition_range_end /* 2131367931 */:
                int i11 = this.transitionRangeStart.get();
                if (this.transitionRangeEnd.get() < i11) {
                    this.transitionRangeEnd.set(i11);
                }
                break;
            case R.id.seekBar_transition_range_start /* 2131367932 */:
                int i12 = this.transitionRangeEnd.get();
                if (this.transitionRangeStart.get() > i12) {
                    this.transitionRangeStart.set(i12);
                }
                break;
        }
    }

    public final void o0(List<HSB> colors) {
        kotlin.jvm.internal.j.h(colors, "colors");
        this.backgroundsColors.clear();
        this.backgroundsColors.addAll(colors);
    }

    public final void p0(List<HSB> colors) {
        kotlin.jvm.internal.j.h(colors, "colors");
        this.initStatesColors.clear();
        this.initStatesColors.addAll(colors);
    }

    public final void q0(List<HSB> colors) {
        kotlin.jvm.internal.j.h(colors, "colors");
        this.sequenceColors.clear();
        this.sequenceColors.addAll(colors);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r0(com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData r10) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.devices.lightstrip.view.effects.LightingEffectDebugViewModel.r0(com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData):void");
    }

    public final ze0.a t(LightingEffectData data) {
        kotlin.jvm.internal.j.h(data, "data");
        ze0.a aVarF = V().u3(data).f(u());
        kotlin.jvm.internal.j.g(aVarF, "mLightStripRepository.se…EffectEventTransformer())");
        return aVarF;
    }
}
