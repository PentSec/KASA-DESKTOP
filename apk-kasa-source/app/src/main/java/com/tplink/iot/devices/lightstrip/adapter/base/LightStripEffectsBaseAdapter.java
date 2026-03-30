package com.tplink.iot.devices.lightstrip.adapter.base;

import android.content.Context;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.iot.devicecommon.adapter.GeneralAdapter;
import com.tplink.iot.devices.lightstrip.widget.CircleEffectImageView;
import com.tplink.iot.devices.lightstrip.widget.ColorEffectPlateView;
import com.tplink.iot.devices.lightstrip.widget.ColorPaintingRingView;
import com.tplink.iot.devices.lightstrip.widget.DashCircleAddView;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.SelectableColorPointView;
import gr.a;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightStripEffectsBaseAdapter.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\u0006\u0010N\u001a\u00020M\u0012\f\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0006\u0010P\u001a\u00020\u0003¢\u0006\u0004\bQ\u0010RJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0004J\b\u0010\f\u001a\u00020\u0007H\u0004J\b\u0010\r\u001a\u00020\u0007H\u0004J\u0014\u0010\u0010\u001a\u00020\u00072\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eJ\u000e\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0003J\u0010\u0010\u0001\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0014\u001a\u00020\u0007J\u0006\u0010\u0015\u001a\u00020\u0003J\u000f\u0010\u0016\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0005H$¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0018\u001a\u00028\u0000H$¢\u0006\u0004\b\u001b\u0010\u001cR*\u0010$\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010+\u001a\u00020\u00038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u00102\u001a\u0004\u0018\u00010\u00128\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0016\u00104\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010&R\u001a\u00109\u001a\u0004\u0018\u000106*\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u001a\u0010<\u001a\u0004\u0018\u00010:*\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b&\u0010;R\u001a\u0010@\u001a\u0004\u0018\u00010=*\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u001a\u0010D\u001a\u0004\u0018\u00010A*\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u001a\u0010H\u001a\u0004\u0018\u00010E*\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bF\u0010GR\u001a\u0010L\u001a\u0004\u0018\u00010I*\u0002058DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bJ\u0010K¨\u0006S"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/adapter/base/LightStripEffectsBaseAdapter;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter;", "", "pos", "", "selected", "Lpf0/j;", "B", "viewType", "p", "P", "Q", "D", "", "newData", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "R", "", "id", "C", "M", "L", "()Ljava/lang/Object;", "data", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Ljava/lang/Object;Z)V", "K", "(Ljava/lang/Object;)Ljava/lang/String;", "Lgr/a;", "d", "Lgr/a;", ExifInterface.LONGITUDE_EAST, "()Lgr/a;", "U", "(Lgr/a;)V", "adapterListener", "e", "I", "getMSelectIdx", "()I", "setMSelectIdx", "(I)V", "mSelectIdx", "f", "Ljava/lang/String;", "getMSelectItemId", "()Ljava/lang/String;", "setMSelectItemId", "(Ljava/lang/String;)V", "mSelectItemId", "g", "mAnimCount", "Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;", "Lcom/tplink/libbaseui/base/widget/SelectableColorPointView;", "H", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/libbaseui/base/widget/SelectableColorPointView;", "colorPoint", "Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingRingView;", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/iot/devices/lightstrip/widget/ColorPaintingRingView;", "colorRing", "Lcom/tplink/iot/devices/lightstrip/widget/ColorEffectPlateView;", "G", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/iot/devices/lightstrip/widget/ColorEffectPlateView;", "colorPlate", "Lcom/tplink/iot/devices/lightstrip/widget/CircleEffectImageView;", "J", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/iot/devices/lightstrip/widget/CircleEffectImageView;", "effectImage", "Lcom/tplink/iot/devices/lightstrip/widget/DashCircleAddView;", "F", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Lcom/tplink/iot/devices/lightstrip/widget/DashCircleAddView;", "addView", "Landroid/widget/TextView;", "O", "(Lcom/tplink/iot/devicecommon/adapter/GeneralAdapter$GeneralVH;)Landroid/widget/TextView;", "tvTitle", "Landroid/content/Context;", "context", "dataList", "initSelectIdx", "<init>", "(Landroid/content/Context;Ljava/util/List;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public abstract class LightStripEffectsBaseAdapter<T> extends GeneralAdapter<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private a<T> adapterListener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int mSelectIdx;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private String mSelectItemId;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int mAnimCount;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LightStripEffectsBaseAdapter(Context context, List<? extends T> dataList, int i11) {
        super(context, CollectionsKt___CollectionsKt.q0(dataList));
        j.h(context, "context");
        j.h(dataList, "dataList");
        boolean z11 = false;
        if (i11 >= 0 && i11 < s().size()) {
            z11 = true;
        }
        this.mSelectIdx = z11 ? i11 : -1;
    }

    private final void B(int i11, boolean z11) {
        Q();
        A(s().get(i11), z11);
        notifyItemChanged(i11);
    }

    protected abstract void A(T data, boolean selected);

    public final void C() {
        int size = s().size();
        int i11 = this.mSelectIdx;
        if (i11 >= 0 && i11 < size) {
            B(i11, false);
            this.mSelectIdx = -1;
            this.mSelectItemId = null;
        }
    }

    protected final void D() {
        this.mAnimCount = 0;
    }

    public final a<T> E() {
        return this.adapterListener;
    }

    protected final DashCircleAddView F(GeneralAdapter.GeneralVH generalVH) {
        j.h(generalVH, "<this>");
        return (DashCircleAddView) generalVH.getView(R.id.dash_circle_add);
    }

    protected final ColorEffectPlateView G(GeneralAdapter.GeneralVH generalVH) {
        j.h(generalVH, "<this>");
        return (ColorEffectPlateView) generalVH.getView(R.id.color_effect_plate);
    }

    protected final SelectableColorPointView H(GeneralAdapter.GeneralVH generalVH) {
        j.h(generalVH, "<this>");
        return (SelectableColorPointView) generalVH.getView(R.id.selectable_color_point);
    }

    protected final ColorPaintingRingView I(GeneralAdapter.GeneralVH generalVH) {
        j.h(generalVH, "<this>");
        return (ColorPaintingRingView) generalVH.getView(R.id.color_painting_ring);
    }

    protected final CircleEffectImageView J(GeneralAdapter.GeneralVH generalVH) {
        j.h(generalVH, "<this>");
        return (CircleEffectImageView) generalVH.getView(R.id.circle_effect_image);
    }

    protected abstract String K(T data);

    public final T L() {
        int size = s().size();
        int i11 = this.mSelectIdx;
        boolean z11 = false;
        if (i11 >= 0 && i11 < size) {
            z11 = true;
        }
        if (z11) {
            return s().get(this.mSelectIdx);
        }
        return null;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final int getMSelectIdx() {
        return this.mSelectIdx;
    }

    protected final TextView O(GeneralAdapter.GeneralVH generalVH) {
        j.h(generalVH, "<this>");
        return (TextView) generalVH.getView(R.id.tv_title);
    }

    protected final boolean P() {
        return false;
    }

    protected final void Q() {
        this.mAnimCount++;
    }

    public final void R(int i11) {
        if (i11 != this.mSelectIdx) {
            boolean z11 = false;
            if (i11 >= 0 && i11 < s().size()) {
                z11 = true;
            }
            if (z11) {
                C();
                B(i11, true);
                this.mSelectIdx = i11;
                this.mSelectItemId = K(s().get(i11));
            }
        }
    }

    public final void T(String str) {
        if (str == null) {
            return;
        }
        Iterator<T> it = s().iterator();
        int i11 = 0;
        while (true) {
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (j.c(K(it.next()), str)) {
                break;
            } else {
                i11++;
            }
        }
        R(i11);
    }

    public final void U(a<T> aVar) {
        this.adapterListener = aVar;
    }

    public final void V(List<? extends T> newData) {
        j.h(newData, "newData");
        super.y(newData);
        int i11 = -1;
        if (this.mSelectIdx == -1 || this.mSelectItemId == null) {
            return;
        }
        Iterator<? extends T> it = newData.iterator();
        int i12 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (j.c(K(it.next()), this.mSelectItemId)) {
                i11 = i12;
                break;
            }
            i12++;
        }
        C();
        R(i11);
    }

    @Override // com.tplink.iot.devicecommon.adapter.GeneralAdapter
    public int p(int viewType) {
        return R.layout.item_light_strip_effects_holder;
    }
}
