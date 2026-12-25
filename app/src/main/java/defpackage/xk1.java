package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class xk1 {
    public final ra3 a;
    public l81 b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final ux3 d = new ux3();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public xk1(ra3 ra3Var, l81 l81Var) {
        this.a = ra3Var;
        this.b = l81Var;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            nd5 nd5Var = this.b.a;
            nd5Var.f(jd5.c);
            nd5Var.d[nd5Var.e - nd5Var.b[nd5Var.c - 1].a] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        l81 l81Var = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        l81Var.getClass();
        if (size != 0) {
            nd5 nd5Var2 = l81Var.a;
            nd5Var2.f(mc5.c);
            u79.e(nd5Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                nd5 nd5Var = this.b.a;
                nd5Var.f(bd5.c);
                int i3 = nd5Var.e - nd5Var.b[nd5Var.c - 1].a;
                int[] iArr = nd5Var.d;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                nd5 nd5Var2 = this.b.a;
                nd5Var2.f(xc5.c);
                int i6 = nd5Var2.e - nd5Var2.b[nd5Var2.c - 1].a;
                int[] iArr2 = nd5Var2.d;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        iv6 iv6Var = this.a.G;
        int i = z ? iv6Var.i : iv6Var.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            al1.a("Tried to seek backward");
        }
        if (i2 > 0) {
            nd5 nd5Var = this.b.a;
            nd5Var.f(fc5.c);
            nd5Var.d[nd5Var.e - nd5Var.b[nd5Var.c - 1].a] = i2;
            this.f = i;
        }
    }

    public final void e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                al1.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
