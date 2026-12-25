package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class sj7 implements q34 {
    public final g34 a;
    public final List b;
    public final int c;

    public sj7(g34 g34Var, List list, int i) {
        g34Var.getClass();
        list.getClass();
        this.a = g34Var;
        this.b = list;
        this.c = i;
    }

    @Override // defpackage.q34
    public final List a() {
        return this.b;
    }

    @Override // defpackage.q34
    public final boolean b() {
        return (this.c & 1) != 0;
    }

    @Override // defpackage.q34
    public final g34 c() {
        return this.a;
    }

    public final String d(boolean z) {
        String name;
        g34 g34Var = this.a;
        pb1 pb1Var = g34Var instanceof pb1 ? (pb1) g34Var : null;
        Class clsB = pb1Var != null ? a7a.b(pb1Var) : null;
        if (clsB == null) {
            name = g34Var.toString();
        } else if ((this.c & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsB.isArray()) {
            name = (z && clsB.isPrimitive()) ? a7a.c((pb1) g34Var).getName() : clsB.getName();
        } else if (clsB.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsB.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsB.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsB.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsB.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsB.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsB.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsB.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        return hi0.l(name, this.b.isEmpty() ? "" : df1.O(this.b, ", ", "<", ">", new wa7(this), 24), b() ? "?" : "");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof sj7)) {
            return false;
        }
        sj7 sj7Var = (sj7) obj;
        return oz3.d(this.a, sj7Var.a) && oz3.d(this.b, sj7Var.b) && this.c == sj7Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + uq1.d(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return d(false).concat(" (Kotlin reflection is not available)");
    }
}
