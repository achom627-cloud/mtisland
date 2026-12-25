package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ng6 {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public ng6 f;
    public ng6 g;

    public ng6(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        bArr.getClass();
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final ng6 a() {
        ng6 ng6Var = this.f;
        if (ng6Var == this) {
            ng6Var = null;
        }
        ng6 ng6Var2 = this.g;
        ng6Var2.getClass();
        ng6Var2.f = this.f;
        ng6 ng6Var3 = this.f;
        ng6Var3.getClass();
        ng6Var3.g = this.g;
        this.f = null;
        this.g = null;
        return ng6Var;
    }

    public final void b(ng6 ng6Var) {
        ng6Var.getClass();
        ng6Var.g = this;
        ng6Var.f = this.f;
        ng6 ng6Var2 = this.f;
        ng6Var2.getClass();
        ng6Var2.g = ng6Var;
        this.f = ng6Var;
    }

    public final ng6 c() {
        this.d = true;
        return new ng6(this.a, this.b, this.c, true, false);
    }

    public final void d(ng6 ng6Var, int i) {
        ng6Var.getClass();
        byte[] bArr = ng6Var.a;
        if (!ng6Var.e) {
            ev2.r("only owner can write");
            return;
        }
        int i2 = ng6Var.c;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (ng6Var.d) {
                b66.j();
                return;
            }
            int i4 = ng6Var.b;
            if (i3 - i4 > 8192) {
                b66.j();
                return;
            } else {
                bt.i(0, i4, i2, bArr, bArr);
                ng6Var.c -= ng6Var.b;
                ng6Var.b = 0;
            }
        }
        int i5 = ng6Var.c;
        int i6 = this.b;
        bt.i(i5, i6, i6 + i, this.a, bArr);
        ng6Var.c += i;
        this.b += i;
    }

    public ng6() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }
}
