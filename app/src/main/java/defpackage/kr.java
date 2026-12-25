package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class kr implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;

    public /* synthetic */ kr(qz6 qz6Var, int i) {
        this.U = i;
        this.V = qz6Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                s86 s86Var = or.a;
                v66Var.r(((Number) qz6Var.getValue()).floatValue());
                v66Var.s(((Number) qz6Var.getValue()).floatValue());
                break;
            default:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                float fFloatValue = (((Number) qz6Var.getValue()).floatValue() * 0.02f) + 1.0f;
                v66Var2.r(fFloatValue);
                v66Var2.s(fFloatValue);
                break;
        }
        return mm7Var;
    }
}
