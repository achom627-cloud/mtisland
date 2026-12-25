package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ar4 implements wb6 {
    public final n0 a;
    public final xm7 b;
    public final qx2 c;

    public ar4(xm7 xm7Var, qx2 qx2Var, n0 n0Var) {
        this.b = xm7Var;
        qx2Var.getClass();
        this.c = qx2Var;
        this.a = n0Var;
    }

    @Override // defpackage.wb6
    public final void a(Object obj, Object obj2) {
        ac6.k(this.b, obj, obj2);
    }

    @Override // defpackage.wb6
    public final void b(Object obj) {
        this.b.getClass();
        vm7 vm7Var = ((hb3) obj).unknownFields;
        if (vm7Var.e) {
            vm7Var.e = false;
        }
        this.c.getClass();
        kq5.z(obj);
        throw null;
    }

    @Override // defpackage.wb6
    public final boolean c(Object obj) {
        this.c.getClass();
        kq5.z(obj);
        throw null;
    }

    @Override // defpackage.wb6
    public final hb3 d() {
        n0 n0Var = this.a;
        return n0Var instanceof hb3 ? ((hb3) n0Var).m() : ((db3) ((hb3) n0Var).g(5)).b();
    }

    @Override // defpackage.wb6
    public final void e(Object obj, i86 i86Var) {
        this.c.getClass();
        kq5.z(obj);
        throw null;
    }

    @Override // defpackage.wb6
    public final int f(hb3 hb3Var) {
        this.b.getClass();
        return hb3Var.unknownFields.hashCode();
    }

    @Override // defpackage.wb6
    public final int g(hb3 hb3Var) {
        this.b.getClass();
        vm7 vm7Var = hb3Var.unknownFields;
        int i = vm7Var.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < vm7Var.a; i2++) {
            int i3 = vm7Var.b[i2] >>> 3;
            iA += se1.a(3, (ec0) vm7Var.c[i2]) + se1.e(i3) + se1.d(2) + (se1.d(1) * 2);
        }
        vm7Var.d = iA;
        return iA;
    }

    @Override // defpackage.wb6
    public final void h(Object obj, byte[] bArr, int i, int i2, qs qsVar) {
        hb3 hb3Var = (hb3) obj;
        if (hb3Var.unknownFields == vm7.f) {
            hb3Var.unknownFields = vm7.c();
        }
        throw uq1.g(obj);
    }

    @Override // defpackage.wb6
    public final void i(Object obj, vz vzVar, nx2 nx2Var) {
        this.b.getClass();
        xm7.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.wb6
    public final boolean j(hb3 hb3Var, hb3 hb3Var2) {
        this.b.getClass();
        return hb3Var.unknownFields.equals(hb3Var2.unknownFields);
    }
}
