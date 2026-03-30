package uc;

import android.content.Context;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import ti.b;
import ti.c;
import u7.j;
import u7.p;
import xk.b;

/* JADX INFO: compiled from: LightPresetFeatureTutorial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00132\u00020\u0001:\u0001\tB\u0011\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\fR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0014"}, d2 = {"Luc/a;", "Lih/a;", "Landroid/content/Context;", "context", "", "Lti/b;", "h", "", "i", "a", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "c", "Ljava/util/List;", "guidePages", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a extends ih.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<b> guidePages;

    public a(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
    }

    private final List<b> h(Context context) {
        ArrayList arrayList = new ArrayList();
        boolean zI = i();
        c cVarE = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_template)).i(new b.C0802b().f0(context != null ? context.getString(p.smart_bulb_ftt_introducing_shortcuts_title) : null).c0(context != null ? context.getString(p.smart_bulb_ftt_introducing_shortcuts_message) : null).W("svg/featuretutorial/smartbulb/sb_ftt_into_presets.svg").E()).e();
        kotlin.jvm.internal.j.g(cVarE, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE);
        c cVarE2 = new c.b().g(Integer.valueOf(zI ? j.fragment_common_page_multi_layer_template : j.fragment_common_page_multi_layer_full_bleed_button_template)).i(new b.C0802b().f0(context != null ? context.getString(p.smart_bulb_ftt_edit_shortcuts_title) : null).c0(context != null ? context.getString(p.smart_bulb_ftt_edit_shortcuts_message) : null).W("svg/featuretutorial/smartbulb/sb_ftt_edit_presets.svg").F("lottie/featuretutorial/feature/smartbulb/edit_presets_top_layer.json").V((zI || context == null) ? null : context.getString(p.button_get_started)).E()).e();
        kotlin.jvm.internal.j.g(cVarE2, "Builder()\n              …\n                .build()");
        arrayList.add(cVarE2);
        if (zI) {
            c cVarE3 = new c.b().g(Integer.valueOf(j.fragment_common_page_with_svg_full_bleed_button_template)).i(new b.C0802b().f0(context != null ? context.getString(p.smart_bulb_ftt_auto_white_title) : null).c0(context != null ? context.getString(p.smart_bulb_ftt_auto_white_message) : null).W("svg/featuretutorial/smartbulb/sb_ftt_auto_white.svg").V(context != null ? context.getString(p.button_get_started) : null).E()).e();
            kotlin.jvm.internal.j.g(cVarE3, "Builder()\n              …                 .build()");
            arrayList.add(cVarE3);
        }
        return arrayList;
    }

    private final boolean i() {
        return td0.b.s(this.deviceContext);
    }

    @Override // qi.a, qi.c
    public List<ti.b> a(Context context) {
        ArrayList arrayList = new ArrayList();
        this.guidePages = arrayList;
        arrayList.addAll(super.a(context));
        List<ti.b> list = this.guidePages;
        if (list == null) {
            kotlin.jvm.internal.j.y("guidePages");
            list = null;
        }
        list.addAll(h(context));
        List<ti.b> list2 = this.guidePages;
        if (list2 != null) {
            return list2;
        }
        kotlin.jvm.internal.j.y("guidePages");
        return null;
    }

    @Override // qi.c
    public List<ti.b> b() {
        List<ti.b> list = this.guidePages;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.j.y("guidePages");
        return null;
    }
}
