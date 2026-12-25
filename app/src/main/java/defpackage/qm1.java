package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class qm1 {
    public static final qm1 e;
    public static final qm1 f;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        gb1 gb1Var = gb1.r;
        gb1 gb1Var2 = gb1.s;
        gb1 gb1Var3 = gb1.t;
        gb1 gb1Var4 = gb1.l;
        gb1 gb1Var5 = gb1.n;
        gb1 gb1Var6 = gb1.m;
        gb1 gb1Var7 = gb1.o;
        gb1 gb1Var8 = gb1.q;
        gb1 gb1Var9 = gb1.p;
        List listL = qz8.l(gb1Var, gb1Var2, gb1Var3, gb1Var4, gb1Var5, gb1Var6, gb1Var7, gb1Var8, gb1Var9);
        List listL2 = qz8.l(gb1Var, gb1Var2, gb1Var3, gb1Var4, gb1Var5, gb1Var6, gb1Var7, gb1Var8, gb1Var9, gb1.j, gb1.k, gb1.h, gb1.i, gb1.f, gb1.g, gb1.e);
        pm1 pm1Var = new pm1();
        gb1[] gb1VarArr = (gb1[]) listL.toArray(new gb1[0]);
        pm1Var.b((gb1[]) Arrays.copyOf(gb1VarArr, gb1VarArr.length));
        xf7 xf7Var = xf7.W;
        xf7 xf7Var2 = xf7.X;
        pm1Var.c(xf7Var, xf7Var2);
        pm1Var.b = true;
        pm1Var.a();
        pm1 pm1Var2 = new pm1();
        gb1[] gb1VarArr2 = (gb1[]) listL2.toArray(new gb1[0]);
        pm1Var2.b((gb1[]) Arrays.copyOf(gb1VarArr2, gb1VarArr2.length));
        pm1Var2.c(xf7Var, xf7Var2);
        pm1Var2.b = true;
        e = pm1Var2.a();
        pm1 pm1Var3 = new pm1();
        gb1[] gb1VarArr3 = (gb1[]) listL2.toArray(new gb1[0]);
        pm1Var3.b((gb1[]) Arrays.copyOf(gb1VarArr3, gb1VarArr3.length));
        pm1Var3.c(xf7Var, xf7Var2, xf7.Y, xf7.Z);
        pm1Var3.b = true;
        pm1Var3.a();
        f = new qm1(false, false, null, null);
    }

    public qm1(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void a(SSLSocket sSLSocket, boolean z) {
        String[] enabledProtocols;
        String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        enabledCipherSuites.getClass();
        String[] strArr = this.c;
        if (strArr != null) {
            enabledCipherSuites = l18.j(strArr, enabledCipherSuites, gb1.c);
        }
        String[] strArr2 = this.d;
        if (strArr2 != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = l18.j(enabledProtocols2, strArr2, rz4.b);
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        e53 e53Var = gb1.c;
        byte[] bArr = l18.a;
        int length = supportedCipherSuites.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i = -1;
                break;
            } else if (e53Var.compare(supportedCipherSuites[i], "TLS_FALLBACK_SCSV") == 0) {
                break;
            } else {
                i++;
            }
        }
        if (z && i != -1) {
            String str = supportedCipherSuites[i];
            str.getClass();
            enabledCipherSuites.getClass();
            enabledCipherSuites = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length + 1);
            enabledCipherSuites[enabledCipherSuites.length - 1] = str;
        }
        String[] strArr3 = (String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length);
        boolean z2 = this.a;
        if (!z2) {
            ev2.o("no cipher suites for cleartext connections");
            return;
        }
        if (strArr3.length == 0) {
            ev2.o("At least one cipher suite is required");
            return;
        }
        String[] strArr4 = (String[]) Arrays.copyOf(strArr3, strArr3.length);
        String[] strArr5 = (String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length);
        if (!z2) {
            ev2.o("no TLS versions for cleartext connections");
            return;
        }
        if (strArr5.length == 0) {
            ev2.o("At least one TLS version is required");
            return;
        }
        qm1 qm1Var = new qm1(z2, this.b, strArr4, (String[]) Arrays.copyOf(strArr5, strArr5.length));
        if (qm1Var.c() != null) {
            sSLSocket.setEnabledProtocols(qm1Var.d);
        }
        if (qm1Var.b() != null) {
            sSLSocket.setEnabledCipherSuites(qm1Var.c);
        }
    }

    public final ArrayList b() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(gb1.b.v(str));
        }
        return arrayList;
    }

    public final ArrayList c() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            xf7.V.getClass();
            arrayList.add(m7a.q(str));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qm1)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        qm1 qm1Var = (qm1) obj;
        boolean z = qm1Var.a;
        boolean z2 = this.a;
        if (z2 != z) {
            return false;
        }
        if (z2) {
            return Arrays.equals(this.c, qm1Var.c) && Arrays.equals(this.d, qm1Var.d) && this.b == qm1Var.b;
        }
        return true;
    }

    public final int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(b(), "[all enabled]") + ", tlsVersions=" + Objects.toString(c(), "[all enabled]") + ", supportsTlsExtensions=" + this.b + ')';
    }
}
