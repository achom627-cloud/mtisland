package defpackage;

import java.lang.reflect.Array;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class vz {
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public int d;
    public Object e;

    public vz(int i, int i2) {
        this.a = 0;
        this.e = new ts8[i];
        for (int i3 = 0; i3 < i; i3++) {
            ((ts8[]) this.e)[i3] = new ts8(((i2 + 4) * 17) + 1, 2);
        }
        this.d = i2 * 17;
        this.c = i;
        this.b = -1;
    }

    public static void X(int i) throws yz3 {
        if ((i & 3) != 0) {
            throw yz3.f();
        }
    }

    public static void Y(int i) throws yz3 {
        if ((i & 7) != 0) {
            throw yz3.f();
        }
    }

    public static final void v0(int i) throws l78 {
        if ((i & 3) == 0) {
            return;
        }
        b66.p("Failed to parse the message.");
    }

    public void A(vy3 vy3Var) throws yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof c13;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iZ = oe1Var.z();
                X(iZ);
                int iD = oe1Var.d() + iZ;
                do {
                    vy3Var.add(Float.valueOf(oe1Var.p()));
                } while (oe1Var.d() < iD);
                return;
            }
            if (i2 != 5) {
                throw yz3.c();
            }
            do {
                vy3Var.add(Float.valueOf(oe1Var.p()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        c13 c13Var = (c13) vy3Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iZ2 = oe1Var.z();
            X(iZ2);
            int iD2 = oe1Var.d() + iZ2;
            do {
                c13Var.c(oe1Var.p());
            } while (oe1Var.d() < iD2);
            return;
        }
        if (i3 != 5) {
            throw yz3.c();
        }
        do {
            c13Var.c(oe1Var.p());
            if (oe1Var.e()) {
                return;
            } else {
                iY2 = oe1Var.y();
            }
        } while (iY2 == this.b);
        this.d = iY2;
    }

    public void A0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof x68;
        int i = this.b;
        if (z) {
            x68 x68Var = (x68) h78Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iU = s68Var.u();
                v0(iU);
                int iC = s68Var.c() + iU;
                while (s68Var.c() < iC) {
                    x68Var.c(s68Var.k());
                }
                u0(iC);
                return;
            }
            if (i2 != 5) {
                b66.n();
                return;
            }
            do {
                x68Var.c(s68Var.k());
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iU2 = s68Var.u();
                v0(iU2);
                int iC2 = s68Var.c() + iU2;
                while (s68Var.c() < iC2) {
                    h78Var.add(Float.valueOf(s68Var.k()));
                }
                u0(iC2);
                return;
            }
            if (i3 != 5) {
                b66.n();
                return;
            }
            do {
                h78Var.add(Float.valueOf(s68Var.k()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
        }
        this.d = iG;
    }

    public void B(wy3 wy3Var) throws zz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iZ = oe1Var.z();
            if ((iZ & 3) != 0) {
                throw new zz3("Failed to parse the message.");
            }
            int iD = oe1Var.d() + iZ;
            do {
                ((zw5) wy3Var).add(Float.valueOf(oe1Var.p()));
            } while (oe1Var.d() < iD);
            return;
        }
        if (i != 5) {
            throw zz3.b();
        }
        do {
            ((zw5) wy3Var).add(Float.valueOf(oe1Var.p()));
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void C(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ex3;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Integer.valueOf(oe1Var.q()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Integer.valueOf(oe1Var.q()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ex3 ex3Var = (ex3) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ex3Var.c(oe1Var.q());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ex3Var.c(oe1Var.q());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void D(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Integer.valueOf(oe1Var.q()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Integer.valueOf(oe1Var.q()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void E(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ig4;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Long.valueOf(oe1Var.r()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Long.valueOf(oe1Var.r()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ig4 ig4Var = (ig4) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ig4Var.c(oe1Var.r());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ig4Var.c(oe1Var.r());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void F(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Long.valueOf(oe1Var.r()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Long.valueOf(oe1Var.r()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void G(vy3 vy3Var) throws yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ex3;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iZ = oe1Var.z();
                X(iZ);
                int iD = oe1Var.d() + iZ;
                do {
                    vy3Var.add(Integer.valueOf(oe1Var.s()));
                } while (oe1Var.d() < iD);
                return;
            }
            if (i2 != 5) {
                throw yz3.c();
            }
            do {
                vy3Var.add(Integer.valueOf(oe1Var.s()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        ex3 ex3Var = (ex3) vy3Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iZ2 = oe1Var.z();
            X(iZ2);
            int iD2 = oe1Var.d() + iZ2;
            do {
                ex3Var.c(oe1Var.s());
            } while (oe1Var.d() < iD2);
            return;
        }
        if (i3 != 5) {
            throw yz3.c();
        }
        do {
            ex3Var.c(oe1Var.s());
            if (oe1Var.e()) {
                return;
            } else {
                iY2 = oe1Var.y();
            }
        } while (iY2 == this.b);
        this.d = iY2;
    }

    public void H(wy3 wy3Var) throws zz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iZ = oe1Var.z();
            if ((iZ & 3) != 0) {
                throw new zz3("Failed to parse the message.");
            }
            int iD = oe1Var.d() + iZ;
            do {
                ((zw5) wy3Var).add(Integer.valueOf(oe1Var.s()));
            } while (oe1Var.d() < iD);
            return;
        }
        if (i != 5) {
            throw zz3.b();
        }
        do {
            ((zw5) wy3Var).add(Integer.valueOf(oe1Var.s()));
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void I(vy3 vy3Var) throws yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ig4;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    vy3Var.add(Long.valueOf(oe1Var.t()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iZ = oe1Var.z();
            Y(iZ);
            int iD = oe1Var.d() + iZ;
            do {
                vy3Var.add(Long.valueOf(oe1Var.t()));
            } while (oe1Var.d() < iD);
            return;
        }
        ig4 ig4Var = (ig4) vy3Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                ig4Var.c(oe1Var.t());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iZ2 = oe1Var.z();
        Y(iZ2);
        int iD2 = oe1Var.d() + iZ2;
        do {
            ig4Var.c(oe1Var.t());
        } while (oe1Var.d() < iD2);
    }

    public void J(wy3 wy3Var) throws zz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                ((zw5) wy3Var).add(Long.valueOf(oe1Var.t()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iZ = oe1Var.z();
        if ((iZ & 7) != 0) {
            throw new zz3("Failed to parse the message.");
        }
        int iD = oe1Var.d() + iZ;
        do {
            ((zw5) wy3Var).add(Long.valueOf(oe1Var.t()));
        } while (oe1Var.d() < iD);
    }

    public void K(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ex3;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Integer.valueOf(oe1Var.u()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Integer.valueOf(oe1Var.u()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ex3 ex3Var = (ex3) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ex3Var.c(oe1Var.u());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ex3Var.c(oe1Var.u());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void L(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Integer.valueOf(oe1Var.u()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Integer.valueOf(oe1Var.u()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void M(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ig4;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Long.valueOf(oe1Var.v()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Long.valueOf(oe1Var.v()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ig4 ig4Var = (ig4) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ig4Var.c(oe1Var.v());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ig4Var.c(oe1Var.v());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void N(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Long.valueOf(oe1Var.v()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Long.valueOf(oe1Var.v()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void O(vy3 vy3Var, boolean z) throws xz3, wz3 {
        String strW;
        int iY;
        oe1 oe1Var = (oe1) this.e;
        if ((this.b & 7) != 2) {
            throw yz3.c();
        }
        do {
            if (z) {
                V(2);
                strW = oe1Var.x();
            } else {
                V(2);
                strW = oe1Var.w();
            }
            vy3Var.add(strW);
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void P(wy3 wy3Var, boolean z) throws xz3, wz3 {
        String strW;
        int iY;
        oe1 oe1Var = (oe1) this.e;
        if ((this.b & 7) != 2) {
            throw zz3.b();
        }
        do {
            if (z) {
                V(2);
                strW = oe1Var.x();
            } else {
                V(2);
                strW = oe1Var.w();
            }
            ((zw5) wy3Var).add(strW);
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void Q(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ex3;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Integer.valueOf(oe1Var.z()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Integer.valueOf(oe1Var.z()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ex3 ex3Var = (ex3) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ex3Var.c(oe1Var.z());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ex3Var.c(oe1Var.z());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void R(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Integer.valueOf(oe1Var.z()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Integer.valueOf(oe1Var.z()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void S(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ig4;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Long.valueOf(oe1Var.A()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Long.valueOf(oe1Var.A()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ig4 ig4Var = (ig4) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ig4Var.c(oe1Var.A());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ig4Var.c(oe1Var.A());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void T(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Long.valueOf(oe1Var.A()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Long.valueOf(oe1Var.A()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void U(int i) throws zz3, yz3 {
        switch (this.a) {
            case 1:
                if (((oe1) this.e).d() != i) {
                    throw yz3.g();
                }
                return;
            default:
                if (((oe1) this.e).d() != i) {
                    throw zz3.e();
                }
                return;
        }
    }

    public void V(int i) throws xz3, wz3 {
        switch (this.a) {
            case 1:
                if ((this.b & 7) != i) {
                    throw yz3.c();
                }
                return;
            default:
                if ((this.b & 7) != i) {
                    throw zz3.b();
                }
                return;
        }
    }

    public boolean W() {
        int i;
        oe1 oe1Var = (oe1) this.e;
        if (oe1Var.e() || (i = this.b) == this.c) {
            return false;
        }
        return oe1Var.B(i);
    }

    public void Z(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                h78Var.add(Long.valueOf(s68Var.l()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iC = s68Var.c() + s68Var.u();
        while (s68Var.c() < iC) {
            h78Var.add(Long.valueOf(s68Var.l()));
        }
        u0(iC);
    }

    public zj6 a(int i) {
        return new zj6(l1a.c((sc7) this.e, i), i, 1L);
    }

    public void a0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                h78Var.add(Long.valueOf(s68Var.m()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iC = s68Var.c() + s68Var.u();
        while (s68Var.c() < iC) {
            h78Var.add(Long.valueOf(s68Var.m()));
        }
        u0(iC);
    }

    public int b() {
        return this.d - this.c;
    }

    public void b0(h78 h78Var) throws l78 {
        int iG;
        int iG2;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof g78;
        int i = this.b;
        if (z) {
            g78 g78Var = (g78) h78Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    b66.n();
                    return;
                }
                int iC = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC) {
                    g78Var.e(s68Var.n());
                }
                u0(iC);
                return;
            }
            do {
                g78Var.e(s68Var.n());
                if (s68Var.b()) {
                    return;
                } else {
                    iG2 = s68Var.g();
                }
            } while (iG2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    b66.n();
                    return;
                }
                int iC2 = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC2) {
                    h78Var.add(Integer.valueOf(s68Var.n()));
                }
                u0(iC2);
                return;
            }
            do {
                h78Var.add(Integer.valueOf(s68Var.n()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            iG2 = iG;
        }
        this.d = iG2;
    }

    public ts8 c() {
        return ((ts8[]) this.e)[this.b];
    }

    public void c0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                h78Var.add(Long.valueOf(s68Var.o()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iU = s68Var.u();
        if ((iU & 7) != 0) {
            b66.p("Failed to parse the message.");
            return;
        }
        int iC = s68Var.c() + iU;
        while (s68Var.c() < iC) {
            h78Var.add(Long.valueOf(s68Var.o()));
        }
        u0(iC);
    }

    public int d() {
        switch (this.a) {
            case 1:
                int i = this.d;
                if (i != 0) {
                    this.b = i;
                    this.d = 0;
                } else {
                    this.b = ((oe1) this.e).y();
                }
                int i2 = this.b;
                if (i2 == 0 || i2 == this.c) {
                    return Integer.MAX_VALUE;
                }
                return i2 >>> 3;
            default:
                int i3 = this.d;
                if (i3 != 0) {
                    this.b = i3;
                    this.d = 0;
                } else {
                    this.b = ((oe1) this.e).y();
                }
                int i4 = this.b;
                if (i4 == 0 || i4 == this.c) {
                    return Integer.MAX_VALUE;
                }
                return i4 >>> 3;
        }
    }

    public void d0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof g78;
        int i = this.b;
        if (z) {
            g78 g78Var = (g78) h78Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iU = s68Var.u();
                v0(iU);
                int iC = s68Var.c() + iU;
                while (s68Var.c() < iC) {
                    g78Var.e(s68Var.p());
                }
                u0(iC);
                return;
            }
            if (i2 != 5) {
                b66.n();
                return;
            }
            do {
                g78Var.e(s68Var.p());
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iU2 = s68Var.u();
                v0(iU2);
                int iC2 = s68Var.c() + iU2;
                while (s68Var.c() < iC2) {
                    h78Var.add(Integer.valueOf(s68Var.p()));
                }
                u0(iC2);
                return;
            }
            if (i3 != 5) {
                b66.n();
                return;
            }
            do {
                h78Var.add(Integer.valueOf(s68Var.p()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
        }
        this.d = iG;
    }

    public int e(int i) {
        return ((nd5) this.e).d[this.c + i];
    }

    public void e0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                h78Var.add(Boolean.valueOf(s68Var.q()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iC = s68Var.c() + s68Var.u();
        while (s68Var.c() < iC) {
            h78Var.add(Boolean.valueOf(s68Var.q()));
        }
        u0(iC);
    }

    public Object f(int i) {
        return ((nd5) this.e).f[this.d + i];
    }

    public void f0(h78 h78Var, boolean z) throws k78 {
        String strR;
        int iG;
        s68 s68Var = (s68) this.e;
        if ((this.b & 7) != 2) {
            b66.n();
            return;
        }
        do {
            if (z) {
                q0(2);
                strR = s68Var.s();
            } else {
                q0(2);
                strR = s68Var.r();
            }
            h78Var.add(strR);
            if (s68Var.b()) {
                return;
            } else {
                iG = s68Var.g();
            }
        } while (iG == this.b);
        this.d = iG;
    }

    public byte[][] g(int i, int i2) {
        int i3 = this.c * i2;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, this.d * i);
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = (i3 - i4) - 1;
            byte[] bArr2 = (byte[]) ((ts8[]) this.e)[i4 / i2].c;
            int length = bArr2.length * i;
            byte[] bArr3 = new byte[length];
            for (int i6 = 0; i6 < length; i6++) {
                bArr3[i6] = bArr2[i6 / i];
            }
            bArr[i5] = bArr3;
        }
        return bArr;
    }

    public void g0(h78 h78Var, z78 z78Var, u68 u68Var) throws l78 {
        int iG;
        int i = this.b;
        if ((i & 7) != 2) {
            b66.n();
            return;
        }
        do {
            Object objZza = z78Var.zza();
            r0(objZza, z78Var, u68Var);
            z78Var.f(objZza);
            h78Var.add(objZza);
            s68 s68Var = (s68) this.e;
            if (s68Var.b() || this.d != 0) {
                return;
            } else {
                iG = s68Var.g();
            }
        } while (iG == i);
        this.d = iG;
    }

    public void h(Object obj, wb6 wb6Var, nx2 nx2Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            wb6Var.i(obj, this, nx2Var);
            if (this.b != this.c) {
                throw yz3.f();
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public void h0(h78 h78Var, z78 z78Var, u68 u68Var) throws l78 {
        int iG;
        int i = this.b;
        if ((i & 7) != 3) {
            b66.n();
            return;
        }
        do {
            Object objZza = z78Var.zza();
            s0(objZza, z78Var, u68Var);
            z78Var.f(objZza);
            h78Var.add(objZza);
            s68 s68Var = (s68) this.e;
            if (s68Var.b() || this.d != 0) {
                return;
            } else {
                iG = s68Var.g();
            }
        } while (iG == i);
        this.d = iG;
    }

    public void i(Object obj, xb6 xb6Var, ox2 ox2Var) {
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        try {
            xb6Var.g(obj, this, ox2Var);
            if (this.b != this.c) {
                throw new zz3("Failed to parse the message.");
            }
            this.c = i;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    public void i0(h78 h78Var) throws k78 {
        int iG;
        if ((this.b & 7) != 2) {
            b66.n();
            return;
        }
        do {
            h78Var.add(y0());
            s68 s68Var = (s68) this.e;
            if (s68Var.b()) {
                return;
            } else {
                iG = s68Var.g();
            }
        } while (iG == this.b);
        this.d = iG;
    }

    public void j(Object obj, wb6 wb6Var, nx2 nx2Var) throws yz3 {
        oe1 oe1Var = (oe1) this.e;
        int iZ = oe1Var.z();
        if (oe1Var.a + 0 >= 100) {
            throw new yz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iH = oe1Var.h(iZ);
        oe1Var.a++;
        wb6Var.i(obj, this, nx2Var);
        oe1Var.a(0);
        oe1Var.a--;
        oe1Var.g(iH);
    }

    public void j0(h78 h78Var) throws l78 {
        int iG;
        int iG2;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof g78;
        int i = this.b;
        if (z) {
            g78 g78Var = (g78) h78Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    b66.n();
                    return;
                }
                int iC = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC) {
                    g78Var.e(s68Var.u());
                }
                u0(iC);
                return;
            }
            do {
                g78Var.e(s68Var.u());
                if (s68Var.b()) {
                    return;
                } else {
                    iG2 = s68Var.g();
                }
            } while (iG2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    b66.n();
                    return;
                }
                int iC2 = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC2) {
                    h78Var.add(Integer.valueOf(s68Var.u()));
                }
                u0(iC2);
                return;
            }
            do {
                h78Var.add(Integer.valueOf(s68Var.u()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            iG2 = iG;
        }
        this.d = iG2;
    }

    public void k(Object obj, xb6 xb6Var, ox2 ox2Var) throws zz3 {
        oe1 oe1Var = (oe1) this.e;
        int iZ = oe1Var.z();
        if (oe1Var.a >= 100) {
            throw new zz3("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iH = oe1Var.h(iZ);
        oe1Var.a++;
        xb6Var.g(obj, this, ox2Var);
        oe1Var.a(0);
        oe1Var.a--;
        oe1Var.g(iH);
    }

    public void k0(h78 h78Var) throws l78 {
        int iG;
        int iG2;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof g78;
        int i = this.b;
        if (z) {
            g78 g78Var = (g78) h78Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    b66.n();
                    return;
                }
                int iC = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC) {
                    g78Var.e(s68Var.v());
                }
                u0(iC);
                return;
            }
            do {
                g78Var.e(s68Var.v());
                if (s68Var.b()) {
                    return;
                } else {
                    iG2 = s68Var.g();
                }
            } while (iG2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    b66.n();
                    return;
                }
                int iC2 = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC2) {
                    h78Var.add(Integer.valueOf(s68Var.v()));
                }
                u0(iC2);
                return;
            }
            do {
                h78Var.add(Integer.valueOf(s68Var.v()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            iG2 = iG;
        }
        this.d = iG2;
    }

    public void l(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof n50;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Boolean.valueOf(oe1Var.i()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Boolean.valueOf(oe1Var.i()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        n50 n50Var = (n50) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                n50Var.c(oe1Var.i());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            n50Var.c(oe1Var.i());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public void l0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof g78;
        int i = this.b;
        if (z) {
            g78 g78Var = (g78) h78Var;
            int i2 = i & 7;
            if (i2 == 2) {
                int iU = s68Var.u();
                v0(iU);
                int iC = s68Var.c() + iU;
                while (s68Var.c() < iC) {
                    g78Var.e(s68Var.w());
                }
                u0(iC);
                return;
            }
            if (i2 != 5) {
                b66.n();
                return;
            }
            do {
                g78Var.e(s68Var.w());
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
        } else {
            int i3 = i & 7;
            if (i3 == 2) {
                int iU2 = s68Var.u();
                v0(iU2);
                int iC2 = s68Var.c() + iU2;
                while (s68Var.c() < iC2) {
                    h78Var.add(Integer.valueOf(s68Var.w()));
                }
                u0(iC2);
                return;
            }
            if (i3 != 5) {
                b66.n();
                return;
            }
            do {
                h78Var.add(Integer.valueOf(s68Var.w()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
        }
        this.d = iG;
    }

    public void m(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Boolean.valueOf(oe1Var.i()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Boolean.valueOf(oe1Var.i()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void m0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                h78Var.add(Long.valueOf(s68Var.x()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iU = s68Var.u();
        if ((iU & 7) != 0) {
            b66.p("Failed to parse the message.");
            return;
        }
        int iC = s68Var.c() + iU;
        while (s68Var.c() < iC) {
            h78Var.add(Long.valueOf(s68Var.x()));
        }
        u0(iC);
    }

    public ec0 n() throws xz3, wz3 {
        V(2);
        return ((oe1) this.e).j();
    }

    public void n0(h78 h78Var) throws l78 {
        int iG;
        int iG2;
        s68 s68Var = (s68) this.e;
        boolean z = h78Var instanceof g78;
        int i = this.b;
        if (z) {
            g78 g78Var = (g78) h78Var;
            int i2 = i & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    b66.n();
                    return;
                }
                int iC = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC) {
                    g78Var.e(s68Var.y());
                }
                u0(iC);
                return;
            }
            do {
                g78Var.e(s68Var.y());
                if (s68Var.b()) {
                    return;
                } else {
                    iG2 = s68Var.g();
                }
            } while (iG2 == this.b);
        } else {
            int i3 = i & 7;
            if (i3 != 0) {
                if (i3 != 2) {
                    b66.n();
                    return;
                }
                int iC2 = s68Var.c() + s68Var.u();
                while (s68Var.c() < iC2) {
                    h78Var.add(Integer.valueOf(s68Var.y()));
                }
                u0(iC2);
                return;
            }
            do {
                h78Var.add(Integer.valueOf(s68Var.y()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            iG2 = iG;
        }
        this.d = iG2;
    }

    public gc0 o() throws xz3, wz3 {
        V(2);
        return ((oe1) this.e).k();
    }

    public void o0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                h78Var.add(Long.valueOf(s68Var.z()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iC = s68Var.c() + s68Var.u();
        while (s68Var.c() < iC) {
            h78Var.add(Long.valueOf(s68Var.z()));
        }
        u0(iC);
    }

    public void p(vy3 vy3Var) throws wz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        if ((this.b & 7) != 2) {
            throw yz3.c();
        }
        do {
            vy3Var.add(n());
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void p0(o78 o78Var, gh5 gh5Var, u68 u68Var) {
        q0(2);
        s68 s68Var = (s68) this.e;
        int iB = s68Var.B(s68Var.u());
        Object objT0 = gh5Var.W;
        Object obj = gh5Var.Y;
        Object objT1 = obj;
        while (true) {
            try {
                int iW0 = w0();
                if (iW0 == Integer.MAX_VALUE || s68Var.b()) {
                    break;
                }
                if (iW0 == 1) {
                    objT0 = t0((s88) gh5Var.V, null, null);
                } else if (iW0 != 2) {
                    try {
                        if (!x0()) {
                            throw new l78("Unable to parse map entry.");
                        }
                    } catch (k78 e) {
                        if (!x0()) {
                            throw new l78("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objT1 = t0((s88) gh5Var.X, obj.getClass(), u68Var);
                }
            } catch (Throwable th) {
                s68Var.C(iB);
                throw th;
            }
        }
        o78Var.put(objT0, objT1);
        if (s68Var.a() != 0) {
            throw new l78("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        s68Var.C(iB);
    }

    public void q(wy3 wy3Var) throws xz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        if ((this.b & 7) != 2) {
            throw zz3.b();
        }
        do {
            ((zw5) wy3Var).add(o());
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public void q0(int i) {
        if ((this.b & 7) == i) {
            return;
        }
        b66.n();
    }

    public void r(vy3 vy3Var) throws yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof lg2;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    vy3Var.add(Double.valueOf(oe1Var.l()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iZ = oe1Var.z();
            Y(iZ);
            int iD = oe1Var.d() + iZ;
            do {
                vy3Var.add(Double.valueOf(oe1Var.l()));
            } while (oe1Var.d() < iD);
            return;
        }
        lg2 lg2Var = (lg2) vy3Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                lg2Var.c(oe1Var.l());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iZ2 = oe1Var.z();
        Y(iZ2);
        int iD2 = oe1Var.d() + iZ2;
        do {
            lg2Var.c(oe1Var.l());
        } while (oe1Var.d() < iD2);
    }

    public void r0(Object obj, z78 z78Var, u68 u68Var) throws l78 {
        s68 s68Var = (s68) this.e;
        int iA = s68Var.A();
        s68Var.e();
        int iB = s68Var.B(iA);
        s68Var.a++;
        z78Var.e(obj, this, u68Var);
        s68Var.h(0);
        s68Var.a--;
        if (s68Var.a() == 0) {
            s68Var.C(iB);
        } else {
            b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    public void s(wy3 wy3Var) throws zz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                ((zw5) wy3Var).add(Double.valueOf(oe1Var.l()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iZ = oe1Var.z();
        if ((iZ & 7) != 0) {
            throw new zz3("Failed to parse the message.");
        }
        int iD = oe1Var.d() + iZ;
        do {
            ((zw5) wy3Var).add(Double.valueOf(oe1Var.l()));
        } while (oe1Var.d() < iD);
    }

    public void s0(Object obj, z78 z78Var, u68 u68Var) throws l78 {
        s68 s68Var = (s68) this.e;
        s68Var.e();
        int i = this.c;
        this.c = ((this.b >>> 3) << 3) | 4;
        s68Var.b++;
        try {
            z78Var.e(obj, this, u68Var);
            if (this.b != this.c) {
                throw new l78("Failed to parse the message.");
            }
            s68Var.b--;
            this.c = i;
        } catch (Throwable th) {
            s68Var.b--;
            this.c = i;
            throw th;
        }
    }

    public void t(vy3 vy3Var) throws zz3, yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ex3;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 0) {
                do {
                    vy3Var.add(Integer.valueOf(oe1Var.m()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iD = oe1Var.d() + oe1Var.z();
            do {
                vy3Var.add(Integer.valueOf(oe1Var.m()));
            } while (oe1Var.d() < iD);
            U(iD);
            return;
        }
        ex3 ex3Var = (ex3) vy3Var;
        int i3 = i & 7;
        if (i3 == 0) {
            do {
                ex3Var.c(oe1Var.m());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iD2 = oe1Var.d() + oe1Var.z();
        do {
            ex3Var.c(oe1Var.m());
        } while (oe1Var.d() < iD2);
        U(iD2);
    }

    public Object t0(s88 s88Var, Class cls, u68 u68Var) throws l78 {
        s68 s68Var = (s68) this.e;
        s88 s88Var2 = s88.W;
        switch (s88Var.ordinal()) {
            case 0:
                q0(1);
                return Double.valueOf(s68Var.j());
            case 1:
                q0(5);
                return Float.valueOf(s68Var.k());
            case 2:
                q0(0);
                return Long.valueOf(s68Var.m());
            case 3:
                q0(0);
                return Long.valueOf(s68Var.l());
            case 4:
                q0(0);
                return Integer.valueOf(s68Var.n());
            case 5:
                q0(1);
                return Long.valueOf(s68Var.o());
            case 6:
                q0(5);
                return Integer.valueOf(s68Var.p());
            case 7:
                q0(0);
                return Boolean.valueOf(s68Var.q());
            case 8:
                q0(2);
                return s68Var.s();
            case 9:
            default:
                ev2.o("unsupported field type.");
                return null;
            case 10:
                q0(2);
                z78 z78VarA = w78.b.a(cls);
                Object objZza = z78VarA.zza();
                r0(objZza, z78VarA, u68Var);
                z78VarA.f(objZza);
                return objZza;
            case 11:
                return y0();
            case 12:
                q0(0);
                return Integer.valueOf(s68Var.u());
            case 13:
                q0(0);
                return Integer.valueOf(s68Var.v());
            case 14:
                q0(5);
                return Integer.valueOf(s68Var.w());
            case 15:
                q0(1);
                return Long.valueOf(s68Var.x());
            case 16:
                q0(0);
                return Integer.valueOf(s68Var.y());
            case 17:
                q0(0);
                return Long.valueOf(s68Var.z());
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                return "";
            case 4:
            default:
                return super.toString();
            case 5:
                int i = this.b;
                sc7 sc7Var = (sc7) this.e;
                k56 k56VarC = l1a.c(sc7Var, i);
                int i2 = this.c;
                k56 k56VarC2 = l1a.c(sc7Var, i2);
                int i3 = this.d;
                StringBuilder sb = new StringBuilder("SelectionInfo(id=1, range=(");
                sb.append(i);
                sb.append("-");
                sb.append(k56VarC);
                sb.append(",");
                sb.append(i2);
                sb.append("-");
                sb.append(k56VarC2);
                sb.append("), prevOffset=");
                return hi0.j(i3, ")", sb);
        }
    }

    public void u(wy3 wy3Var) throws zz3, yz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 0) {
            do {
                ((zw5) wy3Var).add(Integer.valueOf(oe1Var.m()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iD = oe1Var.d() + oe1Var.z();
        do {
            ((zw5) wy3Var).add(Integer.valueOf(oe1Var.m()));
        } while (oe1Var.d() < iD);
        U(iD);
    }

    public void u0(int i) throws l78 {
        if (((s68) this.e).c() == i) {
            return;
        }
        b66.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public Object v(yz7 yz7Var, Class cls, ox2 ox2Var) throws wz3, zz3 {
        oe1 oe1Var = (oe1) this.e;
        switch (yz7Var.ordinal()) {
            case 0:
                V(1);
                return Double.valueOf(oe1Var.l());
            case 1:
                V(5);
                return Float.valueOf(oe1Var.p());
            case 2:
                V(0);
                return Long.valueOf(oe1Var.r());
            case 3:
                V(0);
                return Long.valueOf(oe1Var.A());
            case 4:
                V(0);
                return Integer.valueOf(oe1Var.q());
            case 5:
                V(1);
                return Long.valueOf(oe1Var.o());
            case 6:
                V(5);
                return Integer.valueOf(oe1Var.n());
            case 7:
                V(0);
                return Boolean.valueOf(oe1Var.i());
            case 8:
                V(2);
                return oe1Var.x();
            case 9:
            default:
                ev2.o("unsupported field type.");
                return null;
            case 10:
                V(2);
                xb6 xb6VarA = xw5.c.a(cls);
                ib3 ib3VarD = xb6VarA.d();
                k(ib3VarD, xb6VarA, ox2Var);
                xb6VarA.b(ib3VarD);
                return ib3VarD;
            case 11:
                return o();
            case 12:
                V(0);
                return Integer.valueOf(oe1Var.z());
            case 13:
                V(0);
                return Integer.valueOf(oe1Var.m());
            case 14:
                V(5);
                return Integer.valueOf(oe1Var.s());
            case 15:
                V(1);
                return Long.valueOf(oe1Var.t());
            case 16:
                V(0);
                return Integer.valueOf(oe1Var.u());
            case 17:
                V(0);
                return Long.valueOf(oe1Var.v());
        }
    }

    public void w(vy3 vy3Var) throws yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ex3;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 2) {
                int iZ = oe1Var.z();
                X(iZ);
                int iD = oe1Var.d() + iZ;
                do {
                    vy3Var.add(Integer.valueOf(oe1Var.n()));
                } while (oe1Var.d() < iD);
                return;
            }
            if (i2 != 5) {
                throw yz3.c();
            }
            do {
                vy3Var.add(Integer.valueOf(oe1Var.n()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        ex3 ex3Var = (ex3) vy3Var;
        int i3 = i & 7;
        if (i3 == 2) {
            int iZ2 = oe1Var.z();
            X(iZ2);
            int iD2 = oe1Var.d() + iZ2;
            do {
                ex3Var.c(oe1Var.n());
            } while (oe1Var.d() < iD2);
            return;
        }
        if (i3 != 5) {
            throw yz3.c();
        }
        do {
            ex3Var.c(oe1Var.n());
            if (oe1Var.e()) {
                return;
            } else {
                iY2 = oe1Var.y();
            }
        } while (iY2 == this.b);
        this.d = iY2;
    }

    public int w0() {
        int iG = this.d;
        if (iG != 0) {
            this.b = iG;
            this.d = 0;
        } else {
            iG = ((s68) this.e).g();
            this.b = iG;
        }
        if (iG == 0 || iG == this.c) {
            return Integer.MAX_VALUE;
        }
        return iG >>> 3;
    }

    public void x(wy3 wy3Var) throws zz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 2) {
            int iZ = oe1Var.z();
            if ((iZ & 3) != 0) {
                throw new zz3("Failed to parse the message.");
            }
            int iD = oe1Var.d() + iZ;
            do {
                ((zw5) wy3Var).add(Integer.valueOf(oe1Var.n()));
            } while (oe1Var.d() < iD);
            return;
        }
        if (i != 5) {
            throw zz3.b();
        }
        do {
            ((zw5) wy3Var).add(Integer.valueOf(oe1Var.n()));
            if (oe1Var.e()) {
                return;
            } else {
                iY = oe1Var.y();
            }
        } while (iY == this.b);
        this.d = iY;
    }

    public boolean x0() {
        int i;
        s68 s68Var = (s68) this.e;
        if (s68Var.b() || (i = this.b) == this.c) {
            return false;
        }
        return s68Var.i(i);
    }

    public void y(vy3 vy3Var) throws yz3 {
        int iY;
        int iY2;
        oe1 oe1Var = (oe1) this.e;
        boolean z = vy3Var instanceof ig4;
        int i = this.b;
        if (!z) {
            int i2 = i & 7;
            if (i2 == 1) {
                do {
                    vy3Var.add(Long.valueOf(oe1Var.o()));
                    if (oe1Var.e()) {
                        return;
                    } else {
                        iY = oe1Var.y();
                    }
                } while (iY == this.b);
                this.d = iY;
                return;
            }
            if (i2 != 2) {
                throw yz3.c();
            }
            int iZ = oe1Var.z();
            Y(iZ);
            int iD = oe1Var.d() + iZ;
            do {
                vy3Var.add(Long.valueOf(oe1Var.o()));
            } while (oe1Var.d() < iD);
            return;
        }
        ig4 ig4Var = (ig4) vy3Var;
        int i3 = i & 7;
        if (i3 == 1) {
            do {
                ig4Var.c(oe1Var.o());
                if (oe1Var.e()) {
                    return;
                } else {
                    iY2 = oe1Var.y();
                }
            } while (iY2 == this.b);
            this.d = iY2;
            return;
        }
        if (i3 != 2) {
            throw yz3.c();
        }
        int iZ2 = oe1Var.z();
        Y(iZ2);
        int iD2 = oe1Var.d() + iZ2;
        do {
            ig4Var.c(oe1Var.o());
        } while (oe1Var.d() < iD2);
    }

    public l68 y0() {
        q0(2);
        return ((s68) this.e).t();
    }

    public void z(wy3 wy3Var) throws zz3 {
        int iY;
        oe1 oe1Var = (oe1) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                ((zw5) wy3Var).add(Long.valueOf(oe1Var.o()));
                if (oe1Var.e()) {
                    return;
                } else {
                    iY = oe1Var.y();
                }
            } while (iY == this.b);
            this.d = iY;
            return;
        }
        if (i != 2) {
            throw zz3.b();
        }
        int iZ = oe1Var.z();
        if ((iZ & 7) != 0) {
            throw new zz3("Failed to parse the message.");
        }
        int iD = oe1Var.d() + iZ;
        do {
            ((zw5) wy3Var).add(Long.valueOf(oe1Var.o()));
        } while (oe1Var.d() < iD);
    }

    public void z0(h78 h78Var) throws l78 {
        int iG;
        s68 s68Var = (s68) this.e;
        int i = this.b & 7;
        if (i == 1) {
            do {
                h78Var.add(Double.valueOf(s68Var.j()));
                if (s68Var.b()) {
                    return;
                } else {
                    iG = s68Var.g();
                }
            } while (iG == this.b);
            this.d = iG;
            return;
        }
        if (i != 2) {
            b66.n();
            return;
        }
        int iU = s68Var.u();
        if ((iU & 7) != 0) {
            b66.p("Failed to parse the message.");
            return;
        }
        int iC = s68Var.c() + iU;
        while (s68Var.c() < iC) {
            h78Var.add(Double.valueOf(s68Var.j()));
        }
        u0(iC);
    }

    public vz(s68 s68Var) {
        this.a = 6;
        this.d = 0;
        this.e = s68Var;
        s68Var.c = this;
    }

    public /* synthetic */ vz() {
        this.a = 3;
    }

    public vz(oe1 oe1Var) {
        this.a = 1;
        this.d = 0;
        byte[] bArr = xy3.a;
        if (oe1Var != null) {
            this.e = oe1Var;
            oe1Var.b = this;
        } else {
            b66.d("input");
            throw null;
        }
    }

    public vz(oe1 oe1Var, byte b) {
        this.a = 2;
        this.d = 0;
        Charset charset = yy3.a;
        this.e = oe1Var;
        oe1Var.b = this;
    }

    public vz(nd5 nd5Var) {
        this.a = 4;
        this.e = nd5Var;
    }

    public vz(int i, int i2, int i3, sc7 sc7Var) {
        this.a = 5;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = sc7Var;
    }
}
