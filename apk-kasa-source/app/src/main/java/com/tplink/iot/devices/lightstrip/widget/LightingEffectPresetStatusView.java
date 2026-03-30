package com.tplink.iot.devices.lightstrip.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tplink.iot.devices.lightstrip.lightingeffect.LightingEffectFactory;
import com.tplink.iot.devices.lightstrip.view.LightStripLightSettingsFragment;
import com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog;
import com.tplink.libbaseui.base.widget.lightstrip.LightingEffectPointView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.AutoLightBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplinkra.iot.events.EventConstants;
import hr.NormalColorItem;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.p;

/* JADX INFO: compiled from: LightingEffectPresetStatusView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 d2\u00020\u00012\u00020\u00022\u00020\u0003:\u00027;B'\b\u0007\u0012\u0006\u0010^\u001a\u00020]\u0012\n\b\u0002\u0010`\u001a\u0004\u0018\u00010_\u0012\b\b\u0002\u0010a\u001a\u000201¢\u0006\u0004\bb\u0010cJ\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0002J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\r\u001a\u00020\u0004H\u0002J\b\u0010\u000e\u001a\u00020\u0004H\u0002J\u0012\u0010\u000f\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0004H\u0003J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bJ\u000e\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0013J\u000e\u0010 \u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!J\u0006\u0010%\u001a\u00020$J\u0010\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010$J\u0006\u0010(\u001a\u00020\u0004J\u0010\u0010*\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u001bJ\u0016\u0010-\u001a\u00020\u00042\u000e\u0010,\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010+J\u0012\u0010.\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u001bH\u0016J\u0018\u00103\u001a\u00020\u00042\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0016J\b\u00104\u001a\u00020\u0004H\u0016J\b\u00105\u001a\u00020\u0004H\u0016R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010E\u001a\u00020B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010K\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010JR\u0014\u0010L\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010JR\u0014\u0010M\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010JR\u0016\u0010O\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010NR\u0018\u0010Q\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010PR\u0018\u0010S\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010RR\u0016\u0010U\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010TR\u0016\u0010V\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010NR\u0018\u0010Y\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[¨\u0006e"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetStatusView;", "Landroid/widget/FrameLayout;", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout$a;", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog$a;", "Lpf0/j;", "m", "l", "n", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "lightState", "g", "f", "k", "i", "h", "q", "s", "o", "p", "", "visible", "setSetLightingTextViewVisible", "Landroid/widget/TextView;", "getHeaderTextView", "Landroidx/fragment/app/FragmentManager;", "fm", "setFragmentManager", "", "deviceIdMD5", "setDeviceIdMD5", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "setViewEnabled", "setAutoLightViewVisible", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetStatusView$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnPresetStatusChangedListener", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/bulb/DesiredStatesBean;", "getDesiredStates", "desiredStates", "setDesiredStates", "j", "autoMode", "setAutoLightMode", "", "presets", "r", "c9", "Lir/a;", "data", "", "pos", "Fe", "P", "O5", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout;", "a", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetLayout;", "mLightingEffectPresetLayout", "Landroid/widget/RelativeLayout;", "b", "Landroid/widget/RelativeLayout;", "mStatusLayout", "Landroid/widget/LinearLayout;", "c", "Landroid/widget/LinearLayout;", "mStatusInfoLayout", "Landroid/view/View;", "d", "Landroid/view/View;", "mMaskView", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightingEffectPointView;", "e", "Lcom/tplink/libbaseui/base/widget/lightstrip/LightingEffectPointView;", "mLightingEffectPointView", "Landroid/widget/TextView;", "mBrightnessTv", "mAutoModeTv", "mSetLightingTv", "Ljava/lang/String;", "mDeviceIdMD5", "Landroidx/fragment/app/FragmentManager;", "mFragmentManager", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "mPickedLightState", "Z", "mIsAutoLight", "mAutoLightMode", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog;", "Lcom/tplink/libbaseui/base/view/colorbulb/EditAutoDialog;", "mEditAutoLightDialog", "v", "Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetStatusView$b;", "mStatusChangedListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "x", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectPresetStatusView extends FrameLayout implements LightingEffectPresetLayout.a, EditAutoDialog.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LightingEffectPresetLayout mLightingEffectPresetLayout;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final RelativeLayout mStatusLayout;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final LinearLayout mStatusInfoLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final View mMaskView;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final LightingEffectPointView mLightingEffectPointView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextView mBrightnessTv;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final TextView mAutoModeTv;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final TextView mSetLightingTv;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private String mDeviceIdMD5;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private FragmentManager mFragmentManager;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private LightStateBean mPickedLightState;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean mIsAutoLight;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private String mAutoLightMode;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private EditAutoDialog mEditAutoLightDialog;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private b mStatusChangedListener;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Map<Integer, View> f40670w;

    /* JADX INFO: compiled from: LightingEffectPresetStatusView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/LightingEffectPresetStatusView$b;", "", "Lpf0/j;", "a", "P", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void P();

        void a();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetStatusView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(LightingEffectPresetStatusView this$0, View view) {
        j.h(this$0, "this$0");
        this$0.m();
    }

    private final void f() {
        this.mLightingEffectPresetLayout.g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(LightStateBean lightStateBean) {
        qb0.a.q("LightStrip", "LightingEffectPresetStatusView setLightState: " + xc0.b.k(lightStateBean));
        this.mIsAutoLight = false;
        f();
        if (lightStateBean != null) {
            q(lightStateBean);
        } else {
            i();
        }
    }

    private final void h() {
        this.mLightingEffectPresetLayout.k(0);
        ir.a aVarH = this.mLightingEffectPresetLayout.h(0);
        q(aVarH != null ? ir.b.c(aVarH) : null);
    }

    private final void i() {
        if (this.mPickedLightState == null) {
            this.mIsAutoLight = false;
            h();
        }
    }

    private final void k(LightStateBean lightStateBean) {
        if (lightStateBean == null) {
            return;
        }
        String strC = null;
        if (lightStateBean.getLightingEffectData() != null) {
            LightingEffectData lightingEffectData = lightStateBean.getLightingEffectData();
            if (lightingEffectData != null) {
                strC = lightingEffectData.f67957id;
            }
        } else {
            strC = new NormalColorItem(cr.d.y(lightStateBean, null, 1, null), lightStateBean).c();
        }
        this.mLightingEffectPresetLayout.l(strC);
    }

    private final void l() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null && fragmentManager.findFragmentByTag("EditAutoDialog") == null) {
            EditAutoDialog editAutoDialogTc = EditAutoDialog.Tc(this.mAutoLightMode);
            editAutoDialogTc.Vc(this);
            editAutoDialogTc.show(fragmentManager, "EditAutoDialog");
            this.mEditAutoLightDialog = editAutoDialogTc;
        }
    }

    private final void m() {
        if (this.mIsAutoLight) {
            l();
        } else {
            n();
        }
    }

    private final void n() {
        FragmentManager fragmentManager = this.mFragmentManager;
        if (fragmentManager != null && fragmentManager.findFragmentByTag("LightSettingsFragment") == null) {
            LightStripLightSettingsFragment lightStripLightSettingsFragmentA = LightStripLightSettingsFragment.INSTANCE.a(this.mDeviceIdMD5, 1, this.mPickedLightState);
            lightStripLightSettingsFragmentA.Wd(false);
            lightStripLightSettingsFragmentA.ce(new LightingEffectPresetStatusView$showLightSettingsDialog$1$1(this));
            lightStripLightSettingsFragmentA.show(fragmentManager, "LightSettingsFragment");
        }
    }

    private final void o() {
        this.mAutoModeTv.setText(j.c(this.mAutoLightMode, AutoLightBean.MODE_LIGHT_COMPENSATE) ? R.string.light_compensate : R.string.light_track);
    }

    @SuppressLint({"SetTextI18n"})
    private final void p() {
        LightStateBean lightStateBean = this.mPickedLightState;
        if (lightStateBean != null) {
            if (lightStateBean.getLightingEffectData() != null) {
                this.mLightingEffectPointView.h(1);
                this.mBrightnessTv.setText("");
                return;
            }
            this.mLightingEffectPointView.setColorAndUpdateContent(cr.d.x(lightStateBean, this.mDeviceIdMD5));
            if (n00.a.d(getContext())) {
                p pVar = p.f81172a;
                String str = String.format("%d%%%s", Arrays.copyOf(new Object[]{Integer.valueOf(lightStateBean.getBrightness()), com.tplink.libbaseui.base.utils.b.f(lightStateBean.getColorTemp())}, 2));
                j.g(str, "format(format, *args)");
                this.mBrightnessTv.setText(str);
                return;
            }
            p pVar2 = p.f81172a;
            String str2 = String.format("%d%%%s", Arrays.copyOf(new Object[]{Integer.valueOf(lightStateBean.getBrightness()), com.tplink.libbaseui.base.utils.b.e(lightStateBean.getColorTemp())}, 2));
            j.g(str2, "format(format, *args)");
            this.mBrightnessTv.setText(str2);
        }
    }

    private final void q(LightStateBean lightStateBean) {
        this.mPickedLightState = lightStateBean;
        s();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    private final void s() {
        this.mAutoModeTv.setVisibility(this.mIsAutoLight ? 0 : 8);
        this.mStatusInfoLayout.setVisibility(this.mIsAutoLight ^ true ? 0 : 8);
        if (this.mIsAutoLight) {
            o();
        } else {
            p();
        }
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void Fe(ir.a data, int i11) {
        j.h(data, "data");
        this.mIsAutoLight = false;
        this.mLightingEffectPresetLayout.k(i11);
        q(ir.b.c(data));
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void O5() {
        l();
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.LightingEffectPresetLayout.a
    public void P() {
        s();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.P();
        }
    }

    @Override // com.tplink.libbaseui.base.view.colorbulb.EditAutoDialog.a
    public void c9(String str) {
        if (!(str == null || str.length() == 0)) {
            this.mIsAutoLight = true;
            this.mAutoLightMode = str;
        }
        s();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final DesiredStatesBean getDesiredStates() {
        DesiredStatesBean desiredStatesBean = new DesiredStatesBean();
        desiredStatesBean.setOn(true);
        if (this.mIsAutoLight) {
            desiredStatesBean.setAuto(true);
            desiredStatesBean.setAutoMode(this.mAutoLightMode);
        } else {
            LightStateBean lightStateBean = this.mPickedLightState;
            if (lightStateBean != null) {
                if (lightStateBean.getLightingEffectData() != null) {
                    desiredStatesBean.setLightingEffectData(lightStateBean.getLightingEffectData());
                } else {
                    desiredStatesBean.setHue(lightStateBean.getHue());
                    desiredStatesBean.setSaturation(lightStateBean.getSaturation());
                    desiredStatesBean.setBrightness(lightStateBean.getBrightness());
                    desiredStatesBean.setColorTemp(lightStateBean.getColorTemp());
                }
            }
        }
        qb0.a.q("LightStrip", "LightingEffectPresetStatusView getDesiredStates: " + xc0.b.k(desiredStatesBean));
        return desiredStatesBean;
    }

    /* JADX INFO: renamed from: getHeaderTextView, reason: from getter */
    public final TextView getMSetLightingTv() {
        return this.mSetLightingTv;
    }

    public final void j() {
        this.mIsAutoLight = true;
        this.mLightingEffectPresetLayout.j();
        s();
        b bVar = this.mStatusChangedListener;
        if (bVar != null) {
            bVar.a();
        }
    }

    public final void r(List<? extends LightStateBean> list) {
        List<? extends LightStateBean> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        List<ir.a> listF = LightingEffectFactory.f40185a.f(list);
        this.mLightingEffectPresetLayout.setDeviceIdMD5(this.mDeviceIdMD5);
        this.mLightingEffectPresetLayout.o(listF);
        LightStateBean lightStateBean = this.mPickedLightState;
        if (lightStateBean == null && !this.mIsAutoLight) {
            h();
        } else {
            if (this.mIsAutoLight) {
                return;
            }
            k(lightStateBean);
        }
    }

    public final void setAutoLightMode(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        this.mAutoLightMode = str;
    }

    public final void setAutoLightViewVisible(boolean z11) {
        this.mLightingEffectPresetLayout.setAutoLightViewVisible(z11);
    }

    public final void setDesiredStates(DesiredStatesBean desiredStatesBean) {
        if (desiredStatesBean == null) {
            i();
            return;
        }
        boolean zIsAuto = desiredStatesBean.isAuto();
        this.mIsAutoLight = zIsAuto;
        if (zIsAuto) {
            setAutoLightMode(desiredStatesBean.getAutoMode());
            j();
            return;
        }
        LightStateBean lightStateBean = new LightStateBean();
        lightStateBean.setLightingEffectData(desiredStatesBean.getLightingEffectData());
        lightStateBean.setHue(desiredStatesBean.getHue());
        lightStateBean.setSaturation(desiredStatesBean.getSaturation());
        lightStateBean.setColorTemp(desiredStatesBean.getColorTemp());
        lightStateBean.setBrightness(desiredStatesBean.getBrightness());
        f();
        q(lightStateBean);
        k(lightStateBean);
    }

    public final void setDeviceIdMD5(String deviceIdMD5) {
        j.h(deviceIdMD5, "deviceIdMD5");
        this.mDeviceIdMD5 = deviceIdMD5;
    }

    public final void setFragmentManager(FragmentManager fm2) {
        j.h(fm2, "fm");
        this.mFragmentManager = fm2;
    }

    public final void setOnPresetStatusChangedListener(b listener) {
        j.h(listener, "listener");
        this.mStatusChangedListener = listener;
    }

    public final void setSetLightingTextViewVisible(boolean z11) {
        this.mSetLightingTv.setVisibility(z11 ? 0 : 8);
    }

    public final void setViewEnabled(boolean z11) {
        this.mMaskView.setVisibility(z11 ^ true ? 0 : 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightingEffectPresetStatusView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f40670w = new LinkedHashMap();
        this.mDeviceIdMD5 = "";
        this.mAutoLightMode = AutoLightBean.MODE_LIGHT_TRACK;
        LayoutInflater.from(context).inflate(R.layout.view_lighting_effect_preset_status, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.lighting_effect_preset);
        j.g(viewFindViewById, "findViewById(R.id.lighting_effect_preset)");
        LightingEffectPresetLayout lightingEffectPresetLayout = (LightingEffectPresetLayout) viewFindViewById;
        this.mLightingEffectPresetLayout = lightingEffectPresetLayout;
        View viewFindViewById2 = findViewById(R.id.rl_status);
        j.g(viewFindViewById2, "findViewById(R.id.rl_status)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById2;
        this.mStatusLayout = relativeLayout;
        View viewFindViewById3 = findViewById(R.id.ll_status_info);
        j.g(viewFindViewById3, "findViewById(R.id.ll_status_info)");
        this.mStatusInfoLayout = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.view_mask);
        j.g(viewFindViewById4, "findViewById(R.id.view_mask)");
        this.mMaskView = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.lighting_effect_point_view);
        j.g(viewFindViewById5, "findViewById(R.id.lighting_effect_point_view)");
        LightingEffectPointView lightingEffectPointView = (LightingEffectPointView) viewFindViewById5;
        this.mLightingEffectPointView = lightingEffectPointView;
        View viewFindViewById6 = findViewById(R.id.tv_brightness);
        j.g(viewFindViewById6, "findViewById(R.id.tv_brightness)");
        this.mBrightnessTv = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tv_auto_mode);
        j.g(viewFindViewById7, "findViewById(R.id.tv_auto_mode)");
        this.mAutoModeTv = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.tv_set_lighting);
        j.g(viewFindViewById8, "findViewById(R.id.tv_set_lighting)");
        this.mSetLightingTv = (TextView) viewFindViewById8;
        lightingEffectPresetLayout.setShowItemCenterEditIcon(false);
        lightingEffectPresetLayout.setPresetCallback(this);
        lightingEffectPointView.setOutlineColor(536870912);
        relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.widget.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightingEffectPresetStatusView.c(this.f40678a, view);
            }
        });
        viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.widget.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LightingEffectPresetStatusView.d(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(View view) {
    }

    public /* synthetic */ LightingEffectPresetStatusView(Context context, AttributeSet attributeSet, int i11, int i12, kotlin.jvm.internal.f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
