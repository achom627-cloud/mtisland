package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jq0 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;

    public /* synthetic */ jq0(x83 x83Var, x83 x83Var2, long j) {
        this.U = 0;
        this.W = x83Var;
        this.X = x83Var2;
        this.V = j;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        long jB;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.X;
        Object obj3 = this.W;
        long j = this.V;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float fFloatValue = ((Number) ((x83) obj3).c()).floatValue();
                v66Var.r(fFloatValue);
                v66Var.s(fFloatValue);
                rs1 rs1Var = (rs1) ((x83) obj2).c();
                if (!pt0.e(rs1Var) || Float.intBitsToFloat((int) (v66Var.l0 >> 32)) <= 0.0f || Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)) <= 0.0f) {
                    jB = qh7.b;
                } else {
                    x16 x16VarA = pt0.a(rs1Var);
                    float f = x16VarA.a;
                    float fIntBitsToFloat = ((Float.intBitsToFloat((int) (j >> 32)) * (x16VarA.c - f)) + f) / Float.intBitsToFloat((int) (v66Var.l0 >> 32));
                    float f2 = x16VarA.b;
                    jB = hz4.b(fIntBitsToFloat, ((Float.intBitsToFloat((int) (j & 4294967295L)) * (x16VarA.d - f2)) + f2) / Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)));
                }
                v66Var.D(jB);
                return mm7Var;
            case 1:
                qz6 qz6Var = (qz6) obj3;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fFloatValue2 = ((Number) ((qz6) obj2).getValue()).floatValue() * Float.intBitsToFloat((int) (lj2Var.d() >> 32));
                float fIntBitsToFloat2 = lj2Var.getLayoutDirection() == d64.V ? Float.intBitsToFloat((int) (lj2Var.d() >> 32)) - fFloatValue2 : 0.0f;
                lj2.x0(lj2Var, ef1.b(((qz6Var != null ? ((Number) qz6Var.getValue()).floatValue() : 0.0f) * 0.12f) + 0.26f, j), (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(fFloatValue2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)))) & 4294967295L), 0.0f, null, 0, 120);
                return mm7Var;
            case 2:
                oy4 oy4Var = (oy4) obj2;
                x43 x43Var = (x43) obj;
                x43Var.getClass();
                ((oy4) obj3).setValue(Boolean.valueOf(x43Var.b()));
                if (!x43Var.b() && ((String) oy4Var.getValue()).length() != 6) {
                    oy4Var.setValue(d19.h(j));
                }
                return mm7Var;
            default:
                ec5 ec5Var = (ec5) obj2;
                lj2 lj2Var2 = (lj2) obj;
                lj2Var2.getClass();
                lj2.x0(lj2Var2, ef1.b(xu9.b(((Number) ((x83) obj3).c()).floatValue(), 0.0f, 1.0f) * 0.22f, j), 0L, 0L, 0.0f, null, 0, 126);
                mo6 mo6Var = ec5Var.c;
                x16 x16Var = ec5Var.a;
                c89 c89VarA = mo6Var.a(x16Var.d(), lj2Var2.getLayoutDirection(), lj2Var2);
                float f3 = x16Var.a;
                float f4 = x16Var.b;
                ((i36) lj2Var2.J().V).U(f3, f4);
                try {
                    d89.c(lj2Var2, c89VarA, ef1.b, 28);
                    return mm7Var;
                } finally {
                    ((i36) lj2Var2.J().V).U(-f3, -f4);
                }
        }
    }

    public /* synthetic */ jq0(int i, long j, Object obj, Object obj2) {
        this.U = i;
        this.V = j;
        this.W = obj;
        this.X = obj2;
    }

    public /* synthetic */ jq0(jv3 jv3Var, long j, qz6 qz6Var) {
        this.U = 1;
        this.W = jv3Var;
        this.V = j;
        this.X = qz6Var;
    }
}
