package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class og1 {
    public final ji5 a;
    public final ji5 b;
    public final ji5 c;
    public final ji5 d;
    public final ji5 e;
    public final ji5 f;
    public final ji5 g;
    public final ji5 h;
    public final ji5 i;
    public final ji5 j;
    public final ji5 k;
    public final ji5 l;
    public final ji5 m;

    public og1(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        ef1 ef1Var = new ef1(j);
        z09 z09Var = z09.b0;
        this.a = new ji5(ef1Var, z09Var);
        this.b = new ji5(new ef1(j2), z09Var);
        this.c = new ji5(new ef1(j3), z09Var);
        this.d = new ji5(new ef1(j4), z09Var);
        this.e = new ji5(new ef1(j5), z09Var);
        this.f = new ji5(new ef1(j6), z09Var);
        this.g = new ji5(new ef1(j7), z09Var);
        this.h = new ji5(new ef1(j8), z09Var);
        this.i = new ji5(new ef1(j9), z09Var);
        this.j = new ji5(new ef1(j10), z09Var);
        this.k = new ji5(new ef1(j11), z09Var);
        this.l = new ji5(new ef1(j12), z09Var);
        this.m = new ji5(Boolean.TRUE, z09Var);
    }

    public final long a() {
        return ((ef1) this.f.getValue()).a;
    }

    public final String toString() {
        String strJ = ef1.j(((ef1) this.a.getValue()).a);
        String strJ2 = ef1.j(((ef1) this.b.getValue()).a);
        String strJ3 = ef1.j(((ef1) this.c.getValue()).a);
        String strJ4 = ef1.j(((ef1) this.d.getValue()).a);
        String strJ5 = ef1.j(((ef1) this.e.getValue()).a);
        String strJ6 = ef1.j(a());
        String strJ7 = ef1.j(((ef1) this.g.getValue()).a);
        String strJ8 = ef1.j(((ef1) this.h.getValue()).a);
        String strJ9 = ef1.j(((ef1) this.i.getValue()).a);
        String strJ10 = ef1.j(((ef1) this.j.getValue()).a);
        String strJ11 = ef1.j(((ef1) this.k.getValue()).a);
        String strJ12 = ef1.j(((ef1) this.l.getValue()).a);
        boolean zBooleanValue = ((Boolean) this.m.getValue()).booleanValue();
        StringBuilder sbO = uq1.o("Colors(primary=", strJ, ", primaryVariant=", strJ2, ", secondary=");
        hi0.w(sbO, strJ3, ", secondaryVariant=", strJ4, ", background=");
        hi0.w(sbO, strJ5, ", surface=", strJ6, ", error=");
        hi0.w(sbO, strJ7, ", onPrimary=", strJ8, ", onSecondary=");
        hi0.w(sbO, strJ9, ", onBackground=", strJ10, ", onSurface=");
        hi0.w(sbO, strJ11, ", onError=", strJ12, ", isLight=");
        sbO.append(zBooleanValue);
        sbO.append(")");
        return sbO.toString();
    }
}
