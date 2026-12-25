package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class e27 {
    public final kl0 a;
    public final i14 b;
    public final l08 c;
    public final e27[] d;
    public final sv4 e;
    public final q14 f;
    public boolean g;
    public String h;
    public String i;

    public e27(kl0 kl0Var, i14 i14Var, l08 l08Var, e27[] e27VarArr) {
        kl0Var.getClass();
        this.a = kl0Var;
        this.b = i14Var;
        this.c = l08Var;
        this.d = e27VarArr;
        this.e = i14Var.b;
        this.f = i14Var.a;
        int iOrdinal = l08Var.ordinal();
        if (e27VarArr != null) {
            e27 e27Var = e27VarArr[iOrdinal];
            if (e27Var == null && e27Var == this) {
                return;
            }
            e27VarArr[iOrdinal] = this;
        }
    }

    public final e27 a(rl6 rl6Var) {
        e27 e27Var;
        rl6Var.getClass();
        i14 i14Var = this.b;
        l08 l08VarE = o59.e(i14Var, rl6Var);
        char c = l08VarE.U;
        kl0 kl0Var = this.a;
        kl0Var.i(c);
        kl0Var.a = true;
        String str = this.h;
        if (str != null) {
            String strB = this.i;
            if (strB == null) {
                strB = rl6Var.b();
            }
            kl0Var.g();
            kl0Var.m(str);
            kl0Var.i(':');
            u(strB);
            this.h = null;
            this.i = null;
        }
        if (this.c == l08VarE) {
            return this;
        }
        e27[] e27VarArr = this.d;
        return (e27VarArr == null || (e27Var = e27VarArr[l08VarE.ordinal()]) == null) ? new e27(kl0Var, i14Var, l08VarE, e27VarArr) : e27Var;
    }

    public final void b(boolean z) {
        if (this.g) {
            u(String.valueOf(z));
        } else {
            ((ts8) this.a.b).n(String.valueOf(z));
        }
    }

    public final void c(rl6 rl6Var, int i, boolean z) {
        rl6Var.getClass();
        g(rl6Var, i);
        b(z);
    }

    public final void d(byte b) {
        if (this.g) {
            u(String.valueOf((int) b));
        } else {
            this.a.h(b);
        }
    }

    public final void e(char c) {
        u(String.valueOf(c));
    }

    public final void f(double d) {
        if (this.g) {
            u(String.valueOf(d));
        } else {
            ((ts8) this.a.b).n(String.valueOf(d));
        }
        if (!this.f.h && Math.abs(d) > Double.MAX_VALUE) {
            throw new x14(w6a.e(Double.valueOf(d), null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        }
    }

    public final void g(rl6 rl6Var, int i) {
        rl6Var.getClass();
        int iOrdinal = this.c.ordinal();
        kl0 kl0Var = this.a;
        boolean z = true;
        if (iOrdinal == 1) {
            if (!kl0Var.a) {
                kl0Var.i(',');
            }
            kl0Var.g();
            return;
        }
        if (iOrdinal == 2) {
            if (kl0Var.a) {
                this.g = true;
                kl0Var.g();
                return;
            }
            if (i % 2 == 0) {
                kl0Var.i(',');
                kl0Var.g();
            } else {
                kl0Var.i(':');
                kl0Var.n();
                z = false;
            }
            this.g = z;
            return;
        }
        if (iOrdinal != 3) {
            if (!kl0Var.a) {
                kl0Var.i(',');
            }
            kl0Var.g();
            p99.e(this.b, rl6Var);
            u(rl6Var.e(i));
            kl0Var.i(':');
            kl0Var.n();
            return;
        }
        if (i == 0) {
            this.g = true;
        }
        if (i == 1) {
            kl0Var.i(',');
            kl0Var.n();
            this.g = false;
        }
    }

    public final void h(float f) {
        if (this.g) {
            u(String.valueOf(f));
        } else {
            ((ts8) this.a.b).n(String.valueOf(f));
        }
        if (!this.f.h && Math.abs(f) > Float.MAX_VALUE) {
            throw new x14(w6a.e(Float.valueOf(f), null), "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'");
        }
    }

    public final void i(rl6 rl6Var, int i, float f) {
        rl6Var.getClass();
        g(rl6Var, i);
        h(f);
    }

    public final e27 j(rl6 rl6Var) {
        rl6Var.getClass();
        boolean zA = f27.a(rl6Var);
        l08 l08Var = this.c;
        i14 i14Var = this.b;
        kl0 yk1Var = this.a;
        if (zA) {
            if (!(yk1Var instanceof zk1)) {
                yk1Var = new zk1((ts8) yk1Var.b, this.g);
            }
            return new e27(yk1Var, i14Var, l08Var, null);
        }
        if (rl6Var.f() && rl6Var.equals(a24.a)) {
            if (!(yk1Var instanceof yk1)) {
                yk1Var = new yk1((ts8) yk1Var.b, this.g);
            }
            return new e27(yk1Var, i14Var, l08Var, null);
        }
        if (this.h != null) {
            this.i = rl6Var.b();
        }
        return this;
    }

    public final e27 k(fu5 fu5Var, int i) {
        fu5Var.getClass();
        g(fu5Var, i);
        return j(fu5Var.j(i));
    }

    public final void l(int i) {
        if (this.g) {
            u(String.valueOf(i));
        } else {
            this.a.j(i);
        }
    }

    public final void m(int i, int i2, rl6 rl6Var) {
        rl6Var.getClass();
        g(rl6Var, i);
        l(i2);
    }

    public final void n(long j) {
        if (this.g) {
            u(String.valueOf(j));
        } else {
            this.a.k(j);
        }
    }

    public final void o(rl6 rl6Var, int i, long j) {
        rl6Var.getClass();
        g(rl6Var, i);
        n(j);
    }

    public final void p() {
        kl0 kl0Var = this.a;
        kl0Var.getClass();
        ((ts8) kl0Var.b).n("null");
    }

    public final void q(rl6 rl6Var, int i, p34 p34Var, Object obj) {
        rl6Var.getClass();
        if (obj != null || this.f.e) {
            rl6Var.getClass();
            g(rl6Var, i);
            if (p34Var.c().h()) {
                s(p34Var, obj);
            } else if (obj == null) {
                p();
            } else {
                s(p34Var, obj);
            }
        }
    }

    public final void r(rl6 rl6Var, int i, p34 p34Var, Object obj) {
        rl6Var.getClass();
        p34Var.getClass();
        g(rl6Var, i);
        s(p34Var, obj);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    public final void s(p34 p34Var, Object obj) {
        String strB;
        p34Var.getClass();
        i14 i14Var = this.b;
        q14 q14Var = i14Var.a;
        boolean z = p34Var instanceof wq5;
        ob1 ob1Var = q14Var.j;
        if (!z) {
            int iOrdinal = ob1Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    c2a c2aVarC = p34Var.c().c();
                    if (oz3.d(c2aVarC, c37.b) || oz3.d(c2aVarC, c37.e)) {
                        strB = pg9.b(i14Var, p34Var.c());
                    }
                } else if (iOrdinal != 2) {
                    ev2.m();
                    return;
                }
            }
            strB = null;
        } else if (ob1Var != ob1.U) {
            strB = pg9.b(i14Var, p34Var.c());
        } else {
            strB = null;
        }
        if (z) {
            wq5 wq5Var = (wq5) p34Var;
            if (obj == null) {
                b66.m("Value for serializer ", wq5Var.c(), " should always be non-null. Please report issue to the kotlinx.serialization tracker.");
                return;
            } else {
                sg9.e(wq5Var, this, obj);
                throw null;
            }
        }
        if (strB != null) {
            rl6 rl6VarC = p34Var.c();
            rl6VarC.getClass();
            p99.e(i14Var, rl6VarC);
            if (hg9.a(rl6VarC).contains(strB)) {
                String strB2 = p34Var.c().b();
                String strB3 = p34Var.c().b();
                throw new x14(kq5.q(uq1.o("Class '", strB3, "' cannot be serialized ", (q14Var.j == ob1.V && oz3.d(strB2, strB3)) ? "in ALL_JSON_OBJECTS class discriminator mode" : uq1.i('\'', "as base class '", strB2), " because it has property name that conflicts with JSON class discriminator '"), strB, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
            }
            c2a c2aVarC2 = p34Var.c().c();
            c2aVarC2.getClass();
            if (c2aVarC2 instanceof vl6) {
                ev2.r("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                return;
            }
            if (c2aVarC2 instanceof hu5) {
                ev2.r("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
                return;
            } else if (c2aVarC2 instanceof vq5) {
                ev2.r("Actual serializer for polymorphic cannot be polymorphic itself");
                return;
            } else {
                String strB4 = p34Var.c().b();
                this.h = strB;
                this.i = strB4;
            }
        }
        p34Var.d(this, obj);
    }

    public final void t(short s) {
        if (this.g) {
            u(String.valueOf((int) s));
        } else {
            this.a.l(s);
        }
    }

    public final void u(String str) {
        str.getClass();
        this.a.m(str);
    }

    public final void v(rl6 rl6Var, int i, String str) {
        rl6Var.getClass();
        str.getClass();
        g(rl6Var, i);
        u(str);
    }

    public final void w(rl6 rl6Var) {
        rl6Var.getClass();
        kl0 kl0Var = this.a;
        kl0Var.getClass();
        kl0Var.a = false;
        kl0Var.i(this.c.V);
    }

    public final boolean x(rl6 rl6Var) {
        rl6Var.getClass();
        return this.f.a;
    }
}
