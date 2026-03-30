package com.tplink.iot.devices.lightstrip.view.effects;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.databinding.FragmentLightStripLightEffectsBinding;
import com.tplink.iot.devices.lightstrip.adapter.ColorPaintingAdapter;
import com.tplink.iot.devices.lightstrip.adapter.CustomizedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.NormalColorsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.lightingeffect.LightingEffectFactory;
import com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity;
import com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.LightStripLightingEffectViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTKasaViewModelFactory;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.IoTMVVMBaseFragment;
import com.tplink.libkasanetwork.bean.ALKasaDevice;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type;
import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import gr.a;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 u2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001vB\u0007¢\u0006\u0004\bs\u0010tJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J0\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0006H\u0002J\u0010\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002J\u0012\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0004H\u0002J\u0016\u0010 \u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002J\u0010\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001eH\u0002J\u0016\u0010$\u001a\u00020\u00042\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020#0\u001dH\u0002J\u001a\u0010'\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u0006H\u0002J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010(2\u0006\u0010&\u001a\u00020\u0006H\u0002J\b\u0010*\u001a\u00020)H\u0017J\u0012\u0010-\u001a\u00020\u00042\b\u0010,\u001a\u0004\u0018\u00010+H\u0016J\b\u0010.\u001a\u00020\u0004H\u0016J\b\u0010/\u001a\u00020\u0004H\u0016J\b\u00100\u001a\u00020\u0004H\u0016J\u000e\u00102\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u0006J\u0006\u00103\u001a\u00020\u0006J\u000e\u00106\u001a\u00020\u00042\u0006\u00105\u001a\u000204J\u000e\u00108\u001a\u00020\u00042\u0006\u00105\u001a\u000207J\u0006\u00109\u001a\u00020\u0004J\u0010\u0010\u0014\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u00010\nJ\b\u0010;\u001a\u0004\u0018\u00010\nR\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010P\u001a\u0004\u0018\u00010M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010S\u001a\b\u0012\u0004\u0012\u00020Q0<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010?R\u0016\u0010V\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010[\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010XR\u0018\u0010^\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0018\u0010a\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010d\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001b\u0010j\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u0018\u0010m\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010o\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010XR\u0016\u0010p\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010XR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010X¨\u0006w"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "Lcom/tplink/libbaseui/base/view/IoTMVVMBaseFragment;", "Lcom/tplink/iot/databinding/FragmentLightStripLightEffectsBinding;", "", "Lpf0/j;", "Gd", "", "de", "fe", "le", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightStateBean", "me", "Ke", "xe", "De", "Fe", "pc", "cp", "ce", "pe", "Ad", "Lir/a;", "data", "Ed", "Lcom/tplinkra/iot/devices/lightingeffects/model/DeviceLightingEffect;", "effect", "ud", "yd", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "effectList", "Ye", "", "je", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "Ze", "Lhr/a;", "createNew", "Wd", "Lhr/b;", "", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "initView", "Zc", "Vc", "edit", "ne", "Ld", "Lgr/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "ve", "Lt00/b;", "re", "Dd", "lightState", "Od", "", "Ljava/lang/Runnable;", "i", "Ljava/util/List;", "mPendingViewRunQueue", "Lcom/tplink/iot/devices/lightstrip/adapter/NormalColorsAdapter;", "k", "Lcom/tplink/iot/devices/lightstrip/adapter/NormalColorsAdapter;", "mNormalColorsAdapter", "Lcom/tplink/iot/devices/lightstrip/adapter/ColorPaintingAdapter;", "o", "Lcom/tplink/iot/devices/lightstrip/adapter/ColorPaintingAdapter;", "mColorPaintingAdapter", "Lcom/tplink/iot/devices/lightstrip/adapter/CustomizedEffectsAdapter;", "p", "Lcom/tplink/iot/devices/lightstrip/adapter/CustomizedEffectsAdapter;", "mCustomizedEffectsAdapter", "Lcom/tplink/iot/devices/lightstrip/adapter/PredefinedEffectsAdapter;", "q", "Lcom/tplink/iot/devices/lightstrip/adapter/PredefinedEffectsAdapter;", "mPredefinedEffectsAdapter", "Lhr/e;", "r", "mSpecialPredefinedEffects", "s", "I", "mPageMode", "v", "Z", "mIsSupportColorPainting", "w", "mInEdit", "x", "Lgr/b;", "mItemClickListener", "y", "Lt00/b;", "mLightTypeSelectListener", "z", "Lir/a;", "mSelectedEffectItem", "Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/LightStripLightingEffectViewModel;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lpf0/f;", "Sd", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/LightStripLightingEffectViewModel;", "mViewModel", "B", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "mInitialLightState", "H", "mCustomizedLoaded", "mPredefinedLoaded", "L", "mHasFixedColorTemp", "<init>", "()V", "P", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripLightingEffectFragment extends IoTMVVMBaseFragment<FragmentLightStripLightEffectsBinding> {

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private LightStateBean mInitialLightState;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean mCustomizedLoaded;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean mPredefinedLoaded;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean mHasFixedColorTemp;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private NormalColorsAdapter mNormalColorsAdapter;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private ColorPaintingAdapter mColorPaintingAdapter;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private CustomizedEffectsAdapter mCustomizedEffectsAdapter;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private PredefinedEffectsAdapter mPredefinedEffectsAdapter;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private int mPageMode;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean mInEdit;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private gr.b mItemClickListener;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private t00.b mLightTypeSelectListener;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private ir.a mSelectedEffectItem;
    public Map<Integer, View> M = new LinkedHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<Runnable> mPendingViewRunQueue = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private List<PredefinedEffectsItem> mSpecialPredefinedEffects = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean mIsSupportColorPainting = true;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LightStripLightingEffectViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.LightStripLightingEffectFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripLightingEffectViewModel invoke() {
            LightStripLightingEffectFragment lightStripLightingEffectFragment = this.this$0;
            String mDeviceIdMD5 = lightStripLightingEffectFragment.getMDeviceIdMD5();
            return (LightStripLightingEffectViewModel) (TPIoTClientManager.W0(mDeviceIdMD5) instanceof ALKasaDevice ? (AndroidViewModel) new ViewModelProvider(lightStripLightingEffectFragment, new IoTKasaViewModelFactory(lightStripLightingEffectFragment, mDeviceIdMD5)).get(LightStripLightingEffectViewModel.class) : (AndroidViewModel) new ViewModelProvider(lightStripLightingEffectFragment, new IoTViewModelFactory(lightStripLightingEffectFragment, mDeviceIdMD5)).get(LightStripLightingEffectViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.effects.LightStripLightingEffectFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment$a;", "", "", "deviceIdMD5", "", "pageMode", "", "supportColorPainting", "Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "a", "ARG_IS_SUPPORT_COLOR_PAINTING", "Ljava/lang/String;", "ARG_PAGE", "PAGE_ALL", "I", "PAGE_GROUP", "PAGE_TAB", "TAG_LOG", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public static /* synthetic */ LightStripLightingEffectFragment b(Companion companion, String str, int i11, boolean z11, int i12, Object obj) {
            if ((i12 & 4) != 0) {
                z11 = true;
            }
            return companion.a(str, i11, z11);
        }

        public final LightStripLightingEffectFragment a(String deviceIdMD5, int pageMode, boolean supportColorPainting) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            LightStripLightingEffectFragment lightStripLightingEffectFragment = new LightStripLightingEffectFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("ArgPage", pageMode);
            bundle.putString("device_id_md5", deviceIdMD5);
            bundle.putBoolean("ArgIsSupportColorPainting", supportColorPainting);
            lightStripLightingEffectFragment.setArguments(bundle);
            return lightStripLightingEffectFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LightStripLightingEffectFragment.Cd(LightStripLightingEffectFragment.this, false, false, false, false, 15, null);
            LightStripLightingEffectFragment.this.mSelectedEffectItem = null;
        }
    }

    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lpf0/j;", "run", "()V", "<anonymous>"}, k = 3, mv = {1, 7, 1})
    public static final class c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ LightStateBean f40348b;

        public c(LightStateBean lightStateBean) {
            this.f40348b = lightStateBean;
        }

        @Override // java.lang.Runnable
        public final void run() {
            LightStripLightingEffectFragment.this.me(this.f40348b);
        }
    }

    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment$d", "Lgr/a;", "Lhr/a;", "data", "", "pos", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements gr.a<ColorPaintingItem> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ColorPaintingAdapter f40350b;

        d(ColorPaintingAdapter colorPaintingAdapter) {
            this.f40350b = colorPaintingAdapter;
        }

        @Override // gr.a
        public void a() {
            LightStripLightingEffectFragment.this.Wd(null, true);
        }

        @Override // gr.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(ColorPaintingItem data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            if (LightStripLightingEffectFragment.this.mInEdit) {
                LightStripLightingEffectFragment.this.Wd(data, false);
                return;
            }
            LightStripLightingEffectFragment.Cd(LightStripLightingEffectFragment.this, false, false, false, false, 13, null);
            LightStripLightingEffectFragment.this.Ed(data);
            this.f40350b.R(i11);
        }
    }

    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\t"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment$e", "Lgr/a;", "Lhr/b;", "data", "", "pos", "Lpf0/j;", "c", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class e implements gr.a<CustomizedEffectsItem> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomizedEffectsAdapter f40352b;

        e(CustomizedEffectsAdapter customizedEffectsAdapter) {
            this.f40352b = customizedEffectsAdapter;
        }

        @Override // gr.a
        public void a() {
            LightStripLightingEffectFragment.this.ce(null, true);
        }

        @Override // gr.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(CustomizedEffectsItem data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            if (LightStripLightingEffectFragment.this.mInEdit) {
                LightStripLightingEffectFragment.this.ce(data, false);
                return;
            }
            LightStripLightingEffectFragment.Cd(LightStripLightingEffectFragment.this, false, false, false, false, 11, null);
            LightStripLightingEffectFragment.this.Ed(data);
            this.f40352b.R(i11);
        }
    }

    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment$f", "Lgr/a;", "Lhr/e;", "data", "", "pos", "Lpf0/j;", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class f implements gr.a<PredefinedEffectsItem> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PredefinedEffectsAdapter f40354b;

        f(PredefinedEffectsAdapter predefinedEffectsAdapter) {
            this.f40354b = predefinedEffectsAdapter;
        }

        @Override // gr.a
        public void a() {
            a.C0507a.a(this);
        }

        @Override // gr.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(PredefinedEffectsItem data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            LightStripLightingEffectFragment.Cd(LightStripLightingEffectFragment.this, false, false, false, false, 7, null);
            LightStripLightingEffectFragment.this.Ed(data);
            this.f40354b.R(i11);
        }
    }

    /* JADX INFO: compiled from: LightStripLightingEffectFragment.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment$g", "Lgr/a;", "Lhr/d;", "data", "", "pos", "Lpf0/j;", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class g implements gr.a<NormalColorItem> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ NormalColorsAdapter f40356b;

        g(NormalColorsAdapter normalColorsAdapter) {
            this.f40356b = normalColorsAdapter;
        }

        @Override // gr.a
        public void a() {
            a.C0507a.a(this);
        }

        @Override // gr.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(NormalColorItem data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            LightStripLightingEffectFragment.Cd(LightStripLightingEffectFragment.this, false, false, false, false, 14, null);
            LightStripLightingEffectFragment.this.Ed(data);
            this.f40356b.R(i11);
        }
    }

    private final void Ad(boolean z11, boolean z12, boolean z13, boolean z14) {
        PredefinedEffectsAdapter predefinedEffectsAdapter;
        CustomizedEffectsAdapter customizedEffectsAdapter;
        ColorPaintingAdapter colorPaintingAdapter;
        NormalColorsAdapter normalColorsAdapter;
        if (z11 && (normalColorsAdapter = this.mNormalColorsAdapter) != null) {
            normalColorsAdapter.C();
        }
        if (z12 && (colorPaintingAdapter = this.mColorPaintingAdapter) != null) {
            colorPaintingAdapter.C();
        }
        if (z13 && (customizedEffectsAdapter = this.mCustomizedEffectsAdapter) != null) {
            customizedEffectsAdapter.C();
        }
        if (!z14 || (predefinedEffectsAdapter = this.mPredefinedEffectsAdapter) == null) {
            return;
        }
        predefinedEffectsAdapter.C();
    }

    static /* synthetic */ void Cd(LightStripLightingEffectFragment lightStripLightingEffectFragment, boolean z11, boolean z12, boolean z13, boolean z14, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        if ((i11 & 4) != 0) {
            z13 = true;
        }
        if ((i11 & 8) != 0) {
            z14 = true;
        }
        lightStripLightingEffectFragment.Ad(z11, z12, z13, z14);
    }

    private final void De() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        CustomizedEffectsAdapter customizedEffectsAdapter = new CustomizedEffectsAdapter(contextRequireContext, kotlin.collections.r.i(), 0, 4, null);
        customizedEffectsAdapter.U(new e(customizedEffectsAdapter));
        this.mCustomizedEffectsAdapter = customizedEffectsAdapter;
        RecyclerView setupCustomizedEffectsAdapter$lambda$11 = getMBinding().f33428c;
        setupCustomizedEffectsAdapter$lambda$11.setAdapter(this.mCustomizedEffectsAdapter);
        kotlin.jvm.internal.j.g(setupCustomizedEffectsAdapter$lambda$11, "setupCustomizedEffectsAdapter$lambda$11");
        com.tplink.iot.Utils.extension.z.m(setupCustomizedEffectsAdapter$lambda$11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ed(ir.a aVar) {
        t00.b bVar = this.mLightTypeSelectListener;
        if (bVar != null) {
            bVar.ra(2, true);
        }
        this.mSelectedEffectItem = aVar;
        if (aVar instanceof NormalColorItem) {
            gr.b bVar2 = this.mItemClickListener;
            if (bVar2 != null) {
                bVar2.Ud((NormalColorItem) aVar);
                return;
            }
            return;
        }
        if (aVar instanceof ColorPaintingItem) {
            gr.b bVar3 = this.mItemClickListener;
            if (bVar3 != null) {
                bVar3.pf((ColorPaintingItem) aVar);
            }
            CustomizedEffect customizedEffect = ((ColorPaintingItem) aVar).getCustomizedEffect();
            ud(customizedEffect != null ? cr.d.I(customizedEffect) : null);
            return;
        }
        if (aVar instanceof CustomizedEffectsItem) {
            gr.b bVar4 = this.mItemClickListener;
            if (bVar4 != null) {
                bVar4.z3((CustomizedEffectsItem) aVar);
            }
            CustomizedEffect customizedEffect2 = ((CustomizedEffectsItem) aVar).getCustomizedEffect();
            ud(customizedEffect2 != null ? cr.d.I(customizedEffect2) : null);
            return;
        }
        if (aVar instanceof PredefinedEffectsItem) {
            gr.b bVar5 = this.mItemClickListener;
            if (bVar5 != null) {
                bVar5.n8((PredefinedEffectsItem) aVar);
            }
            PredefinedEffect predefinedEffect = ((PredefinedEffectsItem) aVar).getPredefinedEffect();
            ud(predefinedEffect != null ? cr.d.J(predefinedEffect) : null);
        }
    }

    private final void Fe() {
        int[] iArrN = jr.b.n(Sd().getColorTempRange());
        boolean zL = jr.b.l(Sd().getColorTempRange(), Sd().getIsSupportColorTemp());
        this.mHasFixedColorTemp = zL;
        if (zL) {
            this.mSpecialPredefinedEffects.add(PredefinedEffectsAdapter.INSTANCE.a(iArrN[0]));
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        PredefinedEffectsAdapter predefinedEffectsAdapter = new PredefinedEffectsAdapter(contextRequireContext, this.mSpecialPredefinedEffects, 0, 4, null);
        predefinedEffectsAdapter.U(new f(predefinedEffectsAdapter));
        this.mPredefinedEffectsAdapter = predefinedEffectsAdapter;
        RecyclerView setupPredefinedEffectsAdapter$lambda$13 = getMBinding().f33429d;
        setupPredefinedEffectsAdapter$lambda$13.setAdapter(this.mPredefinedEffectsAdapter);
        kotlin.jvm.internal.j.g(setupPredefinedEffectsAdapter$lambda$13, "setupPredefinedEffectsAdapter$lambda$13");
        com.tplink.iot.Utils.extension.z.m(setupPredefinedEffectsAdapter$lambda$13);
    }

    private final void Gd() {
        qb0.a.q("LightingEffectF", "executeViewRunQueue");
        if (!this.mPendingViewRunQueue.isEmpty()) {
            Iterator<Runnable> it = this.mPendingViewRunQueue.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        this.mPendingViewRunQueue.clear();
    }

    private final void Ke() {
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (Pair<LightStateBean, Integer> pair : NormalColorsAdapter.INSTANCE.a()) {
            arrayList.add(new NormalColorItem(pair.getSecond().intValue(), pair.getFirst()));
        }
        if (Sd().getIsKasaDevice() || !Sd().getIsSupportColorTemp()) {
            if (Sd().getIsKasaDevice()) {
                Pair<LightStateBean, Integer>[] pairArrQ = Sd().q();
                int length = pairArrQ.length;
                while (i11 < length) {
                    Pair<LightStateBean, Integer> pair2 = pairArrQ[i11];
                    arrayList.add(new NormalColorItem(pair2.getSecond().intValue(), pair2.getFirst()));
                    i11++;
                }
            }
        } else if (jr.b.k(Sd().getColorTempRange(), Sd().getIsSupportColorTemp())) {
            Pair<LightStateBean, Integer>[] pairArrB = NormalColorsAdapter.INSTANCE.b();
            int length2 = pairArrB.length;
            while (i11 < length2) {
                Pair<LightStateBean, Integer> pair3 = pairArrB[i11];
                arrayList.add(new NormalColorItem(pair3.getSecond().intValue(), pair3.getFirst()));
                i11++;
            }
        } else {
            Pair<LightStateBean, Integer> pairF = NormalColorsAdapter.INSTANCE.f();
            arrayList.add(new NormalColorItem(pairF.getSecond().intValue(), pairF.getFirst()));
        }
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        NormalColorsAdapter normalColorsAdapter = new NormalColorsAdapter(contextRequireContext, arrayList, 0, 4, null);
        normalColorsAdapter.U(new g(normalColorsAdapter));
        this.mNormalColorsAdapter = normalColorsAdapter;
        RecyclerView setupPresetColorsAdapter$lambda$7 = getMBinding().f33427b;
        setupPresetColorsAdapter$lambda$7.setAdapter(this.mNormalColorsAdapter);
        kotlin.jvm.internal.j.g(setupPresetColorsAdapter$lambda$7, "setupPresetColorsAdapter$lambda$7");
        com.tplink.iot.Utils.extension.z.m(setupPresetColorsAdapter$lambda$7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(LightStripLightingEffectFragment this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (list != null) {
            this$0.Ye(list);
        }
    }

    private final LightStripLightingEffectViewModel Sd() {
        return (LightStripLightingEffectViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ve(LightStripLightingEffectFragment this$0, List list) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (list != null) {
            this$0.Ze(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Wd(ColorPaintingItem colorPaintingItem, boolean z11) {
        int i11 = !z11 ? 1 : 0;
        ColorPaintingMakeActivity.Companion aVar = ColorPaintingMakeActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        startActivity(aVar.a(contextRequireContext, getMDeviceIdMD5(), i11, colorPaintingItem != null ? colorPaintingItem.e() : null));
    }

    private final void Ye(List<? extends CustomizedEffect> list) {
        this.mCustomizedLoaded = true;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean zW = Sd().w();
        for (CustomizedEffect customizedEffect : list) {
            List<Integer> listP = cr.d.p(customizedEffect);
            if (customizedEffect.getType() != Type.PULSE || zW) {
                if (cr.d.s(customizedEffect)) {
                    Pair<List<Integer>, List<Integer>> pairG = LightingEffectFactory.f40185a.g(listP);
                    arrayList.add(new ColorPaintingItem(je(customizedEffect), CollectionsKt___CollectionsKt.q0(pairG.component1()), CollectionsKt___CollectionsKt.q0(pairG.component2()), customizedEffect));
                } else {
                    arrayList2.add(new CustomizedEffectsItem(je(customizedEffect), CollectionsKt___CollectionsKt.q0(listP), customizedEffect));
                }
            }
        }
        ColorPaintingAdapter colorPaintingAdapter = this.mColorPaintingAdapter;
        if (colorPaintingAdapter != null) {
            colorPaintingAdapter.V(arrayList);
        }
        CustomizedEffectsAdapter customizedEffectsAdapter = this.mCustomizedEffectsAdapter;
        if (customizedEffectsAdapter != null) {
            customizedEffectsAdapter.V(arrayList2);
        }
        yd();
        le();
    }

    private final void Ze(List<? extends PredefinedEffect> list) {
        this.mPredefinedLoaded = true;
        ArrayList arrayList = new ArrayList();
        boolean zW = Sd().w();
        for (PredefinedEffect predefinedEffect : list) {
            LightingEffectMeta meta = predefinedEffect.getMeta();
            String alias = meta != null ? meta.getAlias() : null;
            if (alias != null && (predefinedEffect.getType() != Type.PULSE || zW)) {
                PredefinedEffectsItem predefinedEffectsItemB = PredefinedEffectsAdapter.INSTANCE.b(alias);
                if (predefinedEffectsItemB != null) {
                    predefinedEffectsItemB.l(predefinedEffect);
                    arrayList.add(predefinedEffectsItemB);
                }
            }
        }
        arrayList.addAll(0, this.mSpecialPredefinedEffects);
        PredefinedEffectsAdapter predefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (predefinedEffectsAdapter != null) {
            predefinedEffectsAdapter.V(arrayList);
        }
        yd();
        le();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ce(CustomizedEffectsItem customizedEffectsItem, boolean z11) {
        int i11 = !z11 ? 1 : 0;
        CustomizedEffectsMakeActivity.Companion aVar = CustomizedEffectsMakeActivity.INSTANCE;
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        startActivity(aVar.a(contextRequireContext, getMDeviceIdMD5(), i11, customizedEffectsItem != null ? customizedEffectsItem.e() : null));
    }

    private final boolean de() {
        return this.mPageMode == 0;
    }

    private final boolean fe() {
        return this.mPageMode == 2;
    }

    private final String je(CustomizedEffect effect) {
        LightingEffectMeta meta = effect.getMeta();
        String alias = meta != null ? meta.getAlias() : null;
        return alias == null ? "" : alias;
    }

    private final void le() {
        if (this.mCustomizedLoaded && this.mPredefinedLoaded) {
            me(this.mInitialLightState);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void me(LightStateBean lightStateBean) {
        PredefinedEffectsAdapter predefinedEffectsAdapter;
        if (lightStateBean == null) {
            return;
        }
        LightingEffectData lightingEffectData = lightStateBean.getLightingEffectData();
        if (lightingEffectData != null) {
            String str = lightingEffectData.f67957id;
            ColorPaintingAdapter colorPaintingAdapter = this.mColorPaintingAdapter;
            if (colorPaintingAdapter != null) {
                colorPaintingAdapter.T(str);
            }
            CustomizedEffectsAdapter customizedEffectsAdapter = this.mCustomizedEffectsAdapter;
            if (customizedEffectsAdapter != null) {
                customizedEffectsAdapter.T(str);
            }
            PredefinedEffectsAdapter predefinedEffectsAdapter2 = this.mPredefinedEffectsAdapter;
            if (predefinedEffectsAdapter2 != null) {
                predefinedEffectsAdapter2.T(str);
            }
        } else if (this.mHasFixedColorTemp && lightStateBean.getColorTemp() != 0 && (predefinedEffectsAdapter = this.mPredefinedEffectsAdapter) != null) {
            predefinedEffectsAdapter.T("PredefinedEffect_Daylight");
        }
        yd();
    }

    private final void xe() {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.g(contextRequireContext, "requireContext()");
        ColorPaintingAdapter colorPaintingAdapter = new ColorPaintingAdapter(contextRequireContext, kotlin.collections.r.i(), 0, 4, null);
        colorPaintingAdapter.U(new d(colorPaintingAdapter));
        this.mColorPaintingAdapter = colorPaintingAdapter;
        RecyclerView setupColorPaintingAdapter$lambda$9 = getMBinding().f33426a;
        setupColorPaintingAdapter$lambda$9.setAdapter(this.mColorPaintingAdapter);
        kotlin.jvm.internal.j.g(setupColorPaintingAdapter$lambda$9, "setupColorPaintingAdapter$lambda$9");
        com.tplink.iot.Utils.extension.z.m(setupColorPaintingAdapter$lambda$9);
    }

    private final void yd() {
        PredefinedEffectsItem predefinedEffectsItemL;
        CustomizedEffectsItem customizedEffectsItemL;
        ColorPaintingItem colorPaintingItemL;
        NormalColorsAdapter normalColorsAdapter;
        NormalColorItem normalColorItemL;
        if (de() && (normalColorsAdapter = this.mNormalColorsAdapter) != null && (normalColorItemL = normalColorsAdapter.L()) != null) {
            this.mSelectedEffectItem = normalColorItemL;
        }
        ColorPaintingAdapter colorPaintingAdapter = this.mColorPaintingAdapter;
        if (colorPaintingAdapter != null && (colorPaintingItemL = colorPaintingAdapter.L()) != null) {
            this.mSelectedEffectItem = colorPaintingItemL;
        }
        CustomizedEffectsAdapter customizedEffectsAdapter = this.mCustomizedEffectsAdapter;
        if (customizedEffectsAdapter != null && (customizedEffectsItemL = customizedEffectsAdapter.L()) != null) {
            this.mSelectedEffectItem = customizedEffectsItemL;
        }
        PredefinedEffectsAdapter predefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (predefinedEffectsAdapter == null || (predefinedEffectsItemL = predefinedEffectsAdapter.L()) == null) {
            return;
        }
        this.mSelectedEffectItem = predefinedEffectsItemL;
    }

    public final void Dd() {
        if (!getMIsViewCreated()) {
            this.mPendingViewRunQueue.add(new b());
            return;
        }
        qb0.a.q("LightingEffectF", "executeOrPostViewRunnable directly");
        Cd(this, false, false, false, false, 15, null);
        this.mSelectedEffectItem = null;
    }

    /* JADX INFO: renamed from: Ld, reason: from getter */
    public final boolean getMInEdit() {
        return this.mInEdit;
    }

    public final LightStateBean Od() {
        ir.a aVar = this.mSelectedEffectItem;
        if (aVar != null) {
            return ir.b.b(aVar, Sd().getIsSupportColorPainting());
        }
        return null;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Vc() {
        Sd().y();
        Sd().z();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void Zc() {
        Sd().p().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.f0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripLightingEffectFragment.Le(this.f40418a, (List) obj);
            }
        });
        Sd().s().observe(getViewLifecycleOwner(), new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.g0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LightStripLightingEffectFragment.Ve(this.f40420a, (List) obj);
            }
        });
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void _$_clearFindViewByIdCache() {
        this.M.clear();
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    @LayoutRes
    public int getLayoutId() {
        return R.layout.fragment_light_strip_light_effects;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment
    public void initView() {
        super.initView();
        TextView textView = getMBinding().f33431f;
        kotlin.jvm.internal.j.g(textView, "mBinding.tvColors");
        textView.setVisibility(de() ? 0 : 8);
        RecyclerView recyclerView = getMBinding().f33427b;
        kotlin.jvm.internal.j.g(recyclerView, "mBinding.rvColorPresets");
        recyclerView.setVisibility(de() ? 0 : 8);
        boolean z11 = true;
        if (!com.tplink.libbaseui.base.core.m.i() ? !(Sd().getIsSupportColorPainting() || fe()) : !(Sd().getIsSupportColorPainting() || (fe() && this.mIsSupportColorPainting))) {
            z11 = false;
        }
        TextView textView2 = getMBinding().f33430e;
        kotlin.jvm.internal.j.g(textView2, "mBinding.tvColorPainting");
        textView2.setVisibility(z11 ? 0 : 8);
        RecyclerView recyclerView2 = getMBinding().f33426a;
        kotlin.jvm.internal.j.g(recyclerView2, "mBinding.rvColorPainting");
        recyclerView2.setVisibility(z11 ? 0 : 8);
        if (de()) {
            Ke();
        }
        if (z11) {
            xe();
        }
        De();
        Fe();
        Gd();
    }

    public final void ne(boolean z11) {
        if (this.mInEdit != z11) {
            this.mInEdit = z11;
            NormalColorsAdapter normalColorsAdapter = this.mNormalColorsAdapter;
            if (normalColorsAdapter != null) {
                normalColorsAdapter.j0(!z11);
            }
            ColorPaintingAdapter colorPaintingAdapter = this.mColorPaintingAdapter;
            if (colorPaintingAdapter != null) {
                colorPaintingAdapter.f0(this.mInEdit);
            }
            CustomizedEffectsAdapter customizedEffectsAdapter = this.mCustomizedEffectsAdapter;
            if (customizedEffectsAdapter != null) {
                customizedEffectsAdapter.f0(this.mInEdit);
            }
            PredefinedEffectsAdapter predefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
            if (predefinedEffectsAdapter != null) {
                predefinedEffectsAdapter.e0(!this.mInEdit);
            }
        }
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mPageMode = arguments != null ? arguments.getInt("ArgPage", 0) : 0;
        Bundle arguments2 = getArguments();
        this.mIsSupportColorPainting = arguments2 != null ? arguments2.getBoolean("ArgIsSupportColorPainting", true) : true;
    }

    @Override // com.tplink.libbaseui.base.view.IoTMVVMBaseFragment, com.tplink.libbaseui.base.core.BaseFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final void pe(LightStateBean lightStateBean) {
        this.mInitialLightState = lightStateBean;
        if (!getMIsViewCreated()) {
            this.mPendingViewRunQueue.add(new c(lightStateBean));
        } else {
            qb0.a.q("LightingEffectF", "executeOrPostViewRunnable directly");
            me(lightStateBean);
        }
    }

    public final void re(t00.b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mLightTypeSelectListener = listener;
    }

    public final void ve(gr.b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mItemClickListener = listener;
    }

    private final void ud(DeviceLightingEffect deviceLightingEffect) {
    }
}
