package com.tplink.hellotp.features.device.detail.light.pager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.j;
import u7.p;
import wc.b;

/* JADX INFO: compiled from: LightControlPagerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 %2\u00020\u0001:\u0001\u0004B-\u0012\u0006\u0010\u0010\u001a\u00020\r\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b#\u0010$J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0012\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001a¨\u0006&"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/pager/LightControlPagerAdapter;", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "", "", "a", "Landroid/view/ViewGroup;", "collection", "", "position", "", "instantiateItem", "", "getPageTitle", "Landroid/content/Context;", "d", "Landroid/content/Context;", "context", "Lwc/b;", "e", "Lwc/b;", "overallPicker", "Lcom/tplinkra/iot/devices/DeviceContext;", "f", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "g", "Ljava/util/List;", "pageTitleMap", "h", "pageWithoutWhiteTitleMap", "i", "dimmerPageTitleMap", "j", "plugWithDimmerPageTitleMap", "pageLayouts", "<init>", "(Landroid/content/Context;Ljava/util/List;Lwc/b;Lcom/tplinkra/iot/devices/DeviceContext;)V", "k", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightControlPagerAdapter extends ViewLayoutPagerAdapter {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f13939l = LightControlPagerAdapter.class.getSimpleName();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final b overallPicker;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final List<String> pageTitleMap;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final List<String> pageWithoutWhiteTitleMap;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final List<String> dimmerPageTitleMap;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final List<String> plugWithDimmerPageTitleMap;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightControlPagerAdapter(Context context, List<Integer> pageLayouts, b overallPicker, DeviceContext deviceContext) {
        super(context, pageLayouts);
        j.h(context, "context");
        j.h(pageLayouts, "pageLayouts");
        j.h(overallPicker, "overallPicker");
        j.h(deviceContext, "deviceContext");
        this.context = context;
        this.overallPicker = overallPicker;
        this.deviceContext = deviceContext;
        int i11 = p.group_details_tab_power;
        String string = context.getString(i11);
        j.g(string, "context.getString(R.stri….group_details_tab_power)");
        int i12 = p.group_details_tab_brightness;
        String string2 = context.getString(i12);
        j.g(string2, "context.getString(R.stri…p_details_tab_brightness)");
        String string3 = context.getString(p.group_details_tab_white);
        j.g(string3, "context.getString(R.stri….group_details_tab_white)");
        int i13 = p.group_details_tab_color;
        String string4 = context.getString(i13);
        j.g(string4, "context.getString(R.stri….group_details_tab_color)");
        this.pageTitleMap = r.l(string, string2, string3, string4);
        String string5 = context.getString(i11);
        j.g(string5, "context.getString(R.stri….group_details_tab_power)");
        String string6 = context.getString(i12);
        j.g(string6, "context.getString(R.stri…p_details_tab_brightness)");
        String string7 = context.getString(i13);
        j.g(string7, "context.getString(R.stri….group_details_tab_color)");
        this.pageWithoutWhiteTitleMap = r.l(string5, string6, string7);
        String string8 = context.getString(i11);
        j.g(string8, "context.getString(R.stri….group_details_tab_power)");
        String string9 = context.getString(i12);
        j.g(string9, "context.getString(R.stri…p_details_tab_brightness)");
        int i14 = p.smart_mode;
        String string10 = context.getString(i14);
        j.g(string10, "context.getString(R.string.smart_mode)");
        this.dimmerPageTitleMap = r.l(string8, string9, string10);
        String string11 = context.getString(i11);
        j.g(string11, "context.getString(R.stri….group_details_tab_power)");
        String string12 = context.getString(i14);
        j.g(string12, "context.getString(R.string.smart_mode)");
        this.plugWithDimmerPageTitleMap = r.l(string11, string12);
    }

    private final List<String> a() {
        return j.c(DeviceRegistry.SmartPlug.KS220M, this.deviceContext.getModel()) ? this.dimmerPageTitleMap : j.c(DeviceRegistry.SmartPlug.ES20M, this.deviceContext.getModel()) ? this.dimmerPageTitleMap : j.c(DeviceRegistry.SmartPlug.KS200M, this.deviceContext.getModel()) ? this.plugWithDimmerPageTitleMap : (j.c(DeviceRegistry.Light.KL400L5, this.deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL400L10, this.deviceContext.getModel()) || j.c(DeviceRegistry.Light.KL420L5, this.deviceContext.getModel())) ? td0.b.M(this.deviceContext) ? this.pageTitleMap : this.pageWithoutWhiteTitleMap : this.pageTitleMap;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        try {
            return a().get(position);
        } catch (IndexOutOfBoundsException e11) {
            com.tplink.hellotp.util.r.b(f13939l, com.tplink.hellotp.util.r.d(e11));
            return super.getPageTitle(position);
        }
    }

    @Override // com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup collection, int position) {
        j.h(collection, "collection");
        Object objInstantiateItem = super.instantiateItem(collection, position);
        j.f(objInstantiateItem, "null cannot be cast to non-null type android.view.View");
        View view = (View) objInstantiateItem;
        this.overallPicker.q(view);
        return view;
    }
}
