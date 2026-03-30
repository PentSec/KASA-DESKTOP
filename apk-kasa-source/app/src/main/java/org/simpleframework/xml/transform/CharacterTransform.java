package org.simpleframework.xml.transform;

/* JADX INFO: loaded from: classes8.dex */
class CharacterTransform implements Transform<Character> {
    CharacterTransform() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.simpleframework.xml.transform.Transform
    public Character read(String str) throws Exception {
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new InvalidFormatException("Cannot convert '%s' to a character", str);
    }

    @Override // org.simpleframework.xml.transform.Transform
    public String write(Character ch2) throws Exception {
        return ch2.toString();
    }
}
