package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nz6 {
    public static final nz6 f = new nz6(cg7.b, 0, 0, 0);
    public final int a;
    public final cg7 b;
    public final int c;
    public final int d;
    public final int e;

    public nz6(cg7 cg7Var, int i, int i2, int i3) {
        this.b = cg7Var;
        this.a = i;
        this.c = i2;
        this.d = i3;
        this.e = i2 > 62 ? 21 : i2 > 31 ? 20 : i2 > 0 ? 10 : 0;
    }

    public final nz6 a(int i) {
        int i2;
        cg7 ts6Var = this.b;
        int i3 = this.a;
        int i4 = this.d;
        if (i3 == 4 || i3 == 2) {
            int[] iArr = vj3.b[i3];
            i3 = 0;
            int i5 = iArr[0];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            ts6Var.getClass();
            i4 += i7;
            ts6Var = new ts6(ts6Var, i6, i7);
        }
        int i8 = this.c;
        if (i8 == 0 || i8 == 31) {
            i2 = 18;
        } else {
            i2 = i8 == 62 ? 9 : 8;
        }
        int i9 = i8 + 1;
        nz6 nz6Var = new nz6(ts6Var, i3, i9, i4 + i2);
        return i9 == 2078 ? nz6Var.b(i + 1) : nz6Var;
    }

    public final nz6 b(int i) {
        int i2 = this.c;
        if (i2 == 0) {
            return this;
        }
        cg7 cg7Var = this.b;
        cg7Var.getClass();
        return new nz6(new a40(cg7Var, i - i2, i2), this.a, 0, this.d);
    }

    public final boolean c(nz6 nz6Var) {
        int i = this.d + (vj3.b[this.a][nz6Var.a] >> 16);
        int i2 = nz6Var.c;
        int i3 = this.c;
        if (i3 < i2) {
            i += nz6Var.e - this.e;
        } else if (i3 > i2 && i2 > 0) {
            i += 10;
        }
        return i <= nz6Var.d;
    }

    public final nz6 d(int i, int i2) {
        int i3 = this.d;
        cg7 ts6Var = this.b;
        int i4 = this.a;
        if (i != i4) {
            int i5 = vj3.b[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            ts6Var.getClass();
            i3 += i7;
            ts6Var = new ts6(ts6Var, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        ts6Var.getClass();
        return new nz6(new ts6(ts6Var, i2, i8), i, 0, i3 + i8);
    }

    public final nz6 e(int i, int i2) {
        int i3 = this.a;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = vj3.d[i3][i];
        cg7 cg7Var = this.b;
        cg7Var.getClass();
        return new nz6(new ts6(new ts6(cg7Var, i5, i4), i2, 5), i3, 0, this.d + i4 + 5);
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", vj3.a[this.a], Integer.valueOf(this.d), Integer.valueOf(this.c));
    }
}
