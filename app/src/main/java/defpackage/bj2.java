package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class bj2 extends t54 implements x83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ gr1 Y;
    public final /* synthetic */ oy4 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj2(x83 x83Var, oy4 oy4Var, gr1 gr1Var, oy4 oy4Var2, int i) {
        super(0);
        this.V = i;
        this.W = x83Var;
        this.X = oy4Var;
        this.Y = gr1Var;
        this.Z = oy4Var2;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.V;
        mm7 mm7Var = mm7.a;
        x83 x83Var = this.W;
        gr1 gr1Var = this.Y;
        oy4 oy4Var = this.X;
        oy4 oy4Var2 = this.Z;
        switch (i) {
            case 0:
                pi2 pi2Var = (pi2) oy4Var.getValue();
                if (pi2Var != null) {
                    t7a.e(gr1Var, null, null, new yi2(pi2Var, null, 2), 3);
                }
                if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                    x83Var.c();
                }
                oy4Var2.setValue(Boolean.FALSE);
                break;
            default:
                pi2 pi2Var2 = (pi2) oy4Var.getValue();
                if (pi2Var2 != null) {
                    t7a.e(gr1Var, null, null, new yi2(pi2Var2, null, 3), 3);
                }
                if (((Boolean) oy4Var2.getValue()).booleanValue()) {
                    x83Var.c();
                }
                oy4Var2.setValue(Boolean.FALSE);
                break;
        }
        return mm7Var;
    }
}
