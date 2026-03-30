package com.kennyc.bottomsheet;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.MenuRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import com.kennyc.bottomsheet.CollapsingView;
import h5.g;
import h5.h;
import i5.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BottomSheet.java */
/* JADX INFO: loaded from: classes2.dex */
public class a extends Dialog implements AdapterView.OnItemClickListener, CollapsingView.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f9724i = "a";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f9725k = {h5.b.bottom_sheet_bg_color, h5.b.bottom_sheet_title_text_appearance, h5.b.bottom_sheet_list_text_appearance, h5.b.bottom_sheet_grid_text_appearance, h5.b.bottom_sheet_message_text_appearance, h5.b.bottom_sheet_message_title_text_appearance, h5.b.bottom_sheet_button_text_appearance, h5.b.bottom_sheet_item_icon_color, h5.b.bottom_sheet_grid_spacing, h5.b.bottom_sheet_grid_top_padding, h5.b.bottom_sheet_grid_bottom_padding, h5.b.bottom_sheet_selector, h5.b.bottom_sheet_column_count};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f9726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BaseAdapter f9727b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private GridView f9728c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CollapsingView f9729d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h5.a f9730e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9731f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Runnable f9732g;

    /* JADX INFO: renamed from: com.kennyc.bottomsheet.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheet.java */
    class RunnableC0177a implements Runnable {
        RunnableC0177a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f9731f = -4;
            a.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: BottomSheet.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f9731f = -1;
            a.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: BottomSheet.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f9731f = -2;
            a.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: BottomSheet.java */
    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a.this.f9731f = -3;
            a.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: BottomSheet.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @StyleRes
        int f9737a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f9738b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f9739c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f9740d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f9741e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        List<MenuItem> f9742f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Context f9743g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Resources f9744h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        h5.a f9745i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        List<a.C0523a> f9746j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Intent f9747k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @Nullable
        View f9748l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @Nullable
        Drawable f9749m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        String f9750n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        String f9751o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        String f9752p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        String f9753q;

        public e(Context context, @StyleRes int i11) {
            this.f9743g = context;
            this.f9737a = i11;
            this.f9744h = context.getResources();
        }

        public a a() {
            return new a(this.f9743g, this, null);
        }

        public e b(h5.a aVar) {
            this.f9745i = aVar;
            return this;
        }

        public e c(@Nullable Menu menu) {
            if (menu == null) {
                return this;
            }
            ArrayList arrayList = new ArrayList(menu.size());
            for (int i11 = 0; i11 < menu.size(); i11++) {
                arrayList.add(menu.getItem(i11));
            }
            return d(arrayList);
        }

        public e d(@Nullable List<MenuItem> list) {
            this.f9742f = list;
            return this;
        }

        public e e(@MenuRes int i11) {
            j5.a aVar = new j5.a(this.f9743g);
            new MenuInflater(this.f9743g).inflate(i11, aVar);
            return c(aVar);
        }

        public e f(@StringRes int i11) {
            return g(this.f9744h.getString(i11));
        }

        public e g(String str) {
            this.f9739c = str;
            return this;
        }
    }

    /* JADX INFO: compiled from: BottomSheet.java */
    private static class f {
        public static void a(@NonNull TextView textView, @StyleRes int i11) {
            textView.setTextAppearance(i11);
        }
    }

    /* synthetic */ a(Context context, e eVar, RunnableC0177a runnableC0177a) {
        this(context, eVar);
    }

    private boolean c() {
        List<a.C0523a> list;
        e eVar = this.f9726a;
        if (eVar != null) {
            List<MenuItem> list2 = eVar.f9742f;
            if ((list2 == null || list2.isEmpty()) && ((list = this.f9726a.f9746j) == null || list.isEmpty())) {
                e eVar2 = this.f9726a;
                if (eVar2.f9748l != null || !TextUtils.isEmpty(eVar2.f9750n)) {
                }
            }
            return true;
        }
        return false;
    }

    private int d(boolean z11) {
        e eVar = this.f9726a;
        List<MenuItem> list = eVar.f9742f;
        int size = list != null ? list.size() : eVar.f9746j.size();
        return this.f9726a.f9741e ? ((size >= 7 || size == 4) && z11) ? 4 : 3 : (!z11 || size < 6) ? 1 : 2;
    }

    private void e(TypedArray typedArray, boolean z11, int i11) {
        CollapsingView collapsingView = (CollapsingView) LayoutInflater.from(getContext()).inflate(g.bottom_sheet_layout, (ViewGroup) null);
        this.f9729d = collapsingView;
        collapsingView.setCollapseListener(this);
        this.f9729d.f(this.f9726a.f9740d);
        this.f9729d.findViewById(h5.f.container).setBackgroundColor(typedArray.getColor(0, -1));
        GridView gridView = (GridView) this.f9729d.findViewById(h5.f.grid);
        this.f9728c = gridView;
        gridView.setOnItemClickListener(this);
        TextView textView = (TextView) this.f9729d.findViewById(h5.f.title);
        boolean z12 = !TextUtils.isEmpty(this.f9726a.f9739c);
        if (z12) {
            textView.setText(this.f9726a.f9739c);
            textView.setVisibility(0);
            f.a(textView, typedArray.getResourceId(1, h.BottomSheet_Title_TextAppearance));
        } else {
            textView.setVisibility(8);
        }
        if (this.f9726a.f9741e) {
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(8, 0);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(9, 0);
            int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(10, 0);
            this.f9728c.setVerticalSpacing(dimensionPixelOffset);
            this.f9728c.setPadding(0, dimensionPixelOffset2, 0, dimensionPixelOffset3);
        } else {
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(h5.d.bottom_sheet_list_padding);
            this.f9728c.setPadding(0, z12 ? 0 : dimensionPixelSize, 0, dimensionPixelSize);
        }
        if (i11 <= 0 && (i11 = typedArray.getInteger(12, -1)) <= 0) {
            i11 = d(z11);
        }
        this.f9728c.setNumColumns(i11);
        this.f9728c.setSelector(typedArray.getResourceId(11, h5.e.bs_list_selector));
        setContentView(this.f9729d);
    }

    private void f(TypedArray typedArray) {
        int resourceId = typedArray.getResourceId(2, h.BottomSheet_ListItem_TextAppearance);
        int resourceId2 = typedArray.getResourceId(3, h.BottomSheet_GridItem_TextAppearance);
        int color = typedArray.getColor(7, Integer.MIN_VALUE);
        Context context = getContext();
        e eVar = this.f9726a;
        i5.b bVar = new i5.b(context, eVar.f9742f, eVar.f9741e, resourceId, resourceId2, color);
        this.f9727b = bVar;
        this.f9728c.setAdapter((ListAdapter) bVar);
    }

    private void g(TypedArray typedArray) {
        CollapsingView collapsingView = (CollapsingView) LayoutInflater.from(getContext()).inflate(g.bottom_sheet_message_layout, (ViewGroup) null);
        this.f9729d = collapsingView;
        collapsingView.setCollapseListener(this);
        this.f9729d.f(this.f9726a.f9740d);
        this.f9729d.findViewById(h5.f.container).setBackgroundColor(typedArray.getColor(0, -1));
        TextView textView = (TextView) this.f9729d.findViewById(h5.f.title);
        if ((TextUtils.isEmpty(this.f9726a.f9739c) && this.f9726a.f9749m == null) ? false : true) {
            textView.setText(this.f9726a.f9739c);
            textView.setVisibility(0);
            textView.setCompoundDrawablesWithIntrinsicBounds(this.f9726a.f9749m, (Drawable) null, (Drawable) null, (Drawable) null);
            f.a(textView, typedArray.getResourceId(5, h.BottomSheet_Message_Title_TextAppearance));
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) this.f9729d.findViewById(h5.f.message);
        textView2.setText(this.f9726a.f9750n);
        f.a(textView2, typedArray.getResourceId(4, h.BottomSheet_Message_TextAppearance));
        if (!TextUtils.isEmpty(this.f9726a.f9753q)) {
            Button button = (Button) this.f9729d.findViewById(h5.f.positive);
            button.setText(this.f9726a.f9753q);
            button.setVisibility(0);
            button.setOnClickListener(new b());
            f.a(button, typedArray.getResourceId(6, h.BottomSheet_Button_TextAppearance));
        }
        if (!TextUtils.isEmpty(this.f9726a.f9752p)) {
            Button button2 = (Button) this.f9729d.findViewById(h5.f.negative);
            button2.setText(this.f9726a.f9752p);
            button2.setVisibility(0);
            button2.setOnClickListener(new c());
            f.a(button2, typedArray.getResourceId(6, h.BottomSheet_Button_TextAppearance));
        }
        if (!TextUtils.isEmpty(this.f9726a.f9751o)) {
            Button button3 = (Button) this.f9729d.findViewById(h5.f.neutral);
            button3.setText(this.f9726a.f9751o);
            button3.setVisibility(0);
            button3.setOnClickListener(new d());
            f.a(button3, typedArray.getResourceId(6, h.BottomSheet_Button_TextAppearance));
        }
        setContentView(this.f9729d);
    }

    private void h(TypedArray typedArray) {
        CollapsingView collapsingView = new CollapsingView(getContext());
        this.f9729d = collapsingView;
        collapsingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        this.f9729d.setCollapseListener(this);
        this.f9729d.f(this.f9726a.f9740d);
        this.f9726a.f9748l.setBackgroundColor(typedArray.getColor(0, -1));
        this.f9729d.addView(this.f9726a.f9748l);
        setContentView(this.f9729d);
    }

    @Override // com.kennyc.bottomsheet.CollapsingView.b
    public void a() {
        if (getWindow() != null && getWindow().getDecorView() != null) {
            getWindow().getDecorView().post(this.f9732g);
        } else {
            this.f9731f = -4;
            dismiss();
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        h5.a aVar = this.f9730e;
        if (aVar != null) {
            aVar.c(this, this.f9731f);
        }
        super.dismiss();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!c()) {
            throw new IllegalStateException("Unable to create BottomSheet, missing params");
        }
        Window window = getWindow();
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(h5.d.bottom_sheet_width);
        boolean z11 = dimensionPixelSize > 0;
        setCancelable(this.f9726a.f9740d);
        if (window != null) {
            if (dimensionPixelSize <= 0) {
                dimensionPixelSize = -1;
            }
            window.setLayout(dimensionPixelSize, -2);
            window.setGravity(80);
        } else {
            Log.e(f9724i, "Window came back as null, unable to set defaults");
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(f9725k);
        e eVar = this.f9726a;
        if (eVar.f9748l != null) {
            h(typedArrayObtainStyledAttributes);
        } else if (TextUtils.isEmpty(eVar.f9750n)) {
            e(typedArrayObtainStyledAttributes, z11, this.f9726a.f9738b);
            if (this.f9726a.f9742f != null) {
                f(typedArrayObtainStyledAttributes);
            } else {
                GridView gridView = this.f9728c;
                Context context = getContext();
                e eVar2 = this.f9726a;
                i5.a aVar = new i5.a(context, eVar2.f9746j, eVar2.f9741e);
                this.f9727b = aVar;
                gridView.setAdapter((ListAdapter) aVar);
            }
        } else {
            g(typedArrayObtainStyledAttributes);
        }
        typedArrayObtainStyledAttributes.recycle();
        h5.a aVar2 = this.f9730e;
        if (aVar2 != null) {
            aVar2.b(this);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        BaseAdapter baseAdapter = this.f9727b;
        if (baseAdapter instanceof i5.b) {
            if (this.f9730e != null) {
                this.f9730e.a(this, ((i5.b) baseAdapter).getItem(i11));
            }
        } else if (baseAdapter instanceof i5.a) {
            a.C0523a item = ((i5.a) baseAdapter).getItem(i11);
            Intent intent = new Intent(this.f9726a.f9747k);
            intent.setComponent(new ComponentName(item.f77817b, item.f77818c));
            intent.setFlags(268435456);
            getContext().startActivity(intent);
        }
        dismiss();
    }

    private a(Context context, e eVar) {
        super(context, eVar.f9737a);
        this.f9731f = -5;
        this.f9732g = new RunnableC0177a();
        this.f9726a = eVar;
        this.f9730e = eVar.f9745i;
    }
}
