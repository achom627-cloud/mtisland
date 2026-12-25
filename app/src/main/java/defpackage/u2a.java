package defpackage;

import android.view.inputmethod.HandwritingGesture;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u2a {
    public static final /* synthetic */ int a = 0;

    public static int a(HandwritingGesture handwritingGesture, wv5 wv5Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        wv5Var.n(new zh1(fallbackText, 1));
        return 5;
    }

    public static iv3 b(sk2 sk2Var, c46 c46Var, long j, int i) {
        if ((i & 2) != 0) {
            c46Var = c46.U;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        return new iv3(sk2Var, c46Var, j);
    }

    public static void c(long j, nm nmVar, boolean z, wv5 wv5Var) {
        if (z) {
            int i = ad7.c;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(nmVar, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < nmVar.V.length() ? Character.codePointAt(nmVar, iCharCount2) : 10;
            if (v2a.k(iCodePointBefore) && (v2a.j(iCodePointAt) || v2a.i(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(nmVar, iCharCount);
                    }
                } while (v2a.k(iCodePointBefore));
                j = faa.a(iCharCount, iCharCount2);
            } else if (v2a.k(iCodePointAt) && (v2a.j(iCodePointBefore) || v2a.i(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == nmVar.V.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(nmVar, iCharCount2);
                    }
                } while (v2a.k(iCodePointAt));
                j = faa.a(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        wv5Var.n(new mi3(new fo2[]{new vm6(i2, i2), new yb2(ad7.d(j), 0)}));
    }

    public static cw6 d() {
        return new cw6(0);
    }

    public static xy6 e(float f, float f2, Object obj, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 1500.0f;
        }
        if ((i & 4) != 0) {
            obj = null;
        }
        return new xy6(f, f2, obj);
    }

    public static lj7 f(int i, int i2, km2 km2Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 300;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            km2Var = nm2.a;
        }
        return new lj7(i, i2, km2Var);
    }
}
