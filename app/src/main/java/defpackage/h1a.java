package defpackage;

import android.content.Context;
import android.graphics.Path;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h1a {
    public static final /* synthetic */ int a = 0;
    public static kt3 b;

    /* JADX WARN: Code duplicated, block: B:143:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:147:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:150:0x042c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0430  */
    /* JADX WARN: Code duplicated, block: B:166:0x0484  */
    /* JADX WARN: Code duplicated, block: B:171:0x04af  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:177:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:181:0x050b  */
    /* JADX WARN: Code duplicated, block: B:184:0x053f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0543  */
    public static final void a(lu4 lu4Var, int i, final hf1 hf1Var, boolean z, List list, x83 x83Var, ra3 ra3Var, int i2) {
        int i3;
        ra3 ra3Var2;
        Object obj;
        Object obj2;
        lo8 lo8Var;
        xj1 xj1Var;
        lo8 lo8Var2;
        final zf zfVar;
        Object obj3;
        boolean z2;
        boolean zH;
        Object objO;
        lu4 lu4VarM;
        boolean zH2;
        Object obj4;
        lu4 lu4Var2;
        boolean z3;
        boolean zH3;
        Object objO2;
        boolean zE;
        Object objO3;
        ra3 ra3Var3 = ra3Var;
        ra3Var3.c0(-1286269548);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var3.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var3.d(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? ra3Var3.f(hf1Var) : ra3Var3.h(hf1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var3.g(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= (32768 & i2) == 0 ? ra3Var3.f(list) : ra3Var3.h(list) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var3.h(x83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i4 = i3;
        if (ra3Var3.R(i4 & 1, (74899 & i4) != 74898)) {
            Context context = (Context) ra3Var3.j(id.b);
            i07 i07Var = jn4.a;
            long j = ((hn4) ra3Var3.j(i07Var)).a.h;
            long j2 = ((hn4) ra3Var3.j(i07Var)).a.a;
            Object objO4 = ra3Var3.O();
            lo8 lo8Var3 = wk1.a;
            if (objO4 == lo8Var3) {
                Path path = du1.a;
                context.getClass();
                zf zfVarA = bg.a();
                float fK = xq7.k(context, 2);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fK)) << 32) | (((long) Float.floatToRawIntBits(fK)) & 4294967295L);
                float fK2 = xq7.k(context, 8);
                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fK2)) << 32) | (((long) Float.floatToRawIntBits(fK2)) & 4294967295L);
                zf.c(zfVarA, new p86(0.0f, 0.0f, xq7.k(context, 11), xq7.k(context, 23), jFloatToRawIntBits2, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits2));
                ra3Var3.k0(zfVarA);
                obj = zfVarA;
            } else {
                obj = objO4;
            }
            final zf zfVar2 = (zf) obj;
            Object objO5 = ra3Var3.O();
            if (objO5 == lo8Var3) {
                Path path2 = du1.a;
                context.getClass();
                zf zfVarA2 = bg.a();
                float fK3 = xq7.k(context, 2);
                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(fK3)) << 32) | (((long) Float.floatToRawIntBits(fK3)) & 4294967295L);
                float fK4 = xq7.k(context, 8);
                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fK4)) << 32) | (((long) Float.floatToRawIntBits(fK4)) & 4294967295L);
                zf.c(zfVarA2, new p86(xq7.k(context, 12), 0.0f, xq7.k(context, 23), xq7.k(context, 23), jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits4, jFloatToRawIntBits3));
                ra3Var3.k0(zfVarA2);
                obj2 = zfVarA2;
            } else {
                obj2 = objO5;
            }
            final zf zfVar3 = (zf) obj2;
            Object objO6 = ra3Var3.O();
            Object obj5 = objO6;
            if (objO6 == lo8Var3) {
                Path path3 = du1.a;
                context.getClass();
                zf zfVarA3 = bg.a();
                float fK5 = xq7.k(context, 8);
                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fK5)) << 32) | (((long) Float.floatToRawIntBits(fK5)) & 4294967295L);
                zf.c(zfVarA3, new p86(0.0f, 0.0f, xq7.k(context, 23), xq7.k(context, 23), jFloatToRawIntBits5, jFloatToRawIntBits5, jFloatToRawIntBits5, jFloatToRawIntBits5));
                ra3Var3.k0(zfVarA3);
                obj5 = zfVarA3;
            }
            zf zfVar4 = (zf) obj5;
            Object objO7 = ra3Var3.O();
            if (objO7 == lo8Var3) {
                objO7 = pk4.a(z ? 1.0f : 0.0f);
                ra3Var3.k0(objO7);
            }
            lj ljVar = (lj) objO7;
            Object objO8 = ra3Var3.O();
            if (objO8 == lo8Var3) {
                objO8 = pk4.a(z ? 0.0f : -15.0f);
                ra3Var3.k0(objO8);
            }
            lj ljVar2 = (lj) objO8;
            String strC = p6a.c(z ? R.string.accessibility_selected : R.string.accessibility_not_selected, ra3Var3);
            int i5 = st6.a;
            lu4 lu4VarI = nt6.i(lu4Var, 48.0f);
            boolean zF = ((i4 & 112) == 32) | ra3Var3.f(strC);
            Object objO9 = ra3Var3.O();
            if (zF || objO9 == lo8Var3) {
                objO9 = new lt1(i, strC, 5);
                ra3Var3.k0(objO9);
            }
            lu4 lu4VarD = u58.d(pk6.b(lu4VarI, false, (z83) objO9), null, x83Var, 255);
            int i6 = i4 & 7168;
            boolean z4 = i6 == 2048;
            Object objO10 = ra3Var3.O();
            int i7 = 6;
            if (z4 || objO10 == lo8Var3) {
                objO10 = new ob3(new ch3(i7, z));
                ra3Var3.k0(objO10);
            }
            ob3 ob3Var = (ob3) objO10;
            lu4VarD.getClass();
            ob3Var.getClass();
            if (list != null && !list.isEmpty()) {
                lu4VarD = rk3.e(lu4VarD, list, ob3Var);
            }
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarD);
            qk1.h.getClass();
            ra3Var3.e0();
            boolean z5 = ra3Var3.S;
            e04 e04Var = u64.M0;
            if (z5) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            xj1 xj1Var2 = m7a.a0;
            t58.e(xj1Var2, ra3Var3, sn4VarD);
            xj1 xj1Var3 = m7a.Z;
            t58.e(xj1Var3, ra3Var3, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var4 = m7a.b0;
            t58.e(xj1Var4, ra3Var3, numValueOf);
            t58.d(ra3Var3);
            xj1 xj1Var5 = m7a.Y;
            t58.e(xj1Var5, ra3Var3, lu4VarD2);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var3, 0);
            int iHashCode2 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL2 = ra3Var3.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD3 = x29.d(ra3Var3, iu4Var);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, f96VarA);
            t58.e(xj1Var3, ra3Var3, qk5VarL2);
            hi0.r(iHashCode2, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var5, ra3Var3, lu4VarD3);
            lu4 lu4VarK = nt6.k(iu4Var, 24.0f, 48.0f);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var3, 0);
            int iHashCode3 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL3 = ra3Var3.l();
            lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarK);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, hh1VarA);
            t58.e(xj1Var3, ra3Var3, qk5VarL3);
            hi0.r(iHashCode3, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var5, ra3Var3, lu4VarD4);
            lu4 lu4VarI2 = nt6.i(iu4Var, 24.0f);
            int i8 = i4 & 896;
            boolean zH4 = ra3Var3.h(zfVar2) | ra3Var3.h(zfVar3) | (i8 == 256 || ((i4 & 512) != 0 && ra3Var3.h(hf1Var))) | ra3Var3.h(zfVar4);
            Object objO11 = ra3Var3.O();
            if (zH4) {
                lo8Var = lo8Var3;
            } else {
                lo8Var = lo8Var3;
                if (objO11 != lo8Var) {
                    xj1Var = xj1Var5;
                    obj3 = objO11;
                    lo8Var2 = lo8Var;
                    zfVar = zfVar4;
                }
                naa.a(lu4VarI2, (z83) obj3, ra3Var3, 6);
                lu4 lu4VarM2 = ze9.m(nt6.i(iu4Var, 24.0f), 0.0f, 1.0f, 0.0f, 0.0f, 13);
                boolean zH5 = ra3Var3.h(zfVar2) | ra3Var3.h(zfVar3);
                if (i8 != 256 || ((i4 & 512) != 0 && ra3Var3.h(hf1Var))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zH = zH5 | z2 | ra3Var3.h(zfVar);
                objO = ra3Var3.O();
                if (zH || objO == lo8Var2) {
                    final int i9 = 1;
                    z83 z83Var = new z83() { // from class: gj6
                        @Override // defpackage.z83
                        public final Object n(Object obj6) {
                            int i10 = i9;
                            mm7 mm7Var = mm7.a;
                            hf1 hf1Var2 = hf1Var;
                            switch (i10) {
                                case 0:
                                    lj2 lj2Var = (lj2) obj6;
                                    lj2Var.getClass();
                                    h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                                    break;
                                case 1:
                                    lj2 lj2Var2 = (lj2) obj6;
                                    lj2Var2.getClass();
                                    h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                                    break;
                                default:
                                    lj2 lj2Var3 = (lj2) obj6;
                                    lj2Var3.getClass();
                                    h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var3.k0(z83Var);
                    objO = z83Var;
                }
                naa.a(lu4VarM2, (z83) objO, ra3Var3, 6);
                ra3Var3.p(true);
                lu4 lu4VarK2 = nt6.k(iu4Var, 24.0f, 48.0f);
                hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var3, 0);
                int iHashCode4 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL4 = ra3Var3.l();
                lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarK2);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, hh1VarA2);
                t58.e(xj1Var3, ra3Var3, qk5VarL4);
                hi0.r(iHashCode4, ra3Var3, xj1Var4, ra3Var3);
                xj1 xj1Var6 = xj1Var;
                t58.e(xj1Var6, ra3Var3, lu4VarD5);
                lu4VarM = ze9.m(nt6.i(iu4Var, 24.0f), 1.0f, 0.0f, 0.0f, 0.0f, 14);
                zH2 = ra3Var3.h(zfVar2) | ra3Var3.h(zfVar3) | (i8 != 256 || ((i4 & 512) != 0 && ra3Var3.h(hf1Var))) | ra3Var3.h(zfVar);
                Object objO12 = ra3Var3.O();
                if (!zH2 || objO12 == lo8Var2) {
                    final int i10 = 2;
                    lu4Var2 = lu4VarM;
                    obj4 = new z83() { // from class: gj6
                        @Override // defpackage.z83
                        public final Object n(Object obj6) {
                            int i11 = i10;
                            mm7 mm7Var = mm7.a;
                            hf1 hf1Var2 = hf1Var;
                            switch (i11) {
                                case 0:
                                    lj2 lj2Var = (lj2) obj6;
                                    lj2Var.getClass();
                                    h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                                    break;
                                case 1:
                                    lj2 lj2Var2 = (lj2) obj6;
                                    lj2Var2.getClass();
                                    h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                                    break;
                                default:
                                    lj2 lj2Var3 = (lj2) obj6;
                                    lj2Var3.getClass();
                                    h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var3.k0(obj4);
                } else {
                    lu4Var2 = lu4VarM;
                    obj4 = objO12;
                }
                naa.a(lu4Var2, (z83) obj4, ra3Var3, 6);
                ra3Var3.p(true);
                ra3Var3.p(true);
                Boolean boolValueOf = Boolean.valueOf(z);
                if (i6 == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                zH3 = ra3Var3.h(ljVar2) | z3 | ra3Var3.h(ljVar);
                objO2 = ra3Var3.O();
                if (zH3 || objO2 == lo8Var2) {
                    xx1 xx1Var = new xx1(z, ljVar2, ljVar, null, 7);
                    ra3Var3.k0(xx1Var);
                    objO2 = xx1Var;
                }
                f79.c((n93) objO2, ra3Var3, boolValueOf);
                lu4 lu4VarI3 = nt6.i(ny9.d(s1a.a(iu4Var, ((Number) ljVar.e()).floatValue()), ((Number) ljVar2.e()).floatValue()), 48.0f);
                zE = ra3Var3.e(j);
                objO3 = ra3Var3.O();
                if (zE || objO3 == lo8Var2) {
                    objO3 = new v5(27, j);
                    ra3Var3.k0(objO3);
                }
                lu4 lu4VarB = d79.b(lu4VarI3, (z83) objO3);
                b30 b30Var2 = ro3.Z;
                t70 t70Var = t70.a;
                lu4 lu4VarA = t70Var.a(lu4VarB, b30Var2);
                sn4 sn4VarD2 = o70.d(b30Var, false);
                int iHashCode5 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL5 = ra3Var3.l();
                lu4 lu4VarD6 = x29.d(ra3Var3, lu4VarA);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, sn4VarD2);
                t58.e(xj1Var3, ra3Var3, qk5VarL5);
                hi0.r(iHashCode5, ra3Var3, xj1Var4, ra3Var3);
                t58.e(xj1Var6, ra3Var3, lu4VarD6);
                uq3.a(no8.e(R.drawable.ic_big_check, ra3Var3, 6), null, t70Var.a(iu4Var, b30Var2), j2, ra3Var3, 48, 0);
                ra3 ra3Var4 = ra3Var3;
                ra3Var4.p(true);
                ra3Var4.p(true);
                ra3Var2 = ra3Var4;
            }
            lo8 lo8Var4 = lo8Var;
            zfVar = zfVar4;
            final int i11 = 0;
            xj1Var = xj1Var5;
            lo8Var2 = lo8Var4;
            obj3 = new z83() { // from class: gj6
                @Override // defpackage.z83
                public final Object n(Object obj6) {
                    int i12 = i11;
                    mm7 mm7Var = mm7.a;
                    hf1 hf1Var2 = hf1Var;
                    switch (i12) {
                        case 0:
                            lj2 lj2Var = (lj2) obj6;
                            lj2Var.getClass();
                            h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                            break;
                        case 1:
                            lj2 lj2Var2 = (lj2) obj6;
                            lj2Var2.getClass();
                            h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                            break;
                        default:
                            lj2 lj2Var3 = (lj2) obj6;
                            lj2Var3.getClass();
                            h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                            break;
                    }
                    return mm7Var;
                }
            };
            ra3Var3.k0(obj3);
            naa.a(lu4VarI2, (z83) obj3, ra3Var3, 6);
            lu4 lu4VarM3 = ze9.m(nt6.i(iu4Var, 24.0f), 0.0f, 1.0f, 0.0f, 0.0f, 13);
            boolean zH6 = ra3Var3.h(zfVar2) | ra3Var3.h(zfVar3);
            if (i8 != 256) {
                z2 = true;
            } else {
                z2 = true;
            }
            zH = zH6 | z2 | ra3Var3.h(zfVar);
            objO = ra3Var3.O();
            if (zH) {
                final int i12 = 1;
                z83 z83Var2 = new z83() { // from class: gj6
                    @Override // defpackage.z83
                    public final Object n(Object obj6) {
                        int i13 = i12;
                        mm7 mm7Var = mm7.a;
                        hf1 hf1Var2 = hf1Var;
                        switch (i13) {
                            case 0:
                                lj2 lj2Var = (lj2) obj6;
                                lj2Var.getClass();
                                h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                                break;
                            case 1:
                                lj2 lj2Var2 = (lj2) obj6;
                                lj2Var2.getClass();
                                h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                                break;
                            default:
                                lj2 lj2Var3 = (lj2) obj6;
                                lj2Var3.getClass();
                                h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var3.k0(z83Var2);
                objO = z83Var2;
            } else {
                final int i13 = 1;
                z83 z83Var3 = new z83() { // from class: gj6
                    @Override // defpackage.z83
                    public final Object n(Object obj6) {
                        int i14 = i13;
                        mm7 mm7Var = mm7.a;
                        hf1 hf1Var2 = hf1Var;
                        switch (i14) {
                            case 0:
                                lj2 lj2Var = (lj2) obj6;
                                lj2Var.getClass();
                                h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                                break;
                            case 1:
                                lj2 lj2Var2 = (lj2) obj6;
                                lj2Var2.getClass();
                                h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                                break;
                            default:
                                lj2 lj2Var3 = (lj2) obj6;
                                lj2Var3.getClass();
                                h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var3.k0(z83Var3);
                objO = z83Var3;
            }
            naa.a(lu4VarM3, (z83) objO, ra3Var3, 6);
            ra3Var3.p(true);
            lu4 lu4VarK3 = nt6.k(iu4Var, 24.0f, 48.0f);
            hh1 hh1VarA3 = gh1.a(jsVar, z20Var, ra3Var3, 0);
            int iHashCode6 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL6 = ra3Var3.l();
            lu4 lu4VarD7 = x29.d(ra3Var3, lu4VarK3);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, hh1VarA3);
            t58.e(xj1Var3, ra3Var3, qk5VarL6);
            hi0.r(iHashCode6, ra3Var3, xj1Var4, ra3Var3);
            xj1 xj1Var7 = xj1Var;
            t58.e(xj1Var7, ra3Var3, lu4VarD7);
            lu4VarM = ze9.m(nt6.i(iu4Var, 24.0f), 1.0f, 0.0f, 0.0f, 0.0f, 14);
            zH2 = ra3Var3.h(zfVar2) | ra3Var3.h(zfVar3) | (i8 != 256 || ((i4 & 512) != 0 && ra3Var3.h(hf1Var))) | ra3Var3.h(zfVar);
            Object objO13 = ra3Var3.O();
            if (zH2) {
                final int i14 = 2;
                lu4Var2 = lu4VarM;
                obj4 = new z83() { // from class: gj6
                    @Override // defpackage.z83
                    public final Object n(Object obj6) {
                        int i15 = i14;
                        mm7 mm7Var = mm7.a;
                        hf1 hf1Var2 = hf1Var;
                        switch (i15) {
                            case 0:
                                lj2 lj2Var = (lj2) obj6;
                                lj2Var.getClass();
                                h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                                break;
                            case 1:
                                lj2 lj2Var2 = (lj2) obj6;
                                lj2Var2.getClass();
                                h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                                break;
                            default:
                                lj2 lj2Var3 = (lj2) obj6;
                                lj2Var3.getClass();
                                h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var3.k0(obj4);
            } else {
                final int i15 = 2;
                lu4Var2 = lu4VarM;
                obj4 = new z83() { // from class: gj6
                    @Override // defpackage.z83
                    public final Object n(Object obj6) {
                        int i16 = i15;
                        mm7 mm7Var = mm7.a;
                        hf1 hf1Var2 = hf1Var;
                        switch (i16) {
                            case 0:
                                lj2 lj2Var = (lj2) obj6;
                                lj2Var.getClass();
                                h1a.b(lj2Var, zfVar2, zfVar3, hf1Var2.b, hf1Var2.e, zfVar);
                                break;
                            case 1:
                                lj2 lj2Var2 = (lj2) obj6;
                                lj2Var2.getClass();
                                h1a.b(lj2Var2, zfVar2, zfVar3, hf1Var2.d, hf1Var2.g, zfVar);
                                break;
                            default:
                                lj2 lj2Var3 = (lj2) obj6;
                                lj2Var3.getClass();
                                h1a.b(lj2Var3, zfVar2, zfVar3, hf1Var2.c, hf1Var2.f, zfVar);
                                break;
                        }
                        return mm7Var;
                    }
                };
                ra3Var3.k0(obj4);
            }
            naa.a(lu4Var2, (z83) obj4, ra3Var3, 6);
            ra3Var3.p(true);
            ra3Var3.p(true);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            if (i6 == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            zH3 = ra3Var3.h(ljVar2) | z3 | ra3Var3.h(ljVar);
            objO2 = ra3Var3.O();
            if (zH3) {
                xx1 xx1Var2 = new xx1(z, ljVar2, ljVar, null, 7);
                ra3Var3.k0(xx1Var2);
                objO2 = xx1Var2;
            } else {
                xx1 xx1Var3 = new xx1(z, ljVar2, ljVar, null, 7);
                ra3Var3.k0(xx1Var3);
                objO2 = xx1Var3;
            }
            f79.c((n93) objO2, ra3Var3, boolValueOf2);
            lu4 lu4VarI4 = nt6.i(ny9.d(s1a.a(iu4Var, ((Number) ljVar.e()).floatValue()), ((Number) ljVar2.e()).floatValue()), 48.0f);
            zE = ra3Var3.e(j);
            objO3 = ra3Var3.O();
            if (zE) {
                objO3 = new v5(27, j);
                ra3Var3.k0(objO3);
            } else {
                objO3 = new v5(27, j);
                ra3Var3.k0(objO3);
            }
            lu4 lu4VarB2 = d79.b(lu4VarI4, (z83) objO3);
            b30 b30Var3 = ro3.Z;
            t70 t70Var2 = t70.a;
            lu4 lu4VarA2 = t70Var2.a(lu4VarB2, b30Var3);
            sn4 sn4VarD3 = o70.d(b30Var, false);
            int iHashCode7 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL7 = ra3Var3.l();
            lu4 lu4VarD8 = x29.d(ra3Var3, lu4VarA2);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var2, ra3Var3, sn4VarD3);
            t58.e(xj1Var3, ra3Var3, qk5VarL7);
            hi0.r(iHashCode7, ra3Var3, xj1Var4, ra3Var3);
            t58.e(xj1Var7, ra3Var3, lu4VarD8);
            uq3.a(no8.e(R.drawable.ic_big_check, ra3Var3, 6), null, t70Var2.a(iu4Var, b30Var3), j2, ra3Var3, 48, 0);
            ra3 ra3Var5 = ra3Var3;
            ra3Var5.p(true);
            ra3Var5.p(true);
            ra3Var2 = ra3Var5;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ur1(lu4Var, i, hf1Var, z, list, x83Var, i2);
        }
    }

    public static final void b(lj2 lj2Var, zf zfVar, zf zfVar2, int i, Integer num, zf zfVar3) {
        if (num == null) {
            lj2.G0(lj2Var, zfVar3, hw4.b(i), 0.0f, null, 60);
        } else {
            lj2.G0(lj2Var, zfVar, hw4.b(i), 0.0f, null, 60);
            lj2.G0(lj2Var, zfVar2, hw4.b(num.intValue()), 0.0f, null, 60);
        }
    }

    public static final void c(final long j, final boolean z, long j2, final z83 z83Var, ra3 ra3Var, final int i, final int i2) {
        long j3;
        final long j4;
        Set set;
        int i3;
        final z83 z83Var2;
        oy4 oy4Var;
        int i4;
        oy4 oy4Var2;
        int i5;
        boolean z2;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-612522517);
        int i6 = (ra3Var2.e(j) ? 32 : 16) | i;
        if ((i & 384) == 0) {
            i6 |= ra3Var2.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                j3 = j2;
                int i7 = ra3Var2.e(j3) ? 2048 : 1024;
                i6 |= i7;
            } else {
                j3 = j2;
            }
            i6 |= i7;
        } else {
            j3 = j2;
        }
        int i8 = i6 | (ra3Var2.h(z83Var) ? 16384 : 8192);
        if (ra3Var2.R(i8 & 1, (i8 & 9363) != 9362)) {
            ra3Var2.W();
            if ((i & 1) != 0 && !ra3Var2.A()) {
                ra3Var2.U();
                if ((i2 & 8) != 0) {
                    i8 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                g77 g77Var = k21.h1;
                j3 = v90.a().u;
                i8 &= -7169;
            }
            ra3Var2.q();
            final dt7 dt7Var = (dt7) ra3Var2.j(xq7.f);
            final Context context = (Context) ra3Var2.j(id.b);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = f79.j(ra3Var2);
                ra3Var2.k0(objO);
            }
            final gr1 gr1Var = (gr1) objO;
            pg1 pg1Var = (pg1) ra3Var2.j(xq7.a);
            List list = pg1Var.a;
            List list2 = pg1Var.b;
            boolean zF = ra3Var2.f(list) | ra3Var2.f(list2);
            Object objO2 = ra3Var2.O();
            if (zF || objO2 == lo8Var) {
                objO2 = df1.U(list, list2);
                ra3Var2.k0(objO2);
            }
            final List list3 = (List) objO2;
            final long jB = jh5.b(ra3Var2);
            final q05 q05Var = (q05) ra3Var2.j(af4.a);
            final boolean zBooleanValue = ((Boolean) ra3Var2.j(dj6.b)).booleanValue();
            ch5 ch5VarH = dj6.h(R.string.add_player_default_colors, 48, 0, ra3Var2);
            final uj6 uj6Var = (uj6) ch5VarH.U;
            z83 z83Var3 = (z83) ch5VarH.V;
            boolean zF2 = ra3Var2.f(list2);
            Object objO3 = ra3Var2.O();
            if (zF2 || objO3 == lo8Var) {
                ArrayList arrayList = new ArrayList(ye1.r(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((hf1) it.next()).a));
                }
                objO3 = df1.r0(arrayList);
                ra3Var2.k0(objO3);
            }
            Set set2 = (Set) objO3;
            Object[] objArr = new Object[0];
            Object objO4 = ra3Var2.O();
            if (objO4 == lo8Var) {
                objO4 = new ba5(28);
                ra3Var2.k0(objO4);
            }
            oy4 oy4Var3 = (oy4) iw9.c(objArr, (x83) objO4, ra3Var2, 48);
            Object objO5 = ra3Var2.O();
            if (objO5 == lo8Var) {
                objO5 = a5a.k(set2);
                ra3Var2.k0(objO5);
            }
            oy4 oy4Var4 = (oy4) objO5;
            int i9 = 57344 & i8;
            boolean zH = (i9 == 16384) | ra3Var2.h(set2) | ra3Var2.f(oy4Var3);
            Object objO6 = ra3Var2.O();
            if (zH || objO6 == lo8Var) {
                set = set2;
                i3 = i9;
                q5 q5Var = new q5(set, oy4Var4, oy4Var3, z83Var, null, 9);
                z83Var2 = z83Var;
                ra3Var2.k0(q5Var);
                objO6 = q5Var;
            } else {
                i3 = i9;
                set = set2;
                z83Var2 = z83Var;
            }
            f79.c((n93) objO6, ra3Var2, set);
            Iterator it2 = list3.iterator();
            int i10 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    i10 = -1;
                    break;
                } else if (((hf1) it2.next()).a == j) {
                    break;
                } else {
                    i10++;
                }
            }
            int i11 = i10;
            boolean zF3 = ra3Var2.f(list3);
            Object objO7 = ra3Var2.O();
            if (zF3 || objO7 == lo8Var) {
                ArrayList arrayList2 = new ArrayList(ye1.r(list3, 10));
                Iterator it3 = list3.iterator();
                int i12 = 0;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    int i13 = i12 + 1;
                    if (i12 < 0) {
                        qz8.q();
                        throw null;
                    }
                    hf1 hf1Var = (hf1) next;
                    Iterator it4 = it3;
                    if (i12 == list.size()) {
                        oy4Var2 = oy4Var3;
                        i5 = i11;
                    } else {
                        if (i12 > 0) {
                            hf1 hf1Var2 = (hf1) list3.get(i12);
                            hf1Var2.getClass();
                            oy4Var2 = oy4Var3;
                            i5 = i11;
                            sh5 sh5VarD = a99.d(hf1Var2.a);
                            hf1 hf1Var3 = (hf1) list3.get(i12 - 1);
                            hf1Var3.getClass();
                            if (sh5VarD != a99.d(hf1Var3.a)) {
                            }
                            arrayList2.add(new ih5(j33.n(hf1Var.a, "t_"), z2, Integer.valueOf(i12), 4));
                            it3 = it4;
                            i12 = i13;
                            oy4Var3 = oy4Var2;
                            i11 = i5;
                        } else {
                            oy4Var2 = oy4Var3;
                            i5 = i11;
                        }
                        z2 = false;
                        arrayList2.add(new ih5(j33.n(hf1Var.a, "t_"), z2, Integer.valueOf(i12), 4));
                        it3 = it4;
                        i12 = i13;
                        oy4Var3 = oy4Var2;
                        i11 = i5;
                    }
                    z2 = true;
                    arrayList2.add(new ih5(j33.n(hf1Var.a, "t_"), z2, Integer.valueOf(i12), 4));
                    it3 = it4;
                    i12 = i13;
                    oy4Var3 = oy4Var2;
                    i11 = i5;
                }
                oy4Var = oy4Var3;
                i4 = i11;
                objO7 = df1.V(arrayList2, new ih5("plus", false, null, 8));
                ra3Var2.k0(objO7);
            } else {
                oy4Var = oy4Var3;
                i4 = i11;
            }
            final List list4 = (List) objO7;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarP = nt6.p(nt6.c(iu4Var, 1.0f), 3);
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4VarP);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            int i14 = uj6Var.U;
            boolean zF4 = ra3Var2.f(z83Var3) | ra3Var2.d(uj6Var.ordinal());
            Object objO8 = ra3Var2.O();
            if (zF4 || objO8 == lo8Var) {
                objO8 = new fh6(z83Var3, uj6Var, 3);
                ra3Var2.k0(objO8);
            }
            vf7 vf7Var = new vf7(true, i14, (x83) objO8, true);
            boolean z3 = z && j != j3;
            boolean z4 = ((((i8 & 7168) ^ 3072) > 2048 && ra3Var2.e(j3)) || (i8 & 3072) == 2048) | (i3 == 16384);
            Object objO9 = ra3Var2.O();
            if (z4 || objO9 == lo8Var) {
                objO9 = new j61(z83Var2, j3, 1);
                ra3Var2.k0(objO9);
            }
            wf7.a(lu4VarM, R.string.add_player_default_colors, qz8.l(vf7Var, new vf7(z3, R.string.edit_screen_btn_reset, (x83) objO9, false)), (j3 == 0 && j == 0) ? null : Integer.valueOf(a99.d(j).U), null, ra3Var2, 0, 16);
            final oy4 oy4Var5 = oy4Var;
            final int i15 = i4;
            ra3Var2 = ra3Var;
            j49.a(null, i29.c(1391852310, new n93() { // from class: hj6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var3 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        Object objO10 = ra3Var3.O();
                        if (objO10 == wk1.a) {
                            objO10 = new ri6(2);
                            ra3Var3.k0(objO10);
                        }
                        z83 z83Var4 = (z83) objO10;
                        b30 b30Var = ro3.V;
                        final List list5 = list4;
                        final long j5 = jB;
                        final int i16 = i15;
                        final List list6 = list3;
                        final z83 z83Var5 = z83Var2;
                        final long j6 = j;
                        final q05 q05Var2 = q05Var;
                        final boolean z5 = zBooleanValue;
                        final oy4 oy4Var6 = oy4Var5;
                        final gr1 gr1Var2 = gr1Var;
                        final Context context2 = context;
                        final dt7 dt7Var2 = dt7Var;
                        ln4.b(uj6Var, null, z83Var4, b30Var, "threeColorsViewMode", null, i29.c(450923417, new p93() { // from class: jj6
                            @Override // defpackage.p93
                            public final Object s(Object obj3, Object obj4, Object obj5, Object obj6) {
                                xj1 xj1Var = m7a.Y;
                                xj1 xj1Var2 = m7a.b0;
                                xj1 xj1Var3 = m7a.Z;
                                xj1 xj1Var4 = m7a.a0;
                                uj6 uj6Var2 = (uj6) obj4;
                                ra3 ra3Var4 = (ra3) obj5;
                                int iIntValue2 = ((Integer) obj6).intValue();
                                b30 b30Var2 = ro3.V;
                                ((lk) obj3).getClass();
                                uj6Var2.getClass();
                                if ((iIntValue2 & 48) == 0) {
                                    iIntValue2 |= ra3Var4.d(uj6Var2.ordinal()) ? 32 : 16;
                                }
                                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                                    int iOrdinal = uj6Var2.ordinal();
                                    iu4 iu4Var2 = iu4.b;
                                    final List list7 = list5;
                                    final long j7 = j5;
                                    final List list8 = list6;
                                    final z83 z83Var6 = z83Var5;
                                    final long j8 = j6;
                                    final q05 q05Var3 = q05Var2;
                                    final boolean z6 = z5;
                                    final oy4 oy4Var7 = oy4Var6;
                                    final gr1 gr1Var3 = gr1Var2;
                                    final Context context3 = context2;
                                    final dt7 dt7Var3 = dt7Var2;
                                    lo8 lo8Var2 = wk1.a;
                                    e04 e04Var = u64.M0;
                                    if (iOrdinal == 0) {
                                        ra3Var4.a0(-454269440);
                                        lu4 lu4VarE = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                        sn4 sn4VarD = o70.d(b30Var2, false);
                                        int iHashCode2 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL2 = ra3Var4.l();
                                        lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarE);
                                        qk1.h.getClass();
                                        ra3Var4.e0();
                                        if (ra3Var4.S) {
                                            ra3Var4.k(e04Var);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        t58.e(xj1Var4, ra3Var4, sn4VarD);
                                        t58.e(xj1Var3, ra3Var4, qk5VarL2);
                                        hi0.r(iHashCode2, ra3Var4, xj1Var2, ra3Var4);
                                        t58.e(xj1Var, ra3Var4, lu4VarD2);
                                        xz2 xz2Var = nt6.c;
                                        a30 a30Var = ro3.f0;
                                        boolean zH2 = ra3Var4.h(list8) | ra3Var4.h(list7) | ra3Var4.e(j7) | ra3Var4.g(z6) | ra3Var4.h(q05Var3) | ra3Var4.f(oy4Var7) | ra3Var4.e(j8) | ra3Var4.h(gr1Var3) | ra3Var4.h(context3) | ra3Var4.h(dt7Var3) | ra3Var4.f(z83Var6);
                                        Object objO11 = ra3Var4.O();
                                        if (zH2 || objO11 == lo8Var2) {
                                            objO11 = new z83() { // from class: ej6
                                                @Override // defpackage.z83
                                                public final Object n(Object obj7) {
                                                    j94 j94Var = (j94) obj7;
                                                    j94Var.getClass();
                                                    fb6 fb6Var = new fb6(29, (byte) 0);
                                                    List list9 = list8;
                                                    int size = list9.size();
                                                    ei6 ei6Var = new ei6(1, fb6Var, list9);
                                                    j5 j5Var = new j5(22, list9);
                                                    List list10 = list7;
                                                    long j9 = j7;
                                                    long j10 = j8;
                                                    q05 q05Var4 = q05Var3;
                                                    boolean z7 = z6;
                                                    oy4 oy4Var8 = oy4Var7;
                                                    j94Var.h(size, ei6Var, j5Var, new ij1(2039820996, true, new lj6(list9, list10, j9, j10, q05Var4, z7, oy4Var8, gr1Var3, context3, dt7Var3, z83Var6, list9)));
                                                    j94.g(j94Var, "plus", new ij1(650672758, true, new uh6(1, j10, oy4Var8, q05Var4, z7)), 2);
                                                    return mm7.a;
                                                }
                                            };
                                            ra3Var4.k0(objO11);
                                        }
                                        s8a.b(xz2Var, null, null, null, a30Var, null, false, null, (z83) objO11, ra3Var4, 196614, 478);
                                        ra3Var4.p(true);
                                        ra3Var4.p(false);
                                    } else if (iOrdinal == 1) {
                                        ra3Var4.a0(-454289617);
                                        lu4 lu4VarE2 = nt6.e(nt6.c(iu4Var2, 1.0f), st6.b);
                                        sn4 sn4VarD2 = o70.d(b30Var2, false);
                                        int iHashCode3 = Long.hashCode(ra3Var4.T);
                                        qk5 qk5VarL3 = ra3Var4.l();
                                        lu4 lu4VarD3 = x29.d(ra3Var4, lu4VarE2);
                                        qk1.h.getClass();
                                        ra3Var4.e0();
                                        if (ra3Var4.S) {
                                            ra3Var4.k(e04Var);
                                        } else {
                                            ra3Var4.n0();
                                        }
                                        t58.e(xj1Var4, ra3Var4, sn4VarD2);
                                        t58.e(xj1Var3, ra3Var4, qk5VarL3);
                                        hi0.r(iHashCode3, ra3Var4, xj1Var2, ra3Var4);
                                        t58.e(xj1Var, ra3Var4, lu4VarD3);
                                        boolean zH3 = ra3Var4.h(list8) | ra3Var4.f(z83Var6);
                                        Object objO12 = ra3Var4.O();
                                        if (zH3 || objO12 == lo8Var2) {
                                            objO12 = new or0(list8, z83Var6, 6);
                                            ra3Var4.k0(objO12);
                                        }
                                        final int i17 = 0;
                                        nh5.b(list7, i16, j7, (z83) objO12, i29.c(1079100214, new o93() { // from class: kj6
                                            @Override // defpackage.o93
                                            public final Object h(Object obj7, Object obj8, Object obj9) {
                                                int i18 = i17;
                                                mm7 mm7Var = mm7.a;
                                                switch (i18) {
                                                    case 0:
                                                        Integer num = (Integer) obj7;
                                                        int iIntValue3 = num.intValue();
                                                        ra3 ra3Var5 = (ra3) obj8;
                                                        int iIntValue4 = ((Integer) obj9).intValue();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ra3Var5.d(iIntValue3) ? 4 : 2;
                                                        }
                                                        if (!ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            ra3Var5.U();
                                                        } else {
                                                            h1a.d(j8, q05Var3, z6, oy4Var7, gr1Var3, context3, dt7Var3, z83Var6, list8, num, null, ra3Var5, iIntValue4 & 14, 2);
                                                        }
                                                        break;
                                                    default:
                                                        ih5 ih5Var = (ih5) obj7;
                                                        ra3 ra3Var6 = (ra3) obj8;
                                                        int iIntValue5 = ((Integer) obj9).intValue();
                                                        ih5Var.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= (iIntValue5 & 8) == 0 ? ra3Var6.f(ih5Var) : ra3Var6.h(ih5Var) ? 4 : 2;
                                                        }
                                                        if (!ra3Var6.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            ra3Var6.U();
                                                        } else {
                                                            h1a.d(j8, q05Var3, z6, oy4Var7, gr1Var3, context3, dt7Var3, z83Var6, list8, (Integer) ih5Var.d, null, ra3Var6, 0, 2);
                                                        }
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, ra3Var4), ra3Var4, 24576);
                                        ra3Var4.p(true);
                                        ra3Var4.p(false);
                                    } else {
                                        if (iOrdinal != 2) {
                                            throw j33.c(-454290130, ra3Var4, false);
                                        }
                                        ra3Var4.a0(-454274525);
                                        final int i18 = 1;
                                        nh5.c(list7, j7, i29.c(-107448851, new o93() { // from class: kj6
                                            @Override // defpackage.o93
                                            public final Object h(Object obj7, Object obj8, Object obj9) {
                                                int i19 = i18;
                                                mm7 mm7Var = mm7.a;
                                                switch (i19) {
                                                    case 0:
                                                        Integer num = (Integer) obj7;
                                                        int iIntValue3 = num.intValue();
                                                        ra3 ra3Var5 = (ra3) obj8;
                                                        int iIntValue4 = ((Integer) obj9).intValue();
                                                        if ((iIntValue4 & 6) == 0) {
                                                            iIntValue4 |= ra3Var5.d(iIntValue3) ? 4 : 2;
                                                        }
                                                        if (!ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                                                            ra3Var5.U();
                                                        } else {
                                                            h1a.d(j8, q05Var3, z6, oy4Var7, gr1Var3, context3, dt7Var3, z83Var6, list8, num, null, ra3Var5, iIntValue4 & 14, 2);
                                                        }
                                                        break;
                                                    default:
                                                        ih5 ih5Var = (ih5) obj7;
                                                        ra3 ra3Var6 = (ra3) obj8;
                                                        int iIntValue5 = ((Integer) obj9).intValue();
                                                        ih5Var.getClass();
                                                        if ((iIntValue5 & 6) == 0) {
                                                            iIntValue5 |= (iIntValue5 & 8) == 0 ? ra3Var6.f(ih5Var) : ra3Var6.h(ih5Var) ? 4 : 2;
                                                        }
                                                        if (!ra3Var6.R(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                                                            ra3Var6.U();
                                                        } else {
                                                            h1a.d(j8, q05Var3, z6, oy4Var7, gr1Var3, context3, dt7Var3, z83Var6, list8, (Integer) ih5Var.d, null, ra3Var6, 0, 2);
                                                        }
                                                        break;
                                                }
                                                return mm7Var;
                                            }
                                        }, ra3Var4), ra3Var4, 384);
                                        ra3Var4.p(false);
                                    }
                                } else {
                                    ra3Var4.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3), ra3Var3, 1600896, 34);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var2), ra3Var2, 54);
            ra3Var2.p(true);
            j4 = j3;
        } else {
            ra3Var2.U();
            j4 = j3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ij6
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h1a.c(j, z, j4, z83Var, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void d(final long j, final q05 q05Var, final boolean z, final oy4 oy4Var, gr1 gr1Var, Context context, dt7 dt7Var, z83 z83Var, List list, Integer num, lu4 lu4Var, ra3 ra3Var, int i, int i2) {
        pd4 pd4VarB;
        ra3Var.a0(-2127396823);
        lu4 lu4Var2 = (i2 & 2) != 0 ? iu4.b : lu4Var;
        final hf1 hf1Var = num != null ? (hf1) df1.I(num.intValue(), list) : null;
        Object obj = wk1.a;
        if (hf1Var == null) {
            ra3Var.a0(-741190592);
            lu4 lu4VarQ = nt6.q(lu4Var2, 1);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarQ);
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
            boolean zH = ra3Var.h(q05Var) | ra3Var.g(z) | ra3Var.f(oy4Var) | ra3Var.e(j);
            Object objO = ra3Var.O();
            if (zH || objO == obj) {
                objO = new th6(2, j, oy4Var, q05Var, z);
                ra3Var.k0(objO);
            }
            uf9.a(z, (x83) objO, ra3Var, 0);
            uq1.s(ra3Var, true, false, false);
            return;
        }
        long j2 = hf1Var.a;
        ra3Var.a0(-740982055);
        ra3Var.p(false);
        boolean z2 = j2 >= 1000000;
        int iIntValue = num.intValue();
        boolean z3 = j2 == j;
        if (z2) {
            ra3Var.a0(-23891852);
            boolean zH2 = ra3Var.h(q05Var) | ra3Var.g(z) | ra3Var.f(oy4Var) | ra3Var.e(j) | ra3Var.h(hf1Var);
            Object objO2 = ra3Var.O();
            if (zH2 || objO2 == obj) {
                Object obj2 = new x83() { // from class: fj6
                    @Override // defpackage.x83
                    public final Object c() {
                        h1a.e(j, hf1Var.a, oy4Var, q05Var, z);
                        return mm7.a;
                    }
                };
                ra3Var.k0(obj2);
                objO2 = obj2;
            }
            x83 x83Var = (x83) objO2;
            boolean zH3 = ra3Var.h(gr1Var) | ra3Var.h(context) | ra3Var.h(hf1Var);
            Object objO3 = ra3Var.O();
            if (zH3 || objO3 == obj) {
                objO3 = new sm5(5, gr1Var, context, hf1Var);
                ra3Var.k0(objO3);
            }
            pd4VarB = u89.b(x83Var, (x83) objO3);
            ra3Var.p(false);
        } else {
            ra3Var.a0(-740107980);
            ra3Var.p(false);
            pd4VarB = null;
        }
        boolean zH4 = ra3Var.h(dt7Var) | ra3Var.f(z83Var) | ra3Var.h(hf1Var);
        Object objO4 = ra3Var.O();
        if (zH4 || objO4 == obj) {
            objO4 = new sm5(dt7Var, z83Var, hf1Var, 6);
            ra3Var.k0(objO4);
        }
        lu4 lu4Var3 = lu4Var2;
        a(lu4Var3, iIntValue, hf1Var, z3, pd4VarB, (x83) objO4, ra3Var, ((i >> 3) & 14) | ((i << 3) & 112) | 512);
        ra3Var.p(false);
    }

    public static final void e(long j, long j2, oy4 oy4Var, q05 q05Var, boolean z) {
        if (q05Var == null) {
            return;
        }
        if (!z) {
            q05.c(q05Var, "unlock_pro/");
            return;
        }
        if (j2 < 0) {
            oy4Var.setValue(Boolean.TRUE);
        }
        List list = b60.a;
        StringBuilder sbS = kq5.s(j2, "add_edit_three_color/", "/");
        sbS.append(j);
        sbS.append("/false");
        q05.c(q05Var, sbS.toString());
    }

    public static final kt3 f() {
        kt3 kt3Var = b;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.Fullscreen", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(7.0f, 14.0f);
        bj5Var.h(5.0f, 14.0f);
        bj5Var.o(5.0f);
        hi0.u(bj5Var, 5.0f, -2.0f, 7.0f, 17.0f);
        bj5Var.o(-3.0f);
        bj5Var.c();
        bj5Var.j(5.0f, 10.0f);
        bj5Var.g(2.0f);
        bj5Var.h(7.0f, 7.0f);
        bj5Var.g(3.0f);
        bj5Var.h(10.0f, 5.0f);
        j33.s(bj5Var, 5.0f, 5.0f, 5.0f);
        hi0.B(bj5Var, 17.0f, 17.0f, -3.0f, 2.0f);
        bj5Var.g(5.0f);
        bj5Var.o(-5.0f);
        bj5Var.g(-2.0f);
        bj5Var.o(3.0f);
        bj5Var.c();
        bj5Var.j(14.0f, 5.0f);
        bj5Var.o(2.0f);
        bj5Var.g(3.0f);
        bj5Var.o(3.0f);
        bj5Var.g(2.0f);
        bj5Var.h(19.0f, 5.0f);
        bj5Var.g(-5.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        b = kt3VarB;
        return kt3VarB;
    }
}
