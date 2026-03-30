package com.tplink.iot.widget;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ListContentLongDialog extends AlertDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f62649b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f62650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f62651d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f62652e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f62653f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f62654g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f62655i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62656k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f62657o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62658p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62659q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private e f62660r;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ListContentLongDialog f62661a;

        public Builder(@NonNull Context context) {
            super(context);
            this.f62661a = null;
            this.f62661a = new ListContentLongDialog(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListContentLongDialog create() {
            return this.f62661a;
        }

        public Builder b(CharSequence charSequence) {
            return c(charSequence, 0);
        }

        public Builder c(CharSequence charSequence, int i11) {
            this.f62661a.f62657o = charSequence;
            if (i11 > 0) {
                this.f62661a.f62658p = i11;
            }
            return this;
        }

        public Builder d(List<?> list) {
            try {
                this.f62661a.f62652e = list;
            } catch (ClassCastException e11) {
                e11.printStackTrace();
                qb0.a.d(getClass().getSimpleName(), "data list must be a string vector");
            }
            return this;
        }

        public Builder e(@Nullable CharSequence charSequence) {
            this.f62661a.f62654g = charSequence;
            return this;
        }

        public Builder f(e eVar) {
            this.f62661a.f62660r = eVar;
            return this;
        }

        public Builder g(@Nullable CharSequence charSequence) {
            this.f62661a.f62655i = charSequence;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(@Nullable CharSequence charSequence) {
            this.f62661a.f62653f = charSequence;
            return this;
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ListContentLongDialog.this.dismiss();
            if (ListContentLongDialog.this.f62660r != null) {
                ListContentLongDialog.this.f62660r.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ListContentLongDialog.this.dismiss();
            ListContentLongDialog.c(ListContentLongDialog.this);
        }
    }

    private class c extends RecyclerView.Adapter {

        class a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public DialogPointTextView f62665a;

            public a(View view) {
                super(view);
                this.f62665a = (DialogPointTextView) view.findViewById(R.id.item_text);
            }
        }

        private c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (ListContentLongDialog.this.f62652e == null) {
                return 0;
            }
            return ListContentLongDialog.this.f62652e.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
            a aVar = (a) viewHolder;
            if (i11 < 0 || i11 >= ListContentLongDialog.this.f62652e.size()) {
                return;
            }
            aVar.f62665a.setContent((String) ListContentLongDialog.this.f62652e.get(i11));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(ListContentLongDialog.this.getContext()).inflate(R.layout.layout_list_content_item, viewGroup, false));
        }

        /* synthetic */ c(ListContentLongDialog listContentLongDialog, a aVar) {
            this();
        }
    }

    public interface d {
    }

    public interface e {
        void dismiss();
    }

    protected ListContentLongDialog(@NonNull Context context) {
        super(context, R.style.TPDialog);
        this.f62652e = null;
        l(context);
    }

    static /* synthetic */ d c(ListContentLongDialog listContentLongDialog) {
        listContentLongDialog.getClass();
        return null;
    }

    public static int k(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics()));
    }

    private void l(Context context) {
        this.f62656k = -1;
        this.f62658p = -1;
        this.f62659q = k(context, 184.0f);
    }

    private void m(ListContentLongDialog listContentLongDialog) {
        if (TextUtils.isEmpty(this.f62653f)) {
            listContentLongDialog.f62648a.setVisibility(8);
        } else {
            listContentLongDialog.f62648a.setVisibility(0);
            listContentLongDialog.f62648a.setText(this.f62653f);
            int i11 = this.f62656k;
            if (i11 > 0) {
                listContentLongDialog.f62648a.setTextColor(i11);
            }
        }
        if (TextUtils.isEmpty(this.f62657o)) {
            listContentLongDialog.f62649b.setVisibility(8);
        } else {
            listContentLongDialog.f62649b.setVisibility(0);
            listContentLongDialog.f62649b.setText(this.f62657o);
            int i12 = this.f62658p;
            if (i12 > 0) {
                listContentLongDialog.f62649b.setTextColor(i12);
            }
        }
        listContentLongDialog.f62651d.setText(this.f62654g);
        listContentLongDialog.f62650c.setText(this.f62655i);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.layout_content_list_long_dialog);
        this.f62648a = (TextView) findViewById(R.id.title);
        this.f62649b = (TextView) findViewById(R.id.content);
        this.f62651d = (TextView) findViewById(R.id.cancel);
        this.f62650c = (TextView) findViewById(R.id.f64067ok);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        c cVar = new c(this, null);
        recyclerView.setAdapter(cVar);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.f62650c.setOnClickListener(new a());
        this.f62651d.setOnClickListener(new b());
        int iK = 0;
        for (int i11 = 0; i11 < cVar.getItemCount(); i11++) {
            iK += k(getContext(), 40.0f);
        }
        if (iK > this.f62659q) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = this.f62659q;
            recyclerView.setLayoutParams(layoutParams);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        m(this);
    }
}
