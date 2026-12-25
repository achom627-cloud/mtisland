package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tj1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;

    public /* synthetic */ tj1(float f, float f2, int i) {
        this.U = i;
        this.V = f;
        this.W = f2;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        float f = this.W;
        float f2 = this.V;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float f3 = (1.0f - ((1.0f - f2) / 2.0f)) * 0.8f;
                v66Var.r(f3);
                v66Var.s(f3);
                v66Var.F(f * 1.3f);
                break;
            case 1:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.r(f2);
                v66Var2.s(f2);
                v66Var2.c(f);
                break;
            case 2:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                v66Var3.p(f2);
                v66Var3.r(f);
                v66Var3.s(f);
                break;
            default:
                q44 q44Var = (q44) obj;
                q44Var.getClass();
                q44Var.a = 3300;
                q44Var.a(Float.valueOf(f2), 0);
                p44 p44VarA = q44Var.a(Float.valueOf(f2), 700);
                ns1 ns1Var = nm2.a;
                p44VarA.b = ns1Var;
                q44Var.a(Float.valueOf(f), 1350);
                q44Var.a(Float.valueOf(f), 2650).b = ns1Var;
                q44Var.a(Float.valueOf(f2), 3300);
                break;
        }
        return mm7Var;
    }
}
