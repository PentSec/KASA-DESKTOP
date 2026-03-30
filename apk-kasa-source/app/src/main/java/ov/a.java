package ov;

import com.tplink.cloud.bean.push.NotificationMsgBean;
import com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MsgGroupTypeItem.java */
/* JADX INFO: loaded from: classes5.dex */
public class a implements BaseExpandableRecyclerViewAdapter.f<NotificationMsgBean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f86077a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f86078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<NotificationMsgBean> f86079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f86080d;

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.f
    public boolean a() {
        return e() == 2;
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NotificationMsgBean getChildAt(int i11) {
        if (getChildCount() <= 1 || i11 >= getChildCount()) {
            return null;
        }
        return this.f86079c.get(i11);
    }

    public String c() {
        return this.f86078b;
    }

    public String d() {
        return this.f86080d;
    }

    public int e() {
        List<NotificationMsgBean> list = this.f86079c;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        return this.f86079c.size() == 1 ? 1 : 2;
    }

    public List<NotificationMsgBean> f() {
        return this.f86079c;
    }

    public boolean g() {
        List<NotificationMsgBean> list = this.f86079c;
        if (list == null || list.isEmpty()) {
            return true;
        }
        Iterator<NotificationMsgBean> it = this.f86079c.iterator();
        while (it.hasNext()) {
            if (!it.next().isReadFlag()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.tplink.iot.adapter.home.expandable.BaseExpandableRecyclerViewAdapter.f
    public int getChildCount() {
        List<NotificationMsgBean> list = this.f86079c;
        if (list == null || list.size() <= 1) {
            return 0;
        }
        return this.f86079c.size();
    }
}
