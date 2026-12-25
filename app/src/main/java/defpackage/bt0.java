package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bt0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ lj V;
    public final /* synthetic */ zh3 W;
    public final /* synthetic */ oy4 X;

    public /* synthetic */ bt0(lj ljVar, zh3 zh3Var, oy4 oy4Var, int i) {
        this.U = i;
        this.V = ljVar;
        this.W = zh3Var;
        this.X = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        boolean z = true;
        oy4 oy4Var = this.X;
        zh3 zh3Var = this.W;
        lj ljVar = this.V;
        switch (i) {
            case 0:
                String str = gt0.a;
                if (!((Boolean) oy4Var.getValue()).booleanValue() && ((Number) ljVar.e()).floatValue() <= 0.0f && zh3Var.l <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                String[] strArr = hu0.a;
                if (!((Boolean) oy4Var.getValue()).booleanValue() && ((Number) ljVar.e()).floatValue() <= 0.0f && zh3Var.l <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                String[] strArr2 = n01.a;
                if (!((Boolean) oy4Var.getValue()).booleanValue() && ((Number) ljVar.e()).floatValue() <= 0.0f && zh3Var.l <= 0) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
