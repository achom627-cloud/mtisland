package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class mg6 {
    public final byte[] a;
    public int b;
    public int c;
    public k26 d;
    public boolean e;
    public mg6 f;
    public mg6 g;

    public mg6() {
        this.a = new byte[8192];
        this.e = true;
        this.d = null;
    }

    public final int a() {
        return this.a.length - this.c;
    }

    public final int b() {
        return this.c - this.b;
    }

    public final byte c(int i) {
        return this.a[this.b + i];
    }

    public final mg6 d() {
        mg6 mg6Var = this.f;
        mg6 mg6Var2 = this.g;
        if (mg6Var2 != null) {
            mg6Var2.getClass();
            mg6Var2.f = this.f;
        }
        mg6 mg6Var3 = this.f;
        if (mg6Var3 != null) {
            mg6Var3.getClass();
            mg6Var3.g = this.g;
        }
        this.f = null;
        this.g = null;
        return mg6Var;
    }

    public final void e(mg6 mg6Var) {
        mg6Var.getClass();
        mg6Var.g = this;
        mg6Var.f = this.f;
        mg6 mg6Var2 = this.f;
        if (mg6Var2 != null) {
            mg6Var2.g = mg6Var;
        }
        this.f = mg6Var;
    }

    public final mg6 f() {
        k26 k26Var = this.d;
        if (k26Var == null) {
            mg6 mg6Var = rg6.a;
            k26Var = new k26();
            this.d = k26Var;
        }
        int i = this.b;
        int i2 = this.c;
        k26.b.incrementAndGet(k26Var);
        return new mg6(this.a, i, i2, k26Var);
    }

    public final void g(mg6 mg6Var, int i) {
        mg6Var.getClass();
        if (!mg6Var.e) {
            ev2.r("only owner can write");
            return;
        }
        if (mg6Var.c + i > 8192) {
            k26 k26Var = mg6Var.d;
            if (k26Var != null && k26Var.a > 0) {
                b66.j();
                return;
            }
            int i2 = mg6Var.c;
            int i3 = mg6Var.b;
            if ((i2 + i) - i3 > 8192) {
                b66.j();
                return;
            }
            byte[] bArr = mg6Var.a;
            bt.i(0, i3, i2, bArr, bArr);
            mg6Var.c -= mg6Var.b;
            mg6Var.b = 0;
        }
        byte[] bArr2 = this.a;
        byte[] bArr3 = mg6Var.a;
        int i4 = mg6Var.c;
        int i5 = this.b;
        bt.i(i4, i5, i5 + i, bArr2, bArr3);
        mg6Var.c += i;
        this.b += i;
    }

    public mg6(byte[] bArr, int i, int i2, k26 k26Var) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = k26Var;
        this.e = false;
    }
}
