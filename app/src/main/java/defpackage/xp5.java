package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xp5 implements x83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ x83 W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public /* synthetic */ xp5(q93 q93Var, oy4 oy4Var, oy4 oy4Var2, boolean z, oy4 oy4Var3, oy4 oy4Var4, oy4 oy4Var5, x83 x83Var) {
        this.X = q93Var;
        this.Y = oy4Var;
        this.Z = oy4Var2;
        this.V = z;
        this.a0 = oy4Var3;
        this.b0 = oy4Var4;
        this.c0 = oy4Var5;
        this.W = x83Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        boolean z = false;
        x83 x83Var = this.W;
        Object obj = this.c0;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        boolean z2 = this.V;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        switch (i) {
            case 0:
                gr1 gr1Var = (gr1) obj4;
                sq6 sq6Var = (sq6) obj3;
                x83 x83Var2 = (x83) obj5;
                z83 z83Var = (z83) obj2;
                ((dt7) obj6).d();
                df9.c(gr1Var, sq6Var, x83Var2, z2 ? new f55(10, x83Var) : new op5(z83Var, obj, 0));
                break;
            default:
                q93 q93Var = (q93) obj6;
                oy4 oy4Var = (oy4) obj3;
                oy4 oy4Var2 = (oy4) obj2;
                oy4 oy4Var3 = (oy4) obj;
                Object value = ((oy4) obj5).getValue();
                if (((Boolean) ((oy4) obj4).getValue()).booleanValue() && z2) {
                    z = true;
                }
                q93Var.o(value, Boolean.valueOf(z), oy4Var.getValue(), oy4Var2.getValue(), oy4Var3.getValue());
                x83Var.c();
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ xp5(dt7 dt7Var, boolean z, x83 x83Var, gr1 gr1Var, sq6 sq6Var, x83 x83Var2, z83 z83Var, Object obj) {
        this.X = dt7Var;
        this.V = z;
        this.W = x83Var;
        this.Z = gr1Var;
        this.a0 = sq6Var;
        this.Y = x83Var2;
        this.b0 = z83Var;
        this.c0 = obj;
    }
}
