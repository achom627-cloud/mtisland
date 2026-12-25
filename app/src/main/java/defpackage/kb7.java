package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kb7 {
    public static final e26 g;
    public final fi5 a;
    public final fi5 b = new fi5(0.0f);
    public final gi5 c = new gi5(0);
    public x16 d = x16.e;
    public long e = ad7.b;
    public final ji5 f;

    static {
        int i = 1;
        g = taa.j(new db7(i, (byte) 0), new wa7(i));
    }

    public kb7(vd5 vd5Var, float f) {
        this.a = new fi5(f);
        this.f = new ji5(vd5Var, z09.b0);
    }

    public final void a(vd5 vd5Var, x16 x16Var, int i, int i2) {
        float f;
        float f2 = i2 - i;
        this.b.k(f2);
        float f3 = x16Var.a;
        float f4 = x16Var.b;
        x16 x16Var2 = this.d;
        float f5 = x16Var2.a;
        fi5 fi5Var = this.a;
        if (f3 != f5 || f4 != x16Var2.b) {
            boolean z = vd5Var == vd5.U;
            if (z) {
                f3 = f4;
            }
            float f6 = z ? x16Var.d : x16Var.c;
            float fI = fi5Var.i();
            float f7 = i;
            float f8 = fI + f7;
            if (f6 <= f8 && (f3 >= fI || f6 - f3 <= f7)) {
                f = (f3 >= fI || f6 - f3 > f7) ? 0.0f : f3 - fI;
            } else {
                f = f6 - f8;
            }
            fi5Var.k(fi5Var.i() + f);
            this.d = x16Var;
        }
        fi5Var.k(xu9.b(fi5Var.i(), 0.0f, f2));
        this.c.i(i);
    }
}
