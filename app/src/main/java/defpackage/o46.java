package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class o46 extends p46 {
    public final /* synthetic */ qp4 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ byte[] d;

    public o46(qp4 qp4Var, int i, byte[] bArr) {
        this.b = qp4Var;
        this.c = i;
        this.d = bArr;
    }

    @Override // defpackage.p46
    public final long a() {
        return this.c;
    }

    @Override // defpackage.p46
    public final qp4 b() {
        return this.b;
    }

    @Override // defpackage.p46
    public final void d(i06 i06Var) {
        if (i06Var.W) {
            ev2.r("closed");
        } else {
            i06Var.V.write(this.d, 0, this.c);
            i06Var.g();
        }
    }
}
