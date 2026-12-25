package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cq0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ x83 V;

    public /* synthetic */ cq0(int i, x83 x83Var) {
        this.U = i;
        this.V = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.V;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.c(xu9.b(((Number) x83Var.c()).floatValue(), 0.0f, 1.0f));
                return mm7Var;
            case 1:
                ((Integer) obj).intValue();
                x83Var.c();
                return mm7Var;
            case 2:
                ((Integer) obj).intValue();
                x83Var.c();
                return mm7Var;
            case 3:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                xy6 xy6Var = bl2.b;
                v66Var2.t(((Number) x83Var.c()).floatValue() * v66Var2.n0.b() * 4.0f);
                v66Var2.u(lk4.a);
                v66Var2.i(false);
                long j = bl2.a;
                v66Var2.e(j);
                v66Var2.z(j);
                return mm7Var;
            case 4:
                x83Var.c();
                return mm7Var;
            case 5:
                x83Var.c();
                return mm7Var;
            case 6:
                x83Var.c();
                return mm7Var;
            case 7:
                ((dc2) obj).getClass();
                return new lx3((((long) ln4.i(((rs1) x83Var.c()).b)) & 4294967295L) | (((long) ln4.i(((rs1) x83Var.c()).a)) << 32));
            case 8:
                ((Boolean) obj).booleanValue();
                x83Var.c();
                return mm7Var;
            case 9:
                return (p95) x83Var.c();
            case 10:
                zk6 zk6Var = (zk6) obj;
                Object objC = x83Var.c();
                if (Float.isNaN(((Number) objC).floatValue())) {
                    objC = null;
                }
                Float f = (Float) objC;
                float fFloatValue = f != null ? f.floatValue() : 0.0f;
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                xk6.j(zk6Var, new bw5(fFloatValue, new be1(0.0f, 1.0f), 0));
                return mm7Var;
            default:
                zk6 zk6Var2 = (zk6) obj;
                float fB = xu9.b(((Number) x83Var.c()).floatValue(), 0.0f, 1.0f);
                if (Float.isNaN(fB)) {
                    fB = 0.0f;
                }
                xk6.j(zk6Var2, new bw5(fB, new be1(0.0f, 1.0f), 0));
                return mm7Var;
        }
    }
}
