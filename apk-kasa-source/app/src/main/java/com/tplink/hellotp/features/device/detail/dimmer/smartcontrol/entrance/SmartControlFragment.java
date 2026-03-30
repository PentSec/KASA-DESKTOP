package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.SmartControlView;
import com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.triggersensor.TriggerSensorManagerActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmode.detail.CreateEditSmartModeActivity;
import com.tplink.hellotp.features.device.detail.dimmer.smartmodeguide.SmartModeGuideActivity;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.hellotp.ui.mvp.AbstractMvpFragment;
import com.tplink.hellotp.ui.svg.AppSVGImageView;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.Routine;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.h;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: SmartControlFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 G2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00022\u00020\u00042\u00020\u0005:\u0001HB\u0007¢\u0006\u0004\bE\u0010FJ\b\u0010\u0007\u001a\u00020\u0006H\u0002J\u0012\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002J&\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0006H\u0016J\b\u0010\u001a\u001a\u00020\u0003H\u0016J-\u0010\u001d\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u0006H\u0016J\u0010\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u000bH\u0016J\u0010\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u000bH\u0016J\u0010\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020$H\u0016J\u0012\u0010(\u001a\u00020\u00062\b\u0010'\u001a\u0004\u0018\u00010\u0015H\u0016J\"\u0010-\u001a\u00020\u00062\u0006\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020$2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016R\u0018\u00100\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010/R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b7\u00105R\u0016\u0010;\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u00105R\u0016\u0010B\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010#R\u0016\u0010D\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010#¨\u0006I"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartControlFragment;", "Lcom/tplink/hellotp/ui/mvp/AbstractMvpFragment;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/c;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/b;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/SmartControlView$a;", "Landroid/view/View$OnClickListener;", "Lpf0/j;", "Ed", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "smartMode", "Ld", "", "show", "Gd", "f1", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "view", "onViewCreated", "onResume", "Dd", "motionEnabled", "lightEnabled", "Y6", "(Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "i", PreviewAudio.AUDIO_ENABLE, "R5", "isChecked", "Z", "", "position", "s0", "v", "onClick", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "k", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "Landroid/widget/TextView;", "o", "Landroid/widget/TextView;", "createBtn", "p", "editBtn", "q", "Landroid/view/View;", "smartControlContainer", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/SmartControlView;", "r", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/SmartControlView;", "smartControlView", "s", "sensorState", "motionEnabledState", "w", "lightEnabledState", "<init>", "()V", "y", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class SmartControlFragment extends AbstractMvpFragment<c, b> implements c, SmartControlView.a, View.OnClickListener {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f13574z = SmartControlFragment.class.getSimpleName();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private DeviceContext deviceContext;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private SmartMode smartMode;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private TextView createBtn;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private TextView editBtn;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private View smartControlContainer;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private SmartControlView smartControlView;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private TextView sensorState;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Map<Integer, View> f13584x = new LinkedHashMap();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean motionEnabledState = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean lightEnabledState = true;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.SmartControlFragment$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SmartControlFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001f\u0010\u0007\u001a\n \u0006*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\r\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0013"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartControlFragment$a;", "", "", "deviceId", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/SmartControlFragment;", "b", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "EXTRA_DEVICE_ID", "", "STATE_BOTH_REPRESENT", "I", "STATE_LIGHT_REPRESENT", "STATE_MOTION_REPRESENT", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return SmartControlFragment.f13574z;
        }

        public final SmartControlFragment b(String deviceId) {
            j.h(deviceId, "deviceId");
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA_DEVICE_ID", deviceId);
            SmartControlFragment smartControlFragment = new SmartControlFragment();
            smartControlFragment.setArguments(bundle);
            return smartControlFragment;
        }

        private Companion() {
        }
    }

    private final void Ed() {
        String string;
        AppManager appManagerC;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("EXTRA_DEVICE_ID")) == null || TextUtils.isEmpty(string)) {
            return;
        }
        i iVarU = i.u();
        this.deviceContext = (iVarU == null || (appManagerC = iVarU.c()) == null) ? null : appManagerC.z(string);
    }

    private final void Gd(boolean z11) {
        View view = null;
        if (z11) {
            ((ConstraintLayout) _$_findCachedViewById(u7.i.empty_view_layout)).setVisibility(0);
            View view2 = this.smartControlContainer;
            if (view2 == null) {
                j.y("smartControlContainer");
            } else {
                view = view2;
            }
            view.setVisibility(8);
            return;
        }
        ((ConstraintLayout) _$_findCachedViewById(u7.i.empty_view_layout)).setVisibility(8);
        View view3 = this.smartControlContainer;
        if (view3 == null) {
            j.y("smartControlContainer");
        } else {
            view = view3;
        }
        view.setVisibility(0);
    }

    private final void Ld(SmartMode smartMode) {
        String strR = oc.a.r(getContext(), smartMode, Boolean.valueOf(this.motionEnabledState), Boolean.valueOf(this.lightEnabledState));
        TextView textView = null;
        if (TextUtils.isEmpty(strR)) {
            TextView textView2 = this.sensorState;
            if (textView2 == null) {
                j.y("sensorState");
            } else {
                textView = textView2;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView3 = this.sensorState;
        if (textView3 == null) {
            j.y("sensorState");
            textView3 = null;
        }
        textView3.setText(strR);
        if (!(smartMode != null && smartMode.isEnable() == 1)) {
            TextView textView4 = this.sensorState;
            if (textView4 == null) {
                j.y("sensorState");
            } else {
                textView = textView4;
            }
            textView.setVisibility(8);
            return;
        }
        ie.b bVarC = ie.b.c(getContext());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("TAG_SMART_MODE_SENSOR_NEED_DETAIL_INDICATOR");
        DeviceContext deviceContext = this.deviceContext;
        sb2.append(deviceContext != null ? deviceContext.getDeviceId() : null);
        bVarC.d(sb2.toString(), true);
        TextView textView5 = this.sensorState;
        if (textView5 == null) {
            j.y("sensorState");
        } else {
            textView = textView5;
        }
        textView.setVisibility(0);
    }

    private final void f1(boolean z11) {
        if (!this.f21519c || getActivity() == null) {
            return;
        }
        if (z11) {
            ln.b.d((AppCompatActivity) getActivity(), ln.b.f82009a, true);
        } else {
            ln.b.g((AppCompatActivity) getActivity(), ln.b.f82009a);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Dd, reason: merged with bridge method [inline-methods] */
    public b i1() {
        zd0.a appConfig = zd0.a.s(getContext());
        j.g(appConfig, "appConfig");
        return new d(appConfig, new SmartControlAndSensorStateInteractorImpl(appConfig));
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c
    public void R5(boolean z11) {
        SmartControlView smartControlView = this.smartControlView;
        TextView textView = null;
        if (smartControlView == null) {
            j.y("smartControlView");
            smartControlView = null;
        }
        smartControlView.R5(z11);
        if (!z11) {
            TextView textView2 = this.editBtn;
            if (textView2 == null) {
                j.y("editBtn");
                textView2 = null;
            }
            textView2.setVisibility(8);
            TextView textView3 = this.sensorState;
            if (textView3 == null) {
                j.y("sensorState");
            } else {
                textView = textView3;
            }
            textView.setVisibility(8);
            return;
        }
        TextView textView4 = this.editBtn;
        if (textView4 == null) {
            j.y("editBtn");
            textView4 = null;
        }
        textView4.setVisibility(0);
        if (oc.a.v(this.smartMode, Boolean.valueOf(this.motionEnabledState), Boolean.valueOf(this.lightEnabledState)) != 0) {
            TextView textView5 = this.sensorState;
            if (textView5 == null) {
                j.y("sensorState");
                textView5 = null;
            }
            textView5.setVisibility(0);
            ie.b bVarC = ie.b.c(getContext());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("TAG_SMART_MODE_SENSOR_NEED_DETAIL_INDICATOR");
            DeviceContext deviceContext = this.deviceContext;
            sb2.append(deviceContext != null ? deviceContext.getDeviceId() : null);
            bVarC.d(sb2.toString(), true);
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c
    public void Y6(SmartMode smartMode, Boolean motionEnabled, Boolean lightEnabled) {
        f1(false);
        if (smartMode != null) {
            this.smartMode = smartMode;
        }
        if (motionEnabled != null) {
            this.motionEnabledState = motionEnabled.booleanValue();
        }
        if (lightEnabled != null) {
            this.lightEnabledState = lightEnabled.booleanValue();
        }
        if (smartMode == null) {
            Gd(true);
            return;
        }
        Gd(false);
        this.smartMode = smartMode;
        SmartControlView smartControlView = null;
        if (smartMode.isEnable() == 0) {
            TextView textView = this.editBtn;
            if (textView == null) {
                j.y("editBtn");
                textView = null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = this.editBtn;
            if (textView2 == null) {
                j.y("editBtn");
                textView2 = null;
            }
            textView2.setVisibility(0);
        }
        Ld(smartMode);
        SmartControlView smartControlView2 = this.smartControlView;
        if (smartControlView2 == null) {
            j.y("smartControlView");
        } else {
            smartControlView = smartControlView2;
        }
        smartControlView.K(smartMode);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.SmartControlView.a
    public void Z(boolean z11) {
        SmartMode smartMode;
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext == null || (smartMode = this.smartMode) == null) {
            return;
        }
        ((b) this.f22611g).F1(deviceContext, z11, smartMode);
    }

    public void _$_clearFindViewByIdCache() {
        this.f13584x.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.f13584x;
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

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance.c
    public void i() {
        View view = getView();
        if (view != null) {
            Snackbar.make(view, getString(p.text_something_went_wrong), 0).show();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || i11 != SmartModeGuideActivity.f13777o) {
            if (i12 == -1 && i11 == TriggerSensorManagerActivity.f13595i) {
                if (intent != null && intent.hasExtra("KEY_EXTRA_FRAGMENT_CODE")) {
                    int intExtra = intent.getIntExtra("KEY_EXTRA_FRAGMENT_CODE", 0);
                    if (intExtra == 16) {
                        this.motionEnabledState = intent.getBooleanExtra("KEY_EXTRA_RETURN_STATE", this.motionEnabledState);
                    } else if (intExtra == 17) {
                        this.lightEnabledState = intent.getBooleanExtra("KEY_EXTRA_RETURN_STATE", this.lightEnabledState);
                    }
                    Ld(this.smartMode);
                    return;
                }
                return;
            }
            return;
        }
        if (intent != null && intent.hasExtra("KEY_SELECTED_MODE_POS")) {
            int intExtra2 = intent.getIntExtra("KEY_SELECTED_MODE_POS", 0);
            List<SmartMode> listH = oc.a.h();
            if (listH == null || intExtra2 >= listH.size()) {
                FragmentActivity activity = getActivity();
                DeviceContext deviceContext = this.deviceContext;
                CreateEditSmartModeActivity.sh(activity, deviceContext != null ? deviceContext.getDeviceId() : null, false, null, false, this.motionEnabledState, this.lightEnabledState);
            } else {
                FragmentActivity activity2 = getActivity();
                DeviceContext deviceContext2 = this.deviceContext;
                CreateEditSmartModeActivity.sh(activity2, deviceContext2 != null ? deviceContext2.getDeviceId() : null, false, listH.get(intExtra2), true, this.motionEnabledState, this.lightEnabledState);
            }
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.finish();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z11 = false;
        if (view != null && view.getId() == u7.i.create_btn) {
            ConstraintLayout empty_view_layout = (ConstraintLayout) _$_findCachedViewById(u7.i.empty_view_layout);
            j.g(empty_view_layout, "empty_view_layout");
            if (!(empty_view_layout.getVisibility() == 0)) {
                FragmentActivity activity = getActivity();
                DeviceContext deviceContext = this.deviceContext;
                CreateEditSmartModeActivity.rh(activity, deviceContext != null ? deviceContext.getDeviceId() : null, true, this.smartMode, this.motionEnabledState, this.lightEnabledState);
                return;
            }
            FragmentActivity activity2 = getActivity();
            DeviceContext deviceContext2 = this.deviceContext;
            CreateEditSmartModeActivity.rh(activity2, deviceContext2 != null ? deviceContext2.getDeviceId() : null, false, null, this.motionEnabledState, this.lightEnabledState);
            FragmentActivity activity3 = getActivity();
            if (activity3 != null) {
                activity3.finish();
                return;
            }
            return;
        }
        if (view != null && view.getId() == u7.i.edit_btn) {
            FragmentActivity activity4 = getActivity();
            DeviceContext deviceContext3 = this.deviceContext;
            CreateEditSmartModeActivity.rh(activity4, deviceContext3 != null ? deviceContext3.getDeviceId() : null, true, this.smartMode, this.motionEnabledState, this.lightEnabledState);
            return;
        }
        if (view != null && view.getId() == u7.i.state_indicator) {
            z11 = true;
        }
        if (z11) {
            int iV = oc.a.v(this.smartMode, Boolean.valueOf(this.motionEnabledState), Boolean.valueOf(this.lightEnabledState));
            if (iV != 1) {
                if (iV == 2) {
                    FragmentActivity activity5 = getActivity();
                    DeviceContext deviceContext4 = this.deviceContext;
                    TriggerSensorManagerActivity.sh(activity5, 17, deviceContext4 != null ? deviceContext4.getDeviceId() : null);
                    return;
                } else if (iV != 3) {
                    return;
                }
            }
            FragmentActivity activity6 = getActivity();
            DeviceContext deviceContext5 = this.deviceContext;
            TriggerSensorManagerActivity.sh(activity6, 16, deviceContext5 != null ? deviceContext5.getDeviceId() : null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.h(inflater, "inflater");
        return inflater.inflate(u7.j.fragment_layout_smart_control, container, false);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        DeviceContext deviceContext = this.deviceContext;
        if (deviceContext != null) {
            f1(true);
            ((b) this.f22611g).w5(deviceContext);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        Ed();
        AppSVGImageView appSVGImageView = (AppSVGImageView) _$_findCachedViewById(u7.i.image_smart_mode_empty_background);
        if (appSVGImageView != null) {
            appSVGImageView.setImageDrawable(getResources().getDrawable(h.ic_smart_mode_empty));
        }
        TextViewPlus create_btn = (TextViewPlus) _$_findCachedViewById(u7.i.create_btn);
        j.g(create_btn, "create_btn");
        this.createBtn = create_btn;
        TextViewPlus textViewPlus = null;
        if (create_btn == null) {
            j.y("createBtn");
            create_btn = null;
        }
        create_btn.setOnClickListener(this);
        ScrollView smart_control_container = (ScrollView) _$_findCachedViewById(u7.i.smart_control_container);
        j.g(smart_control_container, "smart_control_container");
        this.smartControlContainer = smart_control_container;
        View view_$_findCachedViewById = _$_findCachedViewById(u7.i.smart_control_view);
        j.f(view_$_findCachedViewById, "null cannot be cast to non-null type com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.SmartControlView");
        SmartControlView smartControlView = (SmartControlView) view_$_findCachedViewById;
        this.smartControlView = smartControlView;
        if (smartControlView == null) {
            j.y("smartControlView");
            smartControlView = null;
        }
        smartControlView.setSmartControlListener(this);
        TextViewPlus edit_btn = (TextViewPlus) _$_findCachedViewById(u7.i.edit_btn);
        j.g(edit_btn, "edit_btn");
        this.editBtn = edit_btn;
        if (edit_btn == null) {
            j.y("editBtn");
            edit_btn = null;
        }
        edit_btn.setOnClickListener(this);
        TextViewPlus state_indicator = (TextViewPlus) _$_findCachedViewById(u7.i.state_indicator);
        j.g(state_indicator, "state_indicator");
        this.sensorState = state_indicator;
        if (state_indicator == null) {
            j.y("sensorState");
        } else {
            textViewPlus = state_indicator;
        }
        textViewPlus.setOnClickListener(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.SmartControlView.a
    public void s0(int i11) {
        List<Routine> routineList;
        SmartControlView smartControlView = this.smartControlView;
        Routine routine = null;
        if (smartControlView == null) {
            j.y("smartControlView");
            smartControlView = null;
        }
        SmartMode smartMode = this.smartMode;
        if (smartMode != null && (routineList = smartMode.getRoutineList()) != null) {
            routine = routineList.get(i11);
        }
        smartControlView.E(routine);
    }
}
