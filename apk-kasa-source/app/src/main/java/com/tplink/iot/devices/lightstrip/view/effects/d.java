package com.tplink.iot.devices.lightstrip.view.effects;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.widget.DashCircleAddView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import java.util.List;
import kotlin.Metadata;
import v00.HSB;

/* JADX INFO: compiled from: LightingEffectDebugActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\f\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0006H\u0017J\u0018\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0006H\u0016J\u0006\u0010\u000f\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0002J\u0016\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0002J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014JH\u0010\u001b\u001a\u00020\u00042\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00162\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00162\u001c\b\u0002\u0010\u001a\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0019R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR*\u0010#\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010'\u001a\u0004\u0018\u00010$*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010+\u001a\u0004\u0018\u00010(*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u001a\u0010/\u001a\u0004\u0018\u00010,*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00064"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/view/effects/d;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "Lv00/a;", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "Lpf0/j;", "M", "", "getItemCount", "viewType", "p", "holder", "data", "pos", ExifInterface.LONGITUDE_EAST, "n", "O", "hsb", "D", "newHSB", "Q", "", "K", "Lkotlin/Function0;", "onCircleAddViewClick", "onCircleAddViewLongClick", "Lkotlin/Function2;", "onColorPointClick", "P", "d", "Lyf0/a;", "mCircleAddViewClickListener", "e", "mCircleAddViewLongClickListener", "f", "Lyf0/p;", "mColorPointClickListener", "Lcom/tplink/libbaseui/base/widget/SelectableColorPointView;", "J", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/libbaseui/base/widget/SelectableColorPointView;", "colorPointView", "Lcom/tplink/iot/devices/lightstrip/widget/DashCircleAddView;", "I", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/iot/devices/lightstrip/widget/DashCircleAddView;", "circleAddView", "Landroid/widget/TextView;", "L", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/widget/TextView;", "tvTitle", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
final class d extends GeneralAdapter<HSB> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> mCircleAddViewClickListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private yf0.a<pf0.j> mCircleAddViewLongClickListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private yf0.p<? super Integer, ? super HSB, pf0.j> mColorPointClickListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context) {
        super(context, null, 2, 0 == true ? 1 : 0);
        kotlin.jvm.internal.j.h(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(d this$0, int i11, HSB data, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        kotlin.jvm.internal.j.h(data, "$data");
        yf0.p<? super Integer, ? super HSB, pf0.j> pVar = this$0.mColorPointClickListener;
        if (pVar != null) {
            pVar.mo6invoke(Integer.valueOf(i11), data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(d this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.mCircleAddViewClickListener;
        if (aVar != null) {
            aVar.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean H(d this$0, View view) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        yf0.a<pf0.j> aVar = this$0.mCircleAddViewLongClickListener;
        if (aVar == null) {
            return true;
        }
        aVar.invoke();
        return true;
    }

    private final DashCircleAddView I(GeneralAdapter.GeneralVH generalVH) {
        return (DashCircleAddView) generalVH.getView(R.id.dash_circle_add);
    }

    private final SelectableColorPointView J(GeneralAdapter.GeneralVH generalVH) {
        return (SelectableColorPointView) generalVH.getView(R.id.selectable_color_point);
    }

    private final TextView L(GeneralAdapter.GeneralVH generalVH) {
        return (TextView) generalVH.getView(R.id.tv_title);
    }

    private final void M(GeneralAdapter.GeneralVH generalVH) {
        SelectableColorPointView selectableColorPointViewJ = J(generalVH);
        if (selectableColorPointViewJ != null) {
            selectableColorPointViewJ.setVisibility(8);
        }
        DashCircleAddView dashCircleAddViewI = I(generalVH);
        if (dashCircleAddViewI == null) {
            return;
        }
        dashCircleAddViewI.setVisibility(8);
    }

    public final void D(HSB hsb) {
        kotlin.jvm.internal.j.h(hsb, "hsb");
        GeneralAdapter.u(this, hsb, 0, 2, null);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    @SuppressLint({"SetTextI18n"})
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public void m(GeneralAdapter.GeneralVH holder, final HSB data, final int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        kotlin.jvm.internal.j.h(data, "data");
        M(holder);
        SelectableColorPointView selectableColorPointViewJ = J(holder);
        if (selectableColorPointViewJ != null) {
            selectableColorPointViewJ.setVisibility(0);
            selectableColorPointViewJ.setColor(data.g());
            selectableColorPointViewJ.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.F(this.f40408a, i11, data, view);
                }
            });
        }
        TextView textViewL = L(holder);
        if (textViewL == null) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(data.getBrightness());
        sb2.append('%');
        textViewL.setText(sb2.toString());
    }

    public final List<HSB> K() {
        return s();
    }

    public final void O() {
        if (!s().isEmpty()) {
            int iK = kotlin.collections.r.k(s());
            kotlin.collections.w.C(s());
            notifyItemRemoved(iK);
        }
    }

    public final void P(yf0.a<pf0.j> aVar, yf0.a<pf0.j> aVar2, yf0.p<? super Integer, ? super HSB, pf0.j> pVar) {
        this.mCircleAddViewClickListener = aVar;
        this.mCircleAddViewLongClickListener = aVar2;
        this.mColorPointClickListener = pVar;
    }

    public final void Q(int i11, HSB newHSB) {
        kotlin.jvm.internal.j.h(newHSB, "newHSB");
        z(i11, newHSB);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return s().size() + 1;
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public void n(GeneralAdapter.GeneralVH holder, int i11) {
        kotlin.jvm.internal.j.h(holder, "holder");
        M(holder);
        DashCircleAddView dashCircleAddViewI = I(holder);
        if (dashCircleAddViewI != null) {
            dashCircleAddViewI.getLayoutParams().height = -2;
            dashCircleAddViewI.setVisibility(0);
            dashCircleAddViewI.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d.G(this.f40404a, view);
                }
            });
            dashCircleAddViewI.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tplink.iot.devices.lightstrip.view.effects.b
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return d.H(this.f40406a, view);
                }
            });
        }
        TextView textViewL = L(holder);
        if (textViewL != null) {
            textViewL.setText(R.string.common_add);
        }
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_light_strip_effects_holder;
    }
}
