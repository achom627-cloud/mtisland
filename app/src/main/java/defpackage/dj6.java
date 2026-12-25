package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class dj6 {
    public static final ql1 b;
    public static final ql1 i;
    public static final float j;
    public static final float k;
    public static final float l;
    public static final ql1 a = new ql1(new ba5(26));
    public static final float c = 48.0f;
    public static final float d = 8.0f;
    public static final float e = 16.0f;
    public static final float f = 4.0f;
    public static final float g = 16.0f;
    public static final float h = 120.0f;

    static {
        int i2 = 27;
        b = new ql1(new ba5(i2));
        i = new ql1(new ba5(i2));
        int i3 = st6.a;
        j = 112.0f;
        k = 12.0f;
        l = 2.0f;
    }

    public static final void a(lu4 lu4Var, ra3 ra3Var, int i2) {
        ra3Var.c0(-267098013);
        int i3 = 2;
        int i4 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        if (ra3Var.R(i4 & 1, (i4 & 3) != 2)) {
            lu4 lu4VarC = nt6.c(lu4Var, 1.0f);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            int i5 = st6.a;
            o70.a(r48.d(nt6.e(nt6.n(iu4.b, 44.8f), l), g(ra3Var), t86.a), ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new w65(i2, i3, lu4Var);
        }
    }

    public static final void b(int i2, ra3 ra3Var) {
        ra3Var.c0(-1064385824);
        int i3 = (ra3Var.c(56.0f) ? 4 : 2) | i2;
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarE = nt6.e(iu4Var, 56.0f);
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarE);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, sn4VarD);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            o70.a(r48.d(nt6.e(nt6.n(iu4Var, l), 44.8f), g(ra3Var), t86.a), ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new fb6(i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0132  */
    /* JADX WARN: Code duplicated, block: B:109:0x013b  */
    /* JADX WARN: Code duplicated, block: B:111:0x013e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:114:0x0144  */
    /* JADX WARN: Code duplicated, block: B:116:0x0147  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x014d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0151  */
    /* JADX WARN: Code duplicated, block: B:123:0x015c  */
    /* JADX WARN: Code duplicated, block: B:124:0x0163  */
    /* JADX WARN: Code duplicated, block: B:127:0x0168  */
    /* JADX WARN: Code duplicated, block: B:128:0x016f  */
    /* JADX WARN: Code duplicated, block: B:131:0x017c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x019b  */
    /* JADX WARN: Code duplicated, block: B:141:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:145:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:148:0x020a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0217  */
    /* JADX WARN: Code duplicated, block: B:152:0x023f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0243  */
    /* JADX WARN: Code duplicated, block: B:156:0x0290  */
    /* JADX WARN: Code duplicated, block: B:158:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:159:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:161:0x031f  */
    /* JADX WARN: Code duplicated, block: B:164:0x0337  */
    /* JADX WARN: Code duplicated, block: B:166:0x0351  */
    /* JADX WARN: Code duplicated, block: B:169:0x0377  */
    /* JADX WARN: Code duplicated, block: B:171:0x038c  */
    /* JADX WARN: Code duplicated, block: B:173:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:175:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:178:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x006e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0118  */
    /* JADX WARN: Code duplicated, block: B:98:0x011b  */
    public static final void c(final int i2, final boolean z, final float f2, ch2 ch2Var, final Integer num, final boolean z2, final String str, final lu4 lu4Var, final x83 x83Var, final r93 r93Var, ch2 ch2Var2, ch2 ch2Var3, ra3 ra3Var, final int i3, final int i4) {
        int i5;
        char c2;
        int i6;
        ch2 ch2Var4;
        char c3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        final ch2 ch2Var5;
        final ch2 ch2Var6;
        final ch2 ch2Var7;
        m16 m16VarT;
        ch2 ch2Var8;
        ch2 ch2Var9;
        int i12;
        String strC;
        iu4 iu4Var;
        lu4 lu4VarN;
        lu4 lu4VarE;
        Object objO;
        lo8 lo8Var;
        boolean z4;
        boolean zF;
        Object objO2;
        boolean z5;
        e04 e04Var;
        xj1 xj1Var;
        xj1 xj1Var2;
        xj1 xj1Var3;
        xj1 xj1Var4;
        Object objO3;
        b30 b30Var;
        ch2 ch2Var10;
        boolean z6;
        boolean z7;
        Object objO4;
        i07 i07Var;
        long j2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1768575349);
        if ((i3 & 6) == 0) {
            i5 = (ra3Var2.d(i2) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= ra3Var2.c(f2) ? 256 : 128;
        }
        int i19 = i4 & 8;
        if (i19 == 0) {
            if ((i3 & 3072) == 0) {
                i5 |= ra3Var2.f(ch2Var) ? 2048 : 1024;
            }
            if ((i3 & 24576) == 0) {
                if (ra3Var2.f(num)) {
                    i18 = 16384;
                } else {
                    i18 = 8192;
                }
                i5 |= i18;
            }
            if ((196608 & i3) == 0) {
                if (ra3Var2.g(z2)) {
                    i17 = 131072;
                } else {
                    i17 = ShadeBlockUserService.DISABLE_EXPAND;
                }
                i5 |= i17;
            }
            if ((1572864 & i3) == 0) {
                if (ra3Var2.c(24.0f)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i5 |= i16;
            }
            if ((12582912 & i3) == 0) {
                if (ra3Var2.f(str)) {
                    i15 = 8388608;
                } else {
                    i15 = 4194304;
                }
                i5 |= i15;
            }
            if ((100663296 & i3) != 0) {
                if (ra3Var2.f(lu4Var)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i5 |= i14;
            }
            if ((i3 & 805306368) == 0) {
                if (ra3Var2.h(x83Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i5 |= i13;
            }
            if (ra3Var2.h(r93Var)) {
                c2 = 4;
            } else {
                c2 = 2;
            }
            i6 = i4 & 2048;
            if (i6 != 0) {
                i7 = c2 | '0';
                ch2Var4 = ch2Var2;
            } else {
                ch2Var4 = ch2Var2;
                if (ra3Var2.f(ch2Var4)) {
                    c3 = ' ';
                } else {
                    c3 = 16;
                }
                i7 = c2 | c3;
            }
            i8 = i7;
            i9 = i4 & 4096;
            if (i9 != 0) {
                i11 = i8 | 384;
            } else {
                if (ra3Var2.f(ch2Var3)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i11 = i8 | i10;
            }
            if ((i5 & 306783379) == 306783378 || (i11 & 147) != 146) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var2.R(i5 & 1, z3)) {
                if (i19 != 0) {
                    ch2Var8 = null;
                } else {
                    ch2Var8 = ch2Var;
                }
                if (i6 != 0) {
                    ch2Var4 = null;
                }
                if (i9 != 0) {
                    ch2Var9 = null;
                } else {
                    ch2Var9 = ch2Var3;
                }
                if (z) {
                    i12 = R.string.accessibility_selected;
                } else {
                    i12 = R.string.accessibility_not_selected;
                }
                strC = p6a.c(i12, ra3Var2);
                iu4Var = iu4.b;
                if (ch2Var4 != null) {
                    lu4VarN = nt6.n(iu4Var, ch2Var4.U);
                } else {
                    lu4VarN = iu4Var;
                }
                final ch2 ch2Var11 = ch2Var8;
                if (ch2Var9 != null) {
                    lu4VarE = nt6.e(iu4Var, ch2Var9.U);
                } else {
                    lu4VarE = iu4Var;
                }
                lu4 lu4VarC = lu4VarN.c(lu4VarE);
                objO = ra3Var2.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = hi0.e(ra3Var2);
                }
                lu4 lu4VarA = u58.a(lu4VarC, (nx4) objO, null, false, null, x83Var, 28);
                if ((29360128 & i5) == 8388608) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                zF = z4 | ra3Var2.f(strC);
                objO2 = ra3Var2.O();
                if (zF || objO2 == lo8Var) {
                    objO2 = new z55(1, str, strC);
                    ra3Var2.k0(objO2);
                }
                lu4 lu4VarB = pk6.b(lu4VarA, false, (z83) objO2);
                hh1 hh1VarA = gh1.a(i18.d, ro3.i0, ra3Var2, 54);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD = x29.d(ra3Var2, lu4VarB);
                qk1.h.getClass();
                ra3Var2.e0();
                z5 = ra3Var2.S;
                e04Var = u64.M0;
                if (z5) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                xj1Var = m7a.a0;
                t58.e(xj1Var, ra3Var2, hh1VarA);
                xj1Var2 = m7a.Z;
                t58.e(xj1Var2, ra3Var2, qk5VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                xj1Var3 = m7a.b0;
                t58.e(xj1Var3, ra3Var2, numValueOf);
                t58.d(ra3Var2);
                xj1Var4 = m7a.Y;
                t58.e(xj1Var4, ra3Var2, lu4VarD);
                objO3 = ra3Var2.O();
                if (objO3 == lo8Var) {
                    objO3 = new jb6(28);
                    ra3Var2.k0(objO3);
                }
                lu4 lu4VarA2 = pk6.a(iu4Var, (z83) objO3);
                b30Var = ro3.V;
                sn4 sn4VarD = o70.d(b30Var, false);
                int iHashCode2 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL2 = ra3Var2.l();
                lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarA2);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD);
                t58.e(xj1Var2, ra3Var2, qk5VarL2);
                hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD2);
                int i20 = i5;
                int i21 = i20 >> 3;
                e(z, f2, null, ch2Var11, i29.c(763684056, new o93() { // from class: ni6
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        s70 s70Var = (s70) obj;
                        ra3 ra3Var3 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        s70Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ra3Var3.f(s70Var) ? 4 : 2;
                        }
                        if (ra3Var3.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            e39.a(dj6.i.a(Boolean.valueOf(ch2Var11 != null)), i29.c(1100462488, new xz(r93Var, s70Var, i2, z, lu4Var), ra3Var3), ra3Var3, 56);
                        } else {
                            ra3Var3.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var2), ra3Var2, (i21 & 112) | (i21 & 14) | 24576 | (i20 & 7168));
                if (z2) {
                    ra3Var2.a0(1281684786);
                    lu4 lu4VarI = nt6.i(iu4Var, 24.0f);
                    i07 i07Var2 = jn4.a;
                    lu4 lu4VarD3 = r48.d(lu4VarI, ((hn4) ra3Var2.j(i07Var2)).a.c, t86.a);
                    b30 b30Var2 = ro3.d0;
                    t70 t70Var = t70.a;
                    lu4 lu4VarA3 = t70Var.a(lu4VarD3, b30Var2);
                    sn4 sn4VarD2 = o70.d(b30Var, false);
                    ch2 ch2Var12 = ch2Var4;
                    int iHashCode3 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL3 = ra3Var2.l();
                    lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarA3);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var, ra3Var2, sn4VarD2);
                    t58.e(xj1Var2, ra3Var2, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var2, xj1Var3, ra3Var2);
                    t58.e(xj1Var4, ra3Var2, lu4VarD4);
                    zg5 zg5VarB = r89.b(R.drawable.ic_crown_2, ra3Var2, 0);
                    lu4 lu4VarB2 = g0a.b(t70Var.a(iu4Var, ro3.Z), 0.9f, 0.9f);
                    long j3 = ((hn4) ra3Var2.j(i07Var2)).a.d;
                    ch2Var10 = ch2Var12;
                    ra3Var2 = ra3Var2;
                    z7 = false;
                    z6 = true;
                    uq3.b(zg5VarB, null, lu4VarB2, j3, ra3Var2, 56, 0);
                    ra3Var2.p(true);
                    ra3Var2.p(false);
                } else {
                    ch2Var10 = ch2Var4;
                    z6 = true;
                    ra3Var2 = ra3Var2;
                    z7 = false;
                    ra3Var2.a0(1078048371);
                    ra3Var2.p(false);
                }
                ra3Var2.p(z6);
                if (num != null) {
                    ra3Var2.a0(-207931364);
                    lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 10.0f, 0.0f, 0.0f, 13);
                    objO4 = ra3Var2.O();
                    if (objO4 == lo8Var) {
                        objO4 = new jb6(29);
                        ra3Var2.k0(objO4);
                    }
                    lu4 lu4VarA4 = pk6.a(lu4VarM, (z83) objO4);
                    String strC2 = p6a.c(num.intValue(), ra3Var2);
                    i07Var = jn4.a;
                    hd7 hd7Var = ((hn4) ra3Var2.j(i07Var)).b.n;
                    if (z) {
                        ra3Var2.a0(1517323740);
                        j2 = ((hn4) ra3Var2.j(i07Var)).a.a;
                    } else {
                        ra3Var2.a0(1517324990);
                        j2 = ((hn4) ra3Var2.j(i07Var)).a.f;
                    }
                    ra3Var2.p(z7);
                    nc7.b(strC2, lu4VarA4, j2, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, hd7Var, ra3Var, 0, 0, 130040);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(z7);
                } else {
                    ra3Var2.a0(-207546003);
                    ra3Var2.p(z7);
                }
                ra3Var2.p(z6);
                ch2Var6 = ch2Var10;
                ch2Var5 = ch2Var11;
                ch2Var7 = ch2Var9;
            } else {
                ra3Var2.U();
                ch2Var5 = ch2Var;
                ch2Var6 = ch2Var4;
                ch2Var7 = ch2Var3;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: oi6
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(i3 | 1);
                        dj6.c(i2, z, f2, ch2Var5, num, z2, str, lu4Var, x83Var, r93Var, ch2Var6, ch2Var7, (ra3) obj, iJ, i4);
                        return mm7.a;
                    }
                };
            }
        }
        i5 |= 3072;
        if ((i3 & 24576) == 0) {
            if (ra3Var2.f(num)) {
                i18 = 16384;
            } else {
                i18 = 8192;
            }
            i5 |= i18;
        }
        if ((196608 & i3) == 0) {
            if (ra3Var2.g(z2)) {
                i17 = 131072;
            } else {
                i17 = ShadeBlockUserService.DISABLE_EXPAND;
            }
            i5 |= i17;
        }
        if ((1572864 & i3) == 0) {
            if (ra3Var2.c(24.0f)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i5 |= i16;
        }
        if ((12582912 & i3) == 0) {
            if (ra3Var2.f(str)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i5 |= i15;
        }
        if ((100663296 & i3) != 0) {
            if (ra3Var2.f(lu4Var)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i5 |= i14;
        }
        if ((i3 & 805306368) == 0) {
            if (ra3Var2.h(x83Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i5 |= i13;
        }
        if (ra3Var2.h(r93Var)) {
            c2 = 4;
        } else {
            c2 = 2;
        }
        i6 = i4 & 2048;
        if (i6 != 0) {
            i7 = c2 | '0';
            ch2Var4 = ch2Var2;
        } else {
            ch2Var4 = ch2Var2;
            if (ra3Var2.f(ch2Var4)) {
                c3 = ' ';
            } else {
                c3 = 16;
            }
            i7 = c2 | c3;
        }
        i8 = i7;
        i9 = i4 & 4096;
        if (i9 != 0) {
            i11 = i8 | 384;
        } else {
            if (ra3Var2.f(ch2Var3)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i11 = i8 | i10;
        }
        if ((i5 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (ra3Var2.R(i5 & 1, z3)) {
            if (i19 != 0) {
                ch2Var8 = null;
            } else {
                ch2Var8 = ch2Var;
            }
            if (i6 != 0) {
                ch2Var4 = null;
            }
            if (i9 != 0) {
                ch2Var9 = null;
            } else {
                ch2Var9 = ch2Var3;
            }
            if (z) {
                i12 = R.string.accessibility_selected;
            } else {
                i12 = R.string.accessibility_not_selected;
            }
            strC = p6a.c(i12, ra3Var2);
            iu4Var = iu4.b;
            if (ch2Var4 != null) {
                lu4VarN = nt6.n(iu4Var, ch2Var4.U);
            } else {
                lu4VarN = iu4Var;
            }
            final ch2 ch2Var13 = ch2Var8;
            if (ch2Var9 != null) {
                lu4VarE = nt6.e(iu4Var, ch2Var9.U);
            } else {
                lu4VarE = iu4Var;
            }
            lu4 lu4VarC2 = lu4VarN.c(lu4VarE);
            objO = ra3Var2.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = hi0.e(ra3Var2);
            }
            lu4 lu4VarA5 = u58.a(lu4VarC2, (nx4) objO, null, false, null, x83Var, 28);
            if ((29360128 & i5) == 8388608) {
                z4 = true;
            } else {
                z4 = false;
            }
            zF = z4 | ra3Var2.f(strC);
            objO2 = ra3Var2.O();
            if (zF) {
                objO2 = new z55(1, str, strC);
                ra3Var2.k0(objO2);
            } else {
                objO2 = new z55(1, str, strC);
                ra3Var2.k0(objO2);
            }
            lu4 lu4VarB3 = pk6.b(lu4VarA5, false, (z83) objO2);
            hh1 hh1VarA2 = gh1.a(i18.d, ro3.i0, ra3Var2, 54);
            int iHashCode4 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL4 = ra3Var2.l();
            lu4 lu4VarD5 = x29.d(ra3Var2, lu4VarB3);
            qk1.h.getClass();
            ra3Var2.e0();
            z5 = ra3Var2.S;
            e04Var = u64.M0;
            if (z5) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA2);
            xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf2);
            t58.d(ra3Var2);
            xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD5);
            objO3 = ra3Var2.O();
            if (objO3 == lo8Var) {
                objO3 = new jb6(28);
                ra3Var2.k0(objO3);
            }
            lu4 lu4VarA6 = pk6.a(iu4Var, (z83) objO3);
            b30Var = ro3.V;
            sn4 sn4VarD3 = o70.d(b30Var, false);
            int iHashCode5 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL5 = ra3Var2.l();
            lu4 lu4VarD6 = x29.d(ra3Var2, lu4VarA6);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD3);
            t58.e(xj1Var2, ra3Var2, qk5VarL5);
            hi0.r(iHashCode5, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD6);
            int i22 = i5;
            int i23 = i22 >> 3;
            e(z, f2, null, ch2Var13, i29.c(763684056, new o93() { // from class: ni6
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    s70 s70Var = (s70) obj;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    s70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var3.f(s70Var) ? 4 : 2;
                    }
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        e39.a(dj6.i.a(Boolean.valueOf(ch2Var13 != null)), i29.c(1100462488, new xz(r93Var, s70Var, i2, z, lu4Var), ra3Var3), ra3Var3, 56);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var2), ra3Var2, (i23 & 112) | (i23 & 14) | 24576 | (i22 & 7168));
            if (z2) {
                ra3Var2.a0(1281684786);
                lu4 lu4VarI2 = nt6.i(iu4Var, 24.0f);
                i07 i07Var3 = jn4.a;
                lu4 lu4VarD7 = r48.d(lu4VarI2, ((hn4) ra3Var2.j(i07Var3)).a.c, t86.a);
                b30 b30Var3 = ro3.d0;
                t70 t70Var2 = t70.a;
                lu4 lu4VarA7 = t70Var2.a(lu4VarD7, b30Var3);
                sn4 sn4VarD4 = o70.d(b30Var, false);
                ch2 ch2Var14 = ch2Var4;
                int iHashCode6 = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL6 = ra3Var2.l();
                lu4 lu4VarD8 = x29.d(ra3Var2, lu4VarA7);
                ra3Var2.e0();
                if (ra3Var2.S) {
                    ra3Var2.k(e04Var);
                } else {
                    ra3Var2.n0();
                }
                t58.e(xj1Var, ra3Var2, sn4VarD4);
                t58.e(xj1Var2, ra3Var2, qk5VarL6);
                hi0.r(iHashCode6, ra3Var2, xj1Var3, ra3Var2);
                t58.e(xj1Var4, ra3Var2, lu4VarD8);
                zg5 zg5VarB2 = r89.b(R.drawable.ic_crown_2, ra3Var2, 0);
                lu4 lu4VarB4 = g0a.b(t70Var2.a(iu4Var, ro3.Z), 0.9f, 0.9f);
                long j4 = ((hn4) ra3Var2.j(i07Var3)).a.d;
                ch2Var10 = ch2Var14;
                ra3Var2 = ra3Var2;
                z7 = false;
                z6 = true;
                uq3.b(zg5VarB2, null, lu4VarB4, j4, ra3Var2, 56, 0);
                ra3Var2.p(true);
                ra3Var2.p(false);
            } else {
                ch2Var10 = ch2Var4;
                z6 = true;
                ra3Var2 = ra3Var2;
                z7 = false;
                ra3Var2.a0(1078048371);
                ra3Var2.p(false);
            }
            ra3Var2.p(z6);
            if (num != null) {
                ra3Var2.a0(-207931364);
                lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 10.0f, 0.0f, 0.0f, 13);
                objO4 = ra3Var2.O();
                if (objO4 == lo8Var) {
                    objO4 = new jb6(29);
                    ra3Var2.k0(objO4);
                }
                lu4 lu4VarA8 = pk6.a(lu4VarM2, (z83) objO4);
                String strC3 = p6a.c(num.intValue(), ra3Var2);
                i07Var = jn4.a;
                hd7 hd7Var2 = ((hn4) ra3Var2.j(i07Var)).b.n;
                if (z) {
                    ra3Var2.a0(1517323740);
                    j2 = ((hn4) ra3Var2.j(i07Var)).a.a;
                } else {
                    ra3Var2.a0(1517324990);
                    j2 = ((hn4) ra3Var2.j(i07Var)).a.f;
                }
                ra3Var2.p(z7);
                nc7.b(strC3, lu4VarA8, j2, null, 0L, null, null, 0L, new z87(3), 0L, 0, false, 0, 0, hd7Var2, ra3Var, 0, 0, 130040);
                ra3Var2 = ra3Var;
                ra3Var2.p(z7);
            } else {
                ra3Var2.a0(-207546003);
                ra3Var2.p(z7);
            }
            ra3Var2.p(z6);
            ch2Var6 = ch2Var10;
            ch2Var5 = ch2Var13;
            ch2Var7 = ch2Var9;
        } else {
            ra3Var2.U();
            ch2Var5 = ch2Var;
            ch2Var6 = ch2Var4;
            ch2Var7 = ch2Var3;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: oi6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i3 | 1);
                    dj6.c(i2, z, f2, ch2Var5, num, z2, str, lu4Var, x83Var, r93Var, ch2Var6, ch2Var7, (ra3) obj, iJ, i4);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0136  */
    /* JADX WARN: Code duplicated, block: B:104:0x0142  */
    /* JADX WARN: Code duplicated, block: B:105:0x0149  */
    /* JADX WARN: Code duplicated, block: B:107:0x0153  */
    /* JADX WARN: Code duplicated, block: B:121:0x0184  */
    /* JADX WARN: Code duplicated, block: B:124:0x018d  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:145:0x01db  */
    /* JADX WARN: Code duplicated, block: B:147:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:153:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:155:0x0205  */
    /* JADX WARN: Code duplicated, block: B:157:0x020b  */
    /* JADX WARN: Code duplicated, block: B:158:0x0215  */
    /* JADX WARN: Code duplicated, block: B:160:0x0219  */
    /* JADX WARN: Code duplicated, block: B:162:0x021e  */
    /* JADX WARN: Code duplicated, block: B:164:0x0224  */
    /* JADX WARN: Code duplicated, block: B:165:0x0230  */
    /* JADX WARN: Code duplicated, block: B:167:0x0236  */
    /* JADX WARN: Code duplicated, block: B:170:0x023e  */
    /* JADX WARN: Code duplicated, block: B:171:0x024e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0278  */
    /* JADX WARN: Code duplicated, block: B:177:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:187:0x02de  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:196:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:199:0x0314  */
    /* JADX WARN: Code duplicated, block: B:200:0x0317  */
    /* JADX WARN: Code duplicated, block: B:204:0x0321  */
    /* JADX WARN: Code duplicated, block: B:207:0x0338  */
    /* JADX WARN: Code duplicated, block: B:208:0x0343  */
    /* JADX WARN: Code duplicated, block: B:211:0x035d  */
    /* JADX WARN: Code duplicated, block: B:212:0x0360  */
    /* JADX WARN: Code duplicated, block: B:218:0x0391  */
    /* JADX WARN: Code duplicated, block: B:221:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:222:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:225:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:228:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:229:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:232:0x0401  */
    /* JADX WARN: Code duplicated, block: B:233:0x0403  */
    /* JADX WARN: Code duplicated, block: B:237:0x0418  */
    /* JADX WARN: Code duplicated, block: B:242:0x0477  */
    /* JADX WARN: Code duplicated, block: B:243:0x047d  */
    /* JADX WARN: Code duplicated, block: B:247:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:250:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:252:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:254:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:255:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:258:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:259:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:265:0x0535  */
    /* JADX WARN: Code duplicated, block: B:267:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:270:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0129  */
    /* JADX WARN: Code duplicated, block: B:98:0x012c  */
    public static final void d(final int i2, final int i3, final int i4, final int i5, final z83 z83Var, final x83 x83Var, lu4 lu4Var, final boolean z, final z83 z83Var2, z83 z83Var3, z83 z83Var4, o93 o93Var, z83 z83Var5, z83 z83Var6, int i6, final ij1 ij1Var, ra3 ra3Var, final int i7, final int i8) {
        int i9;
        lu4 lu4Var2;
        int i10;
        z83 z83Var7;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z2;
        ra3 ra3Var2;
        final z83 z83Var8;
        final o93 o93Var2;
        final z83 z83Var9;
        final z83 z83Var10;
        final int i22;
        final lu4 lu4Var3;
        final z83 z83Var11;
        m16 m16VarT;
        int i23;
        iu4 iu4Var;
        Object obj;
        z83 z83Var12;
        z83 z83Var13;
        o93 wj1Var;
        z83 z83Var14;
        z83 z83Var15;
        z83 z83Var16;
        z83 z83Var17;
        z83 z83Var18;
        o93 o93Var3;
        int i24;
        z83 z83Var19;
        int i25;
        Object objO;
        Object objO2;
        Object objO3;
        Object objO4;
        Object objO5;
        final gr1 gr1Var;
        int i26;
        z83 z83Var20;
        boolean zBooleanValue;
        boolean z3;
        boolean zG;
        Object objO6;
        Integer numValueOf;
        Integer num;
        Integer numValueOf2;
        int iIntValue;
        int iW;
        v94 v94VarA;
        int i27;
        boolean z4;
        Object objO7;
        v92 v92VarB;
        Object objO8;
        boolean z5;
        Object obj2;
        boolean[] zArr;
        boolean z6;
        boolean z7;
        Object objO9;
        boolean[] zArr2;
        int i28;
        int i29;
        v92 v92Var;
        v94 v94Var;
        Object objO10;
        Object obj3;
        boolean[] zArr3;
        Object objO11;
        long jLongValue;
        boolean z8;
        boolean z9;
        boolean z10;
        Object objO12;
        uj6 uj6Var;
        Object obj4;
        boolean zF;
        Object objO13;
        boolean z11;
        boolean z12;
        boolean z13;
        final boolean[] zArr4;
        final v92 v92Var2;
        boolean zH;
        Object objO14;
        gr1 gr1Var2;
        uj6 uj6Var2;
        boolean[] zArr5;
        v94 v94Var2;
        int i30;
        int i31;
        z83Var.getClass();
        x83Var.getClass();
        ra3Var.c0(1961869533);
        if ((i7 & 6) == 0) {
            i9 = (ra3Var.d(i2) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        if ((i7 & 48) == 0) {
            i9 |= ra3Var.d(i3) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i9 |= ra3Var.d(i4) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i9 |= ra3Var.d(i5) ? 2048 : 1024;
        }
        int i32 = 8192;
        if ((i7 & 24576) == 0) {
            i9 |= ra3Var.h(z83Var) ? 16384 : 8192;
        }
        if ((i7 & 196608) == 0) {
            i9 |= ra3Var.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i33 = i8 & 64;
        if (i33 == 0) {
            if ((i7 & 1572864) == 0) {
                lu4Var2 = lu4Var;
                i9 |= ra3Var.f(lu4Var2) ? 1048576 : 524288;
            }
            if ((i7 & 12582912) == 0) {
                if (ra3Var.g(z)) {
                    i31 = 8388608;
                } else {
                    i31 = 4194304;
                }
                i9 |= i31;
            }
            if ((i7 & 100663296) == 0) {
                if (ra3Var.h(z83Var2)) {
                    i30 = 67108864;
                } else {
                    i30 = 33554432;
                }
                i9 |= i30;
            }
            i10 = i8 & 512;
            if (i10 != 0) {
                i9 |= 805306368;
                z83Var7 = z83Var3;
            } else {
                z83Var7 = z83Var3;
                if ((i7 & 805306368) == 0) {
                    if (ra3Var.h(z83Var7)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i9 |= i11;
                }
            }
            i12 = i8 & 1024;
            if (i12 != 0) {
                i14 = 196614;
            } else {
                if (ra3Var.h(z83Var4)) {
                    i13 = 4;
                } else {
                    i13 = 2;
                }
                i14 = 196608 | i13;
            }
            i15 = i14 | (((i8 & 2048) == 0 || !ra3Var.h(o93Var)) ? 16 : 32);
            i16 = i8 & 4096;
            if (i16 != 0) {
                i17 = i15 | 384;
            } else {
                i17 = i15 | (ra3Var.h(z83Var5) ? 256 : 128);
            }
            i18 = i8 & 8192;
            if (i18 != 0) {
                i19 = i17 | 3072;
            } else {
                i19 = i17 | (ra3Var.h(z83Var6) ? 2048 : 1024);
            }
            if ((i8 & 16384) == 0 && ra3Var.d(i6)) {
                i32 = 16384;
            }
            i20 = i19 | i32;
            i21 = 0;
            if ((i9 & 306783379) == 306783378 || (i20 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i9 & 1, z2)) {
                ra3Var.W();
                i23 = i7 & 1;
                iu4Var = iu4.b;
                obj = wk1.a;
                if (i23 != 0 || ra3Var.A()) {
                    if (i33 != 0) {
                        lu4Var2 = iu4Var;
                    }
                    if (i10 != 0) {
                        objO4 = ra3Var.O();
                        if (objO4 == obj) {
                            objO4 = new ri6(i21);
                            ra3Var.k0(objO4);
                        }
                        z83Var12 = (z83) objO4;
                    } else {
                        z83Var12 = z83Var7;
                    }
                    if (i12 != 0) {
                        objO3 = ra3Var.O();
                        if (objO3 == obj) {
                            objO3 = new ri6(1);
                            ra3Var.k0(objO3);
                        }
                        z83Var13 = (z83) objO3;
                    } else {
                        z83Var13 = z83Var4;
                    }
                    if ((i8 & 2048) != 0) {
                        wj1Var = new wj1(25);
                        i20 &= -113;
                    } else {
                        wj1Var = o93Var;
                    }
                    if (i16 != 0) {
                        objO2 = ra3Var.O();
                        if (objO2 == obj) {
                            objO2 = new ri6(1);
                            ra3Var.k0(objO2);
                        }
                        z83Var14 = (z83) objO2;
                    } else {
                        z83Var14 = z83Var5;
                    }
                    if (i18 != 0) {
                        objO = ra3Var.O();
                        if (objO == obj) {
                            objO = new ri6(1);
                            ra3Var.k0(objO);
                        }
                        z83Var15 = (z83) objO;
                    } else {
                        z83Var12 = z83Var12;
                        z83Var15 = z83Var6;
                    }
                    if ((i8 & 16384) != 0) {
                        z83Var16 = z83Var15;
                        z83Var17 = z83Var14;
                        z83Var18 = z83Var13;
                        o93Var3 = wj1Var;
                        i24 = i20 & (-57345);
                        i25 = i2;
                        z83Var19 = z83Var12;
                    } else {
                        z83Var16 = z83Var15;
                        z83Var17 = z83Var14;
                        z83Var18 = z83Var13;
                        o93Var3 = wj1Var;
                        i24 = i20;
                        z83Var19 = z83Var12;
                        i25 = i6;
                    }
                } else {
                    ra3Var.U();
                    if ((i8 & 2048) != 0) {
                        i20 &= -113;
                    }
                    if ((i8 & 16384) != 0) {
                        i20 &= -57345;
                    }
                    z83Var18 = z83Var4;
                    o93Var3 = o93Var;
                    z83Var17 = z83Var5;
                    z83Var16 = z83Var6;
                    i25 = i6;
                    i24 = i20;
                    z83Var19 = z83Var7;
                }
                ra3Var.q();
                final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
                final Context context = (Context) ra3Var.j(id.b);
                objO5 = ra3Var.O();
                if (objO5 == obj) {
                    objO5 = f79.j(ra3Var);
                    ra3Var.k0(objO5);
                }
                gr1Var = (gr1) objO5;
                i26 = i9;
                ch5 ch5VarH = h(i25, (i24 >> 12) & 14, 2, ra3Var);
                uj6 uj6Var3 = (uj6) ch5VarH.U;
                z83Var20 = (z83) ch5VarH.V;
                int i34 = i25;
                zBooleanValue = ((Boolean) ra3Var.j(b)).booleanValue();
                if ((i24 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zG = z3 | ra3Var.g(zBooleanValue);
                objO6 = ra3Var.O();
                if (zG || objO6 == obj) {
                    objO6 = new dd3(1, z83Var18, zBooleanValue);
                    ra3Var.k0(objO6);
                }
                final oy4 oy4VarN = a5a.n(z83Var, ra3Var);
                final oy4 oy4VarN2 = a5a.n(Integer.valueOf(i4), ra3Var);
                final oy4 oy4VarN3 = a5a.n((z83) objO6, ra3Var);
                numValueOf = Integer.valueOf(i4);
                num = null;
                if (i4 >= 0 || i4 >= i3) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    numValueOf2 = Integer.valueOf(i5);
                    if (i5 >= 0 && i5 < i3) {
                        num = numValueOf2;
                    }
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                }
                iW = ((dc2) ra3Var.j(ol1.h)).W(-16.0f);
                final z83 z83Var21 = z83Var18;
                v94VarA = y94.a(iIntValue, iW, 0, ra3Var);
                i27 = i26 & 112;
                lu4 lu4Var4 = lu4Var2;
                if (i27 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO7 = ra3Var.O();
                if (z4 || objO7 == obj) {
                    objO7 = new x83() { // from class: si6
                        @Override // defpackage.x83
                        public final Object c() {
                            return Integer.valueOf(i3);
                        }
                    };
                    ra3Var.k0(objO7);
                }
                v92VarB = wg5.b(iIntValue, (x83) objO7, ra3Var, 2);
                objO8 = ra3Var.O();
                if (objO8 == obj) {
                    z5 = false;
                    boolean[] zArr6 = {false};
                    ra3Var.k0(zArr6);
                    obj2 = zArr6;
                } else {
                    z5 = false;
                    obj2 = objO8;
                }
                zArr = (boolean[]) obj2;
                boolean z14 = (ra3Var.f(v94VarA) ? 1 : 0) | (ra3Var.d(iIntValue) ? 1 : 0) | (ra3Var.d(iW) ? 1 : 0);
                if (i27 == 32) {
                    z6 = true;
                } else {
                    z6 = z5 ? 1 : 0;
                }
                z7 = (((z14 ? 1 : 0) | z6) | (ra3Var.h(zArr) ? 1 : 0) ? 1 : 0) | (ra3Var.f(v92VarB) ? 1 : 0);
                objO9 = ra3Var.O();
                if (z7 == 0 || objO9 == obj) {
                    zArr2 = zArr;
                    i28 = i27;
                    i29 = 32;
                    int i35 = iIntValue;
                    v92Var = v92VarB;
                    v94Var = v94VarA;
                    objO9 = new ti6(v94Var, i35, iW, i3, zArr2, v92Var, null);
                    ra3Var.k0(objO9);
                } else {
                    v94Var = v94VarA;
                    i28 = i27;
                    zArr2 = zArr;
                    i29 = 32;
                    v92Var = v92VarB;
                }
                f79.c((n93) objO9, ra3Var, r49);
                objO10 = ra3Var.O();
                if (objO10 == obj) {
                    boolean[] zArr7 = new boolean[1];
                    zArr7[z5 ? 1 : 0] = z5;
                    ra3Var.k0(zArr7);
                    obj3 = zArr7;
                } else {
                    obj3 = objO10;
                }
                zArr3 = (boolean[]) obj3;
                objO11 = ra3Var.O();
                if (objO11 == obj) {
                    objO11 = Long.valueOf(SystemClock.uptimeMillis());
                    ra3Var.k0(objO11);
                }
                jLongValue = ((Number) objO11).longValue();
                Integer numValueOf3 = Integer.valueOf(i4);
                boolean z15 = (ra3Var.d(r49.ordinal()) ? 1 : 0) | (ra3Var.h(zArr3) ? 1 : 0);
                if (i28 == i29) {
                    z8 = true;
                } else {
                    z8 = z5 ? 1 : 0;
                }
                boolean z16 = z15 | z8;
                if ((i26 & 896) == 256) {
                    z9 = true;
                } else {
                    z9 = z5 ? 1 : 0;
                }
                z10 = (((z16 ? 1 : 0) | z9) | (ra3Var.f(v94Var) ? 1 : 0) ? 1 : 0) | (ra3Var.d(iW) ? 1 : 0);
                objO12 = ra3Var.O();
                if (z10 == 0 || objO12 == obj) {
                    uj6Var = r49;
                    obj4 = obj;
                    v94 v94Var3 = v94Var;
                    ui6 ui6Var = new ui6(jLongValue, zArr3, uj6Var, i4, i3, v94Var3, iW, null);
                    v94Var = v94Var3;
                    iW = iW;
                    ra3Var.k0(ui6Var);
                    objO12 = ui6Var;
                } else {
                    uj6Var = uj6Var3;
                    obj4 = obj;
                }
                f79.d(numValueOf3, uj6Var, (n93) objO12, ra3Var);
                lu4 lu4VarP = nt6.p(nt6.c(lu4Var4, 1.0f), 3);
                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, z5 ? 1 : 0 ? 1 : 0);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                lu4 lu4VarD = x29.d(ra3Var, lu4VarP);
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
                lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
                int i36 = uj6Var.U;
                zF = ra3Var.f(r52) | ra3Var.d(uj6Var.ordinal());
                objO13 = ra3Var.O();
                if (zF || objO13 == obj4) {
                    objO13 = new fh6(z83Var20, uj6Var, 2);
                    ra3Var.k0(objO13);
                }
                vf7 vf7Var = new vf7(true, i36, (x83) objO13, true);
                if ((i26 & 458752) == 131072) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (i28 == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                boolean z17 = z12 | z11;
                if ((i26 & 7168) == 2048) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean zH2 = z17 | z13 | ra3Var.h(gr1Var) | ra3Var.d(uj6Var.ordinal()) | ra3Var.f(v94Var) | ra3Var.d(iW);
                zArr4 = zArr2;
                v92Var2 = v92Var;
                zH = zH2 | ra3Var.h(zArr4) | ra3Var.f(v92Var2);
                objO14 = ra3Var.O();
                if (!zH || objO14 == obj4) {
                    final int i37 = iW;
                    final uj6 uj6Var4 = uj6Var;
                    final v94 v94Var4 = v94Var;
                    x83 x83Var2 = new x83() { // from class: gi6
                        @Override // defpackage.x83
                        public final Object c() {
                            int i38;
                            x83Var.c();
                            int i39 = i5;
                            if (i39 >= 0 && i39 < (i38 = i3)) {
                                t7a.e(gr1Var, null, null, new zi6(uj6Var4, v94Var4, i39, i37, i38, zArr4, v92Var2, null), 3);
                            }
                            return mm7.a;
                        }
                    };
                    gr1Var2 = gr1Var;
                    uj6Var2 = uj6Var4;
                    zArr5 = zArr4;
                    v94Var2 = v94Var4;
                    ra3Var.k0(x83Var2);
                    objO14 = x83Var2;
                } else {
                    v94Var2 = v94Var;
                    uj6Var2 = uj6Var;
                    zArr5 = zArr4;
                    gr1Var2 = gr1Var;
                }
                wf7.a(lu4VarM, i2, qz8.l(vf7Var, new vf7(z, R.string.edit_screen_btn_reset, (x83) objO14, false)), null, null, ra3Var, (i26 << 3) & 112, 24);
                final v94 v94Var5 = v94Var2;
                final z83 z83Var22 = z83Var19;
                final o93 o93Var4 = o93Var3;
                final gr1 gr1Var3 = gr1Var2;
                final z83 z83Var23 = z83Var17;
                final z83 z83Var24 = z83Var16;
                final boolean[] zArr8 = zArr5;
                z83Var11 = z83Var22;
                ln4.b(uj6Var2, null, null, null, "selectViewMode", null, i29.c(-1463986192, new p93() { // from class: pi6
                    @Override // defpackage.p93
                    public final Object s(Object obj5, Object obj6, Object obj7, Object obj8) {
                        v94 v94Var6;
                        ug5 ug5Var;
                        boolean[] zArr9;
                        oy4 oy4Var;
                        int i38;
                        int i39;
                        ug5 ug5Var2;
                        Integer numValueOf4;
                        uj6 uj6Var5 = (uj6) obj6;
                        ra3 ra3Var3 = (ra3) obj7;
                        int iIntValue2 = ((Integer) obj8).intValue();
                        float f2 = dj6.f;
                        ((lk) obj5).getClass();
                        uj6Var5.getClass();
                        if ((iIntValue2 & 48) == 0) {
                            iIntValue2 |= ra3Var3.d(uj6Var5.ordinal()) ? 32 : 16;
                        }
                        if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                            int iOrdinal = uj6Var5.ordinal();
                            iu4 iu4Var2 = iu4.b;
                            final int i40 = i3;
                            final z83 z83Var25 = z83Var2;
                            final z83 z83Var26 = z83Var23;
                            final int i41 = i4;
                            final z83 z83Var27 = z83Var24;
                            final z83 z83Var28 = z83Var22;
                            final z83 z83Var29 = z83Var21;
                            final o93 o93Var5 = o93Var4;
                            final dt7 dt7Var2 = dt7Var;
                            final z83 z83Var30 = z83Var;
                            final ij1 ij1Var2 = ij1Var;
                            lo8 lo8Var = wk1.a;
                            if (iOrdinal == 0) {
                                ra3Var3.a0(1780408256);
                                Object objO15 = ra3Var3.O();
                                if (objO15 == lo8Var) {
                                    objO15 = a5a.k(Boolean.FALSE);
                                    ra3Var3.k0(objO15);
                                }
                                oy4 oy4Var2 = (oy4) objO15;
                                Object objO16 = ra3Var3.O();
                                if (objO16 == lo8Var) {
                                    objO16 = j33.h(1, ra3Var3);
                                }
                                gi5 gi5Var = (gi5) objO16;
                                Object objO17 = ra3Var3.O();
                                if (objO17 == lo8Var) {
                                    objO17 = j33.g(0.0f, ra3Var3);
                                }
                                fi5 fi5Var = (fi5) objO17;
                                Object objO18 = ra3Var3.O();
                                if (objO18 == lo8Var) {
                                    objO18 = j33.g(0.0f, ra3Var3);
                                }
                                fi5 fi5Var2 = (fi5) objO18;
                                qz6 qz6VarB = wj.b(fi5Var.i(), u2a.e(0.88f, 380.0f, null, 4), "scrollRotation", ra3Var3, 3120, 20);
                                v94 v94Var7 = v94Var5;
                                boolean zF2 = ra3Var3.f(v94Var7);
                                Object objO19 = ra3Var3.O();
                                if (zF2 || objO19 == lo8Var) {
                                    objO19 = new gf(v94Var7, oy4Var2, gi5Var, fi5Var, fi5Var2, null, 17);
                                    v94Var6 = v94Var7;
                                    ra3Var3.k0(objO19);
                                } else {
                                    v94Var6 = v94Var7;
                                }
                                f79.c((n93) objO19, ra3Var3, v94Var6);
                                Object objO20 = ra3Var3.O();
                                if (objO20 == lo8Var) {
                                    objO20 = new af6(qz6VarB, gi5Var, fi5Var2, oy4Var2);
                                    ra3Var3.k0(objO20);
                                }
                                final af6 af6Var = (af6) objO20;
                                lu4 lu4VarM2 = ze9.m(iu4Var2, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                                float f3 = 16.0f;
                                if (!ie6.e(ra3Var3)) {
                                    f3 = 0.0f;
                                }
                                v94 v94Var8 = v94Var6;
                                lu4 lu4VarP2 = nt6.p(x79.e(lu4VarM2, 0.0f, f3, ie6.e(ra3Var3) ? 16.0f : 0.0f, ra3Var3, 0), 3);
                                ls lsVar = new ls(16.0f, true, new ev2(2));
                                wf5 wf5VarB = ze9.b(2, 16.0f);
                                boolean zD = ra3Var3.d(i40) | ra3Var3.f(z83Var25) | ra3Var3.f(af6Var) | ra3Var3.f(z83Var26) | ra3Var3.d(i41) | ra3Var3.f(z83Var27) | ra3Var3.f(z83Var28) | ra3Var3.f(z83Var29) | ra3Var3.f(o93Var5) | ra3Var3.h(dt7Var2) | ra3Var3.f(z83Var30) | ra3Var3.f(ij1Var2);
                                Object objO21 = ra3Var3.O();
                                if (zD || objO21 == lo8Var) {
                                    objO21 = new z83() { // from class: hi6
                                        @Override // defpackage.z83
                                        public final Object n(Object obj9) {
                                            j94 j94Var = (j94) obj9;
                                            j94Var.getClass();
                                            xd4 xd4Var = new xd4(11, z83Var25);
                                            final af6 af6Var2 = af6Var;
                                            final z83 z83Var31 = z83Var26;
                                            final int i42 = i41;
                                            final z83 z83Var32 = z83Var27;
                                            final z83 z83Var33 = z83Var28;
                                            final z83 z83Var34 = z83Var29;
                                            final o93 o93Var6 = o93Var5;
                                            final dt7 dt7Var3 = dt7Var2;
                                            final z83 z83Var35 = z83Var30;
                                            final ij1 ij1Var3 = ij1Var2;
                                            ij1 ij1Var4 = new ij1(1015401788, true, new p93() { // from class: ki6
                                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                                 */
                                                @Override // defpackage.p93
                                                public final Object s(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                    boolean z18;
                                                    Integer num2 = (Integer) obj11;
                                                    int iIntValue3 = num2.intValue();
                                                    ra3 ra3Var4 = (ra3) obj12;
                                                    int iIntValue4 = ((Integer) obj13).intValue();
                                                    ((q74) obj10).getClass();
                                                    if ((iIntValue4 & 48) == 0) {
                                                        iIntValue4 |= ra3Var4.d(iIntValue3) ? 32 : 16;
                                                    }
                                                    boolean zR = ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 145) != 144);
                                                    mm7 mm7Var = mm7.a;
                                                    if (!zR) {
                                                        ra3Var4.U();
                                                        return mm7Var;
                                                    }
                                                    Object objO22 = ra3Var4.O();
                                                    af6 af6Var3 = af6Var2;
                                                    lo8 lo8Var2 = wk1.a;
                                                    if (objO22 == lo8Var2) {
                                                        objO22 = Integer.valueOf(af6Var3.b.a());
                                                        ra3Var4.k0(objO22);
                                                    }
                                                    int iIntValue5 = ((Number) objO22).intValue();
                                                    Object objO23 = ra3Var4.O();
                                                    if (objO23 == lo8Var2) {
                                                        objO23 = Float.valueOf(((Number) af6Var3.c.getValue()).floatValue());
                                                        ra3Var4.k0(objO23);
                                                    }
                                                    float fFloatValue = ((Number) objO23).floatValue();
                                                    Object objO24 = ra3Var4.O();
                                                    if (objO24 == lo8Var2) {
                                                        objO24 = Boolean.valueOf(((Boolean) af6Var3.d.getValue()).booleanValue() && fFloatValue > 0.15f);
                                                        ra3Var4.k0(objO24);
                                                    }
                                                    boolean zBooleanValue2 = ((Boolean) objO24).booleanValue();
                                                    Object objO25 = ra3Var4.O();
                                                    if (objO25 == lo8Var2) {
                                                        objO25 = pk4.a(zBooleanValue2 ? 24.0f * fFloatValue * iIntValue5 : 0.0f);
                                                        ra3Var4.k0(objO25);
                                                    }
                                                    lj ljVar = (lj) objO25;
                                                    boolean zH3 = ra3Var4.h(ljVar);
                                                    Object objO26 = ra3Var4.O();
                                                    if (zH3 || objO26 == lo8Var2) {
                                                        objO26 = new cj6(zBooleanValue2, iIntValue5, fFloatValue, ljVar, null);
                                                        ra3Var4.k0(objO26);
                                                    }
                                                    f79.c((n93) objO26, ra3Var4, mm7Var);
                                                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var4, 0);
                                                    int iHashCode2 = Long.hashCode(ra3Var4.T);
                                                    qk5 qk5VarL2 = ra3Var4.l();
                                                    iu4 iu4Var3 = iu4.b;
                                                    lu4 lu4VarD2 = x29.d(ra3Var4, iu4Var3);
                                                    qk1.h.getClass();
                                                    ra3Var4.e0();
                                                    if (ra3Var4.S) {
                                                        ra3Var4.k(u64.M0);
                                                    } else {
                                                        ra3Var4.n0();
                                                    }
                                                    t58.e(m7a.a0, ra3Var4, f96VarA);
                                                    t58.e(m7a.Z, ra3Var4, qk5VarL2);
                                                    t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode2));
                                                    t58.d(ra3Var4);
                                                    t58.e(m7a.Y, ra3Var4, lu4VarD2);
                                                    if (((Boolean) z83Var31.n(num2)).booleanValue()) {
                                                        ra3Var4.a0(-778302774);
                                                        float f4 = dj6.k / 2.0f;
                                                        h5a.b(ra3Var4, nt6.n(iu4Var3, f4));
                                                        int i43 = st6.a;
                                                        dj6.b(0, ra3Var4);
                                                        h5a.b(ra3Var4, nt6.n(iu4Var3, f4 + 16.0f));
                                                        ra3Var4.p(false);
                                                    } else {
                                                        ra3Var4.a0(-777902998);
                                                        ra3Var4.p(false);
                                                    }
                                                    boolean z19 = iIntValue3 == i42;
                                                    int i44 = st6.a;
                                                    ch2 ch2Var = ((Boolean) z83Var32.n(num2)).booleanValue() ? new ch2(dj6.j) : null;
                                                    Integer num3 = (Integer) z83Var33.n(num2);
                                                    boolean zBooleanValue3 = ((Boolean) z83Var34.n(num2)).booleanValue();
                                                    int i45 = (iIntValue4 >> 3) & 14;
                                                    String str = (String) o93Var6.h(num2, ra3Var4, Integer.valueOf(i45));
                                                    boolean zH4 = ra3Var4.h(ljVar) | ra3Var4.f(af6Var3);
                                                    Object objO27 = ra3Var4.O();
                                                    if (zH4 || objO27 == lo8Var2) {
                                                        objO27 = new qp5(10, ljVar, af6Var3);
                                                        ra3Var4.k0(objO27);
                                                    }
                                                    lu4 lu4VarB = j89.b(iu4Var3, (z83) objO27);
                                                    dt7 dt7Var4 = dt7Var3;
                                                    boolean zH5 = ra3Var4.h(dt7Var4);
                                                    z83 z83Var36 = z83Var35;
                                                    boolean zF3 = ((iIntValue4 & 112) == 32) | zH5 | ra3Var4.f(z83Var36);
                                                    Object objO28 = ra3Var4.O();
                                                    if (zF3 || objO28 == lo8Var2) {
                                                        z18 = true;
                                                        objO28 = new mi6(dt7Var4, z83Var36, iIntValue3, 1);
                                                        ra3Var4.k0(objO28);
                                                    } else {
                                                        z18 = true;
                                                    }
                                                    dj6.c(iIntValue3, z19, 56.0f, ch2Var, num3, zBooleanValue3, str, lu4VarB, (x83) objO28, ij1Var3, null, null, ra3Var4, i45, 6144);
                                                    ra3Var4.p(z18);
                                                    return mm7Var;
                                                }
                                            });
                                            j94Var.h(i40, xd4Var, mg.f0, ij1Var4);
                                            return mm7.a;
                                        }
                                    };
                                    ra3Var3.k0(objO21);
                                }
                                s8a.b(lu4VarP2, v94Var8, wf5VarB, lsVar, null, null, false, null, (z83) objO21, ra3Var3, 0, 488);
                                ra3Var3.p(false);
                            } else if (iOrdinal == 1) {
                                ra3Var3.a0(1783084641);
                                Object objO22 = ra3Var3.O();
                                if (objO22 == lo8Var) {
                                    objO22 = a5a.k(Boolean.FALSE);
                                    ra3Var3.k0(objO22);
                                }
                                final oy4 oy4Var3 = (oy4) objO22;
                                ug5 ug5Var3 = v92Var2;
                                boolean zF3 = ra3Var3.f(ug5Var3);
                                boolean[] zArr10 = zArr8;
                                boolean zH3 = zF3 | ra3Var3.h(zArr10) | ra3Var3.h(dt7Var2);
                                oy4 oy4Var4 = oy4VarN3;
                                boolean zF4 = zH3 | ra3Var3.f(oy4Var4);
                                oy4 oy4Var5 = oy4VarN;
                                boolean zF5 = zF4 | ra3Var3.f(oy4Var5);
                                Object objO23 = ra3Var3.O();
                                if (zF5 || objO23 == lo8Var) {
                                    objO23 = new vj(ug5Var3, oy4Var3, zArr10, dt7Var2, oy4Var4, oy4Var5, (rp1) null);
                                    ug5Var = ug5Var3;
                                    zArr9 = zArr10;
                                    oy4Var = oy4Var4;
                                    ra3Var3.k0(objO23);
                                } else {
                                    oy4Var = oy4Var4;
                                    ug5Var = ug5Var3;
                                    zArr9 = zArr10;
                                }
                                f79.c((n93) objO23, ra3Var3, ug5Var);
                                boolean zF6 = ra3Var3.f(ug5Var) | ra3Var3.h(zArr9) | ra3Var3.f(oy4Var) | ra3Var3.d(i40);
                                Context context2 = context;
                                boolean zH4 = zF6 | ra3Var3.h(context2);
                                oy4 oy4Var6 = oy4VarN2;
                                boolean zF7 = zH4 | ra3Var3.f(oy4Var6) | ra3Var3.f(r22);
                                Object objO24 = ra3Var3.O();
                                if (zF7 || objO24 == lo8Var) {
                                    objO24 = new fo0(ug5Var, zArr9, i40, context2, oy4Var, oy4Var6, oy4Var5, null);
                                    i38 = i40;
                                    ra3Var3.k0(objO24);
                                } else {
                                    i38 = i40;
                                }
                                f79.c((n93) objO24, ra3Var3, ug5Var);
                                Integer numValueOf5 = Integer.valueOf(i41);
                                boolean zD2 = ra3Var3.d(i38) | ra3Var3.d(i41) | ra3Var3.f(ug5Var) | ra3Var3.h(zArr9);
                                Object objO25 = ra3Var3.O();
                                if (zD2 || objO25 == lo8Var) {
                                    ug5 ug5Var4 = ug5Var;
                                    objO25 = new go0(i41, i38, ug5Var4, zArr9, (rp1) null);
                                    i39 = i41;
                                    ug5Var2 = ug5Var4;
                                    ra3Var3.k0(objO25);
                                } else {
                                    i39 = i41;
                                    ug5Var2 = ug5Var;
                                }
                                f79.c((n93) objO25, ra3Var3, numValueOf5);
                                ra3Var3.a0(-1616427236);
                                ox3 ox3VarI = xu9.i(0, i38);
                                ArrayList arrayList = new ArrayList();
                                Iterator it = ox3VarI.iterator();
                                while (((nx3) it).X) {
                                    Integer num2 = (Integer) z83Var28.n(Integer.valueOf(((m91) it).nextInt()));
                                    if (num2 != null) {
                                        arrayList.add(num2);
                                    }
                                }
                                ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                                int size = arrayList.size();
                                int i42 = 0;
                                while (i42 < size) {
                                    Object obj9 = arrayList.get(i42);
                                    i42++;
                                    arrayList2.add(p6a.c(((Number) obj9).intValue(), ra3Var3));
                                }
                                ra3Var3.p(false);
                                hd7 hd7Var = ((hn4) ra3Var3.j(jn4.a)).b.n;
                                wc7 wc7VarC = caa.c(ra3Var3);
                                dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
                                boolean zF8 = ra3Var3.f(arrayList2) | ra3Var3.f(hd7Var) | ra3Var3.f(dc2Var);
                                Object objO26 = ra3Var3.O();
                                if (zF8 || objO26 == lo8Var) {
                                    Iterator it2 = arrayList2.iterator();
                                    if (it2.hasNext()) {
                                        numValueOf4 = Integer.valueOf((int) (wc7.a(wc7VarC, (String) it2.next(), hd7Var, 0, 0L, 1020).c >> 32));
                                        while (it2.hasNext()) {
                                            Integer numValueOf6 = Integer.valueOf((int) (wc7.a(wc7VarC, (String) it2.next(), hd7Var, 0, 0L, 1020).c >> 32));
                                            if (numValueOf4.compareTo(numValueOf6) < 0) {
                                                numValueOf4 = numValueOf6;
                                            }
                                        }
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    ch2 ch2Var = new ch2(dc2Var.A0(numValueOf4 != null ? numValueOf4.intValue() : 0));
                                    ch2 ch2Var2 = new ch2(dj6.h);
                                    if (ch2Var.compareTo(ch2Var2) > 0) {
                                        ch2Var = ch2Var2;
                                    }
                                    int i43 = st6.a;
                                    objO26 = new ch2(((ch2) x19.e(new ch2(56.0f + f2), new ch2(ch2Var.U))).U);
                                    ra3Var3.k0(objO26);
                                }
                                final float f4 = ((ch2) objO26).U;
                                lu4 lu4VarC = nt6.c(iu4Var2, 1.0f);
                                final gr1 gr1Var4 = gr1Var3;
                                final int i44 = i38;
                                final ug5 ug5Var5 = ug5Var2;
                                final int i45 = i39;
                                b7a.a(lu4VarC, null, i29.c(1276790631, new o93() { // from class: ii6
                                    @Override // defpackage.o93
                                    public final Object h(Object obj10, Object obj11, Object obj12) {
                                        u70 u70Var = (u70) obj10;
                                        ra3 ra3Var4 = (ra3) obj11;
                                        int iIntValue3 = ((Integer) obj12).intValue();
                                        u70Var.getClass();
                                        if ((iIntValue3 & 6) == 0) {
                                            iIntValue3 |= ra3Var4.f(u70Var) ? 4 : 2;
                                        }
                                        if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                            final float f5 = f4;
                                            float f6 = f5 * 0.3f;
                                            float f7 = dj6.g;
                                            float f8 = f7 + f6;
                                            ch2 ch2Var3 = new ch2((u70Var.d() - f8) - f5);
                                            ch2 ch2Var4 = new ch2(0.0f);
                                            if (ch2Var3.compareTo(ch2Var4) >= 0) {
                                                ch2Var4 = ch2Var3;
                                            }
                                            lu4 lu4VarE = x79.e(iu4.b, 0.0f, f6, 0.0f, ra3Var4, 11);
                                            yf5 yf5Var = new yf5(f5);
                                            wf5 wf5VarD = ze9.d(f8, 14.0f, ch2Var4.U, 0.0f, 8);
                                            a30 a30Var = ro3.e0;
                                            og5 og5Var = new og5(8);
                                            final ug5 ug5Var6 = ug5Var5;
                                            xv6 xv6VarD = f89.d(ug5Var6, og5Var, ra3Var4, 196608, 28);
                                            z83 z83Var31 = z83Var25;
                                            boolean zF9 = ra3Var4.f(z83Var31);
                                            Object objO27 = ra3Var4.O();
                                            if (zF9 || objO27 == wk1.a) {
                                                objO27 = new xd4(12, z83Var31);
                                                ra3Var4.k0(objO27);
                                            }
                                            z83 z83Var32 = (z83) objO27;
                                            final oy4 oy4Var7 = oy4Var3;
                                            final z83 z83Var33 = z83Var26;
                                            final int i46 = i44;
                                            final int i47 = i45;
                                            final z83 z83Var34 = z83Var28;
                                            final z83 z83Var35 = z83Var29;
                                            final o93 o93Var6 = o93Var5;
                                            final gr1 gr1Var5 = gr1Var4;
                                            final ij1 ij1Var3 = ij1Var2;
                                            g89.d(ug5Var6, lu4VarE, wf5VarD, yf5Var, f7, a30Var, xv6VarD, false, z83Var32, null, null, null, i29.c(-1278062616, new p93() { // from class: li6
                                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                                 */
                                                @Override // defpackage.p93
                                                public final Object s(Object obj13, Object obj14, Object obj15, Object obj16) {
                                                    int i48;
                                                    int i49;
                                                    float f9;
                                                    Integer num3 = (Integer) obj14;
                                                    int iIntValue4 = num3.intValue();
                                                    ra3 ra3Var5 = (ra3) obj15;
                                                    int iIntValue5 = ((Integer) obj16).intValue();
                                                    ((mg5) obj13).getClass();
                                                    if ((iIntValue5 & 48) == 0) {
                                                        iIntValue5 |= ra3Var5.d(iIntValue4) ? 32 : 16;
                                                    }
                                                    int i50 = iIntValue5;
                                                    boolean zR = ra3Var5.R(i50 & 1, (i50 & 145) != 144);
                                                    mm7 mm7Var = mm7.a;
                                                    if (!zR) {
                                                        ra3Var5.U();
                                                        return mm7Var;
                                                    }
                                                    boolean zBooleanValue2 = ((Boolean) oy4Var7.getValue()).booleanValue();
                                                    Object objO28 = ra3Var5.O();
                                                    lo8 lo8Var2 = wk1.a;
                                                    if (objO28 == lo8Var2) {
                                                        objO28 = a5a.k(Boolean.valueOf(!zBooleanValue2));
                                                        ra3Var5.k0(objO28);
                                                    }
                                                    oy4 oy4Var8 = (oy4) objO28;
                                                    qz6 qz6VarB2 = wj.b(((Boolean) oy4Var8.getValue()).booleanValue() ? 0.0f : -25.0f, u2a.e(0.78f, 150.0f, null, 4), "pagerRotation", ra3Var5, 3120, 20);
                                                    Object objO29 = ra3Var5.O();
                                                    if (objO29 == lo8Var2) {
                                                        objO29 = new v71(oy4Var8, null, 5);
                                                        ra3Var5.k0(objO29);
                                                    }
                                                    f79.c((n93) objO29, ra3Var5, mm7Var);
                                                    long jG = dj6.g(ra3Var5);
                                                    z83 z83Var36 = z83Var33;
                                                    boolean zBooleanValue3 = ((Boolean) z83Var36.n(num3)).booleanValue();
                                                    Iterable iterableI = xu9.i(0, i46);
                                                    if ((iterableI instanceof Collection) && ((Collection) iterableI).isEmpty()) {
                                                        i48 = 0;
                                                    } else {
                                                        Iterator it3 = iterableI.iterator();
                                                        i48 = 0;
                                                        while (((nx3) it3).X) {
                                                            if (((Boolean) z83Var36.n(((m91) it3).next())).booleanValue() && (i48 = i48 + 1) < 0) {
                                                                qz8.p();
                                                                throw null;
                                                            }
                                                        }
                                                    }
                                                    if (i48 == 0) {
                                                        f9 = 0.0f;
                                                    } else {
                                                        Iterable ox3Var = new ox3(0, iIntValue4, 1);
                                                        if ((ox3Var instanceof Collection) && ((Collection) ox3Var).isEmpty()) {
                                                            i49 = 0;
                                                        } else {
                                                            Iterator it4 = ox3Var.iterator();
                                                            i49 = 0;
                                                            while (((nx3) it4).X) {
                                                                if (((Boolean) z83Var36.n(((m91) it4).next())).booleanValue() && (i49 = i49 + 1) < 0) {
                                                                    qz8.p();
                                                                    throw null;
                                                                }
                                                            }
                                                        }
                                                        f9 = dj6.k * (i49 - (i48 / 2.0f));
                                                    }
                                                    iu4 iu4Var3 = iu4.b;
                                                    lu4 lu4VarE2 = bd9.e(iu4Var3, f9, 0.0f, 2);
                                                    boolean zG2 = ra3Var5.g(zBooleanValue3) | ra3Var5.e(jG);
                                                    Object objO30 = ra3Var5.O();
                                                    if (zG2 || objO30 == lo8Var2) {
                                                        objO30 = new i41(16, jG, zBooleanValue3);
                                                        ra3Var5.k0(objO30);
                                                    }
                                                    lu4 lu4VarB = d79.b(lu4VarE2, (z83) objO30);
                                                    sn4 sn4VarD = o70.d(ro3.V, false);
                                                    int iHashCode2 = Long.hashCode(ra3Var5.T);
                                                    qk5 qk5VarL2 = ra3Var5.l();
                                                    lu4 lu4VarD2 = x29.d(ra3Var5, lu4VarB);
                                                    qk1.h.getClass();
                                                    ra3Var5.e0();
                                                    if (ra3Var5.S) {
                                                        ra3Var5.k(u64.M0);
                                                    } else {
                                                        ra3Var5.n0();
                                                    }
                                                    t58.e(m7a.a0, ra3Var5, sn4VarD);
                                                    t58.e(m7a.Z, ra3Var5, qk5VarL2);
                                                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode2));
                                                    t58.d(ra3Var5);
                                                    t58.e(m7a.Y, ra3Var5, lu4VarD2);
                                                    boolean z18 = iIntValue4 == i47;
                                                    int i51 = st6.a;
                                                    Integer num4 = (Integer) z83Var34.n(num3);
                                                    boolean zBooleanValue4 = ((Boolean) z83Var35.n(num3)).booleanValue();
                                                    int i52 = (i50 >> 3) & 14;
                                                    String str = (String) o93Var6.h(num3, ra3Var5, Integer.valueOf(i52));
                                                    boolean zF10 = ra3Var5.f(qz6VarB2);
                                                    Object objO31 = ra3Var5.O();
                                                    if (zF10 || objO31 == lo8Var2) {
                                                        objO31 = new yq(qz6VarB2, 20);
                                                        ra3Var5.k0(objO31);
                                                    }
                                                    lu4 lu4VarB2 = j89.b(iu4Var3, (z83) objO31);
                                                    gr1 gr1Var6 = gr1Var5;
                                                    boolean zH5 = ra3Var5.h(gr1Var6);
                                                    ug5 ug5Var7 = ug5Var6;
                                                    boolean zF11 = zH5 | ra3Var5.f(ug5Var7) | ((i50 & 112) == 32);
                                                    Object objO32 = ra3Var5.O();
                                                    if (zF11 || objO32 == lo8Var2) {
                                                        objO32 = new ct2(iIntValue4, gr1Var6, ug5Var7);
                                                        ra3Var5.k0(objO32);
                                                    }
                                                    dj6.c(iIntValue4, z18, 56.0f, null, num4, zBooleanValue4, str, lu4VarB2, (x83) objO32, ij1Var3, new ch2(f5), null, ra3Var5, i52, 4104);
                                                    ra3Var5.p(true);
                                                    return mm7Var;
                                                }
                                            }, ra3Var4), ra3Var4, 1769472, 24576, 15120);
                                        } else {
                                            ra3Var4.U();
                                        }
                                        return mm7.a;
                                    }
                                }, ra3Var3), ra3Var3, 3078, 6);
                                ra3Var3.p(false);
                            } else {
                                if (iOrdinal != 2) {
                                    throw j33.c(1858556791, ra3Var3, false);
                                }
                                ra3Var3.a0(1789006540);
                                float f5 = dj6.c;
                                int i46 = st6.a;
                                final float f6 = f5 / 56.0f;
                                final float f7 = f5 + f2;
                                b7a.a(ze9.m(nt6.c(iu4Var2, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f, 8), null, i29.c(-377146874, new o93() { // from class: ji6
                                    /* JADX WARN: Multi-variable type inference failed */
                                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                     */
                                    @Override // defpackage.o93
                                    public final Object h(Object obj10, Object obj11, Object obj12) {
                                        ListIterator listIterator;
                                        z83 z83Var31;
                                        boolean z18;
                                        xj1 xj1Var = m7a.Y;
                                        xj1 xj1Var2 = m7a.b0;
                                        xj1 xj1Var3 = m7a.Z;
                                        xj1 xj1Var4 = m7a.a0;
                                        u70 u70Var = (u70) obj10;
                                        ra3 ra3Var4 = (ra3) obj11;
                                        int iIntValue3 = ((Integer) obj12).intValue();
                                        float f8 = dj6.f;
                                        u70Var.getClass();
                                        if ((iIntValue3 & 6) == 0) {
                                            iIntValue3 |= ra3Var4.f(u70Var) ? 4 : 2;
                                        }
                                        if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                            float fD = u70Var.d();
                                            float f9 = dj6.d;
                                            float f10 = f7;
                                            int i47 = (int) ((fD + f9) / (f10 + f9));
                                            if (i47 < 1) {
                                                i47 = 1;
                                            }
                                            float fD2 = i47 > 1 ? (u70Var.d() - (i47 * f10)) / (i47 - 1) : 0.0f;
                                            float f11 = ((ch2) xu9.e(new ch2(fD2), new ch2(f9), new ch2(dj6.e))).U;
                                            pd4 pd4VarG = qz8.g();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (int i48 = 0; i48 < i40; i48++) {
                                                if (((Boolean) z83Var26.n(Integer.valueOf(i48))).booleanValue() && !arrayList3.isEmpty()) {
                                                    pd4VarG.add(arrayList3);
                                                    arrayList3 = new ArrayList();
                                                }
                                                arrayList3.add(Integer.valueOf(i48));
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                pd4VarG.add(arrayList3);
                                            }
                                            pd4 pd4VarF = qz8.f(pd4VarG);
                                            float f12 = fD2 / 2.0f;
                                            float f13 = f11 / 2.0f;
                                            tp5 tp5Var = new tp5(f12, f13, 1);
                                            iu4 iu4Var3 = iu4.b;
                                            lu4 lu4VarD2 = ia9.d(iu4Var3, tp5Var);
                                            float f14 = fD2;
                                            float f15 = f11;
                                            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
                                            int iHashCode2 = Long.hashCode(ra3Var4.T);
                                            qk5 qk5VarL2 = ra3Var4.l();
                                            lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarD2);
                                            qk1.h.getClass();
                                            ra3Var4.e0();
                                            float f16 = f10;
                                            boolean z19 = ra3Var4.S;
                                            x83 x83Var3 = u64.M0;
                                            if (z19) {
                                                ra3Var4.k(x83Var3);
                                            } else {
                                                ra3Var4.n0();
                                            }
                                            t58.e(xj1Var4, ra3Var4, hh1VarA2);
                                            t58.e(xj1Var3, ra3Var4, qk5VarL2);
                                            t58.e(xj1Var2, ra3Var4, Integer.valueOf(iHashCode2));
                                            t58.d(ra3Var4);
                                            t58.e(xj1Var, ra3Var4, lu4VarD3);
                                            ra3Var4.a0(380047079);
                                            ListIterator listIterator2 = pd4VarF.listIterator(0);
                                            int i49 = 0;
                                            ra3 ra3Var5 = ra3Var4;
                                            while (true) {
                                                hk3 hk3Var = (hk3) listIterator2;
                                                if (!hk3Var.hasNext()) {
                                                    ra3Var5.p(false);
                                                    ra3Var5.p(true);
                                                    break;
                                                }
                                                Object next = hk3Var.next();
                                                int i50 = i49 + 1;
                                                if (i49 < 0) {
                                                    qz8.q();
                                                    throw null;
                                                }
                                                List list = (List) next;
                                                if (i49 > 0) {
                                                    ra3Var5.a0(-616476234);
                                                    dj6.a(ze9.j(iu4Var3, f12 + f8, f13), ra3Var5, 0);
                                                    ra3Var5.p(false);
                                                } else {
                                                    ra3Var5.a0(-1930739347);
                                                    ra3Var5.p(false);
                                                }
                                                pd4 pd4VarG2 = qz8.g();
                                                ArrayList arrayList4 = new ArrayList();
                                                Iterator it3 = list.iterator();
                                                ArrayList arrayList5 = arrayList4;
                                                int i51 = 0;
                                                while (true) {
                                                    boolean zHasNext = it3.hasNext();
                                                    listIterator = listIterator2;
                                                    z83Var31 = z83Var27;
                                                    if (!zHasNext) {
                                                        break;
                                                    }
                                                    int iIntValue4 = ((Number) it3.next()).intValue();
                                                    Iterator it4 = it3;
                                                    int i52 = (!((Boolean) z83Var31.n(Integer.valueOf(iIntValue4))).booleanValue() || i47 < 2) ? 1 : 2;
                                                    if (i51 + i52 > i47 && !arrayList5.isEmpty()) {
                                                        pd4VarG2.add(arrayList5);
                                                        arrayList5 = new ArrayList();
                                                        i51 = 0;
                                                    }
                                                    arrayList5.add(Integer.valueOf(iIntValue4));
                                                    i51 += i52;
                                                    it3 = it4;
                                                    listIterator2 = listIterator;
                                                }
                                                if (!arrayList5.isEmpty()) {
                                                    pd4VarG2.add(arrayList5);
                                                }
                                                pd4 pd4VarF2 = qz8.f(pd4VarG2);
                                                ra3Var5.a0(380083854);
                                                int i53 = 0;
                                                ListIterator listIterator3 = pd4VarF2.listIterator(0);
                                                ra3 ra3Var6 = ra3Var5;
                                                while (true) {
                                                    hk3 hk3Var2 = (hk3) listIterator3;
                                                    if (hk3Var2.hasNext()) {
                                                        List list2 = (List) hk3Var2.next();
                                                        f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var6, i53);
                                                        float f17 = f13;
                                                        int iHashCode3 = Long.hashCode(ra3Var6.T);
                                                        qk5 qk5VarL3 = ra3Var6.l();
                                                        lu4 lu4VarD4 = x29.d(ra3Var6, iu4Var3);
                                                        qk1.h.getClass();
                                                        ra3Var6.e0();
                                                        if (ra3Var6.S) {
                                                            ra3Var6.k(x83Var3);
                                                        } else {
                                                            ra3Var6.n0();
                                                        }
                                                        t58.e(xj1Var4, ra3Var6, f96VarA);
                                                        t58.e(xj1Var3, ra3Var6, qk5VarL3);
                                                        t58.e(xj1Var2, ra3Var6, Integer.valueOf(iHashCode3));
                                                        t58.d(ra3Var6);
                                                        t58.e(xj1Var, ra3Var6, lu4VarD4);
                                                        ra3Var6.a0(-725834209);
                                                        Iterator it5 = list2.iterator();
                                                        ra3 ra3Var7 = ra3Var6;
                                                        while (it5.hasNext()) {
                                                            int iIntValue5 = ((Number) it5.next()).intValue();
                                                            int i54 = (!((Boolean) z83Var31.n(Integer.valueOf(iIntValue5))).booleanValue() || i47 < 2) ? 1 : 2;
                                                            boolean z20 = iIntValue5 == i41;
                                                            float f18 = dj6.c;
                                                            ch2 ch2Var3 = i54 > 1 ? new ch2(((f14 + f8) * (i54 - 1)) + (i54 * f18)) : null;
                                                            xj1 xj1Var5 = xj1Var2;
                                                            boolean zBooleanValue2 = ((Boolean) z83Var29.n(Integer.valueOf(iIntValue5))).booleanValue();
                                                            int i55 = st6.a;
                                                            xj1 xj1Var6 = xj1Var3;
                                                            String str = (String) o93Var5.h(Integer.valueOf(iIntValue5), ra3Var7, 0);
                                                            float f19 = (f16 + f14) * i54;
                                                            float f20 = f18 + f15;
                                                            float f21 = f6;
                                                            boolean zC = ra3Var7.c(f21);
                                                            Object objO27 = ra3Var7.O();
                                                            xj1 xj1Var7 = xj1Var4;
                                                            Object obj13 = wk1.a;
                                                            if (zC || objO27 == obj13) {
                                                                objO27 = new r60(10, f21);
                                                                ra3Var7.k0(objO27);
                                                            }
                                                            lu4 lu4VarB = j89.b(iu4Var3, (z83) objO27);
                                                            dt7 dt7Var3 = dt7Var2;
                                                            boolean zH5 = ra3Var7.h(dt7Var3);
                                                            z83 z83Var32 = z83Var30;
                                                            boolean zF9 = zH5 | ra3Var7.f(z83Var32) | ra3Var7.d(iIntValue5);
                                                            boolean z21 = z20;
                                                            Object objO28 = ra3Var7.O();
                                                            if (zF9 || objO28 == obj13) {
                                                                z18 = false;
                                                                objO28 = new mi6(dt7Var3, z83Var32, iIntValue5, 0);
                                                                ra3Var7.k0(objO28);
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            ra3 ra3Var8 = ra3Var7;
                                                            dj6.c(iIntValue5, z21, f18, ch2Var3, null, zBooleanValue2, str, lu4VarB, (x83) objO28, ij1Var2, new ch2(f19), new ch2(f20), ra3Var8, 24960, 0);
                                                            i47 = i47;
                                                            f15 = f15;
                                                            f17 = f17;
                                                            f12 = f12;
                                                            ra3Var7 = ra3Var8;
                                                            xj1Var = xj1Var;
                                                            xj1Var2 = xj1Var5;
                                                            xj1Var3 = xj1Var6;
                                                            f16 = f16;
                                                            xj1Var4 = xj1Var7;
                                                            z83Var31 = z83Var31;
                                                            x83Var3 = x83Var3;
                                                            iu4Var3 = iu4Var3;
                                                        }
                                                        ra3Var7.p(false);
                                                        ra3Var7.p(true);
                                                        f13 = f17;
                                                        i53 = 0;
                                                        xj1Var = xj1Var;
                                                        xj1Var2 = xj1Var2;
                                                        xj1Var3 = xj1Var3;
                                                        xj1Var4 = xj1Var4;
                                                        z83Var31 = z83Var31;
                                                        ra3Var6 = ra3Var7;
                                                    }
                                                }
                                                ra3Var6.p(i53);
                                                i49 = i50;
                                                listIterator2 = listIterator;
                                                xj1Var = xj1Var;
                                                xj1Var2 = xj1Var2;
                                                xj1Var3 = xj1Var3;
                                                xj1Var4 = xj1Var4;
                                                ra3Var5 = ra3Var6;
                                            }
                                        } else {
                                            ra3Var4.U();
                                        }
                                        return mm7.a;
                                    }
                                }, ra3Var3), ra3Var3, 3072, 6);
                                ra3Var3.p(false);
                            }
                        } else {
                            ra3Var3.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 1597440, 46);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
                z83Var10 = z83Var24;
                lu4Var3 = lu4Var4;
                i22 = i34;
                z83Var9 = z83Var23;
                o93Var2 = o93Var4;
                z83Var8 = z83Var21;
            } else {
                ra3Var2 = ra3Var;
                ra3Var2.U();
                z83Var8 = z83Var4;
                o93Var2 = o93Var;
                z83Var9 = z83Var5;
                z83Var10 = z83Var6;
                i22 = i6;
                lu4Var3 = lu4Var2;
                z83Var11 = z83Var7;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: qi6
                    @Override // defpackage.n93
                    public final Object k(Object obj5, Object obj6) {
                        ((Integer) obj6).getClass();
                        int iJ = hv9.j(i7 | 1);
                        dj6.d(i2, i3, i4, i5, z83Var, x83Var, lu4Var3, z, z83Var2, z83Var11, z83Var8, o93Var2, z83Var9, z83Var10, i22, ij1Var, (ra3) obj5, iJ, i8);
                        return mm7.a;
                    }
                };
            }
        }
        i9 |= 1572864;
        lu4Var2 = lu4Var;
        if ((i7 & 12582912) == 0) {
            if (ra3Var.g(z)) {
                i31 = 8388608;
            } else {
                i31 = 4194304;
            }
            i9 |= i31;
        }
        if ((i7 & 100663296) == 0) {
            if (ra3Var.h(z83Var2)) {
                i30 = 67108864;
            } else {
                i30 = 33554432;
            }
            i9 |= i30;
        }
        i10 = i8 & 512;
        if (i10 != 0) {
            i9 |= 805306368;
            z83Var7 = z83Var3;
        } else {
            z83Var7 = z83Var3;
            if ((i7 & 805306368) == 0) {
                if (ra3Var.h(z83Var7)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i9 |= i11;
            }
        }
        i12 = i8 & 1024;
        if (i12 != 0) {
            i14 = 196614;
        } else {
            if (ra3Var.h(z83Var4)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i14 = 196608 | i13;
        }
        i15 = i14 | (((i8 & 2048) == 0 || !ra3Var.h(o93Var)) ? 16 : 32);
        i16 = i8 & 4096;
        if (i16 != 0) {
            i17 = i15 | 384;
        } else {
            i17 = i15 | (ra3Var.h(z83Var5) ? 256 : 128);
        }
        i18 = i8 & 8192;
        if (i18 != 0) {
            i19 = i17 | 3072;
        } else {
            i19 = i17 | (ra3Var.h(z83Var6) ? 2048 : 1024);
        }
        if ((i8 & 16384) == 0) {
            i32 = 16384;
        }
        i20 = i19 | i32;
        i21 = 0;
        if ((i9 & 306783379) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (ra3Var.R(i9 & 1, z2)) {
            ra3Var.W();
            i23 = i7 & 1;
            iu4Var = iu4.b;
            obj = wk1.a;
            if (i23 != 0) {
                if (i33 != 0) {
                    lu4Var2 = iu4Var;
                }
                if (i10 != 0) {
                    objO4 = ra3Var.O();
                    if (objO4 == obj) {
                        objO4 = new ri6(i21);
                        ra3Var.k0(objO4);
                    }
                    z83Var12 = (z83) objO4;
                } else {
                    z83Var12 = z83Var7;
                }
                if (i12 != 0) {
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = new ri6(1);
                        ra3Var.k0(objO3);
                    }
                    z83Var13 = (z83) objO3;
                } else {
                    z83Var13 = z83Var4;
                }
                if ((i8 & 2048) != 0) {
                    wj1Var = new wj1(25);
                    i20 &= -113;
                } else {
                    wj1Var = o93Var;
                }
                if (i16 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == obj) {
                        objO2 = new ri6(1);
                        ra3Var.k0(objO2);
                    }
                    z83Var14 = (z83) objO2;
                } else {
                    z83Var14 = z83Var5;
                }
                if (i18 != 0) {
                    objO = ra3Var.O();
                    if (objO == obj) {
                        objO = new ri6(1);
                        ra3Var.k0(objO);
                    }
                    z83Var15 = (z83) objO;
                } else {
                    z83Var12 = z83Var12;
                    z83Var15 = z83Var6;
                }
                if ((i8 & 16384) != 0) {
                    z83Var16 = z83Var15;
                    z83Var17 = z83Var14;
                    z83Var18 = z83Var13;
                    o93Var3 = wj1Var;
                    i24 = i20 & (-57345);
                    i25 = i2;
                    z83Var19 = z83Var12;
                } else {
                    z83Var16 = z83Var15;
                    z83Var17 = z83Var14;
                    z83Var18 = z83Var13;
                    o93Var3 = wj1Var;
                    i24 = i20;
                    z83Var19 = z83Var12;
                    i25 = i6;
                }
            } else {
                if (i33 != 0) {
                    lu4Var2 = iu4Var;
                }
                if (i10 != 0) {
                    objO4 = ra3Var.O();
                    if (objO4 == obj) {
                        objO4 = new ri6(i21);
                        ra3Var.k0(objO4);
                    }
                    z83Var12 = (z83) objO4;
                } else {
                    z83Var12 = z83Var7;
                }
                if (i12 != 0) {
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = new ri6(1);
                        ra3Var.k0(objO3);
                    }
                    z83Var13 = (z83) objO3;
                } else {
                    z83Var13 = z83Var4;
                }
                if ((i8 & 2048) != 0) {
                    wj1Var = new wj1(25);
                    i20 &= -113;
                } else {
                    wj1Var = o93Var;
                }
                if (i16 != 0) {
                    objO2 = ra3Var.O();
                    if (objO2 == obj) {
                        objO2 = new ri6(1);
                        ra3Var.k0(objO2);
                    }
                    z83Var14 = (z83) objO2;
                } else {
                    z83Var14 = z83Var5;
                }
                if (i18 != 0) {
                    objO = ra3Var.O();
                    if (objO == obj) {
                        objO = new ri6(1);
                        ra3Var.k0(objO);
                    }
                    z83Var15 = (z83) objO;
                } else {
                    z83Var12 = z83Var12;
                    z83Var15 = z83Var6;
                }
                if ((i8 & 16384) != 0) {
                    z83Var16 = z83Var15;
                    z83Var17 = z83Var14;
                    z83Var18 = z83Var13;
                    o93Var3 = wj1Var;
                    i24 = i20 & (-57345);
                    i25 = i2;
                    z83Var19 = z83Var12;
                } else {
                    z83Var16 = z83Var15;
                    z83Var17 = z83Var14;
                    z83Var18 = z83Var13;
                    o93Var3 = wj1Var;
                    i24 = i20;
                    z83Var19 = z83Var12;
                    i25 = i6;
                }
            }
            ra3Var.q();
            final dt7 dt7Var2 = (dt7) ra3Var.j(xq7.f);
            final Context context2 = (Context) ra3Var.j(id.b);
            objO5 = ra3Var.O();
            if (objO5 == obj) {
                objO5 = f79.j(ra3Var);
                ra3Var.k0(objO5);
            }
            gr1Var = (gr1) objO5;
            i26 = i9;
            ch5 ch5VarH2 = h(i25, (i24 >> 12) & 14, 2, ra3Var);
            uj6 uj6Var5 = (uj6) ch5VarH2.U;
            z83Var20 = (z83) ch5VarH2.V;
            int i38 = i25;
            zBooleanValue = ((Boolean) ra3Var.j(b)).booleanValue();
            if ((i24 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            zG = z3 | ra3Var.g(zBooleanValue);
            objO6 = ra3Var.O();
            if (zG) {
                objO6 = new dd3(1, z83Var18, zBooleanValue);
                ra3Var.k0(objO6);
            } else {
                objO6 = new dd3(1, z83Var18, zBooleanValue);
                ra3Var.k0(objO6);
            }
            final oy4 oy4VarN4 = a5a.n(z83Var, ra3Var);
            final oy4 oy4VarN5 = a5a.n(Integer.valueOf(i4), ra3Var);
            final oy4 oy4VarN6 = a5a.n((z83) objO6, ra3Var);
            numValueOf = Integer.valueOf(i4);
            num = null;
            if (i4 >= 0) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                numValueOf2 = Integer.valueOf(i5);
                if (i5 >= 0) {
                    num = numValueOf2;
                }
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
            }
            iW = ((dc2) ra3Var.j(ol1.h)).W(-16.0f);
            final z83 z83Var25 = z83Var18;
            v94VarA = y94.a(iIntValue, iW, 0, ra3Var);
            i27 = i26 & 112;
            lu4 lu4Var5 = lu4Var2;
            if (i27 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO7 = ra3Var.O();
            if (z4) {
                objO7 = new x83() { // from class: si6
                    @Override // defpackage.x83
                    public final Object c() {
                        return Integer.valueOf(i3);
                    }
                };
                ra3Var.k0(objO7);
            } else {
                objO7 = new x83() { // from class: si6
                    @Override // defpackage.x83
                    public final Object c() {
                        return Integer.valueOf(i3);
                    }
                };
                ra3Var.k0(objO7);
            }
            v92VarB = wg5.b(iIntValue, (x83) objO7, ra3Var, 2);
            objO8 = ra3Var.O();
            if (objO8 == obj) {
                z5 = false;
                boolean[] zArr9 = {false};
                ra3Var.k0(zArr9);
                obj2 = zArr9;
            } else {
                z5 = false;
                obj2 = objO8;
            }
            zArr = (boolean[]) obj2;
            boolean z18 = (ra3Var.f(v94VarA) ? 1 : 0) | (ra3Var.d(iIntValue) ? 1 : 0) | (ra3Var.d(iW) ? 1 : 0);
            if (i27 == 32) {
                z6 = true;
            } else {
                z6 = z5 ? 1 : 0;
            }
            z7 = (((z18 ? 1 : 0) | z6) | (ra3Var.h(zArr) ? 1 : 0) ? 1 : 0) | (ra3Var.f(v92VarB) ? 1 : 0);
            objO9 = ra3Var.O();
            if (z7 == 0) {
                zArr2 = zArr;
                i28 = i27;
                i29 = 32;
                int i39 = iIntValue;
                v92Var = v92VarB;
                v94Var = v94VarA;
                objO9 = new ti6(v94Var, i39, iW, i3, zArr2, v92Var, null);
                ra3Var.k0(objO9);
            } else {
                zArr2 = zArr;
                i28 = i27;
                i29 = 32;
                int i310 = iIntValue;
                v92Var = v92VarB;
                v94Var = v94VarA;
                objO9 = new ti6(v94Var, i310, iW, i3, zArr2, v92Var, null);
                ra3Var.k0(objO9);
            }
            f79.c((n93) objO9, ra3Var, r49);
            objO10 = ra3Var.O();
            if (objO10 == obj) {
                boolean[] zArr10 = new boolean[1];
                zArr10[z5 ? 1 : 0] = z5;
                ra3Var.k0(zArr10);
                obj3 = zArr10;
            } else {
                obj3 = objO10;
            }
            zArr3 = (boolean[]) obj3;
            objO11 = ra3Var.O();
            if (objO11 == obj) {
                objO11 = Long.valueOf(SystemClock.uptimeMillis());
                ra3Var.k0(objO11);
            }
            jLongValue = ((Number) objO11).longValue();
            Integer numValueOf4 = Integer.valueOf(i4);
            boolean z19 = (ra3Var.d(r49.ordinal()) ? 1 : 0) | (ra3Var.h(zArr3) ? 1 : 0);
            if (i28 == i29) {
                z8 = true;
            } else {
                z8 = z5 ? 1 : 0;
            }
            boolean z110 = z19 | z8;
            if ((i26 & 896) == 256) {
                z9 = true;
            } else {
                z9 = z5 ? 1 : 0;
            }
            z10 = (((z110 ? 1 : 0) | z9) | (ra3Var.f(v94Var) ? 1 : 0) ? 1 : 0) | (ra3Var.d(iW) ? 1 : 0);
            objO12 = ra3Var.O();
            if (z10 == 0) {
                uj6Var = r49;
                obj4 = obj;
                v94 v94Var6 = v94Var;
                ui6 ui6Var2 = new ui6(jLongValue, zArr3, uj6Var, i4, i3, v94Var6, iW, null);
                v94Var = v94Var6;
                iW = iW;
                ra3Var.k0(ui6Var2);
                objO12 = ui6Var2;
            } else {
                uj6Var = r49;
                obj4 = obj;
                v94 v94Var7 = v94Var;
                ui6 ui6Var3 = new ui6(jLongValue, zArr3, uj6Var, i4, i3, v94Var7, iW, null);
                v94Var = v94Var7;
                iW = iW;
                ra3Var.k0(ui6Var3);
                objO12 = ui6Var3;
            }
            f79.d(numValueOf4, uj6Var, (n93) objO12, ra3Var);
            lu4 lu4VarP2 = nt6.p(nt6.c(lu4Var5, 1.0f), 3);
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var, z5 ? 1 : 0 ? 1 : 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarP2);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, hh1VarA2);
            t58.e(m7a.Z, ra3Var, qk5VarL2);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode2));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            int i311 = uj6Var.U;
            zF = ra3Var.f(r52) | ra3Var.d(uj6Var.ordinal());
            objO13 = ra3Var.O();
            if (zF) {
                objO13 = new fh6(z83Var20, uj6Var, 2);
                ra3Var.k0(objO13);
            } else {
                objO13 = new fh6(z83Var20, uj6Var, 2);
                ra3Var.k0(objO13);
            }
            vf7 vf7Var2 = new vf7(true, i311, (x83) objO13, true);
            if ((i26 & 458752) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i28 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z111 = z12 | z11;
            if ((i26 & 7168) == 2048) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean zH3 = z111 | z13 | ra3Var.h(gr1Var) | ra3Var.d(uj6Var.ordinal()) | ra3Var.f(v94Var) | ra3Var.d(iW);
            zArr4 = zArr2;
            v92Var2 = v92Var;
            zH = zH3 | ra3Var.h(zArr4) | ra3Var.f(v92Var2);
            objO14 = ra3Var.O();
            if (zH) {
                final int i312 = iW;
                final uj6 uj6Var6 = uj6Var;
                final v94 v94Var8 = v94Var;
                x83 x83Var3 = new x83() { // from class: gi6
                    @Override // defpackage.x83
                    public final Object c() {
                        int i313;
                        x83Var.c();
                        int i314 = i5;
                        if (i314 >= 0 && i314 < (i313 = i3)) {
                            t7a.e(gr1Var, null, null, new zi6(uj6Var6, v94Var8, i314, i312, i313, zArr4, v92Var2, null), 3);
                        }
                        return mm7.a;
                    }
                };
                gr1Var2 = gr1Var;
                uj6Var2 = uj6Var6;
                zArr5 = zArr4;
                v94Var2 = v94Var8;
                ra3Var.k0(x83Var3);
                objO14 = x83Var3;
            } else {
                final int i313 = iW;
                final uj6 uj6Var7 = uj6Var;
                final v94 v94Var9 = v94Var;
                x83 x83Var4 = new x83() { // from class: gi6
                    @Override // defpackage.x83
                    public final Object c() {
                        int i314;
                        x83Var.c();
                        int i315 = i5;
                        if (i315 >= 0 && i315 < (i314 = i3)) {
                            t7a.e(gr1Var, null, null, new zi6(uj6Var7, v94Var9, i315, i313, i314, zArr4, v92Var2, null), 3);
                        }
                        return mm7.a;
                    }
                };
                gr1Var2 = gr1Var;
                uj6Var2 = uj6Var7;
                zArr5 = zArr4;
                v94Var2 = v94Var9;
                ra3Var.k0(x83Var4);
                objO14 = x83Var4;
            }
            wf7.a(lu4VarM2, i2, qz8.l(vf7Var2, new vf7(z, R.string.edit_screen_btn_reset, (x83) objO14, false)), null, null, ra3Var, (i26 << 3) & 112, 24);
            final v94 v94Var10 = v94Var2;
            final z83 z83Var26 = z83Var19;
            final o93 o93Var5 = o93Var3;
            final gr1 gr1Var4 = gr1Var2;
            final z83 z83Var27 = z83Var17;
            final z83 z83Var28 = z83Var16;
            final boolean[] zArr11 = zArr5;
            z83Var11 = z83Var26;
            ln4.b(uj6Var2, null, null, null, "selectViewMode", null, i29.c(-1463986192, new p93() { // from class: pi6
                @Override // defpackage.p93
                public final Object s(Object obj5, Object obj6, Object obj7, Object obj8) {
                    v94 v94Var11;
                    ug5 ug5Var;
                    boolean[] zArr12;
                    oy4 oy4Var;
                    int i314;
                    int i315;
                    ug5 ug5Var2;
                    Integer numValueOf5;
                    uj6 uj6Var8 = (uj6) obj6;
                    ra3 ra3Var3 = (ra3) obj7;
                    int iIntValue2 = ((Integer) obj8).intValue();
                    float f2 = dj6.f;
                    ((lk) obj5).getClass();
                    uj6Var8.getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ra3Var3.d(uj6Var8.ordinal()) ? 32 : 16;
                    }
                    if (ra3Var3.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        int iOrdinal = uj6Var8.ordinal();
                        iu4 iu4Var2 = iu4.b;
                        final int i40 = i3;
                        final z83 z83Var29 = z83Var2;
                        final z83 z83Var210 = z83Var27;
                        final int i41 = i4;
                        final z83 z83Var211 = z83Var28;
                        final z83 z83Var212 = z83Var26;
                        final z83 z83Var213 = z83Var25;
                        final o93 o93Var6 = o93Var5;
                        final dt7 dt7Var3 = dt7Var2;
                        final z83 z83Var30 = z83Var;
                        final ij1 ij1Var2 = ij1Var;
                        lo8 lo8Var = wk1.a;
                        if (iOrdinal == 0) {
                            ra3Var3.a0(1780408256);
                            Object objO15 = ra3Var3.O();
                            if (objO15 == lo8Var) {
                                objO15 = a5a.k(Boolean.FALSE);
                                ra3Var3.k0(objO15);
                            }
                            oy4 oy4Var2 = (oy4) objO15;
                            Object objO16 = ra3Var3.O();
                            if (objO16 == lo8Var) {
                                objO16 = j33.h(1, ra3Var3);
                            }
                            gi5 gi5Var = (gi5) objO16;
                            Object objO17 = ra3Var3.O();
                            if (objO17 == lo8Var) {
                                objO17 = j33.g(0.0f, ra3Var3);
                            }
                            fi5 fi5Var = (fi5) objO17;
                            Object objO18 = ra3Var3.O();
                            if (objO18 == lo8Var) {
                                objO18 = j33.g(0.0f, ra3Var3);
                            }
                            fi5 fi5Var2 = (fi5) objO18;
                            qz6 qz6VarB = wj.b(fi5Var.i(), u2a.e(0.88f, 380.0f, null, 4), "scrollRotation", ra3Var3, 3120, 20);
                            v94 v94Var12 = v94Var10;
                            boolean zF2 = ra3Var3.f(v94Var12);
                            Object objO19 = ra3Var3.O();
                            if (zF2 || objO19 == lo8Var) {
                                objO19 = new gf(v94Var12, oy4Var2, gi5Var, fi5Var, fi5Var2, null, 17);
                                v94Var11 = v94Var12;
                                ra3Var3.k0(objO19);
                            } else {
                                v94Var11 = v94Var12;
                            }
                            f79.c((n93) objO19, ra3Var3, v94Var11);
                            Object objO20 = ra3Var3.O();
                            if (objO20 == lo8Var) {
                                objO20 = new af6(qz6VarB, gi5Var, fi5Var2, oy4Var2);
                                ra3Var3.k0(objO20);
                            }
                            final af6 af6Var = (af6) objO20;
                            lu4 lu4VarM3 = ze9.m(iu4Var2, 0.0f, 14.0f, 0.0f, 0.0f, 13);
                            float f3 = 16.0f;
                            if (!ie6.e(ra3Var3)) {
                                f3 = 0.0f;
                            }
                            v94 v94Var13 = v94Var11;
                            lu4 lu4VarP3 = nt6.p(x79.e(lu4VarM3, 0.0f, f3, ie6.e(ra3Var3) ? 16.0f : 0.0f, ra3Var3, 0), 3);
                            ls lsVar = new ls(16.0f, true, new ev2(2));
                            wf5 wf5VarB = ze9.b(2, 16.0f);
                            boolean zD = ra3Var3.d(i40) | ra3Var3.f(z83Var29) | ra3Var3.f(af6Var) | ra3Var3.f(z83Var210) | ra3Var3.d(i41) | ra3Var3.f(z83Var211) | ra3Var3.f(z83Var212) | ra3Var3.f(z83Var213) | ra3Var3.f(o93Var6) | ra3Var3.h(dt7Var3) | ra3Var3.f(z83Var30) | ra3Var3.f(ij1Var2);
                            Object objO21 = ra3Var3.O();
                            if (zD || objO21 == lo8Var) {
                                objO21 = new z83() { // from class: hi6
                                    @Override // defpackage.z83
                                    public final Object n(Object obj9) {
                                        j94 j94Var = (j94) obj9;
                                        j94Var.getClass();
                                        xd4 xd4Var = new xd4(11, z83Var29);
                                        final af6 af6Var2 = af6Var;
                                        final z83 z83Var31 = z83Var210;
                                        final int i42 = i41;
                                        final z83 z83Var32 = z83Var211;
                                        final z83 z83Var33 = z83Var212;
                                        final z83 z83Var34 = z83Var213;
                                        final o93 o93Var7 = o93Var6;
                                        final dt7 dt7Var4 = dt7Var3;
                                        final z83 z83Var35 = z83Var30;
                                        final ij1 ij1Var3 = ij1Var2;
                                        ij1 ij1Var4 = new ij1(1015401788, true, new p93() { // from class: ki6
                                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                             */
                                            @Override // defpackage.p93
                                            public final Object s(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                boolean z112;
                                                Integer num2 = (Integer) obj11;
                                                int iIntValue3 = num2.intValue();
                                                ra3 ra3Var4 = (ra3) obj12;
                                                int iIntValue4 = ((Integer) obj13).intValue();
                                                ((q74) obj10).getClass();
                                                if ((iIntValue4 & 48) == 0) {
                                                    iIntValue4 |= ra3Var4.d(iIntValue3) ? 32 : 16;
                                                }
                                                boolean zR = ra3Var4.R(iIntValue4 & 1, (iIntValue4 & 145) != 144);
                                                mm7 mm7Var = mm7.a;
                                                if (!zR) {
                                                    ra3Var4.U();
                                                    return mm7Var;
                                                }
                                                Object objO22 = ra3Var4.O();
                                                af6 af6Var3 = af6Var2;
                                                lo8 lo8Var2 = wk1.a;
                                                if (objO22 == lo8Var2) {
                                                    objO22 = Integer.valueOf(af6Var3.b.a());
                                                    ra3Var4.k0(objO22);
                                                }
                                                int iIntValue5 = ((Number) objO22).intValue();
                                                Object objO23 = ra3Var4.O();
                                                if (objO23 == lo8Var2) {
                                                    objO23 = Float.valueOf(((Number) af6Var3.c.getValue()).floatValue());
                                                    ra3Var4.k0(objO23);
                                                }
                                                float fFloatValue = ((Number) objO23).floatValue();
                                                Object objO24 = ra3Var4.O();
                                                if (objO24 == lo8Var2) {
                                                    objO24 = Boolean.valueOf(((Boolean) af6Var3.d.getValue()).booleanValue() && fFloatValue > 0.15f);
                                                    ra3Var4.k0(objO24);
                                                }
                                                boolean zBooleanValue2 = ((Boolean) objO24).booleanValue();
                                                Object objO25 = ra3Var4.O();
                                                if (objO25 == lo8Var2) {
                                                    objO25 = pk4.a(zBooleanValue2 ? 24.0f * fFloatValue * iIntValue5 : 0.0f);
                                                    ra3Var4.k0(objO25);
                                                }
                                                lj ljVar = (lj) objO25;
                                                boolean zH4 = ra3Var4.h(ljVar);
                                                Object objO26 = ra3Var4.O();
                                                if (zH4 || objO26 == lo8Var2) {
                                                    objO26 = new cj6(zBooleanValue2, iIntValue5, fFloatValue, ljVar, null);
                                                    ra3Var4.k0(objO26);
                                                }
                                                f79.c((n93) objO26, ra3Var4, mm7Var);
                                                f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var4, 0);
                                                int iHashCode3 = Long.hashCode(ra3Var4.T);
                                                qk5 qk5VarL3 = ra3Var4.l();
                                                iu4 iu4Var3 = iu4.b;
                                                lu4 lu4VarD3 = x29.d(ra3Var4, iu4Var3);
                                                qk1.h.getClass();
                                                ra3Var4.e0();
                                                if (ra3Var4.S) {
                                                    ra3Var4.k(u64.M0);
                                                } else {
                                                    ra3Var4.n0();
                                                }
                                                t58.e(m7a.a0, ra3Var4, f96VarA);
                                                t58.e(m7a.Z, ra3Var4, qk5VarL3);
                                                t58.e(m7a.b0, ra3Var4, Integer.valueOf(iHashCode3));
                                                t58.d(ra3Var4);
                                                t58.e(m7a.Y, ra3Var4, lu4VarD3);
                                                if (((Boolean) z83Var31.n(num2)).booleanValue()) {
                                                    ra3Var4.a0(-778302774);
                                                    float f4 = dj6.k / 2.0f;
                                                    h5a.b(ra3Var4, nt6.n(iu4Var3, f4));
                                                    int i43 = st6.a;
                                                    dj6.b(0, ra3Var4);
                                                    h5a.b(ra3Var4, nt6.n(iu4Var3, f4 + 16.0f));
                                                    ra3Var4.p(false);
                                                } else {
                                                    ra3Var4.a0(-777902998);
                                                    ra3Var4.p(false);
                                                }
                                                boolean z113 = iIntValue3 == i42;
                                                int i44 = st6.a;
                                                ch2 ch2Var = ((Boolean) z83Var32.n(num2)).booleanValue() ? new ch2(dj6.j) : null;
                                                Integer num3 = (Integer) z83Var33.n(num2);
                                                boolean zBooleanValue3 = ((Boolean) z83Var34.n(num2)).booleanValue();
                                                int i45 = (iIntValue4 >> 3) & 14;
                                                String str = (String) o93Var7.h(num2, ra3Var4, Integer.valueOf(i45));
                                                boolean zH5 = ra3Var4.h(ljVar) | ra3Var4.f(af6Var3);
                                                Object objO27 = ra3Var4.O();
                                                if (zH5 || objO27 == lo8Var2) {
                                                    objO27 = new qp5(10, ljVar, af6Var3);
                                                    ra3Var4.k0(objO27);
                                                }
                                                lu4 lu4VarB = j89.b(iu4Var3, (z83) objO27);
                                                dt7 dt7Var5 = dt7Var4;
                                                boolean zH6 = ra3Var4.h(dt7Var5);
                                                z83 z83Var36 = z83Var35;
                                                boolean zF3 = ((iIntValue4 & 112) == 32) | zH6 | ra3Var4.f(z83Var36);
                                                Object objO28 = ra3Var4.O();
                                                if (zF3 || objO28 == lo8Var2) {
                                                    z112 = true;
                                                    objO28 = new mi6(dt7Var5, z83Var36, iIntValue3, 1);
                                                    ra3Var4.k0(objO28);
                                                } else {
                                                    z112 = true;
                                                }
                                                dj6.c(iIntValue3, z113, 56.0f, ch2Var, num3, zBooleanValue3, str, lu4VarB, (x83) objO28, ij1Var3, null, null, ra3Var4, i45, 6144);
                                                ra3Var4.p(z112);
                                                return mm7Var;
                                            }
                                        });
                                        j94Var.h(i40, xd4Var, mg.f0, ij1Var4);
                                        return mm7.a;
                                    }
                                };
                                ra3Var3.k0(objO21);
                            }
                            s8a.b(lu4VarP3, v94Var13, wf5VarB, lsVar, null, null, false, null, (z83) objO21, ra3Var3, 0, 488);
                            ra3Var3.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var3.a0(1783084641);
                            Object objO22 = ra3Var3.O();
                            if (objO22 == lo8Var) {
                                objO22 = a5a.k(Boolean.FALSE);
                                ra3Var3.k0(objO22);
                            }
                            final oy4 oy4Var3 = (oy4) objO22;
                            ug5 ug5Var3 = v92Var2;
                            boolean zF3 = ra3Var3.f(ug5Var3);
                            boolean[] zArr13 = zArr11;
                            boolean zH4 = zF3 | ra3Var3.h(zArr13) | ra3Var3.h(dt7Var3);
                            oy4 oy4Var4 = oy4VarN6;
                            boolean zF4 = zH4 | ra3Var3.f(oy4Var4);
                            oy4 oy4Var5 = oy4VarN4;
                            boolean zF5 = zF4 | ra3Var3.f(oy4Var5);
                            Object objO23 = ra3Var3.O();
                            if (zF5 || objO23 == lo8Var) {
                                objO23 = new vj(ug5Var3, oy4Var3, zArr13, dt7Var3, oy4Var4, oy4Var5, (rp1) null);
                                ug5Var = ug5Var3;
                                zArr12 = zArr13;
                                oy4Var = oy4Var4;
                                ra3Var3.k0(objO23);
                            } else {
                                oy4Var = oy4Var4;
                                ug5Var = ug5Var3;
                                zArr12 = zArr13;
                            }
                            f79.c((n93) objO23, ra3Var3, ug5Var);
                            boolean zF6 = ra3Var3.f(ug5Var) | ra3Var3.h(zArr12) | ra3Var3.f(oy4Var) | ra3Var3.d(i40);
                            Context context3 = context2;
                            boolean zH5 = zF6 | ra3Var3.h(context3);
                            oy4 oy4Var6 = oy4VarN5;
                            boolean zF7 = zH5 | ra3Var3.f(oy4Var6) | ra3Var3.f(r22);
                            Object objO24 = ra3Var3.O();
                            if (zF7 || objO24 == lo8Var) {
                                objO24 = new fo0(ug5Var, zArr12, i40, context3, oy4Var, oy4Var6, oy4Var5, null);
                                i314 = i40;
                                ra3Var3.k0(objO24);
                            } else {
                                i314 = i40;
                            }
                            f79.c((n93) objO24, ra3Var3, ug5Var);
                            Integer numValueOf6 = Integer.valueOf(i41);
                            boolean zD2 = ra3Var3.d(i314) | ra3Var3.d(i41) | ra3Var3.f(ug5Var) | ra3Var3.h(zArr12);
                            Object objO25 = ra3Var3.O();
                            if (zD2 || objO25 == lo8Var) {
                                ug5 ug5Var4 = ug5Var;
                                objO25 = new go0(i41, i314, ug5Var4, zArr12, (rp1) null);
                                i315 = i41;
                                ug5Var2 = ug5Var4;
                                ra3Var3.k0(objO25);
                            } else {
                                i315 = i41;
                                ug5Var2 = ug5Var;
                            }
                            f79.c((n93) objO25, ra3Var3, numValueOf6);
                            ra3Var3.a0(-1616427236);
                            ox3 ox3VarI = xu9.i(0, i314);
                            ArrayList arrayList = new ArrayList();
                            Iterator it = ox3VarI.iterator();
                            while (((nx3) it).X) {
                                Integer num2 = (Integer) z83Var212.n(Integer.valueOf(((m91) it).nextInt()));
                                if (num2 != null) {
                                    arrayList.add(num2);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(ye1.r(arrayList, 10));
                            int size = arrayList.size();
                            int i42 = 0;
                            while (i42 < size) {
                                Object obj9 = arrayList.get(i42);
                                i42++;
                                arrayList2.add(p6a.c(((Number) obj9).intValue(), ra3Var3));
                            }
                            ra3Var3.p(false);
                            hd7 hd7Var = ((hn4) ra3Var3.j(jn4.a)).b.n;
                            wc7 wc7VarC = caa.c(ra3Var3);
                            dc2 dc2Var = (dc2) ra3Var3.j(ol1.h);
                            boolean zF8 = ra3Var3.f(arrayList2) | ra3Var3.f(hd7Var) | ra3Var3.f(dc2Var);
                            Object objO26 = ra3Var3.O();
                            if (zF8 || objO26 == lo8Var) {
                                Iterator it2 = arrayList2.iterator();
                                if (it2.hasNext()) {
                                    numValueOf5 = Integer.valueOf((int) (wc7.a(wc7VarC, (String) it2.next(), hd7Var, 0, 0L, 1020).c >> 32));
                                    while (it2.hasNext()) {
                                        Integer numValueOf7 = Integer.valueOf((int) (wc7.a(wc7VarC, (String) it2.next(), hd7Var, 0, 0L, 1020).c >> 32));
                                        if (numValueOf5.compareTo(numValueOf7) < 0) {
                                            numValueOf5 = numValueOf7;
                                        }
                                    }
                                } else {
                                    numValueOf5 = null;
                                }
                                ch2 ch2Var = new ch2(dc2Var.A0(numValueOf5 != null ? numValueOf5.intValue() : 0));
                                ch2 ch2Var2 = new ch2(dj6.h);
                                if (ch2Var.compareTo(ch2Var2) > 0) {
                                    ch2Var = ch2Var2;
                                }
                                int i43 = st6.a;
                                objO26 = new ch2(((ch2) x19.e(new ch2(56.0f + f2), new ch2(ch2Var.U))).U);
                                ra3Var3.k0(objO26);
                            }
                            final float f4 = ((ch2) objO26).U;
                            lu4 lu4VarC = nt6.c(iu4Var2, 1.0f);
                            final gr1 gr1Var5 = gr1Var4;
                            final int i44 = i314;
                            final ug5 ug5Var5 = ug5Var2;
                            final int i45 = i315;
                            b7a.a(lu4VarC, null, i29.c(1276790631, new o93() { // from class: ii6
                                @Override // defpackage.o93
                                public final Object h(Object obj10, Object obj11, Object obj12) {
                                    u70 u70Var = (u70) obj10;
                                    ra3 ra3Var4 = (ra3) obj11;
                                    int iIntValue3 = ((Integer) obj12).intValue();
                                    u70Var.getClass();
                                    if ((iIntValue3 & 6) == 0) {
                                        iIntValue3 |= ra3Var4.f(u70Var) ? 4 : 2;
                                    }
                                    if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                        final float f5 = f4;
                                        float f6 = f5 * 0.3f;
                                        float f7 = dj6.g;
                                        float f8 = f7 + f6;
                                        ch2 ch2Var3 = new ch2((u70Var.d() - f8) - f5);
                                        ch2 ch2Var4 = new ch2(0.0f);
                                        if (ch2Var3.compareTo(ch2Var4) >= 0) {
                                            ch2Var4 = ch2Var3;
                                        }
                                        lu4 lu4VarE = x79.e(iu4.b, 0.0f, f6, 0.0f, ra3Var4, 11);
                                        yf5 yf5Var = new yf5(f5);
                                        wf5 wf5VarD = ze9.d(f8, 14.0f, ch2Var4.U, 0.0f, 8);
                                        a30 a30Var = ro3.e0;
                                        og5 og5Var = new og5(8);
                                        final ug5 ug5Var6 = ug5Var5;
                                        xv6 xv6VarD = f89.d(ug5Var6, og5Var, ra3Var4, 196608, 28);
                                        z83 z83Var31 = z83Var29;
                                        boolean zF9 = ra3Var4.f(z83Var31);
                                        Object objO27 = ra3Var4.O();
                                        if (zF9 || objO27 == wk1.a) {
                                            objO27 = new xd4(12, z83Var31);
                                            ra3Var4.k0(objO27);
                                        }
                                        z83 z83Var32 = (z83) objO27;
                                        final oy4 oy4Var7 = oy4Var3;
                                        final z83 z83Var33 = z83Var210;
                                        final int i46 = i44;
                                        final int i47 = i45;
                                        final z83 z83Var34 = z83Var212;
                                        final z83 z83Var35 = z83Var213;
                                        final o93 o93Var7 = o93Var6;
                                        final gr1 gr1Var6 = gr1Var5;
                                        final ij1 ij1Var3 = ij1Var2;
                                        g89.d(ug5Var6, lu4VarE, wf5VarD, yf5Var, f7, a30Var, xv6VarD, false, z83Var32, null, null, null, i29.c(-1278062616, new p93() { // from class: li6
                                            /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                             */
                                            @Override // defpackage.p93
                                            public final Object s(Object obj13, Object obj14, Object obj15, Object obj16) {
                                                int i48;
                                                int i49;
                                                float f9;
                                                Integer num3 = (Integer) obj14;
                                                int iIntValue4 = num3.intValue();
                                                ra3 ra3Var5 = (ra3) obj15;
                                                int iIntValue5 = ((Integer) obj16).intValue();
                                                ((mg5) obj13).getClass();
                                                if ((iIntValue5 & 48) == 0) {
                                                    iIntValue5 |= ra3Var5.d(iIntValue4) ? 32 : 16;
                                                }
                                                int i50 = iIntValue5;
                                                boolean zR = ra3Var5.R(i50 & 1, (i50 & 145) != 144);
                                                mm7 mm7Var = mm7.a;
                                                if (!zR) {
                                                    ra3Var5.U();
                                                    return mm7Var;
                                                }
                                                boolean zBooleanValue2 = ((Boolean) oy4Var7.getValue()).booleanValue();
                                                Object objO28 = ra3Var5.O();
                                                lo8 lo8Var2 = wk1.a;
                                                if (objO28 == lo8Var2) {
                                                    objO28 = a5a.k(Boolean.valueOf(!zBooleanValue2));
                                                    ra3Var5.k0(objO28);
                                                }
                                                oy4 oy4Var8 = (oy4) objO28;
                                                qz6 qz6VarB2 = wj.b(((Boolean) oy4Var8.getValue()).booleanValue() ? 0.0f : -25.0f, u2a.e(0.78f, 150.0f, null, 4), "pagerRotation", ra3Var5, 3120, 20);
                                                Object objO29 = ra3Var5.O();
                                                if (objO29 == lo8Var2) {
                                                    objO29 = new v71(oy4Var8, null, 5);
                                                    ra3Var5.k0(objO29);
                                                }
                                                f79.c((n93) objO29, ra3Var5, mm7Var);
                                                long jG = dj6.g(ra3Var5);
                                                z83 z83Var36 = z83Var33;
                                                boolean zBooleanValue3 = ((Boolean) z83Var36.n(num3)).booleanValue();
                                                Iterable iterableI = xu9.i(0, i46);
                                                if ((iterableI instanceof Collection) && ((Collection) iterableI).isEmpty()) {
                                                    i48 = 0;
                                                } else {
                                                    Iterator it3 = iterableI.iterator();
                                                    i48 = 0;
                                                    while (((nx3) it3).X) {
                                                        if (((Boolean) z83Var36.n(((m91) it3).next())).booleanValue() && (i48 = i48 + 1) < 0) {
                                                            qz8.p();
                                                            throw null;
                                                        }
                                                    }
                                                }
                                                if (i48 == 0) {
                                                    f9 = 0.0f;
                                                } else {
                                                    Iterable ox3Var = new ox3(0, iIntValue4, 1);
                                                    if ((ox3Var instanceof Collection) && ((Collection) ox3Var).isEmpty()) {
                                                        i49 = 0;
                                                    } else {
                                                        Iterator it4 = ox3Var.iterator();
                                                        i49 = 0;
                                                        while (((nx3) it4).X) {
                                                            if (((Boolean) z83Var36.n(((m91) it4).next())).booleanValue() && (i49 = i49 + 1) < 0) {
                                                                qz8.p();
                                                                throw null;
                                                            }
                                                        }
                                                    }
                                                    f9 = dj6.k * (i49 - (i48 / 2.0f));
                                                }
                                                iu4 iu4Var3 = iu4.b;
                                                lu4 lu4VarE2 = bd9.e(iu4Var3, f9, 0.0f, 2);
                                                boolean zG2 = ra3Var5.g(zBooleanValue3) | ra3Var5.e(jG);
                                                Object objO30 = ra3Var5.O();
                                                if (zG2 || objO30 == lo8Var2) {
                                                    objO30 = new i41(16, jG, zBooleanValue3);
                                                    ra3Var5.k0(objO30);
                                                }
                                                lu4 lu4VarB = d79.b(lu4VarE2, (z83) objO30);
                                                sn4 sn4VarD = o70.d(ro3.V, false);
                                                int iHashCode3 = Long.hashCode(ra3Var5.T);
                                                qk5 qk5VarL3 = ra3Var5.l();
                                                lu4 lu4VarD3 = x29.d(ra3Var5, lu4VarB);
                                                qk1.h.getClass();
                                                ra3Var5.e0();
                                                if (ra3Var5.S) {
                                                    ra3Var5.k(u64.M0);
                                                } else {
                                                    ra3Var5.n0();
                                                }
                                                t58.e(m7a.a0, ra3Var5, sn4VarD);
                                                t58.e(m7a.Z, ra3Var5, qk5VarL3);
                                                t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode3));
                                                t58.d(ra3Var5);
                                                t58.e(m7a.Y, ra3Var5, lu4VarD3);
                                                boolean z112 = iIntValue4 == i47;
                                                int i51 = st6.a;
                                                Integer num4 = (Integer) z83Var34.n(num3);
                                                boolean zBooleanValue4 = ((Boolean) z83Var35.n(num3)).booleanValue();
                                                int i52 = (i50 >> 3) & 14;
                                                String str = (String) o93Var7.h(num3, ra3Var5, Integer.valueOf(i52));
                                                boolean zF10 = ra3Var5.f(qz6VarB2);
                                                Object objO31 = ra3Var5.O();
                                                if (zF10 || objO31 == lo8Var2) {
                                                    objO31 = new yq(qz6VarB2, 20);
                                                    ra3Var5.k0(objO31);
                                                }
                                                lu4 lu4VarB2 = j89.b(iu4Var3, (z83) objO31);
                                                gr1 gr1Var7 = gr1Var6;
                                                boolean zH6 = ra3Var5.h(gr1Var7);
                                                ug5 ug5Var7 = ug5Var6;
                                                boolean zF11 = zH6 | ra3Var5.f(ug5Var7) | ((i50 & 112) == 32);
                                                Object objO32 = ra3Var5.O();
                                                if (zF11 || objO32 == lo8Var2) {
                                                    objO32 = new ct2(iIntValue4, gr1Var7, ug5Var7);
                                                    ra3Var5.k0(objO32);
                                                }
                                                dj6.c(iIntValue4, z112, 56.0f, null, num4, zBooleanValue4, str, lu4VarB2, (x83) objO32, ij1Var3, new ch2(f5), null, ra3Var5, i52, 4104);
                                                ra3Var5.p(true);
                                                return mm7Var;
                                            }
                                        }, ra3Var4), ra3Var4, 1769472, 24576, 15120);
                                    } else {
                                        ra3Var4.U();
                                    }
                                    return mm7.a;
                                }
                            }, ra3Var3), ra3Var3, 3078, 6);
                            ra3Var3.p(false);
                        } else {
                            if (iOrdinal != 2) {
                                throw j33.c(1858556791, ra3Var3, false);
                            }
                            ra3Var3.a0(1789006540);
                            float f5 = dj6.c;
                            int i46 = st6.a;
                            final float f6 = f5 / 56.0f;
                            final float f7 = f5 + f2;
                            b7a.a(ze9.m(nt6.c(iu4Var2, 1.0f), 16.0f, 14.0f, 16.0f, 0.0f, 8), null, i29.c(-377146874, new o93() { // from class: ji6
                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                                 */
                                @Override // defpackage.o93
                                public final Object h(Object obj10, Object obj11, Object obj12) {
                                    ListIterator listIterator;
                                    z83 z83Var31;
                                    boolean z112;
                                    xj1 xj1Var = m7a.Y;
                                    xj1 xj1Var2 = m7a.b0;
                                    xj1 xj1Var3 = m7a.Z;
                                    xj1 xj1Var4 = m7a.a0;
                                    u70 u70Var = (u70) obj10;
                                    ra3 ra3Var4 = (ra3) obj11;
                                    int iIntValue3 = ((Integer) obj12).intValue();
                                    float f8 = dj6.f;
                                    u70Var.getClass();
                                    if ((iIntValue3 & 6) == 0) {
                                        iIntValue3 |= ra3Var4.f(u70Var) ? 4 : 2;
                                    }
                                    if (ra3Var4.R(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                                        float fD = u70Var.d();
                                        float f9 = dj6.d;
                                        float f10 = f7;
                                        int i47 = (int) ((fD + f9) / (f10 + f9));
                                        if (i47 < 1) {
                                            i47 = 1;
                                        }
                                        float fD2 = i47 > 1 ? (u70Var.d() - (i47 * f10)) / (i47 - 1) : 0.0f;
                                        float f11 = ((ch2) xu9.e(new ch2(fD2), new ch2(f9), new ch2(dj6.e))).U;
                                        pd4 pd4VarG = qz8.g();
                                        ArrayList arrayList3 = new ArrayList();
                                        for (int i48 = 0; i48 < i40; i48++) {
                                            if (((Boolean) z83Var210.n(Integer.valueOf(i48))).booleanValue() && !arrayList3.isEmpty()) {
                                                pd4VarG.add(arrayList3);
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(Integer.valueOf(i48));
                                        }
                                        if (!arrayList3.isEmpty()) {
                                            pd4VarG.add(arrayList3);
                                        }
                                        pd4 pd4VarF = qz8.f(pd4VarG);
                                        float f12 = fD2 / 2.0f;
                                        float f13 = f11 / 2.0f;
                                        tp5 tp5Var = new tp5(f12, f13, 1);
                                        iu4 iu4Var3 = iu4.b;
                                        lu4 lu4VarD3 = ia9.d(iu4Var3, tp5Var);
                                        float f14 = fD2;
                                        float f15 = f11;
                                        hh1 hh1VarA3 = gh1.a(i18.c, ro3.h0, ra3Var4, 0);
                                        int iHashCode3 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL3 = ra3Var4.l();
                                        lu4 lu4VarD4 = x29.d(ra3Var4, lu4VarD3);
                                        qk1.h.getClass();
                                        ra3Var4.e0();
                                        float f16 = f10;
                                        boolean z113 = ra3Var4.S;
                                        x83 x83Var5 = u64.M0;
                                        if (z113) {
                                            ra3Var4.k(x83Var5);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        t58.e(xj1Var4, ra3Var4, hh1VarA3);
                                        t58.e(xj1Var3, ra3Var4, qk5VarL3);
                                        t58.e(xj1Var2, ra3Var4, Integer.valueOf(iHashCode3));
                                        t58.d(ra3Var4);
                                        t58.e(xj1Var, ra3Var4, lu4VarD4);
                                        ra3Var4.a0(380047079);
                                        ListIterator listIterator2 = pd4VarF.listIterator(0);
                                        int i49 = 0;
                                        ra3 ra3Var5 = ra3Var4;
                                        while (true) {
                                            hk3 hk3Var = (hk3) listIterator2;
                                            if (!hk3Var.hasNext()) {
                                                ra3Var5.p(false);
                                                ra3Var5.p(true);
                                                break;
                                            }
                                            Object next = hk3Var.next();
                                            int i50 = i49 + 1;
                                            if (i49 < 0) {
                                                qz8.q();
                                                throw null;
                                            }
                                            List list = (List) next;
                                            if (i49 > 0) {
                                                ra3Var5.a0(-616476234);
                                                dj6.a(ze9.j(iu4Var3, f12 + f8, f13), ra3Var5, 0);
                                                ra3Var5.p(false);
                                            } else {
                                                ra3Var5.a0(-1930739347);
                                                ra3Var5.p(false);
                                            }
                                            pd4 pd4VarG2 = qz8.g();
                                            ArrayList arrayList4 = new ArrayList();
                                            Iterator it3 = list.iterator();
                                            ArrayList arrayList5 = arrayList4;
                                            int i51 = 0;
                                            while (true) {
                                                boolean zHasNext = it3.hasNext();
                                                listIterator = listIterator2;
                                                z83Var31 = z83Var211;
                                                if (!zHasNext) {
                                                    break;
                                                }
                                                int iIntValue4 = ((Number) it3.next()).intValue();
                                                Iterator it4 = it3;
                                                int i52 = (!((Boolean) z83Var31.n(Integer.valueOf(iIntValue4))).booleanValue() || i47 < 2) ? 1 : 2;
                                                if (i51 + i52 > i47 && !arrayList5.isEmpty()) {
                                                    pd4VarG2.add(arrayList5);
                                                    arrayList5 = new ArrayList();
                                                    i51 = 0;
                                                }
                                                arrayList5.add(Integer.valueOf(iIntValue4));
                                                i51 += i52;
                                                it3 = it4;
                                                listIterator2 = listIterator;
                                            }
                                            if (!arrayList5.isEmpty()) {
                                                pd4VarG2.add(arrayList5);
                                            }
                                            pd4 pd4VarF2 = qz8.f(pd4VarG2);
                                            ra3Var5.a0(380083854);
                                            int i53 = 0;
                                            ListIterator listIterator3 = pd4VarF2.listIterator(0);
                                            ra3 ra3Var6 = ra3Var5;
                                            while (true) {
                                                hk3 hk3Var2 = (hk3) listIterator3;
                                                if (hk3Var2.hasNext()) {
                                                    List list2 = (List) hk3Var2.next();
                                                    f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var6, i53);
                                                    float f17 = f13;
                                                    int iHashCode4 = Long.hashCode(ra3Var6.T);
                                                    qk5 qk5VarL4 = ra3Var6.l();
                                                    lu4 lu4VarD5 = x29.d(ra3Var6, iu4Var3);
                                                    qk1.h.getClass();
                                                    ra3Var6.e0();
                                                    if (ra3Var6.S) {
                                                        ra3Var6.k(x83Var5);
                                                    } else {
                                                        ra3Var6.n0();
                                                    }
                                                    t58.e(xj1Var4, ra3Var6, f96VarA);
                                                    t58.e(xj1Var3, ra3Var6, qk5VarL4);
                                                    t58.e(xj1Var2, ra3Var6, Integer.valueOf(iHashCode4));
                                                    t58.d(ra3Var6);
                                                    t58.e(xj1Var, ra3Var6, lu4VarD5);
                                                    ra3Var6.a0(-725834209);
                                                    Iterator it5 = list2.iterator();
                                                    ra3 ra3Var7 = ra3Var6;
                                                    while (it5.hasNext()) {
                                                        int iIntValue5 = ((Number) it5.next()).intValue();
                                                        int i54 = (!((Boolean) z83Var31.n(Integer.valueOf(iIntValue5))).booleanValue() || i47 < 2) ? 1 : 2;
                                                        boolean z20 = iIntValue5 == i41;
                                                        float f18 = dj6.c;
                                                        ch2 ch2Var3 = i54 > 1 ? new ch2(((f14 + f8) * (i54 - 1)) + (i54 * f18)) : null;
                                                        xj1 xj1Var5 = xj1Var2;
                                                        boolean zBooleanValue2 = ((Boolean) z83Var213.n(Integer.valueOf(iIntValue5))).booleanValue();
                                                        int i55 = st6.a;
                                                        xj1 xj1Var6 = xj1Var3;
                                                        String str = (String) o93Var6.h(Integer.valueOf(iIntValue5), ra3Var7, 0);
                                                        float f19 = (f16 + f14) * i54;
                                                        float f20 = f18 + f15;
                                                        float f21 = f6;
                                                        boolean zC = ra3Var7.c(f21);
                                                        Object objO27 = ra3Var7.O();
                                                        xj1 xj1Var7 = xj1Var4;
                                                        Object obj13 = wk1.a;
                                                        if (zC || objO27 == obj13) {
                                                            objO27 = new r60(10, f21);
                                                            ra3Var7.k0(objO27);
                                                        }
                                                        lu4 lu4VarB = j89.b(iu4Var3, (z83) objO27);
                                                        dt7 dt7Var4 = dt7Var3;
                                                        boolean zH6 = ra3Var7.h(dt7Var4);
                                                        z83 z83Var32 = z83Var30;
                                                        boolean zF9 = zH6 | ra3Var7.f(z83Var32) | ra3Var7.d(iIntValue5);
                                                        boolean z21 = z20;
                                                        Object objO28 = ra3Var7.O();
                                                        if (zF9 || objO28 == obj13) {
                                                            z112 = false;
                                                            objO28 = new mi6(dt7Var4, z83Var32, iIntValue5, 0);
                                                            ra3Var7.k0(objO28);
                                                        } else {
                                                            z112 = false;
                                                        }
                                                        ra3 ra3Var8 = ra3Var7;
                                                        dj6.c(iIntValue5, z21, f18, ch2Var3, null, zBooleanValue2, str, lu4VarB, (x83) objO28, ij1Var2, new ch2(f19), new ch2(f20), ra3Var8, 24960, 0);
                                                        i47 = i47;
                                                        f15 = f15;
                                                        f17 = f17;
                                                        f12 = f12;
                                                        ra3Var7 = ra3Var8;
                                                        xj1Var = xj1Var;
                                                        xj1Var2 = xj1Var5;
                                                        xj1Var3 = xj1Var6;
                                                        f16 = f16;
                                                        xj1Var4 = xj1Var7;
                                                        z83Var31 = z83Var31;
                                                        x83Var5 = x83Var5;
                                                        iu4Var3 = iu4Var3;
                                                    }
                                                    ra3Var7.p(false);
                                                    ra3Var7.p(true);
                                                    f13 = f17;
                                                    i53 = 0;
                                                    xj1Var = xj1Var;
                                                    xj1Var2 = xj1Var2;
                                                    xj1Var3 = xj1Var3;
                                                    xj1Var4 = xj1Var4;
                                                    z83Var31 = z83Var31;
                                                    ra3Var6 = ra3Var7;
                                                }
                                            }
                                            ra3Var6.p(i53);
                                            i49 = i50;
                                            listIterator2 = listIterator;
                                            xj1Var = xj1Var;
                                            xj1Var2 = xj1Var2;
                                            xj1Var3 = xj1Var3;
                                            xj1Var4 = xj1Var4;
                                            ra3Var5 = ra3Var6;
                                        }
                                    } else {
                                        ra3Var4.U();
                                    }
                                    return mm7.a;
                                }
                            }, ra3Var3), ra3Var3, 3072, 6);
                            ra3Var3.p(false);
                        }
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 1597440, 46);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            z83Var10 = z83Var28;
            lu4Var3 = lu4Var5;
            i22 = i38;
            z83Var9 = z83Var27;
            o93Var2 = o93Var5;
            z83Var8 = z83Var25;
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            z83Var8 = z83Var4;
            o93Var2 = o93Var;
            z83Var9 = z83Var5;
            z83Var10 = z83Var6;
            i22 = i6;
            lu4Var3 = lu4Var2;
            z83Var11 = z83Var7;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: qi6
                @Override // defpackage.n93
                public final Object k(Object obj5, Object obj6) {
                    ((Integer) obj6).getClass();
                    int iJ = hv9.j(i7 | 1);
                    dj6.d(i2, i3, i4, i5, z83Var, x83Var, lu4Var3, z, z83Var2, z83Var11, z83Var8, o93Var2, z83Var9, z83Var10, i22, ij1Var, (ra3) obj5, iJ, i8);
                    return mm7.a;
                }
            };
        }
    }

    public static final void e(boolean z, float f2, lu4 lu4Var, ch2 ch2Var, ij1 ij1Var, ra3 ra3Var, int i2) {
        int i3;
        ch2 ch2Var2;
        lu4 lu4Var2;
        ij1 ij1Var2;
        ra3 ra3Var2;
        lu4 lu4Var3;
        Object bj6Var;
        lj ljVar;
        iu4 iu4Var;
        lj ljVar2;
        oy4 oy4Var;
        ra3 ra3Var3;
        rp1 rp1Var;
        float f3;
        float f4 = f2;
        ij1 ij1Var3 = ij1Var;
        ra3Var.c0(-495040646);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.g(z) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.c(f4) ? 32 : 16;
        }
        int i4 = i3 | 384;
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.f(ch2Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= ra3Var.h(ij1Var3) ? 16384 : 8192;
        }
        if (ra3Var.R(i4 & 1, (i4 & 9363) != 9362)) {
            ra3Var.W();
            int i5 = i2 & 1;
            iu4 iu4Var2 = iu4.b;
            if (i5 == 0 || ra3Var.A()) {
                lu4Var3 = iu4Var2;
            } else {
                ra3Var.U();
                lu4Var3 = lu4Var;
            }
            ra3Var.q();
            i07 i07Var = jn4.a;
            long j2 = ((hn4) ra3Var.j(i07Var)).a.D;
            long j3 = ((hn4) ra3Var.j(i07Var)).a.h;
            float f5 = f4 / 2.0f;
            float f6 = (f4 / 56.0f) * st6.d;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.TRUE);
                ra3Var.k0(objO);
            }
            oy4 oy4Var2 = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = pk4.a(0.0f);
                ra3Var.k0(objO2);
            }
            lj ljVar3 = (lj) objO2;
            boolean zE = ra3Var.e(j2) | ra3Var.e(j3);
            Object objO3 = ra3Var.O();
            if (zE || objO3 == lo8Var) {
                objO3 = at6.a(z ? j3 : j2);
                ra3Var.k0(objO3);
            }
            lj ljVar4 = (lj) objO3;
            int i6 = i4;
            boolean z2 = (((i4 & 112) ^ 48) > 32 && ra3Var.c(f4)) || (i6 & 48) == 32;
            Object objO4 = ra3Var.O();
            if (z2 || objO4 == lo8Var) {
                objO4 = new lj(new ch2(z ? f6 : f5), hv9.c, null, 12);
                ra3Var.k0(objO4);
            }
            lj ljVar5 = (lj) objO4;
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zH = ((i6 & 14) == 4) | ra3Var.h(ljVar4) | ra3Var.e(j3) | ra3Var.h(ljVar5) | ra3Var.c(f6) | ra3Var.h(ljVar3) | ra3Var.e(j2) | ra3Var.c(f5);
            Object objO5 = ra3Var.O();
            if (zH || objO5 == lo8Var) {
                ljVar = ljVar3;
                iu4Var = iu4Var2;
                ljVar2 = ljVar4;
                oy4Var = oy4Var2;
                ra3 ra3Var4 = ra3Var;
                bj6Var = new bj6(oy4Var, z, ljVar2, j3, ljVar5, f6, ljVar, j2, f5, null);
                ra3Var4.k0(bj6Var);
                ra3Var3 = ra3Var4;
            } else {
                ra3Var3 = ra3Var;
                bj6Var = objO5;
                ljVar2 = ljVar4;
                ljVar = ljVar3;
                iu4Var = iu4Var2;
                oy4Var = oy4Var2;
            }
            f79.c((n93) bj6Var, ra3Var3, boolValueOf);
            Object objO6 = ra3Var3.O();
            int i7 = 6;
            if (objO6 == lo8Var) {
                rp1Var = null;
                objO6 = new ar3(oy4Var, rp1Var, i7);
                ra3Var3.k0(objO6);
            } else {
                rp1Var = null;
            }
            f79.c((n93) objO6, ra3Var3, mm7.a);
            Object objE = ljVar5.e();
            ch2 ch2Var3 = (ch2) ((Float.floatToRawIntBits(((ch2) objE).U) & Integer.MAX_VALUE) < 2139095040 ? objE : rp1Var);
            if (ch2Var3 != null) {
                ch2 ch2Var4 = new ch2(0.0f);
                if (ch2Var3.compareTo(ch2Var4) < 0) {
                    ch2Var3 = ch2Var4;
                }
                f3 = ch2Var3.U;
            } else {
                f3 = 0.0f;
            }
            s86 s86VarB = t86.b(f3);
            ch2Var2 = ch2Var;
            f4 = f2;
            lu4 lu4Var4 = lu4Var3;
            lu4 lu4VarD = r48.d(ln8.e(nt6.k(lu4Var4, (((Number) ljVar.e()).floatValue() * 2.0f) + (ch2Var != null ? ch2Var2.U : f2), f4), s86VarB), ((ef1) ljVar2.e()).a, s86VarB);
            b30 b30Var = ro3.Z;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarD);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z3 = ra3Var3.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var3, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var3, lu4VarD2);
            lu4 lu4VarG = nt6.g(iu4Var, ch2Var2 != null ? ch2Var2.U : f4, f4);
            int i8 = ((i6 >> 3) & 7168) | 48;
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL2 = ra3Var3.l();
            lu4 lu4VarD3 = x29.d(ra3Var3, lu4VarG);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var, ra3Var3, sn4VarD2);
            t58.e(xj1Var2, ra3Var3, qk5VarL2);
            hi0.r(iHashCode2, ra3Var3, xj1Var3, ra3Var3);
            t58.e(xj1Var4, ra3Var3, lu4VarD3);
            ij1 ij1Var4 = ij1Var;
            ij1Var4.h(t70.a, ra3Var3, Integer.valueOf(((i8 >> 6) & 112) | 6));
            ra3Var3.p(true);
            ra3Var3.p(true);
            lu4Var2 = lu4Var4;
            ra3Var2 = ra3Var3;
            ij1Var2 = ij1Var4;
        } else {
            ch2Var2 = ch2Var;
            ra3 ra3Var5 = ra3Var;
            ra3Var5.U();
            lu4Var2 = lu4Var;
            ra3Var2 = ra3Var5;
            ij1Var2 = ij1Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new sn1(z, f4, lu4Var2, ch2Var2, ij1Var2, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (defpackage.ug5.s(r9, r10, r0) == r7) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(int r7, boolean[] r8, defpackage.ug5 r9, int r10, boolean r11, defpackage.sp1 r12) {
        /*
            boolean r0 = r12 instanceof defpackage.aj6
            if (r0 == 0) goto L13
            r0 = r12
            aj6 r0 = (defpackage.aj6) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            aj6 r0 = new aj6
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.Y
            int r1 = r0.Z
            r2 = 0
            mm7 r3 = defpackage.mm7.a
            r4 = 2
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L36
            if (r1 == r5) goto L28
            if (r1 != r4) goto L30
        L28:
            boolean[] r8 = r0.X
            defpackage.fy9.e(r12)     // Catch: java.lang.Throwable -> L2e
            goto L5a
        L2e:
            r7 = move-exception
            goto L5d
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ev2.r(r7)
            return r2
        L36:
            defpackage.fy9.e(r12)
            if (r10 < 0) goto L60
            if (r10 >= r7) goto L60
            r8[r6] = r5
            hr1 r7 = defpackage.hr1.U
            if (r11 == 0) goto L4f
            r0.X = r8     // Catch: java.lang.Throwable -> L2e
            r0.Z = r5     // Catch: java.lang.Throwable -> L2e
            r11 = 6
            java.lang.Object r9 = defpackage.ug5.g(r9, r10, r2, r0, r11)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r7) goto L5a
            goto L59
        L4f:
            r0.X = r8     // Catch: java.lang.Throwable -> L2e
            r0.Z = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = defpackage.ug5.s(r9, r10, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r7) goto L5a
        L59:
            return r7
        L5a:
            r8[r6] = r6
            return r3
        L5d:
            r8[r6] = r6
            throw r7
        L60:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dj6.f(int, boolean[], ug5, int, boolean, sp1):java.lang.Object");
    }

    public static final long g(ra3 ra3Var) {
        return ef1.b(0.5f, ((hn4) ra3Var.j(jn4.a)).a.B);
    }

    public static final ch5 h(int i2, int i3, int i4, ra3 ra3Var) {
        Object g66Var;
        uj6 uj6Var;
        String str = (i4 & 2) != 0 ? "" : "colors_";
        Resources resources = (Resources) ra3Var.j(id.c);
        vj6 vj6Var = (vj6) ra3Var.j(a);
        boolean zF = ((((i3 & 14) ^ 6) > 4 && ra3Var.d(i2)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && ra3Var.f(str)) || (i3 & 48) == 32) | ra3Var.f(resources);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (zF || objO == obj) {
            try {
                g66Var = resources.getResourceEntryName(i2);
            } catch (Throwable th) {
                g66Var = new g66(th);
            }
            String strValueOf = String.valueOf(i2);
            if (g66Var instanceof g66) {
                g66Var = strValueOf;
            }
            objO = str + g66Var;
            ra3Var.k0(objO);
        }
        Object obj2 = (String) objO;
        Object[] objArr = {obj2};
        Object objO2 = ra3Var.O();
        if (objO2 == obj) {
            objO2 = new ba5(25);
            ra3Var.k0(objO2);
        }
        oy4 oy4Var = (oy4) iw9.c(objArr, (x83) objO2, ra3Var, 48);
        if (vj6Var != null) {
            uj6Var = (uj6) vj6Var.a.get(obj2);
            if (uj6Var == null) {
                uj6Var = uj6.V;
            }
        } else {
            uj6Var = (uj6) oy4Var.getValue();
        }
        boolean zH = ra3Var.h(vj6Var) | ra3Var.f(obj2) | ra3Var.f(oy4Var);
        Object objO3 = ra3Var.O();
        if (zH || objO3 == obj) {
            objO3 = new u45(5, vj6Var, obj2, oy4Var);
            ra3Var.k0(objO3);
        }
        return new ch5(uj6Var, (z83) objO3);
    }
}
