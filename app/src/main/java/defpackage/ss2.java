package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ss2 extends t54 implements z83 {
    public final /* synthetic */ int V;
    public final /* synthetic */ z83 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ss2(int i, z83 z83Var) {
        super(1);
        this.V = i;
        this.W = z83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.V;
        z83 z83Var = this.W;
        switch (i) {
            case 0:
                return new lx3(((long) ((Number) z83Var.n(Integer.valueOf((int) (((tx3) obj).a >> 32)))).intValue()) << 32);
            case 1:
                return new lx3(((long) ((Number) z83Var.n(Integer.valueOf((int) (((tx3) obj).a & 4294967295L)))).intValue()) & 4294967295L);
            case 2:
                return new lx3(((long) ((Number) z83Var.n(Integer.valueOf((int) (((tx3) obj).a >> 32)))).intValue()) << 32);
            default:
                return new lx3(((long) ((Number) z83Var.n(Integer.valueOf((int) (((tx3) obj).a & 4294967295L)))).intValue()) & 4294967295L);
        }
    }
}
