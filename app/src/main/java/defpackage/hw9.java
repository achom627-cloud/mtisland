package defpackage;

import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hw9 {
    public static final hm4 a(Matcher matcher, int i, CharSequence charSequence) {
        if (matcher.find(i)) {
            return new hm4(matcher, charSequence);
        }
        return null;
    }

    public static final void b(ra3 ra3Var, n93 n93Var) {
        n93Var.getClass();
        qj7.f(2, n93Var);
        n93Var.k(ra3Var, 1);
    }

    public static final lu4 c(lu4 lu4Var, fy7 fy7Var) {
        return lu4Var.c(new tw3(fy7Var));
    }
}
