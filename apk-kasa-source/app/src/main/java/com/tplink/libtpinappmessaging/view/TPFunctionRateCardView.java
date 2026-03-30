package com.tplink.libtpinappmessaging.view;

import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.RatingContext;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class TPFunctionRateCardView extends ConstraintLayout {
    private RatingContext A;
    private TextView B;
    private View H;
    private String I;
    private String L;
    private String M;
    private boolean P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageView> f69737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f69738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<String> f69739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<String> f69740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<String> f69741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f69742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private j70.k f69743g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f69744i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f69745k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f69746o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f69747p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f69748q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f69749r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private View f69750s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private EditText f69751v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Button f69752w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private ConstraintLayout f69753x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private TextView f69754y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private TextView f69755z;

    static class b extends RecyclerView.Adapter<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<String> f69757a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<String> f69758b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private View.OnClickListener f69759c;

        static class a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextView f69760a;

            public a(@NonNull View view) {
                super(view);
                this.f69760a = (TextView) view.findViewById(a70.c.rate_text);
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void n(String str, int i11, View view) {
            if (this.f69758b.contains(str)) {
                this.f69758b.remove(str);
            } else {
                this.f69758b.add(str);
            }
            notifyItemChanged(i11);
            View.OnClickListener onClickListener = this.f69759c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.f69757a.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull a aVar, final int i11) {
            final String str = this.f69757a.get(i11);
            aVar.f69760a.setText(str);
            aVar.f69760a.setSelected(this.f69758b.contains(str));
            aVar.f69760a.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f69848a.n(str, i11, view);
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NonNull
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public a onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(a70.d.iac_item_function_rate, viewGroup, false));
        }

        public void q(View.OnClickListener onClickListener) {
            this.f69759c = onClickListener;
        }

        public void r(List<String> list, Set<String> set) {
            if (list == null || set == null) {
                return;
            }
            this.f69757a.clear();
            this.f69757a.addAll(list);
            this.f69758b = set;
            notifyDataSetChanged();
        }
    }

    public interface c {
    }

    public TPFunctionRateCardView(@NonNull Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D0(View view) {
        j70.k kVar = this.f69743g;
        if (kVar != null) {
            kVar.a(this.I, "star");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E0(View view) {
        g1(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F0(View view) {
        g1(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G0(View view) {
        g1(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I0(View view) {
        g1(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J0(View view) {
        g1(5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L0(View view) {
        h1((this.f69746o == 5 && this.f69744i && this.f69739c.contains("Other")) || (this.f69746o != 5 && this.f69745k && this.f69741e.contains("Other")));
        this.f69752w.setEnabled(s0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U0(View view) {
        j70.k kVar = this.f69743g;
        if (kVar != null) {
            int i11 = this.f69746o;
            kVar.b(this.I, "star", i11, null, i11 == 5 ? this.f69739c : this.f69741e, getUserSuggestion());
            a0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Y0(TextView textView, int i11, KeyEvent keyEvent) {
        if (6 != i11) {
            return false;
        }
        a0();
        return false;
    }

    private void a0() {
        InputMethodManager inputMethodManager = getInputMethodManager();
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e1(NestedScrollView nestedScrollView, boolean z11) {
        nestedScrollView.scrollTo(0, z11 ? this.H.getTop() : this.H.getBottom());
    }

    private void g1(int i11) {
        setUserRatePoint(i11);
        this.f69753x.setVisibility(0);
        this.f69752w.setVisibility(0);
        this.f69752w.setEnabled(s0());
        q1();
        if (this.P) {
            n1(true);
            this.P = false;
        }
    }

    private InputMethodManager getInputMethodManager() {
        return (InputMethodManager) getContext().getSystemService("input_method");
    }

    @Nullable
    private String getUserSuggestion() {
        int i11 = this.f69746o;
        if (i11 == 5 && this.f69744i) {
            return this.L;
        }
        if (i11 == 5 || !this.f69745k) {
            return null;
        }
        return this.M;
    }

    private void h1(boolean z11) {
        if (!z11) {
            a0();
            this.f69750s.setVisibility(8);
            this.f69751v.setVisibility(8);
            return;
        }
        this.f69750s.setVisibility(0);
        this.f69751v.setVisibility(0);
        if (this.f69746o == 5) {
            this.f69751v.setHint(this.A.getSatisfiedContent().getPlaceHolder());
            this.f69751v.setText(this.L);
        } else {
            this.f69751v.setHint(this.A.getUnsatisfiedContent().getPlaceHolder());
            this.f69751v.setText(this.M);
        }
        n1(false);
    }

    private void i0(View view) {
        ImageView imageView = (ImageView) view.findViewById(a70.c.rate_close_btn);
        this.f69747p = imageView;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69836a.D0(view2);
            }
        });
        this.f69748q = (TextView) view.findViewById(a70.c.rate_title_text);
        this.f69749r = (TextView) view.findViewById(a70.c.rate_subtitle_text);
        this.f69750s = view.findViewById(a70.c.suggestions_card);
        this.f69751v = (EditText) view.findViewById(a70.c.suggestions_text);
        this.f69752w = (Button) view.findViewById(a70.c.rate_submit_btn);
        this.f69753x = (ConstraintLayout) view.findViewById(a70.c.rate_detail_card);
        this.f69754y = (TextView) view.findViewById(a70.c.rate_satisfied);
        this.f69755z = (TextView) view.findViewById(a70.c.rate_dissatisfied);
        this.B = (TextView) view.findViewById(a70.c.error_text);
        ImageView imageView2 = (ImageView) view.findViewById(a70.c.rate_star_1);
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69837a.E0(view2);
            }
        });
        this.f69737a.add(imageView2);
        ImageView imageView3 = (ImageView) view.findViewById(a70.c.rate_star_2);
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69838a.F0(view2);
            }
        });
        this.f69737a.add(imageView3);
        ImageView imageView4 = (ImageView) view.findViewById(a70.c.rate_star_3);
        imageView4.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69839a.G0(view2);
            }
        });
        this.f69737a.add(imageView4);
        ImageView imageView5 = (ImageView) view.findViewById(a70.c.rate_star_4);
        imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69840a.I0(view2);
            }
        });
        this.f69737a.add(imageView5);
        ImageView imageView6 = (ImageView) view.findViewById(a70.c.rate_star_5);
        imageView6.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69841a.J0(view2);
            }
        });
        this.f69737a.add(imageView6);
        b bVar = new b();
        this.f69742f = bVar;
        bVar.q(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69842a.L0(view2);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(a70.c.rate_parts_rv);
        recyclerView.setAdapter(this.f69742f);
        recyclerView.setLayoutManager(new FlexboxLayoutManager(getContext()));
        this.f69752w.setEnabled(false);
        this.f69752w.setOnClickListener(new View.OnClickListener() { // from class: com.tplink.libtpinappmessaging.view.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f69843a.U0(view2);
            }
        });
        this.f69751v.addTextChangedListener(new a());
        this.f69751v.setImeActionLabel(getContext().getString(a70.e.submit), 6);
        this.f69751v.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.tplink.libtpinappmessaging.view.r
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i11, KeyEvent keyEvent) {
                return this.f69844a.Y0(textView, i11, keyEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j1(int i11) {
        if (i11 <= 500) {
            this.B.setVisibility(8);
            this.f69750s.setBackgroundResource(a70.b.iac_shape_rect_gray_dark_alpha_24);
        } else {
            this.B.setText(getContext().getString(a70.e.character_limit_exceeded, Integer.valueOf(i11), 500));
            this.B.setVisibility(0);
            this.f69750s.setBackgroundResource(a70.b.tpds_shape_rect_error);
        }
    }

    private boolean n0() {
        return TextUtils.isEmpty(this.M) || this.M.length() <= 500;
    }

    private void n1(final boolean z11) {
        View view = this.H;
        if (view != null) {
            try {
                final NestedScrollView nestedScrollView = (NestedScrollView) view.getParent().getParent();
                nestedScrollView.post(new Runnable() { // from class: com.tplink.libtpinappmessaging.view.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f69845a.e1(nestedScrollView, z11);
                    }
                });
            } catch (Exception unused) {
            }
        }
    }

    private void p1() {
        if (this.A.getUnsatisfiedContent() == null || this.f69740d.isEmpty()) {
            this.f69753x.setVisibility(8);
            return;
        }
        this.f69753x.setVisibility(0);
        this.f69749r.setText(this.A.getUnsatisfiedContent().getSubTitle());
        this.f69742f.r(this.f69740d, this.f69741e);
        if (!this.f69741e.contains("Other")) {
            this.f69751v.setVisibility(8);
            this.f69750s.setVisibility(8);
        } else {
            this.f69751v.setVisibility(0);
            this.f69750s.setVisibility(0);
            this.f69751v.setHint(this.A.getUnsatisfiedContent().getPlaceHolder());
            this.f69751v.setText(this.M);
        }
    }

    private void q1() {
        if (this.f69746o == 5) {
            w1();
        } else {
            p1();
        }
    }

    private boolean r0() {
        return TextUtils.isEmpty(this.L) || this.L.length() <= 500;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s0() {
        if (this.f69746o == 5) {
            return r0();
        }
        if (this.f69740d.isEmpty()) {
            return true;
        }
        if (this.f69741e.isEmpty()) {
            return false;
        }
        if (this.f69741e.contains("Other")) {
            return n0();
        }
        return true;
    }

    private void setUserRatePoint(int i11) {
        this.f69746o = i11;
        int i12 = 0;
        while (i12 < this.f69737a.size()) {
            this.f69737a.get(i12).setImageResource(i12 < this.f69746o ? a70.b.iac_svg_star_selected : a70.b.iac_svg_star_unselected);
            i12++;
        }
    }

    private void w1() {
        if (this.A.getSatisfiedContent() == null || this.f69738b.isEmpty()) {
            this.f69753x.setVisibility(8);
            return;
        }
        this.f69753x.setVisibility(0);
        this.f69749r.setText(this.A.getSatisfiedContent().getSubTitle());
        this.f69742f.r(this.f69738b, this.f69739c);
        if (!this.f69739c.contains("Other")) {
            this.f69751v.setVisibility(8);
            this.f69750s.setVisibility(8);
        } else {
            this.f69751v.setVisibility(0);
            this.f69750s.setVisibility(0);
            this.f69751v.setHint(this.A.getSatisfiedContent().getPlaceHolder());
            this.f69751v.setText(this.L);
        }
    }

    public int getUserRate() {
        return this.f69746o;
    }

    public List<String> getUserRateItems() {
        ArrayList arrayList = new ArrayList();
        if (this.f69746o == 5) {
            arrayList.addAll(this.f69739c);
        } else {
            arrayList.addAll(this.f69741e);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    public void setCloseIcon(int i11) {
        this.f69747p.setImageResource(i11);
    }

    public void setDissatisfiedDescriptionText(@StringRes int i11) {
        this.f69755z.setText(i11);
    }

    public void setDissatisfiedStrList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f69740d.clear();
        this.f69740d.addAll(list);
    }

    public void setParentView(View view) {
        this.H = view;
    }

    public void setRatingContext(RatingContext ratingContext, String str) {
        if (ratingContext == null) {
            return;
        }
        this.I = str;
        this.A = ratingContext;
        this.f69748q.setText(ratingContext.getTitle());
        this.f69754y.setText(ratingContext.getSatisfiedContent().getUserAttitude());
        this.f69755z.setText(ratingContext.getUnsatisfiedContent().getUserAttitude());
        setSatisfiedStrList(ratingContext.getSatisfiedContent().getRatingOptions());
        setDissatisfiedStrList(ratingContext.getUnsatisfiedContent().getRatingOptions());
        this.f69744i = ratingContext.getSatisfiedContent().isEnableCustomEditing();
        this.f69745k = ratingContext.getUnsatisfiedContent().isEnableCustomEditing();
    }

    public void setRatingSubmitListener(j70.k kVar) {
        this.f69743g = kVar;
    }

    public void setSatisfiedDescriptionText(@StringRes int i11) {
        this.f69754y.setText(i11);
    }

    public void setSatisfiedStrList(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f69738b.clear();
        this.f69738b.addAll(list);
    }

    public void setSubTitleText(@StringRes int i11) {
        this.f69749r.setText(i11);
    }

    public void setSubmitButtonText(@StringRes int i11) {
        this.f69752w.setText(i11);
    }

    public void setSuggestionHintText(@StringRes int i11) {
        this.f69751v.setHint(i11);
    }

    public void setTitleText(@StringRes int i11) {
        this.f69748q.setText(i11);
    }

    public TPFunctionRateCardView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TPFunctionRateCardView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f69737a = new ArrayList();
        this.f69738b = new ArrayList();
        this.f69739c = new HashSet();
        this.f69740d = new ArrayList();
        this.f69741e = new HashSet();
        this.L = null;
        this.M = null;
        this.P = true;
        i0(LayoutInflater.from(context).inflate(a70.d.iac_layout_function_rate, this));
    }

    public void setOnRateChangedListener(c cVar) {
    }

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TPFunctionRateCardView.this.f69746o == 5) {
                TPFunctionRateCardView.this.L = editable.toString();
            } else {
                TPFunctionRateCardView.this.M = editable.toString();
            }
            TPFunctionRateCardView.this.j1(editable.toString().length());
            TPFunctionRateCardView.this.f69752w.setEnabled(TPFunctionRateCardView.this.s0());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
