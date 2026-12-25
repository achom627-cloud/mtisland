package defpackage;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p26 implements Serializable {
    public final Pattern U;

    public p26(String str, int i) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str, 66);
        patternCompile.getClass();
        this.U = patternCompile;
    }

    public final hm4 a(String str, int i) {
        str.getClass();
        Matcher matcherRegion = this.U.matcher(str).useAnchoringBounds(false).useTransparentBounds(true).region(i, str.length());
        if (matcherRegion.lookingAt()) {
            return new hm4(matcherRegion, str);
        }
        return null;
    }

    public final hm4 b(String str) {
        str.getClass();
        Matcher matcher = this.U.matcher(str);
        matcher.getClass();
        if (matcher.matches()) {
            return new hm4(matcher, str);
        }
        return null;
    }

    public final boolean c(CharSequence charSequence) {
        charSequence.getClass();
        return this.U.matcher(charSequence).matches();
    }

    public final String toString() {
        String string = this.U.toString();
        string.getClass();
        return string;
    }

    public p26(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this.U = patternCompile;
    }
}
