package el0;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.TintContextWrapper;
import androidx.collection.ArrayMap;
import androidx.core.view.ViewCompat;
import dl0.e;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.simpleframework.xml.strategy.Name;
import skin.support.widget.SkinCompatAutoCompleteTextView;
import skin.support.widget.SkinCompatButton;
import skin.support.widget.SkinCompatCheckBox;
import skin.support.widget.SkinCompatCheckedTextView;
import skin.support.widget.SkinCompatEditText;
import skin.support.widget.SkinCompatFrameLayout;
import skin.support.widget.SkinCompatImageButton;
import skin.support.widget.SkinCompatImageView;
import skin.support.widget.SkinCompatLinearLayout;
import skin.support.widget.SkinCompatMultiAutoCompleteTextView;
import skin.support.widget.SkinCompatProgressBar;
import skin.support.widget.SkinCompatRadioButton;
import skin.support.widget.SkinCompatRadioGroup;
import skin.support.widget.SkinCompatRatingBar;
import skin.support.widget.SkinCompatRelativeLayout;
import skin.support.widget.SkinCompatScrollView;
import skin.support.widget.SkinCompatSeekBar;
import skin.support.widget.SkinCompatSpinner;
import skin.support.widget.SkinCompatTextView;
import skin.support.widget.SkinCompatToolbar;
import skin.support.widget.SkinCompatView;

