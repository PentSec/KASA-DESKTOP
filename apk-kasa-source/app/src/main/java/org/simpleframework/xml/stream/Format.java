package org.simpleframework.xml.stream;

/* JADX INFO: loaded from: classes8.dex */
public class Format {
    private final int indent;
    private final String prolog;
    private final Style style;
    private final Verbosity verbosity;

    public Format() {
        this(3);
    }

    public int getIndent() {
        return this.indent;
    }

    public String getProlog() {
        return this.prolog;
    }

    public Style getStyle() {
        return this.style;
    }

    public Verbosity getVerbosity() {
        return this.verbosity;
    }

    public Format(int i11) {
        this(i11, (String) null, new IdentityStyle());
    }

    public Format(String str) {
        this(3, str);
    }

    public Format(int i11, String str) {
        this(i11, str, new IdentityStyle());
    }

    public Format(Verbosity verbosity) {
        this(3, verbosity);
    }

    public Format(int i11, Verbosity verbosity) {
        this(i11, new IdentityStyle(), verbosity);
    }

    public Format(Style style) {
        this(3, style);
    }

    public Format(Style style, Verbosity verbosity) {
        this(3, style, verbosity);
    }

    public Format(int i11, Style style) {
        this(i11, (String) null, style);
    }

    public Format(int i11, Style style, Verbosity verbosity) {
        this(i11, null, style, verbosity);
    }

    public Format(int i11, String str, Style style) {
        this(i11, str, style, Verbosity.HIGH);
    }

    public Format(int i11, String str, Style style, Verbosity verbosity) {
        this.verbosity = verbosity;
        this.prolog = str;
        this.indent = i11;
        this.style = style;
    }
}
