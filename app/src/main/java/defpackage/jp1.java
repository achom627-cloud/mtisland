package defpackage;

import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jp1 {
    public static final /* synthetic */ int a = 0;

    static {
        bt.K(new String[]{"json", "ld+json", "xml", "xhtml+xml", "rss+xml", "atom+xml", "x-www-form-urlencoded", "svg+xml"});
    }

    public static final Charset a(gp1 gp1Var) {
        gp1Var.getClass();
        String strB = gp1Var.b("charset");
        if (strB == null) {
            return null;
        }
        try {
            Charset charset = fa1.a;
            Charset charsetForName = Charset.forName(strB);
            charsetForName.getClass();
            return charsetForName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static final gp1 b(gp1 gp1Var, Charset charset) {
        gp1Var.getClass();
        charset.getClass();
        String lowerCase = gp1Var.c.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (!lowerCase.equals("text")) {
            return gp1Var;
        }
        String strName = charset.name();
        strName.getClass();
        return gp1Var.c(strName);
    }
}