/* JADX INFO: compiled from: SkinCompatViewInflater.java */
/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f75267b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f75268c = {R.attr.onClick};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f75269d = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Constructor<? extends View>> f75270e = new ArrayMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f75271a = new Object[2];

    /* JADX INFO: renamed from: el0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SkinCompatViewInflater.java */
    private static class ViewOnClickListenerC0470a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f75272a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f75273b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f75274c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f75275d;

        public ViewOnClickListenerC0470a(@NonNull View view, @NonNull String str) {
            this.f75272a = view;
            this.f75273b = str;
        }

        @NonNull
        private void a(@Nullable Context context, @NonNull String str) {
            String str2;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f75273b, View.class)) != null) {
                        this.f75274c = method;
                        this.f75275d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.f75272a.getId();
            if (id2 == -1) {
                str2 = "";
            } else {
                str2 = " with id '" + this.f75272a.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f75273b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f75272a.getClass() + str2);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NonNull View view) {
            if (this.f75274c == null) {
                a(this.f75272a.getContext(), this.f75273b);
            }
            try {
                this.f75274c.invoke(this.f75275d, view);
            } catch (IllegalAccessException e11) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e11);
            } catch (InvocationTargetException e12) {
                throw new IllegalStateException("Could not execute method for android:onClick", e12);
            }
        }
    }

    private void a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && ViewCompat.hasOnClickListeners(view)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f75268c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new ViewOnClickListenerC0470a(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private View b(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        Map<String, Constructor<? extends View>> map = f75270e;
        Constructor<? extends View> constructor = map.get(str);
        if (constructor == null) {
            try {
                ClassLoader classLoader = context.getClassLoader();
                if (str2 != null) {
                    str3 = str2 + str;
                } else {
                    str3 = str;
                }
                constructor = classLoader.loadClass(str3).asSubclass(View.class).getConstructor(f75267b);
                map.put(str, constructor);
            } catch (Exception unused) {
                return null;
            }
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.f75271a);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private View d(Context context, String str, AttributeSet attributeSet) {
        if (str.contains(".")) {
            return null;
        }
        byte b11 = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b11 = 0;
                }
                break;
            case -1495589242:
                if (str.equals("ProgressBar")) {
                    b11 = 1;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b11 = 2;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b11 = 3;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b11 = 4;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b11 = 5;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b11 = 6;
                }
                break;
            case -443652810:
                if (str.equals("RelativeLayout")) {
                    b11 = 7;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b11 = 8;
                }
                break;
            case 2666181:
                if (str.equals("View")) {
                    b11 = 9;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b11 = 10;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b11 = 11;
                }
                break;
            case 1127291599:
                if (str.equals("LinearLayout")) {
                    b11 = 12;
                }
                break;
            case 1310765783:
                if (str.equals("FrameLayout")) {
                    b11 = 13;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b11 = 14;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b11 = 16;
                }
                break;
            case 1969230692:
                if (str.equals("RadioGroup")) {
                    b11 = 17;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case 2059813682:
                if (str.equals("ScrollView")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
        }
        switch (b11) {
            case 0:
                return new SkinCompatRatingBar(context, attributeSet);
            case 1:
                return new SkinCompatProgressBar(context, attributeSet);
            case 2:
                return new SkinCompatCheckedTextView(context, attributeSet);
            case 3:
                return new SkinCompatMultiAutoCompleteTextView(context, attributeSet);
            case 4:
                return new SkinCompatTextView(context, attributeSet);
            case 5:
                return new SkinCompatImageButton(context, attributeSet);
            case 6:
                return new SkinCompatSeekBar(context, attributeSet);
            case 7:
                return new SkinCompatRelativeLayout(context, attributeSet);
            case 8:
                return new SkinCompatSpinner(context, attributeSet);
            case 9:
                return new SkinCompatView(context, attributeSet);
            case 10:
                return new SkinCompatRadioButton(context, attributeSet);
            case 11:
                return new SkinCompatImageView(context, attributeSet);
            case 12:
                return new SkinCompatLinearLayout(context, attributeSet);
            case 13:
                return new SkinCompatFrameLayout(context, attributeSet);
            case 14:
                return new SkinCompatAutoCompleteTextView(context, attributeSet);
            case 15:
                return new SkinCompatCheckBox(context, attributeSet);
            case 16:
                return new SkinCompatEditText(context, attributeSet);
            case 17:
                return new SkinCompatRadioGroup(context, attributeSet);
            case 18:
                return new SkinCompatButton(context, attributeSet);
            case 19:
                return new SkinCompatScrollView(context, attributeSet);
            default:
                return null;
        }
    }

    private View e(Context context, String str, AttributeSet attributeSet) {
        e.a();
        throw null;
    }

    private View f(Context context, String str, AttributeSet attributeSet) {
        e.a();
        throw null;
    }

    private View h(Context context, String str, AttributeSet attributeSet) {
        if (((str.hashCode() == -254446176 && str.equals("androidx.appcompat.widget.Toolbar")) ? (byte) 0 : (byte) -1) != 0) {
            return null;
        }
        return new SkinCompatToolbar(context, attributeSet);
    }

    private static Context i(Context context, AttributeSet attributeSet, boolean z11, boolean z12) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.R.styleable.View, 0, 0);
        int resourceId = z11 ? typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.View_android_theme, 0) : 0;
        if (z12 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.View_theme, 0)) != 0) {
            Log.i("SkinCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? ((context instanceof ContextThemeWrapper) && ((ContextThemeWrapper) context).getThemeResId() == resourceId) ? context : new ContextThemeWrapper(context, resourceId) : context;
    }

    public final View c(View view, String str, @NonNull Context context, @NonNull AttributeSet attributeSet, boolean z11, boolean z12, boolean z13, boolean z14) {
        if (z11 && view != null) {
            context = view.getContext();
        }
        if (z12 || z13) {
            context = i(context, attributeSet, z12, z13);
        }
        if (z14) {
            context = TintContextWrapper.wrap(context);
        }
        View viewE = e(context, str, attributeSet);
        if (viewE == null) {
            viewE = d(context, str, attributeSet);
        }
        if (viewE == null) {
            viewE = h(context, str, attributeSet);
        }
        if (viewE == null) {
            viewE = f(context, str, attributeSet);
        }
        if (viewE == null) {
            viewE = g(context, str, attributeSet);
        }
        if (viewE != null) {
            a(viewE, attributeSet);
        }
        return viewE;
    }

    public View g(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, Name.LABEL);
        }
        try {
            Object[] objArr = this.f75271a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return b(context, str, null);
            }
            int i11 = 0;
            while (true) {
                String[] strArr = f75269d;
                if (i11 >= strArr.length) {
                    return null;
                }
                View viewB = b(context, str, strArr[i11]);
                if (viewB != null) {
                    return viewB;
                }
                i11++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f75271a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }
}
