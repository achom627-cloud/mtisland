package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class k92 implements wn3, gr1 {
    public final /* synthetic */ int U = 0;
    public final ip3 V;
    public final go3 W;
    public final la3 X;
    public final la3 Y;
    public final xq1 Z;
    public final en3 a0;
    public final Object b0;
    public final hj3 c0;

    public k92(pa6 pa6Var, byte[] bArr, k92 k92Var) {
        go3 go3Var;
        la3 la3Var;
        la3 la3Var2;
        this.a0 = pa6Var;
        this.b0 = bArr;
        this.V = k92Var.c();
        switch (k92Var.U) {
            case 0:
                go3Var = k92Var.W;
                break;
            default:
                go3Var = k92Var.W;
                break;
        }
        this.W = go3Var;
        switch (k92Var.U) {
            case 0:
                la3Var = k92Var.X;
                break;
            default:
                la3Var = k92Var.X;
                break;
        }
        this.X = la3Var;
        switch (k92Var.U) {
            case 0:
                la3Var2 = k92Var.Y;
                break;
            default:
                la3Var2 = k92Var.Y;
                break;
        }
        this.Y = la3Var2;
        this.c0 = k92Var.a();
        this.Z = k92Var.g();
    }

    @Override // defpackage.wn3
    public final hj3 a() {
        switch (this.U) {
            case 0:
                return (ka5) this.c0;
            default:
                return this.c0;
        }
    }

    public final ob0 b() {
        int i = this.U;
        Object obj = this.b0;
        switch (i) {
            case 0:
                return (ob0) obj;
            default:
                byte[] bArr = (byte[]) obj;
                int length = bArr.length;
                d90 d90Var = new d90();
                d90Var.F(length, bArr);
                return new kx6(d90Var);
        }
    }

    public final ip3 c() {
        int i = this.U;
        return this.V;
    }

    @Override // defpackage.gr1
    public final xq1 g() {
        switch (this.U) {
            case 0:
                break;
        }
        return this.Z;
    }

    public final String toString() {
        return "HttpResponse[" + y().c().T() + ", " + c() + ']';
    }

    public final en3 y() {
        int i = this.U;
        en3 en3Var = this.a0;
        switch (i) {
            case 0:
                return en3Var;
            default:
                return (pa6) en3Var;
        }
    }

    public k92(en3 en3Var, wo3 wo3Var) {
        this.a0 = en3Var;
        this.Z = wo3Var.f;
        this.V = wo3Var.a;
        this.W = wo3Var.d;
        this.X = wo3Var.b;
        this.Y = wo3Var.g;
        Object obj = wo3Var.e;
        ob0 ob0Var = obj instanceof ob0 ? (ob0) obj : null;
        if (ob0Var == null) {
            ob0.a.getClass();
            ob0Var = nb0.b;
        }
        this.b0 = ob0Var;
        this.c0 = wo3Var.c;
    }
}
