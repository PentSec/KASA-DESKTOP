package hp;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.tplink.iot.Utils.w0;
import com.tplink.iot.adapter.deviceshare.RecordUserBean;
import com.tplink.kasa_android.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DeviceShareAutoCompleteAdapter.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends BaseAdapter implements Filterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f77482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HashMap<String, RecordUserBean> f77483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f77484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<RecordUserBean> f77485d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f77486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Context f77487f;

    /* JADX INFO: compiled from: DeviceShareAutoCompleteAdapter.java */
    private class b extends Filter {
        private b() {
        }

        @Override // android.widget.Filter
        protected Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (charSequence == null || charSequence.length() == 0) {
                a.this.f77486e = "";
                filterResults.values = new ArrayList();
                filterResults.count = 0;
            } else {
                a.this.f77486e = charSequence.toString();
                String string = charSequence.toString();
                ArrayList arrayList = new ArrayList();
                int iIndexOf = string.indexOf("@");
                if (iIndexOf == -1) {
                    for (Map.Entry entry : a.this.f77483b.entrySet()) {
                        if (((String) entry.getKey()).contains(string)) {
                            arrayList.add((RecordUserBean) entry.getValue());
                        }
                    }
                } else if (iIndexOf != 0) {
                    int size = a.this.f77484c.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        String str = (String) a.this.f77484c.get(i11);
                        if (str != null) {
                            String strSubstring = string.substring(0, iIndexOf);
                            String strSubstring2 = string.substring(iIndexOf);
                            if (!str.equals(strSubstring2) && str.startsWith(strSubstring2)) {
                                arrayList.add(new RecordUserBean(strSubstring + str));
                            }
                        }
                    }
                }
                filterResults.values = arrayList;
                filterResults.count = arrayList.size();
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        protected void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            a.this.f77485d = (List) filterResults.values;
            if (filterResults.count > 0) {
                a.this.notifyDataSetChanged();
            } else {
                a.this.notifyDataSetInvalidated();
            }
        }
    }

    /* JADX INFO: compiled from: DeviceShareAutoCompleteAdapter.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public TextView f77489a;

        c() {
        }
    }

    public a(Context context, List<RecordUserBean> list, List<String> list2) {
        this.f77484c = new ArrayList();
        this.f77483b = f(list);
        if (list2 != null) {
            this.f77484c = new ArrayList(list2);
        }
        this.f77487f = context;
    }

    private String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iIndexOf = str.indexOf("@");
        return iIndexOf == -1 ? str : iIndexOf == 0 ? "" : str.substring(0, iIndexOf);
    }

    private HashMap<String, RecordUserBean> f(List<RecordUserBean> list) {
        HashMap<String, RecordUserBean> map = new HashMap<>();
        for (RecordUserBean recordUserBean : list) {
            String strE = e(recordUserBean.getCloudUserName());
            if (!TextUtils.isEmpty(strE)) {
                map.put(strE, recordUserBean);
            }
        }
        return map;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<RecordUserBean> list = this.f77485d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        if (this.f77482a == null) {
            this.f77482a = new b();
        }
        return this.f77482a;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f77485d.get(i11);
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
            viewInflate = LayoutInflater.from(this.f77487f).inflate(R.layout.layout_device_share_complete_adapter, (ViewGroup) null);
            cVar.f77489a = (TextView) viewInflate.findViewById(R.id.text1);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = view;
            cVar = (c) view.getTag();
        }
        if (TextUtils.isEmpty(this.f77486e)) {
            cVar.f77489a.setText(this.f77485d.get(i11).getCloudUserName());
        } else {
            w0.d(cVar.f77489a, this.f77485d.get(i11).getCloudUserName(), this.f77486e, ContextCompat.getColor(this.f77487f, R.color.common_iot_main_blue));
        }
        return viewInflate;
    }
}
