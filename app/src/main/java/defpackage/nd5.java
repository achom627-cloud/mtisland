package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class nd5 extends v79 {
    public int c;
    public int e;
    public int g;
    public ld5[] b = new ld5[16];
    public int[] d = new int[16];
    public Object[] f = new Object[16];

    public final void c() {
        this.c = 0;
        this.e = 0;
        Arrays.fill(this.f, 0, this.g, (Object) null);
        this.g = 0;
    }

    public final void d(yr yrVar, mv6 mv6Var, ev1 ev1Var, md5 md5Var) {
        if (this.c != 0) {
            vz vzVar = new vz(this);
            nd5 nd5Var = (nd5) vzVar.e;
            while (true) {
                ld5 ld5Var = nd5Var.b[vzVar.b];
                ma3 ma3VarB = ld5Var.b(vzVar);
                yr yrVar2 = yrVar;
                mv6 mv6Var2 = mv6Var;
                ev1 ev1Var2 = ev1Var;
                md5 md5Var2 = md5Var;
                try {
                    ld5Var.a(vzVar, yrVar2, mv6Var2, ev1Var2, md5Var2);
                    int i = vzVar.b;
                    int i2 = nd5Var.c;
                    if (i < i2) {
                        ld5 ld5Var2 = nd5Var.b[i];
                        vzVar.c += ld5Var2.a;
                        vzVar.d += ld5Var2.b;
                        int i3 = i + 1;
                        vzVar.b = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        yrVar = yrVar2;
                        mv6Var = mv6Var2;
                        ev1Var = ev1Var2;
                        md5Var = md5Var2;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    if (md5Var2 == null) {
                        throw th;
                    }
                    t29.c(th, new e5(27, ma3VarB, mv6Var2, md5Var2));
                    throw th;
                }
            }
        }
        c();
    }

    public final boolean e() {
        return this.c == 0;
    }

    public final void f(ld5 ld5Var) {
        int i = this.c;
        ld5[] ld5VarArr = this.b;
        if (i == ld5VarArr.length) {
            ld5[] ld5VarArr2 = new ld5[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(ld5VarArr, 0, ld5VarArr2, 0, i);
            this.b = ld5VarArr2;
        }
        int i2 = this.e;
        int i3 = ld5Var.a;
        int i4 = ld5Var.b;
        int i5 = i2 + i3;
        int[] iArr = this.d;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            bt.j(0, 0, length, iArr, iArr2);
            this.d = iArr2;
        }
        int i7 = this.g + i4;
        Object[] objArr = this.f;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.f = objArr2;
        }
        ld5[] ld5VarArr3 = this.b;
        int i9 = this.c;
        this.c = i9 + 1;
        ld5VarArr3[i9] = ld5Var;
        this.e += ld5Var.a;
        this.g += i4;
    }
}
