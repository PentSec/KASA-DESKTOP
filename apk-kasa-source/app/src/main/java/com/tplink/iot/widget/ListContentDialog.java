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
public class ListContentDialog extends AlertDialog {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f62628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f62629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f62630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f62631d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<String> f62632e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f62633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f62634g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CharSequence f62635i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f62636k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private CharSequence f62637o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f62638p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f62639q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private e f62640r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private d f62641s;

    public static class Builder extends AlertDialog.Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ListContentDialog f62642a;

        public Builder(@NonNull Context context) {
            super(context);
            this.f62642a = null;
            this.f62642a = new ListContentDialog(context);
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ListContentDialog create() {
            return this.f62642a;
        }

        public Builder b(CharSequence charSequence) {
            return c(charSequence, 0);
        }

        public Builder c(CharSequence charSequence, int i11) {
            this.f62642a.f62637o = charSequence;
            if (i11 > 0) {
                this.f62642a.f62638p = i11;
            }
            return this;
        }

        public Builder d(List<?> list) {
            try {
                this.f62642a.f62632e = list;
            } catch (ClassCastException e11) {
                e11.printStackTrace();
                qb0.a.d(getClass().getSimpleName(), "data list must be a string vector");
            }
            return this;
        }

        public Builder e(@Nullable CharSequence charSequence) {
            this.f62642a.f62634g = charSequence;
            return this;
        }

        public Builder f(d dVar) {
            this.f62642a.f62641s = dVar;
            return this;
        }

        public Builder g(e eVar) {
            this.f62642a.f62640r = eVar;
            return this;
        }

        public Builder h(@Nullable CharSequence charSequence) {
            this.f62642a.f62635i = charSequence;
            return this;
        }

        @Override // androidx.appcompat.app.AlertDialog.Builder
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public Builder setTitle(@Nullable CharSequence charSequence) {
            this.f62642a.f62633f = charSequence;
            return this;
        }
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ListContentDialog.this.dismiss();
            if (ListContentDialog.this.f62640r != null) {
                ListContentDialog.this.f62640r.dismiss();
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ListContentDialog.this.dismiss();
            if (ListContentDialog.this.f62641s != null) {
                ListContentDialog.this.f62641s.dismiss();
            }
        }
    }

    private class c extends RecyclerView.Adapter {

        class a extends RecyclerView.ViewHolder {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public DialogPointTextView f62646a;

            public a(View view) {
                super(view);
                this.f62646a = (DialogPointTextView) view.findViewById(R.id.item_text);
            }
        }

        private c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (ListContentDialog.this.f62632e == null) {
                return 0;
            }
            return ListContentDialog.this.f62632e.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
            a aVar = (a) viewHolder;
            if (i11 < 0 || i11 >= ListContentDialog.this.f62632e.size()) {
                return;
            }
            aVar.f62646a.setContent((String) ListContentDialog.this.f62632e.get(i11));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
            return new a(LayoutInflater.from(ListContentDialog.this.getContext()).inflate(R.layout.layout_list_content_item, viewGroup, false));
        }

        /* synthetic */ c(ListContentDialog listContentDialog, a aVar) {
            this();
        }
    }

    public interface d {
        void dismiss();
    }

    public interface e {
        void dismiss();
    }

    protected ListContentDialog(@NonNull Context context) {
        super(context, R.style.TPDialog);
        this.f62632e = null;
        m(context);
    }

    public static int l(Context context, float f11) {
        return Math.round(TypedValue.applyDimension(1, f11, context.getResources().getDisplayMetrics()));
    }

    private void m(Context context) {
        this.f62636k = -1;
        this.f62638p = -1;
        this.f62639q = l(context, 184.0f);
    }

    private void n(ListContentDialog listContentDialog) {
        if (TextUtils.isEmpty(this.f62633f)) {
            listContentDialog.f62628a.setVisibility(8);
        } else {
            listContentDialog.f62628a.setVisibility(0);
            listContentDialog.f62628a.setText(this.f62633f);
            int i11 = this.f62636k;
            if (i11 > 0) {
                listContentDialog.f62628a.setTextColor(i11);
            }
        }
        if (TextUtils.isEmpty(this.f62637o)) {
            listContentDialog.f62629b.setVisibility(8);
        } else {
            listContentDialog.f62629b.setVisibility(0);
            listContentDialog.f62629b.setText(this.f62637o);
            int i12 = this.f62638p;
            if (i12 > 0) {
                listContentDialog.f62629b.setTextColor(i12);
            }
        }
        listContentDialog.f62631d.setText(this.f62634g);
        listContentDialog.f62630c.setText(this.f62635i);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.layout_content_list_dialog);
        this.f62628a = (TextView) findViewById(R.id.title);
        this.f62629b = (TextView) findViewById(R.id.content);
        this.f62631d = (TextView) findViewById(R.id.cancel);
        this.f62630c = (TextView) findViewById(R.id.f64067ok);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setItemAnimator(new DefaultItemAnimator());
        c cVar = new c(this, null);
        recyclerView.setAdapter(cVar);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        this.f62630c.setOnClickListener(new a());
        this.f62631d.setOnClickListener(new b());
        int iL = 0;
        for (int i11 = 0; i11 < cVar.getItemCount(); i11++) {
            iL += l(getContext(), 40.0f);
        }
        if (iL > this.f62639q) {
            ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
            layoutParams.height = this.f62639q;
            recyclerView.setLayoutParams(layoutParams);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        n(this);
    }
}
