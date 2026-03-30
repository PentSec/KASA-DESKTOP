package yd0;

import android.content.Context;
import android.graphics.drawable.StateListDrawable;
import android.os.AsyncTask;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.tplink.hellotp.features.device.DeviceImageResolver;
import com.tplink.hellotp.ui.CircularImageView;
import com.tplink.smarthome.model.PortraitManager;
import java.util.ArrayList;
import java.util.List;
import u7.f;
import u7.j;
import x7.i;

/* JADX INFO: compiled from: PortraitAdapter.java */
/* JADX INFO: loaded from: classes6.dex */
public class a extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f93262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<b> f93263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f93264c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f93265d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f93266e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private pb.a f93267f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceImageResolver f93268g;

    /* JADX INFO: renamed from: yd0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PortraitAdapter.java */
    class AsyncTaskC0813a extends AsyncTask<Void, Void, StateListDrawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f93269a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ImageView f93270b;

        AsyncTaskC0813a(b bVar, ImageView imageView) {
            this.f93269a = bVar;
            this.f93270b = imageView;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public StateListDrawable doInBackground(Void... voidArr) {
            return a.this.f93268g.q(this.f93269a.f93272a);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(StateListDrawable stateListDrawable) {
            if (stateListDrawable != null) {
                this.f93270b.setImageDrawable(stateListDrawable);
            }
        }
    }

    /* JADX INFO: compiled from: PortraitAdapter.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f93272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f93273b;
    }

    /* JADX INFO: compiled from: PortraitAdapter.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ImageView f93274a;

        c() {
        }
    }

    public a(Context context, List<b> list, int i11) {
        new ArrayList();
        this.f93262a = context;
        this.f93263b = list;
        this.f93264c = i11;
        this.f93265d = j.grid_portrait;
        this.f93266e = j.grid_portrait_circle;
        this.f93267f = (pb.a) i.u().h().get(pb.a.class);
        this.f93268g = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context);
    }

    private void c(b bVar, ImageView imageView) {
        if (!bVar.f93273b) {
            new AsyncTaskC0813a(bVar, imageView).execute(new Void[0]);
            return;
        }
        StateListDrawable stateListDrawableB = this.f93267f.b(this.f93262a, bVar.f93272a);
        if (stateListDrawableB != null) {
            imageView.setImageDrawable(stateListDrawableB);
            return;
        }
        int iS = PortraitManager.s(this.f93262a, bVar.f93272a);
        if (iS != -1) {
            imageView.setImageResource(iS);
        }
    }

    public b b() {
        return this.f93263b.get(this.f93264c);
    }

    public void d(int i11) {
        if (i11 < 0 || i11 >= this.f93263b.size()) {
            return;
        }
        this.f93264c = i11;
        notifyDataSetChanged();
    }

    public void e(List<b> list, int i11) {
        this.f93263b = list;
        this.f93264c = i11;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<b> list = this.f93263b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i11) {
        return this.f93263b.get(i11);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i11) {
        return this.f93263b.get(i11).f93273b ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        View viewInflate;
        c cVar;
        b bVar = this.f93263b.get(i11);
        if (view == null) {
            cVar = new c();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f93262a);
            viewInflate = bVar.f93273b ? layoutInflaterFrom.inflate(this.f93265d, viewGroup, false) : layoutInflaterFrom.inflate(this.f93266e, viewGroup, false);
            cVar.f93274a = (ImageView) viewInflate.findViewById(u7.i.portrait);
            viewInflate.setTag(cVar);
        } else {
            viewInflate = view;
            cVar = (c) view.getTag();
        }
        c(bVar, cVar.f93274a);
        if (!bVar.f93273b) {
            CircularImageView circularImageView = (CircularImageView) cVar.f93274a;
            if (i11 == this.f93264c) {
                circularImageView.setBorderColor(this.f93262a.getResources().getColor(f.custom_icon_circle_selected));
                cVar.f93274a.setActivated(true);
            } else {
                circularImageView.setBorderColor(this.f93262a.getResources().getColor(f.off_white));
                cVar.f93274a.setActivated(false);
            }
        } else if (i11 == this.f93264c) {
            cVar.f93274a.setSelected(true);
        } else {
            cVar.f93274a.setSelected(false);
        }
        return viewInflate;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 2;
    }

    public a(Context context, List<b> list, int i11, int i12, int i13) {
        new ArrayList();
        this.f93262a = context;
        this.f93263b = list;
        this.f93264c = i11;
        this.f93265d = i12;
        this.f93266e = i13;
        this.f93267f = (pb.a) i.u().h().get(pb.a.class);
        this.f93268g = new DeviceImageResolver(PortraitManager.D(context), context.getResources(), context);
    }
}
