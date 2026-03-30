package com.tplink.iot.devices.lightstrip.view;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.tplink.iot.databinding.FragmentLightStripLightSettingsDialogBinding;
import com.tplink.iot.devices.lightstrip.view.effects.LightStripLightingEffectFragment;
import com.tplink.iot.devices.lightstrip.viewmodel.LightStripLightSettingsViewModel;
import com.tplink.iot.viewmodel.iotplug.factory.IoTViewModelFactory;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment;
import com.tplink.libbaseui.base.view.effects.ColorLightSettingFragment;
import com.tplink.libbaseui.base.view.effects.ColorTemperatureSettingFragment;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplinkra.db.android.model.lightingeffects.LocalDBCustomizedLightingEffect;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 k2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005:\u0003lmnB\u0007¢\u0006\u0004\bi\u0010jJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u001a\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002J\b\u0010\r\u001a\u00020\u0006H\u0002J\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0002J\b\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0002J\u0010\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\bH\u0016J\u0012\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\u0018\u0010\"\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\b2\u0006\u0010!\u001a\u00020 H\u0016J(\u0010'\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\b2\u0006\u0010&\u001a\u00020\bH\u0016J\u0010\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(H\u0016J\u0010\u0010,\u001a\u00020\u00062\u0006\u0010)\u001a\u00020+H\u0016J\u0010\u0010.\u001a\u00020\u00062\u0006\u0010)\u001a\u00020-H\u0016J\u0010\u00100\u001a\u00020\u00062\u0006\u0010)\u001a\u00020/H\u0016J\u000e\u00102\u001a\u00020\u00062\u0006\u00101\u001a\u00020 J\u0010\u00103\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nJ\b\u00104\u001a\u0004\u0018\u00010\nJ\u000e\u00107\u001a\u00020\u00062\u0006\u00106\u001a\u000205J\u001c\u0010:\u001a\u00020\u00062\u0014\u00109\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000608R\u0016\u0010=\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010@\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010D\u001a\u00020A8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010H\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020N0M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010<R\u0016\u0010U\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010<R\u0016\u0010W\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010<R\u0016\u0010Y\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010<R\u0018\u0010\\\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001b\u0010e\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0014\u0010h\u001a\u00020 8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010g¨\u0006o"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment;", "Lcom/tplink/libbaseui/base/view/bottomsheet/IoTMVVMBottomSheetFragment;", "Lcom/tplink/iot/databinding/FragmentLightStripLightSettingsDialogBinding;", "Lgr/b;", "Lt00/b;", "Lwz/a;", "Lpf0/j;", "Gd", "", "selectLightType", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "Od", "R9", "pos", "Ld", "Dd", "Ed", "", "effectId", "kd", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "qd", "getLayoutId", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/widget/FrameLayout;", "bottomSheet", "Pc", "initView", "selectedType", "", "selectedStatus", "ra", "hue", "sat", DefaultStatesBean.KEY_BRIGHTNESS, "colorTemp", "N4", "Lhr/d;", "data", "Ud", "Lhr/a;", "pf", "Lhr/b;", "z3", "Lhr/e;", "n8", "need", "Wd", "Sd", "sd", "Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "de", "Lkotlin/Function1;", "callback", "ce", "d", "I", "mMode", "e", "Z", "mNeedPreviewEffect", "Lcom/tplink/libbaseui/base/view/effects/ColorTemperatureSettingFragment;", "f", "Lcom/tplink/libbaseui/base/view/effects/ColorTemperatureSettingFragment;", "mColorTempSettingFragment", "Lcom/tplink/libbaseui/base/view/effects/ColorLightSettingFragment;", "g", "Lcom/tplink/libbaseui/base/view/effects/ColorLightSettingFragment;", "mColorLightSettingFragment", "Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "i", "Lcom/tplink/iot/devices/lightstrip/view/effects/LightStripLightingEffectFragment;", "mLightStripLightingEffectFragment", "", "Landroidx/fragment/app/Fragment;", "k", "[Landroidx/fragment/app/Fragment;", "mFragmentArray", "o", "mColorTempTabPos", "p", "mColorLightTabPos", "q", "mEffectsTabPos", "r", "mSelectLightType", "s", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "mOriginLightState", "v", "Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$b;", "mListener", "Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripLightSettingsViewModel;", "w", "Lpf0/f;", "ud", "()Lcom/tplink/iot/devices/lightstrip/viewmodel/LightStripLightSettingsViewModel;", "mViewModel", "td", "()Z", "mIsDialog", "<init>", "()V", "y", "a", "b", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightStripLightSettingsFragment extends IoTMVVMBottomSheetFragment<FragmentLightStripLightSettingsDialogBinding> implements gr.b, t00.b, wz.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private ColorTemperatureSettingFragment mColorTempSettingFragment;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ColorLightSettingFragment mColorLightSettingFragment;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LightStripLightingEffectFragment mLightStripLightingEffectFragment;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Fragment[] mFragmentArray;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private LightStateBean mOriginLightState;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private b mListener;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f40247x = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private int mMode = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean mNeedPreviewEffect = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int mColorTempTabPos = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int mColorLightTabPos = -1;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private int mEffectsTabPos = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int mSelectLightType = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final pf0.f mViewModel = kotlin.b.b(new yf0.a<LightStripLightSettingsViewModel>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment$mViewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // yf0.a
        public final LightStripLightSettingsViewModel invoke() {
            LightStripLightSettingsFragment lightStripLightSettingsFragment = this.this$0;
            return (LightStripLightSettingsViewModel) ((AndroidViewModel) new ViewModelProvider(lightStripLightSettingsFragment, new IoTViewModelFactory(lightStripLightSettingsFragment, lightStripLightSettingsFragment.getMDeviceIdMD5())).get(LightStripLightSettingsViewModel.class));
        }
    });

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$a;", "", "", "deviceIdMD5", "", RtspHeaders.Values.MODE, "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment;", "a", "EXTRA_LIGHT_STATE", "Ljava/lang/String;", "EXTRA_MODE", "INVALID_TAB_POS", "I", "MODE_DIALOG", "MODE_FRAGMENT", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final LightStripLightSettingsFragment a(String deviceIdMD5, int mode, LightStateBean lightState) {
            kotlin.jvm.internal.j.h(deviceIdMD5, "deviceIdMD5");
            LightStripLightSettingsFragment lightStripLightSettingsFragment = new LightStripLightSettingsFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("ModeExtra", mode);
            bundle.putSerializable("LightStateExtra", lightState);
            bundle.putString("device_id_md5", deviceIdMD5);
            lightStripLightSettingsFragment.setArguments(bundle);
            return lightStripLightSettingsFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$b;", "", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "Lpf0/j;", "Bf", "Q6", "", "effectId", "Sf", LocalDBCustomizedLightingEffect.PREDEFINEDEFFECTID, "r6", "C2", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {

        /* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
        @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
        public static final class a {
            public static void a(b bVar, LightStateBean lightState) {
                kotlin.jvm.internal.j.h(lightState, "lightState");
            }

            public static void b(b bVar, String effectId) {
                kotlin.jvm.internal.j.h(effectId, "effectId");
            }

            public static void c(b bVar, String predefinedEffectId) {
                kotlin.jvm.internal.j.h(predefinedEffectId, "predefinedEffectId");
            }

            public static void d(b bVar, LightStateBean lightState) {
                kotlin.jvm.internal.j.h(lightState, "lightState");
            }
        }

        void Bf(LightStateBean lightStateBean);

        void C2(LightStateBean lightStateBean);

        void Q6(LightStateBean lightStateBean);

        void Sf(String str);

        void r6(String str);
    }

    /* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¨\u0006\t"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$c;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "", "getItemCount", "position", "Landroidx/fragment/app/Fragment;", "createFragment", "<init>", "(Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    private final class c extends FragmentStateAdapter {
        public c() {
            super(LightStripLightSettingsFragment.this);
        }

        @Override // androidx.viewpager2.adapter.FragmentStateAdapter
        public Fragment createFragment(int position) {
            Fragment[] fragmentArr = LightStripLightSettingsFragment.this.mFragmentArray;
            if (fragmentArr == null) {
                kotlin.jvm.internal.j.y("mFragmentArray");
                fragmentArr = null;
            }
            return fragmentArr[position];
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            Fragment[] fragmentArr = LightStripLightSettingsFragment.this.mFragmentArray;
            if (fragmentArr == null) {
                kotlin.jvm.internal.j.y("mFragmentArray");
                fragmentArr = null;
            }
            return fragmentArr.length;
        }
    }

    /* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$d", "Lcom/tplink/iot/devices/lightstrip/view/LightStripLightSettingsFragment$b;", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "Lpf0/j;", "C2", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ yf0.l<LightStateBean, pf0.j> f40249a;

        /* JADX WARN: Multi-variable type inference failed */
        d(yf0.l<? super LightStateBean, pf0.j> lVar) {
            this.f40249a = lVar;
        }

        @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
        public void Bf(LightStateBean lightStateBean) {
            b.a.a(this, lightStateBean);
        }

        @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
        public void C2(LightStateBean lightStateBean) {
            this.f40249a.invoke(lightStateBean);
        }

        @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
        public void Q6(LightStateBean lightStateBean) {
            b.a.d(this, lightStateBean);
        }

        @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
        public void Sf(String str) {
            b.a.b(this, str);
        }

        @Override // com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment.b
        public void r6(String str) {
            b.a.c(this, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ad(LightStripLightSettingsFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Dd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Cd(LightStripLightSettingsFragment this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        this$0.Ed();
    }

    private final void Dd() {
        dismissAllowingStateLoss();
    }

    private final void Ed() {
        b bVar = this.mListener;
        if (bVar != null) {
            bVar.C2(sd());
        }
        dismissAllowingStateLoss();
    }

    private final void Gd() {
        boolean zL = jr.b.l(ud().getColorTempRange(), ud().getIsSupportColorTemp());
        LightStateBean lightStateBean = this.mOriginLightState;
        if (lightStateBean != null) {
            if (lightStateBean.getLightingEffectData() != null) {
                Od(2, lightStateBean);
                return;
            }
            if (lightStateBean.getColorTemp() == 0) {
                Od(1, lightStateBean);
            } else if (zL) {
                Od(2, lightStateBean);
            } else {
                Od(0, lightStateBean);
            }
        }
    }

    private final void Ld(int i11) {
        if (i11 != -1) {
            getMBinding().f33437b.setCurrentItem(i11, false);
        }
    }

    private final void Od(int i11, LightStateBean lightStateBean) {
        this.mSelectLightType = i11;
        ColorTemperatureSettingFragment colorTemperatureSettingFragment = null;
        LightStripLightingEffectFragment lightStripLightingEffectFragment = null;
        ColorLightSettingFragment colorLightSettingFragment = null;
        if (i11 == 0) {
            Ld(this.mColorTempTabPos);
            ColorTemperatureSettingFragment colorTemperatureSettingFragment2 = this.mColorTempSettingFragment;
            if (colorTemperatureSettingFragment2 == null) {
                kotlin.jvm.internal.j.y("mColorTempSettingFragment");
            } else {
                colorTemperatureSettingFragment = colorTemperatureSettingFragment2;
            }
            colorTemperatureSettingFragment.ce(lightStateBean);
            return;
        }
        if (i11 == 1) {
            Ld(this.mColorLightTabPos);
            ColorLightSettingFragment colorLightSettingFragment2 = this.mColorLightSettingFragment;
            if (colorLightSettingFragment2 == null) {
                kotlin.jvm.internal.j.y("mColorLightSettingFragment");
            } else {
                colorLightSettingFragment = colorLightSettingFragment2;
            }
            colorLightSettingFragment.ce(lightStateBean);
            return;
        }
        if (i11 != 2) {
            return;
        }
        Ld(this.mEffectsTabPos);
        LightStripLightingEffectFragment lightStripLightingEffectFragment2 = this.mLightStripLightingEffectFragment;
        if (lightStripLightingEffectFragment2 == null) {
            kotlin.jvm.internal.j.y("mLightStripLightingEffectFragment");
        } else {
            lightStripLightingEffectFragment = lightStripLightingEffectFragment2;
        }
        lightStripLightingEffectFragment.pe(lightStateBean);
    }

    private final void R9() {
        int i11;
        ColorTemperatureSettingFragment colorTemperatureSettingFragment = new ColorTemperatureSettingFragment();
        colorTemperatureSettingFragment.je(this);
        colorTemperatureSettingFragment.fe(this);
        this.mColorTempSettingFragment = colorTemperatureSettingFragment;
        ColorLightSettingFragment colorLightSettingFragment = new ColorLightSettingFragment();
        colorLightSettingFragment.je(this);
        colorLightSettingFragment.fe(this);
        this.mColorLightSettingFragment = colorLightSettingFragment;
        LightStripLightingEffectFragment lightStripLightingEffectFragmentB = LightStripLightingEffectFragment.Companion.b(LightStripLightingEffectFragment.INSTANCE, getMDeviceIdMD5(), 1, false, 4, null);
        lightStripLightingEffectFragmentB.ve(this);
        lightStripLightingEffectFragmentB.re(this);
        this.mLightStripLightingEffectFragment = lightStripLightingEffectFragmentB;
        ArrayList arrayList = new ArrayList();
        LightStripLightingEffectFragment lightStripLightingEffectFragment = null;
        if (jr.b.k(ud().getColorTempRange(), ud().getIsSupportColorTemp())) {
            ColorTemperatureSettingFragment colorTemperatureSettingFragment2 = this.mColorTempSettingFragment;
            if (colorTemperatureSettingFragment2 == null) {
                kotlin.jvm.internal.j.y("mColorTempSettingFragment");
                colorTemperatureSettingFragment2 = null;
            }
            arrayList.add(colorTemperatureSettingFragment2);
            this.mColorTempTabPos = 0;
            int[] iArrN = jr.b.n(ud().getColorTempRange());
            ColorTemperatureSettingFragment colorTemperatureSettingFragment3 = this.mColorTempSettingFragment;
            if (colorTemperatureSettingFragment3 == null) {
                kotlin.jvm.internal.j.y("mColorTempSettingFragment");
                colorTemperatureSettingFragment3 = null;
            }
            colorTemperatureSettingFragment3.Wd(iArrN[0], iArrN[1]);
            i11 = 0;
        } else {
            i11 = -1;
        }
        if (ud().getIsSupportColor()) {
            ColorLightSettingFragment colorLightSettingFragment2 = this.mColorLightSettingFragment;
            if (colorLightSettingFragment2 == null) {
                kotlin.jvm.internal.j.y("mColorLightSettingFragment");
                colorLightSettingFragment2 = null;
            }
            arrayList.add(colorLightSettingFragment2);
            i11++;
            this.mColorLightTabPos = i11;
        }
        if (ud().getIsSupportLightingEffect()) {
            LightStripLightingEffectFragment lightStripLightingEffectFragment2 = this.mLightStripLightingEffectFragment;
            if (lightStripLightingEffectFragment2 == null) {
                kotlin.jvm.internal.j.y("mLightStripLightingEffectFragment");
            } else {
                lightStripLightingEffectFragment = lightStripLightingEffectFragment2;
            }
            arrayList.add(lightStripLightingEffectFragment);
            this.mEffectsTabPos = i11 + 1;
        }
        this.mFragmentArray = (Fragment[]) arrayList.toArray(new Fragment[0]);
    }

    private final void kd(String str) {
        ze0.q<CustomizedEffect> qVarP = ud().p(str);
        final yf0.l<CustomizedEffect, ze0.e> lVar = new yf0.l<CustomizedEffect, ze0.e>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment$applyCustomizedEffect$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(CustomizedEffect it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.ud().A(cr.d.F(cr.d.c(it, this.this$0.ud().getIsSupportSegment(), new LightStripLightSettingsFragment$applyCustomizedEffect$1$effectData$1(this.this$0.ud()))));
            }
        };
        qVarP.T(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.view.v
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripLightSettingsFragment.pd(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e pd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final void qd(String str) {
        ze0.q<PredefinedEffect> qVarS = ud().s(str);
        final yf0.l<PredefinedEffect, ze0.e> lVar = new yf0.l<PredefinedEffect, ze0.e>() { // from class: com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment$applyPredefinedEffect$1
            {
                super(1);
            }

            @Override // yf0.l
            public final ze0.e invoke(PredefinedEffect it) {
                kotlin.jvm.internal.j.h(it, "it");
                return this.this$0.ud().A(cr.d.G(cr.d.d(it, this.this$0.ud().getIsSupportSegment())));
            }
        };
        qVarS.T(new df0.l() { // from class: com.tplink.iot.devices.lightstrip.view.u
            @Override // df0.l
            public final Object apply(Object obj) {
                return LightStripLightSettingsFragment.rd(lVar, obj);
            }
        }).C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ze0.e rd(yf0.l tmp0, Object obj) {
        kotlin.jvm.internal.j.h(tmp0, "$tmp0");
        return (ze0.e) tmp0.invoke(obj);
    }

    private final boolean td() {
        return this.mMode == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LightStripLightSettingsViewModel ud() {
        return (LightStripLightSettingsViewModel) this.mViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void yd(LightStripLightSettingsFragment this$0, TabLayout.Tab tab, int i11) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(tab, "tab");
        if (i11 == this$0.mColorTempTabPos) {
            tab.setText(R.string.white_light);
        } else if (i11 == this$0.mColorLightTabPos) {
            tab.setText(R.string.color_light);
        } else if (i11 == this$0.mEffectsTabPos) {
            tab.setText(R.string.light_strip_effects);
        }
    }

    @Override // wz.a
    public void N4(int i11, int i12, int i13, int i14) {
        LightStateBean lightStateBean = new LightStateBean(i11, i12, i14, i13);
        if (this.mNeedPreviewEffect) {
            ud().z(lightStateBean);
        }
        b bVar = this.mListener;
        if (bVar != null) {
            bVar.Bf(lightStateBean);
        }
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment
    public void Pc(FrameLayout bottomSheet) {
        kotlin.jvm.internal.j.h(bottomSheet, "bottomSheet");
        ViewGroup.LayoutParams layoutParams = bottomSheet.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.height = -1;
        bottomSheet.setLayoutParams(marginLayoutParams);
    }

    public final void Sd(LightStateBean lightStateBean) {
        if (this.mOriginLightState == null) {
            this.mOriginLightState = lightStateBean;
            Gd();
        }
    }

    @Override // gr.b
    public void Ud(NormalColorItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        if (this.mNeedPreviewEffect) {
            ud().z(data.getLightStateBean());
        }
        b bVar = this.mListener;
        if (bVar != null) {
            bVar.Q6(data.getLightStateBean());
        }
    }

    public final void Wd(boolean z11) {
        this.mNeedPreviewEffect = z11;
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment
    public void _$_clearFindViewByIdCache() {
        this.f40247x.clear();
    }

    public final void ce(yf0.l<? super LightStateBean, pf0.j> callback) {
        kotlin.jvm.internal.j.h(callback, "callback");
        this.mListener = new d(callback);
    }

    public final void de(b listener) {
        kotlin.jvm.internal.j.h(listener, "listener");
        this.mListener = listener;
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment
    public int getLayoutId() {
        return R.layout.fragment_light_strip_light_settings_dialog;
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment
    public void initView() {
        R9();
        FragmentLightStripLightSettingsDialogBinding mBinding = getMBinding();
        if (!td()) {
            FrameLayout flRoot = mBinding.f33438c;
            kotlin.jvm.internal.j.g(flRoot, "flRoot");
            flRoot.setPadding(flRoot.getPaddingLeft(), 0, flRoot.getPaddingRight(), flRoot.getPaddingBottom());
        }
        LinearLayout llToolbar = mBinding.f33441f;
        kotlin.jvm.internal.j.g(llToolbar, "llToolbar");
        llToolbar.setVisibility(td() ? 0 : 8);
        mBinding.f33437b.setAdapter(new c());
        mBinding.f33437b.setOffscreenPageLimit(2);
        new TabLayoutMediator(mBinding.f33436a, mBinding.f33437b, new TabLayoutMediator.TabConfigurationStrategy() { // from class: com.tplink.iot.devices.lightstrip.view.r
            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i11) {
                LightStripLightSettingsFragment.yd(this.f40475a, tab, i11);
            }
        }).attach();
        mBinding.f33439d.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightStripLightSettingsFragment.Ad(this.f40476a, view);
            }
        });
        mBinding.f33440e.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightStripLightSettingsFragment.Cd(this.f40477a, view);
            }
        });
        Gd();
    }

    @Override // gr.b
    public void n8(PredefinedEffectsItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        if (this.mNeedPreviewEffect) {
            if (data.getIsDaylight()) {
                LightStateBean daylightState = data.getDaylightState();
                if (daylightState != null) {
                    ud().z(daylightState);
                    b bVar = this.mListener;
                    if (bVar != null) {
                        bVar.Q6(daylightState);
                        return;
                    }
                    return;
                }
                return;
            }
            String strF = data.f();
            if (strF != null) {
                qd(strF);
                b bVar2 = this.mListener;
                if (bVar2 != null) {
                    bVar2.r6(strF);
                }
            }
        }
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.mMode = arguments != null ? arguments.getInt("ModeExtra") : 2;
        Bundle arguments2 = getArguments();
        Serializable serializable = arguments2 != null ? arguments2.getSerializable("LightStateExtra") : null;
        this.mOriginLightState = serializable instanceof LightStateBean ? (LightStateBean) serializable : null;
        if (td()) {
            setStyle(0, 2132017511);
        }
    }

    @Override // com.tplink.libbaseui.base.view.bottomsheet.IoTMVVMBottomSheetFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // gr.b
    public void pf(ColorPaintingItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strE = data.e();
        if (strE != null) {
            if (this.mNeedPreviewEffect) {
                kd(strE);
            }
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.Sf(strE);
            }
        }
    }

    @Override // t00.b
    public void ra(int i11, boolean z11) {
        this.mSelectLightType = i11;
        ColorLightSettingFragment colorLightSettingFragment = null;
        ColorLightSettingFragment colorLightSettingFragment2 = null;
        LightStripLightingEffectFragment lightStripLightingEffectFragment = null;
        if (i11 == 0) {
            LightStripLightingEffectFragment lightStripLightingEffectFragment2 = this.mLightStripLightingEffectFragment;
            if (lightStripLightingEffectFragment2 == null) {
                kotlin.jvm.internal.j.y("mLightStripLightingEffectFragment");
                lightStripLightingEffectFragment2 = null;
            }
            lightStripLightingEffectFragment2.Dd();
            ColorLightSettingFragment colorLightSettingFragment3 = this.mColorLightSettingFragment;
            if (colorLightSettingFragment3 == null) {
                kotlin.jvm.internal.j.y("mColorLightSettingFragment");
            } else {
                colorLightSettingFragment = colorLightSettingFragment3;
            }
            colorLightSettingFragment.Ad();
            return;
        }
        if (i11 == 1) {
            ColorTemperatureSettingFragment colorTemperatureSettingFragment = this.mColorTempSettingFragment;
            if (colorTemperatureSettingFragment == null) {
                kotlin.jvm.internal.j.y("mColorTempSettingFragment");
                colorTemperatureSettingFragment = null;
            }
            colorTemperatureSettingFragment.Ad();
            LightStripLightingEffectFragment lightStripLightingEffectFragment3 = this.mLightStripLightingEffectFragment;
            if (lightStripLightingEffectFragment3 == null) {
                kotlin.jvm.internal.j.y("mLightStripLightingEffectFragment");
            } else {
                lightStripLightingEffectFragment = lightStripLightingEffectFragment3;
            }
            lightStripLightingEffectFragment.Dd();
            return;
        }
        if (i11 != 2) {
            return;
        }
        ColorTemperatureSettingFragment colorTemperatureSettingFragment2 = this.mColorTempSettingFragment;
        if (colorTemperatureSettingFragment2 == null) {
            kotlin.jvm.internal.j.y("mColorTempSettingFragment");
            colorTemperatureSettingFragment2 = null;
        }
        colorTemperatureSettingFragment2.Ad();
        ColorLightSettingFragment colorLightSettingFragment4 = this.mColorLightSettingFragment;
        if (colorLightSettingFragment4 == null) {
            kotlin.jvm.internal.j.y("mColorLightSettingFragment");
        } else {
            colorLightSettingFragment2 = colorLightSettingFragment4;
        }
        colorLightSettingFragment2.Ad();
    }

    public final LightStateBean sd() {
        int i11 = this.mSelectLightType;
        ColorTemperatureSettingFragment colorTemperatureSettingFragment = null;
        LightStripLightingEffectFragment lightStripLightingEffectFragment = null;
        ColorLightSettingFragment colorLightSettingFragment = null;
        if (i11 == 0) {
            ColorTemperatureSettingFragment colorTemperatureSettingFragment2 = this.mColorTempSettingFragment;
            if (colorTemperatureSettingFragment2 == null) {
                kotlin.jvm.internal.j.y("mColorTempSettingFragment");
            } else {
                colorTemperatureSettingFragment = colorTemperatureSettingFragment2;
            }
            return colorTemperatureSettingFragment.Gd();
        }
        if (i11 == 1) {
            ColorLightSettingFragment colorLightSettingFragment2 = this.mColorLightSettingFragment;
            if (colorLightSettingFragment2 == null) {
                kotlin.jvm.internal.j.y("mColorLightSettingFragment");
            } else {
                colorLightSettingFragment = colorLightSettingFragment2;
            }
            return colorLightSettingFragment.Gd();
        }
        if (i11 != 2) {
            return null;
        }
        LightStripLightingEffectFragment lightStripLightingEffectFragment2 = this.mLightStripLightingEffectFragment;
        if (lightStripLightingEffectFragment2 == null) {
            kotlin.jvm.internal.j.y("mLightStripLightingEffectFragment");
        } else {
            lightStripLightingEffectFragment = lightStripLightingEffectFragment2;
        }
        return lightStripLightingEffectFragment.Od();
    }

    @Override // gr.b
    public void z3(CustomizedEffectsItem data) {
        kotlin.jvm.internal.j.h(data, "data");
        String strE = data.e();
        if (strE != null) {
            if (this.mNeedPreviewEffect) {
                kd(strE);
            }
            b bVar = this.mListener;
            if (bVar != null) {
                bVar.Sf(strE);
            }
        }
    }
}
