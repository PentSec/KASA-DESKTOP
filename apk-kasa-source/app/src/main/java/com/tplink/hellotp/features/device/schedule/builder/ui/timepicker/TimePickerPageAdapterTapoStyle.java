package com.tplink.hellotp.features.device.schedule.builder.ui.timepicker;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.p;

/* JADX INFO: compiled from: TimePickerPageAdapterTapoStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\r\u001a\u00020\n\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerPageAdapterTapoStyle;", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "Landroid/view/ViewGroup;", "collection", "", "position", "", "instantiateItem", "", "getPageTitle", "Landroid/content/Context;", "d", "Landroid/content/Context;", "context", "", "e", "Ljava/util/List;", "pageLayouts", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle;", "f", "Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle;", "timePickerSlidingPanel", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/tplink/hellotp/features/device/schedule/builder/ui/timepicker/TimePickerSlidingPanelTapoStyle;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TimePickerPageAdapterTapoStyle extends ViewLayoutPagerAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<Integer> pageLayouts;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TimePickerSlidingPanelTapoStyle timePickerSlidingPanel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimePickerPageAdapterTapoStyle(Context context, List<Integer> pageLayouts, TimePickerSlidingPanelTapoStyle timePickerSlidingPanel) {
        super(context, pageLayouts);
        j.h(context, "context");
        j.h(pageLayouts, "pageLayouts");
        j.h(timePickerSlidingPanel, "timePickerSlidingPanel");
        this.context = context;
        this.pageLayouts = pageLayouts;
        this.timePickerSlidingPanel = timePickerSlidingPanel;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        return position != 0 ? position != 1 ? this.context.getString(p.sunset) : this.context.getString(p.sunrise) : this.context.getString(p.schedule_regular);
    }

    @Override // com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup collection, int position) {
        j.h(collection, "collection");
        Object objInstantiateItem = super.instantiateItem(collection, position);
        j.f(objInstantiateItem, "null cannot be cast to non-null type android.view.View");
        View view = (View) objInstantiateItem;
        this.timePickerSlidingPanel.setupView(view, position);
        return view;
    }
}
