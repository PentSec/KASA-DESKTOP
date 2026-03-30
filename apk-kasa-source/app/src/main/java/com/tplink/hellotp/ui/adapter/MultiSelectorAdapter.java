package com.tplink.hellotp.ui.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class MultiSelectorAdapter<T> extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected wn.a f22276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected List<T> f22277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected Context f22278d;

    public static class ViewHolder extends SimpleSwappingHolder {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private View.OnClickListener f22279f;

        class a implements View.OnClickListener {
            a() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViewHolder.n(ViewHolder.this);
                throw null;
            }
        }

        public ViewHolder(View view, wn.a aVar, a aVar2) {
            super(view, aVar);
            this.f22279f = new a();
            e(true);
            view.setOnClickListener(this.f22279f);
        }

        static /* synthetic */ a n(ViewHolder viewHolder) {
            viewHolder.getClass();
            return null;
        }
    }

    protected interface a {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22277c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(ViewHolder viewHolder, int i11) {
        this.f22276b.a(viewHolder, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new ViewHolder(LayoutInflater.from(this.f22278d).inflate(this.f22275a, viewGroup, false), this.f22276b, null);
    }
}
