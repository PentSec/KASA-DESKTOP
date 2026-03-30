package th;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import com.google.firebase.messaging.Constants;
import com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView;
import com.tplink.hellotp.ui.Size;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplinkra.common.color.ColorUtils;
import com.tplinkra.iot.devices.common.LightState;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import th.a;
import th.c;
import u7.g;
import u7.i;
import xc.ColorCursor;

/* JADX INFO: compiled from: ColorPaintingPaintToolsProxyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010.\u001a\u00020+¢\u0006\u0004\b@\u0010AJ\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\u001c\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\nH\u0002J\b\u0010\u000e\u001a\u00020\bH\u0002J&\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\nH\u0002J\u0010\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\nH\u0002J.\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u0010\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\nH\u0002J\u001c\u0010\u001e\u001a\u00020\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\nH\u0002J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\nH\u0002J\u0010\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0012H\u0016J$\u0010*\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010!\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00105\u001a\u00020\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u0016\u00107\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00100R\u0016\u0010;\u001a\u0004\u0018\u0001088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u00100R\u0016\u0010?\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00100¨\u0006B"}, d2 = {"Lth/d;", "Lrn/a;", "Lth/b;", "", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView$a;", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "Lpf0/j;", "s0", "", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "active", "i0", "Z", "show", "E0", "D0", "Landroid/view/View;", "view", "Lcom/tplink/hellotp/ui/k;", Constants.MessagePayloadKeys.FROM, "to", "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "Lgn/c;", "P", "selected", "r0", "Y", "a0", "", "colorHSV", "lastFromUser", ExifInterface.LONGITUDE_WEST, "Lth/c;", "viewState", "bb", "v", "onClick", "Lxc/a;", "colorCursor", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Landroid/view/ViewGroup;", "e", "Landroid/view/ViewGroup;", "container", "f", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "g", "paintToolsContentView", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView;", "i", "Lcom/tplink/hellotp/features/device/detail/light/picker/circle/ColorSpectrumPickerView;", "colorPickerView", "k", "offPaintTool", "o", "collapseButton", "<init>", "(Landroid/view/ViewGroup;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends rn.a<b> implements View.OnClickListener, ColorSpectrumPickerView.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final ViewGroup container;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View paintToolsContentView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ColorSpectrumPickerView colorPickerView;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final View offPaintTool;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final View collapseButton;

    /* JADX INFO: compiled from: ColorPaintingPaintToolsProxyView.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"th/d$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lpf0/j;", "onAnimationStart", "onAnimationEnd", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ColorSpectrumPickerView f90118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f90119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f90120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LightState f90121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f90122e;

        a(ColorSpectrumPickerView colorSpectrumPickerView, boolean z11, d dVar, LightState lightState, boolean z12) {
            this.f90118a = colorSpectrumPickerView;
            this.f90119b = z11;
            this.f90120c = dVar;
            this.f90121d = lightState;
            this.f90122e = z12;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationEnd(animation);
            this.f90118a.setActivated(this.f90119b);
            if (this.f90119b) {
                this.f90120c.a0(this.f90121d, this.f90122e);
            } else {
                this.f90118a.requestLayout();
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            j.h(animation, "animation");
            super.onAnimationStart(animation);
            this.f90118a.setActivated(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewGroup container) {
        super(null, 1, null);
        j.h(container, "container");
        this.container = container;
        this.rootView = container;
        this.paintToolsContentView = G(i.view_paint_tools_content);
        ColorSpectrumPickerView colorSpectrumPickerView = (ColorSpectrumPickerView) G(i.view_color_picker);
        this.colorPickerView = colorSpectrumPickerView;
        View viewG = G(i.button_off);
        this.offPaintTool = viewG;
        View viewG2 = G(i.button_collapse);
        this.collapseButton = viewG2;
        Z();
        if (colorSpectrumPickerView != null) {
            colorSpectrumPickerView.setSpectrumSelectionListener(this);
        }
        if (colorSpectrumPickerView != null) {
            colorSpectrumPickerView.setOnClickListener(this);
        }
        if (viewG != null) {
            viewG.setOnClickListener(this);
        }
        if (viewG2 != null) {
            viewG2.setOnClickListener(this);
        }
    }

    private final void D0(boolean z11) {
        Size size = new Size(-1, z11 ? K().getResources().getDimensionPixelSize(g.color_painting_paint_tools_expanded_height) : K().getResources().getDimensionPixelSize(g.color_painting_paint_tools_collapsed_height), 0, 4, null);
        View view = this.paintToolsContentView;
        if (view != null) {
            S(this, view, null, size, 0L, 10, null).j();
        }
    }

    private final void E0(boolean z11, LightState lightState, boolean z12) {
        int dimensionPixelSize = z11 ? K().getResources().getDimensionPixelSize(g.color_painting_paint_tools_rgb_expanded_size) : K().getResources().getDimensionPixelSize(g.color_painting_paint_tools_rgb_collapsed_size);
        Size size = new Size(dimensionPixelSize, dimensionPixelSize, 0, 4, null);
        ColorSpectrumPickerView colorSpectrumPickerView = this.colorPickerView;
        if (colorSpectrumPickerView != null) {
            gn.c cVarS = S(this, colorSpectrumPickerView, null, size, 0L, 10, null);
            cVarS.a(new a(colorSpectrumPickerView, z11, this, lightState, z12));
            cVarS.j();
        }
    }

    static /* synthetic */ void F0(d dVar, boolean z11, LightState lightState, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            lightState = null;
        }
        if ((i11 & 4) != 0) {
            z12 = true;
        }
        dVar.E0(z11, lightState, z12);
    }

    private final gn.c P(View view, Size from, Size to2, long duration) {
        return gn.b.f76734a.b(view, from, to2, duration);
    }

    static /* synthetic */ gn.c S(d dVar, View view, Size size, Size size2, long j11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            size = null;
        }
        Size size3 = size;
        if ((i11 & 8) != 0) {
            j11 = 300;
        }
        return dVar.P(view, size3, size2, j11);
    }

    private final boolean V() {
        int dimensionPixelSize = K().getResources().getDimensionPixelSize(g.color_painting_paint_tools_rgb_expanded_size);
        ColorSpectrumPickerView colorSpectrumPickerView = this.colorPickerView;
        return (colorSpectrumPickerView != null ? colorSpectrumPickerView.getHeight() : dimensionPixelSize) >= dimensionPixelSize;
    }

    private final void W(float[] fArr, boolean z11) {
        int[] iArrF = ColorUtils.f(fArr);
        LightState lightState = LightState.builder().hue(Integer.valueOf(iArrF[0])).saturation(Integer.valueOf(iArrF[1])).build();
        j.g(lightState, "lightState");
        a.RgbColorSelected rgbColorSelected = new a.RgbColorSelected(lightState, z11);
        Iterator<b> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(rgbColorSelected);
        }
    }

    private final void Y(boolean z11) {
        ColorSpectrumPickerView colorSpectrumPickerView = this.colorPickerView;
        int[] iArrF = ColorUtils.f(colorSpectrumPickerView != null ? colorSpectrumPickerView.getSelectedValue() : null);
        LightState previousPaintValue = LightState.builder().hue(Integer.valueOf(iArrF[0])).saturation(Integer.valueOf(iArrF[1])).build();
        j.g(previousPaintValue, "previousPaintValue");
        a.OffColorSelected offColorSelected = new a.OffColorSelected(z11, previousPaintValue);
        Iterator<b> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(offColorSelected);
        }
    }

    private final void Z() {
        View view = this.collapseButton;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.offPaintTool;
        if (view2 != null) {
            view2.setVisibility(4);
        }
        F0(this, false, null, false, 6, null);
        D0(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a0(LightState lightState, boolean z11) {
        if (lightState != null) {
            float[] fArr = {lightState.getHue().intValue() / 360.0f, lightState.getSaturation().intValue() / 100.0f, 1.0f};
            ColorSpectrumPickerView colorSpectrumPickerView = this.colorPickerView;
            if (colorSpectrumPickerView != null) {
                colorSpectrumPickerView.setSelectedCursor(fArr);
            }
        }
        ColorSpectrumPickerView colorSpectrumPickerView2 = this.colorPickerView;
        if (colorSpectrumPickerView2 == null) {
            return;
        }
        colorSpectrumPickerView2.setActivated(z11);
    }

    static /* synthetic */ void e0(d dVar, LightState lightState, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lightState = null;
        }
        dVar.a0(lightState, z11);
    }

    private final void i0(LightState lightState, boolean z11) {
        View view = this.collapseButton;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.offPaintTool;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        E0(true, lightState, z11);
        D0(true);
    }

    static /* synthetic */ void n0(d dVar, LightState lightState, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lightState = null;
        }
        dVar.i0(lightState, z11);
    }

    private final void r0(boolean z11) {
        View view = this.offPaintTool;
        if (view == null) {
            return;
        }
        view.setActivated(z11);
    }

    private final void s0(LightState lightState) {
        float[] selectedValue;
        View view = this.offPaintTool;
        boolean z11 = view != null && view.isActivated();
        boolean zV = V();
        if (!z11 || !zV) {
            i0(lightState, !z11);
            return;
        }
        n0(this, null, true, 1, null);
        r0(false);
        ColorSpectrumPickerView colorSpectrumPickerView = this.colorPickerView;
        if (colorSpectrumPickerView == null || (selectedValue = colorSpectrumPickerView.getSelectedValue()) == null) {
            return;
        }
        W(selectedValue, true);
    }

    @Override // com.tplink.hellotp.features.device.detail.light.picker.circle.ColorSpectrumPickerView.a
    public void A(float[] fArr, boolean z11, ColorCursor colorCursor) {
        if (fArr != null) {
            W(fArr, z11);
        }
    }

    public void bb(c viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof c.RgbPaintToolSelectedState) {
            s0(((c.RgbPaintToolSelectedState) viewState).getLightState());
        } else if (viewState instanceof c.RgbPaintToolActiveState) {
            e0(this, null, ((c.RgbPaintToolActiveState) viewState).getActive(), 1, null);
        } else if (viewState instanceof c.OffPaintToolSelectedState) {
            r0(((c.OffPaintToolSelectedState) viewState).getActive());
        }
    }

    @Override // rn.c
    public View getRootView() {
        return this.rootView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        j.h(v11, "v");
        int id2 = v11.getId();
        if (id2 == i.view_color_picker) {
            a.d dVar = a.d.f90108a;
            Iterator<b> it = getListeners().iterator();
            while (it.hasNext()) {
                it.next().onEvent(dVar);
            }
            return;
        }
        if (id2 == i.button_collapse) {
            Z();
            a.C0739a c0739a = a.C0739a.f90103a;
            Iterator<b> it2 = getListeners().iterator();
            while (it2.hasNext()) {
                it2.next().onEvent(c0739a);
            }
            return;
        }
        if (id2 == i.button_off) {
            View view = this.offPaintTool;
            boolean z11 = false;
            if (view != null && view.isActivated()) {
                z11 = true;
            }
            Y(!z11);
        }
    }
}
