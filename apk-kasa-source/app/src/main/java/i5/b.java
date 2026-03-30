package i5;

import android.content.Context;
import android.graphics.LightingColorFilter;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import h5.g;
import java.util.List;

/* JADX INFO: compiled from: GridAdapter.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<MenuItem> f77820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LayoutInflater f77821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f77822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @StyleRes
    private int f77823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @StyleRes
    private int f77824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f77825f;

    public b(Context context, List<MenuItem> list, boolean z11, @StyleRes int i11, @StyleRes int i12, int i13) {
        this.f77820a = list;
        this.f77822c = z11;
        this.f77821b = LayoutInflater.from(context);
        this.f77823d = i11;
        this.f77824e = i12;
        this.f77825f = i13;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public MenuItem getItem(int i11) {
        return this.f77820a.get(i11);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f77820a.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return getItem(i11).getItemId();
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        c cVar;
        MenuItem item = getItem(i11);
        if (view == null) {
            view = this.f77821b.inflate(this.f77822c ? g.bottom_sheet_grid_item : g.bottom_sheet_list_item, viewGroup, false);
            cVar = new c(view);
            cVar.f77826a.setTextAppearance(this.f77822c ? this.f77824e : this.f77823d);
        } else {
            cVar = (c) view.getTag();
        }
        Drawable icon = item.getIcon();
        if (this.f77825f != Integer.MIN_VALUE && icon != null) {
            icon = icon.mutate();
            icon.setColorFilter(new LightingColorFilter(ViewCompat.MEASURED_STATE_MASK, this.f77825f));
        }
        cVar.f77827b.setImageDrawable(icon);
        cVar.f77827b.setVisibility(icon == null ? 8 : 0);
        cVar.f77826a.setText(item.getTitle());
        return view;
    }
}
