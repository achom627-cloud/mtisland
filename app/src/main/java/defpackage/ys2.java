package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ys2 {
    public static final ys2 b = new ys2(new ei7((by2) null, (tt6) null, (o81) null, (lb6) null, (LinkedHashMap) null, 127));
    public final ei7 a;

    public ys2(ei7 ei7Var) {
        this.a = ei7Var;
    }

    public final ys2 a(ys2 ys2Var) {
        by2 by2Var = ys2Var.a.a;
        if (by2Var == null) {
            by2Var = this.a.a;
        }
        ei7 ei7Var = ys2Var.a;
        tt6 tt6Var = ei7Var.b;
        if (tt6Var == null) {
            tt6Var = this.a.b;
        }
        o81 o81Var = ei7Var.c;
        if (o81Var == null) {
            o81Var = this.a.c;
        }
        lb6 lb6Var = ei7Var.d;
        if (lb6Var == null) {
            lb6Var = this.a.d;
        }
        return new ys2(new ei7(by2Var, tt6Var, o81Var, lb6Var, xl4.f(this.a.f, ei7Var.f), 32));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ys2) && ((ys2) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        ei7 ei7Var = this.a;
        by2 by2Var = ei7Var.a;
        String string = by2Var != null ? by2Var.toString() : null;
        tt6 tt6Var = ei7Var.b;
        String string2 = tt6Var != null ? tt6Var.toString() : null;
        o81 o81Var = ei7Var.c;
        String string3 = o81Var != null ? o81Var.toString() : null;
        lb6 lb6Var = ei7Var.d;
        return hi0.m(uq1.o("EnterTransition: Fade - ", string, ", Slide - ", string2, ", Shrink - "), string3, ", Scale - ", lb6Var != null ? lb6Var.toString() : null, ", Veil - null");
    }
}
