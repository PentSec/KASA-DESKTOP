package um;

import android.widget.BaseAdapter;
import com.tplink.hellotp.util.r;
import java.util.List;

/* JADX INFO: compiled from: TPListAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T> extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<T> f90940a;

    public c(List<T> list) {
        a(list);
    }

    public void a(List<T> list) {
        r.f("TPListAdapter", "updating device list data");
        this.f90940a = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f90940a.size();
    }

    @Override // android.widget.Adapter
    public T getItem(int i11) {
        return this.f90940a.get(i11);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }
}
