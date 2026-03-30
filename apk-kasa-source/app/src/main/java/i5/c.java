package i5;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import h5.f;

/* JADX INFO: compiled from: ViewHolder.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f77826a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ImageView f77827b;

    public c(View view) {
        this.f77826a = (TextView) view.findViewById(f.title);
        this.f77827b = (ImageView) view.findViewById(f.icon);
        view.setTag(this);
    }
}
