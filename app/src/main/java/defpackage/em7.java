package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class em7 {
    public static final ys2 a = ts2.e(u2a.f(160, 0, null, 6), 2).a(ts2.m(u2a.e(0.7f, 400.0f, null, 4), new g1(24))).a(ts2.h(u2a.e(0.6f, 400.0f, null, 4), 0.8f, 4));
    public static final zw2 b = ts2.g(u2a.f(140, 0, null, 6), 2).a(new zw2(new ei7((by2) null, new tt6(u2a.f(180, 0, null, 6), new ss2(3, new g1(24))), (o81) null, (lb6) null, (LinkedHashMap) null, 125))).a(ts2.i(u2a.f(160, 0, null, 6), 0.9f, 4));

    public static final void a(int i, String str, lu4 lu4Var, x83 x83Var, ra3 ra3Var, int i2, int i3) {
        x83 x83Var2;
        int i4;
        lu4 lu4Var2;
        x83 x83Var3;
        lu4 lu4Var3;
        lu4 lu4Var4;
        ra3 ra3Var2 = ra3Var;
        str.getClass();
        ra3Var2.c0(1790034912);
        int i5 = i2 | (ra3Var2.d(i) ? 4 : 2) | (ra3Var2.f(str) ? 32 : 16);
        int i6 = i5 | 384;
        int i7 = i3 & 8;
        if (i7 != 0) {
            i4 = i5 | 3456;
            x83Var2 = x83Var;
        } else {
            x83Var2 = x83Var;
            i4 = i6 | (ra3Var2.h(x83Var2) ? 2048 : 1024);
        }
        if (ra3Var2.R(i4 & 1, (i4 & 1171) != 1170)) {
            if (i7 != 0) {
                x83Var2 = null;
            }
            x83 x83Var4 = x83Var2;
            boolean zBooleanValue = ((Boolean) ra3Var2.j(xq7.g)).booleanValue();
            i07 i07Var = jn4.a;
            fg1 fg1Var = ((hn4) ra3Var2.j(i07Var)).a;
            long j = zBooleanValue ? fg1Var.H : fg1Var.u;
            long j2 = zBooleanValue ? fg1Var.q : fg1Var.v;
            long j3 = zBooleanValue ? fg1Var.a : fg1Var.e;
            float f = ((ch2) x19.e(new ch2(22.0f), new ch2(30.0f))).U;
            lu4 lu4VarB = iu4.b;
            lu4 lu4VarD = r48.d(ln8.e(nt6.f(lu4VarB, 44.0f, Float.NaN), t86.b(22.0f)), j, ej9.a);
            if (x83Var4 != null) {
                lu4Var4 = lu4VarB;
                lu4Var3 = lu4VarD;
                lu4VarB = u58.b(lu4Var4, false, null, new y76(0), x83Var4, 11);
            } else {
                lu4Var3 = lu4VarD;
                lu4Var4 = lu4VarB;
            }
            lu4 lu4VarL = ze9.l(lu4Var3.c(lu4VarB), 6.0f, 6.0f, 22.0f, 6.0f);
            f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var2, 48);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarL);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, f96VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            long j4 = j;
            lu4 lu4VarD3 = r48.d(nt6.k(lu4Var4, f, 32.0f), j3, t86.c(16.0f, 6.0f, 6.0f, 16.0f));
            sn4 sn4VarD = o70.d(ro3.Z, false);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD4 = x29.d(ra3Var2, lu4VarD3);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, sn4VarD);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD4);
            uq3.a(no8.e(i, ra3Var2, ((i4 << 3) & 112) | 6), null, nt6.i(lu4Var4, 18.0f), j4, ra3Var2, 432, 0);
            ra3Var2.p(true);
            h5a.b(ra3Var2, nt6.n(lu4Var4, 12.0f));
            nc7.b(str, null, j2, null, 0L, null, null, 0L, null, 0L, 2, false, 2, 0, ((hn4) ra3Var2.j(i07Var)).b.m, ra3Var, (i4 >> 3) & 14, 24960, 110586);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            x83Var3 = x83Var4;
            lu4Var2 = lu4Var4;
        } else {
            ra3Var2.U();
            lu4Var2 = lu4Var;
            x83Var3 = x83Var2;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ui(i, str, lu4Var2, x83Var3, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:32:0x006a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:36:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x009d  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    public static final void b(boolean z, final int i, lu4 lu4Var, int i2, String str, final x83 x83Var, ra3 ra3Var, int i3, int i4) {
        final int i5;
        int i6;
        int i7;
        final String str2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z2;
        String str3;
        int i12;
        m16 m16VarT;
        x83Var.getClass();
        ra3Var.c0(1871698524);
        int i13 = i3 | (ra3Var.g(z) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.f(lu4Var) ? 256 : 128);
        if ((i4 & 8) == 0) {
            i5 = i2;
            int i14 = ra3Var.d(i5) ? 2048 : 1024;
            i6 = i13 | i14;
            i7 = i4 & 16;
            if (i7 != 0) {
                i9 = i6 | 24576;
                str2 = str;
            } else {
                str2 = str;
                if (ra3Var.f(str2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i9 = i6 | i8;
            }
            if (ra3Var.h(x83Var)) {
                i10 = 131072;
            } else {
                i10 = ShadeBlockUserService.DISABLE_EXPAND;
            }
            i11 = i9 | i10;
            if ((74899 & i11) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i11 & 1, z2)) {
                ra3Var.W();
                if ((i3 & 1) != 0 || ra3Var.A()) {
                    if ((i4 & 8) != 0) {
                        i11 &= -7169;
                        i5 = R.drawable.ic_note_undo;
                    }
                    if (i7 != 0) {
                        str2 = null;
                    }
                } else {
                    ra3Var.U();
                    if ((i4 & 8) != 0) {
                        i11 &= -7169;
                    }
                }
                ra3Var.q();
                do4.d(z, lu4Var, a, b, null, i29.c(-342491004, new o93() { // from class: dm7
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        ra3 ra3Var2 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((nl) obj).getClass();
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                            String strC = str2;
                            if (strC == null) {
                                ra3Var2.a0(1578628633);
                                strC = p6a.c(i, ra3Var2);
                            } else {
                                ra3Var2.a0(1578628230);
                            }
                            ra3Var2.p(false);
                            em7.a(i5, strC, null, x83Var, ra3Var2, 0, 4);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, (i11 & 14) | 200064 | ((i11 >> 3) & 112), 16);
            } else {
                ra3Var.U();
            }
            str3 = str2;
            i12 = i5;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new xn1(z, i, lu4Var, i12, str3, x83Var, i3, i4);
            }
        }
        i5 = i2;
        i6 = i13 | i14;
        i7 = i4 & 16;
        if (i7 != 0) {
            i9 = i6 | 24576;
            str2 = str;
        } else {
            str2 = str;
            if (ra3Var.f(str2)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i9 = i6 | i8;
        }
        if (ra3Var.h(x83Var)) {
            i10 = 131072;
        } else {
            i10 = ShadeBlockUserService.DISABLE_EXPAND;
        }
        i11 = i9 | i10;
        if ((74899 & i11) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i11 & 1, z2)) {
            ra3Var.W();
            if ((i3 & 1) != 0) {
                if ((i4 & 8) != 0) {
                    i11 &= -7169;
                    i5 = R.drawable.ic_note_undo;
                }
                if (i7 != 0) {
                    str2 = null;
                }
            } else {
                if ((i4 & 8) != 0) {
                    i11 &= -7169;
                    i5 = R.drawable.ic_note_undo;
                }
                if (i7 != 0) {
                    str2 = null;
                }
            }
            ra3Var.q();
            do4.d(z, lu4Var, a, b, null, i29.c(-342491004, new o93() { // from class: dm7
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((nl) obj).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        String strC = str2;
                        if (strC == null) {
                            ra3Var2.a0(1578628633);
                            strC = p6a.c(i, ra3Var2);
                        } else {
                            ra3Var2.a0(1578628230);
                        }
                        ra3Var2.p(false);
                        em7.a(i5, strC, null, x83Var, ra3Var2, 0, 4);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, (i11 & 14) | 200064 | ((i11 >> 3) & 112), 16);
        } else {
            ra3Var.U();
        }
        str3 = str2;
        i12 = i5;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xn1(z, i, lu4Var, i12, str3, x83Var, i3, i4);
        }
    }
}
