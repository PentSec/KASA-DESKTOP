package uh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegmentTouchListener;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSelectorAdapter;
import com.tplink.hellotp.ui.adapter.decoration.PaddingItemDecoration;
import com.tplink.hellotp.ui.recyclerview.ListItemTouchListener;
import com.tplink.hellotp.util.a0;
import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import uh.a;
import uh.c;

/* JADX INFO: compiled from: ColorPaintingSelectorProxyView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u00014B\u000f\u0012\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0016\u0010\f\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\nH\u0002J\u001a\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0002J\u0010\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J \u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016J\u0018\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000fH\u0016R\"\u0010#\u001a\u00020\u00178\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0016\u0010'\u001a\u0004\u0018\u00010$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u00065"}, d2 = {"Luh/d;", "Lrn/a;", "Luh/b;", "", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$b;", "Lpf0/j;", "Y", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSelectorAdapter;", "O", "", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", LocalDBAbstractLightingEffect.SEGMENTS, ExifInterface.LONGITUDE_WEST, "segment", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "position", "", "force", "P", "Luh/c;", "viewState", "B8", "Landroid/view/View;", "view", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener$Direction;", "direction", "p", "w", "e", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "Landroidx/recyclerview/widget/RecyclerView;", "f", "Landroidx/recyclerview/widget/RecyclerView;", "segmentsView", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener;", "g", "Lcom/tplink/hellotp/ui/recyclerview/ListItemTouchListener;", "itemTouchListener", "i", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSelectorAdapter;", "adapter", "Landroid/view/ViewGroup;", "container", "<init>", "(Landroid/view/ViewGroup;)V", "k", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends rn.a<b> implements ListItemTouchListener.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f90821o = d.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final RecyclerView segmentsView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private ListItemTouchListener itemTouchListener;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private ColorPaintingSelectorAdapter adapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewGroup container) {
        super(null, 1, null);
        j.h(container, "container");
        View viewInflate = LayoutInflater.from(container.getContext()).inflate(u7.j.layout_color_painting_selector, container, false);
        j.g(viewInflate, "from(container.context).…        container, false)");
        this.rootView = viewInflate;
        this.segmentsView = (RecyclerView) G(i.view_segments);
        container.addView(getRootView());
        Y();
    }

    private final ColorPaintingSelectorAdapter O() {
        return new ColorPaintingSelectorAdapter();
    }

    private final void P(int i11, boolean z11) {
        ColorPaintingSelectorAdapter colorPaintingSelectorAdapter = this.adapter;
        if (colorPaintingSelectorAdapter == null) {
            j.y("adapter");
            colorPaintingSelectorAdapter = null;
        }
        List<ColorPaintingSegment> listM = colorPaintingSelectorAdapter.m();
        ColorPaintingSegment colorPaintingSegment = listM != null ? listM.get(i11) : null;
        if (colorPaintingSegment != null) {
            if (colorPaintingSegment.getEnabled()) {
                a.ApplyColor applyColor = new a.ApplyColor(colorPaintingSegment, z11);
                Iterator<b> it = getListeners().iterator();
                while (it.hasNext()) {
                    it.next().onEvent(applyColor);
                }
                return;
            }
            a.ClickDisabledSegment clickDisabledSegment = new a.ClickDisabledSegment(colorPaintingSegment);
            Iterator<b> it2 = getListeners().iterator();
            while (it2.hasNext()) {
                it2.next().onEvent(clickDisabledSegment);
            }
        }
    }

    static /* synthetic */ void S(d dVar, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        dVar.P(i11, z11);
    }

    private final void V(ColorPaintingSegment colorPaintingSegment) {
        ColorPaintingSelectorAdapter colorPaintingSelectorAdapter = this.adapter;
        if (colorPaintingSelectorAdapter == null) {
            j.y("adapter");
            colorPaintingSelectorAdapter = null;
        }
        colorPaintingSelectorAdapter.notifyItemChanged(colorPaintingSegment.getIndex());
    }

    private final void W(List<ColorPaintingSegment> list) {
        ColorPaintingSelectorAdapter colorPaintingSelectorAdapter = this.adapter;
        ColorPaintingSelectorAdapter colorPaintingSelectorAdapter2 = null;
        if (colorPaintingSelectorAdapter == null) {
            j.y("adapter");
            colorPaintingSelectorAdapter = null;
        }
        colorPaintingSelectorAdapter.submitList(list);
        ColorPaintingSelectorAdapter colorPaintingSelectorAdapter3 = this.adapter;
        if (colorPaintingSelectorAdapter3 == null) {
            j.y("adapter");
        } else {
            colorPaintingSelectorAdapter2 = colorPaintingSelectorAdapter3;
        }
        colorPaintingSelectorAdapter2.p(list);
    }

    private final void Y() {
        RecyclerView recyclerView = this.segmentsView;
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new PaddingItemDecoration((int) a0.a(1.0f, K()), (int) a0.a(10.0f, K())));
            recyclerView.setLayoutManager(new GridLayoutManager(K(), 8));
            ColorPaintingSelectorAdapter colorPaintingSelectorAdapterO = O();
            this.adapter = colorPaintingSelectorAdapterO;
            if (colorPaintingSelectorAdapterO == null) {
                j.y("adapter");
                colorPaintingSelectorAdapterO = null;
            }
            recyclerView.setAdapter(colorPaintingSelectorAdapterO);
            ColorPaintingSegmentTouchListener colorPaintingSegmentTouchListener = new ColorPaintingSegmentTouchListener(K(), recyclerView, this);
            this.itemTouchListener = colorPaintingSegmentTouchListener;
            recyclerView.addOnItemTouchListener(colorPaintingSegmentTouchListener);
        }
    }

    public void B8(c viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof c.DataState) {
            W(((c.DataState) viewState).a());
        } else if (viewState instanceof c.ApplyColorState) {
            V(((c.ApplyColorState) viewState).getSegment());
        }
    }

    @Override // com.tplink.hellotp.ui.recyclerview.ListItemTouchListener.b
    public void d(View view, int i11, ListItemTouchListener.Direction direction) {
        ListItemTouchListener.b.a.a(this, view, i11, direction);
    }

    @Override // rn.c
    public View getRootView() {
        return this.rootView;
    }

    @Override // com.tplink.hellotp.ui.recyclerview.ListItemTouchListener.b
    public void p(View view, int i11, ListItemTouchListener.Direction direction) {
        j.h(view, "view");
        j.h(direction, "direction");
        if (direction == ListItemTouchListener.Direction.LEFT || direction == ListItemTouchListener.Direction.RIGHT) {
            S(this, i11, false, 2, null);
        }
    }

    @Override // com.tplink.hellotp.ui.recyclerview.ListItemTouchListener.b
    public void w(View view, int i11) {
        j.h(view, "view");
        P(i11, true);
    }
}
