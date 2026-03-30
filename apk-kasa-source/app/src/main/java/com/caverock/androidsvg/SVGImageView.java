package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.drawable.PictureDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class SVGImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f3408a;

    private class b extends AsyncTask<String, Integer, Picture> {
        private b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Picture doInBackground(String... strArr) {
            try {
                return SVG.g(SVGImageView.this.getContext().getAssets(), strArr[0]).m();
            } catch (SVGParseException e11) {
                Log.e("SVGImageView", "Error loading file " + strArr + ": " + e11.getMessage());
                return null;
            } catch (FileNotFoundException unused) {
                Log.e("SVGImageView", "File not found: " + strArr);
                return null;
            } catch (IOException e12) {
                Log.e("SVGImageView", "Unable to load asset file: " + strArr, e12);
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Picture picture) {
            if (picture != null) {
                SVGImageView.this.d();
                SVGImageView.this.setImageDrawable(new PictureDrawable(picture));
            }
        }
    }

    private class c extends AsyncTask<Integer, Integer, Picture> {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Picture doInBackground(Integer... numArr) {
            try {
                return SVG.i(SVGImageView.this.getContext(), numArr[0].intValue()).m();
            } catch (SVGParseException e11) {
                Log.e("SVGImageView", String.format("Error loading resource 0x%x: %s", numArr, e11.getMessage()));
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Picture picture) {
            if (picture != null) {
                SVGImageView.this.d();
                SVGImageView.this.setImageDrawable(new PictureDrawable(picture));
            }
        }
    }

    private class d extends AsyncTask<InputStream, Integer, Picture> {
        private d() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Picture doInBackground(InputStream... inputStreamArr) {
            try {
                try {
                    return SVG.h(inputStreamArr[0]).m();
                } catch (SVGParseException e11) {
                    Log.e("SVGImageView", "Parse error loading URI: " + e11.getMessage());
                    try {
                        inputStreamArr[0].close();
                        return null;
                    } catch (IOException unused) {
                        return null;
                    }
                }
            } finally {
                try {
                    inputStreamArr[0].close();
                } catch (IOException unused2) {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Picture picture) {
            if (picture != null) {
                SVGImageView.this.d();
                SVGImageView.this.setImageDrawable(new PictureDrawable(picture));
            }
        }
    }

    public SVGImageView(Context context) {
        super(context);
        try {
            f3408a = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
    }

    private void b(AttributeSet attributeSet, int i11) {
        if (isInEditMode()) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, t0.c.SVGImageView, i11, 0);
        try {
            int i12 = t0.c.SVGImageView_svg;
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(i12, -1);
            if (resourceId != -1) {
                setImageResource(resourceId);
                return;
            }
            String string = typedArrayObtainStyledAttributes.getString(i12);
            if (string != null) {
                if (c(Uri.parse(string), false)) {
                } else {
                    setImageAsset(string);
                }
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private boolean c(Uri uri, boolean z11) {
        try {
            new d().execute(getContext().getContentResolver().openInputStream(uri));
            return true;
        } catch (FileNotFoundException unused) {
            if (z11) {
                Log.e("SVGImageView", "File not found: " + uri);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        if (f3408a == null) {
            return;
        }
        try {
            f3408a.invoke(this, Integer.valueOf(View.class.getField("LAYER_TYPE_SOFTWARE").getInt(new View(getContext()))), null);
        } catch (Exception e11) {
            Log.w("SVGImageView", "Unexpected failure calling setLayerType", e11);
        }
    }

    public void setImageAsset(String str) {
        new b().execute(str);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        new c().execute(Integer.valueOf(i11));
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        c(uri, true);
    }

    public void setSVG(SVG svg) {
        if (svg == null) {
            throw new IllegalArgumentException("Null value passed to setSVG()");
        }
        d();
        setImageDrawable(new PictureDrawable(svg.m()));
    }

    public SVGImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        try {
            f3408a = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
        b(attributeSet, 0);
    }

    public SVGImageView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        try {
            f3408a = View.class.getMethod("setLayerType", Integer.TYPE, Paint.class);
        } catch (NoSuchMethodException unused) {
        }
        b(attributeSet, i11);
    }
}
