package vv;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.wifi.ScanResult;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.databinding.BindingAdapter;
import androidx.databinding.InverseBindingAdapter;
import androidx.databinding.InverseBindingListener;
import androidx.databinding.adapters.ListenerUtil;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.request.g;
import com.tplink.iot.view.ipcamera.onboardingv2.CameraSSIDAdapter;
import com.tplink.iot.view.ipcamera.onboardingv2.CameraWifiListAdapter;
import com.tplink.iot.view.ipcamera.widget.scollitem.ScrollPlayRatePicker;
import com.tplink.iot.view.ipcamera.widget.timeaxis.ClipTimeAxisLayout;
import com.tplink.iot.view.ipcamera.widget.timeaxis.TimeAxisLayout;
import com.tplink.iot.viewmodel.ipcamera.play.VodPlayRate;
import com.tplink.iot.widget.BatteryView;
import com.tplink.iot.widget.cameralive.VideoSurfaceViewLayout;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.widget.CameraLoadingView;
import com.tplink.libbaseui.base.widget.DrawableEditText;
import com.tplink.libbaseui.base.widget.RippleLayout;
import com.tplink.libbaseui.base.widget.WeekdayPickerView;
import com.tplink.libbaseui.base.widget.calendar.scrollCalendar.ScrollCalendar;
import com.tplink.libtapocameranetwork.model.Wifi;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import g80.x;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import z70.t;

