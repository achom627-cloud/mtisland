package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f60 implements z83 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    public /* synthetic */ f60(int i, int i2, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3) {
        this.V = i;
        this.W = i2;
        this.X = oy4Var;
        this.Y = oy4Var2;
        this.Z = oy4Var3;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.Z;
        int i2 = this.W;
        Object obj3 = this.Y;
        int i3 = this.V;
        Object obj4 = this.X;
        switch (i) {
            case 0:
                oy4 oy4Var = (oy4) obj4;
                oy4 oy4Var2 = (oy4) obj3;
                oy4 oy4Var3 = (oy4) obj2;
                c64 c64Var = (c64) obj;
                c64Var.getClass();
                boolean z = Float.intBitsToFloat((int) (4294967295L & c64Var.k(0L))) <= ((float) (i3 - i2));
                if (!((Boolean) oy4Var.getValue()).booleanValue()) {
                    oy4Var2.setValue(Boolean.valueOf(z));
                    oy4Var.setValue(Boolean.TRUE);
                } else if (!((Boolean) oy4Var3.getValue()).booleanValue() && ((Boolean) oy4Var2.getValue()).booleanValue() != z) {
                    oy4Var2.setValue(Boolean.valueOf(z));
                }
                break;
            default:
                tl5 tl5Var = (tl5) obj3;
                sl5.k((sl5) obj, tl5Var, ((lx3) ((d08) obj4).k0.k(new tx3((4294967295L & ((long) (i2 - tl5Var.V))) | (((long) (i3 - tl5Var.U)) << 32)), ((vn4) obj2).getLayoutDirection())).a);
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ f60(d08 d08Var, int i, tl5 tl5Var, int i2, vn4 vn4Var) {
        this.X = d08Var;
        this.V = i;
        this.Y = tl5Var;
        this.W = i2;
        this.Z = vn4Var;
    }
}
