package zh;

import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import u7.i;
import u7.p;
import zh.a;
import zh.b;
import zh.c;

/* JADX INFO: compiled from: LightingEffectsTitleBarMvpView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0019\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0010H\u0016R\"\u0010\u0018\u001a\u00020\u00058\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Lzh/d;", "Lrn/a;", "Lzh/a$a;", "Lzh/a;", "Landroid/view/View$OnClickListener;", "Landroid/view/View;", "v", "Lpf0/j;", "O", "Lzh/b;", NotificationCompat.CATEGORY_EVENT, "P", "Lzh/c$a;", "viewState", ExifInterface.LATITUDE_SOUTH, "onClick", "Lzh/c;", "k7", "e", "Landroid/view/View;", "getRootView", "()Landroid/view/View;", "setRootView", "(Landroid/view/View;)V", "rootView", "Landroid/widget/TextView;", "f", "Landroid/widget/TextView;", "editTextView", "Lcom/tplink/hellotp/ui/titlebar/TitleBarView;", "container", "", "canEdit", "<init>", "(Lcom/tplink/hellotp/ui/titlebar/TitleBarView;Z)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends rn.a<a.InterfaceC0826a> implements a, View.OnClickListener {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private View rootView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final TextView editTextView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(TitleBarView container, boolean z11) {
        super(null, 1, null);
        j.h(container, "container");
        this.rootView = container;
        TextView textView = (TextView) G(i.text_nav_action);
        this.editTextView = textView;
        if (textView != null) {
            textView.setOnClickListener(this);
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(z11 ? 0 : 8);
    }

    private final void O(View view) {
        boolean z11 = !view.isActivated();
        view.setActivated(z11);
        P(z11 ? b.C0827b.f93856a : b.a.f93855a);
    }

    private final void P(b bVar) {
        Iterator<a.InterfaceC0826a> it = getListeners().iterator();
        while (it.hasNext()) {
            it.next().onEvent(bVar);
        }
    }

    private final void S(c.EditModeState editModeState) {
        TextView textView = this.editTextView;
        if (textView != null) {
            textView.setActivated(editModeState.getEditMode());
            if (editModeState.getEditMode()) {
                textView.setText(M(p.button_done));
            } else {
                textView.setText(M(p.text_edit));
            }
        }
    }

    @Override // rn.c
    public View getRootView() {
        return this.rootView;
    }

    @Override // zh.a
    public void k7(c viewState) {
        j.h(viewState, "viewState");
        if (viewState instanceof c.EditModeState) {
            S((c.EditModeState) viewState);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int i11 = i.text_nav_action;
        if (numValueOf != null && numValueOf.intValue() == i11) {
            O(view);
        }
    }
}
