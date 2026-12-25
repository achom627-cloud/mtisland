package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wq implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lj V;

    public /* synthetic */ wq(lj ljVar, int i) {
        this.U = i;
        this.V = ljVar;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        lj ljVar = this.V;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float fFloatValue = ((Number) ljVar.e()).floatValue();
                float f = (0.4f * fFloatValue) + 0.6f;
                v66Var.r(f);
                v66Var.s(f);
                v66Var.c(xu9.b(fFloatValue, 0.0f, 1.0f));
                break;
            case 1:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.c(((Number) ljVar.e()).floatValue());
                break;
            case 2:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                v66Var3.p(((Number) ljVar.e()).floatValue());
                break;
            case 3:
                v66 v66Var4 = (v66) obj;
                v66Var4.getClass();
                v66Var4.p(((Number) ljVar.e()).floatValue());
                break;
            case 4:
                v66 v66Var5 = (v66) obj;
                v66Var5.getClass();
                v66Var5.p(((Number) ljVar.e()).floatValue());
                break;
            case 5:
                v66 v66Var6 = (v66) obj;
                v66Var6.getClass();
                float fFloatValue2 = ((Number) ljVar.e()).floatValue();
                v66Var6.c(xu9.b(fFloatValue2, 0.0f, 1.0f));
                float f2 = (fFloatValue2 * 0.13999999f) + 0.86f;
                v66Var6.r(f2);
                v66Var6.s(f2);
                break;
            case 6:
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fFloatValue3 = (1.0f - ((Number) ljVar.e()).floatValue()) * 0.3f;
                if (fFloatValue3 > 0.001f) {
                    lj2.x0(lj2Var, ef1.b(fFloatValue3, ef1.b), 0L, 0L, 0.0f, null, 0, 126);
                }
                break;
            case 7:
                v66 v66Var7 = (v66) obj;
                v66Var7.getClass();
                float fFloatValue4 = ((Number) ljVar.e()).floatValue();
                v66Var7.r(fFloatValue4);
                v66Var7.s(fFloatValue4);
                v66Var7.p((1.0f - fFloatValue4) * (-60.0f));
                break;
            default:
                v66 v66Var8 = (v66) obj;
                v66Var8.getClass();
                v66Var8.c(xu9.b(((Number) ljVar.e()).floatValue(), 0.0f, 1.0f));
                v66Var8.r((((Number) ljVar.e()).floatValue() * 0.4f) + 0.6f);
                v66Var8.s((((Number) ljVar.e()).floatValue() * 0.4f) + 0.6f);
                break;
        }
        return mm7Var;
    }
}
