package wh;

import android.view.View;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.ui.bottomsheet.PersistentBottomSheetView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import wh.a;
import wh.b;
import wh.c;

/* JADX INFO: compiled from: LightingEffectsBottomBarMvpView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u00042\u00020\u0005B\u000f\u0012\u0006\u0010!\u001a\u00020\u001e¢\u0006\u0004\b-\u0010.J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002J\u0010\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016J\u0018\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0018H\u0016J\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH\u0016R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\"\u0010(\u001a\u00020\u00148\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0016\u0010*\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010#R\u0016\u0010,\u001a\u0004\u0018\u00010\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010#¨\u0006/"}, d2 = {"Lwh/d;", "Lrn/a;", "Lwh/a$a;", "Lwh/a;", "Landroid/view/View$OnClickListener;", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView$a;", "Lpf0/j;", ExifInterface.LONGITUDE_WEST, ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Lwh/b;", NotificationCompat.CATEGORY_EVENT, "O", "", "expand", ExifInterface.LATITUDE_SOUTH, "Lwh/c$a;", "viewState", "P", "Lwh/c;", "oc", "Landroid/view/View;", "v", "onClick", "bottomSheet", "", "slideOffset", ExifInterface.LONGITUDE_EAST, "", "newState", "k", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;", "e", "Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;", "container", "f", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "g", "editButton", "i", "deleteButton", "<init>", "(Lcom/tplink/hellotp/ui/bottomsheet/PersistentBottomSheetView;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends rn.a<a.InterfaceC0787a> implements a, View.OnClickListener, PersistentBottomSheetView.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final PersistentBottomSheetView container;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final View editButton;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final View deleteButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(PersistentBottomSheetView container) {
        super(null, 1, null);
        j.h(container, "container");
        this.container = container;
        this.rootView = container;
        this.editButton = G(i.button_edit);
        this.deleteButton = G(i.button_delete);
        container.setListener(this);
        W();
        V();
    }

    private final void O(b bVar) {
        Iterator<a.InterfaceC0787a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(bVar);
        }
    }

    private final void P(c.ActionsEnabledState actionsEnabledState) {
        View view = this.editButton;
        if (view != null) {
            view.setEnabled(actionsEnabledState.getEditEnabled());
        }
        View view2 = this.deleteButton;
        if (view2 == null) {
            return;
        }
        view2.setEnabled(actionsEnabledState.getDeleteEnabled());
    }

    private final void S(boolean z11) {
        if (z11) {
            this.container.y();
        } else {
            this.container.w();
        }
    }

    private final void V() {
        View view = this.deleteButton;
        if (view != null) {
            view.setEnabled(false);
        }
        View view2 = this.deleteButton;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
    }

    private final void W() {
        View view = this.editButton;
        if (view != null) {
            view.setEnabled(false);
        }
        View view2 = this.editButton;
        if (view2 != null) {
            view2.setOnClickListener(this);
        }
    }

    @Override // com.tplink.hellotp.ui.bottomsheet.PersistentBottomSheetView.a
    public void E(View bottomSheet, float f11) {
        j.h(bottomSheet, "bottomSheet");
    }

    @Override // rn.c
    public View getRootView() {
        return this.rootView;
    }

    @Override // com.tplink.hellotp.ui.bottomsheet.PersistentBottomSheetView.a
    public void k(View bottomSheet, int i11) {
        j.h(bottomSheet, "bottomSheet");
    }

    @Override // wh.a
    public void oc(c viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof c.ExpandedState) {
            S(((c.ExpandedState) viewState).getExpand());
            P(new c.ActionsEnabledState(false, false));
        } else if (viewState instanceof c.ActionsEnabledState) {
            P((c.ActionsEnabledState) viewState);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.button_edit;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            O(b.C0788b.f92113a);
            return;
        }
        int i12 = i.button_delete;
        if (numValueOf != null && numValueOf.intValue() == i12) {
            O(b.a.f92112a);
        }
    }
}
