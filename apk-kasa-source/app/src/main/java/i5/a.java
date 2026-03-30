package i5;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.core.content.ContextCompat;
import h5.g;
import java.util.List;

/* JADX INFO: compiled from: AppAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<C0523a> f77812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f77813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f77815d;

    /* JADX INFO: renamed from: i5.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppAdapter.java */
    public static class C0523a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f77816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f77817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f77818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Drawable f77819d;
    }

    public a(Context context, List<C0523a> list, boolean z11) {
        this.f77812a = list;
        this.f77813b = LayoutInflater.from(context);
        this.f77814c = ContextCompat.getColor(context, h5.c.black_85);
        this.f77815d = z11 ? g.bottom_sheet_grid_item : g.bottom_sheet_list_item;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0523a getItem(int i11) {
        return this.f77812a.get(i11);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f77812a.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        c cVar;
        C0523a item = getItem(i11);
        if (view == null) {
            view = this.f77813b.inflate(this.f77815d, viewGroup, false);
            cVar = new c(view);
            cVar.f77826a.setTextColor(this.f77814c);
        } else {
            cVar = (c) view.getTag();
        }
        cVar.f77827b.setImageDrawable(item.f77819d);
        cVar.f77826a.setText(item.f77816a);
        return view;
    }
}
