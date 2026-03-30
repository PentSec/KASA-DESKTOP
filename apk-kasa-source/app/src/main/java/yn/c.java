package yn;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.R;
import com.google.android.material.snackbar.Snackbar;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import u7.i;

/* JADX INFO: compiled from: SnackbarDialogStyle.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00052\u00020\u0001:\u0002\u0013\u0016B+\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0012\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u001b\u001a\u00020\t¢\u0006\u0004\b%\u0010&J\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fR\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001dR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010 R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010#¨\u0006'"}, d2 = {"Lyn/c;", "", "Lyn/c$b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "i", "j", "Lcom/google/android/material/snackbar/Snackbar$Callback;", "snackbarCallback", "k", "", "maxLines", "h", "Landroid/view/View;", "view", "c", "Lpf0/j;", "g", "f", "", "a", "Ljava/lang/String;", "mainText", "b", "primaryButtonText", "secondaryButtonText", "d", "I", "layoutRes", "e", "Lyn/c$b;", "primaryButtonClickListener", "secondaryButtonClickListener", "Lcom/google/android/material/snackbar/Snackbar$Callback;", "Ljava/lang/Integer;", "Lcom/google/android/material/snackbar/Snackbar;", "Lcom/google/android/material/snackbar/Snackbar;", "snackbar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String mainText;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String primaryButtonText;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String secondaryButtonText;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final int layoutRes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private b primaryButtonClickListener;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private b secondaryButtonClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private Snackbar.Callback snackbarCallback;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Integer maxLines;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private Snackbar snackbar;

    /* JADX INFO: compiled from: SnackbarDialogStyle.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¨\u0006\n"}, d2 = {"Lyn/c$b;", "", "Landroid/view/View;", "view", "Lyn/c;", "snackbarDialogStyle", "", "which", "Lpf0/j;", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a(View view, c cVar, int i11);
    }

    /* JADX INFO: renamed from: yn.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SnackbarDialogStyle.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"yn/c$c", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lpf0/j;", "onGlobalLayout", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class ViewTreeObserverOnGlobalLayoutListenerC0818c implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextView f93424a;

        ViewTreeObserverOnGlobalLayoutListenerC0818c(TextView textView) {
            this.f93424a = textView;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            this.f93424a.requestFocus();
            this.f93424a.sendAccessibilityEvent(8);
            this.f93424a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }

    public c(String mainText, String primaryButtonText, String str, int i11) {
        j.h(mainText, "mainText");
        j.h(primaryButtonText, "primaryButtonText");
        this.mainText = mainText;
        this.primaryButtonText = primaryButtonText;
        this.secondaryButtonText = str;
        this.layoutRes = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c this$0, View v11) {
        j.h(this$0, "this$0");
        b bVar = this$0.primaryButtonClickListener;
        if (bVar != null) {
            j.g(v11, "v");
            bVar.a(v11, this$0, -1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(c this$0, View v11) {
        j.h(this$0, "this$0");
        b bVar = this$0.secondaryButtonClickListener;
        if (bVar != null) {
            j.g(v11, "v");
            bVar.a(v11, this$0, -2);
        }
    }

    public final c c(View view) {
        Snackbar snackbar;
        j.h(view, "view");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Snackbar snackbarMake = Snackbar.make(view, "", -2);
        this.snackbar = snackbarMake;
        View view2 = snackbarMake != null ? snackbarMake.getView() : null;
        j.f(view2, "null cannot be cast to non-null type com.google.android.material.snackbar.Snackbar.SnackbarLayout");
        Snackbar.SnackbarLayout snackbarLayout = (Snackbar.SnackbarLayout) view2;
        snackbarLayout.setPadding(0, 0, 0, 0);
        View viewFindViewById = snackbarLayout.findViewById(R.id.snackbar_text);
        j.f(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById).setVisibility(4);
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(this.layoutRes, (ViewGroup) null);
        View viewFindViewById2 = viewInflate.findViewById(i.snackbar_text);
        j.f(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById2;
        textView.setImportantForAccessibility(1);
        textView.setFocusable(true);
        textView.setText(this.mainText);
        textView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC0818c(textView));
        Integer num = this.maxLines;
        if (num != null) {
            textView.setMaxLines(num.intValue());
        }
        View viewFindViewById3 = viewInflate.findViewById(i.snackbar_action);
        j.f(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView2 = (TextView) viewFindViewById3;
        textView2.setText(this.primaryButtonText);
        textView2.setVisibility(0);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: yn.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                c.d(this.f93412a, view3);
            }
        });
        View viewFindViewById4 = viewInflate.findViewById(i.snackbar_secondary_action);
        j.f(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById4;
        textView3.setText(this.secondaryButtonText);
        if (this.secondaryButtonText != null) {
            textView3.setVisibility(0);
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: yn.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                c.e(this.f93413a, view3);
            }
        });
        Snackbar.Callback callback = this.snackbarCallback;
        if (callback != null && (snackbar = this.snackbar) != null) {
            snackbar.addCallback(callback);
        }
        snackbarLayout.addView(viewInflate, layoutParams);
        return this;
    }

    public final void f() {
        Snackbar snackbar;
        Snackbar snackbar2 = this.snackbar;
        boolean z11 = false;
        if (snackbar2 != null && snackbar2.isShown()) {
            z11 = true;
        }
        if (!z11 || (snackbar = this.snackbar) == null) {
            return;
        }
        snackbar.dismiss();
    }

    public final void g() {
        Snackbar snackbar = this.snackbar;
        if (snackbar != null) {
            snackbar.show();
        }
    }

    public final c h(int maxLines) {
        this.maxLines = Integer.valueOf(maxLines);
        return this;
    }

    public final c i(b listener) {
        j.h(listener, "listener");
        this.primaryButtonClickListener = listener;
        return this;
    }

    public final c j(b listener) {
        j.h(listener, "listener");
        this.secondaryButtonClickListener = listener;
        return this;
    }

    public final c k(Snackbar.Callback snackbarCallback) {
        j.h(snackbarCallback, "snackbarCallback");
        this.snackbarCallback = snackbarCallback;
        return this;
    }

    public /* synthetic */ c(String str, String str2, String str3, int i11, int i12, f fVar) {
        this(str, str2, str3, (i12 & 8) != 0 ? u7.j.layout_snackbar_dialog_style : i11);
    }
}
