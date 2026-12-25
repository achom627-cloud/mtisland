package defpackage;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class y1 extends x1 {
    public static y1 e;
    public static y1 f;
    public static y1 g;
    public static final k56 h = k56.V;
    public static final k56 i = k56.U;
    public final /* synthetic */ int c;
    public Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1(int i2) {
        super(0);
        this.c = i2;
    }

    @Override // defpackage.x1
    public final int[] f(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = j().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        oz3.i("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            oz3.i("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return i(i2, iFollowing);
                    }
                    if (breakIterator2 == null) {
                        oz3.i("impl");
                        throw null;
                    }
                    i2 = breakIterator2.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (j().length() <= 0 || i2 >= j().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!v(i2) && (!v(i2) || (i2 != 0 && v(i2 - 1)))) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        oz3.i("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    oz3.i("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator4.following(i2);
                if (iFollowing2 == -1 || !u(iFollowing2)) {
                    return null;
                }
                return i(i2, iFollowing2);
            default:
                if (j().length() <= 0 || i2 >= j().length()) {
                    return null;
                }
                sc7 sc7Var = (sc7) this.d;
                k56 k56Var = h;
                if (i2 < 0) {
                    if (sc7Var == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    iD = sc7Var.b.d(0);
                } else {
                    if (sc7Var == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    int iD2 = sc7Var.b.d(i2);
                    iD = s(iD2, k56Var) == i2 ? iD2 : iD2 + 1;
                }
                sc7 sc7Var2 = (sc7) this.d;
                if (sc7Var2 == null) {
                    oz3.i("layoutResult");
                    throw null;
                }
                if (iD >= sc7Var2.b.f) {
                    return null;
                }
                return i(s(iD, k56Var), s(iD, i) + 1);
        }
    }

    @Override // defpackage.x1
    public final int[] q(int i2) {
        int iD;
        switch (this.c) {
            case 0:
                int length = j().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.d;
                    if (breakIterator == null) {
                        oz3.i("impl");
                        throw null;
                    }
                    boolean zIsBoundary = breakIterator.isBoundary(i2);
                    BreakIterator breakIterator2 = (BreakIterator) this.d;
                    if (zIsBoundary) {
                        if (breakIterator2 == null) {
                            oz3.i("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return i(iPreceding, i2);
                    }
                    if (breakIterator2 == null) {
                        oz3.i("impl");
                        throw null;
                    }
                    i2 = breakIterator2.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = j().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !v(i2 - 1) && !u(i2)) {
                    BreakIterator breakIterator3 = (BreakIterator) this.d;
                    if (breakIterator3 == null) {
                        oz3.i("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator4 = (BreakIterator) this.d;
                if (breakIterator4 == null) {
                    oz3.i("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator4.preceding(i2);
                if (iPreceding2 == -1 || !v(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !v(iPreceding2 - 1)) {
                    return i(iPreceding2, i2);
                }
                return null;
            default:
                if (j().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = j().length();
                sc7 sc7Var = (sc7) this.d;
                k56 k56Var = i;
                if (i2 > length3) {
                    if (sc7Var == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    iD = sc7Var.b.d(j().length());
                } else {
                    if (sc7Var == null) {
                        oz3.i("layoutResult");
                        throw null;
                    }
                    int iD2 = sc7Var.b.d(i2);
                    iD = s(iD2, k56Var) + 1 == i2 ? iD2 : iD2 - 1;
                }
                if (iD < 0) {
                    return null;
                }
                return i(s(iD, h), s(iD, k56Var) + 1);
        }
    }

    public int s(int i2, k56 k56Var) {
        sc7 sc7Var = (sc7) this.d;
        if (sc7Var == null) {
            oz3.i("layoutResult");
            throw null;
        }
        int iG = sc7Var.g(i2);
        sc7 sc7Var2 = (sc7) this.d;
        if (sc7Var2 == null) {
            oz3.i("layoutResult");
            throw null;
        }
        k56 k56VarH = sc7Var2.h(iG);
        sc7 sc7Var3 = (sc7) this.d;
        if (k56Var != k56VarH) {
            if (sc7Var3 != null) {
                return sc7Var3.g(i2);
            }
            oz3.i("layoutResult");
            throw null;
        }
        if (sc7Var3 != null) {
            return sc7Var3.b.c(i2, false) - 1;
        }
        oz3.i("layoutResult");
        throw null;
    }

    public void t(String str) {
        switch (this.c) {
            case 0:
                this.a = str;
                BreakIterator breakIterator = (BreakIterator) this.d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    oz3.i("impl");
                    throw null;
                }
            default:
                this.a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    oz3.i("impl");
                    throw null;
                }
        }
    }

    public boolean u(int i2) {
        if (i2 <= 0 || !v(i2 - 1)) {
            return false;
        }
        return i2 == j().length() || !v(i2);
    }

    public boolean v(int i2) {
        if (i2 < 0 || i2 >= j().length()) {
            return false;
        }
        return Character.isLetterOrDigit(j().codePointAt(i2));
    }
}
