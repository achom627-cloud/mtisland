package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nt1 implements z83 {
    public final /* synthetic */ int U = 1;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ float W;
    public final /* synthetic */ qz6 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ nt1(lj ljVar, boolean z, float f, a90 a90Var, qz6 qz6Var) {
        this.Y = ljVar;
        this.V = z;
        this.W = f;
        this.Z = a90Var;
        this.X = qz6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        y40 y40Var = null;
        float fI = 0.0f;
        qz6 qz6Var = this.X;
        Object obj2 = this.Z;
        float f = this.W;
        boolean z = this.V;
        Object obj3 = this.Y;
        switch (i) {
            case 0:
                ls1 ls1Var = (ls1) obj3;
                oy4 oy4Var = (oy4) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                if (z && oy4Var.getValue() != null) {
                    fI = ln4.i(((Number) qz6Var.getValue()).floatValue() * f);
                }
                if (fI <= 0.5f) {
                    ls1Var.getClass();
                } else {
                    if (fI != ls1Var.a) {
                        ls1Var.a = fI;
                        ls1Var.b = new y40(fI, fI, 3);
                    }
                    y40Var = ls1Var.b;
                }
                v66Var.k(y40Var);
                break;
            default:
                a90 a90Var = (a90) obj2;
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                float fB = xu9.b(xu9.b(((Number) ((lj) obj3).e()).floatValue(), 0.0f, 1.0f) / 0.2f, 0.0f, 1.0f);
                v66Var2.c(((Boolean) qz6Var.getValue()).booleanValue() ? fB : 0.0f);
                if (!z && v66Var2.X > 0.0f) {
                    fI = ln4.i((1.0f - fB) * f * 0.5f);
                }
                if (fI <= 0.5f) {
                    a90Var.getClass();
                } else {
                    if (fI != a90Var.a) {
                        a90Var.a = fI;
                        a90Var.b = new y40(fI, fI, 3);
                    }
                    y40Var = a90Var.b;
                }
                v66Var2.k(y40Var);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ nt1(boolean z, float f, di7 di7Var, ls1 ls1Var, oy4 oy4Var) {
        this.V = z;
        this.W = f;
        this.X = di7Var;
        this.Y = ls1Var;
        this.Z = oy4Var;
    }
}
