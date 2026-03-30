package com.tplink.hellotp.features.device.schedule.builder.light;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment;
import com.tplink.hellotp.features.device.schedule.builder.light.faderate.FadeRateFragment;
import com.tplink.hellotp.features.device.schedule.builder.ui.a;
import com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.Schedule;
import gh.b;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import oe.a;
import oe.b;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: AbstractLightScheduleBuilderFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u0000 \u0004*\b\b\u0000\u0010\u0002*\u00020\u0001*\u000e\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u0007:\u00011B\u0007¢\u0006\u0004\b/\u00100J\u000f\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u0010\u001a\u00020\u000eH\u0014J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u0017H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u001aH\u0016J\u0016\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001cH\u0016R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010'R$\u0010.\u001a\u0004\u0018\u00010\n8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/light/AbstractLightScheduleBuilderFragment;", "Loe/b;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Loe/a;", "P", "Lcom/tplink/hellotp/features/device/schedule/builder/base/AbstractScheduleBuilderFragment;", "Lcom/tplink/hellotp/features/device/schedule/builder/light/faderate/FadeRateFragment$b;", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView$b;", "Gd", "()Loe/a;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "Lpf0/j;", "onViewCreated", "jf", "", "fadeRateInSecond", "", "displayString", "s9", "D5", "Lcom/tplinkra/iot/devices/common/Schedule;", "Dd", "me", "Lcom/tplinkra/iot/devices/common/Action;", "le", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "k0", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView;", "B", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/scheduleaction/ScheduleLightActionView;", "lightActionView", "Landroid/widget/TextView;", "H", "Landroid/widget/TextView;", "fadeRateTextView", "I", "L", "Landroid/view/View;", "ff", "()Landroid/view/View;", "setFadeRateLayout", "(Landroid/view/View;)V", "fadeRateLayout", "<init>", "()V", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class AbstractLightScheduleBuilderFragment<V extends b, P extends oe.a<V>> extends AbstractScheduleBuilderFragment<V, P> implements FadeRateFragment.b, ScheduleLightActionView.b {
    private static final String Q;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private ScheduleLightActionView lightActionView;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private TextView fadeRateTextView;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private int fadeRateInSecond;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private View fadeRateLayout;
    public Map<Integer, View> M = new LinkedHashMap();

    static {
        String simpleName = AbstractLightScheduleBuilderFragment.class.getSimpleName();
        j.g(simpleName, "AbstractLightScheduleBui…nt::class.java.simpleName");
        Q = simpleName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nf(AbstractLightScheduleBuilderFragment this$0, View view) {
        j.h(this$0, "this$0");
        FadeRateFragment.Companion aVar = FadeRateFragment.INSTANCE;
        FadeRateFragment fadeRateFragmentB = aVar.b(this$0.fadeRateInSecond, this$0);
        on.a aVarCe = this$0.getFragmentDisplayer();
        if (aVarCe != null) {
            aVarCe.L2(fadeRateFragmentB, aVar.a());
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.ui.scheduleaction.ScheduleLightActionView.b
    public void D5() {
        if (xe()) {
            return;
        }
        Ye(p.location_required_text_circadian);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public Schedule Dd() {
        Schedule scheduleDd = super.Dd();
        ScheduleLightActionView scheduleLightActionView = this.lightActionView;
        scheduleDd.setLightState(scheduleLightActionView != null ? scheduleLightActionView.getSelectedLightState() : null);
        int millis = (int) TimeUnit.SECONDS.toMillis(this.fadeRateInSecond);
        LightState lightState = scheduleDd.getLightState();
        if (lightState != null) {
            lightState.setTransitionPeriod(Integer.valueOf(millis));
        }
        return scheduleDd;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment
    /* JADX INFO: renamed from: Gd, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public P td() {
        com.tplink.hellotp.data.lightingeffects.b lightingEffectsRepository = (com.tplink.hellotp.data.lightingeffects.b) i.u().h().get(com.tplink.hellotp.data.lightingeffects.b.class);
        zd0.a aVarS = zd0.a.s(getContext());
        j.g(aVarS, "getAppConfig(context)");
        j.g(lightingEffectsRepository, "lightingEffectsRepository");
        return new LightScheduleBuilderPresenter(aVarS, lightingEffectsRepository);
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public void _$_clearFindViewByIdCache() {
        this.M.clear();
    }

    public View _$_findCachedViewById(int i11) {
        View viewFindViewById;
        Map<Integer, View> map = this.M;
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

    /* JADX INFO: renamed from: ff, reason: from getter */
    protected final View getFadeRateLayout() {
        return this.fadeRateLayout;
    }

    protected void jf() {
        LightState lightState;
        a.Companion companion = com.tplink.hellotp.features.device.schedule.builder.ui.a.INSTANCE;
        if (!companion.k(getDeviceContext(), getVersion())) {
            View view = this.fadeRateLayout;
            if (view == null) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        View view2 = this.fadeRateLayout;
        int iIntValue = 0;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        gh.a aVar = new gh.a(_$_findCachedViewById(u7.i.view_fade_rate));
        Schedule scheduleJe = getSchedule();
        Resources resources = getResources();
        j.g(resources, "resources");
        String strB = companion.b(scheduleJe, resources);
        Schedule scheduleJe2 = getSchedule();
        Integer transitionPeriod = (scheduleJe2 == null || (lightState = scheduleJe2.getLightState()) == null) ? null : lightState.getTransitionPeriod();
        if (transitionPeriod != null && transitionPeriod.intValue() > 0) {
            iIntValue = transitionPeriod.intValue();
        }
        this.fadeRateInSecond = (int) TimeUnit.MILLISECONDS.toSeconds(iIntValue);
        aVar.a(new b.C0502b().o(getString(p.schedule_fade)).v(strB).p(new View.OnClickListener() { // from class: com.tplink.hellotp.features.device.schedule.builder.light.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                AbstractLightScheduleBuilderFragment.nf(this.f15530a, view3);
            }
        }).n());
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, oe.b
    public void k0(IOTResponse<?> iOTResponse) {
        Integer errorCode;
        if (!((iOTResponse == null || (errorCode = iOTResponse.getErrorCode()) == null || errorCode.intValue() != -98700) ? false : true)) {
            super.k0(iOTResponse);
            return;
        }
        L6(false);
        String string = getString(p.customized_effects_error_not_found_msg);
        j.g(string, "getString(R.string.custo…ects_error_not_found_msg)");
        ScheduleLightActionView scheduleLightActionView = this.lightActionView;
        if (scheduleLightActionView != null) {
            Snackbar.make(scheduleLightActionView, string, 0).show();
        }
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public Action le() {
        return Action.CUSTOM;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment
    public String me() {
        String actionForAnalytics;
        ScheduleLightActionView scheduleLightActionView = this.lightActionView;
        return (scheduleLightActionView == null || (actionForAnalytics = scheduleLightActionView.getActionForAnalytics()) == null) ? "" : actionForAnalytics;
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, com.tplink.hellotp.fragment.TPFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.base.AbstractScheduleBuilderFragment, com.tplink.hellotp.ui.mvp.AbstractMvpFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        ScheduleLightActionView scheduleLightActionView;
        j.h(view, "view");
        super.onViewCreated(view, bundle);
        this.lightActionView = (ScheduleLightActionView) _$_findCachedViewById(u7.i.schedule_light_action_view);
        this.fadeRateTextView = (TextViewPlus) _$_findCachedViewById(u7.i.text_control_value);
        this.fadeRateLayout = (LinearLayout) _$_findCachedViewById(u7.i.fade_rate_layout);
        DeviceContext deviceContextWd = getDeviceContext();
        if (deviceContextWd != null && (scheduleLightActionView = this.lightActionView) != null) {
            scheduleLightActionView.d(deviceContextWd, getSchedule(), this);
        }
        jf();
    }

    @Override // com.tplink.hellotp.features.device.schedule.builder.light.faderate.FadeRateFragment.b
    public void s9(int i11, String displayString) {
        j.h(displayString, "displayString");
        TextView textView = this.fadeRateTextView;
        if (textView != null) {
            textView.setText(displayString);
        }
        this.fadeRateInSecond = i11;
    }
}
