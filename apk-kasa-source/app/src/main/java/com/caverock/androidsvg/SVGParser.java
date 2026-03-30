package com.caverock.androidsvg;

import android.graphics.Matrix;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.caverock.androidsvg.CSSParser;
import com.caverock.androidsvg.PreserveAspectRatio;
import com.caverock.androidsvg.SVG;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import com.tplink.libtpnetwork.IoTNetwork.bean.hub.result.LoadInfoBean;
import com.tplinkra.iot.devices.smartplug.impl.model.CurrentSmartMode;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import io.netty.util.internal.StringUtil;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.simpleframework.xml.strategy.Name;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;

/* JADX INFO: loaded from: classes.dex */
public class SVGParser extends DefaultHandler2 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static HashMap<String, Integer> f3412k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static HashMap<String, SVG.o> f3413l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static HashMap<String, Integer> f3414m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static HashMap<String, PreserveAspectRatio.Alignment> f3415n;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f3419d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SVG f3416a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SVG.h0 f3417b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3418c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3420e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SVGElem f3421f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private StringBuilder f3422g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3423h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private StringBuilder f3424i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private HashSet<String> f3425j = null;

    private enum SVGAttr {
        CLASS,
        clip,
        clip_path,
        clipPathUnits,
        clip_rule,
        color,
        cx,
        cy,
        direction,
        dx,
        dy,
        fx,
        fy,
        d,
        display,
        fill,
        fill_rule,
        fill_opacity,
        font,
        font_family,
        font_size,
        font_weight,
        font_style,
        gradientTransform,
        gradientUnits,
        height,
        href,
        id,
        marker,
        marker_start,
        marker_mid,
        marker_end,
        markerHeight,
        markerUnits,
        markerWidth,
        mask,
        maskContentUnits,
        maskUnits,
        media,
        offset,
        opacity,
        orient,
        overflow,
        pathLength,
        patternContentUnits,
        patternTransform,
        patternUnits,
        points,
        preserveAspectRatio,
        r,
        refX,
        refY,
        requiredFeatures,
        requiredExtensions,
        requiredFormats,
        requiredFonts,
        rx,
        ry,
        solid_color,
        solid_opacity,
        spreadMethod,
        startOffset,
        stop_color,
        stop_opacity,
        stroke,
        stroke_dasharray,
        stroke_dashoffset,
        stroke_linecap,
        stroke_linejoin,
        stroke_miterlimit,
        stroke_opacity,
        stroke_width,
        style,
        systemLanguage,
        text_anchor,
        text_decoration,
        transform,
        type,
        vector_effect,
        version,
        viewBox,
        width,
        x,
        y,
        x1,
        y1,
        x2,
        y2,
        viewport_fill,
        viewport_fill_opacity,
        visibility,
        UNSUPPORTED;


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static HashMap<String, SVGAttr> f3426a = new HashMap<>();

        public static SVGAttr fromString(String str) {
            SVGAttr sVGAttr = f3426a.get(str);
            if (sVGAttr != null) {
                return sVGAttr;
            }
            if (str.equals(Name.LABEL)) {
                HashMap<String, SVGAttr> map = f3426a;
                SVGAttr sVGAttr2 = CLASS;
                map.put(str, sVGAttr2);
                return sVGAttr2;
            }
            if (str.indexOf(95) != -1) {
                HashMap<String, SVGAttr> map2 = f3426a;
                SVGAttr sVGAttr3 = UNSUPPORTED;
                map2.put(str, sVGAttr3);
                return sVGAttr3;
            }
            try {
                SVGAttr sVGAttrValueOf = valueOf(str.replace('-', '_'));
                if (sVGAttrValueOf != CLASS) {
                    f3426a.put(str, sVGAttrValueOf);
                    return sVGAttrValueOf;
                }
            } catch (IllegalArgumentException unused) {
            }
            HashMap<String, SVGAttr> map3 = f3426a;
            SVGAttr sVGAttr4 = UNSUPPORTED;
            map3.put(str, sVGAttr4);
            return sVGAttr4;
        }
    }

    private enum SVGElem {
        svg,
        a,
        circle,
        clipPath,
        defs,
        desc,
        ellipse,
        g,
        image,
        line,
        linearGradient,
        marker,
        mask,
        path,
        pattern,
        polygon,
        polyline,
        radialGradient,
        rect,
        solidColor,
        stop,
        style,
        SWITCH,
        symbol,
        text,
        textPath,
        title,
        tref,
        tspan,
        use,
        view,
        UNSUPPORTED;


        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static HashMap<String, SVGElem> f3446b = new HashMap<>();

        public static SVGElem fromString(String str) {
            SVGElem sVGElem = f3446b.get(str);
            if (sVGElem != null) {
                return sVGElem;
            }
            if (str.equals("switch")) {
                HashMap<String, SVGElem> map = f3446b;
                SVGElem sVGElem2 = SWITCH;
                map.put(str, sVGElem2);
                return sVGElem2;
            }
            try {
                SVGElem sVGElemValueOf = valueOf(str);
                if (sVGElemValueOf != SWITCH) {
                    f3446b.put(str, sVGElemValueOf);
                    return sVGElemValueOf;
                }
            } catch (IllegalArgumentException unused) {
            }
            HashMap<String, SVGElem> map2 = f3446b;
            SVGElem sVGElem3 = UNSUPPORTED;
            map2.put(str, sVGElem3);
            return sVGElem3;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f3450b;

        static {
            int[] iArr = new int[SVGAttr.values().length];
            f3450b = iArr;
            try {
                iArr[SVGAttr.x.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3450b[SVGAttr.y.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3450b[SVGAttr.width.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3450b[SVGAttr.height.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3450b[SVGAttr.version.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3450b[SVGAttr.href.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3450b[SVGAttr.preserveAspectRatio.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3450b[SVGAttr.d.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3450b[SVGAttr.pathLength.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3450b[SVGAttr.rx.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3450b[SVGAttr.ry.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3450b[SVGAttr.cx.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3450b[SVGAttr.cy.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f3450b[SVGAttr.r.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f3450b[SVGAttr.x1.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f3450b[SVGAttr.y1.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f3450b[SVGAttr.x2.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f3450b[SVGAttr.y2.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f3450b[SVGAttr.dx.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f3450b[SVGAttr.dy.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f3450b[SVGAttr.requiredFeatures.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f3450b[SVGAttr.requiredExtensions.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f3450b[SVGAttr.systemLanguage.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f3450b[SVGAttr.requiredFormats.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f3450b[SVGAttr.requiredFonts.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f3450b[SVGAttr.refX.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f3450b[SVGAttr.refY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f3450b[SVGAttr.markerWidth.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                f3450b[SVGAttr.markerHeight.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                f3450b[SVGAttr.markerUnits.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                f3450b[SVGAttr.orient.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                f3450b[SVGAttr.gradientUnits.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                f3450b[SVGAttr.gradientTransform.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                f3450b[SVGAttr.spreadMethod.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                f3450b[SVGAttr.fx.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                f3450b[SVGAttr.fy.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                f3450b[SVGAttr.offset.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                f3450b[SVGAttr.clipPathUnits.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                f3450b[SVGAttr.startOffset.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                f3450b[SVGAttr.patternUnits.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                f3450b[SVGAttr.patternContentUnits.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                f3450b[SVGAttr.patternTransform.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                f3450b[SVGAttr.maskUnits.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                f3450b[SVGAttr.maskContentUnits.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                f3450b[SVGAttr.style.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                f3450b[SVGAttr.CLASS.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                f3450b[SVGAttr.fill.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                f3450b[SVGAttr.fill_rule.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                f3450b[SVGAttr.fill_opacity.ordinal()] = 49;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                f3450b[SVGAttr.stroke.ordinal()] = 50;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                f3450b[SVGAttr.stroke_opacity.ordinal()] = 51;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                f3450b[SVGAttr.stroke_width.ordinal()] = 52;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                f3450b[SVGAttr.stroke_linecap.ordinal()] = 53;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                f3450b[SVGAttr.stroke_linejoin.ordinal()] = 54;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                f3450b[SVGAttr.stroke_miterlimit.ordinal()] = 55;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                f3450b[SVGAttr.stroke_dasharray.ordinal()] = 56;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                f3450b[SVGAttr.stroke_dashoffset.ordinal()] = 57;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                f3450b[SVGAttr.opacity.ordinal()] = 58;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                f3450b[SVGAttr.color.ordinal()] = 59;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                f3450b[SVGAttr.font.ordinal()] = 60;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                f3450b[SVGAttr.font_family.ordinal()] = 61;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                f3450b[SVGAttr.font_size.ordinal()] = 62;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                f3450b[SVGAttr.font_weight.ordinal()] = 63;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                f3450b[SVGAttr.font_style.ordinal()] = 64;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                f3450b[SVGAttr.text_decoration.ordinal()] = 65;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                f3450b[SVGAttr.direction.ordinal()] = 66;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                f3450b[SVGAttr.text_anchor.ordinal()] = 67;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                f3450b[SVGAttr.overflow.ordinal()] = 68;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                f3450b[SVGAttr.marker.ordinal()] = 69;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                f3450b[SVGAttr.marker_start.ordinal()] = 70;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                f3450b[SVGAttr.marker_mid.ordinal()] = 71;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                f3450b[SVGAttr.marker_end.ordinal()] = 72;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                f3450b[SVGAttr.display.ordinal()] = 73;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                f3450b[SVGAttr.visibility.ordinal()] = 74;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                f3450b[SVGAttr.stop_color.ordinal()] = 75;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                f3450b[SVGAttr.stop_opacity.ordinal()] = 76;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                f3450b[SVGAttr.clip.ordinal()] = 77;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                f3450b[SVGAttr.clip_path.ordinal()] = 78;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                f3450b[SVGAttr.clip_rule.ordinal()] = 79;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                f3450b[SVGAttr.mask.ordinal()] = 80;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                f3450b[SVGAttr.solid_color.ordinal()] = 81;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                f3450b[SVGAttr.solid_opacity.ordinal()] = 82;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                f3450b[SVGAttr.viewport_fill.ordinal()] = 83;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                f3450b[SVGAttr.viewport_fill_opacity.ordinal()] = 84;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                f3450b[SVGAttr.vector_effect.ordinal()] = 85;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                f3450b[SVGAttr.viewBox.ordinal()] = 86;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                f3450b[SVGAttr.type.ordinal()] = 87;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                f3450b[SVGAttr.media.ordinal()] = 88;
            } catch (NoSuchFieldError unused88) {
            }
            int[] iArr2 = new int[SVGElem.values().length];
            f3449a = iArr2;
            try {
                iArr2[SVGElem.svg.ordinal()] = 1;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                f3449a[SVGElem.g.ordinal()] = 2;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                f3449a[SVGElem.a.ordinal()] = 3;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                f3449a[SVGElem.defs.ordinal()] = 4;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                f3449a[SVGElem.use.ordinal()] = 5;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                f3449a[SVGElem.path.ordinal()] = 6;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                f3449a[SVGElem.rect.ordinal()] = 7;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                f3449a[SVGElem.circle.ordinal()] = 8;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                f3449a[SVGElem.ellipse.ordinal()] = 9;
            } catch (NoSuchFieldError unused97) {
            }
            try {
                f3449a[SVGElem.line.ordinal()] = 10;
            } catch (NoSuchFieldError unused98) {
            }
            try {
                f3449a[SVGElem.polyline.ordinal()] = 11;
            } catch (NoSuchFieldError unused99) {
            }
            try {
                f3449a[SVGElem.polygon.ordinal()] = 12;
            } catch (NoSuchFieldError unused100) {
            }
            try {
                f3449a[SVGElem.text.ordinal()] = 13;
            } catch (NoSuchFieldError unused101) {
            }
            try {
                f3449a[SVGElem.tspan.ordinal()] = 14;
            } catch (NoSuchFieldError unused102) {
            }
            try {
                f3449a[SVGElem.tref.ordinal()] = 15;
            } catch (NoSuchFieldError unused103) {
            }
            try {
                f3449a[SVGElem.SWITCH.ordinal()] = 16;
            } catch (NoSuchFieldError unused104) {
            }
            try {
                f3449a[SVGElem.symbol.ordinal()] = 17;
            } catch (NoSuchFieldError unused105) {
            }
            try {
                f3449a[SVGElem.marker.ordinal()] = 18;
            } catch (NoSuchFieldError unused106) {
            }
            try {
                f3449a[SVGElem.linearGradient.ordinal()] = 19;
            } catch (NoSuchFieldError unused107) {
            }
            try {
                f3449a[SVGElem.radialGradient.ordinal()] = 20;
            } catch (NoSuchFieldError unused108) {
            }
            try {
                f3449a[SVGElem.stop.ordinal()] = 21;
            } catch (NoSuchFieldError unused109) {
            }
            try {
                f3449a[SVGElem.title.ordinal()] = 22;
            } catch (NoSuchFieldError unused110) {
            }
            try {
                f3449a[SVGElem.desc.ordinal()] = 23;
            } catch (NoSuchFieldError unused111) {
            }
            try {
                f3449a[SVGElem.clipPath.ordinal()] = 24;
            } catch (NoSuchFieldError unused112) {
            }
            try {
                f3449a[SVGElem.textPath.ordinal()] = 25;
            } catch (NoSuchFieldError unused113) {
            }
            try {
                f3449a[SVGElem.pattern.ordinal()] = 26;
            } catch (NoSuchFieldError unused114) {
            }
            try {
                f3449a[SVGElem.image.ordinal()] = 27;
            } catch (NoSuchFieldError unused115) {
            }
            try {
                f3449a[SVGElem.view.ordinal()] = 28;
            } catch (NoSuchFieldError unused116) {
            }
            try {
                f3449a[SVGElem.mask.ordinal()] = 29;
            } catch (NoSuchFieldError unused117) {
            }
            try {
                f3449a[SVGElem.style.ordinal()] = 30;
            } catch (NoSuchFieldError unused118) {
            }
            try {
                f3449a[SVGElem.solidColor.ordinal()] = 31;
            } catch (NoSuchFieldError unused119) {
            }
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected String f3451a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected int f3452b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected int f3453c;

        public b(String str) {
            this.f3453c = 0;
            String strTrim = str.trim();
            this.f3451a = strTrim;
            this.f3453c = strTrim.length();
        }

        protected int a() {
            int i11 = this.f3452b;
            int i12 = this.f3453c;
            if (i11 == i12) {
                return -1;
            }
            int i13 = i11 + 1;
            this.f3452b = i13;
            if (i13 < i12) {
                return this.f3451a.charAt(i13);
            }
            return -1;
        }

        public String b() {
            int i11 = this.f3452b;
            while (!g() && !j(this.f3451a.charAt(this.f3452b))) {
                this.f3452b++;
            }
            String strSubstring = this.f3451a.substring(i11, this.f3452b);
            this.f3452b = i11;
            return strSubstring;
        }

        public Boolean c(Object obj) {
            if (obj == null) {
                return null;
            }
            v();
            return l();
        }

        public Float d(Object obj) {
            if (obj == null) {
                return null;
            }
            v();
            return m();
        }

        public boolean e(char c11) {
            int i11 = this.f3452b;
            boolean z11 = i11 < this.f3453c && this.f3451a.charAt(i11) == c11;
            if (z11) {
                this.f3452b++;
            }
            return z11;
        }

        public boolean f(String str) {
            int length = str.length();
            int i11 = this.f3452b;
            boolean z11 = i11 <= this.f3453c - length && this.f3451a.substring(i11, i11 + length).equals(str);
            if (z11) {
                this.f3452b += length;
            }
            return z11;
        }

        public boolean g() {
            return this.f3452b == this.f3453c;
        }

        public boolean h() {
            int i11 = this.f3452b;
            if (i11 == this.f3453c) {
                return false;
            }
            char cCharAt = this.f3451a.charAt(i11);
            return (cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z');
        }

        protected boolean i(int i11) {
            return i11 == 10 || i11 == 13;
        }

        protected boolean j(int i11) {
            return i11 == 32 || i11 == 10 || i11 == 13 || i11 == 9;
        }

        public Integer k() {
            int i11 = this.f3452b;
            if (i11 == this.f3453c) {
                return null;
            }
            String str = this.f3451a;
            this.f3452b = i11 + 1;
            return Integer.valueOf(str.charAt(i11));
        }

        public Boolean l() {
            int i11 = this.f3452b;
            if (i11 == this.f3453c) {
                return null;
            }
            char cCharAt = this.f3451a.charAt(i11);
            if (cCharAt != '0' && cCharAt != '1') {
                return null;
            }
            this.f3452b++;
            return Boolean.valueOf(cCharAt == '1');
        }

        public Float m() {
            t0.b bVarB = t0.b.b(this.f3451a, this.f3452b, this.f3453c);
            if (bVarB == null) {
                return null;
            }
            this.f3452b = bVarB.a();
            return Float.valueOf(bVarB.c());
        }

        public String n() {
            if (g()) {
                return null;
            }
            int i11 = this.f3452b;
            int iCharAt = this.f3451a.charAt(i11);
            while (true) {
                if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                    break;
                }
                iCharAt = a();
            }
            int i12 = this.f3452b;
            while (j(iCharAt)) {
                iCharAt = a();
            }
            if (iCharAt == 40) {
                this.f3452b++;
                return this.f3451a.substring(i11, i12);
            }
            this.f3452b = i11;
            return null;
        }

        public SVG.o o() {
            Float fM = m();
            if (fM == null) {
                return null;
            }
            SVG.Unit unitS = s();
            return unitS == null ? new SVG.o(fM.floatValue(), SVG.Unit.px) : new SVG.o(fM.floatValue(), unitS);
        }

        public String p() {
            if (g()) {
                return null;
            }
            int i11 = this.f3452b;
            char cCharAt = this.f3451a.charAt(i11);
            if (cCharAt != '\'' && cCharAt != '\"') {
                return null;
            }
            int iA = a();
            while (iA != -1 && iA != cCharAt) {
                iA = a();
            }
            if (iA == -1) {
                this.f3452b = i11;
                return null;
            }
            int i12 = this.f3452b + 1;
            this.f3452b = i12;
            return this.f3451a.substring(i11 + 1, i12 - 1);
        }

        public String q() {
            return r(' ');
        }

        public String r(char c11) {
            if (g()) {
                return null;
            }
            char cCharAt = this.f3451a.charAt(this.f3452b);
            if (j(cCharAt) || cCharAt == c11) {
                return null;
            }
            int i11 = this.f3452b;
            int iA = a();
            while (iA != -1 && iA != c11 && !j(iA)) {
                iA = a();
            }
            return this.f3451a.substring(i11, this.f3452b);
        }

        public SVG.Unit s() {
            if (g()) {
                return null;
            }
            if (this.f3451a.charAt(this.f3452b) == '%') {
                this.f3452b++;
                return SVG.Unit.percent;
            }
            int i11 = this.f3452b;
            if (i11 > this.f3453c - 2) {
                return null;
            }
            try {
                SVG.Unit unitValueOf = SVG.Unit.valueOf(this.f3451a.substring(i11, i11 + 2).toLowerCase(Locale.US));
                this.f3452b += 2;
                return unitValueOf;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public Float t() {
            v();
            t0.b bVarB = t0.b.b(this.f3451a, this.f3452b, this.f3453c);
            if (bVarB == null) {
                return null;
            }
            this.f3452b = bVarB.a();
            return Float.valueOf(bVarB.c());
        }

        public String u() {
            if (g()) {
                return null;
            }
            int i11 = this.f3452b;
            this.f3452b = this.f3453c;
            return this.f3451a.substring(i11);
        }

        public boolean v() {
            w();
            int i11 = this.f3452b;
            if (i11 == this.f3453c || this.f3451a.charAt(i11) != ',') {
                return false;
            }
            this.f3452b++;
            w();
            return true;
        }

        public void w() {
            while (true) {
                int i11 = this.f3452b;
                if (i11 >= this.f3453c || !j(this.f3451a.charAt(i11))) {
                    return;
                } else {
                    this.f3452b++;
                }
            }
        }
    }

    private void A(SVG.q qVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 26:
                    qVar.f3371r = g0(strTrim);
                    break;
                case 27:
                    qVar.f3372s = g0(strTrim);
                    break;
                case 28:
                    SVG.o oVarG0 = g0(strTrim);
                    qVar.f3373t = oVarG0;
                    if (oVarG0.k()) {
                        throw new SAXException("Invalid <marker> element. markerWidth cannot be negative");
                    }
                    break;
                    break;
                case 29:
                    SVG.o oVarG02 = g0(strTrim);
                    qVar.f3374u = oVarG02;
                    if (oVarG02.k()) {
                        throw new SAXException("Invalid <marker> element. markerHeight cannot be negative");
                    }
                    break;
                    break;
                case 30:
                    if (!"strokeWidth".equals(strTrim)) {
                        if (!"userSpaceOnUse".equals(strTrim)) {
                            throw new SAXException("Invalid value for attribute markerUnits");
                        }
                        qVar.f3370q = true;
                    } else {
                        qVar.f3370q = false;
                    }
                    break;
                case 31:
                    if (CurrentSmartMode.AUTO_MODE.equals(strTrim)) {
                        qVar.f3375v = Float.valueOf(Float.NaN);
                    } else {
                        qVar.f3375v = Float.valueOf(X(strTrim));
                    }
                    break;
            }
        }
    }

    private static SVG.b A0(String str) throws SAXException {
        b bVar = new b(str);
        bVar.w();
        Float fM = bVar.m();
        bVar.v();
        Float fM2 = bVar.m();
        bVar.v();
        Float fM3 = bVar.m();
        bVar.v();
        Float fM4 = bVar.m();
        if (fM == null || fM2 == null || fM3 == null || fM4 == null) {
            throw new SAXException("Invalid viewBox definition - should have four numbers");
        }
        if (fM3.floatValue() < 0.0f) {
            throw new SAXException("Invalid viewBox. width cannot be negative");
        }
        if (fM4.floatValue() >= 0.0f) {
            return new SVG.b(fM.floatValue(), fM2.floatValue(), fM3.floatValue(), fM4.floatValue());
        }
        throw new SAXException("Invalid viewBox. height cannot be negative");
    }

    private void B(SVG.r rVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                rVar.f3378q = g0(strTrim);
            } else if (i12 == 2) {
                rVar.f3379r = g0(strTrim);
            } else if (i12 == 3) {
                SVG.o oVarG0 = g0(strTrim);
                rVar.f3380s = oVarG0;
                if (oVarG0.k()) {
                    throw new SAXException("Invalid <mask> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.o oVarG02 = g0(strTrim);
                rVar.f3381t = oVarG02;
                if (oVarG02.k()) {
                    throw new SAXException("Invalid <mask> element. height cannot be negative");
                }
            } else if (i12 != 43) {
                if (i12 != 44) {
                    continue;
                } else if ("objectBoundingBox".equals(strTrim)) {
                    rVar.f3377p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute maskContentUnits");
                    }
                    rVar.f3377p = Boolean.TRUE;
                }
            } else if ("objectBoundingBox".equals(strTrim)) {
                rVar.f3376o = Boolean.FALSE;
            } else {
                if (!"userSpaceOnUse".equals(strTrim)) {
                    throw new SAXException("Invalid value for attribute maskUnits");
                }
                rVar.f3376o = Boolean.TRUE;
            }
        }
    }

    private void B0(Attributes attributes) throws SAXException {
        c("<path>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.u uVar = new SVG.u();
        uVar.f3349a = this.f3416a;
        uVar.f3350b = this.f3417b;
        u(uVar, attributes);
        J(uVar, attributes);
        N(uVar, attributes);
        t(uVar, attributes);
        C(uVar, attributes);
        this.f3417b.i(uVar);
    }

    private void C(SVG.u uVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 8) {
                uVar.f3387o = m0(strTrim);
            } else if (i12 != 9) {
                continue;
            } else {
                Float fValueOf = Float.valueOf(X(strTrim));
                uVar.f3388p = fValueOf;
                if (fValueOf.floatValue() < 0.0f) {
                    throw new SAXException("Invalid <path> element. pathLength cannot be negative");
                }
            }
        }
    }

    private void C0(Attributes attributes) throws SAXException {
        c("<pattern>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.x xVar = new SVG.x();
        xVar.f3349a = this.f3416a;
        xVar.f3350b = this.f3417b;
        u(xVar, attributes);
        J(xVar, attributes);
        t(xVar, attributes);
        P(xVar, attributes);
        D(xVar, attributes);
        this.f3417b.i(xVar);
        this.f3417b = xVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00c4, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void D(com.caverock.androidsvg.SVG.x r6, org.xml.sax.Attributes r7) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.D(com.caverock.androidsvg.SVG$x, org.xml.sax.Attributes):void");
    }

    private void D0(Attributes attributes) throws SAXException {
        c("<polygon>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.y zVar = new SVG.z();
        zVar.f3349a = this.f3416a;
        zVar.f3350b = this.f3417b;
        u(zVar, attributes);
        J(zVar, attributes);
        N(zVar, attributes);
        t(zVar, attributes);
        E(zVar, attributes, "polygon");
        this.f3417b.i(zVar);
    }

    private void E(SVG.y yVar, Attributes attributes, String str) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            if (SVGAttr.fromString(attributes.getLocalName(i11)) == SVGAttr.points) {
                b bVar = new b(attributes.getValue(i11));
                ArrayList arrayList = new ArrayList();
                bVar.w();
                while (!bVar.g()) {
                    Float fM = bVar.m();
                    if (fM == null) {
                        throw new SAXException("Invalid <" + str + "> points attribute. Non-coordinate content found in list.");
                    }
                    bVar.v();
                    Float fM2 = bVar.m();
                    if (fM2 == null) {
                        throw new SAXException("Invalid <" + str + "> points attribute. There should be an even number of coordinates.");
                    }
                    bVar.v();
                    arrayList.add(fM);
                    arrayList.add(fM2);
                }
                yVar.f3403o = new float[arrayList.size()];
                Iterator it = arrayList.iterator();
                int i12 = 0;
                while (it.hasNext()) {
                    yVar.f3403o[i12] = ((Float) it.next()).floatValue();
                    i12++;
                }
            }
        }
    }

    private void E0(Attributes attributes) throws SAXException {
        c("<polyline>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.y yVar = new SVG.y();
        yVar.f3349a = this.f3416a;
        yVar.f3350b = this.f3417b;
        u(yVar, attributes);
        J(yVar, attributes);
        N(yVar, attributes);
        t(yVar, attributes);
        E(yVar, attributes, "polyline");
        this.f3417b.i(yVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void F(com.caverock.androidsvg.SVG.o0 r5, org.xml.sax.Attributes r6) throws org.xml.sax.SAXException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L5e
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.SVGParser.a.f3450b
            java.lang.String r3 = r6.getLocalName(r0)
            com.caverock.androidsvg.SVGParser$SVGAttr r3 = com.caverock.androidsvg.SVGParser.SVGAttr.fromString(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 35
            if (r2 == r3) goto L55
            r3 = 36
            if (r2 == r3) goto L4e
            switch(r2) {
                case 12: goto L47;
                case 13: goto L40;
                case 14: goto L2b;
                default: goto L2a;
            }
        L2a:
            goto L5b
        L2b:
            com.caverock.androidsvg.SVG$o r1 = g0(r1)
            r5.f3362o = r1
            boolean r1 = r1.k()
            if (r1 != 0) goto L38
            goto L5b
        L38:
            org.xml.sax.SAXException r5 = new org.xml.sax.SAXException
            java.lang.String r6 = "Invalid <radialGradient> element. r cannot be negative"
            r5.<init>(r6)
            throw r5
        L40:
            com.caverock.androidsvg.SVG$o r1 = g0(r1)
            r5.f3361n = r1
            goto L5b
        L47:
            com.caverock.androidsvg.SVG$o r1 = g0(r1)
            r5.f3360m = r1
            goto L5b
        L4e:
            com.caverock.androidsvg.SVG$o r1 = g0(r1)
            r5.f3364q = r1
            goto L5b
        L55:
            com.caverock.androidsvg.SVG$o r1 = g0(r1)
            r5.f3363p = r1
        L5b:
            int r0 = r0 + 1
            goto L1
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.F(com.caverock.androidsvg.SVG$o0, org.xml.sax.Attributes):void");
    }

    protected static void F0(SVG.Style style, String str, String str2) throws SAXException {
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        switch (a.f3450b[SVGAttr.fromString(str).ordinal()]) {
            case 47:
                style.f3249b = l0(str2, "fill");
                style.f3248a |= 1;
                return;
            case 48:
                style.f3251c = W(str2);
                style.f3248a |= 2;
                return;
            case 49:
                style.f3252d = Float.valueOf(j0(str2));
                style.f3248a |= 4;
                return;
            case 50:
                style.f3253e = l0(str2, "stroke");
                style.f3248a |= 8;
                return;
            case 51:
                style.f3254f = Float.valueOf(j0(str2));
                style.f3248a |= 16;
                return;
            case 52:
                style.f3255g = g0(str2);
                style.f3248a |= 32;
                return;
            case 53:
                style.f3256i = r0(str2);
                style.f3248a |= 64;
                return;
            case 54:
                style.f3258k = s0(str2);
                style.f3248a |= 128;
                return;
            case 55:
                style.f3259o = Float.valueOf(X(str2));
                style.f3248a |= 256;
                return;
            case 56:
                if ("none".equals(str2)) {
                    style.f3260p = null;
                } else {
                    style.f3260p = q0(str2);
                }
                style.f3248a |= 512;
                return;
            case 57:
                style.f3263q = g0(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID;
                return;
            case 58:
                style.f3264r = Float.valueOf(j0(str2));
                style.f3248a |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
                return;
            case 59:
                style.f3265s = S(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
                return;
            case 60:
                Z(style, str2);
                return;
            case 61:
                style.f3266v = a0(str2);
                style.f3248a |= 8192;
                return;
            case 62:
                style.f3268w = b0(str2);
                style.f3248a |= 16384;
                return;
            case 63:
                style.f3269x = d0(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
                return;
            case 64:
                style.f3271y = c0(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
                return;
            case 65:
                style.f3273z = w0(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
                return;
            case 66:
                style.A = x0(str2);
                style.f3248a |= 68719476736L;
                return;
            case 67:
                style.B = v0(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                return;
            case 68:
                style.H = k0(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
                return;
            case 69:
                String strE0 = e0(str2, str);
                style.L = strE0;
                style.M = strE0;
                style.P = strE0;
                style.f3248a |= 14680064;
                return;
            case 70:
                style.L = e0(str2, str);
                style.f3248a |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE;
                return;
            case 71:
                style.M = e0(str2, str);
                style.f3248a |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
                return;
            case 72:
                style.P = e0(str2, str);
                style.f3248a |= 8388608;
                return;
            case 73:
                if (str2.indexOf(124) < 0) {
                    if ("|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".indexOf('|' + str2 + '|') != -1) {
                        style.Q = Boolean.valueOf(!str2.equals("none"));
                        style.f3248a |= 16777216;
                        return;
                    }
                }
                throw new SAXException("Invalid value for \"display\" attribute: " + str2);
            case 74:
                if (str2.indexOf(124) < 0) {
                    if ("|visible|hidden|collapse|".indexOf('|' + str2 + '|') != -1) {
                        style.W = Boolean.valueOf(str2.equals("visible"));
                        style.f3248a |= 33554432;
                        return;
                    }
                }
                throw new SAXException("Invalid value for \"visibility\" attribute: " + str2);
            case 75:
                if (str2.equals("currentColor")) {
                    style.X = SVG.g.d();
                } else {
                    style.X = S(str2);
                }
                style.f3248a |= 67108864;
                return;
            case 76:
                style.Y = Float.valueOf(j0(str2));
                style.f3248a |= 134217728;
                return;
            case 77:
                style.I = R(str2);
                style.f3248a |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
                return;
            case 78:
                style.Z = e0(str2, str);
                style.f3248a |= 268435456;
                return;
            case 79:
                style.f3261p0 = W(str2);
                style.f3248a |= 536870912;
                return;
            case 80:
                style.f3250b1 = e0(str2, str);
                style.f3248a |= 1073741824;
                return;
            case 81:
                if (str2.equals("currentColor")) {
                    style.f3257i1 = SVG.g.d();
                } else {
                    style.f3257i1 = S(str2);
                }
                style.f3248a |= 2147483648L;
                return;
            case 82:
                style.f3262p1 = Float.valueOf(j0(str2));
                style.f3248a |= 4294967296L;
                return;
            case 83:
                if (str2.equals("currentColor")) {
                    style.f3267v1 = SVG.g.d();
                } else {
                    style.f3267v1 = S(str2);
                }
                style.f3248a |= 8589934592L;
                return;
            case 84:
                style.f3270x1 = Float.valueOf(j0(str2));
                style.f3248a |= 17179869184L;
                return;
            case 85:
                style.f3272y1 = z0(str2);
                style.f3248a |= 34359738368L;
                return;
            default:
                return;
        }
    }

    private void G(SVG.a0 a0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                a0Var.f3283o = g0(strTrim);
            } else if (i12 == 2) {
                a0Var.f3284p = g0(strTrim);
            } else if (i12 == 3) {
                SVG.o oVarG0 = g0(strTrim);
                a0Var.f3285q = oVarG0;
                if (oVarG0.k()) {
                    throw new SAXException("Invalid <rect> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.o oVarG02 = g0(strTrim);
                a0Var.f3286r = oVarG02;
                if (oVarG02.k()) {
                    throw new SAXException("Invalid <rect> element. height cannot be negative");
                }
            } else if (i12 == 10) {
                SVG.o oVarG03 = g0(strTrim);
                a0Var.f3287s = oVarG03;
                if (oVarG03.k()) {
                    throw new SAXException("Invalid <rect> element. rx cannot be negative");
                }
            } else if (i12 != 11) {
                continue;
            } else {
                SVG.o oVarG04 = g0(strTrim);
                a0Var.f3288t = oVarG04;
                if (oVarG04.k()) {
                    throw new SAXException("Invalid <rect> element. ry cannot be negative");
                }
            }
        }
    }

    private void G0(Attributes attributes) throws SAXException {
        c("<radialGradient>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.o0 o0Var = new SVG.o0();
        o0Var.f3349a = this.f3416a;
        o0Var.f3350b = this.f3417b;
        u(o0Var, attributes);
        J(o0Var, attributes);
        w(o0Var, attributes);
        F(o0Var, attributes);
        this.f3417b.i(o0Var);
        this.f3417b = o0Var;
    }

    private void H(SVG.d0 d0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                d0Var.f3308q = g0(strTrim);
            } else if (i12 == 2) {
                d0Var.f3309r = g0(strTrim);
            } else if (i12 == 3) {
                SVG.o oVarG0 = g0(strTrim);
                d0Var.f3310s = oVarG0;
                if (oVarG0.k()) {
                    throw new SAXException("Invalid <svg> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.o oVarG02 = g0(strTrim);
                d0Var.f3311t = oVarG02;
                if (oVarG02.k()) {
                    throw new SAXException("Invalid <svg> element. height cannot be negative");
                }
            } else if (i12 == 5) {
                d0Var.f3312u = strTrim;
            }
        }
    }

    private void H0(Attributes attributes) throws SAXException {
        c("<rect>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.a0 a0Var = new SVG.a0();
        a0Var.f3349a = this.f3416a;
        a0Var.f3350b = this.f3417b;
        u(a0Var, attributes);
        J(a0Var, attributes);
        N(a0Var, attributes);
        t(a0Var, attributes);
        G(a0Var, attributes);
        this.f3417b.i(a0Var);
    }

    private void I(SVG.c0 c0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()] == 37) {
                c0Var.f3304h = f0(strTrim);
            }
        }
    }

    private void I0(Attributes attributes) throws SAXException {
        c("<solidColor>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.b0 b0Var = new SVG.b0();
        b0Var.f3349a = this.f3416a;
        b0Var.f3350b = this.f3417b;
        u(b0Var, attributes);
        J(b0Var, attributes);
        this.f3417b.i(b0Var);
        this.f3417b = b0Var;
    }

    private void J(SVG.j0 j0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (strTrim.length() != 0) {
                int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
                if (i12 == 45) {
                    t0(j0Var, strTrim);
                } else if (i12 != 46) {
                    if (j0Var.f3340e == null) {
                        j0Var.f3340e = new SVG.Style();
                    }
                    F0(j0Var.f3340e, attributes.getLocalName(i11), attributes.getValue(i11).trim());
                } else {
                    j0Var.f3342g = CSSParser.f(strTrim);
                }
            }
        }
    }

    private void J0(Attributes attributes) throws SAXException {
        c("<stop>", new Object[0]);
        SVG.h0 h0Var = this.f3417b;
        if (h0Var == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        if (!(h0Var instanceof SVG.j)) {
            throw new SAXException("Invalid document. <stop> elements are only valid inside <linearGradiant> or <radialGradient> elements.");
        }
        SVG.c0 c0Var = new SVG.c0();
        c0Var.f3349a = this.f3416a;
        c0Var.f3350b = this.f3417b;
        u(c0Var, attributes);
        J(c0Var, attributes);
        I(c0Var, attributes);
        this.f3417b.i(c0Var);
        this.f3417b = c0Var;
    }

    private void K(SVG.s0 s0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()] == 6 && "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                s0Var.f3382o = strTrim;
            }
        }
    }

    private void K0(Attributes attributes) throws SAXException {
        c("<style>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        String str = "all";
        boolean zEquals = true;
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 87) {
                zEquals = strTrim.equals("text/css");
            } else if (i12 == 88) {
                str = strTrim;
            }
        }
        if (zEquals && CSSParser.b(str, CSSParser.MediaType.screen)) {
            this.f3423h = true;
        } else {
            this.f3418c = true;
            this.f3419d = 1;
        }
    }

    private void L(SVG.x0 x0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 != 6) {
                if (i12 == 39) {
                    x0Var.f3401p = g0(strTrim);
                }
            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                x0Var.f3400o = strTrim;
            }
        }
    }

    private void L0(Attributes attributes) throws SAXException {
        c("<svg>", new Object[0]);
        SVG.d0 d0Var = new SVG.d0();
        d0Var.f3349a = this.f3416a;
        d0Var.f3350b = this.f3417b;
        u(d0Var, attributes);
        J(d0Var, attributes);
        t(d0Var, attributes);
        P(d0Var, attributes);
        H(d0Var, attributes);
        SVG.h0 h0Var = this.f3417b;
        if (h0Var == null) {
            this.f3416a.q(d0Var);
        } else {
            h0Var.i(d0Var);
        }
        this.f3417b = d0Var;
    }

    private void M(SVG.y0 y0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                y0Var.f3404o = h0(strTrim);
            } else if (i12 == 2) {
                y0Var.f3405p = h0(strTrim);
            } else if (i12 == 19) {
                y0Var.f3406q = h0(strTrim);
            } else if (i12 == 20) {
                y0Var.f3407r = h0(strTrim);
            }
        }
    }

    private void M0(Attributes attributes) throws SAXException {
        c("<symbol>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.p0 r0Var = new SVG.r0();
        r0Var.f3349a = this.f3416a;
        r0Var.f3350b = this.f3417b;
        u(r0Var, attributes);
        J(r0Var, attributes);
        t(r0Var, attributes);
        P(r0Var, attributes);
        this.f3417b.i(r0Var);
        this.f3417b = r0Var;
    }

    private void N(SVG.m mVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            if (SVGAttr.fromString(attributes.getLocalName(i11)) == SVGAttr.transform) {
                mVar.l(y0(attributes.getValue(i11)));
            }
        }
    }

    private void N0(Attributes attributes) throws SAXException {
        c("<text>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.u0 u0Var = new SVG.u0();
        u0Var.f3349a = this.f3416a;
        u0Var.f3350b = this.f3417b;
        u(u0Var, attributes);
        J(u0Var, attributes);
        N(u0Var, attributes);
        t(u0Var, attributes);
        M(u0Var, attributes);
        this.f3417b.i(u0Var);
        this.f3417b = u0Var;
    }

    private void O(SVG.b1 b1Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                b1Var.f3296q = g0(strTrim);
            } else if (i12 == 2) {
                b1Var.f3297r = g0(strTrim);
            } else if (i12 == 3) {
                SVG.o oVarG0 = g0(strTrim);
                b1Var.f3298s = oVarG0;
                if (oVarG0.k()) {
                    throw new SAXException("Invalid <use> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.o oVarG02 = g0(strTrim);
                b1Var.f3299t = oVarG02;
                if (oVarG02.k()) {
                    throw new SAXException("Invalid <use> element. height cannot be negative");
                }
            } else if (i12 == 6 && "http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                b1Var.f3295p = strTrim;
            }
        }
    }

    private void O0(Attributes attributes) throws SAXException {
        c("<textPath>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.x0 x0Var = new SVG.x0();
        x0Var.f3349a = this.f3416a;
        x0Var.f3350b = this.f3417b;
        u(x0Var, attributes);
        J(x0Var, attributes);
        t(x0Var, attributes);
        L(x0Var, attributes);
        this.f3417b.i(x0Var);
        this.f3417b = x0Var;
        SVG.h0 h0Var = x0Var.f3350b;
        if (h0Var instanceof SVG.z0) {
            x0Var.n((SVG.z0) h0Var);
        } else {
            x0Var.n(((SVG.v0) h0Var).d());
        }
    }

    private void P(SVG.p0 p0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 7) {
                n0(p0Var, strTrim);
            } else if (i12 == 86) {
                p0Var.f3369p = A0(strTrim);
            }
        }
    }

    private void P0(Attributes attributes) throws SAXException {
        c("<tref>", new Object[0]);
        SVG.h0 h0Var = this.f3417b;
        if (h0Var == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        if (!(h0Var instanceof SVG.w0)) {
            throw new SAXException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
        }
        SVG.s0 s0Var = new SVG.s0();
        s0Var.f3349a = this.f3416a;
        s0Var.f3350b = this.f3417b;
        u(s0Var, attributes);
        J(s0Var, attributes);
        t(s0Var, attributes);
        K(s0Var, attributes);
        this.f3417b.i(s0Var);
        SVG.h0 h0Var2 = s0Var.f3350b;
        if (h0Var2 instanceof SVG.z0) {
            s0Var.n((SVG.z0) h0Var2);
        } else {
            s0Var.n(((SVG.v0) h0Var2).d());
        }
    }

    private void Q(String str) throws SAXException {
        this.f3416a.b(new CSSParser(CSSParser.MediaType.screen).d(str));
    }

    private void Q0(Attributes attributes) throws SAXException {
        c("<tspan>", new Object[0]);
        SVG.h0 h0Var = this.f3417b;
        if (h0Var == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        if (!(h0Var instanceof SVG.w0)) {
            throw new SAXException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
        }
        SVG.t0 t0Var = new SVG.t0();
        t0Var.f3349a = this.f3416a;
        t0Var.f3350b = this.f3417b;
        u(t0Var, attributes);
        J(t0Var, attributes);
        t(t0Var, attributes);
        M(t0Var, attributes);
        this.f3417b.i(t0Var);
        this.f3417b = t0Var;
        SVG.h0 h0Var2 = t0Var.f3350b;
        if (h0Var2 instanceof SVG.z0) {
            t0Var.n((SVG.z0) h0Var2);
        } else {
            t0Var.n(((SVG.v0) h0Var2).d());
        }
    }

    private static SVG.c R(String str) throws SAXException {
        if (CurrentSmartMode.AUTO_MODE.equals(str)) {
            return null;
        }
        if (!str.toLowerCase(Locale.US).startsWith("rect(")) {
            throw new SAXException("Invalid clip attribute shape. Only rect() is supported.");
        }
        b bVar = new b(str.substring(5));
        bVar.w();
        SVG.o oVarI0 = i0(bVar);
        bVar.v();
        SVG.o oVarI02 = i0(bVar);
        bVar.v();
        SVG.o oVarI03 = i0(bVar);
        bVar.v();
        SVG.o oVarI04 = i0(bVar);
        bVar.w();
        if (bVar.e(')')) {
            return new SVG.c(oVarI0, oVarI02, oVarI03, oVarI04);
        }
        throw new SAXException("Bad rect() clip definition: " + str);
    }

    private void R0(Attributes attributes) throws SAXException {
        c("<use>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.b1 b1Var = new SVG.b1();
        b1Var.f3349a = this.f3416a;
        b1Var.f3350b = this.f3417b;
        u(b1Var, attributes);
        J(b1Var, attributes);
        N(b1Var, attributes);
        t(b1Var, attributes);
        O(b1Var, attributes);
        this.f3417b.i(b1Var);
        this.f3417b = b1Var;
    }

    private static SVG.f S(String str) throws SAXException {
        if (str.charAt(0) != '#') {
            if (!str.toLowerCase(Locale.US).startsWith("rgb(")) {
                return U(str);
            }
            b bVar = new b(str.substring(4));
            bVar.w();
            int iT = T(bVar);
            bVar.v();
            int iT2 = T(bVar);
            bVar.v();
            int iT3 = T(bVar);
            bVar.w();
            if (bVar.e(')')) {
                return new SVG.f((iT << 16) | (iT2 << 8) | iT3);
            }
            throw new SAXException("Bad rgb() colour value: " + str);
        }
        t0.a aVarB = t0.a.b(str, 1, str.length());
        if (aVarB == null) {
            throw new SAXException("Bad hex colour value: " + str);
        }
        int iA = aVarB.a();
        if (iA == 7) {
            return new SVG.f(aVarB.c());
        }
        if (iA != 4) {
            throw new SAXException("Bad hex colour value: " + str);
        }
        int iC = aVarB.c();
        int i11 = iC & 3840;
        int i12 = iC & 240;
        int i13 = iC & 15;
        return new SVG.f(i13 | (i11 << 12) | (i11 << 16) | (i12 << 8) | (i12 << 4) | (i13 << 4));
    }

    private void S0(Attributes attributes) throws SAXException {
        c("<view>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.p0 c1Var = new SVG.c1();
        c1Var.f3349a = this.f3416a;
        c1Var.f3350b = this.f3417b;
        u(c1Var, attributes);
        t(c1Var, attributes);
        P(c1Var, attributes);
        this.f3417b.i(c1Var);
        this.f3417b = c1Var;
    }

    private static int T(b bVar) throws SAXException {
        float fFloatValue = bVar.m().floatValue();
        if (bVar.e('%')) {
            fFloatValue = (fFloatValue * 256.0f) / 100.0f;
        }
        if (fFloatValue < 0.0f) {
            return 0;
        }
        if (fFloatValue > 255.0f) {
            return 255;
        }
        return (int) fFloatValue;
    }

    private void T0(Attributes attributes) throws SAXException {
        c("<switch>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.q0 q0Var = new SVG.q0();
        q0Var.f3349a = this.f3416a;
        q0Var.f3350b = this.f3417b;
        u(q0Var, attributes);
        J(q0Var, attributes);
        N(q0Var, attributes);
        t(q0Var, attributes);
        this.f3417b.i(q0Var);
        this.f3417b = q0Var;
    }

    private static SVG.f U(String str) throws SAXException {
        if (f3412k == null) {
            j();
        }
        Integer num = f3412k.get(str.toLowerCase(Locale.US));
        if (num != null) {
            return new SVG.f(num.intValue());
        }
        throw new SAXException("Invalid colour keyword: " + str);
    }

    private static SVG.m0 V(String str) throws SAXException {
        if (str.equals("none")) {
            return null;
        }
        return str.equals("currentColor") ? SVG.g.d() : S(str);
    }

    private static SVG.Style.FillRule W(String str) throws SAXException {
        if ("nonzero".equals(str)) {
            return SVG.Style.FillRule.NonZero;
        }
        if ("evenodd".equals(str)) {
            return SVG.Style.FillRule.EvenOdd;
        }
        throw new SAXException("Invalid fill-rule property: " + str);
    }

    private static float X(String str) throws SAXException {
        int length = str.length();
        if (length != 0) {
            return Y(str, 0, length);
        }
        throw new SAXException("Invalid float value (empty string)");
    }

    private static float Y(String str, int i11, int i12) throws SAXException {
        t0.b bVarB = t0.b.b(str, i11, i12);
        if (bVarB != null) {
            return bVarB.c();
        }
        throw new SAXException("Invalid float value: " + str);
    }

    private static void Z(SVG.Style style, String str) throws SAXException {
        String strR;
        if ("|caption|icon|menu|message-box|small-caption|status-bar|".indexOf('|' + str + '|') != -1) {
            return;
        }
        b bVar = new b(str);
        Integer num = null;
        SVG.Style.FontStyle fontStyleF = null;
        String str2 = null;
        while (true) {
            strR = bVar.r('/');
            bVar.w();
            if (strR == null) {
                throw new SAXException("Invalid font style attribute: missing font size and family");
            }
            if (num != null && fontStyleF != null) {
                break;
            }
            if (!strR.equals("normal") && (num != null || (num = f3414m.get(strR)) == null)) {
                if (fontStyleF != null || (fontStyleF = f(strR)) == null) {
                    if (str2 != null || !strR.equals("small-caps")) {
                        break;
                    } else {
                        str2 = strR;
                    }
                }
            }
        }
        SVG.o oVarB0 = b0(strR);
        if (bVar.e('/')) {
            bVar.w();
            String strQ = bVar.q();
            if (strQ == null) {
                throw new SAXException("Invalid font style attribute: missing line-height");
            }
            g0(strQ);
            bVar.w();
        }
        style.f3266v = a0(bVar.u());
        style.f3268w = oVarB0;
        style.f3269x = Integer.valueOf(num == null ? 400 : num.intValue());
        if (fontStyleF == null) {
            fontStyleF = SVG.Style.FontStyle.Normal;
        }
        style.f3271y = fontStyleF;
        style.f3248a |= 122880;
    }

    private void a(Attributes attributes) throws SAXException {
        c("<circle>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.d dVar = new SVG.d();
        dVar.f3349a = this.f3416a;
        dVar.f3350b = this.f3417b;
        u(dVar, attributes);
        J(dVar, attributes);
        N(dVar, attributes);
        t(dVar, attributes);
        r(dVar, attributes);
        this.f3417b.i(dVar);
    }

    private static List<String> a0(String str) throws SAXException {
        b bVar = new b(str);
        ArrayList arrayList = null;
        do {
            String strP = bVar.p();
            if (strP == null) {
                strP = bVar.r(StringUtil.COMMA);
            }
            if (strP == null) {
                break;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strP);
            bVar.v();
        } while (!bVar.g());
        return arrayList;
    }

    private void b(Attributes attributes) throws SAXException {
        c("<clipPath>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.e eVar = new SVG.e();
        eVar.f3349a = this.f3416a;
        eVar.f3350b = this.f3417b;
        u(eVar, attributes);
        J(eVar, attributes);
        N(eVar, attributes);
        t(eVar, attributes);
        s(eVar, attributes);
        this.f3417b.i(eVar);
        this.f3417b = eVar;
    }

    private static SVG.o b0(String str) throws SAXException {
        if (f3413l == null) {
            k();
        }
        SVG.o oVar = f3413l.get(str);
        return oVar == null ? g0(str) : oVar;
    }

    private static SVG.Style.FontStyle c0(String str) throws SAXException {
        SVG.Style.FontStyle fontStyleF = f(str);
        if (fontStyleF != null) {
            return fontStyleF;
        }
        throw new SAXException("Invalid font-style property: " + str);
    }

    private void d(Attributes attributes) throws SAXException {
        c("<defs>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.h hVar = new SVG.h();
        hVar.f3349a = this.f3416a;
        hVar.f3350b = this.f3417b;
        u(hVar, attributes);
        J(hVar, attributes);
        N(hVar, attributes);
        this.f3417b.i(hVar);
        this.f3417b = hVar;
    }

    private static Integer d0(String str) throws SAXException {
        if (f3414m == null) {
            l();
        }
        Integer num = f3414m.get(str);
        if (num != null) {
            return num;
        }
        throw new SAXException("Invalid font-weight property: " + str);
    }

    private void e(Attributes attributes) throws SAXException {
        c("<ellipse>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.i iVar = new SVG.i();
        iVar.f3349a = this.f3416a;
        iVar.f3350b = this.f3417b;
        u(iVar, attributes);
        J(iVar, attributes);
        N(iVar, attributes);
        t(iVar, attributes);
        v(iVar, attributes);
        this.f3417b.i(iVar);
    }

    private static String e0(String str, String str2) throws SAXException {
        if (str.equals("none")) {
            return null;
        }
        if (str.startsWith("url(") && str.endsWith(")")) {
            return str.substring(4, str.length() - 1).trim();
        }
        throw new SAXException("Bad " + str2 + " attribute. Expected \"none\" or \"url()\" format");
    }

    private static SVG.Style.FontStyle f(String str) {
        if ("italic".equals(str)) {
            return SVG.Style.FontStyle.Italic;
        }
        if ("normal".equals(str)) {
            return SVG.Style.FontStyle.Normal;
        }
        if ("oblique".equals(str)) {
            return SVG.Style.FontStyle.Oblique;
        }
        return null;
    }

    private Float f0(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid offset value in <stop> (empty string)");
        }
        int length = str.length();
        boolean z11 = true;
        if (str.charAt(str.length() - 1) == '%') {
            length--;
        } else {
            z11 = false;
        }
        try {
            float fY = Y(str, 0, length);
            float f11 = 100.0f;
            if (z11) {
                fY /= 100.0f;
            }
            if (fY < 0.0f) {
                f11 = 0.0f;
            } else if (fY <= 100.0f) {
                f11 = fY;
            }
            return Float.valueOf(f11);
        } catch (NumberFormatException e11) {
            throw new SAXException("Invalid offset value in <stop>: " + str, e11);
        }
    }

    private void g(Attributes attributes) throws SAXException {
        c("<g>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.l lVar = new SVG.l();
        lVar.f3349a = this.f3416a;
        lVar.f3350b = this.f3417b;
        u(lVar, attributes);
        J(lVar, attributes);
        N(lVar, attributes);
        t(lVar, attributes);
        this.f3417b.i(lVar);
        this.f3417b = lVar;
    }

    protected static SVG.o g0(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length value (empty string)");
        }
        int length = str.length();
        SVG.Unit unitValueOf = SVG.Unit.px;
        char cCharAt = str.charAt(length - 1);
        if (cCharAt == '%') {
            length--;
            unitValueOf = SVG.Unit.percent;
        } else if (length > 2 && Character.isLetter(cCharAt) && Character.isLetter(str.charAt(length - 2))) {
            length -= 2;
            try {
                unitValueOf = SVG.Unit.valueOf(str.substring(length).toLowerCase(Locale.US));
            } catch (IllegalArgumentException unused) {
                throw new SAXException("Invalid length unit specifier: " + str);
            }
        }
        try {
            return new SVG.o(Y(str, 0, length), unitValueOf);
        } catch (NumberFormatException e11) {
            throw new SAXException("Invalid length value: " + str, e11);
        }
    }

    private void h(Attributes attributes) throws SAXException {
        c("<image>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.n nVar = new SVG.n();
        nVar.f3349a = this.f3416a;
        nVar.f3350b = this.f3417b;
        u(nVar, attributes);
        J(nVar, attributes);
        N(nVar, attributes);
        t(nVar, attributes);
        x(nVar, attributes);
        this.f3417b.i(nVar);
        this.f3417b = nVar;
    }

    private static List<SVG.o> h0(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        b bVar = new b(str);
        bVar.w();
        while (!bVar.g()) {
            Float fM = bVar.m();
            if (fM == null) {
                throw new SAXException("Invalid length list value: " + bVar.b());
            }
            SVG.Unit unitS = bVar.s();
            if (unitS == null) {
                unitS = SVG.Unit.px;
            }
            arrayList.add(new SVG.o(fM.floatValue(), unitS));
            bVar.v();
        }
        return arrayList;
    }

    private static synchronized void i() {
        HashMap<String, PreserveAspectRatio.Alignment> map = new HashMap<>(10);
        f3415n = map;
        map.put("none", PreserveAspectRatio.Alignment.None);
        f3415n.put("xMinYMin", PreserveAspectRatio.Alignment.XMinYMin);
        f3415n.put("xMidYMin", PreserveAspectRatio.Alignment.XMidYMin);
        f3415n.put("xMaxYMin", PreserveAspectRatio.Alignment.XMaxYMin);
        f3415n.put("xMinYMid", PreserveAspectRatio.Alignment.XMinYMid);
        f3415n.put("xMidYMid", PreserveAspectRatio.Alignment.XMidYMid);
        f3415n.put("xMaxYMid", PreserveAspectRatio.Alignment.XMaxYMid);
        f3415n.put("xMinYMax", PreserveAspectRatio.Alignment.XMinYMax);
        f3415n.put("xMidYMax", PreserveAspectRatio.Alignment.XMidYMax);
        f3415n.put("xMaxYMax", PreserveAspectRatio.Alignment.XMaxYMax);
    }

    private static SVG.o i0(b bVar) {
        return bVar.f(CurrentSmartMode.AUTO_MODE) ? new SVG.o(0.0f) : bVar.o();
    }

    private static synchronized void j() {
        HashMap<String, Integer> map = new HashMap<>();
        f3412k = map;
        map.put("aliceblue", 15792383);
        f3412k.put("antiquewhite", 16444375);
        f3412k.put("aqua", 65535);
        f3412k.put("aquamarine", 8388564);
        f3412k.put("azure", 15794175);
        f3412k.put("beige", 16119260);
        f3412k.put("bisque", 16770244);
        f3412k.put("black", 0);
        f3412k.put("blanchedalmond", 16772045);
        f3412k.put("blue", 255);
        f3412k.put("blueviolet", 9055202);
        f3412k.put("brown", 10824234);
        f3412k.put("burlywood", 14596231);
        f3412k.put("cadetblue", 6266528);
        f3412k.put("chartreuse", 8388352);
        f3412k.put("chocolate", 13789470);
        f3412k.put("coral", 16744272);
        f3412k.put("cornflowerblue", 6591981);
        f3412k.put("cornsilk", 16775388);
        f3412k.put("crimson", 14423100);
        f3412k.put("cyan", 65535);
        f3412k.put("darkblue", Integer.valueOf(BR.markPointName));
        f3412k.put("darkcyan", 35723);
        f3412k.put("darkgoldenrod", 12092939);
        f3412k.put("darkgray", 11119017);
        f3412k.put("darkgreen", 25600);
        f3412k.put("darkgrey", 11119017);
        f3412k.put("darkkhaki", 12433259);
        f3412k.put("darkmagenta", 9109643);
        f3412k.put("darkolivegreen", 5597999);
        f3412k.put("darkorange", 16747520);
        f3412k.put("darkorchid", 10040012);
        f3412k.put("darkred", 9109504);
        f3412k.put("darksalmon", 15308410);
        f3412k.put("darkseagreen", 9419919);
        f3412k.put("darkslateblue", 4734347);
        f3412k.put("darkslategray", 3100495);
        f3412k.put("darkslategrey", 3100495);
        f3412k.put("darkturquoise", 52945);
        f3412k.put("darkviolet", 9699539);
        f3412k.put("deeppink", 16716947);
        f3412k.put("deepskyblue", 49151);
        f3412k.put("dimgray", 6908265);
        f3412k.put("dimgrey", 6908265);
        f3412k.put("dodgerblue", 2003199);
        f3412k.put("firebrick", 11674146);
        f3412k.put("floralwhite", 16775920);
        f3412k.put("forestgreen", 2263842);
        f3412k.put("fuchsia", 16711935);
        f3412k.put("gainsboro", 14474460);
        f3412k.put("ghostwhite", 16316671);
        f3412k.put("gold", 16766720);
        f3412k.put("goldenrod", 14329120);
        f3412k.put("gray", 8421504);
        f3412k.put("green", 32768);
        f3412k.put("greenyellow", 11403055);
        f3412k.put("grey", 8421504);
        f3412k.put("honeydew", 15794160);
        f3412k.put("hotpink", 16738740);
        f3412k.put("indianred", 13458524);
        f3412k.put("indigo", 4915330);
        f3412k.put("ivory", 16777200);
        f3412k.put("khaki", 15787660);
        f3412k.put("lavender", 15132410);
        f3412k.put("lavenderblush", 16773365);
        f3412k.put("lawngreen", 8190976);
        f3412k.put("lemonchiffon", 16775885);
        f3412k.put("lightblue", 11393254);
        f3412k.put("lightcoral", 15761536);
        f3412k.put("lightcyan", 14745599);
        f3412k.put("lightgoldenrodyellow", 16448210);
        f3412k.put("lightgray", 13882323);
        f3412k.put("lightgreen", 9498256);
        f3412k.put("lightgrey", 13882323);
        f3412k.put("lightpink", 16758465);
        f3412k.put("lightsalmon", 16752762);
        f3412k.put("lightseagreen", 2142890);
        f3412k.put("lightskyblue", 8900346);
        f3412k.put("lightslategray", 7833753);
        f3412k.put("lightslategrey", 7833753);
        f3412k.put("lightsteelblue", 11584734);
        f3412k.put("lightyellow", 16777184);
        f3412k.put("lime", Integer.valueOf(MotionEventCompat.ACTION_POINTER_INDEX_MASK));
        f3412k.put("limegreen", 3329330);
        f3412k.put("linen", 16445670);
        f3412k.put("magenta", 16711935);
        f3412k.put("maroon", 8388608);
        f3412k.put("mediumaquamarine", 6737322);
        f3412k.put("mediumblue", Integer.valueOf(BR.talkViewModel));
        f3412k.put("mediumorchid", 12211667);
        f3412k.put("mediumpurple", 9662683);
        f3412k.put("mediumseagreen", 3978097);
        f3412k.put("mediumslateblue", 8087790);
        f3412k.put("mediumspringgreen", 64154);
        f3412k.put("mediumturquoise", 4772300);
        f3412k.put("mediumvioletred", 13047173);
        f3412k.put("midnightblue", 1644912);
        f3412k.put("mintcream", 16121850);
        f3412k.put("mistyrose", 16770273);
        f3412k.put("moccasin", 16770229);
        f3412k.put("navajowhite", 16768685);
        f3412k.put("navy", 128);
        f3412k.put("oldlace", 16643558);
        f3412k.put("olive", 8421376);
        f3412k.put("olivedrab", 7048739);
        f3412k.put("orange", 16753920);
        f3412k.put("orangered", 16729344);
        f3412k.put("orchid", 14315734);
        f3412k.put("palegoldenrod", 15657130);
        f3412k.put("palegreen", 10025880);
        f3412k.put("paleturquoise", 11529966);
        f3412k.put("palevioletred", 14381203);
        f3412k.put("papayawhip", 16773077);
        f3412k.put("peachpuff", 16767673);
        f3412k.put("peru", 13468991);
        f3412k.put("pink", 16761035);
        f3412k.put("plum", 14524637);
        f3412k.put("powderblue", 11591910);
        f3412k.put("purple", 8388736);
        f3412k.put("red", 16711680);
        f3412k.put("rosybrown", 12357519);
        f3412k.put("royalblue", 4286945);
        f3412k.put("saddlebrown", 9127187);
        f3412k.put("salmon", 16416882);
        f3412k.put("sandybrown", 16032864);
        f3412k.put("seagreen", 3050327);
        f3412k.put("seashell", 16774638);
        f3412k.put("sienna", 10506797);
        f3412k.put("silver", 12632256);
        f3412k.put("skyblue", 8900331);
        f3412k.put("slateblue", 6970061);
        f3412k.put("slategray", 7372944);
        f3412k.put("slategrey", 7372944);
        f3412k.put("snow", 16775930);
        f3412k.put("springgreen", 65407);
        f3412k.put("steelblue", 4620980);
        f3412k.put("tan", 13808780);
        f3412k.put("teal", 32896);
        f3412k.put("thistle", 14204888);
        f3412k.put("tomato", 16737095);
        f3412k.put("turquoise", 4251856);
        f3412k.put("violet", 15631086);
        f3412k.put("wheat", 16113331);
        f3412k.put("white", 16777215);
        f3412k.put("whitesmoke", 16119285);
        f3412k.put("yellow", 16776960);
        f3412k.put("yellowgreen", 10145074);
    }

    private static float j0(String str) throws SAXException {
        float fX = X(str);
        float f11 = 0.0f;
        if (fX >= 0.0f) {
            f11 = 1.0f;
            if (fX <= 1.0f) {
                return fX;
            }
        }
        return f11;
    }

    private static synchronized void k() {
        HashMap<String, SVG.o> map = new HashMap<>(9);
        f3413l = map;
        SVG.Unit unit = SVG.Unit.pt;
        map.put("xx-small", new SVG.o(0.694f, unit));
        f3413l.put("x-small", new SVG.o(0.833f, unit));
        f3413l.put("small", new SVG.o(10.0f, unit));
        f3413l.put("medium", new SVG.o(12.0f, unit));
        f3413l.put("large", new SVG.o(14.4f, unit));
        f3413l.put("x-large", new SVG.o(17.3f, unit));
        f3413l.put("xx-large", new SVG.o(20.7f, unit));
        HashMap<String, SVG.o> map2 = f3413l;
        SVG.Unit unit2 = SVG.Unit.percent;
        map2.put("smaller", new SVG.o(83.33f, unit2));
        f3413l.put("larger", new SVG.o(120.0f, unit2));
    }

    private static Boolean k0(String str) throws SAXException {
        if ("visible".equals(str) || CurrentSmartMode.AUTO_MODE.equals(str)) {
            return Boolean.TRUE;
        }
        if ("hidden".equals(str) || "scroll".equals(str)) {
            return Boolean.FALSE;
        }
        throw new SAXException("Invalid toverflow property: " + str);
    }

    private static synchronized void l() {
        HashMap<String, Integer> map = new HashMap<>(13);
        f3414m = map;
        map.put("normal", 400);
        f3414m.put("bold", 700);
        f3414m.put("bolder", 1);
        f3414m.put("lighter", -1);
        f3414m.put("100", 100);
        f3414m.put("200", 200);
        f3414m.put("300", 300);
        f3414m.put("400", 400);
        f3414m.put("500", 500);
        f3414m.put("600", 600);
        f3414m.put("700", 700);
        f3414m.put("800", 800);
        f3414m.put("900", Integer.valueOf(TDPDefine.TDP_BROADCAST_DEFAULT_END_WAIT_TIMEOUT_MILLIS));
    }

    private static SVG.m0 l0(String str, String str2) throws SAXException {
        if (!str.startsWith("url(")) {
            return V(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf != -1) {
            String strTrim = str.substring(4, iIndexOf).trim();
            String strTrim2 = str.substring(iIndexOf + 1).trim();
            return new SVG.t(strTrim, strTrim2.length() > 0 ? V(strTrim2) : null);
        }
        throw new SAXException("Bad " + str2 + " attribute. Unterminated url() reference");
    }

    private void m(Attributes attributes) throws SAXException {
        c("<line>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.p pVar = new SVG.p();
        pVar.f3349a = this.f3416a;
        pVar.f3350b = this.f3417b;
        u(pVar, attributes);
        J(pVar, attributes);
        N(pVar, attributes);
        t(pVar, attributes);
        y(pVar, attributes);
        this.f3417b.i(pVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x03f1, code lost:
    
        android.util.Log.e("SVGParser", "Bad path coords for " + ((char) r12) + " path segment");
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03de A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.caverock.androidsvg.SVG.v m0(java.lang.String r20) throws org.xml.sax.SAXException {
        /*
            Method dump skipped, instruction units count: 1114
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.m0(java.lang.String):com.caverock.androidsvg.SVG$v");
    }

    private void n(Attributes attributes) throws SAXException {
        c("<linearGradiant>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.k0 k0Var = new SVG.k0();
        k0Var.f3349a = this.f3416a;
        k0Var.f3350b = this.f3417b;
        u(k0Var, attributes);
        J(k0Var, attributes);
        w(k0Var, attributes);
        z(k0Var, attributes);
        this.f3417b.i(k0Var);
        this.f3417b = k0Var;
    }

    private static void n0(SVG.n0 n0Var, String str) throws SAXException {
        PreserveAspectRatio.Scale scale;
        if (f3415n == null) {
            i();
        }
        b bVar = new b(str);
        bVar.w();
        String strQ = bVar.q();
        if ("defer".equals(strQ)) {
            bVar.w();
            strQ = bVar.q();
        }
        PreserveAspectRatio.Alignment alignment = f3415n.get(strQ);
        bVar.w();
        if (bVar.g()) {
            scale = null;
        } else {
            String strQ2 = bVar.q();
            if (strQ2.equals("meet")) {
                scale = PreserveAspectRatio.Scale.Meet;
            } else {
                if (!strQ2.equals("slice")) {
                    throw new SAXException("Invalid preserveAspectRatio definition: " + str);
                }
                scale = PreserveAspectRatio.Scale.Slice;
            }
        }
        n0Var.f3357o = new PreserveAspectRatio(alignment, scale);
    }

    private void o(Attributes attributes) throws SAXException {
        c("<marker>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.q qVar = new SVG.q();
        qVar.f3349a = this.f3416a;
        qVar.f3350b = this.f3417b;
        u(qVar, attributes);
        J(qVar, attributes);
        t(qVar, attributes);
        P(qVar, attributes);
        A(qVar, attributes);
        this.f3417b.i(qVar);
        this.f3417b = qVar;
    }

    private static Set<String> o0(String str) throws SAXException {
        b bVar = new b(str);
        HashSet hashSet = new HashSet();
        while (!bVar.g()) {
            String strQ = bVar.q();
            if (strQ.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                hashSet.add(strQ.substring(35));
            } else {
                hashSet.add("UNSUPPORTED");
            }
            bVar.w();
        }
        return hashSet;
    }

    private void p(Attributes attributes) throws SAXException {
        c("<mask>", new Object[0]);
        if (this.f3417b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        SVG.r rVar = new SVG.r();
        rVar.f3349a = this.f3416a;
        rVar.f3350b = this.f3417b;
        u(rVar, attributes);
        J(rVar, attributes);
        t(rVar, attributes);
        B(rVar, attributes);
        this.f3417b.i(rVar);
        this.f3417b = rVar;
    }

    private static Set<String> p0(String str) throws SAXException {
        b bVar = new b(str);
        HashSet hashSet = new HashSet();
        while (!bVar.g()) {
            hashSet.add(bVar.q());
            bVar.w();
        }
        return hashSet;
    }

    private static SVG.o[] q0(String str) throws SAXException {
        SVG.o oVarO;
        b bVar = new b(str);
        bVar.w();
        if (bVar.g() || (oVarO = bVar.o()) == null) {
            return null;
        }
        if (oVarO.k()) {
            throw new SAXException("Invalid stroke-dasharray. Dash segemnts cannot be negative: " + str);
        }
        float fD = oVarO.d();
        ArrayList arrayList = new ArrayList();
        arrayList.add(oVarO);
        while (!bVar.g()) {
            bVar.v();
            SVG.o oVarO2 = bVar.o();
            if (oVarO2 == null) {
                throw new SAXException("Invalid stroke-dasharray. Non-Length content found: " + str);
            }
            if (oVarO2.k()) {
                throw new SAXException("Invalid stroke-dasharray. Dash segemnts cannot be negative: " + str);
            }
            arrayList.add(oVarO2);
            fD += oVarO2.d();
        }
        if (fD == 0.0f) {
            return null;
        }
        return (SVG.o[]) arrayList.toArray(new SVG.o[arrayList.size()]);
    }

    private void r(SVG.d dVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 12:
                    dVar.f3305o = g0(strTrim);
                    break;
                case 13:
                    dVar.f3306p = g0(strTrim);
                    break;
                case 14:
                    SVG.o oVarG0 = g0(strTrim);
                    dVar.f3307q = oVarG0;
                    if (oVarG0.k()) {
                        throw new SAXException("Invalid <circle> element. r cannot be negative");
                    }
                    break;
                    break;
            }
        }
    }

    private static SVG.Style.LineCaps r0(String str) throws SAXException {
        if ("butt".equals(str)) {
            return SVG.Style.LineCaps.Butt;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineCaps.Round;
        }
        if ("square".equals(str)) {
            return SVG.Style.LineCaps.Square;
        }
        throw new SAXException("Invalid stroke-linecap property: " + str);
    }

    private void s(SVG.e eVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            if (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()] == 38) {
                if ("objectBoundingBox".equals(strTrim)) {
                    eVar.f3313p = Boolean.FALSE;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute clipPathUnits");
                    }
                    eVar.f3313p = Boolean.TRUE;
                }
            }
        }
    }

    private static SVG.Style.LineJoin s0(String str) throws SAXException {
        if ("miter".equals(str)) {
            return SVG.Style.LineJoin.Miter;
        }
        if ("round".equals(str)) {
            return SVG.Style.LineJoin.Round;
        }
        if ("bevel".equals(str)) {
            return SVG.Style.LineJoin.Bevel;
        }
        throw new SAXException("Invalid stroke-linejoin property: " + str);
    }

    private void t(SVG.e0 e0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 21:
                    e0Var.h(o0(strTrim));
                    break;
                case 22:
                    e0Var.k(strTrim);
                    break;
                case 23:
                    e0Var.e(u0(strTrim));
                    break;
                case 24:
                    e0Var.j(p0(strTrim));
                    break;
                case 25:
                    List<String> listA0 = a0(strTrim);
                    e0Var.c(listA0 != null ? new HashSet(listA0) : new HashSet(0));
                    break;
            }
        }
    }

    private static void t0(SVG.j0 j0Var, String str) throws SAXException {
        b bVar = new b(str.replaceAll("/\\*.*?\\*/", ""));
        while (true) {
            String strR = bVar.r(':');
            bVar.w();
            if (!bVar.e(':')) {
                return;
            }
            bVar.w();
            String strR2 = bVar.r(';');
            if (strR2 == null) {
                return;
            }
            bVar.w();
            if (bVar.g() || bVar.e(';')) {
                if (j0Var.f3341f == null) {
                    j0Var.f3341f = new SVG.Style();
                }
                F0(j0Var.f3341f, strR, strR2);
                bVar.w();
            }
        }
    }

    private void u(SVG.j0 j0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String qName = attributes.getQName(i11);
            if (qName.equals("id") || qName.equals("xml:id")) {
                j0Var.f3338c = attributes.getValue(i11).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i11).trim();
                if ("default".equals(strTrim)) {
                    j0Var.f3339d = Boolean.FALSE;
                    return;
                } else {
                    if ("preserve".equals(strTrim)) {
                        j0Var.f3339d = Boolean.TRUE;
                        return;
                    }
                    throw new SAXException("Invalid value for \"xml:space\" attribute: " + strTrim);
                }
            }
        }
    }

    private static Set<String> u0(String str) throws SAXException {
        b bVar = new b(str);
        HashSet hashSet = new HashSet();
        while (!bVar.g()) {
            String strQ = bVar.q();
            int iIndexOf = strQ.indexOf(45);
            if (iIndexOf != -1) {
                strQ = strQ.substring(0, iIndexOf);
            }
            hashSet.add(new Locale(strQ, "", "").getLanguage());
            bVar.w();
        }
        return hashSet;
    }

    private void v(SVG.i iVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 10:
                    SVG.o oVarG0 = g0(strTrim);
                    iVar.f3330q = oVarG0;
                    if (oVarG0.k()) {
                        throw new SAXException("Invalid <ellipse> element. rx cannot be negative");
                    }
                    break;
                    break;
                case 11:
                    SVG.o oVarG02 = g0(strTrim);
                    iVar.f3331r = oVarG02;
                    if (oVarG02.k()) {
                        throw new SAXException("Invalid <ellipse> element. ry cannot be negative");
                    }
                    break;
                    break;
                case 12:
                    iVar.f3328o = g0(strTrim);
                    break;
                case 13:
                    iVar.f3329p = g0(strTrim);
                    break;
            }
        }
    }

    private static SVG.Style.TextAnchor v0(String str) throws SAXException {
        if ("start".equals(str)) {
            return SVG.Style.TextAnchor.Start;
        }
        if (LoadInfoBean.LoadLevel.MIDDLE.equals(str)) {
            return SVG.Style.TextAnchor.Middle;
        }
        if ("end".equals(str)) {
            return SVG.Style.TextAnchor.End;
        }
        throw new SAXException("Invalid text-anchor property: " + str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0081, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void w(com.caverock.androidsvg.SVG.j r5, org.xml.sax.Attributes r6) throws org.xml.sax.SAXException {
        /*
            r4 = this;
            r0 = 0
        L1:
            int r1 = r6.getLength()
            if (r0 >= r1) goto L85
            java.lang.String r1 = r6.getValue(r0)
            java.lang.String r1 = r1.trim()
            int[] r2 = com.caverock.androidsvg.SVGParser.a.f3450b
            java.lang.String r3 = r6.getLocalName(r0)
            com.caverock.androidsvg.SVGParser$SVGAttr r3 = com.caverock.androidsvg.SVGParser.SVGAttr.fromString(r3)
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 6
            if (r2 == r3) goto L72
            switch(r2) {
                case 32: goto L50;
                case 33: goto L49;
                case 34: goto L26;
                default: goto L25;
            }
        L25:
            goto L81
        L26:
            com.caverock.androidsvg.SVG$GradientSpread r2 = com.caverock.androidsvg.SVG.GradientSpread.valueOf(r1)     // Catch: java.lang.IllegalArgumentException -> L2d
            r5.f3336k = r2     // Catch: java.lang.IllegalArgumentException -> L2d
            goto L81
        L2d:
            org.xml.sax.SAXException r5 = new org.xml.sax.SAXException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "Invalid spreadMethod attribute. \""
            r6.append(r0)
            r6.append(r1)
            java.lang.String r0 = "\" is not a valid value."
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L49:
            android.graphics.Matrix r1 = r4.y0(r1)
            r5.f3335j = r1
            goto L81
        L50:
            java.lang.String r2 = "objectBoundingBox"
            boolean r2 = r2.equals(r1)
            if (r2 == 0) goto L5d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r5.f3334i = r1
            goto L81
        L5d:
            java.lang.String r2 = "userSpaceOnUse"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L6a
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            r5.f3334i = r1
            goto L81
        L6a:
            org.xml.sax.SAXException r5 = new org.xml.sax.SAXException
            java.lang.String r6 = "Invalid value for attribute gradientUnits"
            r5.<init>(r6)
            throw r5
        L72:
            java.lang.String r2 = "http://www.w3.org/1999/xlink"
            java.lang.String r3 = r6.getURI(r0)
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L7f
            goto L81
        L7f:
            r5.f3337l = r1
        L81:
            int r0 = r0 + 1
            goto L1
        L85:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVGParser.w(com.caverock.androidsvg.SVG$j, org.xml.sax.Attributes):void");
    }

    private static SVG.Style.TextDecoration w0(String str) throws SAXException {
        if ("none".equals(str)) {
            return SVG.Style.TextDecoration.None;
        }
        if ("underline".equals(str)) {
            return SVG.Style.TextDecoration.Underline;
        }
        if ("overline".equals(str)) {
            return SVG.Style.TextDecoration.Overline;
        }
        if ("line-through".equals(str)) {
            return SVG.Style.TextDecoration.LineThrough;
        }
        if ("blink".equals(str)) {
            return SVG.Style.TextDecoration.Blink;
        }
        throw new SAXException("Invalid text-decoration property: " + str);
    }

    private void x(SVG.n nVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            int i12 = a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()];
            if (i12 == 1) {
                nVar.f3352q = g0(strTrim);
            } else if (i12 == 2) {
                nVar.f3353r = g0(strTrim);
            } else if (i12 == 3) {
                SVG.o oVarG0 = g0(strTrim);
                nVar.f3354s = oVarG0;
                if (oVarG0.k()) {
                    throw new SAXException("Invalid <use> element. width cannot be negative");
                }
            } else if (i12 == 4) {
                SVG.o oVarG02 = g0(strTrim);
                nVar.f3355t = oVarG02;
                if (oVarG02.k()) {
                    throw new SAXException("Invalid <use> element. height cannot be negative");
                }
            } else if (i12 != 6) {
                if (i12 == 7) {
                    n0(nVar, strTrim);
                }
            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i11))) {
                nVar.f3351p = strTrim;
            }
        }
    }

    private static SVG.Style.TextDirection x0(String str) throws SAXException {
        if ("ltr".equals(str)) {
            return SVG.Style.TextDirection.LTR;
        }
        if ("rtl".equals(str)) {
            return SVG.Style.TextDirection.RTL;
        }
        throw new SAXException("Invalid direction property: " + str);
    }

    private void y(SVG.p pVar, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 15:
                    pVar.f3365o = g0(strTrim);
                    break;
                case 16:
                    pVar.f3366p = g0(strTrim);
                    break;
                case 17:
                    pVar.f3367q = g0(strTrim);
                    break;
                case 18:
                    pVar.f3368r = g0(strTrim);
                    break;
            }
        }
    }

    private Matrix y0(String str) throws SAXException {
        Matrix matrix = new Matrix();
        b bVar = new b(str);
        bVar.w();
        while (!bVar.g()) {
            String strN = bVar.n();
            if (strN == null) {
                throw new SAXException("Bad transform function encountered in transform list: " + str);
            }
            if (strN.equals("matrix")) {
                bVar.w();
                Float fM = bVar.m();
                bVar.v();
                Float fM2 = bVar.m();
                bVar.v();
                Float fM3 = bVar.m();
                bVar.v();
                Float fM4 = bVar.m();
                bVar.v();
                Float fM5 = bVar.m();
                bVar.v();
                Float fM6 = bVar.m();
                bVar.w();
                if (fM6 == null || !bVar.e(')')) {
                    throw new SAXException("Invalid transform list: " + str);
                }
                Matrix matrix2 = new Matrix();
                matrix2.setValues(new float[]{fM.floatValue(), fM3.floatValue(), fM5.floatValue(), fM2.floatValue(), fM4.floatValue(), fM6.floatValue(), 0.0f, 0.0f, 1.0f});
                matrix.preConcat(matrix2);
            } else if (strN.equals("translate")) {
                bVar.w();
                Float fM7 = bVar.m();
                Float fT = bVar.t();
                bVar.w();
                if (fM7 == null || !bVar.e(')')) {
                    throw new SAXException("Invalid transform list: " + str);
                }
                if (fT == null) {
                    matrix.preTranslate(fM7.floatValue(), 0.0f);
                } else {
                    matrix.preTranslate(fM7.floatValue(), fT.floatValue());
                }
            } else if (strN.equals("scale")) {
                bVar.w();
                Float fM8 = bVar.m();
                Float fT2 = bVar.t();
                bVar.w();
                if (fM8 == null || !bVar.e(')')) {
                    throw new SAXException("Invalid transform list: " + str);
                }
                if (fT2 == null) {
                    matrix.preScale(fM8.floatValue(), fM8.floatValue());
                } else {
                    matrix.preScale(fM8.floatValue(), fT2.floatValue());
                }
            } else if (strN.equals(FFmpegMediaMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)) {
                bVar.w();
                Float fM9 = bVar.m();
                Float fT3 = bVar.t();
                Float fT4 = bVar.t();
                bVar.w();
                if (fM9 == null || !bVar.e(')')) {
                    throw new SAXException("Invalid transform list: " + str);
                }
                if (fT3 == null) {
                    matrix.preRotate(fM9.floatValue());
                } else {
                    if (fT4 == null) {
                        throw new SAXException("Invalid transform list: " + str);
                    }
                    matrix.preRotate(fM9.floatValue(), fT3.floatValue(), fT4.floatValue());
                }
            } else if (strN.equals("skewX")) {
                bVar.w();
                Float fM10 = bVar.m();
                bVar.w();
                if (fM10 == null || !bVar.e(')')) {
                    throw new SAXException("Invalid transform list: " + str);
                }
                matrix.preSkew((float) Math.tan(Math.toRadians(fM10.floatValue())), 0.0f);
            } else {
                if (!strN.equals("skewY")) {
                    throw new SAXException("Invalid transform list fn: " + strN + ")");
                }
                bVar.w();
                Float fM11 = bVar.m();
                bVar.w();
                if (fM11 == null || !bVar.e(')')) {
                    throw new SAXException("Invalid transform list: " + str);
                }
                matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fM11.floatValue())));
            }
            if (bVar.g()) {
                break;
            }
            bVar.v();
        }
        return matrix;
    }

    private void z(SVG.k0 k0Var, Attributes attributes) throws SAXException {
        for (int i11 = 0; i11 < attributes.getLength(); i11++) {
            String strTrim = attributes.getValue(i11).trim();
            switch (a.f3450b[SVGAttr.fromString(attributes.getLocalName(i11)).ordinal()]) {
                case 15:
                    k0Var.f3344m = g0(strTrim);
                    break;
                case 16:
                    k0Var.f3345n = g0(strTrim);
                    break;
                case 17:
                    k0Var.f3346o = g0(strTrim);
                    break;
                case 18:
                    k0Var.f3347p = g0(strTrim);
                    break;
            }
        }
    }

    private static SVG.Style.VectorEffect z0(String str) throws SAXException {
        if ("none".equals(str)) {
            return SVG.Style.VectorEffect.None;
        }
        if ("non-scaling-stroke".equals(str)) {
            return SVG.Style.VectorEffect.NonScalingStroke;
        }
        throw new SAXException("Invalid vector-effect property: " + str);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i11, int i12) throws SAXException {
        if (this.f3418c) {
            return;
        }
        if (this.f3420e) {
            if (this.f3422g == null) {
                this.f3422g = new StringBuilder(i12);
            }
            this.f3422g.append(cArr, i11, i12);
            return;
        }
        if (this.f3423h) {
            if (this.f3424i == null) {
                this.f3424i = new StringBuilder(i12);
            }
            this.f3424i.append(cArr, i11, i12);
            return;
        }
        SVG.h0 h0Var = this.f3417b;
        if (h0Var instanceof SVG.w0) {
            SVG.f0 f0Var = (SVG.f0) h0Var;
            int size = f0Var.f3316i.size();
            SVG.l0 l0Var = size == 0 ? null : f0Var.f3316i.get(size - 1);
            if (!(l0Var instanceof SVG.a1)) {
                ((SVG.f0) this.f3417b).i(new SVG.a1(new String(cArr, i11, i12)));
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            SVG.a1 a1Var = (SVG.a1) l0Var;
            sb2.append(a1Var.f3289c);
            sb2.append(new String(cArr, i11, i12));
            a1Var.f3289c = sb2.toString();
        }
    }

    @Override // org.xml.sax.ext.DefaultHandler2, org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i11, int i12) throws SAXException {
        if (!this.f3418c && this.f3423h) {
            if (this.f3424i == null) {
                this.f3424i = new StringBuilder(i12);
            }
            this.f3424i.append(cArr, i11, i12);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        if (this.f3418c) {
            int i11 = this.f3419d - 1;
            this.f3419d = i11;
            if (i11 == 0) {
                this.f3418c = false;
                return;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            int i12 = a.f3449a[SVGElem.fromString(str2).ordinal()];
            if (i12 != 1 && i12 != 2 && i12 != 4 && i12 != 5 && i12 != 13 && i12 != 14) {
                switch (i12) {
                    case 22:
                    case 23:
                        this.f3420e = false;
                        SVGElem sVGElem = this.f3421f;
                        if (sVGElem == SVGElem.title) {
                            this.f3416a.r(this.f3422g.toString());
                        } else if (sVGElem == SVGElem.desc) {
                            this.f3416a.p(this.f3422g.toString());
                        }
                        this.f3422g.setLength(0);
                        break;
                    case 30:
                        StringBuilder sb2 = this.f3424i;
                        if (sb2 != null) {
                            this.f3423h = false;
                            Q(sb2.toString());
                            this.f3424i.setLength(0);
                        }
                        break;
                }
                return;
            }
            this.f3417b = ((SVG.l0) this.f3417b).f3350b;
        }
    }

    protected SVG q(InputStream inputStream) throws SVGParseException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i11 = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i11 == 35615) {
                inputStream = new GZIPInputStream(inputStream);
            }
        } catch (IOException unused) {
        }
        try {
            try {
                try {
                    XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                    xMLReader.setContentHandler(this);
                    xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", this);
                    xMLReader.parse(new InputSource(inputStream));
                    return this.f3416a;
                } catch (IOException e11) {
                    throw new SVGParseException("File error", e11);
                } catch (SAXException e12) {
                    throw new SVGParseException("SVG parse error: " + e12.getMessage(), e12);
                }
            } catch (ParserConfigurationException e13) {
                throw new SVGParseException("XML Parser problem", e13);
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.f3416a = new SVG();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (this.f3418c) {
            this.f3419d++;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            SVGElem sVGElemFromString = SVGElem.fromString(str2);
            switch (a.f3449a[sVGElemFromString.ordinal()]) {
                case 1:
                    L0(attributes);
                    break;
                case 2:
                case 3:
                    g(attributes);
                    break;
                case 4:
                    d(attributes);
                    break;
                case 5:
                    R0(attributes);
                    break;
                case 6:
                    B0(attributes);
                    break;
                case 7:
                    H0(attributes);
                    break;
                case 8:
                    a(attributes);
                    break;
                case 9:
                    e(attributes);
                    break;
                case 10:
                    m(attributes);
                    break;
                case 11:
                    E0(attributes);
                    break;
                case 12:
                    D0(attributes);
                    break;
                case 13:
                    N0(attributes);
                    break;
                case 14:
                    Q0(attributes);
                    break;
                case 15:
                    P0(attributes);
                    break;
                case 16:
                    T0(attributes);
                    break;
                case 17:
                    M0(attributes);
                    break;
                case 18:
                    o(attributes);
                    break;
                case 19:
                    n(attributes);
                    break;
                case 20:
                    G0(attributes);
                    break;
                case 21:
                    J0(attributes);
                    break;
                case 22:
                case 23:
                    this.f3420e = true;
                    this.f3421f = sVGElemFromString;
                    break;
                case 24:
                    b(attributes);
                    break;
                case 25:
                    O0(attributes);
                    break;
                case 26:
                    C0(attributes);
                    break;
                case 27:
                    h(attributes);
                    break;
                case 28:
                    S0(attributes);
                    break;
                case 29:
                    p(attributes);
                    break;
                case 30:
                    K0(attributes);
                    break;
                case 31:
                    I0(attributes);
                    break;
                default:
                    this.f3418c = true;
                    this.f3419d = 1;
                    break;
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
    }

    private void c(String str, Object... objArr) {
    }
}
