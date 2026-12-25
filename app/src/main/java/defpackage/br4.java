package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class br4 implements xb6 {
    public final o0 a;
    public final ym7 b;
    public final rx2 c;

    public br4(ym7 ym7Var, rx2 rx2Var, o0 o0Var) {
        this.b = ym7Var;
        rx2Var.getClass();
        this.c = rx2Var;
        this.a = o0Var;
    }

    @Override // defpackage.xb6
    public final void a(Object obj, Object obj2) {
        bc6.k(this.b, obj, obj2);
    }

    @Override // defpackage.xb6
    public final void b(Object obj) {
        this.b.getClass();
        wm7 wm7Var = ((ib3) obj).unknownFields;
        if (wm7Var.e) {
            wm7Var.e = false;
        }
        this.c.getClass();
        kq5.z(obj);
        throw null;
    }

    @Override // defpackage.xb6
    public final boolean c(Object obj) {
        this.c.getClass();
        kq5.z(obj);
        throw null;
    }

    @Override // defpackage.xb6
    public final ib3 d() {
        o0 o0Var = this.a;
        return o0Var instanceof ib3 ? ((ib3) o0Var).i() : ((eb3) ((ib3) o0Var).c(5)).b();
    }

    @Override // defpackage.xb6
    public final int e(ib3 ib3Var) {
        this.b.getClass();
        return ib3Var.unknownFields.hashCode();
    }

    @Override // defpackage.xb6
    public final int f(ib3 ib3Var) {
        this.b.getClass();
        wm7 wm7Var = ib3Var.unknownFields;
        int i = wm7Var.d;
        if (i != -1) {
            return i;
        }
        int iF = 0;
        for (int i2 = 0; i2 < wm7Var.a; i2++) {
            int i3 = wm7Var.b[i2] >>> 3;
            iF += re1.f(3, (gc0) wm7Var.c[i2]) + re1.i(i3) + re1.h(2) + (re1.h(1) * 2);
        }
        wm7Var.d = iF;
        return iF;
    }

    @Override // defpackage.xb6
    public final void g(Object obj, vz vzVar, ox2 ox2Var) {
        this.b.getClass();
        ym7.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.xb6
    public final void h(Object obj, i36 i36Var) {
        this.c.getClass();
        kq5.z(obj);
        throw null;
    }

    @Override // defpackage.xb6
    public final boolean i(ib3 ib3Var, ib3 ib3Var2) {
        this.b.getClass();
        return ib3Var.unknownFields.equals(ib3Var2.unknownFields);
    }
}
