package com.tplink.hellotp.features.lightingeffects.overview;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.tplink.hellotp.features.device.detail.light.preset.LightPresetSelectionView;
import com.tplink.hellotp.features.device.detail.light.preset.component.LightPresetSelectionComponent;
import com.tplink.hellotp.features.lightingeffects.createedit.a;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.DeleteEffectResult;
import com.tplink.hellotp.features.lightingeffects.createedit.delete.e;
import com.tplink.hellotp.features.lightingeffects.overview.bottombar.LightingEffectsBottomBarComponent;
import com.tplink.hellotp.features.lightingeffects.overview.colorpainting.ColorPaintingEffectsSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.colorpreset.ColorPresetSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.customized.CustomizedEffectsSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.customized.b;
import com.tplink.hellotp.features.lightingeffects.overview.customized.c;
import com.tplink.hellotp.features.lightingeffects.overview.customized.d;
import com.tplink.hellotp.features.lightingeffects.overview.predefined.PredefinedEffectsSectionComponent;
import com.tplink.hellotp.features.lightingeffects.overview.titlebar.LightingEffectsTitleBarComponent;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.ui.bottomsheet.PersistentBottomSheetView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.hellotp.ui.touch.TouchObservableConstraintLayout;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: LightingEffectsOverviewFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001KB\u0007¢\u0006\u0004\bH\u0010IJ\b\u0010\u0004\u001a\u00020\u0003H\u0002J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002J\u0012\u0010\u000e\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J&\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u001a\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u00132\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\b\u0010\u0018\u001a\u00020\u0003H\u0016J\"\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001fH\u0016R\u0018\u0010$\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010C\u001a\u00020@8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006L"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/LightingEffectsOverviewFragment;", "Lcom/tplink/hellotp/fragment/TPFragment;", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/b$a;", "Lpf0/j;", "yd", "Lcom/tplinkra/iot/devices/DeviceContext;", "ud", "", "td", "Lcom/tplink/hellotp/features/lightingeffects/createedit/delete/d;", "deleteEffectResult", "Ad", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onStart", "onStop", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/c;", NotificationCompat.CATEGORY_EVENT, "onEvent", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "g", "Z", "canEdit", "Lcom/tplink/hellotp/ui/touch/TouchObservableConstraintLayout;", "i", "Lcom/tplink/hellotp/ui/touch/TouchObservableConstraintLayout;", "rootView", "Lcom/tplink/hellotp/features/lightingeffects/overview/titlebar/LightingEffectsTitleBarComponent;", "k", "Lcom/tplink/hellotp/features/lightingeffects/overview/titlebar/LightingEffectsTitleBarComponent;", "titleBarComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionComponent;", "o", "Lcom/tplink/hellotp/features/lightingeffects/overview/predefined/PredefinedEffectsSectionComponent;", "predefinedEffectsComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionComponent;", "p", "Lcom/tplink/hellotp/features/lightingeffects/overview/customized/CustomizedEffectsSectionComponent;", "customizedEffectsComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpainting/ColorPaintingEffectsSectionComponent;", "q", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpainting/ColorPaintingEffectsSectionComponent;", "colorPaintingEffectsSectionComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/bottombar/LightingEffectsBottomBarComponent;", "r", "Lcom/tplink/hellotp/features/lightingeffects/overview/bottombar/LightingEffectsBottomBarComponent;", "bottomBarComponent", "Lcom/tplink/hellotp/features/device/detail/light/preset/component/LightPresetSelectionComponent;", "s", "Lcom/tplink/hellotp/features/device/detail/light/preset/component/LightPresetSelectionComponent;", "presetSelectionComponent", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionComponent;", "v", "Lcom/tplink/hellotp/features/lightingeffects/overview/colorpreset/ColorPresetSectionComponent;", "colorPresetComponent", "<init>", "()V", "x", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectsOverviewFragment extends TPFragment implements b.a {

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private TouchObservableConstraintLayout rootView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private LightingEffectsTitleBarComponent titleBarComponent;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private PredefinedEffectsSectionComponent predefinedEffectsComponent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private CustomizedEffectsSectionComponent customizedEffectsComponent;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private LightingEffectsBottomBarComponent bottomBarComponent;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private LightPresetSelectionComponent presetSelectionComponent;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private ColorPresetSectionComponent colorPresetComponent;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f18179w = new LinkedHashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean canEdit = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.lightingeffects.overview.LightingEffectsOverviewFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LightingEffectsOverviewFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/lightingeffects/overview/LightingEffectsOverviewFragment$a;", "", "", "deviceId", "", "canEdit", "Landroidx/fragment/app/Fragment;", "a", "EXTRA_KEY_CAN_EDIT", "Ljava/lang/String;", "EXTRA_KEY_DEVICE_ID", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Fragment a(String deviceId, boolean canEdit) {
            j.h(deviceId, "deviceId");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_KEY_DEVICE_ID", deviceId);
            bundle.putBoolean("EXTRA_KEY_CAN_EDIT", canEdit);
            LightingEffectsOverviewFragment lightingEffectsOverviewFragment = new LightingEffectsOverviewFragment();
            lightingEffectsOverviewFragment.setArguments(bundle);
            return lightingEffectsOverviewFragment;
        }

        private Companion() {
        }
    }

    private final void Ad(DeleteEffectResult deleteEffectResult) {
        e eVar = new e();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            eVar.f(activity, deleteEffectResult);
        }
    }

    private final boolean td() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getBoolean("EXTRA_KEY_CAN_EDIT", true);
        }
        return true;
    }

    private final DeviceContext ud() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey("EXTRA_KEY_DEVICE_ID") || (string = arguments.getString("EXTRA_KEY_DEVICE_ID")) == null) {
            return null;
        }
        return this.f21517a.c().z(string);
    }

    private final void yd() {
        if (!td0.b.m(this.deviceContext, "traits.devices.LightStripLightingEffects")) {
            LightPresetSelectionView lightPresetSelectionView = (LightPresetSelectionView) _$_findCachedViewById(i.component_presets_view);
            if (lightPresetSelectionView != null) {
                lightPresetSelectionView.setVisibility(8);
            }
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(i.component_view_color_painting_effects);
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        if (td0.b.O(this.deviceContext)) {
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(i.component_view_color_painting_effects);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        } else {
            LinearLayout linearLayout3 = (LinearLayout) _$_findCachedViewById(i.component_view_color_painting_effects);
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(0);
            }
        }
        LightPresetSelectionView lightPresetSelectionView2 = (LightPresetSelectionView) _$_findCachedViewById(i.component_presets_view);
        if (lightPresetSelectionView2 == null) {
            return;
        }
        lightPresetSelectionView2.setVisibility(0);
    }

    public void _$_clearFindViewByIdCache() {
        this.f18179w.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f18179w;
        View view = map.get(Integer.valueOf(i11));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null || (viewFindViewById = view2.findViewById(i11)) == null) {
            return null;
        }
        map.put(Integer.valueOf(i11), viewFindViewById);
        return viewFindViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        DeleteEffectResult deleteEffectResultA;
        super.onActivityResult(i11, i12, intent);
        a.Companion companion = a.INSTANCE;
        if (i11 == companion.b() && i12 == -1 && (deleteEffectResultA = companion.a(intent)) != null) {
            Ad(deleteEffectResultA);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.deviceContext = ud();
        this.canEdit = td();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_lighting_effects_overview, container, false);
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.lightingeffects.overview.customized.b.a
    public void onEvent(c event) {
        j.h(event, "event");
        if (event instanceof c.EffectSelected ? true : event instanceof c.a) {
            CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
            ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = null;
            if (customizedEffectsSectionComponent == null) {
                j.y("customizedEffectsComponent");
                customizedEffectsSectionComponent = null;
            }
            customizedEffectsSectionComponent.getView().rf(new d.EditModeState(false));
            ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent2 = this.colorPaintingEffectsSectionComponent;
            if (colorPaintingEffectsSectionComponent2 == null) {
                j.y("colorPaintingEffectsSectionComponent");
            } else {
                colorPaintingEffectsSectionComponent = colorPaintingEffectsSectionComponent2;
            }
            colorPaintingEffectsSectionComponent.getView().rf(new d.EditModeState(false));
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent = this.titleBarComponent;
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = null;
        if (lightingEffectsTitleBarComponent == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent2 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent2 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent2 = null;
        }
        lightingEffectsTitleBarComponent.Va(predefinedEffectsSectionComponent2);
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent2 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent2 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent2 = null;
        }
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent = null;
        }
        lightingEffectsTitleBarComponent2.Va(customizedEffectsSectionComponent);
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent3 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent3 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent3 = null;
        }
        ColorPresetSectionComponent colorPresetSectionComponent = this.colorPresetComponent;
        if (colorPresetSectionComponent == null) {
            j.y("colorPresetComponent");
            colorPresetSectionComponent = null;
        }
        lightingEffectsTitleBarComponent3.Va(colorPresetSectionComponent);
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent4 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent4 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent4 = null;
        }
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent = null;
        }
        lightingEffectsTitleBarComponent4.Va(colorPaintingEffectsSectionComponent);
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent3 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent3 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent3 = null;
        }
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent = null;
        }
        predefinedEffectsSectionComponent3.Va(lightingEffectsBottomBarComponent);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent2 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent2 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent2 = null;
        }
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent5 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent5 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent5 = null;
        }
        customizedEffectsSectionComponent2.Va(lightingEffectsTitleBarComponent5);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent3 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent3 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent3 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent4 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent4 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent4 = null;
        }
        customizedEffectsSectionComponent3.Va(predefinedEffectsSectionComponent4);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent4 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent4 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent4 = null;
        }
        ColorPresetSectionComponent colorPresetSectionComponent2 = this.colorPresetComponent;
        if (colorPresetSectionComponent2 == null) {
            j.y("colorPresetComponent");
            colorPresetSectionComponent2 = null;
        }
        customizedEffectsSectionComponent4.Va(colorPresetSectionComponent2);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent5 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent5 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent5 = null;
        }
        customizedEffectsSectionComponent5.Va(this);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent2 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent2 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent2 = null;
        }
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent6 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent6 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent6 = null;
        }
        colorPaintingEffectsSectionComponent2.Va(lightingEffectsTitleBarComponent6);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent3 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent3 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent3 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent5 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent5 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent5 = null;
        }
        colorPaintingEffectsSectionComponent3.Va(predefinedEffectsSectionComponent5);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent4 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent4 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent4 = null;
        }
        ColorPresetSectionComponent colorPresetSectionComponent3 = this.colorPresetComponent;
        if (colorPresetSectionComponent3 == null) {
            j.y("colorPresetComponent");
            colorPresetSectionComponent3 = null;
        }
        colorPaintingEffectsSectionComponent4.Va(colorPresetSectionComponent3);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent5 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent5 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent5 = null;
        }
        colorPaintingEffectsSectionComponent5.Va(this);
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent2 = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent2 == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent2 = null;
        }
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent7 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent7 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent7 = null;
        }
        lightingEffectsBottomBarComponent2.Va(lightingEffectsTitleBarComponent7);
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent3 = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent3 == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent3 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent6 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent6 == null) {
            j.y("predefinedEffectsComponent");
        } else {
            predefinedEffectsSectionComponent = predefinedEffectsSectionComponent6;
        }
        lightingEffectsBottomBarComponent3.Va(predefinedEffectsSectionComponent);
        TouchObservableConstraintLayout touchObservableConstraintLayout = this.rootView;
        if (touchObservableConstraintLayout != null) {
            LightPresetSelectionView component_presets_view = (LightPresetSelectionView) _$_findCachedViewById(i.component_presets_view);
            j.g(component_presets_view, "component_presets_view");
            touchObservableConstraintLayout.Va(component_presets_view);
        }
    }

    @Override // com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent = this.titleBarComponent;
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = null;
        if (lightingEffectsTitleBarComponent == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent2 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent2 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent2 = null;
        }
        lightingEffectsTitleBarComponent.fc(predefinedEffectsSectionComponent2);
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent2 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent2 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent2 = null;
        }
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent = null;
        }
        lightingEffectsTitleBarComponent2.fc(customizedEffectsSectionComponent);
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent3 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent3 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent3 = null;
        }
        ColorPresetSectionComponent colorPresetSectionComponent = this.colorPresetComponent;
        if (colorPresetSectionComponent == null) {
            j.y("colorPresetComponent");
            colorPresetSectionComponent = null;
        }
        lightingEffectsTitleBarComponent3.fc(colorPresetSectionComponent);
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent4 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent4 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent4 = null;
        }
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent = null;
        }
        lightingEffectsTitleBarComponent4.fc(colorPaintingEffectsSectionComponent);
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent3 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent3 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent3 = null;
        }
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent = null;
        }
        predefinedEffectsSectionComponent3.fc(lightingEffectsBottomBarComponent);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent2 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent2 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent2 = null;
        }
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent5 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent5 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent5 = null;
        }
        customizedEffectsSectionComponent2.fc(lightingEffectsTitleBarComponent5);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent3 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent3 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent3 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent4 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent4 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent4 = null;
        }
        customizedEffectsSectionComponent3.fc(predefinedEffectsSectionComponent4);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent4 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent4 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent4 = null;
        }
        ColorPresetSectionComponent colorPresetSectionComponent2 = this.colorPresetComponent;
        if (colorPresetSectionComponent2 == null) {
            j.y("colorPresetComponent");
            colorPresetSectionComponent2 = null;
        }
        customizedEffectsSectionComponent4.fc(colorPresetSectionComponent2);
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent5 = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent5 == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent5 = null;
        }
        customizedEffectsSectionComponent5.fc(this);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent2 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent2 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent2 = null;
        }
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent6 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent6 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent6 = null;
        }
        colorPaintingEffectsSectionComponent2.fc(lightingEffectsTitleBarComponent6);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent3 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent3 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent3 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent5 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent5 == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent5 = null;
        }
        colorPaintingEffectsSectionComponent3.fc(predefinedEffectsSectionComponent5);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent4 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent4 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent4 = null;
        }
        ColorPresetSectionComponent colorPresetSectionComponent3 = this.colorPresetComponent;
        if (colorPresetSectionComponent3 == null) {
            j.y("colorPresetComponent");
            colorPresetSectionComponent3 = null;
        }
        colorPaintingEffectsSectionComponent4.fc(colorPresetSectionComponent3);
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent5 = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent5 == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent5 = null;
        }
        colorPaintingEffectsSectionComponent5.fc(this);
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent2 = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent2 == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent2 = null;
        }
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent7 = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent7 == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent7 = null;
        }
        lightingEffectsBottomBarComponent2.fc(lightingEffectsTitleBarComponent7);
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent3 = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent3 == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent3 = null;
        }
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent6 = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent6 == null) {
            j.y("predefinedEffectsComponent");
        } else {
            predefinedEffectsSectionComponent = predefinedEffectsSectionComponent6;
        }
        lightingEffectsBottomBarComponent3.fc(predefinedEffectsSectionComponent);
        TouchObservableConstraintLayout touchObservableConstraintLayout = this.rootView;
        if (touchObservableConstraintLayout != null) {
            LightPresetSelectionView component_presets_view = (LightPresetSelectionView) _$_findCachedViewById(i.component_presets_view);
            j.g(component_presets_view, "component_presets_view");
            touchObservableConstraintLayout.fc(component_presets_view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        ColorPresetSectionComponent colorPresetSectionComponent = null;
        this.rootView = view instanceof TouchObservableConstraintLayout ? (TouchObservableConstraintLayout) view : null;
        TitleBarView titleBarView = (TitleBarView) _$_findCachedViewById(i.titleBarView);
        j.g(titleBarView, "titleBarView");
        this.titleBarComponent = new LightingEffectsTitleBarComponent(titleBarView, this.canEdit);
        Lifecycle lifecycle = getLifecycle();
        LightingEffectsTitleBarComponent lightingEffectsTitleBarComponent = this.titleBarComponent;
        if (lightingEffectsTitleBarComponent == null) {
            j.y("titleBarComponent");
            lightingEffectsTitleBarComponent = null;
        }
        lifecycle.addObserver(lightingEffectsTitleBarComponent);
        LinearLayout component_view_predefined_effects = (LinearLayout) _$_findCachedViewById(i.component_view_predefined_effects);
        j.g(component_view_predefined_effects, "component_view_predefined_effects");
        this.predefinedEffectsComponent = new PredefinedEffectsSectionComponent(component_view_predefined_effects, this.deviceContext, false, null, 12, null);
        Lifecycle lifecycle2 = getLifecycle();
        PredefinedEffectsSectionComponent predefinedEffectsSectionComponent = this.predefinedEffectsComponent;
        if (predefinedEffectsSectionComponent == null) {
            j.y("predefinedEffectsComponent");
            predefinedEffectsSectionComponent = null;
        }
        lifecycle2.addObserver(predefinedEffectsSectionComponent);
        LinearLayout component_view_customized_effects = (LinearLayout) _$_findCachedViewById(i.component_view_customized_effects);
        j.g(component_view_customized_effects, "component_view_customized_effects");
        this.customizedEffectsComponent = new CustomizedEffectsSectionComponent(component_view_customized_effects, this.deviceContext, false, null, null, 28, null);
        Lifecycle lifecycle3 = getLifecycle();
        CustomizedEffectsSectionComponent customizedEffectsSectionComponent = this.customizedEffectsComponent;
        if (customizedEffectsSectionComponent == null) {
            j.y("customizedEffectsComponent");
            customizedEffectsSectionComponent = null;
        }
        lifecycle3.addObserver(customizedEffectsSectionComponent);
        LinearLayout component_view_color_painting_effects = (LinearLayout) _$_findCachedViewById(i.component_view_color_painting_effects);
        j.g(component_view_color_painting_effects, "component_view_color_painting_effects");
        this.colorPaintingEffectsSectionComponent = new ColorPaintingEffectsSectionComponent(component_view_color_painting_effects, this.deviceContext, false, null, 12, null);
        Lifecycle lifecycle4 = getLifecycle();
        ColorPaintingEffectsSectionComponent colorPaintingEffectsSectionComponent = this.colorPaintingEffectsSectionComponent;
        if (colorPaintingEffectsSectionComponent == null) {
            j.y("colorPaintingEffectsSectionComponent");
            colorPaintingEffectsSectionComponent = null;
        }
        lifecycle4.addObserver(colorPaintingEffectsSectionComponent);
        PersistentBottomSheetView bottom_bar_actions = (PersistentBottomSheetView) _$_findCachedViewById(i.bottom_bar_actions);
        j.g(bottom_bar_actions, "bottom_bar_actions");
        this.bottomBarComponent = new LightingEffectsBottomBarComponent(bottom_bar_actions);
        Lifecycle lifecycle5 = getLifecycle();
        LightingEffectsBottomBarComponent lightingEffectsBottomBarComponent = this.bottomBarComponent;
        if (lightingEffectsBottomBarComponent == null) {
            j.y("bottomBarComponent");
            lightingEffectsBottomBarComponent = null;
        }
        lifecycle5.addObserver(lightingEffectsBottomBarComponent);
        LightPresetSelectionView component_presets_view = (LightPresetSelectionView) _$_findCachedViewById(i.component_presets_view);
        j.g(component_presets_view, "component_presets_view");
        this.presetSelectionComponent = new LightPresetSelectionComponent(component_presets_view, this.deviceContext);
        Lifecycle lifecycle6 = getLifecycle();
        LightPresetSelectionComponent lightPresetSelectionComponent = this.presetSelectionComponent;
        if (lightPresetSelectionComponent == null) {
            j.y("presetSelectionComponent");
            lightPresetSelectionComponent = null;
        }
        lifecycle6.addObserver(lightPresetSelectionComponent);
        LinearLayout component_view_colors = (LinearLayout) _$_findCachedViewById(i.component_view_colors);
        j.g(component_view_colors, "component_view_colors");
        this.colorPresetComponent = new ColorPresetSectionComponent(component_view_colors, this.deviceContext, null, 4, null);
        Lifecycle lifecycle7 = getLifecycle();
        ColorPresetSectionComponent colorPresetSectionComponent2 = this.colorPresetComponent;
        if (colorPresetSectionComponent2 == null) {
            j.y("colorPresetComponent");
        } else {
            colorPresetSectionComponent = colorPresetSectionComponent2;
        }
        lifecycle7.addObserver(colorPresetSectionComponent);
        yd();
    }
}
