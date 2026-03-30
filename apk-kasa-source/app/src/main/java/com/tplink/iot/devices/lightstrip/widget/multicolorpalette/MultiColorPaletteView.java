package com.tplink.iot.devices.lightstrip.widget.multicolorpalette;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorPaletteView;
import com.tplinkra.iot.events.EventConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kr.ColorCursor;
import qb0.a;
import v00.HSB;
import v00.RGB;

/* JADX INFO: compiled from: MultiColorPaletteView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010#\u001a\u00020\"\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010$\u0012\b\b\u0002\u0010&\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0014J\u0014\u0010\r\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\u0014\u0010\u000f\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nJ\u0014\u0010\u0010\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\nJ\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\nJ\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\nJ\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\nJ\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u000eJ\u0006\u0010\u0017\u001a\u00020\u0004J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000bJ\u0006\u0010\u001a\u001a\u00020\u0004R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006)"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/widget/multicolorpalette/MultiColorPaletteView;", "Lcom/tplink/iot/devices/lightstrip/widget/multicolorpalette/MultiColorSpectrumPickerView;", "", EventConstants.ClientConnection.NAME_CHANGED, "Lpf0/j;", "L", "Lkr/a;", "selectedCursor", "lastFromUser", "C", "", "", "colors", "setColors", "Lv00/a;", "setOriginHSBColors", "setHSBColors", "Lv00/b;", "getRGBColors", "getColors", "getHSBColors", "hsb", "I", "J", "colorNum", "K", "M", "", "p0", "Ljava/util/List;", "mOriginHSBColors", "b1", "Z", "mHasChangedOriginHSBs", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MultiColorPaletteView extends MultiColorSpectrumPickerView {

    /* JADX INFO: renamed from: b1, reason: collision with root package name and from kotlin metadata */
    private boolean mHasChangedOriginHSBs;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public Map<Integer, View> f40680i1;

    /* JADX INFO: renamed from: p0, reason: collision with root package name and from kotlin metadata */
    private List<HSB> mOriginHSBColors;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiColorPaletteView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void L(boolean z11) {
        this.mHasChangedOriginHSBs = z11;
        a.q("LightStrip", "MultiColorPaletteView#markHasChangedOrigin: " + this.mHasChangedOriginHSBs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(MultiColorPaletteView this$0, List colors) {
        j.h(this$0, "this$0");
        j.h(colors, "$colors");
        this$0.setCursors(colors);
        this$0.invalidate();
    }

    @Override // com.tplink.iot.devices.lightstrip.widget.multicolorpalette.MultiColorSpectrumPickerView
    protected void C(ColorCursor colorCursor, boolean z11) {
        super.C(colorCursor, z11);
        if (z11) {
            L(true);
        }
    }

    public final void I(HSB hsb) {
        j.h(hsb, "hsb");
        L(true);
        a(hsb.d());
        invalidate();
    }

    public final void J() {
        L(true);
        I(HSB.INSTANCE.a());
    }

    public final void K(int i11) {
        if (i11 > 0) {
            L(true);
            for (int i12 = 0; i12 < i11; i12++) {
                J();
            }
        }
    }

    public final void M() {
        L(true);
        D();
        invalidate();
    }

    public final List<Integer> getColors() {
        ArrayList arrayList;
        if (this.mHasChangedOriginHSBs) {
            List<float[]> selectedValues = getSelectedValues();
            j.g(selectedValues, "selectedValues");
            List<float[]> list = selectedValues;
            arrayList = new ArrayList(s.s(list, 10));
            for (float[] it : list) {
                j.g(it, "it");
                arrayList.add(Integer.valueOf(new HSB(it).g()));
            }
        } else {
            List<HSB> list2 = this.mOriginHSBColors;
            arrayList = new ArrayList(s.s(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((HSB) it2.next()).g()));
            }
        }
        return arrayList;
    }

    public final List<HSB> getHSBColors() {
        if (!this.mHasChangedOriginHSBs) {
            return this.mOriginHSBColors;
        }
        List<float[]> selectedValues = getSelectedValues();
        j.g(selectedValues, "selectedValues");
        List<float[]> list = selectedValues;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        for (float[] it : list) {
            j.g(it, "it");
            arrayList.add(new HSB(it));
        }
        return arrayList;
    }

    public final List<RGB> getRGBColors() {
        ArrayList arrayList;
        if (this.mHasChangedOriginHSBs) {
            List<float[]> selectedValues = getSelectedValues();
            j.g(selectedValues, "selectedValues");
            List<float[]> list = selectedValues;
            arrayList = new ArrayList(s.s(list, 10));
            for (float[] it : list) {
                j.g(it, "it");
                arrayList.add(new HSB(it).i());
            }
        } else {
            List<HSB> list2 = this.mOriginHSBColors;
            arrayList = new ArrayList(s.s(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(((HSB) it2.next()).i());
            }
        }
        return arrayList;
    }

    public final void setColors(List<Integer> colors) {
        j.h(colors, "colors");
        L(true);
        List<Integer> list = colors;
        ArrayList arrayList = new ArrayList(s.s(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            HSB hsbC = RGB.INSTANCE.a(((Number) it.next()).intValue()).c();
            Log.e("TAG", "setColors: " + hsbC);
            arrayList.add(hsbC);
        }
        setCursors(arrayList);
        invalidate();
    }

    public final void setHSBColors(List<HSB> colors) {
        j.h(colors, "colors");
        L(true);
        setCursors(colors);
        invalidate();
    }

    public final void setOriginHSBColors(final List<HSB> colors) {
        j.h(colors, "colors");
        L(false);
        this.mOriginHSBColors.clear();
        this.mOriginHSBColors.addAll(colors);
        post(new Runnable() { // from class: kr.c
            @Override // java.lang.Runnable
            public final void run() {
                MultiColorPaletteView.N(this.f81602a, colors);
            }
        });
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiColorPaletteView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiColorPaletteView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f40680i1 = new LinkedHashMap();
        this.mOriginHSBColors = new ArrayList();
    }

    public /* synthetic */ MultiColorPaletteView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
