package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class va2 extends ae5 {
    public final gp1 a;
    public final long b;
    public final /* synthetic */ Object c;

    public va2(gp1 gp1Var, Object obj) {
        this.c = obj;
        if (gp1Var == null) {
            gp1 gp1Var2 = cp1.a;
            gp1Var = cp1.b;
        }
        this.a = gp1Var;
        this.b = ((byte[]) obj).length;
    }

    @Override // defpackage.be5
    public final Long a() {
        return Long.valueOf(this.b);
    }

    @Override // defpackage.be5
    public final gp1 b() {
        return this.a;
    }

    @Override // defpackage.ae5
    public final byte[] d() {
        return (byte[]) this.c;
    }
}
