package defpackage;

import android.text.Spanned;
import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m6a {
    public static kt3 a;

    public static final long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.text.BreakIterator] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ic1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final int b(String str, int i) {
        ?? r5;
        ?? r6;
        int spanEnd;
        iq2 iq2VarE = e();
        Integer num = null;
        if (iq2VarE != null) {
            bj9.f("Not initialized yet", iq2VarE.c() == 1);
            bj9.e(str, "charSequence cannot be null");
            ?? r4 = (ic1) iq2VarE.e.b;
            r4.getClass();
            if (i < 0 || i >= str.length()) {
                r6 = str;
                spanEnd = -1;
            } else if (str instanceof Spanned) {
                Spanned spanned = (Spanned) str;
                wj7[] wj7VarArr = (wj7[]) spanned.getSpans(i, i + 1, wj7.class);
                if (wj7VarArr.length > 0) {
                    spanEnd = spanned.getSpanEnd(wj7VarArr[0]);
                    r6 = str;
                } else {
                    ?? r7 = str;
                    spanEnd = ((uq2) r4.B(r7, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new uq2(i))).W;
                    r6 = r7;
                }
            } else {
                ?? r8 = str;
                spanEnd = ((uq2) r4.B(r8, Math.max(0, i - 16), Math.min(str.length(), i + 16), Integer.MAX_VALUE, true, new uq2(i))).W;
                r6 = r8;
            }
            Integer numValueOf = Integer.valueOf(spanEnd);
            r5 = r6;
            if (spanEnd != -1) {
                num = numValueOf;
                r5 = r6;
            }
        } else {
            r5 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        ?? characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(r5);
        return characterInstance.following(i);
    }

    public static final int c(String str, int i) {
        iq2 iq2VarE = e();
        Integer num = null;
        if (iq2VarE != null) {
            Integer numValueOf = Integer.valueOf(iq2VarE.b(str, Math.max(0, i - 1)));
            if (numValueOf.intValue() != -1) {
                num = numValueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i);
    }

    public static final kt3 d() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Blinds", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(20.0f, 19.0f);
        bj5Var.n(3.0f);
        bj5Var.f(4.0f);
        bj5Var.o(16.0f);
        bj5Var.f(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(20.0f);
        bj5Var.o(-2.0f);
        bj5Var.f(20.0f);
        bj5Var.c();
        bj5Var.j(16.0f, 9.0f);
        bj5Var.g(2.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(9.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 11.0f);
        bj5Var.f(6.0f);
        bj5Var.n(9.0f);
        kq5.v(bj5Var, 8.0f, 11.0f, 18.0f, 7.0f);
        bj5Var.g(-2.0f);
        bj5Var.n(5.0f);
        bj5Var.g(2.0f);
        bj5Var.n(7.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 5.0f);
        bj5Var.o(2.0f);
        bj5Var.f(6.0f);
        bj5Var.n(5.0f);
        bj5Var.f(14.0f);
        bj5Var.c();
        bj5Var.j(6.0f, 19.0f);
        bj5Var.o(-6.0f);
        bj5Var.g(8.0f);
        bj5Var.o(1.82f);
        bj5Var.e(-0.45f, 0.32f, -0.75f, 0.84f, -0.75f, 1.43f);
        bj5Var.e(0.0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f);
        bj5Var.m(1.75f, -0.78f, 1.75f, -1.75f);
        bj5Var.e(0.0f, -0.59f, -0.3f, -1.12f, -0.75f, -1.43f);
        bj5Var.n(13.0f);
        bj5Var.g(2.0f);
        bj5Var.o(6.0f);
        bj5Var.f(6.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final iq2 e() {
        if (!iq2.d()) {
            return null;
        }
        iq2 iq2VarA = iq2.a();
        if (iq2VarA.c() == 1) {
            return iq2VarA;
        }
        return null;
    }

    public static final long f(long j) {
        return (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L) | (Float.floatToRawIntBits((int) (j >> 32)) << 32);
    }
}
