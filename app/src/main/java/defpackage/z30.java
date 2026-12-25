package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class z30 {
    public int a;
    public int b;
    public String c;

    public static y30 a() {
        y30 y30Var = new y30();
        y30Var.V = 0;
        y30Var.W = "";
        return y30Var;
    }

    public final String toString() {
        int i = this.a;
        int i2 = uq8.a;
        w26 w26Var = vm8.W;
        Integer numValueOf = Integer.valueOf(i);
        return "Response Code: " + (!w26Var.containsKey(numValueOf) ? vm8.V : (vm8) w26Var.get(numValueOf)).toString() + ", Debug Message: " + this.c;
    }
}
