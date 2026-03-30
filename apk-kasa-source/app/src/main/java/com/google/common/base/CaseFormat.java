package com.google.common.base;

import java.io.Serializable;
import java.util.Objects;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'LOWER_UNDERSCORE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CaseFormat {
    public static final CaseFormat LOWER_CAMEL;
    public static final CaseFormat LOWER_UNDERSCORE;
    public static final CaseFormat UPPER_CAMEL;
    public static final CaseFormat UPPER_UNDERSCORE;
    private final b wordBoundary;
    private final String wordSeparator;
    public static final CaseFormat LOWER_HYPHEN = new CaseFormat("LOWER_HYPHEN", 0, b.f('-'), "-") { // from class: com.google.common.base.CaseFormat.1
        @Override // com.google.common.base.CaseFormat
        String convert(CaseFormat format, String s11) {
            return format == CaseFormat.LOWER_UNDERSCORE ? s11.replace('-', '_') : format == CaseFormat.UPPER_UNDERSCORE ? a.g(s11.replace('-', '_')) : super.convert(format, s11);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeWord(String word) {
            return a.e(word);
        }
    };
    private static final /* synthetic */ CaseFormat[] $VALUES = $values();

    private static final class StringConverter extends Converter<String, String> implements Serializable {
        private static final long serialVersionUID = 0;
        private final CaseFormat sourceFormat;
        private final CaseFormat targetFormat;

        StringConverter(CaseFormat sourceFormat, CaseFormat targetFormat) {
            this.sourceFormat = (CaseFormat) l.r(sourceFormat);
            this.targetFormat = (CaseFormat) l.r(targetFormat);
        }

        @Override // com.google.common.base.Converter, com.google.common.base.e
        public boolean equals(Object object) {
            if (!(object instanceof StringConverter)) {
                return false;
            }
            StringConverter stringConverter = (StringConverter) object;
            return this.sourceFormat.equals(stringConverter.sourceFormat) && this.targetFormat.equals(stringConverter.targetFormat);
        }

        public int hashCode() {
            return this.sourceFormat.hashCode() ^ this.targetFormat.hashCode();
        }

        public String toString() {
            return this.sourceFormat + ".converterTo(" + this.targetFormat + ")";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public String doBackward(String s11) {
            return this.targetFormat.to(this.sourceFormat, s11);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.Converter
        public String doForward(String s11) {
            return this.sourceFormat.to(this.targetFormat, s11);
        }
    }

    private static /* synthetic */ CaseFormat[] $values() {
        return new CaseFormat[]{LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE};
    }

    static {
        String str = "_";
        LOWER_UNDERSCORE = new CaseFormat("LOWER_UNDERSCORE", 1, b.f('_'), str) { // from class: com.google.common.base.CaseFormat.2
            @Override // com.google.common.base.CaseFormat
            String convert(CaseFormat format, String s11) {
                return format == CaseFormat.LOWER_HYPHEN ? s11.replace('_', '-') : format == CaseFormat.UPPER_UNDERSCORE ? a.g(s11) : super.convert(format, s11);
            }

            @Override // com.google.common.base.CaseFormat
            String normalizeWord(String word) {
                return a.e(word);
            }
        };
        String str2 = "";
        LOWER_CAMEL = new CaseFormat("LOWER_CAMEL", 2, b.d('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.3
            @Override // com.google.common.base.CaseFormat
            String normalizeFirstWord(String word) {
                return a.e(word);
            }

            @Override // com.google.common.base.CaseFormat
            String normalizeWord(String word) {
                return CaseFormat.firstCharOnlyToUpper(word);
            }
        };
        UPPER_CAMEL = new CaseFormat("UPPER_CAMEL", 3, b.d('A', 'Z'), str2) { // from class: com.google.common.base.CaseFormat.4
            @Override // com.google.common.base.CaseFormat
            String normalizeWord(String word) {
                return CaseFormat.firstCharOnlyToUpper(word);
            }
        };
        UPPER_UNDERSCORE = new CaseFormat("UPPER_UNDERSCORE", 4, b.f('_'), str) { // from class: com.google.common.base.CaseFormat.5
            @Override // com.google.common.base.CaseFormat
            String convert(CaseFormat format, String s11) {
                return format == CaseFormat.LOWER_HYPHEN ? a.e(s11.replace('_', '-')) : format == CaseFormat.LOWER_UNDERSCORE ? a.e(s11) : super.convert(format, s11);
            }

            @Override // com.google.common.base.CaseFormat
            String normalizeWord(String word) {
                return a.g(word);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String word) {
        if (word.isEmpty()) {
            return word;
        }
        return a.f(word.charAt(0)) + a.e(word.substring(1));
    }

    public static CaseFormat valueOf(String name) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, name);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) $VALUES.clone();
    }

    String convert(CaseFormat format, String s11) {
        StringBuilder sb2 = null;
        int length = 0;
        int iE = -1;
        while (true) {
            iE = this.wordBoundary.e(s11, iE + 1);
            if (iE == -1) {
                break;
            }
            if (length == 0) {
                sb2 = new StringBuilder(s11.length() + (format.wordSeparator.length() * 4));
                sb2.append(format.normalizeFirstWord(s11.substring(length, iE)));
            } else {
                Objects.requireNonNull(sb2);
                sb2.append(format.normalizeWord(s11.substring(length, iE)));
            }
            sb2.append(format.wordSeparator);
            length = this.wordSeparator.length() + iE;
        }
        if (length == 0) {
            return format.normalizeFirstWord(s11);
        }
        Objects.requireNonNull(sb2);
        sb2.append(format.normalizeWord(s11.substring(length)));
        return sb2.toString();
    }

    public Converter<String, String> converterTo(CaseFormat targetFormat) {
        return new StringConverter(this, targetFormat);
    }

    String normalizeFirstWord(String word) {
        return normalizeWord(word);
    }

    abstract String normalizeWord(String word);

    public final String to(CaseFormat format, String str) {
        l.r(format);
        l.r(str);
        return format == this ? str : convert(format, str);
    }

    private CaseFormat(String $enum$name, int $enum$ordinal, b wordBoundary, String wordSeparator) {
        this.wordBoundary = wordBoundary;
        this.wordSeparator = wordSeparator;
    }
}
