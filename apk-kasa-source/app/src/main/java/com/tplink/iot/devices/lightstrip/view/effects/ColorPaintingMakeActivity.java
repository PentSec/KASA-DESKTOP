package com.tplink.iot.devices.lightstrip.view.effects;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import androidx.annotation.ColorInt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.cloud.bean.kasadatamigration.MigrationParams;
import com.tplink.iot.databinding.ActivityColorPaintingMakeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.lightstrip.lightingeffect.ColorPaintingSegment;
import com.tplink.iot.devices.lightstrip.lightingeffect.LightingEffectFactory;
import com.tplink.iot.devices.lightstrip.lightingeffect.common.KasaLightState;
import com.tplink.iot.devices.lightstrip.view.effects.ColorPickerDialogFragment;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.ColorPaintingMakeViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.LightStripLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.AbstractLightingEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.ExpansionStrategy;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Segment;
import com.tplinkra.iot.events.EventConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import org.simpleframework.xml.strategy.Name;
import v00.HSB;

/* JADX INFO: compiled from: ColorPaintingMakeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010!\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 g2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001EB\u0007¢\u0006\u0004\be\u0010fJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\u0012\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016J\u0012\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0014J\"\u0010\u001e\u001a\u00020\u00072\b\b\u0001\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0016J\b\u0010\u001f\u001a\u00020\u0007H\u0002J\u0010\u0010!\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\u0007H\u0002J\b\u0010&\u001a\u00020\u0007H\u0002J\b\u0010'\u001a\u00020\u0007H\u0002J\b\u0010(\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0005H\u0002J\b\u0010+\u001a\u00020\u0007H\u0002J\u0010\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020,H\u0002J\u0010\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u0010\u00100\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0005H\u0002J\b\u00101\u001a\u00020\u0007H\u0002J\u0018\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u0005H\u0002J\u001e\u00109\u001a\u00020\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00108\u001a\u000207H\u0002J\"\u0010<\u001a\b\u0012\u0004\u0012\u000205042\u0006\u0010:\u001a\u00020\u00052\n\b\u0002\u0010#\u001a\u0004\u0018\u00010;H\u0002J8\u0010A\u001a\b\u0012\u0004\u0012\u000205042\b\b\u0002\u0010=\u001a\u00020\u00052\u0006\u0010>\u001a\u00020\u00052\f\u0010?\u001a\b\u0012\u0004\u0012\u000207042\b\b\u0002\u0010@\u001a\u00020\u000eH\u0002J \u0010B\u001a\b\u0012\u0004\u0012\u000207042\u0006\u0010>\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010;H\u0002J\u0018\u0010D\u001a\u00020;2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010C\u001a\u00020;H\u0002R\u0016\u0010G\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010J\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u0002050K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010S\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010FR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010V\u001a\u0004\b_\u0010`R\u0014\u0010d\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bb\u0010c¨\u0006h"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPaintingMakeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityColorPaintingMakeBinding;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPickerDialogFragment$b;", "", "getLayoutId", "Lpf0/j;", "initData", "setupDataBinding", "initView", "subscribeToViewModel", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "color", "hue", "sat", "jd", "Dh", "stripLen", "Lh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/AbstractLightingEffect;", "effect", "Mh", "Nh", "qh", "Rh", "vh", "code", "Oh", "Ch", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "Uh", "Vh", "Th", "Ph", "idx", "Sh", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/ColorPaintingSegment;", "colorSegments", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "paintToolValue", "xh", "deviceLength", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/LightStripLightingEffect;", "sh", "start", Name.LENGTH, "lightStates", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "rh", "yh", MigrationParams.Trait.LIGHTING_EFFECT, "wh", "a", "I", "mMode", "b", "Landroid/view/MenuItem;", "mSaveMenuBtn", "", "c", "Ljava/util/List;", "mColorPaintingSegments", "d", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "mPaintToolValue", "e", "offColor", "Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/ColorPaintingMakeViewModel;", "f", "Lpf0/f;", "Bh", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/ColorPaintingMakeViewModel;", "mViewModel", "g", "Ljava/lang/String;", "mEffectId", "Lcr/e;", "i", "zh", "()Lcr/e;", "mDeviceLightingEffectsHelper", "Ah", "()Z", "mInEditMode", "<init>", "()V", "o", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class ColorPaintingMakeActivity extends IoTMVVMBaseActivity<ActivityColorPaintingMakeBinding> implements View.OnClickListener, ColorPickerDialogFragment.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f40283p = new HSB(40, 100, 100).f();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final KasaLightState f40284q = KasaLightState.builder().q(40).s(100).n(100).r(1).o();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final KasaLightState f40285r = KasaLightState.builder().q(0).s(0).n(0).o();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenuBtn;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private KasaLightState mPaintToolValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int offColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private String mEffectId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mDeviceLightingEffectsHelper;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<Integer, View> f40294k = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final List<ColorPaintingSegment> mColorPaintingSegments = new ArrayList();

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ColorPaintingMakeActivity.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u001c\u0010\u0016\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\n \u0015*\u0004\u0018\u00010\u00140\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/ColorPaintingMakeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", RtspHeaders.Values.MODE, "effectId", "Landroid/content/Intent;", "a", "DEFAULT_BRIGHTNESS", "I", "DEFAULT_COLOR", "DEFAULT_HUE", "", "DEFAULT_RATE_LIMIT_PERIOD", "D", "DEFAULT_RELAY_STATE", "DEFAULT_SATURATION", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "kotlin.jvm.PlatformType", "DEFAULT_VALUE", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/common/KasaLightState;", "OFF_VALUE", "TAG_COLOR_PICKER", "Ljava/lang/String;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String deviceIdMD5, int mode, String effectId) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) ColorPaintingMakeActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("ModeExtra", mode);
            intent.putExtra("EffectIdExtra", effectId);
            return intent;
        }

        private Companion() {
        }
    }

    public ColorPaintingMakeActivity() {
        KasaLightState DEFAULT_VALUE = f40284q;
        kotlin.jvm.internal.j.g(DEFAULT_VALUE, "DEFAULT_VALUE");
        this.mPaintToolValue = DEFAULT_VALUE;
        this.offColor = Color.parseColor("#ff9b9b9b");
        this.mViewModel = kotlin.b.b(new yf0.a<ColorPaintingMakeViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$mViewModel$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final ColorPaintingMakeViewModel invoke() {
                ColorPaintingMakeActivity colorPaintingMakeActivity = this.this$0;
                return (ColorPaintingMakeViewModel) ((AndroidViewModel) new ViewModelProvider(colorPaintingMakeActivity, new IoTViewModelFactory(colorPaintingMakeActivity, colorPaintingMakeActivity.getMDeviceIdMD5())).get(ColorPaintingMakeViewModel.class));
            }
        });
        this.mDeviceLightingEffectsHelper = kotlin.b.b(new yf0.a<cr.e>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$mDeviceLightingEffectsHelper$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // yf0.a
            public final cr.e invoke() {
                return new cr.e();
            }
        });
    }

    private final boolean Ah() {
        return this.mMode == 1;
    }

    private final ColorPaintingMakeViewModel Bh() {
        return (ColorPaintingMakeViewModel) this.mViewModel.getValue();
    }

    private final void Ch() {
        startActivityForResult(EditEffectNameActivity.INSTANCE.a(this, Bh().getEffectName()), 1);
    }

    private final void Dh() {
        if (!Ah()) {
            ze0.q<Integer> qVarO = Bh().O();
            final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$loadEffect$5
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
                    com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
                }
            };
            ze0.q<Integer> qVarO0 = qVarO.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.i
                @Override // df0.g
                public final void accept(Object obj) {
                    ColorPaintingMakeActivity.Ih(lVar, obj);
                }
            }).o0(bf0.a.a());
            final yf0.l<Integer, pf0.j> lVar2 = new yf0.l<Integer, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$loadEffect$6
                {
                    super(1);
                }

                @Override // yf0.l
                public /* bridge */ /* synthetic */ pf0.j invoke(Integer num) {
                    invoke2(num);
                    return pf0.j.f86523a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Integer it) {
                    com.tplink.iot.Utils.extension.l.j();
                    ColorPaintingMakeActivity colorPaintingMakeActivity = this.this$0;
                    kotlin.jvm.internal.j.g(it, "it");
                    colorPaintingMakeActivity.Lh(it.intValue());
                }
            };
            ze0.q<Integer> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.j
                @Override // df0.g
                public final void accept(Object obj) {
                    ColorPaintingMakeActivity.Jh(lVar2, obj);
                }
            });
            final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$loadEffect$7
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
                    com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
                }
            };
            qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.k
                @Override // df0.g
                public final void accept(Object obj) {
                    ColorPaintingMakeActivity.Kh(lVar3, obj);
                }
            }).L0();
            return;
        }
        String str = this.mEffectId;
        if (str == null) {
            return;
        }
        ze0.q qVarM1 = ze0.q.m1(Bh().O(), Bh().G(str), new df0.c() { // from class: com.tplink.iot.devices.lightstrip.view.effects.e
            @Override // df0.c
            public final Object apply(Object obj, Object obj2) {
                return ColorPaintingMakeActivity.Eh((Integer) obj, (CustomizedEffect) obj2);
            }
        });
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar4 = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$loadEffect$2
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
                com.tplink.iot.Utils.extension.l.x(this.this$0, null, 1, null);
            }
        };
        ze0.q qVarO02 = qVarM1.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.f
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeActivity.Fh(lVar4, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<Pair<? extends Integer, ? extends CustomizedEffect>, pf0.j> lVar5 = new yf0.l<Pair<? extends Integer, ? extends CustomizedEffect>, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$loadEffect$3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Pair<? extends Integer, ? extends CustomizedEffect> pair) {
                invoke2((Pair<Integer, ? extends CustomizedEffect>) pair);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Pair<Integer, ? extends CustomizedEffect> pair) {
                int iIntValue = pair.component1().intValue();
                CustomizedEffect customizedEffectComponent2 = pair.component2();
                com.tplink.iot.Utils.extension.l.j();
                this.this$0.Mh(iIntValue, cr.d.A(customizedEffectComponent2));
            }
        };
        ze0.q qVarG2 = qVarO02.G(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.g
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeActivity.Gh(lVar5, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar6 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity$loadEffect$4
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
                com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
            }
        };
        qVarG2.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.h
            @Override // df0.g
            public final void accept(Object obj) {
                ColorPaintingMakeActivity.Hh(lVar6, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair Eh(Integer len, CustomizedEffect effect) {
        kotlin.jvm.internal.j.h(len, "len");
        kotlin.jvm.internal.j.h(effect, "effect");
        return new Pair(len, effect);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Gh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Hh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ih(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Jh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Lh(int i11) {
        qb0.a.q("LightStrip", "loadEffectForCreation stripLen: " + i11);
        List listUh = uh(this, i11, null, 2, null);
        this.mColorPaintingSegments.clear();
        this.mColorPaintingSegments.addAll(listUh);
        Bh().T(getString(R.string.light_strip_color_painting) + ' ' + Bh().S());
        Vh(f40283p);
        Th(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mh(int i11, AbstractLightingEffect abstractLightingEffect) {
        qb0.a.q("LightStrip", "loadEffectForEdit stripLen: " + i11);
        List<ColorPaintingSegment> listSh = sh(i11, cr.d.C(abstractLightingEffect));
        int iXh = xh(listSh, this.mPaintToolValue);
        LightingEffectMeta meta = abstractLightingEffect.getMeta();
        String alias = meta != null ? meta.getAlias() : null;
        if (alias == null) {
            alias = "";
        }
        this.mColorPaintingSegments.clear();
        this.mColorPaintingSegments.addAll(listSh);
        Bh().T(alias);
        Vh(f40283p);
        getMBinding().f26213a.d(iXh);
        Th(i11);
    }

    private final void Nh() {
        if (Ah()) {
            Rh();
        } else {
            qh();
        }
    }

    private final void Oh(int i11) {
        if (i11 == 100) {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            return;
        }
        if (i11 == 200) {
            com.tplink.iot.Utils.extension.l.j();
            finish();
        } else if (i11 == 300) {
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
        } else if (i11 == 400) {
            com.tplink.iot.Utils.extension.l.s(this, R.string.same_name_home_exist, null, 2, null);
        } else {
            if (i11 != 500) {
                return;
            }
            com.tplink.iot.Utils.extension.l.t(this, getString(R.string.smart_action_add_limit_tip, Integer.valueOf(hr.c.a())), null, 2, null);
        }
    }

    private final void Ph() {
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("ColorPickerFragment");
        ColorPickerDialogFragment colorPickerDialogFragmentA = fragmentFindFragmentByTag instanceof ColorPickerDialogFragment ? (ColorPickerDialogFragment) fragmentFindFragmentByTag : null;
        if (colorPickerDialogFragmentA == null) {
            colorPickerDialogFragmentA = ColorPickerDialogFragment.INSTANCE.a(Bh().getPaintColor());
            colorPickerDialogFragmentA.rd(this);
        }
        colorPickerDialogFragmentA.show(getSupportFragmentManager(), "ColorPickerFragment");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(ColorPaintingMakeActivity this$0, p20.a aVar) {
        Integer num;
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (aVar == null || (num = (Integer) aVar.a()) == null) {
            return;
        }
        this$0.Oh(num.intValue());
    }

    private final void Rh() {
        String str = this.mEffectId;
        if (str == null) {
            return;
        }
        for (ColorPaintingSegment colorPaintingSegment : this.mColorPaintingSegments) {
            if (!e0.a(colorPaintingSegment.getLightState())) {
                colorPaintingSegment.getLightState().setBrightness(Integer.valueOf(getMBinding().f26213a.getProgress()));
            }
        }
        CustomizedEffect customizedEffectV = Bh().V(str);
        if (customizedEffectV == null) {
            return;
        }
        Bh().W(LightingEffectFactory.f40185a.i(Bh().getEffectName(), customizedEffectV, this.mColorPaintingSegments));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Sh(int i11, int i12) {
        boolean z11 = false;
        if (i11 >= 0 && i11 < this.mColorPaintingSegments.size()) {
            z11 = true;
        }
        if (z11) {
            ColorPaintingSegment colorPaintingSegmentB = ColorPaintingSegment.b(this.mColorPaintingSegments.get(i11), null, 0, false, 7, null);
            KasaLightState kasaLightStateO = KasaLightState.builder().o();
            kasaLightStateO.merge(this.mPaintToolValue);
            if (cr.b.a(colorPaintingSegmentB.getLightState(), kasaLightStateO)) {
                this.mColorPaintingSegments.get(i11).getLightState().merge(kasaLightStateO);
            }
        }
    }

    private final void Th(int i11) {
        int iIntValue;
        int iIntValue2;
        int iF;
        List<ColorPaintingSegment> list = this.mColorPaintingSegments;
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(list, 10));
        for (ColorPaintingSegment colorPaintingSegment : list) {
            KasaLightState lightState = colorPaintingSegment.getLightState();
            if (e0.a(colorPaintingSegment.getLightState())) {
                iF = this.offColor;
            } else {
                Integer hue = lightState.getHue();
                if (hue == null) {
                    iIntValue = 40;
                } else {
                    kotlin.jvm.internal.j.g(hue, "ls.hue ?: DEFAULT_HUE");
                    iIntValue = hue.intValue();
                }
                Integer saturation = lightState.getSaturation();
                if (saturation == null) {
                    iIntValue2 = 100;
                } else {
                    kotlin.jvm.internal.j.g(saturation, "ls.saturation ?: DEFAULT_SATURATION");
                    iIntValue2 = saturation.intValue();
                }
                iF = new HSB(iIntValue, iIntValue2, 100).f();
            }
            arrayList.add(Integer.valueOf(iF));
        }
        if (i11 <= 10) {
            getMBinding().f26216d.d(i11);
        }
        getMBinding().f26216d.i(arrayList);
    }

    private final void Uh(String str) {
        Bh().T(str);
    }

    private final void Vh(int i11) {
        Bh().U(i11);
        getMBinding().f26216d.setPaintingColor(i11);
    }

    private final void qh() {
        for (ColorPaintingSegment colorPaintingSegment : this.mColorPaintingSegments) {
            if (!e0.a(colorPaintingSegment.getLightState())) {
                colorPaintingSegment.getLightState().setBrightness(Integer.valueOf(getMBinding().f26213a.getProgress()));
            }
        }
        Bh().y(LightingEffectFactory.f40185a.d(Bh().getEffectName(), this.mColorPaintingSegments));
    }

    private final List<ColorPaintingSegment> rh(int start, int length, List<? extends KasaLightState> lightStates, boolean enabled) {
        ArrayList arrayList = new ArrayList();
        while (start < length) {
            KasaLightState kasaLightState = lightStates.get(start);
            kasaLightState.setStartIndex(Integer.valueOf(start));
            kasaLightState.setEndIndex(Integer.valueOf(start));
            arrayList.add(new ColorPaintingSegment(kasaLightState, start, enabled));
            start++;
        }
        return arrayList;
    }

    private final List<ColorPaintingSegment> sh(int deviceLength, LightStripLightingEffect effect) {
        List<Segment> segments;
        int size = (effect == null || (segments = effect.getSegments()) == null) ? 0 : segments.size();
        List<KasaLightState> listYh = yh(Math.max(deviceLength, size), effect);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(th(this, 0, deviceLength, listYh, false, 8, null));
        if (deviceLength < size) {
            arrayList.addAll(rh(deviceLength, size, listYh, false));
        }
        return arrayList;
    }

    static /* synthetic */ List th(ColorPaintingMakeActivity colorPaintingMakeActivity, int i11, int i12, List list, boolean z11, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            z11 = true;
        }
        return colorPaintingMakeActivity.rh(i11, i12, list, z11);
    }

    static /* synthetic */ List uh(ColorPaintingMakeActivity colorPaintingMakeActivity, int i11, LightStripLightingEffect lightStripLightingEffect, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            lightStripLightingEffect = null;
        }
        return colorPaintingMakeActivity.sh(i11, lightStripLightingEffect);
    }

    private final void vh() {
        String str = this.mEffectId;
        if (str == null) {
            return;
        }
        Bh().z(str);
    }

    private final LightStripLightingEffect wh(int length, LightStripLightingEffect lightingEffect) {
        return cr.d.C(cr.d.i(lightingEffect, length, ExpansionStrategy.REPEAT));
    }

    private final int xh(List<ColorPaintingSegment> colorSegments, KasaLightState paintToolValue) {
        Integer brightness;
        Object next;
        KasaLightState lightState;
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
        kotlin.jvm.internal.j.g(brightness2, "paintToolValue.brightness");
        return brightness2.intValue();
    }

    private final List<KasaLightState> yh(int length, LightStripLightingEffect effect) {
        ArrayList arrayList = new ArrayList();
        if (effect != null) {
            if (length > effect.getSegments().size()) {
                wh(length, effect);
            }
            List<KasaLightState> listB = zh().t(effect).b();
            kotlin.jvm.internal.j.g(listB, "lightStateGroup.lightStates");
            return listB;
        }
        for (int i11 = 0; i11 < length; i11++) {
            KasaLightState ls2 = KasaLightState.builder().q(40).s(100).n(100).r(1).o();
            kotlin.jvm.internal.j.g(ls2, "ls");
            arrayList.add(ls2);
        }
        return arrayList;
    }

    private final cr.e zh() {
        return (cr.e) this.mDeviceLightingEffectsHelper.getValue();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40294k.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40294k;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public int getLayoutId() {
        return R.layout.activity_color_painting_make;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initData() {
        super.initData();
        Intent intent = getIntent();
        this.mMode = intent != null ? intent.getIntExtra("ModeExtra", 0) : 0;
        Intent intent2 = getIntent();
        this.mEffectId = intent2 != null ? intent2.getStringExtra("EffectIdExtra") : null;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void initView() {
        if (Ah()) {
            setToolbarTitle(R.string.light_strip_edit_effect);
        } else {
            setToolbarTitle(R.string.light_strip_create_new_effect);
        }
        Button button = getMBinding().f26215c;
        kotlin.jvm.internal.j.g(button, "mBinding.btnSave");
        button.setVisibility(Ah() ^ true ? 0 : 8);
        Button button2 = getMBinding().f26214b;
        kotlin.jvm.internal.j.g(button2, "mBinding.btnDelete");
        button2.setVisibility(Ah() ? 0 : 8);
        getMBinding().f26216d.setPaintingColor(Bh().getPaintColor());
        getMBinding().f26216d.setOnColorUpdateListener(new yf0.p<Integer, Integer, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.ColorPaintingMakeActivity.initView.1
            {
                super(2);
            }

            @Override // yf0.p
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ pf0.j mo6invoke(Integer num, Integer num2) {
                invoke(num.intValue(), num2.intValue());
                return pf0.j.f86523a;
            }

            public final void invoke(int i11, int i12) {
                ColorPaintingMakeActivity.this.Sh(i11, i12);
            }
        });
        getMBinding().f26213a.d(100);
        Dh();
    }

    @Override // com.tplink.iot.devices.lightstrip.view.effects.ColorPickerDialogFragment.b
    public void jd(@ColorInt int i11, int i12, int i13) {
        if (i11 == 0) {
            Vh(this.offColor);
        } else {
            Vh(i11);
        }
        this.mPaintToolValue.merge(i11 == 0 ? KasaLightState.builder().q(Integer.valueOf(i12)).s(Integer.valueOf(i13)).n(0).o() : KasaLightState.builder().q(Integer.valueOf(i12)).n(Integer.valueOf(getMBinding().f26213a.getProgress())).s(Integer.valueOf(i13)).o());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        String stringExtra;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || i11 != 1 || intent == null || (stringExtra = intent.getStringExtra("EffectName")) == null) {
            return;
        }
        Uh(stringExtra);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_effect_name) {
            Ch();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.cv_color_chip) {
            Ph();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_save) {
            Nh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.btn_delete) {
            vh();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!Ah()) {
            return super.onCreateOptionsMenu(menu);
        }
        getMenuInflater().inflate(R.menu.common_save, menu);
        this.mSaveMenuBtn = menu != null ? menu.findItem(R.id.common_save) : null;
        return true;
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.j.h(item, "item");
        if (item.getItemId() == R.id.common_save) {
            Nh();
            return true;
        }
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        finish();
        return true;
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().d(this);
        getMBinding().e(Bh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        Bh().F().observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.l
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ColorPaintingMakeActivity.Qh(this.f40435a, (p20.a) obj);
            }
        });
    }
}
