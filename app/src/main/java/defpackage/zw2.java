package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class zw2 {
    public static final zw2 b;
    public static final zw2 c;
    public final ei7 a;

    static {
        LinkedHashMap linkedHashMap = null;
        by2 by2Var = null;
        tt6 tt6Var = null;
        o81 o81Var = null;
        lb6 lb6Var = null;
        b = new zw2(new ei7(by2Var, tt6Var, o81Var, lb6Var, linkedHashMap, 127));
        c = new zw2(new ei7(by2Var, tt6Var, o81Var, lb6Var, linkedHashMap, 95));
    }

    public zw2(ei7 ei7Var) {
        this.a = ei7Var;
    }

    public final zw2 a(zw2 zw2Var) {
        by2 by2Var = zw2Var.a.a;
        if (by2Var == null) {
            by2Var = this.a.a;
        }
        ei7 ei7Var = zw2Var.a;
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
        boolean z = ei7Var.e;
        ei7 ei7Var2 = this.a;
        return new zw2(new ei7(by2Var, tt6Var, o81Var, lb6Var, z || ei7Var2.e, xl4.f(ei7Var2.f, ei7Var.f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zw2) && ((zw2) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        ei7 ei7Var = this.a;
        by2 by2Var = ei7Var.a;
        String string = by2Var != null ? by2Var.toString() : null;
        tt6 tt6Var = ei7Var.b;
        String string2 = tt6Var != null ? tt6Var.toString() : null;
        o81 o81Var = ei7Var.c;
        String string3 = o81Var != null ? o81Var.toString() : null;
        lb6 lb6Var = ei7Var.d;
        String string4 = lb6Var != null ? lb6Var.toString() : null;
        boolean z = ei7Var.e;
        StringBuilder sbO = uq1.o("ExitTransition:  Fade - ", string, ",  Slide - ", string2, ",  Shrink - ");
        hi0.w(sbO, string3, ",  Scale - ", string4, ",  Veil - null,  KeepUntilTransitionsFinished - ");
        sbO.append(z);
        return sbO.toString();
    }
}
