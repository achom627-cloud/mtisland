package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n63 implements Comparable {
    public static final n63 V;
    public static final n63 W;
    public static final n63 X;
    public static final n63 Y;
    public static final n63 Z;
    public static final n63 a0;
    public static final n63 b0;
    public static final n63 c0;
    public static final n63 d0;
    public static final n63 e0;
    public final int U;

    static {
        n63 n63Var = new n63(100);
        n63 n63Var2 = new n63(200);
        n63 n63Var3 = new n63(300);
        n63 n63Var4 = new n63(400);
        V = n63Var4;
        n63 n63Var5 = new n63(500);
        W = n63Var5;
        n63 n63Var6 = new n63(600);
        X = n63Var6;
        n63 n63Var7 = new n63(700);
        n63 n63Var8 = new n63(800);
        n63 n63Var9 = new n63(900);
        Y = n63Var;
        Z = n63Var3;
        a0 = n63Var4;
        b0 = n63Var5;
        c0 = n63Var6;
        d0 = n63Var7;
        e0 = n63Var8;
        qz8.l(n63Var, n63Var2, n63Var3, n63Var4, n63Var5, n63Var6, n63Var7, n63Var8, n63Var9);
    }

    public n63(int i) {
        this.U = i;
        boolean z = false;
        if (1 <= i && i < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        wv3.a("Font weight can be in range [1, 1000]. Current value: " + i);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(n63 n63Var) {
        return oz3.e(this.U, n63Var.U);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n63) {
            return this.U == ((n63) obj).U;
        }
        return false;
    }

    public final int hashCode() {
        return this.U;
    }

    public final String toString() {
        return j33.m(this.U, "FontWeight(weight=", ")");
    }
}
