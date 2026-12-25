package defpackage;

import android.content.res.Configuration;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ms9 {
    public static final void a(k21 k21Var, pg1 pg1Var, final boolean z, ra3 ra3Var, int i) {
        ra3Var.c0(1310585373);
        int i2 = i | (ra3Var.h(k21Var) ? 4 : 2) | (ra3Var.f(pg1Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            final if1 if1VarB = pg1Var.b(Boolean.valueOf(k21Var.l), Long.valueOf(k21Var.k));
            final long jB = pg1Var.f(Long.valueOf(k21Var.j)).b(z);
            Configuration configuration = (Configuration) ra3Var.j(id.a);
            ch2 ch2Var = new ch2(Math.min(configuration.screenWidthDp, configuration.screenHeightDp) - 96.0f);
            ch2 ch2Var2 = new ch2(wt6.a * 2.0f);
            if (ch2Var.compareTo(ch2Var2) < 0) {
                ch2Var = ch2Var2;
            }
            final float f = ch2Var.U * 0.82f;
            b7a.a(ze9.k(nt6.c, 0.0f, 22.0f, 1), ro3.Z, i29.c(-349768077, new o93() { // from class: yu6
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    u70 u70Var = (u70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                    }
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = u70Var.c();
                        float f2 = f;
                        float f3 = fC / f2;
                        if (f3 > 1.0f) {
                            f3 = 1.0f;
                        }
                        lu4 lu4VarG = nt6.g(iu4.b, wt6.a, f2);
                        boolean zC = ra3Var2.c(f3);
                        Object objO = ra3Var2.O();
                        if (zC || objO == wk1.a) {
                            objO = new r60(11, f3);
                            ra3Var2.k0(objO);
                        }
                        lu4 lu4VarB = j89.b(lu4VarG, (z83) objO);
                        if1 if1Var = if1VarB;
                        boolean z2 = z;
                        u79.b(lu4VarB, 0.65f, if1Var.c(z2), if1Var.b(z2), jB, null, null, null, false, ra3Var2, 100663344, 224);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 3120, 4);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new wz(k21Var, pg1Var, z, i, 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0045 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0047  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void b(k21 k21Var, boolean z, ra3 ra3Var, int i, int i2) {
        boolean z2;
        boolean z3;
        boolean z4;
        m16 m16VarT;
        boolean z5;
        qx0 qx0Var;
        int i3;
        boolean zD;
        float f;
        float f2;
        mw5 mw5Var;
        boolean zH;
        Object objO;
        mw5 mw5Var2;
        boolean zH2;
        Object objO2;
        int i4;
        boolean zH3;
        Object objO3;
        k21Var.getClass();
        ra3Var.c0(-569431857);
        int i5 = i | (ra3Var.h(k21Var) ? 4 : 2);
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i5 |= ra3Var.g(z2) ? 32 : 16;
            }
            if ((i5 & 19) != 18) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i5 & 1, z3)) {
                if (i6 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                qx0Var = (qx0) ra3Var.j(xq7.b);
                ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
                i3 = i5;
                zD = j89.d(ra3Var);
                f = ed0Var.s;
                f2 = ed0Var.r;
                mw5Var = (mw5) a5a.c(qx0Var.D, ra3Var).getValue();
                zH = ra3Var.h(mw5Var) | ((i3 & 112) == 32) | ra3Var.h(qx0Var);
                objO = ra3Var.O();
                Object obj = wk1.a;
                if (zH || objO == obj) {
                    objO = new r10(mw5Var, z5, qx0Var, null);
                    ra3Var.k0(objO);
                }
                f79.c((n93) objO, ra3Var, mw5Var);
                mw5Var2 = (mw5) j(mw5Var, ra3Var);
                if (mw5Var2 == null) {
                    ra3Var.a0(1177219690);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(1177219691);
                    zH2 = ra3Var.h(qx0Var);
                    objO2 = ra3Var.O();
                    i4 = 9;
                    if (zH2 || objO2 == obj) {
                        objO2 = new zq(qx0Var, i4);
                        ra3Var.k0(objO2);
                    }
                    z83 z83Var = (z83) objO2;
                    zH3 = ra3Var.h(qx0Var);
                    objO3 = ra3Var.O();
                    if (zH3 || objO3 == obj) {
                        objO3 = new oz(qx0Var, i4);
                        ra3Var.k0(objO3);
                    }
                    g77 g77Var = k21.h1;
                    qi9.a(zD, k21Var, mw5Var2, f, f2, z83Var, (x83) objO3, ra3Var, ((i3 << 3) & 112) | 576);
                    ra3Var.p(false);
                }
                z4 = z5;
            } else {
                ra3Var.U();
                z4 = z2;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new kd0(k21Var, z4, i, i2, 2);
            }
        }
        i5 |= 48;
        z2 = z;
        if ((i5 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i5 & 1, z3)) {
            if (i6 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            qx0Var = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var2 = (ed0) ra3Var.j(xq7.c);
            i3 = i5;
            zD = j89.d(ra3Var);
            f = ed0Var2.s;
            f2 = ed0Var2.r;
            mw5Var = (mw5) a5a.c(qx0Var.D, ra3Var).getValue();
            zH = ra3Var.h(mw5Var) | ((i3 & 112) == 32) | ra3Var.h(qx0Var);
            objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (zH) {
                objO = new r10(mw5Var, z5, qx0Var, null);
                ra3Var.k0(objO);
            } else {
                objO = new r10(mw5Var, z5, qx0Var, null);
                ra3Var.k0(objO);
            }
            f79.c((n93) objO, ra3Var, mw5Var);
            mw5Var2 = (mw5) j(mw5Var, ra3Var);
            if (mw5Var2 == null) {
                ra3Var.a0(1177219690);
                ra3Var.p(false);
            } else {
                ra3Var.a0(1177219691);
                zH2 = ra3Var.h(qx0Var);
                objO2 = ra3Var.O();
                i4 = 9;
                if (zH2) {
                    objO2 = new zq(qx0Var, i4);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new zq(qx0Var, i4);
                    ra3Var.k0(objO2);
                }
                z83 z83Var2 = (z83) objO2;
                zH3 = ra3Var.h(qx0Var);
                objO3 = ra3Var.O();
                if (zH3) {
                    objO3 = new oz(qx0Var, i4);
                    ra3Var.k0(objO3);
                } else {
                    objO3 = new oz(qx0Var, i4);
                    ra3Var.k0(objO3);
                }
                g77 g77Var2 = k21.h1;
                qi9.a(zD, k21Var, mw5Var2, f, f2, z83Var2, (x83) objO3, ra3Var, ((i3 << 3) & 112) | 576);
                ra3Var.p(false);
            }
            z4 = z5;
        } else {
            ra3Var.U();
            z4 = z2;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new kd0(k21Var, z4, i, i2, 2);
        }
    }

    public static final void c(boolean z, x83 x83Var, k21 k21Var, pg1 pg1Var, ra3 ra3Var, int i) {
        pt5 pt5Var;
        ra3 ra3Var2 = ra3Var;
        x83Var.getClass();
        pg1Var.getClass();
        ra3Var2.c0(-1607758289);
        int i2 = i | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.h(x83Var) ? 32 : 16) | (ra3Var2.h(k21Var) ? 256 : 128) | (ra3Var2.f(pg1Var) ? 2048 : 1024);
        if (ra3Var2.R(i2 & 1, (i2 & 1171) != 1170)) {
            ra3Var2.W();
            if ((i & 1) != 0 && !ra3Var2.A()) {
                ra3Var2.U();
            }
            ra3Var2.q();
            boolean z2 = k21Var.e1 == uu6.V;
            boolean z3 = ((Configuration) ra3Var2.j(id.a)).orientation == 2;
            if (wt6.b(k21Var)) {
                pt5Var = pt5.V;
            } else {
                pt5Var = z2 ? pt5.W : pt5.U;
            }
            qz6 qz6VarA = wj.a(f(pt5Var, z3), u2a.e(0.7f, 400.0f, null, 4), "sliderPreviewHeight", ra3Var, 432, 8);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var, iu4Var);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            float f = ((ch2) qz6VarA.getValue()).U;
            ij1 ij1VarC = i29.c(486788030, new vu6(pt5Var, z3, k21Var, pg1Var, z), ra3Var);
            int i3 = i2 << 9;
            ra3Var2 = ra3Var;
            e49.a(iu4Var, f, z, x83Var, ij1VarC, ra3Var2, (i3 & 57344) | (i3 & 7168) | 196662);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new g71(z, x83Var, k21Var, pg1Var, i);
        }
    }

    public static final void d(final k21 k21Var, final pg1 pg1Var, final boolean z, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ra3Var.c0(-802457515);
        int i2 = (ra3Var.h(k21Var) ? 4 : 2) | i | (ra3Var.f(pg1Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128);
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            Configuration configuration = (Configuration) ra3Var.j(id.a);
            ch2 ch2Var = new ch2(Math.min(configuration.screenWidthDp, configuration.screenHeightDp) - 96.0f);
            ch2 ch2Var2 = new ch2(wt6.a * 2.0f);
            if (ch2Var.compareTo(ch2Var2) < 0) {
                ch2Var = ch2Var2;
            }
            lu4 lu4VarK = ze9.k(nt6.c, 0.0f, 22.0f, 1);
            b30 b30Var = ro3.Z;
            final float f = ch2Var.U;
            ra3Var2 = ra3Var;
            b7a.a(lu4VarK, b30Var, i29.c(227772715, new o93() { // from class: xu6
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    u70 u70Var = (u70) obj;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var3.f(u70Var) ? 4 : 2;
                    }
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float f2 = wt6.a;
                        ch2 ch2Var3 = new ch2((u70Var.c() / f) * f2);
                        ch2 ch2Var4 = new ch2(f2);
                        if (ch2Var3.compareTo(ch2Var4) > 0) {
                            ch2Var3 = ch2Var4;
                        }
                        lu4 lu4VarN = nt6.n(nt6.b(iu4.b, 1.0f), ch2Var3.U);
                        lu4VarN.getClass();
                        lu4 lu4VarD = ia9.d(lu4VarN, new wj1(24));
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL = ra3Var3.l();
                        lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarD);
                        qk1.h.getClass();
                        ra3Var3.e0();
                        if (ra3Var3.S) {
                            ra3Var3.k(u64.M0);
                        } else {
                            ra3Var3.n0();
                        }
                        t58.e(m7a.a0, ra3Var3, sn4VarD);
                        t58.e(m7a.Z, ra3Var3, qk5VarL);
                        t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
                        t58.d(ra3Var3);
                        t58.e(m7a.Y, ra3Var3, lu4VarD2);
                        o4a.a(true, k21.a(k21Var, 0, null, 0L, null, null, null, null, null, null, null, null, null, null, 0.0f, 0.0f, false, false, false, false, null, 0L, false, 0L, false, 0L, false, 0L, false, null, null, null, null, 0L, 0L, null, null, null, null, null, -33, -1, -1, 32767), pg1Var, z, null, 90.0f, nt6.c, ra3Var3, 12607558, 64);
                        ra3Var3.p(true);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var2, 3120, 4);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new wz(k21Var, pg1Var, z, i, 1);
        }
    }

    public static byte[] e(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static final float f(pt5 pt5Var, boolean z) {
        int iOrdinal = pt5Var.ordinal();
        if (iOrdinal == 0) {
            int i = st6.a;
            return 124.0f;
        }
        if (iOrdinal == 1) {
            return 250.0f;
        }
        if (iOrdinal == 2) {
            return z ? 300.0f : 250.0f;
        }
        ev2.m();
        return 0.0f;
    }

    public static byte[] g(InputStream inputStream, int i) throws IOException {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = inputStream.read(bArr, i2, i - i2);
            if (i3 < 0) {
                ev2.r(kq5.n("Not enough bytes to read: ", i));
                return null;
            }
            i2 += i3;
        }
        return bArr;
    }

    public static byte[] h(FileInputStream fileInputStream, int i, int i2) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i2];
            byte[] bArr2 = new byte[2048];
            int i3 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i3 < i) {
                int i4 = fileInputStream.read(bArr2);
                if (i4 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i + " bytes");
                }
                inflater.setInput(bArr2, 0, i4);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i2 - iInflate);
                    i3 += i4;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            if (i3 == i) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i + " actual=" + i3);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long i(InputStream inputStream, int i) throws IOException {
        byte[] bArrG = g(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (bArrG[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static final Object j(Object obj, ra3 ra3Var) {
        Object objO = ra3Var.O();
        if (objO == wk1.a) {
            objO = new u54();
            ra3Var.k0(objO);
        }
        u54 u54Var = (u54) objO;
        if (obj != null) {
            u54Var.a = obj;
        }
        return obj == null ? u54Var.a : obj;
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, long j, int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((j >> (i2 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, int i) throws IOException {
        k(byteArrayOutputStream, i, 2);
    }
}
