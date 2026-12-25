package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class dm3 implements hw2 {
    public static final gj3 f;
    public final z95 a;
    public final gw2 b;
    public final ic1 c;
    public int d;
    public final mj3 e;

    static {
        gj3 gj3Var = gj3.V;
        String[] strArr = (String[]) Arrays.copyOf(new String[]{"OkHttp-Response-Body", "Truncated"}, 2);
        if (strArr.length % 2 != 0) {
            ev2.o("Expected alternating header names and values");
            return;
        }
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        int length = strArr2.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (strArr2[i2] == null) {
                ev2.o("Headers cannot be null");
                return;
            }
            strArr2[i2] = r27.Z(strArr[i2]).toString();
        }
        int iD = ws9.d(0, strArr2.length - 1, 2);
        if (iD >= 0) {
            while (true) {
                String str = strArr2[i];
                String str2 = strArr2[i + 1];
                a69.f(str);
                a69.g(str2, str);
                if (i == iD) {
                    break;
                } else {
                    i += 2;
                }
            }
        }
        f = new gj3(strArr2);
    }

    public dm3(z95 z95Var, gw2 gw2Var, ic1 ic1Var) {
        ic1Var.getClass();
        this.a = z95Var;
        this.b = gw2Var;
        this.c = ic1Var;
        k06 k06Var = (k06) ic1Var.W;
        k06Var.getClass();
        mj3 mj3Var = new mj3();
        mj3Var.V = k06Var;
        mj3Var.U = 262144L;
        this.e = mj3Var;
    }

    @Override // defpackage.hw2
    public final ix6 a(w56 w56Var) {
        l46 l46Var = w56Var.U;
        if (!rn3.a(w56Var)) {
            return k(l46Var.a, 0L);
        }
        String strB = w56Var.Z.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            op3 op3Var = l46Var.a;
            if (this.d == 4) {
                this.d = 5;
                return new am3(this, op3Var);
            }
            b66.f("state: ", this.d);
            return null;
        }
        long jE = n18.e(w56Var);
        if (jE != -1) {
            return k(l46Var.a, jE);
        }
        op3 op3Var2 = l46Var.a;
        if (this.d != 4) {
            b66.f("state: ", this.d);
            return null;
        }
        this.d = 5;
        this.b.h();
        op3Var2.getClass();
        return new cm3(this, op3Var2);
    }

    @Override // defpackage.hw2
    public final void b(l46 l46Var) {
        l46Var.getClass();
        Proxy.Type type = this.b.f().b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(l46Var.b);
        sb.append(' ');
        op3 op3Var = l46Var.a;
        if (oz3.d(op3Var.a, "https") || type != Proxy.Type.HTTP) {
            String strB = op3Var.b();
            String strD = op3Var.d();
            if (strD != null) {
                strB = strB + '?' + strD;
            }
            sb.append(strB);
        } else {
            sb.append(op3Var);
        }
        sb.append(" HTTP/1.1");
        l(l46Var.c, sb.toString());
    }

    @Override // defpackage.hw2
    public final void c() {
        ((i06) this.c.X).flush();
    }

    @Override // defpackage.hw2
    public final void cancel() {
        this.b.cancel();
    }

    @Override // defpackage.hw2
    public final boolean d() {
        return this.d == 6;
    }

    @Override // defpackage.hw2
    public final void e() {
        ((i06) this.c.X).flush();
    }

    @Override // defpackage.hw2
    public final yw6 f() {
        return this.c;
    }

    @Override // defpackage.hw2
    public final gw2 g() {
        return this.b;
    }

    @Override // defpackage.hw2
    public final long h(w56 w56Var) {
        if (!rn3.a(w56Var)) {
            return 0L;
        }
        String strB = w56Var.Z.b("Transfer-Encoding");
        if (strB == null) {
            strB = null;
        }
        if ("chunked".equalsIgnoreCase(strB)) {
            return -1L;
        }
        return n18.e(w56Var);
    }

    @Override // defpackage.hw2
    public final ft6 i(l46 l46Var, long j) throws ProtocolException {
        l46Var.getClass();
        p46 p46Var = l46Var.d;
        if (p46Var != null && p46Var.c()) {
            throw new ProtocolException("Duplex connections are not supported for HTTP/1");
        }
        if ("chunked".equalsIgnoreCase(l46Var.c.b("Transfer-Encoding"))) {
            if (this.d == 1) {
                this.d = 2;
                return new zl3(this);
            }
            b66.f("state: ", this.d);
            return null;
        }
        if (j == -1) {
            ev2.r("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.d == 1) {
            this.d = 2;
            return new jy2(this);
        }
        b66.f("state: ", this.d);
        return null;
    }

    @Override // defpackage.hw2
    public final v56 j(boolean z) {
        mj3 mj3Var = this.e;
        int i = this.d;
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            b66.f("state: ", this.d);
            return null;
        }
        try {
            String strW = ((s90) mj3Var.V).W(mj3Var.U);
            mj3Var.U -= (long) strW.length();
            cf cfVarD = z5a.d(strW);
            int i2 = cfVarD.V;
            v56 v56Var = new v56();
            v56Var.b = (cx5) cfVarD.W;
            v56Var.c = i2;
            v56Var.d = (String) cfVarD.X;
            v56Var.f = mj3Var.c().e();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.d = 3;
                return v56Var;
            }
            if (102 > i2 || i2 >= 200) {
                this.d = 4;
                return v56Var;
            }
            this.d = 3;
            return v56Var;
        } catch (EOFException e) {
            throw new IOException("unexpected end of stream on ".concat(this.b.f().a.h.f()), e);
        }
    }

    public final bm3 k(op3 op3Var, long j) {
        if (this.d == 4) {
            this.d = 5;
            return new bm3(this, op3Var, j);
        }
        b66.f("state: ", this.d);
        return null;
    }

    public final void l(gj3 gj3Var, String str) {
        gj3Var.getClass();
        if (this.d != 0) {
            b66.f("state: ", this.d);
            return;
        }
        ic1 ic1Var = this.c;
        i06 i06Var = (i06) ic1Var.X;
        i06Var.n0(str);
        i06Var.n0("\r\n");
        int size = gj3Var.size();
        int i = 0;
        while (true) {
            i06 i06Var2 = (i06) ic1Var.X;
            if (i >= size) {
                i06Var2.n0("\r\n");
                this.d = 1;
                return;
            } else {
                i06Var2.n0(gj3Var.c(i));
                i06Var2.n0(": ");
                i06Var2.n0(gj3Var.h(i));
                i06Var2.n0("\r\n");
                i++;
            }
        }
    }
}
