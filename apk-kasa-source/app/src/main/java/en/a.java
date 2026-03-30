package en;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import u7.i;

/* JADX INFO: compiled from: ItemClickSupport.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RecyclerView f75281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f75282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f75283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f75284d = new ViewOnClickListenerC0471a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private View.OnLongClickListener f75285e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private RecyclerView.OnChildAttachStateChangeListener f75286f = new c();

    /* JADX INFO: renamed from: en.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ItemClickSupport.java */
    class ViewOnClickListenerC0471a implements View.OnClickListener {
        ViewOnClickListenerC0471a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (a.this.f75282b != null) {
                a.this.f75282b.W9(a.this.f75281a, a.this.f75281a.getChildViewHolder(view).getAdapterPosition(), view);
            }
        }
    }

    /* JADX INFO: compiled from: ItemClickSupport.java */
    class b implements View.OnLongClickListener {
        b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (a.this.f75283c == null) {
                return false;
            }
            return a.this.f75283c.r6(a.this.f75281a, a.this.f75281a.getChildViewHolder(view).getAdapterPosition(), view);
        }
    }

    /* JADX INFO: compiled from: ItemClickSupport.java */
    public interface d {
        void W9(RecyclerView recyclerView, int i11, View view);
    }

    /* JADX INFO: compiled from: ItemClickSupport.java */
    public interface e {
        boolean r6(RecyclerView recyclerView, int i11, View view);
    }

    private a(RecyclerView recyclerView) {
        this.f75281a = recyclerView;
        recyclerView.setTag(i.item_click_support, this);
        recyclerView.addOnChildAttachStateChangeListener(this.f75286f);
    }

    public static a f(RecyclerView recyclerView) {
        a aVar = (a) recyclerView.getTag(i.item_click_support);
        return aVar == null ? new a(recyclerView) : aVar;
    }

    public a g(d dVar) {
        this.f75282b = dVar;
        return this;
    }

    public a h(e eVar) {
        this.f75283c = eVar;
        return this;
    }

    /* JADX INFO: compiled from: ItemClickSupport.java */
    class c implements RecyclerView.OnChildAttachStateChangeListener {
        c() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(View view) {
            if (a.this.f75282b != null) {
                view.setOnClickListener(a.this.f75284d);
            }
            if (a.this.f75283c != null) {
                view.setOnLongClickListener(a.this.f75285e);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(View view) {
        }
    }
}
