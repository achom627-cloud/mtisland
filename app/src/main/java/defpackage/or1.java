package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class or1 implements ob0 {
    public final ob0 b;
    public final d90 c;
    public long d;
    public long e;

    public or1(ob0 ob0Var) {
        ob0Var.getClass();
        this.b = ob0Var;
        this.c = new d90();
    }

    @Override // defpackage.ob0, defpackage.jc0
    public final void a(Throwable th) {
        this.b.a(th);
    }

    @Override // defpackage.ob0, defpackage.jc0
    public final Throwable b() {
        return this.b.b();
    }

    public final void c() {
        d();
        this.d += this.c.y(this.b.e());
    }

    public final void d() {
        long j = this.e;
        long j2 = this.d;
        long j3 = this.c.W;
        this.e = (j2 - j3) + j;
        this.d = j3;
    }

    @Override // defpackage.ob0
    public final d90 e() {
        c();
        return this.c;
    }

    @Override // defpackage.ob0
    public final boolean g() {
        return this.c.J() && this.b.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.ob0
    public final Object h(int i, sp1 sp1Var) {
        nr1 nr1Var;
        if (sp1Var instanceof nr1) {
            nr1Var = (nr1) sp1Var;
            int i2 = nr1Var.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nr1Var.Z = i2 - Integer.MIN_VALUE;
            } else {
                nr1Var = new nr1(this, sp1Var);
            }
        } else {
            nr1Var = new nr1(this, sp1Var);
        }
        Object objH = nr1Var.X;
        int i3 = nr1Var.Z;
        if (i3 == 0) {
            fy9.e(objH);
            c();
            if (this.c.W >= i) {
                return Boolean.TRUE;
            }
            nr1Var.Z = 1;
            objH = this.b.h(i, nr1Var);
            hr1 hr1Var = hr1.U;
            if (objH == hr1Var) {
                return hr1Var;
            }
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fy9.e(objH);
        }
        if (!((Boolean) objH).booleanValue()) {
            return Boolean.FALSE;
        }
        c();
        return Boolean.TRUE;
    }
}