/* JADX INFO: compiled from: BindingAdapterUtils.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: compiled from: BindingAdapterUtils.java */
    class a extends o0.d<ImageView, Drawable> {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ int f91825g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(ImageView imageView, int i11) {
            super(imageView);
            this.f91825g = i11;
        }

        @Override // o0.d
        protected void j(@Nullable Drawable drawable) {
            ((ImageView) this.f83746b).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f83746b).setImageResource(this.f91825g);
            qb0.a.d("PreviewLog", "setPreImageUrl--, Glide  onResourceCleared");
        }

        @Override // o0.k
        public void k(@Nullable Drawable drawable) {
            ((ImageView) this.f83746b).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f83746b).setImageDrawable(drawable);
            qb0.a.d("PreviewLog", "setPreImageUrl--, Glide  onLoadFailed");
        }

        @Override // o0.k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Drawable drawable, @Nullable p0.d<? super Drawable> dVar) {
            ((ImageView) this.f83746b).setScaleType(ImageView.ScaleType.FIT_XY);
            ((ImageView) this.f83746b).setImageDrawable(drawable);
            qb0.a.d("PreviewLog", "setPreImageUrl--, Glide  onResourceReady");
        }
    }

    /* JADX INFO: renamed from: vv.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BindingAdapterUtils.java */
    class C0776b extends o0.d<ImageView, Drawable> {
        C0776b(ImageView imageView) {
            super(imageView);
        }

        @Override // o0.d
        protected void j(@Nullable Drawable drawable) {
            qb0.a.d("PreviewLog", "setPreImageCover--, Glide onResourceCleared");
        }

        @Override // o0.k
        public void k(@Nullable Drawable drawable) {
            qb0.a.d("PreviewLog", "setPreImageCover--, Glide onLoadFailed");
        }

        @Override // o0.k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Drawable drawable, @Nullable p0.d<? super Drawable> dVar) {
            qb0.a.d("PreviewLog", "setPreImageCover--, Glide onResourceReady");
            ((ImageView) this.f83746b).setScaleType(ImageView.ScaleType.FIT_XY);
            ((ImageView) this.f83746b).setImageDrawable(drawable);
        }
    }

    /* JADX INFO: compiled from: BindingAdapterUtils.java */
    class d implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TextViewBindingAdapter.BeforeTextChanged f91826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextViewBindingAdapter.OnTextChanged f91827b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ InverseBindingListener f91828c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextViewBindingAdapter.AfterTextChanged f91829d;

        d(TextViewBindingAdapter.BeforeTextChanged beforeTextChanged, TextViewBindingAdapter.OnTextChanged onTextChanged, InverseBindingListener inverseBindingListener, TextViewBindingAdapter.AfterTextChanged afterTextChanged) {
            this.f91826a = beforeTextChanged;
            this.f91827b = onTextChanged;
            this.f91828c = inverseBindingListener;
            this.f91829d = afterTextChanged;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextViewBindingAdapter.AfterTextChanged afterTextChanged = this.f91829d;
            if (afterTextChanged != null) {
                afterTextChanged.afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            TextViewBindingAdapter.BeforeTextChanged beforeTextChanged = this.f91826a;
            if (beforeTextChanged != null) {
                beforeTextChanged.beforeTextChanged(charSequence, i11, i12, i13);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
            TextViewBindingAdapter.OnTextChanged onTextChanged = this.f91827b;
            if (onTextChanged != null) {
                onTextChanged.onTextChanged(charSequence, i11, i12, i13);
            }
            InverseBindingListener inverseBindingListener = this.f91828c;
            if (inverseBindingListener != null) {
                inverseBindingListener.onChange();
            }
        }
    }

    /* JADX INFO: compiled from: BindingAdapterUtils.java */
    class e implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f91830a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f91831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Long f91832c;

        e(Long l11) {
            this.f91832c = l11;
            this.f91831b = ((Long) x.b(l11, 500L)).longValue();
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f91830a < this.f91831b) {
                return true;
            }
            this.f91830a = jCurrentTimeMillis;
            return false;
        }
    }

    @BindingAdapter(requireAll = false, value = {"exitDst", "exitDstHour", "exitDstMinute"})
    public static void A(TimeAxisLayout timeAxisLayout, Boolean bool, Integer num, Integer num2) {
        timeAxisLayout.setExitDst(bool != null ? bool.booleanValue() : false, num != null ? num.intValue() : 1, num2 != null ? num2.intValue() : 0);
    }

    @BindingAdapter({"layout_alignParentEnd"})
    public static void B(View view, boolean z11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (z11) {
                layoutParams2.addRule(21);
            } else {
                layoutParams2.removeRule(21);
            }
        }
    }

    @BindingAdapter({"layout_constraintEnd_toStartOf"})
    public static void C(View view, @IdRes int i11) {
        if (view.getParent() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view.getParent();
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(view.getId(), 7, i11, 6);
            constraintSet.applyTo(constraintLayout);
        }
    }

    @BindingAdapter({"layout_constraintStart_toEndOf"})
    public static void D(View view, @IdRes int i11) {
        if (view.getParent() instanceof ConstraintLayout) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view.getParent();
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.connect(view.getId(), 6, i11, 7);
            constraintSet.applyTo(constraintLayout);
        }
    }

    @BindingAdapter({"margin"})
    public static void E(View view, Number number) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int iA = t.a(view.getContext(), number == null ? 0.0f : number.floatValue());
        marginLayoutParams.setMargins(iA, iA, iA, iA);
    }

    @BindingAdapter({"marginAndAlign"})
    public static void F(View view, boolean z11) {
        if (z11) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams.addRule(12, -1);
            layoutParams.bottomMargin = t.a(view.getContext(), 8.0f);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) view.getLayoutParams();
            layoutParams2.removeRule(12);
            layoutParams2.bottomMargin = t.a(view.getContext(), 6.0f);
        }
    }

    @BindingAdapter({"marginEnd"})
    public static void G(View view, Number number) {
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginEnd(t.a(view.getContext(), number == null ? 0.0f : number.floatValue()));
    }

    @BindingAdapter({"marginStart"})
    public static void H(View view, Number number) {
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).setMarginStart(t.a(view.getContext(), number == null ? 0.0f : number.floatValue()));
    }

    @BindingAdapter({"marginTop"})
    public static void I(View view, Number number) {
        ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).topMargin = t.a(view.getContext(), number == null ? 0.0f : number.floatValue());
    }

    @BindingAdapter({"onTouch"})
    public static void J(View view, View.OnTouchListener onTouchListener) {
        view.setOnTouchListener(onTouchListener);
    }

    @BindingAdapter({"paddingBottom"})
    public static void K(View view, Number number) {
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), t.a(view.getContext(), number == null ? 0.0f : number.floatValue()));
    }

    @BindingAdapter({"paddingTop"})
    public static void L(View view, Number number) {
        view.setPaddingRelative(t.a(view.getContext(), number == null ? 0.0f : number.floatValue()), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
    }

    @BindingAdapter({"preImageCover"})
    public static void M(ImageView imageView, String str) {
        String strA = vv.d.a(str);
        qb0.a.d("PreviewLog", "setPreImageCover-- url=" + strA);
        if (strA == null) {
            qb0.a.d("PreviewLog", "");
            imageView.setImageDrawable(null);
        } else {
            qb0.a.d("PreviewLog", "setPreImageCover--, Glide load start");
            com.bumptech.glide.c.v(imageView).v(strA).d(new g().j(h.f2864a)).F0(new C0776b(imageView));
        }
    }

    @BindingAdapter(requireAll = false, value = {"preImageUrl", "useCache"})
    public static void N(ImageView imageView, String str, boolean z11) {
        String strA = vv.d.a(str);
        qb0.a.d("PreviewLog", "setPreImageUrl--, userCache=" + z11 + "--url=" + strA);
        if (strA != null) {
            com.bumptech.glide.c.v(imageView).v(strA).d(new g().n(2131235962).j(h.f2865b).p0(!z11)).F0(new a(imageView, 2131235962));
            return;
        }
        qb0.a.d("PreviewLog", "setPreImageUrl--, userCache=" + z11 + "--url is null");
        imageView.setImageResource(R.mipmap.camera_preview_default_cover);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
    }

    @BindingAdapter({"presetImage"})
    public static void O(ImageView imageView, Object obj) {
        if (obj == null) {
            return;
        }
        if (!(obj instanceof Bitmap)) {
            com.bumptech.glide.c.v(imageView).a(new g().p0(true).j(h.f2865b).n(2131232507)).u(obj).F0(new c(imageView));
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setImageBitmap((Bitmap) obj);
        }
    }

    @BindingAdapter({"res"})
    public static void P(ImageView imageView, int i11) {
        imageView.setImageResource(i11);
    }

    @BindingAdapter({"ssidList"})
    public static void Q(RecyclerView recyclerView, List<ScanResult> list) {
        if (recyclerView != null) {
            ((CameraSSIDAdapter) recyclerView.getAdapter()).q(list);
        }
    }

    @BindingAdapter({"textColor"})
    public static void R(TextView textView, int i11) {
        textView.setTextColor(i11);
    }

    @BindingAdapter({"textSizeSp"})
    public static void S(TextView textView, float f11) {
        textView.setTextSize(2, f11);
    }

    @BindingAdapter(requireAll = false, value = {"android:beforeTextChanged", "android:onTextChanged", "android:afterTextChanged", "textAttrChanged"})
    public static void T(DrawableEditText drawableEditText, TextViewBindingAdapter.BeforeTextChanged beforeTextChanged, TextViewBindingAdapter.OnTextChanged onTextChanged, TextViewBindingAdapter.AfterTextChanged afterTextChanged, InverseBindingListener inverseBindingListener) {
        d dVar = new d(beforeTextChanged, onTextChanged, inverseBindingListener, afterTextChanged);
        TextWatcher textWatcher = (TextWatcher) ListenerUtil.trackListener(drawableEditText, dVar, R.id.textWatcher);
        if (textWatcher != null) {
            drawableEditText.l(textWatcher);
        }
        drawableEditText.f(dVar);
    }

    @BindingAdapter({"bind_text"})
    public static void U(DrawableEditText drawableEditText, String str) {
        if (drawableEditText != null) {
            String string = drawableEditText.getText() == null ? "" : drawableEditText.getText().toString();
            if (str == null) {
                str = "";
            }
            if (string.equalsIgnoreCase(str)) {
                return;
            }
            drawableEditText.setText(str);
        }
    }

    @BindingAdapter({"showLoading"})
    public static void V(CameraLoadingView cameraLoadingView, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            cameraLoadingView.a();
        } else {
            cameraLoadingView.b();
        }
    }

    @BindingAdapter({"weekDays"})
    public static void W(WeekdayPickerView weekdayPickerView, int i11) {
        if (weekdayPickerView != null) {
            weekdayPickerView.setWeekDay(i11);
        }
    }

    @BindingAdapter({"animation"})
    public static void X(View view, Animation animation) {
        view.startAnimation(animation);
    }

    @BindingAdapter({"beginAtTime"})
    public static void Y(TimeAxisLayout timeAxisLayout, int i11) {
        timeAxisLayout.l(i11);
    }

    @BindingAdapter({"currentTime"})
    public static void Z(TimeAxisLayout timeAxisLayout, int i11) {
        timeAxisLayout.setCurrentTime(i11);
    }

    @BindingAdapter({"detectTimes"})
    public static void a0(TimeAxisLayout timeAxisLayout, List<ArrayList<int[]>> list) {
        if (list == null || list.isEmpty()) {
            timeAxisLayout.m();
            return;
        }
        try {
            ArrayList<int[]> arrayList = list.get(0);
            ArrayList<int[]> arrayList2 = list.get(1);
            ArrayList<int[]> arrayList3 = list.get(2);
            ArrayList<int[]> arrayList4 = list.get(3);
            ArrayList<int[]> arrayList5 = list.get(4);
            ArrayList<int[]> arrayList6 = list.get(5);
            ArrayList<int[]> arrayList7 = list.get(6);
            ArrayList<int[]> arrayList8 = list.get(7);
            ArrayList<int[]> arrayList9 = list.get(8);
            ArrayList<int[]> arrayList10 = list.get(9);
            ArrayList<int[]> arrayList11 = list.get(10);
            ArrayList<int[]> arrayList12 = list.get(11);
            ArrayList<int[]> arrayList13 = list.get(12);
            ArrayList<int[]> arrayList14 = list.get(13);
            ArrayList<int[]> arrayList15 = list.get(14);
            ArrayList<int[]> arrayList16 = list.get(15);
            ArrayList<int[]> arrayList17 = list.get(16);
            timeAxisLayout.m();
            if (arrayList != null) {
                timeAxisLayout.setBabyCryDetectTimes(arrayList);
            }
            if (arrayList2 != null) {
                timeAxisLayout.setPersonDetectTimes(arrayList2);
            }
            if (arrayList3 != null) {
                timeAxisLayout.setAreaIntrusionDetectTimes(arrayList3);
            }
            if (arrayList4 != null) {
                timeAxisLayout.setLineCrossingDetectTimes(arrayList4);
            }
            if (arrayList5 != null) {
                timeAxisLayout.setCameraTamperDetectTimes(arrayList5);
            }
            if (arrayList6 != null) {
                timeAxisLayout.setMotionDetectTimesV2(arrayList6);
            }
            if (arrayList7 != null) {
                timeAxisLayout.setVehicleDetectTimes(arrayList7);
            }
            if (arrayList8 != null) {
                timeAxisLayout.setPetDetectTimes(arrayList8);
            }
            if (arrayList9 != null) {
                timeAxisLayout.setBarkDetectTimes(arrayList9);
            }
            if (arrayList10 != null) {
                timeAxisLayout.setMeowDetectTimes(arrayList10);
            }
            if (arrayList11 != null) {
                timeAxisLayout.setGlassDetectTimes(arrayList11);
            }
            if (arrayList12 != null) {
                timeAxisLayout.setSmokeDetectTimes(arrayList12);
            }
            if (arrayList13 != null) {
                timeAxisLayout.setPackageDeliverTimes(arrayList13);
            }
            if (arrayList14 != null) {
                timeAxisLayout.setPackagePickupTimes(arrayList14);
            }
            if (arrayList15 != null) {
                timeAxisLayout.setMissRingEventTimes(arrayList15);
            }
            if (arrayList16 != null) {
                timeAxisLayout.setRingEventTimes(arrayList16);
            }
            if (arrayList17 != null) {
                timeAxisLayout.setAntiTheftTimes(arrayList17);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
            qb0.a.d("playback", "timeAxisDetectedArea=" + e11.getMessage());
            timeAxisLayout.m();
        }
    }

    @BindingAdapter(requireAll = false, value = {"fadeAnimation", "fadeAnimationDisable"})
    public static void b(ViewGroup viewGroup, boolean z11, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            if (viewGroup.getTag() == null) {
                viewGroup.setTag(Boolean.TRUE);
            }
            if (z11) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.1f, 1.0f);
                alphaAnimation.setDuration(300L);
                viewGroup.startAnimation(alphaAnimation);
            } else {
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.1f);
                alphaAnimation2.setDuration(300L);
                viewGroup.startAnimation(alphaAnimation2);
            }
        }
    }

    @BindingAdapter({"enableZoom"})
    public static void b0(TimeAxisLayout timeAxisLayout, boolean z11) {
        timeAxisLayout.setEnableZoom(z11);
    }

    @BindingAdapter(requireAll = false, value = {"snapshotDismiss", "isMultiScreen"})
    public static void c(ViewGroup viewGroup, Boolean bool, Boolean bool2) {
        if (bool2 != null && (viewGroup instanceof VideoSurfaceViewLayout)) {
            ((VideoSurfaceViewLayout) viewGroup).setMultiScreen(bool2.booleanValue());
        }
        float f11 = (bool2 == null || !bool2.booleanValue()) ? 0.3f : 0.45f;
        if (bool != null) {
            if (!bool.booleanValue()) {
                viewGroup.clearAnimation();
                return;
            }
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, f11, 1.0f, f11, 2, 0.0f, 2, 1.0f);
            scaleAnimation.setDuration(1000L);
            scaleAnimation.setFillAfter(true);
            viewGroup.startAnimation(scaleAnimation);
        }
    }

    @BindingAdapter({"timeChangedListener"})
    public static void c0(TimeAxisLayout timeAxisLayout, TimeAxisLayout.b bVar) {
        timeAxisLayout.setIOnTimeChangedListener(bVar);
    }

    @BindingAdapter(requireAll = false, value = {PreviewAudio.AUDIO_DISABLE, "overshadowValue"})
    public static void d(View view, Boolean bool, Float f11) {
        if (bool == null) {
            return;
        }
        view.setEnabled(!bool.booleanValue());
        float fFloatValue = f11 == null ? 0.4f : f11.floatValue();
        if (!bool.booleanValue()) {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    @BindingAdapter({"recordTimes"})
    public static void d0(TimeAxisLayout timeAxisLayout, Pair<ArrayList<int[]>, ArrayList<int[]>> pair) {
        ArrayList<int[]> arrayList;
        ArrayList<int[]> arrayList2;
        if (pair != null) {
            arrayList = (ArrayList) pair.first;
            arrayList2 = (ArrayList) pair.second;
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        timeAxisLayout.s(TimeAxisLayout.Status.DATA);
        timeAxisLayout.n();
        timeAxisLayout.setMotionDetectTimes(arrayList2);
        timeAxisLayout.setRecordTimes(arrayList);
    }

    @InverseBindingAdapter(attribute = "bind_text", event = "textAttrChanged")
    public static String e(DrawableEditText drawableEditText) {
        return drawableEditText.getText().toString();
    }

    @BindingAdapter({"zoomRatio"})
    public static void e0(TimeAxisLayout timeAxisLayout, float f11) {
        timeAxisLayout.setZoomRatio(f11);
    }

    @BindingAdapter({"visibleOrGone"})
    public static void f0(View view, boolean z11) {
        if (z11) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    @BindingAdapter({"onMonthDateClick"})
    public static void g(ScrollCalendar scrollCalendar, r00.b bVar) {
        scrollCalendar.setMonthDateClickListener(bVar);
    }

    @BindingAdapter({"currentDate"})
    public static void h(ScrollCalendar scrollCalendar, com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (aVar != null) {
            scrollCalendar.setCurrentDate(aVar);
        }
    }

    @BindingAdapter({"endOfDay"})
    public static void i(ScrollCalendar scrollCalendar, Calendar calendar) {
        if (calendar != null) {
            scrollCalendar.d(calendar);
        }
    }

    @BindingAdapter({"markedDays"})
    public static void j(ScrollCalendar scrollCalendar, List<com.tplink.libbaseui.base.widget.calendar.a> list) {
        if (list == null || list.isEmpty()) {
            scrollCalendar.setMarkDays(null);
        } else {
            scrollCalendar.setMarkDays(list);
        }
    }

    @BindingAdapter({"selectDay"})
    public static void k(ScrollCalendar scrollCalendar, com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (aVar != null) {
            scrollCalendar.setSelectedDay(aVar);
        }
    }

    @BindingAdapter({"selectMonth"})
    public static void l(ScrollCalendar scrollCalendar, com.tplink.libbaseui.base.widget.calendar.a aVar) {
        if (aVar != null) {
            scrollCalendar.setSelectMonth(aVar);
        }
    }

    @BindingAdapter({"onMonthSelected"})
    public static void m(ScrollCalendar scrollCalendar, r00.c cVar) {
        scrollCalendar.setOnMonthSelectedListener(cVar);
    }

    @BindingAdapter({"onPlayRateClick"})
    public static void n(ScrollPlayRatePicker scrollPlayRatePicker, ScrollPlayRatePicker.a aVar) {
        scrollPlayRatePicker.setItemClickListener(aVar);
    }

    @BindingAdapter(requireAll = false, value = {"overshadow", "overshadowValue"})
    public static void o(View view, Boolean bool, Float f11) {
        if (bool == null) {
            return;
        }
        float fFloatValue = f11 == null ? 0.4f : f11.floatValue();
        if (!bool.booleanValue()) {
            fFloatValue = 1.0f;
        }
        view.setAlpha(fFloatValue);
    }

    @BindingAdapter({"rippling"})
    public static void p(RippleLayout rippleLayout, boolean z11) {
        if (z11) {
            rippleLayout.o();
        } else {
            rippleLayout.p();
        }
    }

    @BindingAdapter(requireAll = false, value = {"selectNone", "playRate"})
    public static void q(ScrollPlayRatePicker scrollPlayRatePicker, boolean z11, VodPlayRate vodPlayRate) {
        if (z11) {
            scrollPlayRatePicker.e();
        } else if (vodPlayRate != null) {
            scrollPlayRatePicker.d(vodPlayRate);
        }
    }

    @BindingAdapter({"autoRotate"})
    public static void r(View view, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        Object tag = view.getTag(R.id.rotationAnimator);
        if (tag != null) {
            objectAnimatorOfFloat = (ObjectAnimator) tag;
        } else {
            if (!z11) {
                return;
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, 360.0f);
            view.setTag(R.id.rotationAnimator, objectAnimatorOfFloat);
        }
        if (!z11) {
            objectAnimatorOfFloat.end();
            return;
        }
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.start();
    }

    @BindingAdapter(requireAll = false, value = {"avoidClicks", "avoidClicksDurationMilliseconds"})
    public static void s(View view, Boolean bool, Long l11) {
        if (bool == null) {
            return;
        }
        if (bool.booleanValue()) {
            view.setOnTouchListener(new e(l11));
        } else {
            view.setOnTouchListener(null);
        }
    }

    @BindingAdapter({"batteryLevel"})
    public static void t(BatteryView batteryView, int i11) {
        batteryView.setLevel(i11);
    }

    @BindingAdapter({"batteryState"})
    public static void u(BatteryView batteryView, int i11) {
        batteryView.setState(i11);
    }

    @BindingAdapter({"batteryText"})
    public static void v(BatteryView batteryView, String str) {
        batteryView.setText(str);
    }

    @BindingAdapter({"wifiList", "wpa3Supported"})
    public static void w(RecyclerView recyclerView, List<Wifi> list, boolean z11) {
        if (recyclerView != null) {
            CameraWifiListAdapter cameraWifiListAdapter = (CameraWifiListAdapter) recyclerView.getAdapter();
            cameraWifiListAdapter.t(z11);
            cameraWifiListAdapter.s(list);
        }
    }

    @BindingAdapter({"clipStartTime", "clipEndTime"})
    public static void x(ClipTimeAxisLayout clipTimeAxisLayout, Integer num, Integer num2) {
        clipTimeAxisLayout.setClipTimeRange(num.intValue(), num2.intValue());
    }

    @BindingAdapter({"cursorTime", "displayTime", "dstLabel"})
    public static void y(ClipTimeAxisLayout clipTimeAxisLayout, int i11, String str, boolean z11) {
        clipTimeAxisLayout.setCursorTime(i11, str, z11);
    }

    @BindingAdapter({"delayVisible"})
    public static void z(final LottieAnimationView lottieAnimationView, Boolean bool) {
        if (!org.apache.commons.lang.b.d(bool)) {
            Object tag = lottieAnimationView.getTag(R.id.delayRunnable);
            if (tag != null) {
                lottieAnimationView.removeCallbacks((Runnable) tag);
            }
            lottieAnimationView.setVisibility(8);
            return;
        }
        Object tag2 = lottieAnimationView.getTag(R.id.delayRunnable);
        if (tag2 == null) {
            tag2 = new Runnable() { // from class: vv.a
                @Override // java.lang.Runnable
                public final void run() {
                    lottieAnimationView.setVisibility(0);
                }
            };
            lottieAnimationView.setTag(R.id.delayRunnable, tag2);
        }
        lottieAnimationView.postDelayed((Runnable) tag2, 100L);
    }

    /* JADX INFO: compiled from: BindingAdapterUtils.java */
    class c extends o0.d<ImageView, Drawable> {
        c(ImageView imageView) {
            super(imageView);
        }

        @Override // o0.k
        public void k(@Nullable Drawable drawable) {
            ((ImageView) this.f83746b).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.f83746b).setImageDrawable(drawable);
        }

        @Override // o0.k
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public void h(@NonNull Drawable drawable, @Nullable p0.d<? super Drawable> dVar) {
            ((ImageView) this.f83746b).setScaleType(ImageView.ScaleType.FIT_XY);
            ((ImageView) this.f83746b).setImageDrawable(drawable);
        }

        @Override // o0.d
        protected void j(@Nullable Drawable drawable) {
        }
    }
}
