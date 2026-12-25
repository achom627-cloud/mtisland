package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a24 {
    public static final rv3 a = u5a.c(l27.a, "kotlinx.serialization.json.JsonUnquotedLiteral");

    public static final s24 a(z14 z14Var) {
        s24 s24Var = z14Var instanceof s24 ? (s24) z14Var : null;
        if (s24Var != null) {
            return s24Var;
        }
        throw new IllegalArgumentException("Element " + m26.a(z14Var.getClass()) + " is not a JsonPrimitive");
    }
}
