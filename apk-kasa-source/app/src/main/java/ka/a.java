package ka;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.tplink.hellotp.features.clientlist.AbstractClientItemView;
import java.util.List;
import ka.b;

/* JADX INFO: compiled from: AbstractClientListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<VM extends b> extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f80709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected List<VM> f80710b;

    public a(int i11, List<VM> list) {
        this.f80709a = i11;
        this.f80710b = list;
    }

    public void a(List<VM> list) {
        this.f80710b = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<VM> list = this.f80710b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f80710b.get(i11);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        VM vm2 = this.f80710b.get(i11);
        if (view == null) {
            view = ((LayoutInflater) viewGroup.getContext().getSystemService("layout_inflater")).inflate(this.f80709a, viewGroup, false);
        }
        ((AbstractClientItemView) view).a(vm2);
        return view;
    }
}
