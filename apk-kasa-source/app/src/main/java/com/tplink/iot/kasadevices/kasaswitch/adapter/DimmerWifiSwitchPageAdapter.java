package com.tplink.iot.kasadevices.kasaswitch.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter;
import com.tplink.hellotp.util.r;
import com.tplink.iot.kasadevices.kasaswitch.view.x1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DimmerWifiSwitchPageAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB3\u0012\u0006\u0010\r\u001a\u00020\n\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0012\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001c"}, d2 = {"Lcom/tplink/iot/kasadevices/kasaswitch/adapter/DimmerWifiSwitchPageAdapter;", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "Landroid/view/ViewGroup;", "collection", "", "position", "", "instantiateItem", "", "getPageTitle", "Landroid/content/Context;", "d", "Landroid/content/Context;", "context", "", "", "e", "Ljava/util/List;", "pageTabs", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "f", "Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;", "viewController", "pageLayouts", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/util/List;Lcom/tplink/iot/kasadevices/kasaswitch/view/x1;)V", "g", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class DimmerWifiSwitchPageAdapter extends ViewLayoutPagerAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final List<String> pageTabs;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final x1 viewController;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DimmerWifiSwitchPageAdapter(Context context, List<Integer> pageLayouts, List<String> pageTabs, x1 viewController) {
        super(context, pageLayouts);
        j.h(context, "context");
        j.h(pageLayouts, "pageLayouts");
        j.h(pageTabs, "pageTabs");
        j.h(viewController, "viewController");
        this.context = context;
        this.pageTabs = pageTabs;
        this.viewController = viewController;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        try {
            return this.pageTabs.get(position);
        } catch (IndexOutOfBoundsException e11) {
            r.b("DimmerWifiSwitchPageAdapter", r.d(e11));
            return super.getPageTitle(position);
        }
    }

    @Override // com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup collection, int position) {
        j.h(collection, "collection");
        Object objInstantiateItem = super.instantiateItem(collection, position);
        j.f(objInstantiateItem, "null cannot be cast to non-null type android.view.View");
        View view = (View) objInstantiateItem;
        this.viewController.r(view);
        return view;
    }
}
