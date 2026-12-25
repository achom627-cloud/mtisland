package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t60 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ sq6 V;

    public /* synthetic */ t60(sq6 sq6Var, int i) {
        this.U = i;
        this.V = sq6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        sq6 sq6Var = this.V;
        switch (i) {
            case 0:
                ((Float) obj).getClass();
                return Float.valueOf(((Number) sq6Var.b.c()).floatValue());
            case 1:
                v66 v66Var = (v66) obj;
                gb gbVar = sq6Var.e;
                float fI = ((fi5) gbVar.i).i();
                float fE = gbVar.g().e();
                float f = fI < fE ? fE - fI : 0.0f;
                v66Var.s(f > 0.0f ? (Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)) + f) / Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)) : 1.0f);
                v66Var.D(hz4.b(0.5f, 0.0f));
                return mm7Var;
            default:
                v66 v66Var2 = (v66) obj;
                gb gbVar2 = sq6Var.e;
                float fI2 = ((fi5) gbVar2.i).i();
                float fE2 = gbVar2.g().e();
                float f2 = fI2 < fE2 ? fE2 - fI2 : 0.0f;
                v66Var2.s(f2 > 0.0f ? 1.0f / ((Float.intBitsToFloat((int) (v66Var2.l0 & 4294967295L)) + f2) / Float.intBitsToFloat((int) (4294967295L & v66Var2.l0))) : 1.0f);
                v66Var2.D(hz4.b(0.5f, 0.0f));
                return mm7Var;
        }
    }
}
