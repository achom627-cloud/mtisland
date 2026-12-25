package defpackage;

import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t2a {
    public static kt3 a;

    public static final void a(boolean z, lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        z20 z20Var = ro3.h0;
        ra3Var.c0(1314746454);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(z20Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 2048 : 1024;
        }
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            do4.d(z, lu4Var, ts2.e(null, 3).a(ts2.h(null, 0.8f, 5)).a(ts2.b(null, 9)), ts2.g(null, 3).a(ts2.i(null, 0.8f, 5)).a(ts2.j(null, 9)), null, ij1Var, ra3Var, (i2 & 126) | ((i2 << 6) & 458752), 16);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fl(z, lu4Var, ij1Var, i, 0);
        }
    }

    public static ji3 b(SSLSession sSLSession) throws IOException {
        List listJ;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            ev2.r("cipherSuite == null");
            return null;
        }
        if (cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") || cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
            e83.i("cipherSuite == ".concat(cipherSuite));
            return null;
        }
        gb1 gb1VarV = gb1.b.v(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            ev2.r("tlsVersion == null");
            return null;
        }
        if ("NONE".equals(protocol)) {
            e83.i("tlsVersion == NONE");
            return null;
        }
        xf7.V.getClass();
        xf7 xf7VarQ = m7a.q(protocol);
        try {
            listJ = n18.j(sSLSession.getPeerCertificates());
        } catch (SSLPeerUnverifiedException unused) {
            listJ = kr2.U;
        }
        return new ji3(xf7VarQ, gb1VarV, n18.j(sSLSession.getLocalCertificates()), new pp0(2, listJ));
    }

    public static final kt3 c() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.SettingsSuggest", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarI = j33.i(10.0f, 13.0f);
        bj5VarI.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarI.m(-0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarI.m(-1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarI.l(9.45f, 13.0f, 10.0f, 13.0f);
        bj5VarI.j(10.0f, 11.0f);
        bj5VarI.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        bj5VarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        bj5VarI.m(3.0f, -1.34f, 3.0f, -3.0f);
        bj5VarI.l(11.66f, 11.0f, 10.0f, 11.0f);
        hi0.z(bj5VarI, 10.0f, 11.0f, 18.5f, 9.0f);
        bj5VarI.i(1.09f, -2.41f);
        bj5VarI.h(22.0f, 5.5f);
        bj5VarI.i(-2.41f, -1.09f);
        bj5VarI.h(18.5f, 2.0f);
        bj5VarI.i(-1.09f, 2.41f);
        bj5VarI.h(15.0f, 5.5f);
        j33.x(bj5VarI, 2.41f, 1.09f, 18.5f, 9.0f);
        bj5VarI.j(21.28f, 12.72f);
        bj5VarI.h(20.5f, 11.0f);
        bj5VarI.i(-0.78f, 1.72f);
        bj5VarI.h(18.0f, 13.5f);
        bj5VarI.i(1.72f, 0.78f);
        bj5VarI.h(20.5f, 16.0f);
        bj5VarI.i(0.78f, -1.72f);
        hi0.A(bj5VarI, 23.0f, 13.5f, 21.28f, 12.72f);
        bj5VarI.j(16.25f, 14.0f);
        bj5VarI.e(0.0f, -0.12f, 0.0f, -0.25f, -0.01f, -0.37f);
        bj5VarI.i(1.94f, -1.47f);
        bj5VarI.i(-2.5f, -4.33f);
        bj5VarI.i(-2.24f, 0.94f);
        bj5VarI.e(-0.2f, -0.13f, -0.42f, -0.26f, -0.64f, -0.37f);
        bj5VarI.h(12.5f, 6.0f);
        bj5VarI.g(-5.0f);
        bj5VarI.h(7.2f, 8.41f);
        bj5VarI.d(6.98f, 8.52f, 6.77f, 8.65f, 6.56f, 8.78f);
        bj5VarI.h(4.32f, 7.83f);
        bj5VarI.i(-2.5f, 4.33f);
        bj5VarI.i(1.94f, 1.47f);
        bj5VarI.d(3.75f, 13.75f, 3.75f, 13.88f, 3.75f, 14.0f);
        bj5VarI.m(0.0f, 0.25f, 0.01f, 0.37f);
        bj5VarI.i(-1.94f, 1.47f);
        bj5VarI.i(2.5f, 4.33f);
        bj5VarI.i(2.24f, -0.94f);
        bj5VarI.e(0.2f, 0.13f, 0.42f, 0.26f, 0.64f, 0.37f);
        bj5VarI.h(7.5f, 22.0f);
        bj5VarI.g(5.0f);
        bj5VarI.i(0.3f, -2.41f);
        bj5VarI.e(0.22f, -0.11f, 0.43f, -0.23f, 0.64f, -0.37f);
        bj5VarI.i(2.24f, 0.94f);
        bj5VarI.i(2.5f, -4.33f);
        bj5VarI.i(-1.94f, -1.47f);
        bj5VarI.d(16.25f, 14.25f, 16.25f, 14.12f, 16.25f, 14.0f);
        kq5.C(bj5VarI, 14.83f, 17.64f, -1.73f, -0.73f);
        bj5VarI.e(-0.56f, 0.6f, -1.3f, 1.04f, -2.13f, 1.23f);
        bj5VarI.h(10.73f, 20.0f);
        bj5VarI.f(9.27f);
        bj5VarI.i(-0.23f, -1.86f);
        bj5VarI.e(-0.83f, -0.19f, -1.57f, -0.63f, -2.13f, -1.23f);
        bj5VarI.i(-1.73f, 0.73f);
        bj5VarI.i(-0.73f, -1.27f);
        bj5VarI.i(1.49f, -1.13f);
        bj5VarI.e(-0.12f, -0.39f, -0.18f, -0.8f, -0.18f, -1.23f);
        bj5VarI.e(0.0f, -0.43f, 0.06f, -0.84f, 0.18f, -1.23f);
        bj5VarI.i(-1.49f, -1.13f);
        bj5VarI.i(0.73f, -1.27f);
        bj5VarI.i(1.73f, 0.73f);
        bj5VarI.e(0.56f, -0.6f, 1.3f, -1.04f, 2.13f, -1.23f);
        bj5VarI.h(9.27f, 8.0f);
        bj5VarI.g(1.47f);
        bj5VarI.i(0.23f, 1.86f);
        bj5VarI.e(0.83f, 0.19f, 1.57f, 0.63f, 2.13f, 1.23f);
        bj5VarI.i(1.73f, -0.73f);
        bj5VarI.i(0.73f, 1.27f);
        bj5VarI.i(-1.49f, 1.13f);
        bj5VarI.e(0.12f, 0.39f, 0.18f, 0.8f, 0.18f, 1.23f);
        bj5VarI.e(0.0f, 0.43f, -0.06f, 0.84f, -0.18f, 1.23f);
        j33.x(bj5VarI, 1.49f, 1.13f, 14.83f, 17.64f);
        jt3.a(jt3Var, bj5VarI.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
