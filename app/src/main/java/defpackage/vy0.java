package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vy0 implements x83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ float V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ vy0(float f, gr1 gr1Var, an0 an0Var, xy6 xy6Var) {
        this.V = f;
        this.W = gr1Var;
        this.X = an0Var;
        this.Y = xy6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.W;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) obj3;
                an0 an0Var = (an0) obj2;
                xy6 xy6Var = (xy6) obj;
                float f = this.V;
                if (f > 0.0f) {
                    t7a.e(gr1Var, null, null, new oy0(an0Var, f, xy6Var, null, 1), 3);
                }
                return mm7.a;
            default:
                return Float.valueOf((((hp0) ((oy4) obj).getValue()).k ? ((dc2) obj2).C(((rs1) ((qz6) obj3).getValue()).g) : 0.0f) + this.V);
        }
    }

    public /* synthetic */ vy0(qz6 qz6Var, dc2 dc2Var, float f, oy4 oy4Var) {
        this.W = qz6Var;
        this.X = dc2Var;
        this.V = f;
        this.Y = oy4Var;
    }
}
