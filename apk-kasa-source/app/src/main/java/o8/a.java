package o8;

import android.content.Context;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.tplink.hellotp.util.n;
import u7.d;
import u7.f;
import u7.h;
import x7.i;

/* JADX INFO: compiled from: ErrorMessagePlus.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static int f83983h = 4000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f83984a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Runnable f83989f = new RunnableC0633a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Runnable f83990g = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f83985b = new Handler();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f83988e = i.u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Animation f83986c = AnimationUtils.loadAnimation(i.e(), d.anim_error_msg_fadein);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Animation f83987d = AnimationUtils.loadAnimation(i.e(), d.anim_error_msg_fadeout);

    /* JADX INFO: renamed from: o8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ErrorMessagePlus.java */
    class RunnableC0633a implements Runnable {
        RunnableC0633a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f83984a.getVisibility() == 8 || a.this.f83984a.getVisibility() == 4) {
                return;
            }
            a.this.f83984a.startAnimation(a.this.f83987d);
            a.this.f83984a.setVisibility(8);
        }
    }

    /* JADX INFO: compiled from: ErrorMessagePlus.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.f83984a.getVisibility() == 8 || a.this.f83984a.getVisibility() == 4) {
                return;
            }
            a.this.f83984a.startAnimation(a.this.f83987d);
            a.this.f83984a.setVisibility(4);
        }
    }

    public a(TextView textView, Context context) {
        this.f83984a = textView;
        n.a(this.f83984a, i.e());
        this.f83984a.setBackgroundResource(h.error_message_background);
        this.f83984a.setTextColor(i.e().getResources().getColor(f.white));
        this.f83984a.setTextSize(2, 14.0f);
        this.f83984a.setMaxLines(2);
    }

    public void c(int i11) {
        String string = i.e().getString(i11);
        this.f83984a.startAnimation(this.f83986c);
        this.f83984a.setVisibility(0);
        this.f83984a.setText(string);
        this.f83984a.announceForAccessibility(string);
        this.f83985b.removeCallbacks(this.f83989f);
        this.f83985b.postDelayed(this.f83989f, f83983h);
    }

    public void d(String str) {
        this.f83984a.startAnimation(this.f83986c);
        this.f83984a.setVisibility(0);
        this.f83984a.setText(str);
        this.f83984a.announceForAccessibility(str);
        this.f83985b.removeCallbacks(this.f83989f);
        this.f83985b.postDelayed(this.f83989f, f83983h);
    }

    public void e(int i11) {
        String string = i.e().getString(i11);
        this.f83984a.startAnimation(this.f83986c);
        this.f83984a.setVisibility(0);
        this.f83984a.setText(string);
        this.f83984a.announceForAccessibility(string);
        this.f83985b.removeCallbacks(this.f83990g);
        this.f83985b.postDelayed(this.f83990g, f83983h);
    }
}
