package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ga0 {
    public static final wf5 a = new wf5(24.0f, 8.0f, 24.0f, 8.0f);
    public static final wf5 b;
    public static final float c;

    static {
        ze9.c(16.0f, 8.0f, 24.0f, 8.0f);
        b = new wf5(12.0f, 8.0f, 12.0f, 8.0f);
        ze9.c(12.0f, 8.0f, 16.0f, 8.0f);
        c = 58.0f;
    }

    public static fa0 a(long j, long j2, long j3, long j4, ra3 ra3Var, int i) {
        return b(((hn4) ra3Var.j(jn4.a)).a).a(j, j2, (i & 4) != 0 ? ef1.j : j3, (i & 8) != 0 ? ef1.j : j4);
    }

    public static fa0 b(fg1 fg1Var) {
        fa0 fa0Var = fg1Var.W;
        if (fa0Var != null) {
            return fa0Var;
        }
        fa0 fa0Var2 = new fa0(hg1.d(fg1Var, 25), hg1.d(fg1Var, 9), ef1.b(0.1f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 18)));
        fg1Var.W = fa0Var2;
        return fa0Var2;
    }

    public static fa0 c(fg1 fg1Var) {
        fa0 fa0Var = fg1Var.X;
        if (fa0Var != null) {
            return fa0Var;
        }
        fa0 fa0Var2 = new fa0(hg1.d(fg1Var, 31), hg1.d(fg1Var, 14), ef1.b(0.12f, hg1.d(fg1Var, 17)), ef1.b(0.38f, hg1.d(fg1Var, 17)));
        fg1Var.X = fa0Var2;
        return fa0Var2;
    }
}
