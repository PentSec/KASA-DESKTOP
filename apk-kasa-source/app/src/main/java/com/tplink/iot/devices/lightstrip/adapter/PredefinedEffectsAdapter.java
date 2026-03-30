package com.tplink.iot.devices.lightstrip.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.StringRes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter;
import com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.core.AppContext;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplinkra.iot.events.EventConstants;
import gr.a;
import hr.PredefinedEffectsItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PredefinedEffectsAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001fB'\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0005H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\n\u001a\u00020\u0002H\u0014J\u000e\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u000eR\u0016\u0010\u0016\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\r¨\u0006 "}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/PredefinedEffectsAdapter;", "Lcom/tplink/iot/devices/lightstrip/adapter/base/LightStripEffectsBaseAdapter;", "Lhr/e;", "Landroid/view/ViewGroup;", "parent", "", "viewType", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "w", "holder", "data", "pos", "Lpf0/j;", "Z", "", "selected", "b0", "", "c0", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "e0", "i", "mItemEnabled", "Landroid/content/Context;", "context", "", "items", "initSelectIdx", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "k", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class PredefinedEffectsAdapter extends LightStripEffectsBaseAdapter<PredefinedEffectsItem> {

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean mItemEnabled;

    /* JADX INFO: renamed from: com.tplink.iot.devices.lightstrip.adapter.PredefinedEffectsAdapter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PredefinedEffectsAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0002J\u0014\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0007¨\u0006\r"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/PredefinedEffectsAdapter$a;", "", "", "resId", "", "c", AppMeasurementSdk.ConditionalUserProperty.NAME, "Lhr/e;", "b", "colorTemp", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        private final String c(@StringRes int resId) {
            String string = AppContext.f64084c.getString(resId);
            j.g(string, "instance.getString(resId)");
            return string;
        }

        public final PredefinedEffectsItem a(int colorTemp) {
            PredefinedEffectsItem predefinedEffectsItem = new PredefinedEffectsItem(c(R.string.color_temperature_daylight), R.mipmap.ls_effect_daylight, null);
            predefinedEffectsItem.j(true);
            predefinedEffectsItem.k(new LightStateBean(0, 0, colorTemp, 100));
            return predefinedEffectsItem;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PredefinedEffectsItem b(String name) {
            if (name != null) {
                switch (name.hashCode()) {
                    case -2110384051:
                        if (name.equals("Icicle")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_icicle), R.mipmap.ls_effect_icicle, null, 4, null);
                        }
                        break;
                    case -1811812819:
                        if (name.equals("Spring")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_spring), R.mipmap.ls_effect_spring, null, 4, null);
                        }
                        break;
                    case -1807305034:
                        if (name.equals("Sunset")) {
                            return new PredefinedEffectsItem(c(R.string.sunset), R.mipmap.ls_effect_sunset, null, 4, null);
                        }
                        break;
                    case -1656737386:
                        if (name.equals("Rainbow")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_rainbow), R.mipmap.ls_effect_rainbow, null, 4, null);
                        }
                        break;
                    case -1604554070:
                        if (name.equals("Lightning")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_lightning), R.mipmap.ls_effect_lightning, null, 4, null);
                        }
                        break;
                    case -1296597539:
                        if (name.equals("Valentines")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_valentines), R.mipmap.ls_effect_valentines, null, 4, null);
                        }
                        break;
                    case -191907083:
                        if (name.equals("Sunrise")) {
                            return new PredefinedEffectsItem(c(R.string.sunrise), R.mipmap.ls_effect_sunrise, null, 4, null);
                        }
                        break;
                    case 52580783:
                        if (name.equals("Grandma's Christmas Lights")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_grandma_christmas_lights), R.mipmap.ls_effect_grandma_christmas_lights, null, 4, null);
                        }
                        break;
                    case 76007646:
                        if (name.equals("Ocean")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_ocean), R.mipmap.ls_effect_ocean, null, 4, null);
                        }
                        break;
                    case 82388519:
                        if (name.equals("Hanukkah")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_hanukkah), R.mipmap.ls_effect_hanukkah, null, 4, null);
                        }
                        break;
                    case 180810915:
                        if (name.equals("Raindrop")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_raindrop), R.mipmap.ls_effect_raindrop, null, 4, null);
                        }
                        break;
                    case 892721624:
                        if (name.equals("Flicker")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_flicker), R.mipmap.ls_effect_flicker, null, 4, null);
                        }
                        break;
                    case 976509360:
                        if (name.equals("Candy Cane")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_candy_cane), R.mipmap.ls_effect_candy_cane, null, 4, null);
                        }
                        break;
                    case 1235317602:
                        if (name.equals("Christmas")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_christmas), R.mipmap.ls_effect_christmas, null, 4, null);
                        }
                        break;
                    case 1557237721:
                        if (name.equals("Bubbling Cauldron")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_bubbling_cauldron), R.mipmap.ls_effect_bubbling_cauldron, null, 4, null);
                        }
                        break;
                    case 1972453248:
                        if (name.equals("Aurora")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_aurora), R.mipmap.ls_effect_aurora, null, 4, null);
                        }
                        break;
                    case 2138818352:
                        if (name.equals("Haunted Mansion")) {
                            return new PredefinedEffectsItem(c(R.string.light_strip_effect_haunted_mansion), R.mipmap.ls_effect_haunted_mansion, null, 4, null);
                        }
                        break;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    public /* synthetic */ PredefinedEffectsAdapter(Context context, List list, int i11, int i12, f fVar) {
        this(context, list, (i12 & 4) != 0 ? -1 : i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a0(PredefinedEffectsAdapter this$0, PredefinedEffectsItem data, int i11, View view) {
        j.h(this$0, "this$0");
        j.h(data, "$data");
        a<PredefinedEffectsItem> aVarE = this$0.E();
        if (aVarE != null) {
            aVarE.b(data, i11);
        }
    }

    public static final PredefinedEffectsItem d0(String str) {
        return INSTANCE.b(str);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final PredefinedEffectsItem data, final int i11) {
        j.h(holder, "holder");
        j.h(data, "data");
        CircleEffectImageView circleEffectImageViewJ = J(holder);
        if (circleEffectImageViewJ != null) {
            circleEffectImageViewJ.setEnabled(this.mItemEnabled);
            circleEffectImageViewJ.setImageResource(data.getImgId());
            if (data.getIsSelected() != circleEffectImageViewJ.isSelected()) {
                circleEffectImageViewJ.setSelected(data.getIsSelected(), P());
            }
            circleEffectImageViewJ.setOnClickListener(new View.OnClickListener() { // from class: br.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PredefinedEffectsAdapter.a0(this.f1494a, data, i11, view);
                }
            });
        }
        TextView textViewO = O(holder);
        if (textViewO == null) {
            return;
        }
        textViewO.setText(data.getTitle());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void A(PredefinedEffectsItem data, boolean z11) {
        j.h(data, "data");
        data.b(z11);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tplink.iot.devices.lightstrip.adapter.base.LightStripEffectsBaseAdapter
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public String K(PredefinedEffectsItem data) {
        j.h(data, "data");
        return data.getIsDaylight() ? "PredefinedEffect_Daylight" : data.f();
    }

    public final void e0(boolean z11) {
        if (this.mItemEnabled != z11) {
            D();
            this.mItemEnabled = z11;
            notifyDataSetChanged();
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public GeneralAdapter.GeneralVH onCreateViewHolder(ViewGroup parent, int viewType) {
        j.h(parent, "parent");
        GeneralAdapter.GeneralVH generalVHOnCreateViewHolder = super.onCreateViewHolder(parent, viewType);
        CircleEffectImageView circleEffectImageViewJ = J(generalVHOnCreateViewHolder);
        if (circleEffectImageViewJ != null) {
            circleEffectImageViewJ.setVisibility(0);
        }
        TextView textViewO = O(generalVHOnCreateViewHolder);
        if (textViewO != null) {
            textViewO.setVisibility(0);
        }
        return generalVHOnCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredefinedEffectsAdapter(Context context, List<PredefinedEffectsItem> items, int i11) {
        super(context, CollectionsKt___CollectionsKt.q0(items), i11);
        j.h(context, "context");
        j.h(items, "items");
        this.mItemEnabled = true;
    }
}
