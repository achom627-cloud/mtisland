package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xh4 extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ zh4 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh4(zh4 zh4Var, int i) {
        super(0);
        this.V = i;
        this.W = zh4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.V;
        zh4 zh4Var = this.W;
        switch (i) {
            case 0:
                ji4 ji4VarG = zh4Var.g();
                float fA = 0.0f;
                if (ji4VarG != null) {
                    if (zh4Var.k() < 0.0f) {
                        ii4 ii4VarE = zh4Var.e();
                        if (ii4VarE != null) {
                            fA = ii4VarE.b(ji4VarG);
                        }
                    } else {
                        ii4 ii4VarE2 = zh4Var.e();
                        fA = ii4VarE2 != null ? ii4VarE2.a(ji4VarG) : 1.0f;
                    }
                }
                return Float.valueOf(fA);
            case 1:
                return Float.valueOf((((Boolean) zh4Var.X.getValue()).booleanValue() && zh4Var.i() % 2 == 0) ? -zh4Var.k() : zh4Var.k());
            default:
                return Boolean.valueOf(zh4Var.i() == ((Number) zh4Var.W.getValue()).intValue() && zh4Var.j() == zh4Var.h());
        }
    }
}
