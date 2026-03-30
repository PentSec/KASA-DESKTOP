package com.tplink.hellotp.features.activitycenterold.list.index;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.adapter.SimpleSectionedRecyclerViewAdapter;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class SectionedNotificationListAdapter extends SimpleSectionedRecyclerViewAdapter {

    public static class a extends SimpleSectionedRecyclerViewAdapter.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Date f11832d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f11833e;

        public a(int i11, CharSequence charSequence, Date date) {
            super(i11, charSequence);
            this.f11833e = false;
            this.f11832d = date;
        }

        public Date d() {
            return this.f11832d;
        }

        public boolean e() {
            return this.f11833e;
        }

        public void f(boolean z11) {
            this.f11833e = z11;
        }
    }

    public SectionedNotificationListAdapter(Context context, int i11, int i12, RecyclerView.Adapter adapter) {
        super(context, i11, i12, adapter);
    }
}
