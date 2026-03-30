package com.tplink.iot.devicefeature.matter.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.databinding.LayoutRectLoadingBinding;
import com.tplink.iot.devicefeature.matter.widget.RectLoadingView;
import com.tplink.kasa_android.R;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpcontrols.tppulltorefresh.TPCircleProgressBar;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RectLoadingView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\fB'\b\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0007H\u0002J\u000e\u0010\n\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView;", "Landroid/widget/FrameLayout;", "Lpf0/j;", "c", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$b;", DefaultStatesBean.KEY_STATE, "d", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$c;", "e", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a;", "b", "Lcom/tplink/iot/databinding/LayoutRectLoadingBinding;", "a", "Lcom/tplink/iot/databinding/LayoutRectLoadingBinding;", "mBinding", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class RectLoadingView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final LayoutRectLoadingBinding mBinding;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f39486b;

    /* JADX INFO: compiled from: RectLoadingView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a;", "", "<init>", "()V", "a", "b", "c", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$a;", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$b;", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$c;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static abstract class a {

        /* JADX INFO: renamed from: com.tplink.iot.devicefeature.matter.widget.RectLoadingView$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RectLoadingView.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$a;", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a;", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class C0370a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0370a f39487a = new C0370a();

            private C0370a() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: RectLoadingView.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$b;", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "hint", "<init>", "(Ljava/lang/String;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final String hint;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String hint) {
                super(null);
                j.h(hint, "hint");
                this.hint = hint;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getHint() {
                return this.hint;
            }
        }

        /* JADX INFO: compiled from: RectLoadingView.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a$c;", "Lcom/tplink/iot/devicefeature/matter/widget/RectLoadingView$a;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "hint", "Lkotlin/Function0;", "Lpf0/j;", "b", "Lyf0/a;", "()Lyf0/a;", "onRefresh", "<init>", "(Ljava/lang/String;Lyf0/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
            private final String hint;

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            private final yf0.a<pf0.j> onRefresh;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String hint, yf0.a<pf0.j> onRefresh) {
                super(null);
                j.h(hint, "hint");
                j.h(onRefresh, "onRefresh");
                this.hint = hint;
                this.onRefresh = onRefresh;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getHint() {
                return this.hint;
            }

            public final yf0.a<pf0.j> b() {
                return this.onRefresh;
            }
        }

        public /* synthetic */ a(f fVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RectLoadingView(Context context) {
        this(context, null, 0, 6, null);
        j.h(context, "context");
    }

    private final void c() {
        setVisibility(8);
        this.mBinding.f37817d.i();
    }

    private final void d(a.b bVar) {
        setVisibility(0);
        setOnClickListener(null);
        LayoutRectLoadingBinding layoutRectLoadingBinding = this.mBinding;
        ImageView ivRefresh = layoutRectLoadingBinding.f37814a;
        j.g(ivRefresh, "ivRefresh");
        ivRefresh.setVisibility(8);
        TPCircleProgressBar progressBar = layoutRectLoadingBinding.f37817d;
        j.g(progressBar, "progressBar");
        progressBar.setVisibility(0);
        layoutRectLoadingBinding.f37817d.h();
        layoutRectLoadingBinding.f37818e.setText(bVar.getHint());
    }

    private final void e(final a.c cVar) {
        setVisibility(0);
        setOnClickListener(new View.OnClickListener() { // from class: rq.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RectLoadingView.f(cVar, view);
            }
        });
        LayoutRectLoadingBinding layoutRectLoadingBinding = this.mBinding;
        ImageView ivRefresh = layoutRectLoadingBinding.f37814a;
        j.g(ivRefresh, "ivRefresh");
        ivRefresh.setVisibility(0);
        TPCircleProgressBar progressBar = layoutRectLoadingBinding.f37817d;
        j.g(progressBar, "progressBar");
        progressBar.setVisibility(8);
        layoutRectLoadingBinding.f37817d.i();
        layoutRectLoadingBinding.f37818e.setText(cVar.getHint());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(a.c state, View view) {
        j.h(state, "$state");
        state.b().invoke();
    }

    public final void b(a state) {
        j.h(state, "state");
        if (state instanceof a.C0370a) {
            c();
        } else if (state instanceof a.b) {
            d((a.b) state);
        } else if (state instanceof a.c) {
            e((a.c) state);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RectLoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        j.h(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RectLoadingView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        j.h(context, "context");
        this.f39486b = new LinkedHashMap();
        LayoutRectLoadingBinding layoutRectLoadingBindingD = LayoutRectLoadingBinding.d(LayoutInflater.from(context), this, true);
        j.g(layoutRectLoadingBindingD, "inflate(LayoutInflater.from(context), this, true)");
        this.mBinding = layoutRectLoadingBindingD;
        layoutRectLoadingBindingD.f37817d.setProgressBarColor(ContextCompat.getColor(context, R.color.color_3D1D2529));
    }

    public /* synthetic */ RectLoadingView(Context context, AttributeSet attributeSet, int i11, int i12, f fVar) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }
}
