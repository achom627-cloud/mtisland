package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class tr4 {
    public static tr4 h;
    public final d64 a;
    public final hd7 b;
    public final fc2 c;
    public final m53 d;
    public final hd7 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public tr4(d64 d64Var, hd7 hd7Var, fc2 fc2Var, m53 m53Var) {
        this.a = d64Var;
        this.b = hd7Var;
        this.c = fc2Var;
        this.d = m53Var;
        this.e = haa.c(hd7Var, d64Var);
    }

    public final long a(int i, long j) {
        int i2;
        float f = this.g;
        float f2 = this.f;
        int i3 = 1;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            String str = ur4.a;
            hd7 hd7Var = this.e;
            kr2 kr2Var = kr2.U;
            m53 m53Var = this.d;
            fc2 fc2Var = this.c;
            uf ufVar = new uf(new yf(str, hd7Var, kr2Var, kr2Var, m53Var, fc2Var, false), 1, 1, jn1.b(0, 0, 0, 0, 15));
            i3 = 1;
            float f3 = new uf(new yf(ur4.b, this.e, kr2Var, kr2Var, this.d, fc2Var, true), 2, 1, jn1.b(0, 0, 0, 0, 15)).f;
            float f4 = ufVar.f;
            float f5 = f3 - f4;
            this.g = f4;
            this.f = f5;
            f2 = f5;
            f = f4;
        }
        if (i != i3) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            i2 = iRound >= 0 ? iRound : 0;
            int iG = in1.g(j);
            if (i2 > iG) {
                i2 = iG;
            }
        } else {
            i2 = in1.i(j);
        }
        return jn1.a(in1.j(j), in1.h(j), i2, in1.g(j));
    }
}
