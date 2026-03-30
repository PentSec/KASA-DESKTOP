package com.tplink.iot.view.ipcamera.setting;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.iot.view.ipcamera.setting.WheelPicker;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TPWheelPickerDialog.java */
/* JADX INFO: loaded from: classes5.dex */
public class rb extends Dialog {
    public static ArrayList<String> A;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static ArrayList<String> f54634x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static ArrayList<String> f54635y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static ArrayList<String> f54636z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f54637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f54638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f54639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f54640d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ArrayList<l> f54641e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ArrayList<WheelPicker> f54642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private i f54643g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f54644i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f54645k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f54646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private j f54647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f54648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f54649r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f54650s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f54651v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f54652w;

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            rb rbVar = rb.this;
            rbVar.f54645k = rbVar.f54645k == 1 ? 2 : 1;
            rb.this.x();
            if (rb.this.f54647p != null) {
                rb.this.f54647p.a(rb.this.f54645k);
            }
            rb rbVar2 = rb.this;
            rbVar2.p(rbVar2.f54646o, true);
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            rb.this.p(1, false);
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            rb.this.p(2, false);
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class d implements WheelPicker.a {
        d() {
        }

        @Override // com.tplink.iot.view.ipcamera.setting.WheelPicker.a
        public void a(WheelPicker wheelPicker, Object obj, int i11) {
            rb.e(rb.this);
            ((l) rb.this.f54641e.get(0)).f(i11);
            if (rb.this.f54644i) {
                rb rbVar = rb.this;
                rbVar.q(((l) rbVar.f54641e.get(0)).b(), null);
            }
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class e implements WheelPicker.a {
        e() {
        }

        @Override // com.tplink.iot.view.ipcamera.setting.WheelPicker.a
        public void a(WheelPicker wheelPicker, Object obj, int i11) {
            rb.e(rb.this);
            ((l) rb.this.f54641e.get(1)).f(i11);
            if (rb.this.f54644i) {
                rb rbVar = rb.this;
                rbVar.q(null, ((l) rbVar.f54641e.get(1)).b());
            }
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (rb.this.f54643g != null) {
                rb.this.f54643g.b();
            }
            rb.this.dismiss();
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            String[] strArr = new String[0];
            if (rb.this.f54643g != null) {
                if (rb.this.f54644i) {
                    String[] strArrSplit = rb.this.f54649r.getText().toString().split(SSLClient.COLON);
                    String[] strArrSplit2 = rb.this.f54651v.getText().toString().split(SSLClient.COLON);
                    strArr = new String[]{strArrSplit[0], strArrSplit[1], strArrSplit2[0], strArrSplit2[1]};
                } else {
                    strArr = new String[rb.this.f54642f.size()];
                    for (int i11 = 0; i11 < rb.this.f54642f.size(); i11++) {
                        strArr[i11] = ((l) rb.this.f54641e.get(i11)).b();
                    }
                }
                rb.this.f54643g.a(strArr);
            }
            if (!rb.this.f54639c) {
                rb.this.dismiss();
            } else if ((Integer.valueOf(strArr[0]).intValue() * 60) + Integer.valueOf(strArr[1]).intValue() < (Integer.valueOf(strArr[2]).intValue() * 60) + Integer.valueOf(strArr[3]).intValue()) {
                rb.this.dismiss();
            }
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f54660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f54661b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f54662c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f54663d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f54664e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ArrayList<l> f54665f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private i f54666g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f54667h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private j f54668i;

        public h(Context context) {
            this(context, R.style.ShareTimePickerDialog);
        }

        public h j(List<String> list, int i11, boolean z11, boolean z12) {
            this.f54665f.add(new l(list, i11, z11, z12));
            return this;
        }

        public rb k() {
            return new rb(this, null);
        }

        public h l(int i11, j jVar) {
            this.f54661b = i11;
            this.f54668i = jVar;
            this.f54667h = true;
            return this;
        }

        public h m(i iVar) {
            this.f54666g = iVar;
            return this;
        }

        public h n(boolean z11) {
            this.f54664e = z11;
            return this;
        }

        public h(Context context, int i11) {
            this.f54660a = context;
            this.f54662c = i11;
            this.f54665f = new ArrayList<>(4);
            this.f54667h = false;
            this.f54664e = false;
            this.f54661b = 0;
        }
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    public interface i {
        void a(String... strArr);

        void b();
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    public interface j {
        void a(int i11);
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    public interface k {
    }

    /* JADX INFO: compiled from: TPWheelPickerDialog.java */
    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f54669a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f54670b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f54671c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f54672d;

        public l(List<String> list, int i11, boolean z11, boolean z12) {
            this.f54669a = list;
            this.f54670b = z11;
            this.f54671c = i11;
            this.f54672d = z12;
        }

        public List<String> a() {
            return this.f54669a;
        }

        public String b() {
            return this.f54669a.get(this.f54671c);
        }

        public int c() {
            return this.f54671c;
        }

        public boolean d() {
            return this.f54670b;
        }

        public boolean e() {
            return this.f54672d;
        }

        public void f(int i11) {
            this.f54671c = i11;
        }
    }

    static {
        ArrayList<String> arrayList = new ArrayList<>(3);
        f54634x = arrayList;
        arrayList.add("上午");
        f54634x.add("下午");
        f54635y = new ArrayList<>(24);
        for (int i11 = 0; i11 < 24; i11++) {
            if (i11 < 10) {
                f54635y.add("0" + i11);
            } else {
                f54635y.add("" + i11);
            }
        }
        f54636z = new ArrayList<>(12);
        for (int i12 = 0; i12 < 12; i12++) {
            if (i12 < 10) {
                f54636z.add("0" + i12);
            } else {
                f54636z.add("" + i12);
            }
        }
        A = new ArrayList<>(60);
        for (int i13 = 0; i13 < 60; i13++) {
            if (i13 < 10) {
                A.add("0" + i13);
            } else {
                A.add("" + i13);
            }
        }
    }

    /* synthetic */ rb(h hVar, a aVar) {
        this(hVar);
    }

    static /* synthetic */ k e(rb rbVar) {
        rbVar.getClass();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i11, boolean z11) {
        if (i11 != this.f54646o || z11) {
            this.f54646o = i11;
            int color = this.f54645k == 1 ? getContext().getResources().getColor(R.color.playback_calender_mark_day) : getContext().getResources().getColor(R.color.color_FF9419);
            int i12 = this.f54646o;
            if (i12 == 1) {
                a30.e.b(this.f54648q, color);
                a30.e.b(this.f54649r, color);
                a30.e.b(this.f54650s, getContext().getResources().getColor(R.color.text_black_87));
                a30.e.b(this.f54651v, getContext().getResources().getColor(R.color.text_black_87));
            } else if (i12 == 2) {
                a30.e.b(this.f54648q, getContext().getResources().getColor(R.color.text_black_87));
                a30.e.b(this.f54649r, getContext().getResources().getColor(R.color.text_black_87));
                a30.e.b(this.f54650s, color);
                a30.e.b(this.f54651v, color);
            }
            y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(String str, String str2) {
        TextView textView = this.f54646o == 1 ? this.f54649r : this.f54651v;
        String string = textView.getText().toString();
        if (str == null) {
            str = string.split(SSLClient.COLON)[0];
        }
        if (str2 == null) {
            str2 = string.split(SSLClient.COLON)[1];
        }
        if (this.f54646o == 2 && str.equals("00") && str2.equals("00")) {
            str = "24";
        } else if (this.f54646o == 2 && str.equals("24") && !str2.equals("00")) {
            str = "00";
        }
        a30.e.a(textView, str + SSLClient.COLON + str2);
    }

    private void r() {
        View viewInflate = LayoutInflater.from(this.f54640d).inflate(R.layout.dialog_wheel_picker_dialog, (ViewGroup) null);
        setContentView(viewInflate);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.wheel_picker_cancel);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.wheel_picker_confirm);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.wheel_picker_title);
        this.f54637a = textView3;
        if (this.f54645k == 0) {
            textView3.setText(this.f54638b);
        } else {
            textView3.setPadding(20, 4, 24, 4);
            this.f54637a.setTextColor(getContext().getResources().getColor(R.color.white));
            this.f54637a.setOnClickListener(new a());
        }
        this.f54652w = (TextView) viewInflate.findViewById(R.id.tv_space_divider);
        this.f54642f.add((WheelPicker) viewInflate.findViewById(R.id.wheelpicker_hour));
        this.f54642f.add((WheelPicker) viewInflate.findViewById(R.id.wheelpicker_min));
        x();
        int i11 = 0;
        while (true) {
            if (i11 >= this.f54641e.size()) {
                break;
            }
            WheelPicker wheelPicker = this.f54642f.get(i11);
            if (this.f54641e.get(i11).e()) {
                i = 0;
            }
            wheelPicker.setVisibility(i);
            t(this.f54642f.get(i11), this.f54641e.get(i11).a(), this.f54641e.get(i11).d());
            this.f54642f.get(i11).setSelectedItemPosition(this.f54641e.get(i11).c());
            i11++;
        }
        ((LinearLayout) viewInflate.findViewById(R.id.time_picker_dialog_selected_time_container)).setVisibility(this.f54644i ? 0 : 8);
        if (this.f54644i) {
            this.f54648q = (TextView) viewInflate.findViewById(R.id.time_picker_dialog_start_time_text);
            this.f54649r = (TextView) viewInflate.findViewById(R.id.time_picker_dialog_start_time_value);
            this.f54650s = (TextView) viewInflate.findViewById(R.id.time_picker_dialog_end_time_text);
            this.f54651v = (TextView) viewInflate.findViewById(R.id.time_picker_dialog_end_time_value);
            p(1, true);
            viewInflate.findViewById(R.id.time_picker_dialog_start_time_layout).setOnClickListener(new b());
            viewInflate.findViewById(R.id.time_picker_dialog_end_time_layout).setOnClickListener(new c());
        }
        this.f54642f.get(0).setOnItemSelectedListener(new d());
        this.f54642f.get(1).setOnItemSelectedListener(new e());
        textView.setOnClickListener(new f());
        textView2.setOnClickListener(new g());
    }

    private void t(WheelPicker wheelPicker, List<String> list, boolean z11) {
        wheelPicker.setData(list);
        wheelPicker.setCyclic(z11);
        wheelPicker.setVisibleItemCount(7);
        wheelPicker.setSelectedItemTextColor(getContext().getResources().getColor(R.color.playback_calender_mark_day));
        wheelPicker.setItemTextColor(getContext().getResources().getColor(R.color.black_54));
        wheelPicker.setIndicator(true);
        wheelPicker.setIndicatorColor(getContext().getResources().getColor(R.color.black_28));
        wheelPicker.setIndicatorSize(a30.d.a(1, getContext()));
    }

    private void u() {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -2;
            attributes.gravity = 80;
            window.setAttributes(attributes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        int i11 = this.f54645k;
        if (i11 == 0) {
            return;
        }
        boolean z11 = i11 == 1;
        Drawable drawable = z11 ? getContext().getResources().getDrawable(R.mipmap.continuous_recording) : getContext().getResources().getDrawable(R.mipmap.motion_detection);
        int i12 = z11 ? R.drawable.schedule_blue_bg : R.drawable.schedule_orange_bg;
        this.f54637a.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f54637a.setBackgroundResource(i12);
        this.f54637a.setText(z11 ? R.string.common_record_plan_type_timing : R.string.common_record_plan_type_move);
        this.f54652w.setTextColor(z11 ? getContext().getResources().getColor(R.color.playback_calender_mark_day) : getContext().getResources().getColor(R.color.color_FF9419));
        if (z11) {
            this.f54642f.get(0).setIndicatorColor(getContext().getResources().getColor(R.color.playback_calender_mark_day));
            this.f54642f.get(1).setIndicatorColor(getContext().getResources().getColor(R.color.playback_calender_mark_day));
            this.f54642f.get(0).setSelectedItemTextColor(getContext().getResources().getColor(R.color.playback_calender_mark_day));
            this.f54642f.get(1).setSelectedItemTextColor(getContext().getResources().getColor(R.color.playback_calender_mark_day));
            return;
        }
        this.f54642f.get(0).setIndicatorColor(getContext().getResources().getColor(R.color.color_FF9419));
        this.f54642f.get(1).setIndicatorColor(getContext().getResources().getColor(R.color.color_FF9419));
        this.f54642f.get(0).setSelectedItemTextColor(getContext().getResources().getColor(R.color.color_FF9419));
        this.f54642f.get(1).setSelectedItemTextColor(getContext().getResources().getColor(R.color.color_FF9419));
    }

    private void y() {
        String string = this.f54646o == 1 ? this.f54649r.getText().toString() : this.f54651v.getText().toString();
        if (this.f54646o == 2 && Integer.valueOf(string.split(SSLClient.COLON)[0]).intValue() == 24) {
            this.f54642f.get(0).setSelectedItemPosition(0);
        } else {
            this.f54642f.get(0).setSelectedItemPosition(Integer.valueOf(string.split(SSLClient.COLON)[0]).intValue());
        }
        this.f54642f.get(1).setSelectedItemPosition(Integer.valueOf(string.split(SSLClient.COLON)[1]).intValue());
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void s() {
        this.f54645k = 2;
        x();
        j jVar = this.f54647p;
        if (jVar != null) {
            jVar.a(this.f54645k);
        }
        p(this.f54646o, true);
        this.f54637a.setClickable(false);
    }

    public void v() {
        u();
        show();
        x();
    }

    public void w(int i11, String str, String str2) {
        if (this.f54644i) {
            if (i11 == 1) {
                this.f54649r.setText(str + SSLClient.COLON + str2);
            } else if (i11 == 2) {
                this.f54651v.setText(str + SSLClient.COLON + str2);
            }
            if (i11 == this.f54646o) {
                y();
            }
        }
    }

    private rb(h hVar) {
        super(hVar.f54660a, hVar.f54662c);
        this.f54640d = hVar.f54660a;
        this.f54641e = hVar.f54665f;
        this.f54638b = hVar.f54663d;
        this.f54639c = hVar.f54664e;
        this.f54642f = new ArrayList<>(this.f54641e.size());
        this.f54643g = hVar.f54666g;
        this.f54644i = hVar.f54667h;
        this.f54645k = hVar.f54661b;
        this.f54647p = hVar.f54668i;
        r();
    }
}
