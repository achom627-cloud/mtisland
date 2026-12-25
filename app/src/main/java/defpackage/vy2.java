package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vy2 {
    public static final List a;

    static {
        Float fValueOf = Float.valueOf(0.0f);
        ch5 ch5Var = new ch5(fValueOf, fValueOf);
        Float fValueOf2 = Float.valueOf(0.5f);
        a = qz8.l(ch5Var, new ch5(fValueOf2, fValueOf2));
    }

    public static final long a(ny2 ny2Var) {
        ny2Var.getClass();
        List list = ny2Var.a;
        return f13.a((((ms1) df1.P(list)).a() + ((ms1) df1.F(list)).a[0]) / 2.0f, (((ms1) df1.P(list)).b() + ((ms1) df1.F(list)).a[1]) / 2.0f);
    }
}
