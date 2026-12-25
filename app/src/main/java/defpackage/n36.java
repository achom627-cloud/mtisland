package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n36 extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n36(int i, Object obj, Object obj2) {
        super(0);
        this.V = i;
        this.W = obj;
        this.X = obj2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.V;
        Object obj = this.X;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                b46 b46Var = ((p36) obj2).a;
                a46 a46VarD = b46Var.d();
                ji5 ji5Var = b46Var.k;
                rp1 rp1Var = null;
                lx3 lx3Var = a46VarD != null ? new lx3(a46VarD.a()) : null;
                a46 a46VarD2 = b46Var.d();
                if ((a46VarD2 != null ? Integer.valueOf(a46VarD2.a.a) : null) != null) {
                    b46Var.s.setValue(ji5Var.getValue());
                    t7a.e(b46Var.b, null, null, new k8(b46Var, b46Var.e(), rp1Var, 4), 3);
                }
                b46Var.m.setValue(new p95(0L));
                ji5Var.setValue(null);
                b46Var.n.setValue(new lx3(lx3Var != null ? lx3Var.a : 0L));
                sf6 sf6Var = b46Var.f;
                t7a.e(sf6Var.b, null, null, new qf6(sf6Var, null, 1), 3);
                b46Var.o.setValue(null);
                b46Var.p.setValue(null);
                ((x83) obj).c();
                return mm7.a;
            case 1:
                return Boolean.valueOf(((String) obj2).equals(((b46) obj).k.getValue()));
            default:
                return Float.valueOf(((Number) ((x83) ((oy4) obj2).getValue()).c()).floatValue() / (((Number) ((oy4) obj).getValue()).floatValue() / 1000.0f));
        }
    }
}
