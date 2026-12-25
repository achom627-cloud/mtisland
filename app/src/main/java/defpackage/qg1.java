package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qg1 {
    public static final i07 a = new i07(new gg1(1));

    public static final long a(long j, ra3 ra3Var) {
        long j2;
        ra3Var.a0(-583917585);
        og1 og1Var = (og1) ra3Var.j(a);
        ji5 ji5Var = og1Var.a;
        ji5 ji5Var2 = og1Var.i;
        ji5 ji5Var3 = og1Var.h;
        if (ef1.d(j, ((ef1) ji5Var.getValue()).a) || ef1.d(j, ((ef1) og1Var.b.getValue()).a)) {
            j2 = ((ef1) ji5Var3.getValue()).a;
        } else if (ef1.d(j, ((ef1) og1Var.c.getValue()).a) || ef1.d(j, ((ef1) og1Var.d.getValue()).a)) {
            j2 = ((ef1) ji5Var2.getValue()).a;
        } else if (ef1.d(j, ((ef1) og1Var.e.getValue()).a)) {
            j2 = ((ef1) og1Var.j.getValue()).a;
        } else if (ef1.d(j, og1Var.a())) {
            j2 = ((ef1) og1Var.k.getValue()).a;
        } else {
            j2 = ef1.d(j, ((ef1) og1Var.g.getValue()).a) ? ((ef1) og1Var.l.getValue()).a : ef1.j;
        }
        if (j2 == 16) {
            j2 = ((ef1) ra3Var.j(bo1.a)).a;
        }
        ra3Var.p(false);
        return j2;
    }
}
