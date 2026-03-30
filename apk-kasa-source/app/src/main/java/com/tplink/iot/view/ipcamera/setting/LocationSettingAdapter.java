package com.tplink.iot.view.ipcamera.setting;

import a80.d;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.kasa_android.R;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class LocationSettingAdapter extends RecyclerView.Adapter<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f53453a = 23;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f53454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f53455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int[] f53456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean[] f53457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<d.c> f53458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private b f53459g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Activity f53460i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f53461k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f53462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f53463p;

    class a extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private View f53464a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private TextView f53465b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ImageView f53466c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ImageView f53467d;

        a(View view) {
            super(view);
            this.f53464a = view.findViewById(R.id.item_set_location_layout);
            this.f53465b = (TextView) view.findViewById(R.id.item_set_location_tv);
            this.f53466c = (ImageView) view.findViewById(R.id.item_set_location_iv);
            ImageView imageView = (ImageView) view.findViewById(R.id.item_delete_location_iv);
            this.f53467d = imageView;
            imageView.setOnClickListener(this);
            this.f53464a.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id2 = view.getId();
            int adapterPosition = getAdapterPosition();
            if (id2 == R.id.item_set_location_layout) {
                LocationSettingAdapter.this.x(adapterPosition);
            }
            if (LocationSettingAdapter.this.f53459g != null) {
                LocationSettingAdapter.this.f53459g.c(view, adapterPosition);
            }
        }
    }

    public interface b {
        void c(View view, int i11);
    }

    public class c implements y.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f53469b;

        public c(String str) {
            if (str == null) {
                throw new NullPointerException("Signature cannot be null!");
            }
            this.f53469b = str;
        }

        @Override // y.b
        public void b(MessageDigest messageDigest) {
            try {
                messageDigest.update(this.f53469b.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
        }

        @Override // y.b
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.f53469b.equals(((c) obj).f53469b);
        }

        @Override // y.b
        public int hashCode() {
            return this.f53469b.hashCode();
        }

        public String toString() {
            return "StringSignature{signature='" + this.f53469b + "'}";
        }
    }

    public LocationSettingAdapter(Activity activity, boolean z11) {
        int length = i3.f54413a.length;
        this.f53454b = length;
        this.f53458f = new ArrayList();
        this.f53462o = -1;
        this.f53460i = activity;
        this.f53463p = z11;
        int iMax = Math.max(23 <= length ? z11 ? length : 23 : length, 0);
        this.f53455c = new int[iMax];
        this.f53456d = new int[iMax];
        this.f53457e = new boolean[iMax];
        for (int i11 = 0; i11 < iMax; i11++) {
            this.f53455c[i11] = i3.f54413a[i11];
            this.f53456d[i11] = i3.f54414b[i11];
        }
        q();
    }

    private void q() {
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.f53457e;
            if (i11 >= zArr.length) {
                notifyDataSetChanged();
                return;
            } else {
                zArr[i11] = false;
                i11++;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f53455c.length + this.f53458f.size();
    }

    public String n(int i11) {
        return s(i11) ? this.f53458f.get(i11).b().replace(".png", "") : i3.b(this.f53460i, i11 - this.f53458f.size());
    }

    String o(int i11) {
        return s(i11) ? this.f53458f.get(i11).c() : "";
    }

    public int p() {
        int i11 = 0;
        while (true) {
            boolean[] zArr = this.f53457e;
            if (i11 >= zArr.length) {
                return -1;
            }
            if (zArr[i11]) {
                return i11;
            }
            i11++;
        }
    }

    public boolean r(int i11) {
        if (i11 >= getItemCount() || i11 < 0 || s(i11)) {
            return false;
        }
        return this.f53456d[i11 - this.f53458f.size()] == R.mipmap.baby;
    }

    public boolean s(int i11) {
        return i11 < this.f53458f.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(a aVar, int i11) {
        aVar.setIsRecyclable(false);
        if (i11 < this.f53458f.size()) {
            d.c cVar = this.f53458f.get(i11);
            com.bumptech.glide.request.g gVar = new com.bumptech.glide.request.g();
            gVar.s0(new g00.a()).n0(new c(String.valueOf(cVar.d())));
            com.bumptech.glide.c.t(this.f53460i).v(cVar.c()).d(gVar).I0(aVar.f53466c);
            aVar.f53466c.setSelected(this.f53457e[i11]);
            aVar.f53465b.setText(cVar.b().replace(".png", ""));
            aVar.f53467d.setVisibility(this.f53461k ? 0 : 8);
        } else {
            int size = i11 - this.f53458f.size();
            aVar.f53466c.setImageResource(this.f53456d[size]);
            aVar.f53466c.setSelected(this.f53457e[i11]);
            aVar.f53465b.setText(this.f53455c[size]);
            aVar.f53467d.setVisibility(8);
            if (this.f53462o == i11) {
                aVar.f53466c.setBackground(this.f53460i.getResources().getDrawable(R.drawable.location_icon_background));
            } else {
                aVar.f53466c.setBackgroundColor(this.f53460i.getResources().getColor(R.color.white));
            }
        }
        aVar.f53465b.setVisibility(this.f53463p ? 8 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(ViewGroup viewGroup, int i11) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_set_location, viewGroup, false));
    }

    public void v(b bVar) {
        this.f53459g = bVar;
    }

    public void w(boolean z11, String str) {
        if (!z11) {
            return;
        }
        i3.e(this.f53460i);
        int i11 = 0;
        while (true) {
            int[] iArr = this.f53455c;
            if (i11 >= iArr.length) {
                i3.d(this.f53460i);
                return;
            }
            if (str.equals(this.f53460i.getString(iArr[i11]))) {
                qb0.a.f("LocationSettingAdapter", "selected location index is: " + i11);
                x(i11);
            }
            i11++;
        }
    }

    public void x(int i11) {
        boolean[] zArr;
        int i12 = 0;
        while (true) {
            zArr = this.f53457e;
            if (i12 >= zArr.length) {
                i12 = 0;
                break;
            } else if (zArr[i12]) {
                break;
            } else {
                i12++;
            }
        }
        if (i11 < 0 || i11 >= zArr.length) {
            return;
        }
        zArr[i12] = false;
        zArr[i11] = true;
        this.f53462o = i11;
        notifyDataSetChanged();
    }
}
