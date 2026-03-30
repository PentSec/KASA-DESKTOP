package n50;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import com.tplink.libtpcontrols.i;
import com.tplink.libtpcontrols.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TPAutoCompleteEmailAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f83182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f83183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f83184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<String> f83185d;

    /* JADX INFO: compiled from: TPAutoCompleteEmailAdapter.java */
    private class b extends Filter {
        private b() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (a.this.f83185d == null) {
                a.this.f83185d = new ArrayList(a.this.f83183b);
            }
            if (charSequence == null || charSequence.length() == 0) {
                ArrayList arrayList = a.this.f83185d;
                filterResults.values = arrayList;
                filterResults.count = arrayList.size();
            } else {
                String string = charSequence.toString();
                ArrayList arrayList2 = a.this.f83185d;
                int size = arrayList2.size();
                ArrayList arrayList3 = new ArrayList(size);
                int iIndexOf = string.indexOf("@");
                if (iIndexOf != 0) {
                    for (int i11 = 0; i11 < size; i11++) {
                        String str = (String) arrayList2.get(i11);
                        if (str != null) {
                            if (iIndexOf == -1) {
                                arrayList3.add(string + str);
                            } else {
                                String strSubstring = string.substring(0, iIndexOf);
                                String strSubstring2 = string.substring(iIndexOf);
                                if (!str.equals(strSubstring2) && str.startsWith(strSubstring2)) {
                                    arrayList3.add(strSubstring + str);
                                }
                            }
                        }
                    }
                }
                filterResults.values = arrayList3;
                filterResults.count = arrayList3.size();
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            a.this.f83183b = (List) filterResults.values;
            if (filterResults.count > 0) {
                a.this.notifyDataSetChanged();
            } else {
                a.this.notifyDataSetInvalidated();
            }
        }
    }

    /* JADX INFO: compiled from: TPAutoCompleteEmailAdapter.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f83187a;

        c() {
        }
    }

    public a(Context context, List<String> list) {
        this.f83183b = list;
        this.f83184c = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<String> list = this.f83183b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f83182a == null) {
            this.f83182a = new b();
        }
        return this.f83182a;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f83183b.get(i11);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View viewInflate;
        c cVar;
        if (view == null) {
            cVar = new c();
            viewInflate = LayoutInflater.from(this.f83184c).inflate(j.auto_complete_email_adapter, (ViewGroup) null);
            cVar.f83187a = (TextView) viewInflate.findViewById(i.text1);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = view;
            cVar = (c) view.getTag();
        }
        cVar.f83187a.setText(this.f83183b.get(i11));
        return viewInflate;
    }
}
