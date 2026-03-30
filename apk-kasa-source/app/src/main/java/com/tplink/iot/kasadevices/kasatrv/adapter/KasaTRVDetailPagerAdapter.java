package com.tplink.iot.kasadevices.kasatrv.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter;
import com.tplink.kasa_android.R;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaTRVDetailPagerAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\r\u001a\u00020\n\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/kasadevices/kasatrv/adapter/KasaTRVDetailPagerAdapter;", "Lcom/tplink/hellotp/ui/adapter/ViewLayoutPagerAdapter;", "Landroid/view/ViewGroup;", "collection", "", "position", "", "instantiateItem", "", "getPageTitle", "Landroid/content/Context;", "d", "Landroid/content/Context;", "context", "Lcom/tplink/iot/kasadevices/kasatrv/view/a;", "e", "Lcom/tplink/iot/kasadevices/kasatrv/view/a;", "picker", "", "pageLayouts", "<init>", "(Landroid/content/Context;Ljava/util/List;Lcom/tplink/iot/kasadevices/kasatrv/view/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class KasaTRVDetailPagerAdapter extends ViewLayoutPagerAdapter {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.iot.kasadevices.kasatrv.view.a picker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KasaTRVDetailPagerAdapter(Context context, List<Integer> pageLayouts, com.tplink.iot.kasadevices.kasatrv.view.a aVar) {
        super(context, pageLayouts);
        kotlin.jvm.internal.j.h(context, "context");
        kotlin.jvm.internal.j.h(pageLayouts, "pageLayouts");
        this.context = context;
        this.picker = aVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public CharSequence getPageTitle(int position) {
        if (position == 0) {
            String string = this.context.getString(R.string.trv_power);
            kotlin.jvm.internal.j.g(string, "{\n            context.ge…ring.trv_power)\n        }");
            return string;
        }
        String string2 = this.context.getString(R.string.temperature);
        kotlin.jvm.internal.j.g(string2, "{\n            context.ge…ng.temperature)\n        }");
        return string2;
    }

    @Override // com.tplink.hellotp.ui.adapter.ViewLayoutPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup collection, int position) {
        kotlin.jvm.internal.j.h(collection, "collection");
        Object objInstantiateItem = super.instantiateItem(collection, position);
        kotlin.jvm.internal.j.f(objInstantiateItem, "null cannot be cast to non-null type android.view.View");
        View view = (View) objInstantiateItem;
        com.tplink.iot.kasadevices.kasatrv.view.a aVar = this.picker;
        if (aVar != null) {
            aVar.m(view);
        }
        return view;
    }
}
