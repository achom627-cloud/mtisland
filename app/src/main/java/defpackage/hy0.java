package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hy0 implements x83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ float V;
    public final /* synthetic */ gr1 W;
    public final /* synthetic */ xy6 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ hy0(lj ljVar, float f, dt7 dt7Var, oy4 oy4Var, oy4 oy4Var2, gr1 gr1Var, oy4 oy4Var3, xy6 xy6Var) {
        this.Y = ljVar;
        this.V = f;
        this.Z = dt7Var;
        this.a0 = oy4Var;
        this.b0 = oy4Var2;
        this.W = gr1Var;
        this.c0 = oy4Var3;
        this.X = xy6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj = this.c0;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        switch (i) {
            case 0:
                f26 f26Var = (f26) obj5;
                f26Var.U = true;
                py0.z((f26) obj4, (f26) obj3, f26Var, this.V, (bn0) obj2, this.W, (an0) obj, this.X);
                break;
            default:
                lj ljVar = (lj) obj5;
                dt7 dt7Var = (dt7) obj4;
                oy4 oy4Var = (oy4) obj3;
                oy4 oy4Var2 = (oy4) obj2;
                oy4 oy4Var3 = (oy4) obj;
                float fFloatValue = ((Number) ljVar.e()).floatValue();
                if (Math.abs(fFloatValue) > this.V) {
                    x1a.f(dt7Var, oy4Var, oy4Var2, fFloatValue < 0.0f ? j21.Y : j21.Z);
                }
                oy4Var3.setValue(Boolean.FALSE);
                t7a.e(this.W, null, null, new vp2(ljVar, this.X, null, 2), 3);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ hy0(f26 f26Var, f26 f26Var2, f26 f26Var3, float f, bn0 bn0Var, gr1 gr1Var, an0 an0Var, xy6 xy6Var) {
        this.Y = f26Var;
        this.Z = f26Var2;
        this.a0 = f26Var3;
        this.V = f;
        this.b0 = bn0Var;
        this.W = gr1Var;
        this.c0 = an0Var;
        this.X = xy6Var;
    }
}
