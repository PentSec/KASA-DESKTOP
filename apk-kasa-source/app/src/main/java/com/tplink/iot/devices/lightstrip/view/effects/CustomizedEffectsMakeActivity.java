package com.tplink.iot.devices.lightstrip.view.effects;

import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.databinding.ActivityCustomizedEffectsMakeBinding;
import com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity;
import com.tplink.iot.devices.lightstrip.adapter.HorizontalPredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.LEColor;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.LightingEffectTemplateProcessor;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.PredefinedEffectsTemplateInput;
import com.tplink.iot.devices.lightstrip.lightingeffect.template.Speed;
import com.tplink.iot.devices.lightstrip.viewmodel.effects.CustomizedEffectsMakeViewModel;
import com.tplink.iot.devices.lightstrip.widget.DiscreteSeekBarTextView;
import com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorSpectrumPickerView;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.BrightnessSeekBar;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectMeta;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.LightingEffectsConstants;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type;
import gr.a;
import hr.PredefinedEffectsItem;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kr.ColorCursor;
import v00.HSB;

/* JADX INFO: compiled from: CustomizedEffectsMakeActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 v2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001NB\u0007¢\u0006\u0004\bt\u0010uJ\b\u0010\u0006\u001a\u00020\u0005H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016J\u0012\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0016\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\"\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\"\u0010 \u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\u0012\u0010!\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u0012\u0010\"\u001a\u00020\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010#\u001a\u00020\u0007H\u0002J\u0010\u0010&\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$H\u0002J\b\u0010'\u001a\u00020\u0007H\u0002J\u0010\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0002J\u0018\u0010.\u001a\u00020\u00052\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010+H\u0002J\u0016\u00101\u001a\u00020\u00072\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0+H\u0002J.\u00108\u001a\u00020\u00072\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u00020\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u0002050+2\u0006\u00107\u001a\u00020\u0005H\u0002J\b\u00109\u001a\u00020\u0007H\u0002J\u0010\u0010:\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u0005H\u0002J\b\u0010;\u001a\u00020\u0005H\u0002J\u0018\u0010>\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00052\u0006\u0010=\u001a\u00020\u000fH\u0002J\b\u0010?\u001a\u00020\u0007H\u0002J\b\u0010@\u001a\u00020\u0007H\u0002J\b\u0010A\u001a\u00020\u0007H\u0002J\b\u0010B\u001a\u00020\u0007H\u0002J\b\u0010D\u001a\u00020CH\u0002J \u0010F\u001a\u00020\u00072\u0006\u0010%\u001a\u00020$2\u0006\u00103\u001a\u0002022\u0006\u0010E\u001a\u00020CH\u0002J\u001a\u0010I\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000H\"\u0004\b\u0000\u0010GH\u0002J\b\u0010J\u001a\u00020\u0007H\u0002J\b\u0010K\u001a\u00020\u0007H\u0002J\b\u0010L\u001a\u00020\u0007H\u0002J\u0010\u0010M\u001a\u00020\u00072\u0006\u00103\u001a\u000202H\u0002R\u0016\u0010P\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010S\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u001b\u0010Y\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010[R(\u0010d\u001a\u0004\u0018\u00010\u00052\b\u0010_\u001a\u0004\u0018\u00010\u00058\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b`\u0010a\"\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010V\u001a\u0004\bg\u0010hR\u0018\u0010m\u001a\u0004\u0018\u00010j8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010p\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0014\u0010s\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bq\u0010r¨\u0006w"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/CustomizedEffectsMakeActivity;", "Lcom/tplink/iot/devicecommon/view/IoTMVVMBaseActivity;", "Lcom/tplink/iot/databinding/ActivityCustomizedEffectsMakeBinding;", "Landroid/view/View$OnClickListener;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "", "getLayoutId", "Lpf0/j;", "initData", "setupDataBinding", "initView", "subscribeToViewModel", "loadData", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "Landroid/view/View;", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Landroid/widget/SeekBar;", "seekBar", NotificationCompat.CATEGORY_PROGRESS, "fromUser", "onProgressChanged", "onStartTrackingTouch", "onStopTrackingTouch", "Yh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "effect", "ci", "di", "Lhr/e;", "effectItem", "ei", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "colors", "Mh", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", "predefinedEffects", "vi", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "speed", "Lv00/a;", "hsbColors", DefaultStatesBean.KEY_BRIGHTNESS, "wi", "li", "pi", "ii", "code", "exitOnSuccess", "oi", "Ih", "ki", "Jh", "si", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/PredefinedEffectsTemplateInput;", "Nh", "inputData", "ni", ExifInterface.GPS_DIRECTION_TRUE, "Lze0/u;", "Oh", "ji", "Lh", "Wh", "ui", "a", "I", "mMode", "b", "Landroid/view/MenuItem;", "mSaveMenuBtn", "Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/CustomizedEffectsMakeViewModel;", "c", "Lpf0/f;", "Vh", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/effects/CustomizedEffectsMakeViewModel;", "mViewModel", "d", "Ljava/lang/String;", "mEffectId", "e", "mPredefinedEffectId", "value", "f", "Ljava/lang/Integer;", "mi", "(Ljava/lang/Integer;)V", "mPredefinedEffectVersion", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LightingEffectTemplateProcessor;", "g", "Uh", "()Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LightingEffectTemplateProcessor;", "mTemplateProcessor", "Lcom/tplink/iot/devices/lightstrip/adapter/HorizontalPredefinedEffectsAdapter;", "i", "Lcom/tplink/iot/devices/lightstrip/adapter/HorizontalPredefinedEffectsAdapter;", "mPredefinedEffectsAdapter", "k", "Z", "mLoadDefault", "Th", "()Z", "mInEditMode", "<init>", "()V", "p", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CustomizedEffectsMakeActivity extends IoTMVVMBaseActivity<ActivityCustomizedEffectsMakeBinding> implements View.OnClickListener, SeekBar.OnSeekBarChangeListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int mMode;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private MenuItem mSaveMenuBtn;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private String mEffectId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private String mPredefinedEffectId;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private HorizontalPredefinedEffectsAdapter mPredefinedEffectsAdapter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private boolean mLoadDefault;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Map<Integer, View> f40324o = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<CustomizedEffectsMakeViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final CustomizedEffectsMakeViewModel invoke() {
            CustomizedEffectsMakeActivity customizedEffectsMakeActivity = this.this$0;
            return (CustomizedEffectsMakeViewModel) ((AndroidViewModel) new ViewModelProvider(customizedEffectsMakeActivity, new IoTViewModelFactory(customizedEffectsMakeActivity, customizedEffectsMakeActivity.getMDeviceIdMD5())).get(CustomizedEffectsMakeViewModel.class));
        }
    });

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private Integer mPredefinedEffectVersion = LightingEffectsConstants.DEFAULT_VERSION;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mTemplateProcessor = kotlin.b.b(new yf0.a<LightingEffectTemplateProcessor>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$mTemplateProcessor$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightingEffectTemplateProcessor invoke() {
            return new LightingEffectTemplateProcessor(dr.b.INSTANCE.a());
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CustomizedEffectsMakeActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/CustomizedEffectsMakeActivity$a;", "", "Landroid/content/Context;", "context", "", "deviceIdMD5", "", RtspHeaders.Values.MODE, "effectId", "Landroid/content/Intent;", "a", "DEFAULT_SPEED", "I", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final Intent a(Context context, String deviceIdMD5, int mode, String effectId) {
            kotlin.jvm.internal.j.h(context, "context");
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            Intent intent = new Intent(context, (Class<?>) CustomizedEffectsMakeActivity.class);
            intent.putExtra("device_id_md5", deviceIdMD5);
            intent.putExtra("ModeExtra", mode);
            intent.putExtra("EffectIdExtra", effectId);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CustomizedEffectsMakeActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/CustomizedEffectsMakeActivity$c", "Lgr/a;", "Lhr/e;", "data", "", "pos", "Lpf0/j;", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c implements gr.a<PredefinedEffectsItem> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ HorizontalPredefinedEffectsAdapter f40326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CustomizedEffectsMakeActivity f40327b;

        c(HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter, CustomizedEffectsMakeActivity customizedEffectsMakeActivity) {
            this.f40326a = horizontalPredefinedEffectsAdapter;
            this.f40327b = customizedEffectsMakeActivity;
        }

        @Override // gr.a
        public void a() {
            a.C0507a.a(this);
        }

        @Override // gr.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(PredefinedEffectsItem data, int i11) {
            kotlin.jvm.internal.j.h(data, "data");
            this.f40326a.R(i11);
            this.f40327b.ei(data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ih() {
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter != null) {
            horizontalPredefinedEffectsAdapter.C();
        }
    }

    private final void Jh() {
        String str = this.mPredefinedEffectId;
        if (str == null) {
            return;
        }
        final String strH = Vh().getEffectName();
        final PredefinedEffectsTemplateInput predefinedEffectsTemplateInputNh = Nh();
        ze0.q<PredefinedEffectTemplate> qVarN = Vh().N(str);
        final yf0.l<PredefinedEffectTemplate, ze0.t<? extends CustomizedEffect>> lVar = new yf0.l<PredefinedEffectTemplate, ze0.t<? extends CustomizedEffect>>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$createCustomizedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CustomizedEffect> invoke(PredefinedEffectTemplate temp) {
                kotlin.jvm.internal.j.h(temp, "temp");
                CustomizedEffect customizedEffectCompileEffect = this.this$0.Uh().compileEffect(temp, predefinedEffectsTemplateInputNh);
                if (customizedEffectCompileEffect != null) {
                    CustomizedEffectsMakeActivity customizedEffectsMakeActivity = this.this$0;
                    customizedEffectsMakeActivity.ni(customizedEffectCompileEffect, strH, predefinedEffectsTemplateInputNh);
                    customizedEffectCompileEffect.setPredefinedEffectId(temp.getPredefinedEffectId());
                    cr.d.K(customizedEffectCompileEffect, true);
                    customizedEffectCompileEffect.setVersion(customizedEffectsMakeActivity.mPredefinedEffectVersion);
                    qb0.a.q("LightStrip", "创建自定义Effect：" + xc0.b.k(customizedEffectCompileEffect));
                    ze0.q<CustomizedEffect> qVarY = customizedEffectsMakeActivity.Vh().y(customizedEffectCompileEffect);
                    if (qVarY != null) {
                        return qVarY;
                    }
                }
                return ze0.q.L(new Throwable("Customized Effect is Null"));
            }
        };
        qVarN.P(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.view.effects.c0
            @Override // df0.l
            public final Object apply(Object obj) {
                return CustomizedEffectsMakeActivity.Kh(lVar, obj);
            }
        }).k(Oh()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Kh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final void Lh() {
        String str = this.mEffectId;
        if (str == null) {
            return;
        }
        Vh().z(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Mh(List<LEColor> colors) {
        Object next;
        Integer b11;
        Integer b12;
        if (colors != null) {
            Iterator<T> it = colors.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                LEColor lEColor = (LEColor) next;
                if (lEColor.getB() != null && ((b12 = lEColor.getB()) == null || b12.intValue() != 0)) {
                    break;
                }
            }
            LEColor lEColor2 = (LEColor) next;
            if (lEColor2 != null && (b11 = lEColor2.getB()) != null) {
                return b11.intValue();
            }
        }
        return 100;
    }

    private final PredefinedEffectsTemplateInput Nh() {
        int iIi = ii();
        int progress = getMBinding().f26257a.getProgress();
        List<HSB> hSBColors = getMBinding().f26262f.getHSBColors();
        ArrayList arrayList = new ArrayList(kotlin.collections.s.s(hSBColors, 10));
        for (HSB hsb : hSBColors) {
            hsb.e(progress);
            arrayList.add(LEColor.INSTANCE.fromHSB(hsb));
        }
        return new PredefinedEffectsTemplateInput(arrayList, new Speed(Integer.valueOf(iIi)), 0, 4, null);
    }

    private final <T> ze0.u<T, T> Oh() {
        return new ze0.u() { // from class: com.tplink.iot.devices.lightstrip.view.effects.d0
            @Override // ze0.u
            public final ze0.t a(ze0.q qVar) {
                return CustomizedEffectsMakeActivity.Ph(this.f40415a, qVar);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t Ph(final CustomizedEffectsMakeActivity this$0, ze0.q source) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(source, "source");
        ze0.q qVarO0 = source.o0(bf0.a.a());
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$getCreateEditObservableTransformer$1$1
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
        ze0.q qVarB = qVarO0.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.s
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.Qh(lVar, obj);
            }
        }).B(new df0.a() { // from class: com.tplink.iot.devices.lightstrip.view.effects.t
            @Override // df0.a
            public final void run() {
                CustomizedEffectsMakeActivity.Rh(this.f40455a);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar2 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$getCreateEditObservableTransformer$1$3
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
                int iA = g80.u.a(th2);
                if (iA == 15019) {
                    com.tplink.iot.Utils.extension.l.s(this.this$0, R.string.same_name_home_exist, null, 2, null);
                } else if (iA != 15020) {
                    com.tplink.iot.Utils.extension.l.l(this.this$0, null, 1, null);
                } else {
                    CustomizedEffectsMakeActivity customizedEffectsMakeActivity = this.this$0;
                    com.tplink.iot.Utils.extension.l.t(customizedEffectsMakeActivity, customizedEffectsMakeActivity.getString(R.string.smart_action_add_limit_tip, Integer.valueOf(hr.c.f77507a.b())), null, 2, null);
                }
            }
        };
        return qVarB.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.u
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.Sh(lVar2, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Qh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Rh(CustomizedEffectsMakeActivity this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.iot.Utils.extension.l.j();
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Sh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean Th() {
        return this.mMode == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightingEffectTemplateProcessor Uh() {
        return (LightingEffectTemplateProcessor) this.mTemplateProcessor.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CustomizedEffectsMakeViewModel Vh() {
        return (CustomizedEffectsMakeViewModel) this.mViewModel.getValue();
    }

    private final void Wh() {
        startActivityForResult(EditEffectNameActivity.INSTANCE.a(this, Vh().getEffectName()), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Xh(CustomizedEffectsMakeActivity this$0, float[] fArr, boolean z11, ColorCursor colorCursor) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        if (z11) {
            this$0.Ih();
        }
    }

    private final void Yh() {
        String str;
        if (!Th() || (str = this.mEffectId) == null) {
            return;
        }
        ze0.q<CustomizedEffect> qVarA = Vh().A(str);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$loadEffect$1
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
        ze0.q<CustomizedEffect> qVarO0 = qVarA.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.w
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.ai(lVar, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<CustomizedEffect, pf0.j> lVar2 = new yf0.l<CustomizedEffect, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$loadEffect$2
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
                com.tplink.iot.Utils.extension.l.j();
                if (customizedEffect != null) {
                    this.this$0.ci(customizedEffect);
                }
            }
        };
        ze0.q<CustomizedEffect> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.x
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.bi(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$loadEffect$3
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
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.y
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.Zh(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Zh(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ai(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ci(CustomizedEffect customizedEffect) {
        List<HSB> listL;
        List<LEColor> colors;
        Speed speed;
        Integer value;
        this.mPredefinedEffectId = customizedEffect.getPredefinedEffectId();
        mi(customizedEffect.getVersion());
        LightingEffectMeta meta = customizedEffect.getMeta();
        String alias = meta != null ? meta.getAlias() : null;
        if (alias == null) {
            alias = "";
        }
        PredefinedEffectsTemplateInput predefinedEffectsTemplateInputZ = cr.d.z(customizedEffect);
        int iIntValue = (predefinedEffectsTemplateInputZ == null || (speed = predefinedEffectsTemplateInputZ.getSpeed()) == null || (value = speed.getValue()) == null) ? 0 : value.intValue();
        if (predefinedEffectsTemplateInputZ == null || (colors = predefinedEffectsTemplateInputZ.getColors()) == null) {
            HSB.Companion companion = HSB.INSTANCE;
            listL = kotlin.collections.r.l(companion.a(), companion.a());
        } else {
            List<LEColor> list = colors;
            listL = new ArrayList<>(kotlin.collections.s.s(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listL.add(((LEColor) it.next()).toHSB());
            }
        }
        wi(alias, iIntValue, listL, Mh(predefinedEffectsTemplateInputZ != null ? predefinedEffectsTemplateInputZ.getColors() : null));
        li();
    }

    private final void di() {
        PredefinedEffectsItem predefinedEffectsItemO;
        if (Th() || this.mLoadDefault) {
            return;
        }
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter != null) {
            horizontalPredefinedEffectsAdapter.R(0);
        }
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter2 = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter2 == null || (predefinedEffectsItemO = horizontalPredefinedEffectsAdapter2.o(0)) == null) {
            return;
        }
        this.mLoadDefault = true;
        ei(predefinedEffectsItemO);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ei(final PredefinedEffectsItem predefinedEffectsItem) {
        final String strF = predefinedEffectsItem.f();
        if (strF == null) {
            return;
        }
        this.mPredefinedEffectId = strF;
        ze0.q<PredefinedEffect> qVarL = Vh().L(strF);
        final yf0.l<io.reactivex.disposables.b, pf0.j> lVar = new yf0.l<io.reactivex.disposables.b, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$loadPredefinedEffect$1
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
        ze0.q<PredefinedEffect> qVarO0 = qVarL.H(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.p
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.fi(lVar, obj);
            }
        }).o0(bf0.a.a());
        final yf0.l<PredefinedEffect, pf0.j> lVar2 = new yf0.l<PredefinedEffect, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$loadPredefinedEffect$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(PredefinedEffect predefinedEffect) {
                invoke2(predefinedEffect);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PredefinedEffect predefinedEffect) {
                List listL;
                List<LEColor> colors;
                Speed speed;
                Integer value;
                com.tplink.iot.Utils.extension.l.j();
                if (predefinedEffect != null) {
                    CustomizedEffectsMakeActivity customizedEffectsMakeActivity = this.this$0;
                    PredefinedEffectsItem predefinedEffectsItem2 = predefinedEffectsItem;
                    String str = strF;
                    String effectName = customizedEffectsMakeActivity.Vh().getEffectName();
                    if (!customizedEffectsMakeActivity.Th()) {
                        effectName = predefinedEffectsItem2.getTitle() + ' ' + customizedEffectsMakeActivity.Vh().T(str);
                    }
                    PredefinedEffectsTemplateInput predefinedEffectsTemplateInputZ = cr.d.z(predefinedEffect);
                    int iIntValue = (predefinedEffectsTemplateInputZ == null || (speed = predefinedEffectsTemplateInputZ.getSpeed()) == null || (value = speed.getValue()) == null) ? 0 : value.intValue();
                    if (predefinedEffectsTemplateInputZ == null || (colors = predefinedEffectsTemplateInputZ.getColors()) == null) {
                        HSB.Companion companion = HSB.INSTANCE;
                        listL = kotlin.collections.r.l(companion.a(), companion.a());
                    } else {
                        List<LEColor> list = colors;
                        listL = new ArrayList(kotlin.collections.s.s(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            listL.add(((LEColor) it.next()).toHSB());
                        }
                    }
                    int iMh = customizedEffectsMakeActivity.Mh(predefinedEffectsTemplateInputZ != null ? predefinedEffectsTemplateInputZ.getColors() : null);
                    customizedEffectsMakeActivity.mi(predefinedEffect.getVersion());
                    customizedEffectsMakeActivity.wi(effectName, iIntValue, listL, iMh);
                }
            }
        };
        ze0.q<PredefinedEffect> qVarG = qVarO0.G(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.q
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.gi(lVar2, obj);
            }
        });
        final yf0.l<Throwable, pf0.j> lVar3 = new yf0.l<Throwable, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$loadPredefinedEffect$3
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
        qVarG.E(new df0.g() { // from class: com.tplink.iot.devices.lightstrip.view.effects.r
            @Override // df0.g
            public final void accept(Object obj) {
                CustomizedEffectsMakeActivity.hi(lVar3, obj);
            }
        }).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void gi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void hi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final int ii() {
        return getMBinding().f26264i.getMax() - getMBinding().f26264i.getProgress();
    }

    private final void ji() {
        int progress = getMBinding().f26265k.getProgress() + 1;
        ArrayList arrayList = new ArrayList(progress);
        for (int i11 = 0; i11 < progress; i11++) {
            arrayList.add(HSB.INSTANCE.a());
        }
        getMBinding().f26262f.setHSBColors(arrayList);
        Ih();
    }

    private final void ki() {
        if (Th()) {
            si();
        } else {
            Jh();
        }
    }

    private final void li() {
        int mSelectIdx;
        if (Th()) {
            HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
            if (horizontalPredefinedEffectsAdapter != null) {
                horizontalPredefinedEffectsAdapter.T(this.mPredefinedEffectId);
            }
            HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter2 = this.mPredefinedEffectsAdapter;
            if (horizontalPredefinedEffectsAdapter2 == null || (mSelectIdx = horizontalPredefinedEffectsAdapter2.getMSelectIdx()) == -1) {
                return;
            }
            getMBinding().f26263g.smoothScrollToPosition(mSelectIdx);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void mi(Integer num) {
        if (num == null) {
            num = LightingEffectsConstants.DEFAULT_VERSION;
        }
        this.mPredefinedEffectVersion = num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ni(CustomizedEffect customizedEffect, String str, PredefinedEffectsTemplateInput predefinedEffectsTemplateInput) {
        customizedEffect.setMeta(LightingEffectMeta.builder().alias(str).build());
        customizedEffect.setTemplateInput(xc0.b.j(predefinedEffectsTemplateInput).f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void oi(int i11, boolean z11) {
        if (i11 == 100) {
            com.tplink.iot.Utils.extension.l.x(this, null, 1, null);
            return;
        }
        if (i11 != 200) {
            if (i11 != 300) {
                return;
            }
            com.tplink.iot.Utils.extension.l.l(this, null, 1, null);
        } else {
            com.tplink.iot.Utils.extension.l.j();
            if (z11) {
                finish();
            }
        }
    }

    private final int pi(int speed) {
        return getMBinding().f26264i.getMax() - speed;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void qi(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ri(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void si() {
        final String str = this.mEffectId;
        if (str == null) {
            str = "";
        }
        String str2 = this.mPredefinedEffectId;
        String str3 = str2 != null ? str2 : "";
        final String strH = Vh().getEffectName();
        final PredefinedEffectsTemplateInput predefinedEffectsTemplateInputNh = Nh();
        ze0.q<PredefinedEffectTemplate> qVarN = Vh().N(str3);
        final yf0.l<PredefinedEffectTemplate, ze0.t<? extends CustomizedEffect>> lVar = new yf0.l<PredefinedEffectTemplate, ze0.t<? extends CustomizedEffect>>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$updateCustomizedEffect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.t<? extends CustomizedEffect> invoke(PredefinedEffectTemplate temp) {
                kotlin.jvm.internal.j.h(temp, "temp");
                CustomizedEffect customizedEffectCompileEffect = this.this$0.Uh().compileEffect(temp, predefinedEffectsTemplateInputNh);
                if (customizedEffectCompileEffect != null) {
                    CustomizedEffectsMakeActivity customizedEffectsMakeActivity = this.this$0;
                    String str4 = strH;
                    PredefinedEffectsTemplateInput predefinedEffectsTemplateInput = predefinedEffectsTemplateInputNh;
                    String str5 = str;
                    customizedEffectsMakeActivity.ni(customizedEffectCompileEffect, str4, predefinedEffectsTemplateInput);
                    customizedEffectCompileEffect.setId(str5);
                    customizedEffectCompileEffect.setPredefinedEffectId(temp.getPredefinedEffectId());
                    customizedEffectCompileEffect.setVersion(customizedEffectsMakeActivity.mPredefinedEffectVersion);
                    cr.d.K(customizedEffectCompileEffect, false);
                    qb0.a.q("LightStrip", "更新自定义Effect：" + xc0.b.k(customizedEffectCompileEffect));
                    ze0.q<CustomizedEffect> qVarV = customizedEffectsMakeActivity.Vh().V(customizedEffectCompileEffect);
                    if (qVarV != null) {
                        return qVarV;
                    }
                }
                return ze0.q.L(new Throwable("Customized Effect is Null"));
            }
        };
        qVarN.P(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.view.effects.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return CustomizedEffectsMakeActivity.ti(lVar, obj);
            }
        }).k(Oh()).L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void subscribeToViewModel$lambda$5(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.t ti(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.t) tmp0.invoke(obj);
    }

    private final void ui(String str) {
        Vh().U(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vi(List<? extends PredefinedEffect> list) {
        ArrayList arrayList = new ArrayList();
        for (PredefinedEffect predefinedEffect : list) {
            LightingEffectMeta meta = predefinedEffect.getMeta();
            String alias = meta != null ? meta.getAlias() : null;
            if (alias != null) {
                boolean zO = Vh().O();
                if (predefinedEffect.getType() != Type.PULSE || zO) {
                    PredefinedEffectsItem predefinedEffectsItemB = PredefinedEffectsAdapter.INSTANCE.b(alias);
                    if (predefinedEffectsItemB != null) {
                        predefinedEffectsItemB.l(predefinedEffect);
                        arrayList.add(predefinedEffectsItemB);
                    }
                }
            }
        }
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = this.mPredefinedEffectsAdapter;
        if (horizontalPredefinedEffectsAdapter != null) {
            horizontalPredefinedEffectsAdapter.V(arrayList);
        }
        di();
        li();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wi(String str, int i11, List<HSB> list, int i12) {
        Vh().U(str);
        getMBinding().f26264i.setProgress(pi(i11));
        getMBinding().f26265k.setProgress(list.size() - 1);
        getMBinding().f26262f.setOriginHSBColors(list);
        getMBinding().f26257a.d(i12);
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void _$_clearFindViewByIdCache() {
        this.f40324o.clear();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public View _$_findCachedViewById(int i11) {
        Map<Integer, View> map = this.f40324o;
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
        return R.layout.activity_customized_effects_make;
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
        if (Th()) {
            setToolbarTitle(R.string.light_strip_edit_effect);
        } else {
            setToolbarTitle(R.string.light_strip_create_new_effect);
        }
        Button button = getMBinding().f26259c;
        kotlin.jvm.internal.j.g(button, "mBinding.btnSave");
        button.setVisibility(Th() ^ true ? 0 : 8);
        Button button2 = getMBinding().f26258b;
        kotlin.jvm.internal.j.g(button2, "mBinding.btnDelete");
        button2.setVisibility(Th() ? 0 : 8);
        getMBinding().f26257a.d(100);
        getMBinding().f26257a.setOnSeekbarChangeListener(new b());
        HorizontalPredefinedEffectsAdapter horizontalPredefinedEffectsAdapter = new HorizontalPredefinedEffectsAdapter(this, kotlin.collections.r.i(), 0, 4, null);
        horizontalPredefinedEffectsAdapter.U(new c(horizontalPredefinedEffectsAdapter, this));
        this.mPredefinedEffectsAdapter = horizontalPredefinedEffectsAdapter;
        RecyclerView initView$lambda$1 = getMBinding().f26263g;
        initView$lambda$1.setAdapter(this.mPredefinedEffectsAdapter);
        kotlin.jvm.internal.j.g(initView$lambda$1, "initView$lambda$1");
        com.tplink.iot.Utils.extension.z.m(initView$lambda$1);
        DiscreteSeekBarTextView initView$lambda$2 = getMBinding().f26260d;
        initView$lambda$2.setValueFormatter(new yf0.l<Integer, String>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity$initView$4$1
            @Override // yf0.l
            public /* bridge */ /* synthetic */ String invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final String invoke(int i11) {
                return String.valueOf(i11 + 1);
            }
        });
        kotlin.jvm.internal.j.g(initView$lambda$2, "initView$lambda$2");
        SeekBar seekBar = getMBinding().f26265k;
        kotlin.jvm.internal.j.g(seekBar, "mBinding.seekBarColors");
        DiscreteSeekBarTextView.setupWithSeekBar$default(initView$lambda$2, seekBar, false, 2, null);
        initView$lambda$2.setOnSeekBarChangeListener(this);
        getMBinding().f26264i.setOnSeekBarChangeListener(this);
        getMBinding().f26262f.setSpectrumSelectionListener(new MultiColorSpectrumPickerView.a() { // from class: com.tplink.iot.devices.lightstrip.view.effects.o
            @Override // com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorSpectrumPickerView.a
            public final void a(float[] fArr, boolean z11, ColorCursor colorCursor) {
                CustomizedEffectsMakeActivity.Xh(this.f40441a, fArr, z11, colorCursor);
            }
        });
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void loadData() {
        Vh().P();
        Yh();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        String stringExtra;
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || i11 != 1 || intent == null || (stringExtra = intent.getStringExtra("EffectName")) == null) {
            return;
        }
        ui(stringExtra);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        if (numValueOf != null && numValueOf.intValue() == R.id.item_effect_name) {
            Wh();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_save) {
            ki();
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.btn_delete) {
            Lh();
        } else if (numValueOf != null && numValueOf.intValue() == R.id.tv_random_color) {
            ji();
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        if (!Th()) {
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
            ki();
            return true;
        }
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        finish();
        return true;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int i11, boolean z11) {
        if (!(seekBar != null && seekBar.getId() == getMBinding().f26265k.getId()) || !z11) {
            if ((seekBar != null && seekBar.getId() == getMBinding().f26264i.getId()) && z11) {
                Ih();
                return;
            }
            return;
        }
        int progress = (getMBinding().f26265k.getProgress() + 1) - getMBinding().f26262f.getNumCursors();
        if (progress > 0) {
            getMBinding().f26262f.K(progress);
        } else if (progress < 0) {
            int iAbs = Math.abs(progress);
            for (int i12 = 0; i12 < iAbs; i12++) {
                getMBinding().f26262f.M();
            }
        }
        Ih();
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void setupDataBinding() {
        getMBinding().d(this);
        getMBinding().e(Vh());
    }

    @Override // com.tplink.iot.devicecommon.view.IoTMVVMBaseActivity
    public void subscribeToViewModel() {
        LiveData<List<PredefinedEffect>> liveDataM = Vh().M();
        final yf0.l<List<? extends PredefinedEffect>, pf0.j> lVar = new yf0.l<List<? extends PredefinedEffect>, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity.subscribeToViewModel.1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(List<? extends PredefinedEffect> list) {
                invoke2(list);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends PredefinedEffect> list) {
                if (list != null) {
                    CustomizedEffectsMakeActivity.this.vi(list);
                }
            }
        };
        liveDataM.observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.z
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomizedEffectsMakeActivity.qi(lVar, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataJ = Vh().J();
        final yf0.l<p20.a<Integer>, pf0.j> lVar2 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity.subscribeToViewModel.2
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA;
                if (aVar == null || (numA = aVar.a()) == null) {
                    return;
                }
                CustomizedEffectsMakeActivity customizedEffectsMakeActivity = CustomizedEffectsMakeActivity.this;
                if (customizedEffectsMakeActivity.Th()) {
                    return;
                }
                customizedEffectsMakeActivity.oi(numA.intValue(), false);
            }
        };
        liveDataJ.observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.a0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomizedEffectsMakeActivity.subscribeToViewModel$lambda$5(lVar2, obj);
            }
        });
        LiveData<p20.a<Integer>> liveDataG = Vh().G();
        final yf0.l<p20.a<Integer>, pf0.j> lVar3 = new yf0.l<p20.a<Integer>, pf0.j>() { // from class: com.tplink.iot.devices.lightstrip.view.effects.CustomizedEffectsMakeActivity.subscribeToViewModel.3
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(p20.a<Integer> aVar) {
                invoke2(aVar);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(p20.a<Integer> aVar) {
                Integer numA;
                if (aVar == null || (numA = aVar.a()) == null) {
                    return;
                }
                CustomizedEffectsMakeActivity.this.oi(numA.intValue(), true);
            }
        };
        liveDataG.observe(this, new Observer() { // from class: com.tplink.iot.devices.lightstrip.view.effects.b0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CustomizedEffectsMakeActivity.ri(lVar3, obj);
            }
        });
    }

    /* JADX INFO: compiled from: CustomizedEffectsMakeActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\n"}, d2 = {"com/tplink/iot/devices/lightstrip/view/effects/CustomizedEffectsMakeActivity$b", "Lcom/tplink/libbaseui/base/widget/BrightnessSeekBar$b;", "", "fromUser", "Lpf0/j;", "a", "Landroid/widget/SeekBar;", "seekBar", "onStartTrackingTouch", "onStopTrackingTouch", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b implements BrightnessSeekBar.b {
        b() {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void a(boolean z11) {
            if (z11) {
                CustomizedEffectsMakeActivity.this.Ih();
            }
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // com.tplink.libbaseui.base.widget.BrightnessSeekBar.b
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
    }
}
