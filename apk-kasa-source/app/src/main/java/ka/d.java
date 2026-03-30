package ka;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tplink.hellotp.features.clientlist.view.ClientItemView;
import com.tplink.hellotp.features.clientlist.view.ClientViewModel;
import java.util.List;
import u7.j;

/* JADX INFO: compiled from: ClientListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f80713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ClientViewModel> f80714b;

    public d(Context context, List<ClientViewModel> list) {
        this.f80713a = context;
        this.f80714b = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ClientViewModel getItem(int i11) {
        return this.f80714b.get(i11);
    }

    public void b(List<ClientViewModel> list) {
        this.f80714b = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ClientViewModel> list = this.f80714b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        ClientViewModel clientViewModel = this.f80714b.get(i11);
        if (view == null) {
            view = ((LayoutInflater) this.f80713a.getSystemService("layout_inflater")).inflate(j.view_client_list_item, viewGroup, false);
        }
        ((ClientItemView) view).a(clientViewModel);
        return view;
    }
}
