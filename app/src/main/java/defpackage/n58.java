package defpackage;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n58 {
    public static final void a(m85 m85Var, ra3 ra3Var, int i) {
        ra3Var.c0(-408065618);
        int i2 = (ra3Var.h(m85Var) ? 4 : 2) | i;
        int i3 = 0;
        int i4 = 1;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            oy4 oy4VarC = a5a.c(m85Var.p, ra3Var);
            xz2 xz2Var = nt6.c;
            float f = gn1.a;
            ij1 ij1VarC = i29.c(-348513836, new r21(m85Var, i3), ra3Var);
            int i5 = (ra3Var.f(oy4VarC) ? 1 : 0) | (((i2 & 14) == 4 || ra3Var.h(m85Var)) ? 1 : 0);
            Object objO = ra3Var.O();
            if (i5 != 0 || objO == wk1.a) {
                objO = new n(24, m85Var, oy4VarC);
                ra3Var.k0(objO);
            }
            gf5.c(xz2Var, ln8.a, ij1VarC, (z83) objO, false, null, null, null, ra3Var, 3462, 480);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new r21(m85Var, i, i4);
        }
    }

    public static void b(int i) {
        if (2 > i || i >= 37) {
            StringBuilder sbO = hi0.o(i, "radix ", " was not in valid range ");
            sbO.append(new ox3(2, 36, 1));
            throw new IllegalArgumentException(sbO.toString());
        }
    }

    public static final boolean c(char c, char c2, boolean z) {
        if (c == c2) {
            return true;
        }
        if (!z) {
            return false;
        }
        char upperCase = Character.toUpperCase(c);
        char upperCase2 = Character.toUpperCase(c2);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }

    public static boolean d(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final w56 e(w56 w56Var) {
        w56Var.getClass();
        v56 v56VarG = w56Var.g();
        z56 z56Var = w56Var.a0;
        v56VarG.g = new jn7(z56Var.h(), z56Var.g());
        return v56VarG.a();
    }

    public static String f(char c) {
        String strValueOf = String.valueOf(c);
        strValueOf.getClass();
        Locale locale = Locale.ROOT;
        String upperCase = strValueOf.toUpperCase(locale);
        upperCase.getClass();
        if (upperCase.length() <= 1) {
            return String.valueOf(Character.toTitleCase(c));
        }
        if (c == 329) {
            return upperCase;
        }
        char cCharAt = upperCase.charAt(0);
        String lowerCase = upperCase.substring(1).toLowerCase(locale);
        lowerCase.getClass();
        return cCharAt + lowerCase;
    }

    public static final fn4 g(y86 y86Var, ra3 ra3Var) {
        boolean zF = ra3Var.f(y86Var) | ra3Var.d(0);
        Object objO = ra3Var.O();
        if (zF || objO == wk1.a) {
            objO = new fn4(y86Var);
            ra3Var.k0(objO);
        }
        return (fn4) objO;
    }
}
