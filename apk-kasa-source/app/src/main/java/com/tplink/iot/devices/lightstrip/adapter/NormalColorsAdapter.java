package com.tplink.iot.devices.lightstrip.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.databinding.library.baseAdapters.BR;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.adapter.NormalColorsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplinkra.iot.events.EventConstants;
import gr.a;
import hr.NormalColorItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: NormalColorsAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B'\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eR\u0016\u0010\u0017\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006!"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/NormalColorsAdapter;", "Lcom/tplink/iot/devices/lightstrip/adapter/base/LightStripEffectsBaseAdapter;", "Lhr/d;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "w", "holder", "data", "pos", "Lpf0/j;", "f0", "", "selected", "h0", "", "i0", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "j0", "i", "Z", "mItemEnabled", "Landroid/content/Context;", "context", "", "colors", "initSelectIdx", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class NormalColorsAdapter extends LightStripEffectsBaseAdapter<NormalColorItem> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Pair<LightStateBean, Integer>[] f40169o = {new Pair<>(new LightStateBean(5, 80, 0, 100), -442574), new Pair<>(new LightStateBean(348, 50, 0, 100), -32871), new Pair<>(new LightStateBean(39, 100, 0, 100), -23296), new Pair<>(new LightStateBean(53, 65, 0, 100), -531369), new Pair<>(new LightStateBean(90, 68, 0, 100), -5966770), new Pair<>(new LightStateBean(331, 92, 0, 100), -60027), new Pair<>(new LightStateBean(277, 86, 0, 100), -5561089), new Pair<>(new LightStateBean(238, 68, 0, 100), -11511553), new Pair<>(new LightStateBean(BR.ssid, 50, 0, 100), -8461826), new Pair<>(new LightStateBean(BR.maintenanceImgId, 67, 0, 100), -11206788)};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Pair<LightStateBean, Integer>[] f40170p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Pair<LightStateBean, Integer> f40171q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Pair<LightStateBean, Integer>[] f40172r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Pair<LightStateBean, Integer>[] f40173s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Pair<LightStateBean, Integer>[] f40174v;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mItemEnabled;

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.adapter.NormalColorsAdapter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NormalColorsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0016\u0010\u0017R)\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR)\u0010\n\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR#\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR)\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0007\u001a\u0004\b\u0011\u0010\tR)\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0007\u001a\u0004\b\u0013\u0010\tR)\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0007\u001a\u0004\b\u0015\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/NormalColorsAdapter$a;", "", "", "Lkotlin/Pair;", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "", "presetColorArray", "[Lkotlin/Pair;", "a", "()[Lkotlin/Pair;", "presetColorTempArray", "b", "presetWhiteColor", "Lkotlin/Pair;", "f", "()Lkotlin/Pair;", "presetKL400ExtraColorArray", "c", "presetKL420ExtraColorArray", "d", "presetKL430ExtraColorArray", "e", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final Pair<LightStateBean, Integer>[] a() {
            return NormalColorsAdapter.f40169o;
        }

        public final Pair<LightStateBean, Integer>[] b() {
            return NormalColorsAdapter.f40170p;
        }

        public final Pair<LightStateBean, Integer>[] c() {
            return NormalColorsAdapter.f40172r;
        }

        public final Pair<LightStateBean, Integer>[] d() {
            return NormalColorsAdapter.f40173s;
        }

        public final Pair<LightStateBean, Integer>[] e() {
            return NormalColorsAdapter.f40174v;
        }

        public final Pair<LightStateBean, Integer> f() {
            return NormalColorsAdapter.f40171q;
        }

        private Companion() {
        }
    }

    static {
        Pair<LightStateBean, Integer>[] pairArr = {new Pair<>(new LightStateBean(0, 0, 2500, 100), -75613), new Pair<>(new LightStateBean(0, 0, 3000, 100), -7753), new Pair<>(new LightStateBean(0, 0, 4000, 100), -68900), new Pair<>(new LightStateBean(0, 0, 5000, 100), -66315), new Pair<>(new LightStateBean(0, 0, 5500, 100), -131332)};
        f40170p = pairArr;
        f40171q = new Pair<>(new LightStateBean(0, 0, 0, 100), -1);
        f40172r = new Pair[]{new Pair<>(new LightStateBean(0, 100, 6500, 100), -1), new Pair<>(new LightStateBean(0, 0, 0, 100), -1)};
        f40173s = new Pair[]{new Pair<>(new LightStateBean(0, 0, 9000, 100), -1)};
        f40174v = pairArr;
    }

    public /* synthetic */ NormalColorsAdapter(Context context, List list, int i11, int i12, f fVar) {
        this(context, list, (i12 & 4) != 0 ? -1 : i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(NormalColorsAdapter this$0, NormalColorItem data, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        a<NormalColorItem> aVarE = this$0.E();
        if (aVarE != null) {
            aVarE.b(data, i11);
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final NormalColorItem data, final int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        SelectableColorPointView selectableColorPointViewH = H(holder);
        if (selectableColorPointViewH != null) {
            selectableColorPointViewH.setEnabled(this.mItemEnabled);
            selectableColorPointViewH.setColor(data.getColor());
            if (data.getIsSelected() != selectableColorPointViewH.isSelected()) {
                selectableColorPointViewH.setSelected(data.getIsSelected(), P());
            }
            selectableColorPointViewH.setSelected(data.getIsSelected(), true);
            selectableColorPointViewH.setOnClickListener(new View.OnClickListener() { // from class: br.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NormalColorsAdapter.g0(this.f1491a, data, i11, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public void A(NormalColorItem data, boolean z11) {
        j.h(data, "data");
        data.b(z11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public String K(NormalColorItem data) {
        j.h(data, "data");
        return null;
    }

    public final void j0(boolean z11) {
        if (this.mItemEnabled != z11) {
            D();
            this.mItemEnabled = z11;
            notifyDataSetChanged();
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w */
    public GeneralAdapter.GeneralVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        GeneralAdapter.GeneralVH generalVHOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        SelectableColorPointView selectableColorPointViewH = H(generalVHOnCreateViewHolder);
        if (selectableColorPointViewH != null) {
            selectableColorPointViewH.setVisibility(0);
        }
        TextView textViewO = O(generalVHOnCreateViewHolder);
        if (textViewO != null) {
            textViewO.setVisibility(8);
        }
        return generalVHOnCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalColorsAdapter(Context context, List<NormalColorItem> colors, int i11) {
        super(context, CollectionsKt___CollectionsKt.q0(colors), i11);
        j.h(context, "context");
        j.h(colors, "colors");
        this.mItemEnabled = true;
    }
}
