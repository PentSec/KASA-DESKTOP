package com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.tplink.hellotp.features.devicesettings.smartplug.multioutlet.swap.powerstrip.a;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import qk.d;
import u7.p;
import x7.i;

/* JADX INFO: compiled from: MultiOutletPlugOverviewComponentView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dB\u001b\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001c\u0010 B#\b\u0016\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b\u001c\u0010#J\u0010\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/tplink/hellotp/features/onboarding/settingsetup/multioutletplug/view/MultiOutletPlugOverviewComponentView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/view/View$OnClickListener;", "Lcom/tplinkra/iot/devices/DeviceContext;", "parentDeviceContext", "Lpf0/j;", "y", "Landroid/view/View;", "v", "onClick", "Landroid/util/SparseIntArray;", "a", "Landroid/util/SparseIntArray;", "controlRowViewDelegateMap", "Lqk/d;", "b", "Lqk/d;", "getSettingOverviewListener", "()Lqk/d;", "setSettingOverviewListener", "(Lqk/d;)V", "settingOverviewListener", "Lcom/tplink/hellotp/features/devicesettings/smartplug/multioutlet/swap/powerstrip/a;", "c", "Lcom/tplink/hellotp/features/devicesettings/smartplug/multioutlet/swap/powerstrip/a;", "smartPowerStripUIResolver", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MultiOutletPlugOverviewComponentView extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final SparseIntArray controlRowViewDelegateMap;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private d settingOverviewListener;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private a smartPowerStripUIResolver;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Map<Integer, View> f19450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiOutletPlugOverviewComponentView(Context context) {
        super(context);
        j.h(context, "context");
        this.f19450d = new LinkedHashMap();
        this.controlRowViewDelegateMap = new SparseIntArray();
    }

    public final d getSettingOverviewListener() {
        return this.settingOverviewListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view != null) {
            int i11 = this.controlRowViewDelegateMap.get(view.getId());
            d dVar = this.settingOverviewListener;
            if (dVar != null) {
                dVar.a(i11);
            }
        }
    }

    public final void setSettingOverviewListener(d dVar) {
        this.settingOverviewListener = dVar;
    }

    public View w(int i11) {
        Map<Integer, View> map = this.f19450d;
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

    public final void y(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return;
        }
        if (this.smartPowerStripUIResolver == null) {
            this.smartPowerStripUIResolver = (a) i.u().h().get(a.class);
        }
        a aVar = this.smartPowerStripUIResolver;
        if (aVar != null) {
            ImageView imageView = (ImageView) w(u7.i.image_middle_power_strip);
            Context context = getContext();
            j.g(context, "context");
            imageView.setImageDrawable(aVar.a(context, deviceContext));
        }
        ImageView imageView2 = (ImageView) w(u7.i.image_top_power_strip);
        a.Companion companion = a.INSTANCE;
        Context context2 = getContext();
        j.g(context2, "context");
        imageView2.setImageDrawable(companion.b(context2, deviceContext));
        ImageView imageView3 = (ImageView) w(u7.i.image_bottom_power_strip);
        Context context3 = getContext();
        j.g(context3, "context");
        imageView3.setImageDrawable(companion.a(context3, deviceContext));
        ((LinearLayout) w(u7.i.plug_row_container)).removeAllViews();
        this.controlRowViewDelegateMap.clear();
        List<DeviceContext> listX = i.u().c().x(deviceContext);
        j.g(listX, "app.appManager.getChildD…ices(parentDeviceContext)");
        int i11 = 1;
        for (DeviceContext deviceContext2 : listX) {
            View viewInflate = View.inflate(getContext(), u7.j.layout_setting_control_row_view_template, null);
            viewInflate.setId(ViewCompat.generateViewId());
            new gh.a(viewInflate).a(new b.C0502b().o(qk.a.b(deviceContext2) ? deviceContext2.getDeviceAlias() : getResources().getString(p.plug_hs107_add_plug_n, Integer.valueOf(i11))).t(getResources().getString(p.device_settings_plug_n, Integer.valueOf(i11))).p(this).n());
            View viewInflate2 = View.inflate(getContext(), u7.j.view_list_divider_with_margin_20, null);
            this.controlRowViewDelegateMap.put(viewInflate.getId(), i11 - 1);
            int i12 = u7.i.plug_row_container;
            ((LinearLayout) w(i12)).addView(viewInflate);
            ((LinearLayout) w(i12)).addView(viewInflate2);
            i11++;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiOutletPlugOverviewComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.h(context, "context");
        this.f19450d = new LinkedHashMap();
        this.controlRowViewDelegateMap = new SparseIntArray();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiOutletPlugOverviewComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f19450d = new LinkedHashMap();
        this.controlRowViewDelegateMap = new SparseIntArray();
    }
}
