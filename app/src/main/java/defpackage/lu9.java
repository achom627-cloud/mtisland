package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ListIterator;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class lu9 {
    public static final wa7 a = new wa7(7);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:102:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ac A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:108:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x020a  */
    /* JADX WARN: Code duplicated, block: B:112:0x020e  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0390  */
    /* JADX WARN: Code duplicated, block: B:121:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:124:0x0417  */
    /* JADX WARN: Code duplicated, block: B:127:0x042b  */
    /* JADX WARN: Code duplicated, block: B:128:0x042d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0433  */
    /* JADX WARN: Code duplicated, block: B:132:0x0435  */
    /* JADX WARN: Code duplicated, block: B:135:0x043d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x0442  */
    /* JADX WARN: Code duplicated, block: B:141:0x047f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0485  */
    /* JADX WARN: Code duplicated, block: B:145:0x0498  */
    /* JADX WARN: Code duplicated, block: B:146:0x049a  */
    /* JADX WARN: Code duplicated, block: B:149:0x04a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:155:0x04c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:90:0x0152  */
    /* JADX WARN: Code duplicated, block: B:91:0x0155  */
    /* JADX WARN: Code duplicated, block: B:94:0x0189  */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Code duplicated, block: B:98:0x019b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r14v24 */
    public static final void a(lu4 lu4Var, rv2 rv2Var, Boolean bool, boolean z, z83 z83Var, z83 z83Var2, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        float f;
        int i3;
        Object objO;
        Object obj;
        boolean z2;
        int i4;
        boolean z3;
        boolean z4;
        Object objO2;
        boolean z5;
        x83 x83Var;
        boolean z6;
        long j;
        dt7 dt7Var;
        Object objO3;
        int i5;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO4;
        boolean z10;
        boolean zH;
        Object objO5;
        ?? r14;
        boolean zH2;
        Object objO6;
        ra3 ra3Var3 = ra3Var;
        lu4Var.getClass();
        rv2Var.getClass();
        z83Var.getClass();
        z83Var2.getClass();
        ra3Var3.c0(921945010);
        if ((i & 6) == 0) {
            i2 = (ra3Var3.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var3.d(rv2Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var3.f(bool) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var3.g(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var3.h(z83Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var3.h(z83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var3.R(i2 & 1, (74899 & i2) != 74898)) {
            mo6 mo6Var = sq1.Y.U;
            int iC = sv2.c(rv2Var);
            int iD = sv2.d(rv2Var);
            int iOrdinal = rv2Var.ordinal();
            int i6 = R.string.notification_charging_description;
            switch (iOrdinal) {
                case 0:
                case 1:
                    int i7 = i6;
                    boolean zBooleanValue = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB = sv2.b(rv2Var, false, zBooleanValue);
                    long jB2 = sv2.b(rv2Var, true, zBooleanValue);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4 || objO2 == obj) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM = ze9.m(r48.d(u58.a(lu4VarC, nx4Var, v76VarA, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL = ra3Var.l();
                    lu4 lu4VarD = x29.d(ra3Var, lu4VarM);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var = m7a.a0;
                    t58.e(xj1Var, ra3Var, f96VarA);
                    xj1 xj1Var2 = m7a.Z;
                    t58.e(xj1Var2, ra3Var, qk5VarL);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    xj1 xj1Var3 = m7a.b0;
                    t58.e(xj1Var3, ra3Var, numValueOf);
                    t58.d(ra3Var);
                    xj1 xj1Var4 = m7a.Y;
                    t58.e(xj1Var4, ra3Var, lu4VarD);
                    float fFloatValue = ((Number) qz6VarB.getValue()).floatValue();
                    iu4 iu4Var = iu4.b;
                    s4a.b(s1a.a(iu4Var, fFloatValue), jB, jB2, iC, ra3Var, 0);
                    lu4 lu4VarC2 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB.getValue()).floatValue()), true);
                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode2 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL2 = ra3Var.l();
                    lu4 lu4VarD2 = x29.d(ra3Var, lu4VarC2);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, hh1VarA);
                    t58.e(xj1Var2, ra3Var, qk5VarL2);
                    hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD2);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i7, ra3Var), nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB2 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar = m7a.h0;
                    long j2 = ((ef1) qz6VarB2.getValue()).a;
                    int i8 = st6.a;
                    m7aVar.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j2, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB = nt6.b(iu4Var, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var2 = (nx4) objO3;
                    boolean zH3 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11 = zH3 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z11;
                    objO4 = ra3Var.O();
                    if (z9 || objO4 == obj) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK = ze9.k(u58.a(lu4VarB, nx4Var2, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD = o70.d(ro3.Z, false);
                    int iHashCode3 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL3 = ra3Var.l();
                    lu4 lu4VarD3 = x29.d(ra3Var, lu4VarK);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var, ra3Var, sn4VarD);
                    t58.e(xj1Var2, ra3Var, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                    t58.e(xj1Var4, ra3Var, lu4VarD3);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (!zH || objO5 == obj) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                    }
                    z83 z83Var3 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2 || objO6 == obj) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var3, x79.k(iu4Var, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var4 = ra3Var;
                    ra3Var4.p(r14);
                    ra3Var4.p(r14);
                    ra3Var2 = ra3Var4;
                    break;
                case 2:
                    i6 = R.string.notification_headphones_description;
                    int i9 = i6;
                    boolean zBooleanValue2 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB3 = sv2.b(rv2Var, false, zBooleanValue2);
                    long jB4 = sv2.b(rv2Var, true, zBooleanValue2);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB3 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC3 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA2 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var3 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM2 = ze9.m(r48.d(u58.a(lu4VarC3, nx4Var3, v76VarA2, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA2 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode4 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL4 = ra3Var.l();
                    lu4 lu4VarD4 = x29.d(ra3Var, lu4VarM2);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var5 = m7a.a0;
                    t58.e(xj1Var5, ra3Var, f96VarA2);
                    xj1 xj1Var6 = m7a.Z;
                    t58.e(xj1Var6, ra3Var, qk5VarL4);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    xj1 xj1Var7 = m7a.b0;
                    t58.e(xj1Var7, ra3Var, numValueOf2);
                    t58.d(ra3Var);
                    xj1 xj1Var8 = m7a.Y;
                    t58.e(xj1Var8, ra3Var, lu4VarD4);
                    float fFloatValue2 = ((Number) qz6VarB3.getValue()).floatValue();
                    iu4 iu4Var2 = iu4.b;
                    s4a.b(s1a.a(iu4Var2, fFloatValue2), jB3, jB4, iC, ra3Var, 0);
                    lu4 lu4VarC4 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var2, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB3.getValue()).floatValue()), true);
                    hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode5 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL5 = ra3Var.l();
                    lu4 lu4VarD5 = x29.d(ra3Var, lu4VarC4);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var5, ra3Var, hh1VarA2);
                    t58.e(xj1Var6, ra3Var, qk5VarL5);
                    hi0.r(iHashCode5, ra3Var, xj1Var7, ra3Var);
                    t58.e(xj1Var8, ra3Var, lu4VarD5);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var2, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i9, ra3Var), nt6.p(ze9.m(iu4Var2, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var2, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB4 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar2 = m7a.h0;
                    long j3 = ((ef1) qz6VarB4.getValue()).a;
                    int i10 = st6.a;
                    m7aVar2.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var2, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j3, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB2 = nt6.b(iu4Var2, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var4 = (nx4) objO3;
                    boolean zH4 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z12 = zH4 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z12;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK2 = ze9.k(u58.a(lu4VarB2, nx4Var4, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD2 = o70.d(ro3.Z, false);
                    int iHashCode6 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL6 = ra3Var.l();
                    lu4 lu4VarD6 = x29.d(ra3Var, lu4VarK2);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var5, ra3Var, sn4VarD2);
                    t58.e(xj1Var6, ra3Var, qk5VarL6);
                    hi0.r(iHashCode6, ra3Var, xj1Var7, ra3Var);
                    t58.e(xj1Var8, ra3Var, lu4VarD6);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var4 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var4, x79.k(iu4Var2, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var5 = ra3Var;
                    ra3Var5.p(r14);
                    ra3Var5.p(r14);
                    ra3Var2 = ra3Var5;
                    break;
                case 3:
                    i6 = R.string.notification_low_battery_description;
                    int i11 = i6;
                    boolean zBooleanValue3 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB5 = sv2.b(rv2Var, false, zBooleanValue3);
                    long jB6 = sv2.b(rv2Var, true, zBooleanValue3);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB5 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC5 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA3 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var5 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM3 = ze9.m(r48.d(u58.a(lu4VarC5, nx4Var5, v76VarA3, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA3 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode7 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL7 = ra3Var.l();
                    lu4 lu4VarD7 = x29.d(ra3Var, lu4VarM3);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var9 = m7a.a0;
                    t58.e(xj1Var9, ra3Var, f96VarA3);
                    xj1 xj1Var10 = m7a.Z;
                    t58.e(xj1Var10, ra3Var, qk5VarL7);
                    Integer numValueOf3 = Integer.valueOf(iHashCode7);
                    xj1 xj1Var11 = m7a.b0;
                    t58.e(xj1Var11, ra3Var, numValueOf3);
                    t58.d(ra3Var);
                    xj1 xj1Var12 = m7a.Y;
                    t58.e(xj1Var12, ra3Var, lu4VarD7);
                    float fFloatValue3 = ((Number) qz6VarB5.getValue()).floatValue();
                    iu4 iu4Var3 = iu4.b;
                    s4a.b(s1a.a(iu4Var3, fFloatValue3), jB5, jB6, iC, ra3Var, 0);
                    lu4 lu4VarC6 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var3, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB5.getValue()).floatValue()), true);
                    hh1 hh1VarA3 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode8 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL8 = ra3Var.l();
                    lu4 lu4VarD8 = x29.d(ra3Var, lu4VarC6);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var9, ra3Var, hh1VarA3);
                    t58.e(xj1Var10, ra3Var, qk5VarL8);
                    hi0.r(iHashCode8, ra3Var, xj1Var11, ra3Var);
                    t58.e(xj1Var12, ra3Var, lu4VarD8);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var3, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11, ra3Var), nt6.p(ze9.m(iu4Var3, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var3, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB6 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar3 = m7a.h0;
                    long j4 = ((ef1) qz6VarB6.getValue()).a;
                    int i12 = st6.a;
                    m7aVar3.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var3, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j4, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB3 = nt6.b(iu4Var3, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var6 = (nx4) objO3;
                    boolean zH5 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z13 = zH5 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z13;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK3 = ze9.k(u58.a(lu4VarB3, nx4Var6, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD3 = o70.d(ro3.Z, false);
                    int iHashCode9 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL9 = ra3Var.l();
                    lu4 lu4VarD9 = x29.d(ra3Var, lu4VarK3);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var9, ra3Var, sn4VarD3);
                    t58.e(xj1Var10, ra3Var, qk5VarL9);
                    hi0.r(iHashCode9, ra3Var, xj1Var11, ra3Var);
                    t58.e(xj1Var12, ra3Var, lu4VarD9);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var5 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var5, x79.k(iu4Var3, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var6 = ra3Var;
                    ra3Var6.p(r14);
                    ra3Var6.p(r14);
                    ra3Var2 = ra3Var6;
                    break;
                case 4:
                    i6 = R.string.notification_wifi_description;
                    int i13 = i6;
                    boolean zBooleanValue4 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB7 = sv2.b(rv2Var, false, zBooleanValue4);
                    long jB8 = sv2.b(rv2Var, true, zBooleanValue4);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB7 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC7 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA4 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var7 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM4 = ze9.m(r48.d(u58.a(lu4VarC7, nx4Var7, v76VarA4, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA4 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode10 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL10 = ra3Var.l();
                    lu4 lu4VarD10 = x29.d(ra3Var, lu4VarM4);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var13 = m7a.a0;
                    t58.e(xj1Var13, ra3Var, f96VarA4);
                    xj1 xj1Var14 = m7a.Z;
                    t58.e(xj1Var14, ra3Var, qk5VarL10);
                    Integer numValueOf4 = Integer.valueOf(iHashCode10);
                    xj1 xj1Var15 = m7a.b0;
                    t58.e(xj1Var15, ra3Var, numValueOf4);
                    t58.d(ra3Var);
                    xj1 xj1Var16 = m7a.Y;
                    t58.e(xj1Var16, ra3Var, lu4VarD10);
                    float fFloatValue4 = ((Number) qz6VarB7.getValue()).floatValue();
                    iu4 iu4Var4 = iu4.b;
                    s4a.b(s1a.a(iu4Var4, fFloatValue4), jB7, jB8, iC, ra3Var, 0);
                    lu4 lu4VarC8 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var4, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB7.getValue()).floatValue()), true);
                    hh1 hh1VarA4 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11 = ra3Var.l();
                    lu4 lu4VarD11 = x29.d(ra3Var, lu4VarC8);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var13, ra3Var, hh1VarA4);
                    t58.e(xj1Var14, ra3Var, qk5VarL11);
                    hi0.r(iHashCode11, ra3Var, xj1Var15, ra3Var);
                    t58.e(xj1Var16, ra3Var, lu4VarD11);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var4, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i13, ra3Var), nt6.p(ze9.m(iu4Var4, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var4, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB8 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar4 = m7a.h0;
                    long j5 = ((ef1) qz6VarB8.getValue()).a;
                    int i14 = st6.a;
                    m7aVar4.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var4, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j5, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB4 = nt6.b(iu4Var4, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var8 = (nx4) objO3;
                    boolean zH6 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z14 = zH6 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z14;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK4 = ze9.k(u58.a(lu4VarB4, nx4Var8, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD4 = o70.d(ro3.Z, false);
                    int iHashCode12 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL12 = ra3Var.l();
                    lu4 lu4VarD12 = x29.d(ra3Var, lu4VarK4);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var13, ra3Var, sn4VarD4);
                    t58.e(xj1Var14, ra3Var, qk5VarL12);
                    hi0.r(iHashCode12, ra3Var, xj1Var15, ra3Var);
                    t58.e(xj1Var16, ra3Var, lu4VarD12);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var6 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var6, x79.k(iu4Var4, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var7 = ra3Var;
                    ra3Var7.p(r14);
                    ra3Var7.p(r14);
                    ra3Var2 = ra3Var7;
                    break;
                case 5:
                    i6 = R.string.notification_volume_mode_description;
                    int i15 = i6;
                    boolean zBooleanValue5 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB9 = sv2.b(rv2Var, false, zBooleanValue5);
                    long jB10 = sv2.b(rv2Var, true, zBooleanValue5);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB9 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC9 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA5 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var9 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM5 = ze9.m(r48.d(u58.a(lu4VarC9, nx4Var9, v76VarA5, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA5 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode13 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL13 = ra3Var.l();
                    lu4 lu4VarD13 = x29.d(ra3Var, lu4VarM5);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var17 = m7a.a0;
                    t58.e(xj1Var17, ra3Var, f96VarA5);
                    xj1 xj1Var18 = m7a.Z;
                    t58.e(xj1Var18, ra3Var, qk5VarL13);
                    Integer numValueOf5 = Integer.valueOf(iHashCode13);
                    xj1 xj1Var19 = m7a.b0;
                    t58.e(xj1Var19, ra3Var, numValueOf5);
                    t58.d(ra3Var);
                    xj1 xj1Var110 = m7a.Y;
                    t58.e(xj1Var110, ra3Var, lu4VarD13);
                    float fFloatValue5 = ((Number) qz6VarB9.getValue()).floatValue();
                    iu4 iu4Var5 = iu4.b;
                    s4a.b(s1a.a(iu4Var5, fFloatValue5), jB9, jB10, iC, ra3Var, 0);
                    lu4 lu4VarC10 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var5, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB9.getValue()).floatValue()), true);
                    hh1 hh1VarA5 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode14 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL14 = ra3Var.l();
                    lu4 lu4VarD14 = x29.d(ra3Var, lu4VarC10);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var17, ra3Var, hh1VarA5);
                    t58.e(xj1Var18, ra3Var, qk5VarL14);
                    hi0.r(iHashCode14, ra3Var, xj1Var19, ra3Var);
                    t58.e(xj1Var110, ra3Var, lu4VarD14);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var5, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i15, ra3Var), nt6.p(ze9.m(iu4Var5, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var5, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB10 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar5 = m7a.h0;
                    long j6 = ((ef1) qz6VarB10.getValue()).a;
                    int i16 = st6.a;
                    m7aVar5.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var5, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j6, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB5 = nt6.b(iu4Var5, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var10 = (nx4) objO3;
                    boolean zH7 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z15 = zH7 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z15;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK5 = ze9.k(u58.a(lu4VarB5, nx4Var10, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD5 = o70.d(ro3.Z, false);
                    int iHashCode15 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL15 = ra3Var.l();
                    lu4 lu4VarD15 = x29.d(ra3Var, lu4VarK5);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var17, ra3Var, sn4VarD5);
                    t58.e(xj1Var18, ra3Var, qk5VarL15);
                    hi0.r(iHashCode15, ra3Var, xj1Var19, ra3Var);
                    t58.e(xj1Var110, ra3Var, lu4VarD15);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var7 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var7, x79.k(iu4Var5, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var8 = ra3Var;
                    ra3Var8.p(r14);
                    ra3Var8.p(r14);
                    ra3Var2 = ra3Var8;
                    break;
                case 6:
                    i6 = R.string.notification_usb_mounted_description;
                    int i17 = i6;
                    boolean zBooleanValue6 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB11 = sv2.b(rv2Var, false, zBooleanValue6);
                    long jB12 = sv2.b(rv2Var, true, zBooleanValue6);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB11 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC11 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA6 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM6 = ze9.m(r48.d(u58.a(lu4VarC11, nx4Var11, v76VarA6, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA6 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode16 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL16 = ra3Var.l();
                    lu4 lu4VarD16 = x29.d(ra3Var, lu4VarM6);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111 = m7a.a0;
                    t58.e(xj1Var111, ra3Var, f96VarA6);
                    xj1 xj1Var112 = m7a.Z;
                    t58.e(xj1Var112, ra3Var, qk5VarL16);
                    Integer numValueOf6 = Integer.valueOf(iHashCode16);
                    xj1 xj1Var113 = m7a.b0;
                    t58.e(xj1Var113, ra3Var, numValueOf6);
                    t58.d(ra3Var);
                    xj1 xj1Var114 = m7a.Y;
                    t58.e(xj1Var114, ra3Var, lu4VarD16);
                    float fFloatValue6 = ((Number) qz6VarB11.getValue()).floatValue();
                    iu4 iu4Var6 = iu4.b;
                    s4a.b(s1a.a(iu4Var6, fFloatValue6), jB11, jB12, iC, ra3Var, 0);
                    lu4 lu4VarC12 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var6, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB11.getValue()).floatValue()), true);
                    hh1 hh1VarA6 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode17 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL17 = ra3Var.l();
                    lu4 lu4VarD17 = x29.d(ra3Var, lu4VarC12);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111, ra3Var, hh1VarA6);
                    t58.e(xj1Var112, ra3Var, qk5VarL17);
                    hi0.r(iHashCode17, ra3Var, xj1Var113, ra3Var);
                    t58.e(xj1Var114, ra3Var, lu4VarD17);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var6, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i17, ra3Var), nt6.p(ze9.m(iu4Var6, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var6, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB12 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar6 = m7a.h0;
                    long j7 = ((ef1) qz6VarB12.getValue()).a;
                    int i18 = st6.a;
                    m7aVar6.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var6, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j7, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB6 = nt6.b(iu4Var6, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var12 = (nx4) objO3;
                    boolean zH8 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z16 = zH8 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z16;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK6 = ze9.k(u58.a(lu4VarB6, nx4Var12, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD6 = o70.d(ro3.Z, false);
                    int iHashCode18 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL18 = ra3Var.l();
                    lu4 lu4VarD18 = x29.d(ra3Var, lu4VarK6);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111, ra3Var, sn4VarD6);
                    t58.e(xj1Var112, ra3Var, qk5VarL18);
                    hi0.r(iHashCode18, ra3Var, xj1Var113, ra3Var);
                    t58.e(xj1Var114, ra3Var, lu4VarD18);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var8 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var8, x79.k(iu4Var6, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var9 = ra3Var;
                    ra3Var9.p(r14);
                    ra3Var9.p(r14);
                    ra3Var2 = ra3Var9;
                    break;
                case 7:
                    i6 = R.string.notification_usb_unmounted_description;
                    int i19 = i6;
                    boolean zBooleanValue7 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB13 = sv2.b(rv2Var, false, zBooleanValue7);
                    long jB14 = sv2.b(rv2Var, true, zBooleanValue7);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB13 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC13 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA7 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var13 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM7 = ze9.m(r48.d(u58.a(lu4VarC13, nx4Var13, v76VarA7, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA7 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode19 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL19 = ra3Var.l();
                    lu4 lu4VarD19 = x29.d(ra3Var, lu4VarM7);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var115 = m7a.a0;
                    t58.e(xj1Var115, ra3Var, f96VarA7);
                    xj1 xj1Var116 = m7a.Z;
                    t58.e(xj1Var116, ra3Var, qk5VarL19);
                    Integer numValueOf7 = Integer.valueOf(iHashCode19);
                    xj1 xj1Var117 = m7a.b0;
                    t58.e(xj1Var117, ra3Var, numValueOf7);
                    t58.d(ra3Var);
                    xj1 xj1Var118 = m7a.Y;
                    t58.e(xj1Var118, ra3Var, lu4VarD19);
                    float fFloatValue7 = ((Number) qz6VarB13.getValue()).floatValue();
                    iu4 iu4Var7 = iu4.b;
                    s4a.b(s1a.a(iu4Var7, fFloatValue7), jB13, jB14, iC, ra3Var, 0);
                    lu4 lu4VarC14 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var7, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB13.getValue()).floatValue()), true);
                    hh1 hh1VarA7 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL110 = ra3Var.l();
                    lu4 lu4VarD110 = x29.d(ra3Var, lu4VarC14);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var115, ra3Var, hh1VarA7);
                    t58.e(xj1Var116, ra3Var, qk5VarL110);
                    hi0.r(iHashCode110, ra3Var, xj1Var117, ra3Var);
                    t58.e(xj1Var118, ra3Var, lu4VarD110);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var7, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i19, ra3Var), nt6.p(ze9.m(iu4Var7, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var7, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB14 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar7 = m7a.h0;
                    long j8 = ((ef1) qz6VarB14.getValue()).a;
                    int i110 = st6.a;
                    m7aVar7.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var7, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j8, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB7 = nt6.b(iu4Var7, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var14 = (nx4) objO3;
                    boolean zH9 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z17 = zH9 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z17;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK7 = ze9.k(u58.a(lu4VarB7, nx4Var14, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD7 = o70.d(ro3.Z, false);
                    int iHashCode111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111 = ra3Var.l();
                    lu4 lu4VarD111 = x29.d(ra3Var, lu4VarK7);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var115, ra3Var, sn4VarD7);
                    t58.e(xj1Var116, ra3Var, qk5VarL111);
                    hi0.r(iHashCode111, ra3Var, xj1Var117, ra3Var);
                    t58.e(xj1Var118, ra3Var, lu4VarD111);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var9 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var9, x79.k(iu4Var7, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var10 = ra3Var;
                    ra3Var10.p(r14);
                    ra3Var10.p(r14);
                    ra3Var2 = ra3Var10;
                    break;
                case 8:
                    i6 = R.string.notification_headphones_disconnected_description;
                    int i111 = i6;
                    boolean zBooleanValue8 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB15 = sv2.b(rv2Var, false, zBooleanValue8);
                    long jB16 = sv2.b(rv2Var, true, zBooleanValue8);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB15 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC15 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA8 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var15 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM8 = ze9.m(r48.d(u58.a(lu4VarC15, nx4Var15, v76VarA8, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA8 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL112 = ra3Var.l();
                    lu4 lu4VarD112 = x29.d(ra3Var, lu4VarM8);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var119 = m7a.a0;
                    t58.e(xj1Var119, ra3Var, f96VarA8);
                    xj1 xj1Var1110 = m7a.Z;
                    t58.e(xj1Var1110, ra3Var, qk5VarL112);
                    Integer numValueOf8 = Integer.valueOf(iHashCode112);
                    xj1 xj1Var1111 = m7a.b0;
                    t58.e(xj1Var1111, ra3Var, numValueOf8);
                    t58.d(ra3Var);
                    xj1 xj1Var1112 = m7a.Y;
                    t58.e(xj1Var1112, ra3Var, lu4VarD112);
                    float fFloatValue8 = ((Number) qz6VarB15.getValue()).floatValue();
                    iu4 iu4Var8 = iu4.b;
                    s4a.b(s1a.a(iu4Var8, fFloatValue8), jB15, jB16, iC, ra3Var, 0);
                    lu4 lu4VarC16 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var8, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB15.getValue()).floatValue()), true);
                    hh1 hh1VarA8 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL113 = ra3Var.l();
                    lu4 lu4VarD113 = x29.d(ra3Var, lu4VarC16);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var119, ra3Var, hh1VarA8);
                    t58.e(xj1Var1110, ra3Var, qk5VarL113);
                    hi0.r(iHashCode113, ra3Var, xj1Var1111, ra3Var);
                    t58.e(xj1Var1112, ra3Var, lu4VarD113);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var8, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i111, ra3Var), nt6.p(ze9.m(iu4Var8, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var8, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB16 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar8 = m7a.h0;
                    long j9 = ((ef1) qz6VarB16.getValue()).a;
                    int i112 = st6.a;
                    m7aVar8.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var8, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j9, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB8 = nt6.b(iu4Var8, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var16 = (nx4) objO3;
                    boolean zH10 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z18 = zH10 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z18;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK8 = ze9.k(u58.a(lu4VarB8, nx4Var16, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD8 = o70.d(ro3.Z, false);
                    int iHashCode114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL114 = ra3Var.l();
                    lu4 lu4VarD114 = x29.d(ra3Var, lu4VarK8);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var119, ra3Var, sn4VarD8);
                    t58.e(xj1Var1110, ra3Var, qk5VarL114);
                    hi0.r(iHashCode114, ra3Var, xj1Var1111, ra3Var);
                    t58.e(xj1Var1112, ra3Var, lu4VarD114);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var10 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var10, x79.k(iu4Var8, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var11 = ra3Var;
                    ra3Var11.p(r14);
                    ra3Var11.p(r14);
                    ra3Var2 = ra3Var11;
                    break;
                case 9:
                    i6 = R.string.notification_wifi_disconnect_description;
                    int i113 = i6;
                    boolean zBooleanValue9 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB17 = sv2.b(rv2Var, false, zBooleanValue9);
                    long jB18 = sv2.b(rv2Var, true, zBooleanValue9);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB17 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC17 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA9 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var17 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM9 = ze9.m(r48.d(u58.a(lu4VarC17, nx4Var17, v76VarA9, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA9 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL115 = ra3Var.l();
                    lu4 lu4VarD115 = x29.d(ra3Var, lu4VarM9);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1113 = m7a.a0;
                    t58.e(xj1Var1113, ra3Var, f96VarA9);
                    xj1 xj1Var1114 = m7a.Z;
                    t58.e(xj1Var1114, ra3Var, qk5VarL115);
                    Integer numValueOf9 = Integer.valueOf(iHashCode115);
                    xj1 xj1Var1115 = m7a.b0;
                    t58.e(xj1Var1115, ra3Var, numValueOf9);
                    t58.d(ra3Var);
                    xj1 xj1Var1116 = m7a.Y;
                    t58.e(xj1Var1116, ra3Var, lu4VarD115);
                    float fFloatValue9 = ((Number) qz6VarB17.getValue()).floatValue();
                    iu4 iu4Var9 = iu4.b;
                    s4a.b(s1a.a(iu4Var9, fFloatValue9), jB17, jB18, iC, ra3Var, 0);
                    lu4 lu4VarC18 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var9, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB17.getValue()).floatValue()), true);
                    hh1 hh1VarA9 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL116 = ra3Var.l();
                    lu4 lu4VarD116 = x29.d(ra3Var, lu4VarC18);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1113, ra3Var, hh1VarA9);
                    t58.e(xj1Var1114, ra3Var, qk5VarL116);
                    hi0.r(iHashCode116, ra3Var, xj1Var1115, ra3Var);
                    t58.e(xj1Var1116, ra3Var, lu4VarD116);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var9, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i113, ra3Var), nt6.p(ze9.m(iu4Var9, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var9, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB18 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar9 = m7a.h0;
                    long j10 = ((ef1) qz6VarB18.getValue()).a;
                    int i114 = st6.a;
                    m7aVar9.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var9, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j10, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB9 = nt6.b(iu4Var9, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var18 = (nx4) objO3;
                    boolean zH11 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z19 = zH11 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z19;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK9 = ze9.k(u58.a(lu4VarB9, nx4Var18, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD9 = o70.d(ro3.Z, false);
                    int iHashCode117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL117 = ra3Var.l();
                    lu4 lu4VarD117 = x29.d(ra3Var, lu4VarK9);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1113, ra3Var, sn4VarD9);
                    t58.e(xj1Var1114, ra3Var, qk5VarL117);
                    hi0.r(iHashCode117, ra3Var, xj1Var1115, ra3Var);
                    t58.e(xj1Var1116, ra3Var, lu4VarD117);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var11 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var11, x79.k(iu4Var9, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var12 = ra3Var;
                    ra3Var12.p(r14);
                    ra3Var12.p(r14);
                    ra3Var2 = ra3Var12;
                    break;
                case 10:
                    i6 = R.string.notification_charging_stopped_description;
                    int i115 = i6;
                    boolean zBooleanValue10 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB19 = sv2.b(rv2Var, false, zBooleanValue10);
                    long jB110 = sv2.b(rv2Var, true, zBooleanValue10);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB19 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC19 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA10 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var19 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM10 = ze9.m(r48.d(u58.a(lu4VarC19, nx4Var19, v76VarA10, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA10 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL118 = ra3Var.l();
                    lu4 lu4VarD118 = x29.d(ra3Var, lu4VarM10);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1117 = m7a.a0;
                    t58.e(xj1Var1117, ra3Var, f96VarA10);
                    xj1 xj1Var1118 = m7a.Z;
                    t58.e(xj1Var1118, ra3Var, qk5VarL118);
                    Integer numValueOf10 = Integer.valueOf(iHashCode118);
                    xj1 xj1Var1119 = m7a.b0;
                    t58.e(xj1Var1119, ra3Var, numValueOf10);
                    t58.d(ra3Var);
                    xj1 xj1Var11110 = m7a.Y;
                    t58.e(xj1Var11110, ra3Var, lu4VarD118);
                    float fFloatValue10 = ((Number) qz6VarB19.getValue()).floatValue();
                    iu4 iu4Var10 = iu4.b;
                    s4a.b(s1a.a(iu4Var10, fFloatValue10), jB19, jB110, iC, ra3Var, 0);
                    lu4 lu4VarC110 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var10, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB19.getValue()).floatValue()), true);
                    hh1 hh1VarA10 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL119 = ra3Var.l();
                    lu4 lu4VarD119 = x29.d(ra3Var, lu4VarC110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1117, ra3Var, hh1VarA10);
                    t58.e(xj1Var1118, ra3Var, qk5VarL119);
                    hi0.r(iHashCode119, ra3Var, xj1Var1119, ra3Var);
                    t58.e(xj1Var11110, ra3Var, lu4VarD119);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var10, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i115, ra3Var), nt6.p(ze9.m(iu4Var10, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var10, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB110 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar10 = m7a.h0;
                    long j11 = ((ef1) qz6VarB110.getValue()).a;
                    int i116 = st6.a;
                    m7aVar10.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var10, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j11, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB10 = nt6.b(iu4Var10, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var110 = (nx4) objO3;
                    boolean zH12 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z110 = zH12 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z110;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK10 = ze9.k(u58.a(lu4VarB10, nx4Var110, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD10 = o70.d(ro3.Z, false);
                    int iHashCode1110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1110 = ra3Var.l();
                    lu4 lu4VarD1110 = x29.d(ra3Var, lu4VarK10);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1117, ra3Var, sn4VarD10);
                    t58.e(xj1Var1118, ra3Var, qk5VarL1110);
                    hi0.r(iHashCode1110, ra3Var, xj1Var1119, ra3Var);
                    t58.e(xj1Var11110, ra3Var, lu4VarD1110);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var12 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var12, x79.k(iu4Var10, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var13 = ra3Var;
                    ra3Var13.p(r14);
                    ra3Var13.p(r14);
                    ra3Var2 = ra3Var13;
                    break;
                case 11:
                    i6 = R.string.notification_device_unlock_description;
                    int i117 = i6;
                    boolean zBooleanValue11 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB111 = sv2.b(rv2Var, false, zBooleanValue11);
                    long jB112 = sv2.b(rv2Var, true, zBooleanValue11);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB111 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC111 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA11 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM11 = ze9.m(r48.d(u58.a(lu4VarC111, nx4Var111, v76VarA11, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA11 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111 = ra3Var.l();
                    lu4 lu4VarD1111 = x29.d(ra3Var, lu4VarM11);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11111 = m7a.a0;
                    t58.e(xj1Var11111, ra3Var, f96VarA11);
                    xj1 xj1Var11112 = m7a.Z;
                    t58.e(xj1Var11112, ra3Var, qk5VarL1111);
                    Integer numValueOf11 = Integer.valueOf(iHashCode1111);
                    xj1 xj1Var11113 = m7a.b0;
                    t58.e(xj1Var11113, ra3Var, numValueOf11);
                    t58.d(ra3Var);
                    xj1 xj1Var11114 = m7a.Y;
                    t58.e(xj1Var11114, ra3Var, lu4VarD1111);
                    float fFloatValue11 = ((Number) qz6VarB111.getValue()).floatValue();
                    iu4 iu4Var11 = iu4.b;
                    s4a.b(s1a.a(iu4Var11, fFloatValue11), jB111, jB112, iC, ra3Var, 0);
                    lu4 lu4VarC112 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var11, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB111.getValue()).floatValue()), true);
                    hh1 hh1VarA11 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1112 = ra3Var.l();
                    lu4 lu4VarD1112 = x29.d(ra3Var, lu4VarC112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111, ra3Var, hh1VarA11);
                    t58.e(xj1Var11112, ra3Var, qk5VarL1112);
                    hi0.r(iHashCode1112, ra3Var, xj1Var11113, ra3Var);
                    t58.e(xj1Var11114, ra3Var, lu4VarD1112);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var11, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i117, ra3Var), nt6.p(ze9.m(iu4Var11, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var11, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB112 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar11 = m7a.h0;
                    long j12 = ((ef1) qz6VarB112.getValue()).a;
                    int i118 = st6.a;
                    m7aVar11.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var11, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j12, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB11 = nt6.b(iu4Var11, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var112 = (nx4) objO3;
                    boolean zH13 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z111 = zH13 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z111;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK11 = ze9.k(u58.a(lu4VarB11, nx4Var112, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD11 = o70.d(ro3.Z, false);
                    int iHashCode1113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1113 = ra3Var.l();
                    lu4 lu4VarD1113 = x29.d(ra3Var, lu4VarK11);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111, ra3Var, sn4VarD11);
                    t58.e(xj1Var11112, ra3Var, qk5VarL1113);
                    hi0.r(iHashCode1113, ra3Var, xj1Var11113, ra3Var);
                    t58.e(xj1Var11114, ra3Var, lu4VarD1113);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var13 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var13, x79.k(iu4Var11, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var14 = ra3Var;
                    ra3Var14.p(r14);
                    ra3Var14.p(r14);
                    ra3Var2 = ra3Var14;
                    break;
                case 12:
                    i6 = R.string.notification_materialpods_description;
                    int i119 = i6;
                    boolean zBooleanValue12 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB113 = sv2.b(rv2Var, false, zBooleanValue12);
                    long jB114 = sv2.b(rv2Var, true, zBooleanValue12);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB113 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC113 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA12 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var113 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM12 = ze9.m(r48.d(u58.a(lu4VarC113, nx4Var113, v76VarA12, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA12 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1114 = ra3Var.l();
                    lu4 lu4VarD1114 = x29.d(ra3Var, lu4VarM12);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11115 = m7a.a0;
                    t58.e(xj1Var11115, ra3Var, f96VarA12);
                    xj1 xj1Var11116 = m7a.Z;
                    t58.e(xj1Var11116, ra3Var, qk5VarL1114);
                    Integer numValueOf12 = Integer.valueOf(iHashCode1114);
                    xj1 xj1Var11117 = m7a.b0;
                    t58.e(xj1Var11117, ra3Var, numValueOf12);
                    t58.d(ra3Var);
                    xj1 xj1Var11118 = m7a.Y;
                    t58.e(xj1Var11118, ra3Var, lu4VarD1114);
                    float fFloatValue12 = ((Number) qz6VarB113.getValue()).floatValue();
                    iu4 iu4Var12 = iu4.b;
                    s4a.b(s1a.a(iu4Var12, fFloatValue12), jB113, jB114, iC, ra3Var, 0);
                    lu4 lu4VarC114 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var12, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB113.getValue()).floatValue()), true);
                    hh1 hh1VarA12 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1115 = ra3Var.l();
                    lu4 lu4VarD1115 = x29.d(ra3Var, lu4VarC114);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11115, ra3Var, hh1VarA12);
                    t58.e(xj1Var11116, ra3Var, qk5VarL1115);
                    hi0.r(iHashCode1115, ra3Var, xj1Var11117, ra3Var);
                    t58.e(xj1Var11118, ra3Var, lu4VarD1115);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var12, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i119, ra3Var), nt6.p(ze9.m(iu4Var12, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var12, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB114 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar12 = m7a.h0;
                    long j13 = ((ef1) qz6VarB114.getValue()).a;
                    int i1110 = st6.a;
                    m7aVar12.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var12, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j13, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB12 = nt6.b(iu4Var12, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var114 = (nx4) objO3;
                    boolean zH14 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z112 = zH14 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z112;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK12 = ze9.k(u58.a(lu4VarB12, nx4Var114, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD12 = o70.d(ro3.Z, false);
                    int iHashCode1116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1116 = ra3Var.l();
                    lu4 lu4VarD1116 = x29.d(ra3Var, lu4VarK12);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11115, ra3Var, sn4VarD12);
                    t58.e(xj1Var11116, ra3Var, qk5VarL1116);
                    hi0.r(iHashCode1116, ra3Var, xj1Var11117, ra3Var);
                    t58.e(xj1Var11118, ra3Var, lu4VarD1116);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var14 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var14, x79.k(iu4Var12, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var15 = ra3Var;
                    ra3Var15.p(r14);
                    ra3Var15.p(r14);
                    ra3Var2 = ra3Var15;
                    break;
                case 13:
                    i6 = R.string.notification_brightness_mode_description;
                    int i1111 = i6;
                    boolean zBooleanValue13 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB115 = sv2.b(rv2Var, false, zBooleanValue13);
                    long jB116 = sv2.b(rv2Var, true, zBooleanValue13);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB115 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC115 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA13 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var115 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM13 = ze9.m(r48.d(u58.a(lu4VarC115, nx4Var115, v76VarA13, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA13 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1117 = ra3Var.l();
                    lu4 lu4VarD1117 = x29.d(ra3Var, lu4VarM13);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11119 = m7a.a0;
                    t58.e(xj1Var11119, ra3Var, f96VarA13);
                    xj1 xj1Var111110 = m7a.Z;
                    t58.e(xj1Var111110, ra3Var, qk5VarL1117);
                    Integer numValueOf13 = Integer.valueOf(iHashCode1117);
                    xj1 xj1Var111111 = m7a.b0;
                    t58.e(xj1Var111111, ra3Var, numValueOf13);
                    t58.d(ra3Var);
                    xj1 xj1Var111112 = m7a.Y;
                    t58.e(xj1Var111112, ra3Var, lu4VarD1117);
                    float fFloatValue13 = ((Number) qz6VarB115.getValue()).floatValue();
                    iu4 iu4Var13 = iu4.b;
                    s4a.b(s1a.a(iu4Var13, fFloatValue13), jB115, jB116, iC, ra3Var, 0);
                    lu4 lu4VarC116 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var13, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB115.getValue()).floatValue()), true);
                    hh1 hh1VarA13 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1118 = ra3Var.l();
                    lu4 lu4VarD1118 = x29.d(ra3Var, lu4VarC116);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11119, ra3Var, hh1VarA13);
                    t58.e(xj1Var111110, ra3Var, qk5VarL1118);
                    hi0.r(iHashCode1118, ra3Var, xj1Var111111, ra3Var);
                    t58.e(xj1Var111112, ra3Var, lu4VarD1118);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var13, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1111, ra3Var), nt6.p(ze9.m(iu4Var13, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var13, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB116 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar13 = m7a.h0;
                    long j14 = ((ef1) qz6VarB116.getValue()).a;
                    int i1112 = st6.a;
                    m7aVar13.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var13, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j14, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB13 = nt6.b(iu4Var13, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var116 = (nx4) objO3;
                    boolean zH15 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z113 = zH15 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z113;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK13 = ze9.k(u58.a(lu4VarB13, nx4Var116, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD13 = o70.d(ro3.Z, false);
                    int iHashCode1119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1119 = ra3Var.l();
                    lu4 lu4VarD1119 = x29.d(ra3Var, lu4VarK13);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11119, ra3Var, sn4VarD13);
                    t58.e(xj1Var111110, ra3Var, qk5VarL1119);
                    hi0.r(iHashCode1119, ra3Var, xj1Var111111, ra3Var);
                    t58.e(xj1Var111112, ra3Var, lu4VarD1119);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var15 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var15, x79.k(iu4Var13, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var16 = ra3Var;
                    ra3Var16.p(r14);
                    ra3Var16.p(r14);
                    ra3Var2 = ra3Var16;
                    break;
                case 14:
                    i6 = R.string.notification_airplane_mode_enabled_description;
                    int i1113 = i6;
                    boolean zBooleanValue14 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB117 = sv2.b(rv2Var, false, zBooleanValue14);
                    long jB118 = sv2.b(rv2Var, true, zBooleanValue14);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB117 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC117 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA14 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var117 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM14 = ze9.m(r48.d(u58.a(lu4VarC117, nx4Var117, v76VarA14, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA14 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11110 = ra3Var.l();
                    lu4 lu4VarD11110 = x29.d(ra3Var, lu4VarM14);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111113 = m7a.a0;
                    t58.e(xj1Var111113, ra3Var, f96VarA14);
                    xj1 xj1Var111114 = m7a.Z;
                    t58.e(xj1Var111114, ra3Var, qk5VarL11110);
                    Integer numValueOf14 = Integer.valueOf(iHashCode11110);
                    xj1 xj1Var111115 = m7a.b0;
                    t58.e(xj1Var111115, ra3Var, numValueOf14);
                    t58.d(ra3Var);
                    xj1 xj1Var111116 = m7a.Y;
                    t58.e(xj1Var111116, ra3Var, lu4VarD11110);
                    float fFloatValue14 = ((Number) qz6VarB117.getValue()).floatValue();
                    iu4 iu4Var14 = iu4.b;
                    s4a.b(s1a.a(iu4Var14, fFloatValue14), jB117, jB118, iC, ra3Var, 0);
                    lu4 lu4VarC118 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var14, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB117.getValue()).floatValue()), true);
                    hh1 hh1VarA14 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111 = ra3Var.l();
                    lu4 lu4VarD11111 = x29.d(ra3Var, lu4VarC118);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111113, ra3Var, hh1VarA14);
                    t58.e(xj1Var111114, ra3Var, qk5VarL11111);
                    hi0.r(iHashCode11111, ra3Var, xj1Var111115, ra3Var);
                    t58.e(xj1Var111116, ra3Var, lu4VarD11111);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var14, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1113, ra3Var), nt6.p(ze9.m(iu4Var14, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var14, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB118 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar14 = m7a.h0;
                    long j15 = ((ef1) qz6VarB118.getValue()).a;
                    int i1114 = st6.a;
                    m7aVar14.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var14, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j15, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB14 = nt6.b(iu4Var14, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var118 = (nx4) objO3;
                    boolean zH16 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z114 = zH16 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z114;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK14 = ze9.k(u58.a(lu4VarB14, nx4Var118, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD14 = o70.d(ro3.Z, false);
                    int iHashCode11112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11112 = ra3Var.l();
                    lu4 lu4VarD11112 = x29.d(ra3Var, lu4VarK14);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111113, ra3Var, sn4VarD14);
                    t58.e(xj1Var111114, ra3Var, qk5VarL11112);
                    hi0.r(iHashCode11112, ra3Var, xj1Var111115, ra3Var);
                    t58.e(xj1Var111116, ra3Var, lu4VarD11112);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var16 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var16, x79.k(iu4Var14, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var17 = ra3Var;
                    ra3Var17.p(r14);
                    ra3Var17.p(r14);
                    ra3Var2 = ra3Var17;
                    break;
                case 15:
                    i6 = R.string.notification_airplane_mode_disabled_description;
                    int i1115 = i6;
                    boolean zBooleanValue15 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB119 = sv2.b(rv2Var, false, zBooleanValue15);
                    long jB1110 = sv2.b(rv2Var, true, zBooleanValue15);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB119 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC119 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA15 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var119 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM15 = ze9.m(r48.d(u58.a(lu4VarC119, nx4Var119, v76VarA15, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA15 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11113 = ra3Var.l();
                    lu4 lu4VarD11113 = x29.d(ra3Var, lu4VarM15);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111117 = m7a.a0;
                    t58.e(xj1Var111117, ra3Var, f96VarA15);
                    xj1 xj1Var111118 = m7a.Z;
                    t58.e(xj1Var111118, ra3Var, qk5VarL11113);
                    Integer numValueOf15 = Integer.valueOf(iHashCode11113);
                    xj1 xj1Var111119 = m7a.b0;
                    t58.e(xj1Var111119, ra3Var, numValueOf15);
                    t58.d(ra3Var);
                    xj1 xj1Var1111110 = m7a.Y;
                    t58.e(xj1Var1111110, ra3Var, lu4VarD11113);
                    float fFloatValue15 = ((Number) qz6VarB119.getValue()).floatValue();
                    iu4 iu4Var15 = iu4.b;
                    s4a.b(s1a.a(iu4Var15, fFloatValue15), jB119, jB1110, iC, ra3Var, 0);
                    lu4 lu4VarC1110 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var15, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB119.getValue()).floatValue()), true);
                    hh1 hh1VarA15 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11114 = ra3Var.l();
                    lu4 lu4VarD11114 = x29.d(ra3Var, lu4VarC1110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111117, ra3Var, hh1VarA15);
                    t58.e(xj1Var111118, ra3Var, qk5VarL11114);
                    hi0.r(iHashCode11114, ra3Var, xj1Var111119, ra3Var);
                    t58.e(xj1Var1111110, ra3Var, lu4VarD11114);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var15, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1115, ra3Var), nt6.p(ze9.m(iu4Var15, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var15, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1110 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar15 = m7a.h0;
                    long j16 = ((ef1) qz6VarB1110.getValue()).a;
                    int i1116 = st6.a;
                    m7aVar15.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var15, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j16, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB15 = nt6.b(iu4Var15, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1110 = (nx4) objO3;
                    boolean zH17 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z115 = zH17 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z115;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK15 = ze9.k(u58.a(lu4VarB15, nx4Var1110, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD15 = o70.d(ro3.Z, false);
                    int iHashCode11115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11115 = ra3Var.l();
                    lu4 lu4VarD11115 = x29.d(ra3Var, lu4VarK15);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111117, ra3Var, sn4VarD15);
                    t58.e(xj1Var111118, ra3Var, qk5VarL11115);
                    hi0.r(iHashCode11115, ra3Var, xj1Var111119, ra3Var);
                    t58.e(xj1Var1111110, ra3Var, lu4VarD11115);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var17 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var17, x79.k(iu4Var15, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var18 = ra3Var;
                    ra3Var18.p(r14);
                    ra3Var18.p(r14);
                    ra3Var2 = ra3Var18;
                    break;
                case 16:
                    i6 = R.string.event_hotspot_on_description;
                    int i1117 = i6;
                    boolean zBooleanValue16 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1111 = sv2.b(rv2Var, false, zBooleanValue16);
                    long jB1112 = sv2.b(rv2Var, true, zBooleanValue16);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1111 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1111 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA16 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM16 = ze9.m(r48.d(u58.a(lu4VarC1111, nx4Var1111, v76VarA16, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA16 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11116 = ra3Var.l();
                    lu4 lu4VarD11116 = x29.d(ra3Var, lu4VarM16);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111111 = m7a.a0;
                    t58.e(xj1Var1111111, ra3Var, f96VarA16);
                    xj1 xj1Var1111112 = m7a.Z;
                    t58.e(xj1Var1111112, ra3Var, qk5VarL11116);
                    Integer numValueOf16 = Integer.valueOf(iHashCode11116);
                    xj1 xj1Var1111113 = m7a.b0;
                    t58.e(xj1Var1111113, ra3Var, numValueOf16);
                    t58.d(ra3Var);
                    xj1 xj1Var1111114 = m7a.Y;
                    t58.e(xj1Var1111114, ra3Var, lu4VarD11116);
                    float fFloatValue16 = ((Number) qz6VarB1111.getValue()).floatValue();
                    iu4 iu4Var16 = iu4.b;
                    s4a.b(s1a.a(iu4Var16, fFloatValue16), jB1111, jB1112, iC, ra3Var, 0);
                    lu4 lu4VarC1112 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var16, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1111.getValue()).floatValue()), true);
                    hh1 hh1VarA16 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11117 = ra3Var.l();
                    lu4 lu4VarD11117 = x29.d(ra3Var, lu4VarC1112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111, ra3Var, hh1VarA16);
                    t58.e(xj1Var1111112, ra3Var, qk5VarL11117);
                    hi0.r(iHashCode11117, ra3Var, xj1Var1111113, ra3Var);
                    t58.e(xj1Var1111114, ra3Var, lu4VarD11117);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var16, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1117, ra3Var), nt6.p(ze9.m(iu4Var16, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var16, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1112 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar16 = m7a.h0;
                    long j17 = ((ef1) qz6VarB1112.getValue()).a;
                    int i1118 = st6.a;
                    m7aVar16.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var16, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j17, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB16 = nt6.b(iu4Var16, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1112 = (nx4) objO3;
                    boolean zH18 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z116 = zH18 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z116;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK16 = ze9.k(u58.a(lu4VarB16, nx4Var1112, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD16 = o70.d(ro3.Z, false);
                    int iHashCode11118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11118 = ra3Var.l();
                    lu4 lu4VarD11118 = x29.d(ra3Var, lu4VarK16);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111, ra3Var, sn4VarD16);
                    t58.e(xj1Var1111112, ra3Var, qk5VarL11118);
                    hi0.r(iHashCode11118, ra3Var, xj1Var1111113, ra3Var);
                    t58.e(xj1Var1111114, ra3Var, lu4VarD11118);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var18 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var18, x79.k(iu4Var16, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var19 = ra3Var;
                    ra3Var19.p(r14);
                    ra3Var19.p(r14);
                    ra3Var2 = ra3Var19;
                    break;
                case 17:
                    i6 = R.string.event_hotspot_off_description;
                    int i1119 = i6;
                    boolean zBooleanValue17 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1113 = sv2.b(rv2Var, false, zBooleanValue17);
                    long jB1114 = sv2.b(rv2Var, true, zBooleanValue17);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1113 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1113 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA17 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1113 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM17 = ze9.m(r48.d(u58.a(lu4VarC1113, nx4Var1113, v76VarA17, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA17 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11119 = ra3Var.l();
                    lu4 lu4VarD11119 = x29.d(ra3Var, lu4VarM17);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111115 = m7a.a0;
                    t58.e(xj1Var1111115, ra3Var, f96VarA17);
                    xj1 xj1Var1111116 = m7a.Z;
                    t58.e(xj1Var1111116, ra3Var, qk5VarL11119);
                    Integer numValueOf17 = Integer.valueOf(iHashCode11119);
                    xj1 xj1Var1111117 = m7a.b0;
                    t58.e(xj1Var1111117, ra3Var, numValueOf17);
                    t58.d(ra3Var);
                    xj1 xj1Var1111118 = m7a.Y;
                    t58.e(xj1Var1111118, ra3Var, lu4VarD11119);
                    float fFloatValue17 = ((Number) qz6VarB1113.getValue()).floatValue();
                    iu4 iu4Var17 = iu4.b;
                    s4a.b(s1a.a(iu4Var17, fFloatValue17), jB1113, jB1114, iC, ra3Var, 0);
                    lu4 lu4VarC1114 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var17, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1113.getValue()).floatValue()), true);
                    hh1 hh1VarA17 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111110 = ra3Var.l();
                    lu4 lu4VarD111110 = x29.d(ra3Var, lu4VarC1114);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111115, ra3Var, hh1VarA17);
                    t58.e(xj1Var1111116, ra3Var, qk5VarL111110);
                    hi0.r(iHashCode111110, ra3Var, xj1Var1111117, ra3Var);
                    t58.e(xj1Var1111118, ra3Var, lu4VarD111110);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var17, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1119, ra3Var), nt6.p(ze9.m(iu4Var17, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var17, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1114 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar17 = m7a.h0;
                    long j18 = ((ef1) qz6VarB1114.getValue()).a;
                    int i11110 = st6.a;
                    m7aVar17.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var17, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j18, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB17 = nt6.b(iu4Var17, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1114 = (nx4) objO3;
                    boolean zH19 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z117 = zH19 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z117;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK17 = ze9.k(u58.a(lu4VarB17, nx4Var1114, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD17 = o70.d(ro3.Z, false);
                    int iHashCode111111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111 = ra3Var.l();
                    lu4 lu4VarD111111 = x29.d(ra3Var, lu4VarK17);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111115, ra3Var, sn4VarD17);
                    t58.e(xj1Var1111116, ra3Var, qk5VarL111111);
                    hi0.r(iHashCode111111, ra3Var, xj1Var1111117, ra3Var);
                    t58.e(xj1Var1111118, ra3Var, lu4VarD111111);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var19 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var19, x79.k(iu4Var17, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var110 = ra3Var;
                    ra3Var110.p(r14);
                    ra3Var110.p(r14);
                    ra3Var2 = ra3Var110;
                    break;
                case 18:
                    i6 = R.string.event_vpn_on_description;
                    int i11111 = i6;
                    boolean zBooleanValue18 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1115 = sv2.b(rv2Var, false, zBooleanValue18);
                    long jB1116 = sv2.b(rv2Var, true, zBooleanValue18);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1115 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1115 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA18 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1115 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM18 = ze9.m(r48.d(u58.a(lu4VarC1115, nx4Var1115, v76VarA18, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA18 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode111112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111112 = ra3Var.l();
                    lu4 lu4VarD111112 = x29.d(ra3Var, lu4VarM18);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111119 = m7a.a0;
                    t58.e(xj1Var1111119, ra3Var, f96VarA18);
                    xj1 xj1Var11111110 = m7a.Z;
                    t58.e(xj1Var11111110, ra3Var, qk5VarL111112);
                    Integer numValueOf18 = Integer.valueOf(iHashCode111112);
                    xj1 xj1Var11111111 = m7a.b0;
                    t58.e(xj1Var11111111, ra3Var, numValueOf18);
                    t58.d(ra3Var);
                    xj1 xj1Var11111112 = m7a.Y;
                    t58.e(xj1Var11111112, ra3Var, lu4VarD111112);
                    float fFloatValue18 = ((Number) qz6VarB1115.getValue()).floatValue();
                    iu4 iu4Var18 = iu4.b;
                    s4a.b(s1a.a(iu4Var18, fFloatValue18), jB1115, jB1116, iC, ra3Var, 0);
                    lu4 lu4VarC1116 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var18, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1115.getValue()).floatValue()), true);
                    hh1 hh1VarA18 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111113 = ra3Var.l();
                    lu4 lu4VarD111113 = x29.d(ra3Var, lu4VarC1116);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111119, ra3Var, hh1VarA18);
                    t58.e(xj1Var11111110, ra3Var, qk5VarL111113);
                    hi0.r(iHashCode111113, ra3Var, xj1Var11111111, ra3Var);
                    t58.e(xj1Var11111112, ra3Var, lu4VarD111113);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var18, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11111, ra3Var), nt6.p(ze9.m(iu4Var18, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var18, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1116 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar18 = m7a.h0;
                    long j19 = ((ef1) qz6VarB1116.getValue()).a;
                    int i11112 = st6.a;
                    m7aVar18.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var18, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j19, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB18 = nt6.b(iu4Var18, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1116 = (nx4) objO3;
                    boolean zH110 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z118 = zH110 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z118;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK18 = ze9.k(u58.a(lu4VarB18, nx4Var1116, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD18 = o70.d(ro3.Z, false);
                    int iHashCode111114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111114 = ra3Var.l();
                    lu4 lu4VarD111114 = x29.d(ra3Var, lu4VarK18);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111119, ra3Var, sn4VarD18);
                    t58.e(xj1Var11111110, ra3Var, qk5VarL111114);
                    hi0.r(iHashCode111114, ra3Var, xj1Var11111111, ra3Var);
                    t58.e(xj1Var11111112, ra3Var, lu4VarD111114);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var110 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var110, x79.k(iu4Var18, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var111 = ra3Var;
                    ra3Var111.p(r14);
                    ra3Var111.p(r14);
                    ra3Var2 = ra3Var111;
                    break;
                case 19:
                    i6 = R.string.event_vpn_off_description;
                    int i11113 = i6;
                    boolean zBooleanValue19 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1117 = sv2.b(rv2Var, false, zBooleanValue19);
                    long jB1118 = sv2.b(rv2Var, true, zBooleanValue19);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1117 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1117 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA19 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1117 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM19 = ze9.m(r48.d(u58.a(lu4VarC1117, nx4Var1117, v76VarA19, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA19 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode111115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111115 = ra3Var.l();
                    lu4 lu4VarD111115 = x29.d(ra3Var, lu4VarM19);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11111113 = m7a.a0;
                    t58.e(xj1Var11111113, ra3Var, f96VarA19);
                    xj1 xj1Var11111114 = m7a.Z;
                    t58.e(xj1Var11111114, ra3Var, qk5VarL111115);
                    Integer numValueOf19 = Integer.valueOf(iHashCode111115);
                    xj1 xj1Var11111115 = m7a.b0;
                    t58.e(xj1Var11111115, ra3Var, numValueOf19);
                    t58.d(ra3Var);
                    xj1 xj1Var11111116 = m7a.Y;
                    t58.e(xj1Var11111116, ra3Var, lu4VarD111115);
                    float fFloatValue19 = ((Number) qz6VarB1117.getValue()).floatValue();
                    iu4 iu4Var19 = iu4.b;
                    s4a.b(s1a.a(iu4Var19, fFloatValue19), jB1117, jB1118, iC, ra3Var, 0);
                    lu4 lu4VarC1118 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var19, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1117.getValue()).floatValue()), true);
                    hh1 hh1VarA19 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111116 = ra3Var.l();
                    lu4 lu4VarD111116 = x29.d(ra3Var, lu4VarC1118);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111113, ra3Var, hh1VarA19);
                    t58.e(xj1Var11111114, ra3Var, qk5VarL111116);
                    hi0.r(iHashCode111116, ra3Var, xj1Var11111115, ra3Var);
                    t58.e(xj1Var11111116, ra3Var, lu4VarD111116);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var19, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11113, ra3Var), nt6.p(ze9.m(iu4Var19, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var19, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1118 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar19 = m7a.h0;
                    long j110 = ((ef1) qz6VarB1118.getValue()).a;
                    int i11114 = st6.a;
                    m7aVar19.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var19, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j110, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB19 = nt6.b(iu4Var19, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1118 = (nx4) objO3;
                    boolean zH111 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z119 = zH111 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z119;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK19 = ze9.k(u58.a(lu4VarB19, nx4Var1118, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD19 = o70.d(ro3.Z, false);
                    int iHashCode111117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111117 = ra3Var.l();
                    lu4 lu4VarD111117 = x29.d(ra3Var, lu4VarK19);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111113, ra3Var, sn4VarD19);
                    t58.e(xj1Var11111114, ra3Var, qk5VarL111117);
                    hi0.r(iHashCode111117, ra3Var, xj1Var11111115, ra3Var);
                    t58.e(xj1Var11111116, ra3Var, lu4VarD111117);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var111 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var111, x79.k(iu4Var19, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var112 = ra3Var;
                    ra3Var112.p(r14);
                    ra3Var112.p(r14);
                    ra3Var2 = ra3Var112;
                    break;
                case 20:
                    i6 = R.string.events_theme_description;
                    int i11115 = i6;
                    boolean zBooleanValue110 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1119 = sv2.b(rv2Var, false, zBooleanValue110);
                    long jB11110 = sv2.b(rv2Var, true, zBooleanValue110);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1119 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1119 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA110 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1119 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM110 = ze9.m(r48.d(u58.a(lu4VarC1119, nx4Var1119, v76VarA110, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA110 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode111118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111118 = ra3Var.l();
                    lu4 lu4VarD111118 = x29.d(ra3Var, lu4VarM110);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11111117 = m7a.a0;
                    t58.e(xj1Var11111117, ra3Var, f96VarA110);
                    xj1 xj1Var11111118 = m7a.Z;
                    t58.e(xj1Var11111118, ra3Var, qk5VarL111118);
                    Integer numValueOf110 = Integer.valueOf(iHashCode111118);
                    xj1 xj1Var11111119 = m7a.b0;
                    t58.e(xj1Var11111119, ra3Var, numValueOf110);
                    t58.d(ra3Var);
                    xj1 xj1Var111111110 = m7a.Y;
                    t58.e(xj1Var111111110, ra3Var, lu4VarD111118);
                    float fFloatValue110 = ((Number) qz6VarB1119.getValue()).floatValue();
                    iu4 iu4Var110 = iu4.b;
                    s4a.b(s1a.a(iu4Var110, fFloatValue110), jB1119, jB11110, iC, ra3Var, 0);
                    lu4 lu4VarC11110 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var110, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1119.getValue()).floatValue()), true);
                    hh1 hh1VarA110 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111119 = ra3Var.l();
                    lu4 lu4VarD111119 = x29.d(ra3Var, lu4VarC11110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111117, ra3Var, hh1VarA110);
                    t58.e(xj1Var11111118, ra3Var, qk5VarL111119);
                    hi0.r(iHashCode111119, ra3Var, xj1Var11111119, ra3Var);
                    t58.e(xj1Var111111110, ra3Var, lu4VarD111119);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var110, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11115, ra3Var), nt6.p(ze9.m(iu4Var110, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var110, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB11110 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar110 = m7a.h0;
                    long j111 = ((ef1) qz6VarB11110.getValue()).a;
                    int i11116 = st6.a;
                    m7aVar110.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var110, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j111, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB110 = nt6.b(iu4Var110, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11110 = (nx4) objO3;
                    boolean zH112 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1110 = zH112 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1110;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK110 = ze9.k(u58.a(lu4VarB110, nx4Var11110, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD110 = o70.d(ro3.Z, false);
                    int iHashCode1111110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111110 = ra3Var.l();
                    lu4 lu4VarD1111110 = x29.d(ra3Var, lu4VarK110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111117, ra3Var, sn4VarD110);
                    t58.e(xj1Var11111118, ra3Var, qk5VarL1111110);
                    hi0.r(iHashCode1111110, ra3Var, xj1Var11111119, ra3Var);
                    t58.e(xj1Var111111110, ra3Var, lu4VarD1111110);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var112 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var112, x79.k(iu4Var110, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var113 = ra3Var;
                    ra3Var113.p(r14);
                    ra3Var113.p(r14);
                    ra3Var2 = ra3Var113;
                    break;
                case 21:
                    i6 = R.string.event_bt_on_description;
                    int i11117 = i6;
                    boolean zBooleanValue111 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB11111 = sv2.b(rv2Var, false, zBooleanValue111);
                    long jB11112 = sv2.b(rv2Var, true, zBooleanValue111);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB11111 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC11111 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA111 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11111 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM111 = ze9.m(r48.d(u58.a(lu4VarC11111, nx4Var11111, v76VarA111, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA111 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111 = ra3Var.l();
                    lu4 lu4VarD1111111 = x29.d(ra3Var, lu4VarM111);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111111111 = m7a.a0;
                    t58.e(xj1Var111111111, ra3Var, f96VarA111);
                    xj1 xj1Var111111112 = m7a.Z;
                    t58.e(xj1Var111111112, ra3Var, qk5VarL1111111);
                    Integer numValueOf111 = Integer.valueOf(iHashCode1111111);
                    xj1 xj1Var111111113 = m7a.b0;
                    t58.e(xj1Var111111113, ra3Var, numValueOf111);
                    t58.d(ra3Var);
                    xj1 xj1Var111111114 = m7a.Y;
                    t58.e(xj1Var111111114, ra3Var, lu4VarD1111111);
                    float fFloatValue111 = ((Number) qz6VarB11111.getValue()).floatValue();
                    iu4 iu4Var111 = iu4.b;
                    s4a.b(s1a.a(iu4Var111, fFloatValue111), jB11111, jB11112, iC, ra3Var, 0);
                    lu4 lu4VarC11112 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var111, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB11111.getValue()).floatValue()), true);
                    hh1 hh1VarA111 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1111112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111112 = ra3Var.l();
                    lu4 lu4VarD1111112 = x29.d(ra3Var, lu4VarC11112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111111, ra3Var, hh1VarA111);
                    t58.e(xj1Var111111112, ra3Var, qk5VarL1111112);
                    hi0.r(iHashCode1111112, ra3Var, xj1Var111111113, ra3Var);
                    t58.e(xj1Var111111114, ra3Var, lu4VarD1111112);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var111, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11117, ra3Var), nt6.p(ze9.m(iu4Var111, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var111, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB11112 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar111 = m7a.h0;
                    long j112 = ((ef1) qz6VarB11112.getValue()).a;
                    int i11118 = st6.a;
                    m7aVar111.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var111, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j112, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB111 = nt6.b(iu4Var111, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11112 = (nx4) objO3;
                    boolean zH113 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1111 = zH113 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1111;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK111 = ze9.k(u58.a(lu4VarB111, nx4Var11112, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD111 = o70.d(ro3.Z, false);
                    int iHashCode1111113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111113 = ra3Var.l();
                    lu4 lu4VarD1111113 = x29.d(ra3Var, lu4VarK111);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111111, ra3Var, sn4VarD111);
                    t58.e(xj1Var111111112, ra3Var, qk5VarL1111113);
                    hi0.r(iHashCode1111113, ra3Var, xj1Var111111113, ra3Var);
                    t58.e(xj1Var111111114, ra3Var, lu4VarD1111113);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var113 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var113, x79.k(iu4Var111, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var114 = ra3Var;
                    ra3Var114.p(r14);
                    ra3Var114.p(r14);
                    ra3Var2 = ra3Var114;
                    break;
                case 22:
                    i6 = R.string.event_bt_off_description;
                    int i11119 = i6;
                    boolean zBooleanValue112 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB11113 = sv2.b(rv2Var, false, zBooleanValue112);
                    long jB11114 = sv2.b(rv2Var, true, zBooleanValue112);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB11113 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC11113 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA112 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11113 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM112 = ze9.m(r48.d(u58.a(lu4VarC11113, nx4Var11113, v76VarA112, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA112 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111114 = ra3Var.l();
                    lu4 lu4VarD1111114 = x29.d(ra3Var, lu4VarM112);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111111115 = m7a.a0;
                    t58.e(xj1Var111111115, ra3Var, f96VarA112);
                    xj1 xj1Var111111116 = m7a.Z;
                    t58.e(xj1Var111111116, ra3Var, qk5VarL1111114);
                    Integer numValueOf112 = Integer.valueOf(iHashCode1111114);
                    xj1 xj1Var111111117 = m7a.b0;
                    t58.e(xj1Var111111117, ra3Var, numValueOf112);
                    t58.d(ra3Var);
                    xj1 xj1Var111111118 = m7a.Y;
                    t58.e(xj1Var111111118, ra3Var, lu4VarD1111114);
                    float fFloatValue112 = ((Number) qz6VarB11113.getValue()).floatValue();
                    iu4 iu4Var112 = iu4.b;
                    s4a.b(s1a.a(iu4Var112, fFloatValue112), jB11113, jB11114, iC, ra3Var, 0);
                    lu4 lu4VarC11114 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var112, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB11113.getValue()).floatValue()), true);
                    hh1 hh1VarA112 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1111115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111115 = ra3Var.l();
                    lu4 lu4VarD1111115 = x29.d(ra3Var, lu4VarC11114);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111115, ra3Var, hh1VarA112);
                    t58.e(xj1Var111111116, ra3Var, qk5VarL1111115);
                    hi0.r(iHashCode1111115, ra3Var, xj1Var111111117, ra3Var);
                    t58.e(xj1Var111111118, ra3Var, lu4VarD1111115);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var112, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11119, ra3Var), nt6.p(ze9.m(iu4Var112, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var112, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB11114 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar112 = m7a.h0;
                    long j113 = ((ef1) qz6VarB11114.getValue()).a;
                    int i111110 = st6.a;
                    m7aVar112.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var112, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j113, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB112 = nt6.b(iu4Var112, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11114 = (nx4) objO3;
                    boolean zH114 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1112 = zH114 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1112;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK112 = ze9.k(u58.a(lu4VarB112, nx4Var11114, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD112 = o70.d(ro3.Z, false);
                    int iHashCode1111116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111116 = ra3Var.l();
                    lu4 lu4VarD1111116 = x29.d(ra3Var, lu4VarK112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111115, ra3Var, sn4VarD112);
                    t58.e(xj1Var111111116, ra3Var, qk5VarL1111116);
                    hi0.r(iHashCode1111116, ra3Var, xj1Var111111117, ra3Var);
                    t58.e(xj1Var111111118, ra3Var, lu4VarD1111116);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var114 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var114, x79.k(iu4Var112, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var115 = ra3Var;
                    ra3Var115.p(r14);
                    ra3Var115.p(r14);
                    ra3Var2 = ra3Var115;
                    break;
                case 23:
                    i6 = R.string.notification_dnd_enabled_description;
                    int i111111 = i6;
                    boolean zBooleanValue113 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB11115 = sv2.b(rv2Var, false, zBooleanValue113);
                    long jB11116 = sv2.b(rv2Var, true, zBooleanValue113);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB11115 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC11115 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA113 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11115 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM113 = ze9.m(r48.d(u58.a(lu4VarC11115, nx4Var11115, v76VarA113, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA113 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111117 = ra3Var.l();
                    lu4 lu4VarD1111117 = x29.d(ra3Var, lu4VarM113);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111111119 = m7a.a0;
                    t58.e(xj1Var111111119, ra3Var, f96VarA113);
                    xj1 xj1Var1111111110 = m7a.Z;
                    t58.e(xj1Var1111111110, ra3Var, qk5VarL1111117);
                    Integer numValueOf113 = Integer.valueOf(iHashCode1111117);
                    xj1 xj1Var1111111111 = m7a.b0;
                    t58.e(xj1Var1111111111, ra3Var, numValueOf113);
                    t58.d(ra3Var);
                    xj1 xj1Var1111111112 = m7a.Y;
                    t58.e(xj1Var1111111112, ra3Var, lu4VarD1111117);
                    float fFloatValue113 = ((Number) qz6VarB11115.getValue()).floatValue();
                    iu4 iu4Var113 = iu4.b;
                    s4a.b(s1a.a(iu4Var113, fFloatValue113), jB11115, jB11116, iC, ra3Var, 0);
                    lu4 lu4VarC11116 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var113, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB11115.getValue()).floatValue()), true);
                    hh1 hh1VarA113 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1111118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111118 = ra3Var.l();
                    lu4 lu4VarD1111118 = x29.d(ra3Var, lu4VarC11116);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111119, ra3Var, hh1VarA113);
                    t58.e(xj1Var1111111110, ra3Var, qk5VarL1111118);
                    hi0.r(iHashCode1111118, ra3Var, xj1Var1111111111, ra3Var);
                    t58.e(xj1Var1111111112, ra3Var, lu4VarD1111118);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var113, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i111111, ra3Var), nt6.p(ze9.m(iu4Var113, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var113, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB11116 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar113 = m7a.h0;
                    long j114 = ((ef1) qz6VarB11116.getValue()).a;
                    int i111112 = st6.a;
                    m7aVar113.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var113, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j114, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB113 = nt6.b(iu4Var113, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11116 = (nx4) objO3;
                    boolean zH115 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1113 = zH115 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1113;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK113 = ze9.k(u58.a(lu4VarB113, nx4Var11116, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD113 = o70.d(ro3.Z, false);
                    int iHashCode1111119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111119 = ra3Var.l();
                    lu4 lu4VarD1111119 = x29.d(ra3Var, lu4VarK113);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111119, ra3Var, sn4VarD113);
                    t58.e(xj1Var1111111110, ra3Var, qk5VarL1111119);
                    hi0.r(iHashCode1111119, ra3Var, xj1Var1111111111, ra3Var);
                    t58.e(xj1Var1111111112, ra3Var, lu4VarD1111119);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var115 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var115, x79.k(iu4Var113, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var116 = ra3Var;
                    ra3Var116.p(r14);
                    ra3Var116.p(r14);
                    ra3Var2 = ra3Var116;
                    break;
                case 24:
                    i6 = R.string.notification_dnd_disabled_description;
                    int i111113 = i6;
                    boolean zBooleanValue114 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB11117 = sv2.b(rv2Var, false, zBooleanValue114);
                    long jB11118 = sv2.b(rv2Var, true, zBooleanValue114);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB11117 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC11117 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA114 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11117 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM114 = ze9.m(r48.d(u58.a(lu4VarC11117, nx4Var11117, v76VarA114, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA114 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11111110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111110 = ra3Var.l();
                    lu4 lu4VarD11111110 = x29.d(ra3Var, lu4VarM114);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111111113 = m7a.a0;
                    t58.e(xj1Var1111111113, ra3Var, f96VarA114);
                    xj1 xj1Var1111111114 = m7a.Z;
                    t58.e(xj1Var1111111114, ra3Var, qk5VarL11111110);
                    Integer numValueOf114 = Integer.valueOf(iHashCode11111110);
                    xj1 xj1Var1111111115 = m7a.b0;
                    t58.e(xj1Var1111111115, ra3Var, numValueOf114);
                    t58.d(ra3Var);
                    xj1 xj1Var1111111116 = m7a.Y;
                    t58.e(xj1Var1111111116, ra3Var, lu4VarD11111110);
                    float fFloatValue114 = ((Number) qz6VarB11117.getValue()).floatValue();
                    iu4 iu4Var114 = iu4.b;
                    s4a.b(s1a.a(iu4Var114, fFloatValue114), jB11117, jB11118, iC, ra3Var, 0);
                    lu4 lu4VarC11118 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var114, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB11117.getValue()).floatValue()), true);
                    hh1 hh1VarA114 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11111111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111111 = ra3Var.l();
                    lu4 lu4VarD11111111 = x29.d(ra3Var, lu4VarC11118);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111113, ra3Var, hh1VarA114);
                    t58.e(xj1Var1111111114, ra3Var, qk5VarL11111111);
                    hi0.r(iHashCode11111111, ra3Var, xj1Var1111111115, ra3Var);
                    t58.e(xj1Var1111111116, ra3Var, lu4VarD11111111);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var114, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i111113, ra3Var), nt6.p(ze9.m(iu4Var114, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var114, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB11118 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar114 = m7a.h0;
                    long j115 = ((ef1) qz6VarB11118.getValue()).a;
                    int i111114 = st6.a;
                    m7aVar114.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var114, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j115, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB114 = nt6.b(iu4Var114, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11118 = (nx4) objO3;
                    boolean zH116 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1114 = zH116 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1114;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK114 = ze9.k(u58.a(lu4VarB114, nx4Var11118, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD114 = o70.d(ro3.Z, false);
                    int iHashCode11111112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111112 = ra3Var.l();
                    lu4 lu4VarD11111112 = x29.d(ra3Var, lu4VarK114);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111113, ra3Var, sn4VarD114);
                    t58.e(xj1Var1111111114, ra3Var, qk5VarL11111112);
                    hi0.r(iHashCode11111112, ra3Var, xj1Var1111111115, ra3Var);
                    t58.e(xj1Var1111111116, ra3Var, lu4VarD11111112);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var116 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var116, x79.k(iu4Var114, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var117 = ra3Var;
                    ra3Var117.p(r14);
                    ra3Var117.p(r14);
                    ra3Var2 = ra3Var117;
                    break;
                case 25:
                    i6 = R.string.notification_rotation_enabled_description;
                    int i111115 = i6;
                    boolean zBooleanValue115 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB11119 = sv2.b(rv2Var, false, zBooleanValue115);
                    long jB111110 = sv2.b(rv2Var, true, zBooleanValue115);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB11119 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC11119 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA115 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var11119 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM115 = ze9.m(r48.d(u58.a(lu4VarC11119, nx4Var11119, v76VarA115, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA115 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11111113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111113 = ra3Var.l();
                    lu4 lu4VarD11111113 = x29.d(ra3Var, lu4VarM115);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111111117 = m7a.a0;
                    t58.e(xj1Var1111111117, ra3Var, f96VarA115);
                    xj1 xj1Var1111111118 = m7a.Z;
                    t58.e(xj1Var1111111118, ra3Var, qk5VarL11111113);
                    Integer numValueOf115 = Integer.valueOf(iHashCode11111113);
                    xj1 xj1Var1111111119 = m7a.b0;
                    t58.e(xj1Var1111111119, ra3Var, numValueOf115);
                    t58.d(ra3Var);
                    xj1 xj1Var11111111110 = m7a.Y;
                    t58.e(xj1Var11111111110, ra3Var, lu4VarD11111113);
                    float fFloatValue115 = ((Number) qz6VarB11119.getValue()).floatValue();
                    iu4 iu4Var115 = iu4.b;
                    s4a.b(s1a.a(iu4Var115, fFloatValue115), jB11119, jB111110, iC, ra3Var, 0);
                    lu4 lu4VarC111110 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var115, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB11119.getValue()).floatValue()), true);
                    hh1 hh1VarA115 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11111114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111114 = ra3Var.l();
                    lu4 lu4VarD11111114 = x29.d(ra3Var, lu4VarC111110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111117, ra3Var, hh1VarA115);
                    t58.e(xj1Var1111111118, ra3Var, qk5VarL11111114);
                    hi0.r(iHashCode11111114, ra3Var, xj1Var1111111119, ra3Var);
                    t58.e(xj1Var11111111110, ra3Var, lu4VarD11111114);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var115, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i111115, ra3Var), nt6.p(ze9.m(iu4Var115, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var115, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB111110 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar115 = m7a.h0;
                    long j116 = ((ef1) qz6VarB111110.getValue()).a;
                    int i111116 = st6.a;
                    m7aVar115.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var115, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j116, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB115 = nt6.b(iu4Var115, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111110 = (nx4) objO3;
                    boolean zH117 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1115 = zH117 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1115;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK115 = ze9.k(u58.a(lu4VarB115, nx4Var111110, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD115 = o70.d(ro3.Z, false);
                    int iHashCode11111115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111115 = ra3Var.l();
                    lu4 lu4VarD11111115 = x29.d(ra3Var, lu4VarK115);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111117, ra3Var, sn4VarD115);
                    t58.e(xj1Var1111111118, ra3Var, qk5VarL11111115);
                    hi0.r(iHashCode11111115, ra3Var, xj1Var1111111119, ra3Var);
                    t58.e(xj1Var11111111110, ra3Var, lu4VarD11111115);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var117 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var117, x79.k(iu4Var115, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var118 = ra3Var;
                    ra3Var118.p(r14);
                    ra3Var118.p(r14);
                    ra3Var2 = ra3Var118;
                    break;
                case 26:
                    i6 = R.string.notification_rotation_disabled_description;
                    int i111117 = i6;
                    boolean zBooleanValue116 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB111111 = sv2.b(rv2Var, false, zBooleanValue116);
                    long jB111112 = sv2.b(rv2Var, true, zBooleanValue116);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB111111 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC111111 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA116 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111111 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM116 = ze9.m(r48.d(u58.a(lu4VarC111111, nx4Var111111, v76VarA116, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA116 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11111116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111116 = ra3Var.l();
                    lu4 lu4VarD11111116 = x29.d(ra3Var, lu4VarM116);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11111111111 = m7a.a0;
                    t58.e(xj1Var11111111111, ra3Var, f96VarA116);
                    xj1 xj1Var11111111112 = m7a.Z;
                    t58.e(xj1Var11111111112, ra3Var, qk5VarL11111116);
                    Integer numValueOf116 = Integer.valueOf(iHashCode11111116);
                    xj1 xj1Var11111111113 = m7a.b0;
                    t58.e(xj1Var11111111113, ra3Var, numValueOf116);
                    t58.d(ra3Var);
                    xj1 xj1Var11111111114 = m7a.Y;
                    t58.e(xj1Var11111111114, ra3Var, lu4VarD11111116);
                    float fFloatValue116 = ((Number) qz6VarB111111.getValue()).floatValue();
                    iu4 iu4Var116 = iu4.b;
                    s4a.b(s1a.a(iu4Var116, fFloatValue116), jB111111, jB111112, iC, ra3Var, 0);
                    lu4 lu4VarC111112 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var116, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB111111.getValue()).floatValue()), true);
                    hh1 hh1VarA116 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode11111117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111117 = ra3Var.l();
                    lu4 lu4VarD11111117 = x29.d(ra3Var, lu4VarC111112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111111111, ra3Var, hh1VarA116);
                    t58.e(xj1Var11111111112, ra3Var, qk5VarL11111117);
                    hi0.r(iHashCode11111117, ra3Var, xj1Var11111111113, ra3Var);
                    t58.e(xj1Var11111111114, ra3Var, lu4VarD11111117);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var116, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i111117, ra3Var), nt6.p(ze9.m(iu4Var116, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var116, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB111112 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar116 = m7a.h0;
                    long j117 = ((ef1) qz6VarB111112.getValue()).a;
                    int i111118 = st6.a;
                    m7aVar116.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var116, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j117, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB116 = nt6.b(iu4Var116, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111112 = (nx4) objO3;
                    boolean zH118 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1116 = zH118 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1116;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK116 = ze9.k(u58.a(lu4VarB116, nx4Var111112, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD116 = o70.d(ro3.Z, false);
                    int iHashCode11111118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111118 = ra3Var.l();
                    lu4 lu4VarD11111118 = x29.d(ra3Var, lu4VarK116);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111111111, ra3Var, sn4VarD116);
                    t58.e(xj1Var11111111112, ra3Var, qk5VarL11111118);
                    hi0.r(iHashCode11111118, ra3Var, xj1Var11111111113, ra3Var);
                    t58.e(xj1Var11111111114, ra3Var, lu4VarD11111118);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var118 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var118, x79.k(iu4Var116, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var119 = ra3Var;
                    ra3Var119.p(r14);
                    ra3Var119.p(r14);
                    ra3Var2 = ra3Var119;
                    break;
                case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                    i6 = R.string.notification_battery_saver_enabled_description;
                    int i111119 = i6;
                    boolean zBooleanValue117 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB111113 = sv2.b(rv2Var, false, zBooleanValue117);
                    long jB111114 = sv2.b(rv2Var, true, zBooleanValue117);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB111113 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC111113 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA117 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111113 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM117 = ze9.m(r48.d(u58.a(lu4VarC111113, nx4Var111113, v76VarA117, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA117 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode11111119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL11111119 = ra3Var.l();
                    lu4 lu4VarD11111119 = x29.d(ra3Var, lu4VarM117);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11111111115 = m7a.a0;
                    t58.e(xj1Var11111111115, ra3Var, f96VarA117);
                    xj1 xj1Var11111111116 = m7a.Z;
                    t58.e(xj1Var11111111116, ra3Var, qk5VarL11111119);
                    Integer numValueOf117 = Integer.valueOf(iHashCode11111119);
                    xj1 xj1Var11111111117 = m7a.b0;
                    t58.e(xj1Var11111111117, ra3Var, numValueOf117);
                    t58.d(ra3Var);
                    xj1 xj1Var11111111118 = m7a.Y;
                    t58.e(xj1Var11111111118, ra3Var, lu4VarD11111119);
                    float fFloatValue117 = ((Number) qz6VarB111113.getValue()).floatValue();
                    iu4 iu4Var117 = iu4.b;
                    s4a.b(s1a.a(iu4Var117, fFloatValue117), jB111113, jB111114, iC, ra3Var, 0);
                    lu4 lu4VarC111114 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var117, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB111113.getValue()).floatValue()), true);
                    hh1 hh1VarA117 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111111110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111110 = ra3Var.l();
                    lu4 lu4VarD111111110 = x29.d(ra3Var, lu4VarC111114);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111111115, ra3Var, hh1VarA117);
                    t58.e(xj1Var11111111116, ra3Var, qk5VarL111111110);
                    hi0.r(iHashCode111111110, ra3Var, xj1Var11111111117, ra3Var);
                    t58.e(xj1Var11111111118, ra3Var, lu4VarD111111110);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var117, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i111119, ra3Var), nt6.p(ze9.m(iu4Var117, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var117, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB111114 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar117 = m7a.h0;
                    long j118 = ((ef1) qz6VarB111114.getValue()).a;
                    int i1111110 = st6.a;
                    m7aVar117.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var117, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j118, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB117 = nt6.b(iu4Var117, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111114 = (nx4) objO3;
                    boolean zH119 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1117 = zH119 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1117;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK117 = ze9.k(u58.a(lu4VarB117, nx4Var111114, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD117 = o70.d(ro3.Z, false);
                    int iHashCode111111111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111111 = ra3Var.l();
                    lu4 lu4VarD111111111 = x29.d(ra3Var, lu4VarK117);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111111115, ra3Var, sn4VarD117);
                    t58.e(xj1Var11111111116, ra3Var, qk5VarL111111111);
                    hi0.r(iHashCode111111111, ra3Var, xj1Var11111111117, ra3Var);
                    t58.e(xj1Var11111111118, ra3Var, lu4VarD111111111);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var119 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var119, x79.k(iu4Var117, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1110 = ra3Var;
                    ra3Var1110.p(r14);
                    ra3Var1110.p(r14);
                    ra3Var2 = ra3Var1110;
                    break;
                case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                    i6 = R.string.notification_battery_saver_disabled_description;
                    int i1111111 = i6;
                    boolean zBooleanValue118 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB111115 = sv2.b(rv2Var, false, zBooleanValue118);
                    long jB111116 = sv2.b(rv2Var, true, zBooleanValue118);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB111115 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC111115 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA118 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111115 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM118 = ze9.m(r48.d(u58.a(lu4VarC111115, nx4Var111115, v76VarA118, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA118 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode111111112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111112 = ra3Var.l();
                    lu4 lu4VarD111111112 = x29.d(ra3Var, lu4VarM118);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var11111111119 = m7a.a0;
                    t58.e(xj1Var11111111119, ra3Var, f96VarA118);
                    xj1 xj1Var111111111110 = m7a.Z;
                    t58.e(xj1Var111111111110, ra3Var, qk5VarL111111112);
                    Integer numValueOf118 = Integer.valueOf(iHashCode111111112);
                    xj1 xj1Var111111111111 = m7a.b0;
                    t58.e(xj1Var111111111111, ra3Var, numValueOf118);
                    t58.d(ra3Var);
                    xj1 xj1Var111111111112 = m7a.Y;
                    t58.e(xj1Var111111111112, ra3Var, lu4VarD111111112);
                    float fFloatValue118 = ((Number) qz6VarB111115.getValue()).floatValue();
                    iu4 iu4Var118 = iu4.b;
                    s4a.b(s1a.a(iu4Var118, fFloatValue118), jB111115, jB111116, iC, ra3Var, 0);
                    lu4 lu4VarC111116 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var118, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB111115.getValue()).floatValue()), true);
                    hh1 hh1VarA118 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111111113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111113 = ra3Var.l();
                    lu4 lu4VarD111111113 = x29.d(ra3Var, lu4VarC111116);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111111119, ra3Var, hh1VarA118);
                    t58.e(xj1Var111111111110, ra3Var, qk5VarL111111113);
                    hi0.r(iHashCode111111113, ra3Var, xj1Var111111111111, ra3Var);
                    t58.e(xj1Var111111111112, ra3Var, lu4VarD111111113);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var118, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1111111, ra3Var), nt6.p(ze9.m(iu4Var118, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var118, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB111116 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar118 = m7a.h0;
                    long j119 = ((ef1) qz6VarB111116.getValue()).a;
                    int i1111112 = st6.a;
                    m7aVar118.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var118, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j119, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB118 = nt6.b(iu4Var118, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111116 = (nx4) objO3;
                    boolean zH1110 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1118 = zH1110 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1118;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK118 = ze9.k(u58.a(lu4VarB118, nx4Var111116, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD118 = o70.d(ro3.Z, false);
                    int iHashCode111111114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111114 = ra3Var.l();
                    lu4 lu4VarD111111114 = x29.d(ra3Var, lu4VarK118);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var11111111119, ra3Var, sn4VarD118);
                    t58.e(xj1Var111111111110, ra3Var, qk5VarL111111114);
                    hi0.r(iHashCode111111114, ra3Var, xj1Var111111111111, ra3Var);
                    t58.e(xj1Var111111111112, ra3Var, lu4VarD111111114);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var1110 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var1110, x79.k(iu4Var118, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1111 = ra3Var;
                    ra3Var1111.p(r14);
                    ra3Var1111.p(r14);
                    ra3Var2 = ra3Var1111;
                    break;
                case 29:
                    i6 = R.string.notification_location_enabled_description;
                    int i1111113 = i6;
                    boolean zBooleanValue119 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB111117 = sv2.b(rv2Var, false, zBooleanValue119);
                    long jB111118 = sv2.b(rv2Var, true, zBooleanValue119);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB111117 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC111117 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA119 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111117 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM119 = ze9.m(r48.d(u58.a(lu4VarC111117, nx4Var111117, v76VarA119, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA119 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode111111115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111115 = ra3Var.l();
                    lu4 lu4VarD111111115 = x29.d(ra3Var, lu4VarM119);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111111111113 = m7a.a0;
                    t58.e(xj1Var111111111113, ra3Var, f96VarA119);
                    xj1 xj1Var111111111114 = m7a.Z;
                    t58.e(xj1Var111111111114, ra3Var, qk5VarL111111115);
                    Integer numValueOf119 = Integer.valueOf(iHashCode111111115);
                    xj1 xj1Var111111111115 = m7a.b0;
                    t58.e(xj1Var111111111115, ra3Var, numValueOf119);
                    t58.d(ra3Var);
                    xj1 xj1Var111111111116 = m7a.Y;
                    t58.e(xj1Var111111111116, ra3Var, lu4VarD111111115);
                    float fFloatValue119 = ((Number) qz6VarB111117.getValue()).floatValue();
                    iu4 iu4Var119 = iu4.b;
                    s4a.b(s1a.a(iu4Var119, fFloatValue119), jB111117, jB111118, iC, ra3Var, 0);
                    lu4 lu4VarC111118 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var119, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB111117.getValue()).floatValue()), true);
                    hh1 hh1VarA119 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111111116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111116 = ra3Var.l();
                    lu4 lu4VarD111111116 = x29.d(ra3Var, lu4VarC111118);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111111113, ra3Var, hh1VarA119);
                    t58.e(xj1Var111111111114, ra3Var, qk5VarL111111116);
                    hi0.r(iHashCode111111116, ra3Var, xj1Var111111111115, ra3Var);
                    t58.e(xj1Var111111111116, ra3Var, lu4VarD111111116);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var119, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1111113, ra3Var), nt6.p(ze9.m(iu4Var119, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var119, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB111118 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar119 = m7a.h0;
                    long j1110 = ((ef1) qz6VarB111118.getValue()).a;
                    int i1111114 = st6.a;
                    m7aVar119.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var119, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j1110, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB119 = nt6.b(iu4Var119, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111118 = (nx4) objO3;
                    boolean zH1111 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z1119 = zH1111 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z1119;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK119 = ze9.k(u58.a(lu4VarB119, nx4Var111118, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD119 = o70.d(ro3.Z, false);
                    int iHashCode111111117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111117 = ra3Var.l();
                    lu4 lu4VarD111111117 = x29.d(ra3Var, lu4VarK119);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111111113, ra3Var, sn4VarD119);
                    t58.e(xj1Var111111111114, ra3Var, qk5VarL111111117);
                    hi0.r(iHashCode111111117, ra3Var, xj1Var111111111115, ra3Var);
                    t58.e(xj1Var111111111116, ra3Var, lu4VarD111111117);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var1111 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var1111, x79.k(iu4Var119, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1112 = ra3Var;
                    ra3Var1112.p(r14);
                    ra3Var1112.p(r14);
                    ra3Var2 = ra3Var1112;
                    break;
                case 30:
                    i6 = R.string.notification_location_disabled_description;
                    int i1111115 = i6;
                    boolean zBooleanValue1110 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB111119 = sv2.b(rv2Var, false, zBooleanValue1110);
                    long jB1111110 = sv2.b(rv2Var, true, zBooleanValue1110);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB111119 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC111119 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA1110 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var111119 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM1110 = ze9.m(r48.d(u58.a(lu4VarC111119, nx4Var111119, v76VarA1110, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA1110 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode111111118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111118 = ra3Var.l();
                    lu4 lu4VarD111111118 = x29.d(ra3Var, lu4VarM1110);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var111111111117 = m7a.a0;
                    t58.e(xj1Var111111111117, ra3Var, f96VarA1110);
                    xj1 xj1Var111111111118 = m7a.Z;
                    t58.e(xj1Var111111111118, ra3Var, qk5VarL111111118);
                    Integer numValueOf1110 = Integer.valueOf(iHashCode111111118);
                    xj1 xj1Var111111111119 = m7a.b0;
                    t58.e(xj1Var111111111119, ra3Var, numValueOf1110);
                    t58.d(ra3Var);
                    xj1 xj1Var1111111111110 = m7a.Y;
                    t58.e(xj1Var1111111111110, ra3Var, lu4VarD111111118);
                    float fFloatValue1110 = ((Number) qz6VarB111119.getValue()).floatValue();
                    iu4 iu4Var1110 = iu4.b;
                    s4a.b(s1a.a(iu4Var1110, fFloatValue1110), jB111119, jB1111110, iC, ra3Var, 0);
                    lu4 lu4VarC1111110 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var1110, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB111119.getValue()).floatValue()), true);
                    hh1 hh1VarA1110 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode111111119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL111111119 = ra3Var.l();
                    lu4 lu4VarD111111119 = x29.d(ra3Var, lu4VarC1111110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111111117, ra3Var, hh1VarA1110);
                    t58.e(xj1Var111111111118, ra3Var, qk5VarL111111119);
                    hi0.r(iHashCode111111119, ra3Var, xj1Var111111111119, ra3Var);
                    t58.e(xj1Var1111111111110, ra3Var, lu4VarD111111119);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var1110, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1111115, ra3Var), nt6.p(ze9.m(iu4Var1110, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var1110, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1111110 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar1110 = m7a.h0;
                    long j1111 = ((ef1) qz6VarB1111110.getValue()).a;
                    int i1111116 = st6.a;
                    m7aVar1110.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var1110, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j1111, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB1110 = nt6.b(iu4Var1110, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111110 = (nx4) objO3;
                    boolean zH1112 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11110 = zH1112 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z11110;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK1110 = ze9.k(u58.a(lu4VarB1110, nx4Var1111110, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD1110 = o70.d(ro3.Z, false);
                    int iHashCode1111111110 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111110 = ra3Var.l();
                    lu4 lu4VarD1111111110 = x29.d(ra3Var, lu4VarK1110);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var111111111117, ra3Var, sn4VarD1110);
                    t58.e(xj1Var111111111118, ra3Var, qk5VarL1111111110);
                    hi0.r(iHashCode1111111110, ra3Var, xj1Var111111111119, ra3Var);
                    t58.e(xj1Var1111111111110, ra3Var, lu4VarD1111111110);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var1112 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var1112, x79.k(iu4Var1110, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1113 = ra3Var;
                    ra3Var1113.p(r14);
                    ra3Var1113.p(r14);
                    ra3Var2 = ra3Var1113;
                    break;
                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                    i6 = R.string.notification_battery_charged_description;
                    int i1111117 = i6;
                    boolean zBooleanValue1111 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1111111 = sv2.b(rv2Var, false, zBooleanValue1111);
                    long jB1111112 = sv2.b(rv2Var, true, zBooleanValue1111);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1111111 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1111111 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA1111 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111111 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM1111 = ze9.m(r48.d(u58.a(lu4VarC1111111, nx4Var1111111, v76VarA1111, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA1111 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111111111 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111111 = ra3Var.l();
                    lu4 lu4VarD1111111111 = x29.d(ra3Var, lu4VarM1111);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111111111111 = m7a.a0;
                    t58.e(xj1Var1111111111111, ra3Var, f96VarA1111);
                    xj1 xj1Var1111111111112 = m7a.Z;
                    t58.e(xj1Var1111111111112, ra3Var, qk5VarL1111111111);
                    Integer numValueOf1111 = Integer.valueOf(iHashCode1111111111);
                    xj1 xj1Var1111111111113 = m7a.b0;
                    t58.e(xj1Var1111111111113, ra3Var, numValueOf1111);
                    t58.d(ra3Var);
                    xj1 xj1Var1111111111114 = m7a.Y;
                    t58.e(xj1Var1111111111114, ra3Var, lu4VarD1111111111);
                    float fFloatValue1111 = ((Number) qz6VarB1111111.getValue()).floatValue();
                    iu4 iu4Var1111 = iu4.b;
                    s4a.b(s1a.a(iu4Var1111, fFloatValue1111), jB1111111, jB1111112, iC, ra3Var, 0);
                    lu4 lu4VarC1111112 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var1111, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1111111.getValue()).floatValue()), true);
                    hh1 hh1VarA1111 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1111111112 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111112 = ra3Var.l();
                    lu4 lu4VarD1111111112 = x29.d(ra3Var, lu4VarC1111112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111111111, ra3Var, hh1VarA1111);
                    t58.e(xj1Var1111111111112, ra3Var, qk5VarL1111111112);
                    hi0.r(iHashCode1111111112, ra3Var, xj1Var1111111111113, ra3Var);
                    t58.e(xj1Var1111111111114, ra3Var, lu4VarD1111111112);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var1111, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1111117, ra3Var), nt6.p(ze9.m(iu4Var1111, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var1111, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1111112 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar1111 = m7a.h0;
                    long j1112 = ((ef1) qz6VarB1111112.getValue()).a;
                    int i1111118 = st6.a;
                    m7aVar1111.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var1111, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j1112, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB1111 = nt6.b(iu4Var1111, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111112 = (nx4) objO3;
                    boolean zH1113 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11111 = zH1113 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z11111;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK1111 = ze9.k(u58.a(lu4VarB1111, nx4Var1111112, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD1111 = o70.d(ro3.Z, false);
                    int iHashCode1111111113 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111113 = ra3Var.l();
                    lu4 lu4VarD1111111113 = x29.d(ra3Var, lu4VarK1111);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111111111, ra3Var, sn4VarD1111);
                    t58.e(xj1Var1111111111112, ra3Var, qk5VarL1111111113);
                    hi0.r(iHashCode1111111113, ra3Var, xj1Var1111111111113, ra3Var);
                    t58.e(xj1Var1111111111114, ra3Var, lu4VarD1111111113);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var1113 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var1113, x79.k(iu4Var1111, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1114 = ra3Var;
                    ra3Var1114.p(r14);
                    ra3Var1114.p(r14);
                    ra3Var2 = ra3Var1114;
                    break;
                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                    i6 = R.string.notification_mobile_data_enabled_description;
                    int i1111119 = i6;
                    boolean zBooleanValue1112 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1111113 = sv2.b(rv2Var, false, zBooleanValue1112);
                    long jB1111114 = sv2.b(rv2Var, true, zBooleanValue1112);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1111113 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1111113 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA1112 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111113 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM1112 = ze9.m(r48.d(u58.a(lu4VarC1111113, nx4Var1111113, v76VarA1112, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA1112 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111111114 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111114 = ra3Var.l();
                    lu4 lu4VarD1111111114 = x29.d(ra3Var, lu4VarM1112);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111111111115 = m7a.a0;
                    t58.e(xj1Var1111111111115, ra3Var, f96VarA1112);
                    xj1 xj1Var1111111111116 = m7a.Z;
                    t58.e(xj1Var1111111111116, ra3Var, qk5VarL1111111114);
                    Integer numValueOf1112 = Integer.valueOf(iHashCode1111111114);
                    xj1 xj1Var1111111111117 = m7a.b0;
                    t58.e(xj1Var1111111111117, ra3Var, numValueOf1112);
                    t58.d(ra3Var);
                    xj1 xj1Var1111111111118 = m7a.Y;
                    t58.e(xj1Var1111111111118, ra3Var, lu4VarD1111111114);
                    float fFloatValue1112 = ((Number) qz6VarB1111113.getValue()).floatValue();
                    iu4 iu4Var1112 = iu4.b;
                    s4a.b(s1a.a(iu4Var1112, fFloatValue1112), jB1111113, jB1111114, iC, ra3Var, 0);
                    lu4 lu4VarC1111114 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var1112, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1111113.getValue()).floatValue()), true);
                    hh1 hh1VarA1112 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1111111115 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111115 = ra3Var.l();
                    lu4 lu4VarD1111111115 = x29.d(ra3Var, lu4VarC1111114);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111111115, ra3Var, hh1VarA1112);
                    t58.e(xj1Var1111111111116, ra3Var, qk5VarL1111111115);
                    hi0.r(iHashCode1111111115, ra3Var, xj1Var1111111111117, ra3Var);
                    t58.e(xj1Var1111111111118, ra3Var, lu4VarD1111111115);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var1112, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i1111119, ra3Var), nt6.p(ze9.m(iu4Var1112, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var1112, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1111114 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar1112 = m7a.h0;
                    long j1113 = ((ef1) qz6VarB1111114.getValue()).a;
                    int i11111110 = st6.a;
                    m7aVar1112.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var1112, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j1113, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB1112 = nt6.b(iu4Var1112, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111114 = (nx4) objO3;
                    boolean zH1114 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11112 = zH1114 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z11112;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK1112 = ze9.k(u58.a(lu4VarB1112, nx4Var1111114, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD1112 = o70.d(ro3.Z, false);
                    int iHashCode1111111116 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111116 = ra3Var.l();
                    lu4 lu4VarD1111111116 = x29.d(ra3Var, lu4VarK1112);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111111115, ra3Var, sn4VarD1112);
                    t58.e(xj1Var1111111111116, ra3Var, qk5VarL1111111116);
                    hi0.r(iHashCode1111111116, ra3Var, xj1Var1111111111117, ra3Var);
                    t58.e(xj1Var1111111111118, ra3Var, lu4VarD1111111116);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var1114 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var1114, x79.k(iu4Var1112, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1115 = ra3Var;
                    ra3Var1115.p(r14);
                    ra3Var1115.p(r14);
                    ra3Var2 = ra3Var1115;
                    break;
                case 33:
                    i6 = R.string.notification_mobile_data_disabled_description;
                    int i11111111 = i6;
                    boolean zBooleanValue1113 = ((Boolean) ra3Var3.j(xq7.g)).booleanValue();
                    long jB1111115 = sv2.b(rv2Var, false, zBooleanValue1113);
                    long jB1111116 = sv2.b(rv2Var, true, zBooleanValue1113);
                    if (z) {
                        f = 1.0f;
                    } else {
                        f = 0.5f;
                    }
                    i3 = i2;
                    qz6 qz6VarB1111115 = wj.b(f, null, null, ra3Var, 0, 30);
                    lu4 lu4VarC1111115 = j99.c(ln8.e(lu4Var, mo6Var));
                    v76 v76VarA1113 = k76.a(0L, null, 255);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111115 = (nx4) objO;
                    if ((57344 & i3) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i4 = i3 & 7168;
                    if (i4 == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z2 | z3;
                    objO2 = ra3Var.O();
                    if (z4) {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    } else {
                        objO2 = new ia1(2, z83Var, z);
                        ra3Var.k0(objO2);
                    }
                    lu4 lu4VarM1113 = ze9.m(r48.d(u58.a(lu4VarC1111115, nx4Var1111115, v76VarA1113, false, null, (x83) objO2, 28), p58.f(ra3Var).D, mo6Var), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    f96 f96VarA1113 = e96.a(i18.a, ro3.f0, ra3Var, 48);
                    int iHashCode1111111117 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111117 = ra3Var.l();
                    lu4 lu4VarD1111111117 = x29.d(ra3Var, lu4VarM1113);
                    qk1.h.getClass();
                    ra3Var.e0();
                    z5 = ra3Var.S;
                    x83Var = u64.M0;
                    if (z5) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    xj1 xj1Var1111111111119 = m7a.a0;
                    t58.e(xj1Var1111111111119, ra3Var, f96VarA1113);
                    xj1 xj1Var11111111111110 = m7a.Z;
                    t58.e(xj1Var11111111111110, ra3Var, qk5VarL1111111117);
                    Integer numValueOf1113 = Integer.valueOf(iHashCode1111111117);
                    xj1 xj1Var11111111111111 = m7a.b0;
                    t58.e(xj1Var11111111111111, ra3Var, numValueOf1113);
                    t58.d(ra3Var);
                    xj1 xj1Var11111111111112 = m7a.Y;
                    t58.e(xj1Var11111111111112, ra3Var, lu4VarD1111111117);
                    float fFloatValue1113 = ((Number) qz6VarB1111115.getValue()).floatValue();
                    iu4 iu4Var1113 = iu4.b;
                    s4a.b(s1a.a(iu4Var1113, fFloatValue1113), jB1111115, jB1111116, iC, ra3Var, 0);
                    lu4 lu4VarC1111116 = hi0.c(1.0f, s1a.a(nt6.p(ze9.m(iu4Var1113, 16.0f, 16.0f, 0.0f, 16.0f, 4), 3), ((Number) qz6VarB1111115.getValue()).floatValue()), true);
                    hh1 hh1VarA1113 = gh1.a(i18.c, ro3.h0, ra3Var, 0);
                    int iHashCode1111111118 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111118 = ra3Var.l();
                    lu4 lu4VarD1111111118 = x29.d(ra3Var, lu4VarC1111116);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111111119, ra3Var, hh1VarA1113);
                    t58.e(xj1Var11111111111110, ra3Var, qk5VarL1111111118);
                    hi0.r(iHashCode1111111118, ra3Var, xj1Var11111111111111, ra3Var);
                    t58.e(xj1Var11111111111112, ra3Var, lu4VarD1111111118);
                    nc7.b(p6a.c(iD, ra3Var), nt6.p(iu4Var1113, 2), p58.f(ra3Var).q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, p58.g(ra3Var).k, ra3Var, 48, 0, 131064);
                    nc7.b(p6a.c(i11111111, ra3Var), nt6.p(ze9.m(iu4Var1113, 0.0f, 4.0f, 0.0f, 0.0f, 13), 2), p58.f(ra3Var).s, null, 0L, n63.a0, null, 0L, null, 0L, 0, false, 0, 0, hd7.a(p58.g(ra3Var).k, 0L, jaa.f(14), null, null, 0L, 0L, null, null, 0, 16777213), ra3Var, 1572864, 0, 131000);
                    do4.b(ih1.a, oz3.d(bool, Boolean.FALSE), x79.e(iu4Var1113, 4.0f, 0.0f, 0.0f, ra3Var, 14), null, null, null, nz8.b, ra3Var, 1572870, 28);
                    ra3Var.p(true);
                    if (z) {
                        ra3Var.a0(451074268);
                        j = p58.f(ra3Var).B;
                        z6 = false;
                    } else {
                        z6 = false;
                        ra3Var.a0(451075733);
                        j = p58.f(ra3Var).A;
                    }
                    ra3Var.p(z6);
                    qz6 qz6VarB1111116 = at6.b(j, null, null, ra3Var, 0, 14);
                    m7a m7aVar1113 = m7a.h0;
                    long j1114 = ((ef1) qz6VarB1111116.getValue()).a;
                    int i11111112 = st6.a;
                    m7aVar1113.n(ln8.e(nt6.n(ze9.m(nt6.e(iu4Var1113, 40.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14), 2.0f), t86.a(100)), 0.0f, j1114, ra3Var, 3072);
                    dt7Var = (dt7) ra3Var.j(xq7.f);
                    lu4 lu4VarB1113 = nt6.b(iu4Var1113, 1.0f);
                    objO3 = ra3Var.O();
                    if (objO3 == obj) {
                        objO3 = hi0.e(ra3Var);
                    }
                    nx4 nx4Var1111116 = (nx4) objO3;
                    boolean zH1115 = ra3Var.h(dt7Var);
                    i5 = i3 & 458752;
                    if (i5 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11113 = zH1115 | z7;
                    if (i4 == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z8 | z11113;
                    objO4 = ra3Var.O();
                    if (z9) {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    } else {
                        objO4 = new yv2(dt7Var, z83Var2, z, 0);
                        ra3Var.k0(objO4);
                    }
                    lu4 lu4VarK1113 = ze9.k(u58.a(lu4VarB1113, nx4Var1111116, null, false, null, (x83) objO4, 28), 16.0f, 0.0f, 2);
                    sn4 sn4VarD1113 = o70.d(ro3.Z, false);
                    int iHashCode1111111119 = Long.hashCode(ra3Var.T);
                    qk5 qk5VarL1111111119 = ra3Var.l();
                    lu4 lu4VarD1111111119 = x29.d(ra3Var, lu4VarK1113);
                    ra3Var.e0();
                    if (ra3Var.S) {
                        ra3Var.k(x83Var);
                    } else {
                        ra3Var.n0();
                    }
                    t58.e(xj1Var1111111111119, ra3Var, sn4VarD1113);
                    t58.e(xj1Var11111111111110, ra3Var, qk5VarL1111111119);
                    hi0.r(iHashCode1111111119, ra3Var, xj1Var11111111111111, ra3Var);
                    t58.e(xj1Var11111111111112, ra3Var, lu4VarD1111111119);
                    if (i5 == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zH = ra3Var.h(dt7Var) | z10;
                    objO5 = ra3Var.O();
                    if (zH) {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    } else {
                        r14 = 1;
                        objO5 = new gl2(z83Var2, dt7Var, 1);
                        ra3Var.k0(objO5);
                    }
                    z83 z83Var1115 = (z83) objO5;
                    zH2 = ra3Var.h(dt7Var);
                    objO6 = ra3Var.O();
                    if (zH2) {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    } else {
                        objO6 = new a51(dt7Var, 8);
                        ra3Var.k0(objO6);
                    }
                    et9.a(z, z83Var1115, x79.k(iu4Var1113, (x83) objO6), i29.c(-1306208572, new io2(r14, z), ra3Var), false, null, ra3Var, ((i3 >> 9) & 14) | 3072);
                    ra3 ra3Var1116 = ra3Var;
                    ra3Var1116.p(r14);
                    ra3Var1116.p(r14);
                    ra3Var2 = ra3Var1116;
                    break;
                default:
                    ev2.m();
                    break;
            }
            return;
        }
        ra3Var3.U();
        ra3Var2 = ra3Var3;
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new k20(lu4Var, rv2Var, bool, z, z83Var, z83Var2, i, 3);
        }
    }

    public static final void b(cw2 cw2Var, final q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        final cw2 cw2Var2;
        int i2;
        cw2 cw2Var3;
        ra3Var.c0(109952517);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    cw2 cw2Var4 = (cw2) fz8.c(m26.a(cw2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i3 & (-15);
                    cw2Var3 = cw2Var4;
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                cw2Var3 = cw2Var;
            }
            ra3Var.q();
            final Context context = (Context) ra3Var.j(id.b);
            final oy4 oy4VarC = a5a.c(cw2Var3.c, ra3Var);
            final oy4 oy4VarC2 = a5a.c(cw2Var3.e, ra3Var);
            final oy4 oy4VarC3 = a5a.c(cw2Var3.f, ra3Var);
            final oy4 oy4VarC4 = a5a.c(cw2Var3.u, ra3Var);
            final oy4 oy4VarC5 = a5a.c(cw2Var3.v, ra3Var);
            final oy4 oy4VarC6 = a5a.c(cw2Var3.w, ra3Var);
            final oy4 oy4VarC7 = a5a.c(cw2Var3.x, ra3Var);
            final oy4 oy4VarC8 = a5a.c(cw2Var3.y, ra3Var);
            final oy4 oy4VarC9 = a5a.c(cw2Var3.o, ra3Var);
            final oy4 oy4VarC10 = a5a.c(cw2Var3.p, ra3Var);
            final oy4 oy4VarC11 = a5a.c(cw2Var3.q, ra3Var);
            final oy4 oy4VarC12 = a5a.c(cw2Var3.r, ra3Var);
            final oy4 oy4VarC13 = a5a.c(cw2Var3.z, ra3Var);
            final oy4 oy4VarC14 = a5a.c(cw2Var3.A, ra3Var);
            final oy4 oy4VarC15 = a5a.c(cw2Var3.B, ra3Var);
            final oy4 oy4VarC16 = a5a.c(cw2Var3.C, ra3Var);
            final oy4 oy4VarC17 = a5a.c(cw2Var3.D, ra3Var);
            final oy4 oy4VarC18 = a5a.c(cw2Var3.E, ra3Var);
            final oy4 oy4VarC19 = a5a.c(cw2Var3.F, ra3Var);
            final oy4 oy4VarC20 = a5a.c(cw2Var3.G, ra3Var);
            final oy4 oy4VarC21 = a5a.c(cw2Var3.H, ra3Var);
            final oy4 oy4VarC22 = a5a.c(cw2Var3.I, ra3Var);
            final oy4 oy4VarC23 = a5a.c(cw2Var3.s, ra3Var);
            int i4 = i2;
            final oy4 oy4VarC24 = a5a.c(cw2Var3.t, ra3Var);
            final oy4 oy4VarC25 = a5a.c(cw2Var3.J, ra3Var);
            final oy4 oy4VarC26 = a5a.c(cw2Var3.K, ra3Var);
            final oy4 oy4VarC27 = a5a.c(cw2Var3.n, ra3Var);
            final oy4 oy4VarC28 = a5a.c(cw2Var3.L, ra3Var);
            final oy4 oy4VarC29 = a5a.c(cw2Var3.g, ra3Var);
            final oy4 oy4VarC30 = a5a.c(cw2Var3.h, ra3Var);
            final oy4 oy4VarC31 = a5a.c(cw2Var3.i, ra3Var);
            final oy4 oy4VarC32 = a5a.c(cw2Var3.j, ra3Var);
            final oy4 oy4VarC33 = a5a.c(cw2Var3.k, ra3Var);
            final oy4 oy4VarC34 = a5a.c(cw2Var3.l, ra3Var);
            final oy4 oy4VarC35 = a5a.c(cw2Var3.m, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(null);
                ra3Var.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            cw2 cw2Var5 = cw2Var3;
            xl4.b(cw2Var3.N, q05Var, ra3Var, i4 & 112);
            boolean zH = ra3Var.h(context);
            Object objO2 = ra3Var.O();
            if (zH || objO2 == lo8Var) {
                objO2 = new td0(oy4Var, context, 2);
                ra3Var.k0(objO2);
            }
            xq7.c((x83) objO2, ra3Var, 0);
            cw2Var2 = cw2Var5;
            o93 o93Var = new o93() { // from class: xv2
                /* JADX WARN: Code duplicated, block: B:49:0x0331  */
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    lo8 lo8Var2;
                    Object objO3;
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ih1) obj).getClass();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        q05 q05Var2 = q05Var;
                        boolean zH2 = ra3Var3.h(q05Var2);
                        Object objO4 = ra3Var3.O();
                        lo8 lo8Var3 = wk1.a;
                        if (zH2 || objO4 == lo8Var3) {
                            objO4 = new u5(q05Var2, 20);
                            ra3Var3.k0(objO4);
                        }
                        x83 x83Var = (x83) objO4;
                        final cw2 cw2Var6 = cw2Var2;
                        boolean zH3 = ra3Var3.h(cw2Var6);
                        Object objO5 = ra3Var3.O();
                        if (zH3 || objO5 == lo8Var3) {
                            objO5 = new vv2(cw2Var6, 3);
                            ra3Var3.k0(objO5);
                        }
                        k49.a(R.string.main_screen_mini_capsule_events, true, x83Var, (x83) objO5, null, ra3Var3, 48, 32);
                        sd6 sd6Var = (sd6) ra3Var3.j(xq7.d);
                        final int iB = ym1.b(ra3Var3);
                        Object objO6 = ra3Var3.O();
                        if (objO6 == lo8Var3) {
                            objO6 = a5a.k(new ch2(0.0f));
                            ra3Var3.k0(objO6);
                        }
                        oy4 oy4Var2 = (oy4) objO6;
                        xz2 xz2Var = nt6.c;
                        sn4 sn4VarD = o70.d(ro3.V, false);
                        int iHashCode = Long.hashCode(ra3Var3.T);
                        qk5 qk5VarL = ra3Var3.l();
                        lu4 lu4VarD = x29.d(ra3Var3, xz2Var);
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
                        t58.e(m7a.Y, ra3Var3, lu4VarD);
                        qz6 qz6VarA = wj.a(ch2.b(((ch2) oy4Var2.getValue()).U, 0.0f) ? sd6Var.j : ((ch2) oy4Var2.getValue()).U, null, null, ra3Var3, 0, 14);
                        v94 v94VarA = y94.a(0, 0, 3, ra3Var3);
                        float f = st6.d / 2.0f;
                        iu4 iu4Var = iu4.b;
                        lu4 lu4VarO = x79.o(iu4Var, f);
                        wf5 wf5VarD = ze9.d(0.0f, 0.0f, 0.0f, 22.0f + ((ch2) qz6VarA.getValue()).U, 7);
                        final qz6 qz6Var = oy4VarC29;
                        boolean zF = ra3Var3.f(qz6Var);
                        final qz6 qz6Var2 = oy4VarC3;
                        boolean zF2 = zF | ra3Var3.f(qz6Var2);
                        final qz6 qz6Var3 = oy4VarC4;
                        boolean zF3 = zF2 | ra3Var3.f(qz6Var3);
                        final qz6 qz6Var4 = oy4VarC13;
                        boolean zF4 = zF3 | ra3Var3.f(qz6Var4);
                        final qz6 qz6Var5 = oy4VarC14;
                        boolean zF5 = zF4 | ra3Var3.f(qz6Var5);
                        final qz6 qz6Var6 = oy4VarC15;
                        boolean zF6 = zF5 | ra3Var3.f(qz6Var6);
                        final qz6 qz6Var7 = oy4VarC16;
                        boolean zF7 = zF6 | ra3Var3.f(qz6Var7);
                        final qz6 qz6Var8 = oy4VarC21;
                        boolean zF8 = zF7 | ra3Var3.f(qz6Var8);
                        final qz6 qz6Var9 = oy4VarC22;
                        boolean zF9 = zF8 | ra3Var3.f(qz6Var9);
                        final qz6 qz6Var10 = oy4VarC23;
                        boolean zF10 = zF9 | ra3Var3.f(qz6Var10);
                        final qz6 qz6Var11 = oy4VarC24;
                        boolean zF11 = zF10 | ra3Var3.f(qz6Var11);
                        final qz6 qz6Var12 = oy4VarC19;
                        boolean zF12 = zF11 | ra3Var3.f(qz6Var12);
                        final qz6 qz6Var13 = oy4VarC20;
                        boolean zF13 = zF12 | ra3Var3.f(qz6Var13);
                        final qz6 qz6Var14 = oy4VarC17;
                        boolean zF14 = zF13 | ra3Var3.f(qz6Var14);
                        final qz6 qz6Var15 = oy4VarC18;
                        boolean zF15 = zF14 | ra3Var3.f(qz6Var15);
                        final qz6 qz6Var16 = oy4VarC5;
                        boolean zF16 = zF15 | ra3Var3.f(qz6Var16);
                        final qz6 qz6Var17 = oy4VarC6;
                        boolean zF17 = zF16 | ra3Var3.f(qz6Var17);
                        final qz6 qz6Var18 = oy4VarC7;
                        boolean zF18 = zF17 | ra3Var3.f(qz6Var18);
                        final qz6 qz6Var19 = oy4VarC8;
                        boolean zF19 = zF18 | ra3Var3.f(qz6Var19);
                        final qz6 qz6Var20 = oy4VarC9;
                        boolean zF20 = zF19 | ra3Var3.f(qz6Var20);
                        final qz6 qz6Var21 = oy4VarC10;
                        boolean zF21 = zF20 | ra3Var3.f(qz6Var21);
                        final qz6 qz6Var22 = oy4VarC11;
                        boolean zF22 = zF21 | ra3Var3.f(qz6Var22);
                        final qz6 qz6Var23 = oy4VarC12;
                        boolean zF23 = zF22 | ra3Var3.f(qz6Var23);
                        final qz6 qz6Var24 = oy4VarC25;
                        boolean zF24 = zF23 | ra3Var3.f(qz6Var24);
                        final qz6 qz6Var25 = oy4VarC30;
                        boolean zF25 = zF24 | ra3Var3.f(qz6Var25);
                        final qz6 qz6Var26 = oy4VarC31;
                        boolean zF26 = zF25 | ra3Var3.f(qz6Var26);
                        final qz6 qz6Var27 = oy4VarC27;
                        boolean zF27 = zF26 | ra3Var3.f(qz6Var27);
                        final qz6 qz6Var28 = oy4VarC35;
                        boolean zF28 = zF27 | ra3Var3.f(qz6Var28);
                        final qz6 qz6Var29 = oy4VarC32;
                        boolean zF29 = zF28 | ra3Var3.f(qz6Var29);
                        final qz6 qz6Var30 = oy4VarC33;
                        boolean zF30 = zF29 | ra3Var3.f(qz6Var30);
                        final qz6 qz6Var31 = oy4VarC26;
                        boolean zF31 = zF30 | ra3Var3.f(qz6Var31);
                        final qz6 qz6Var32 = oy4VarC28;
                        boolean zF32 = zF31 | ra3Var3.f(qz6Var32);
                        final qz6 qz6Var33 = oy4VarC34;
                        boolean zF33 = zF32 | ra3Var3.f(qz6Var33) | ra3Var3.d(iB) | ra3Var3.h(cw2Var6);
                        Object objO7 = ra3Var3.O();
                        if (zF33 || objO7 == lo8Var3) {
                            final oy4 oy4Var3 = oy4Var;
                            objO7 = new z83() { // from class: zv2
                                @Override // defpackage.z83
                                public final Object n(Object obj4) {
                                    j94 j94Var = (j94) obj4;
                                    j94Var.getClass();
                                    j94.g(j94Var, "hint", nz8.a, 2);
                                    Boolean bool = (Boolean) oy4Var3.getValue();
                                    pd4 pd4VarG = qz8.g();
                                    boolean zBooleanValue = ((Boolean) qz6Var.getValue()).booleanValue();
                                    Boolean bool2 = Boolean.TRUE;
                                    pd4VarG.add(new cv2(R.string.title_other, qz8.k(qz8.k(new bv2(rv2.f0, zBooleanValue, bool2)))));
                                    int i5 = 1;
                                    pd4VarG.add(new cv2(R.string.notification_charging_group_title, qz8.l(qz8.l(new bv2(rv2.V, ((Boolean) qz6Var2.getValue()).booleanValue(), bool2), new bv2(rv2.e0, ((Boolean) qz6Var3.getValue()).booleanValue(), bool2)), qz8.l(new bv2(rv2.X, ((Boolean) qz6Var4.getValue()).booleanValue(), bool2), new bv2(rv2.z0, ((Boolean) qz6Var5.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_battery_saver_group_title, qz8.k(qz8.l(new bv2(rv2.v0, ((Boolean) qz6Var6.getValue()).booleanValue(), bool2), new bv2(rv2.w0, ((Boolean) qz6Var7.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_wifi_group_title, qz8.k(qz8.l(new bv2(rv2.Y, ((Boolean) qz6Var8.getValue()).booleanValue(), bool2), new bv2(rv2.d0, ((Boolean) qz6Var9.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_mobile_data_group_title, qz8.k(qz8.l(new bv2(rv2.A0, ((Boolean) qz6Var10.getValue()).booleanValue(), bool2), new bv2(rv2.B0, ((Boolean) qz6Var11.getValue()).booleanValue(), bool2)))));
                                    if (Build.VERSION.SDK_INT >= 36) {
                                        pd4VarG.add(new cv2(R.string.event_hotspot, qz8.k(qz8.l(new bv2(rv2.k0, ((Boolean) qz6Var12.getValue()).booleanValue(), bool2), new bv2(rv2.l0, ((Boolean) qz6Var13.getValue()).booleanValue(), bool2)))));
                                    }
                                    pd4VarG.add(new cv2(R.string.event_vpn, qz8.k(qz8.l(new bv2(rv2.m0, ((Boolean) qz6Var14.getValue()).booleanValue(), bool2), new bv2(rv2.n0, ((Boolean) qz6Var15.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_headphones_group_title, qz8.l(qz8.l(new bv2(rv2.W, ((Boolean) qz6Var16.getValue()).booleanValue(), bool), new bv2(rv2.c0, ((Boolean) qz6Var17.getValue()).booleanValue(), bool)), qz8.l(new bv2(rv2.p0, ((Boolean) qz6Var18.getValue()).booleanValue(), bool2), new bv2(rv2.q0, ((Boolean) qz6Var19.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_airplane_group_title, qz8.k(qz8.l(new bv2(rv2.i0, ((Boolean) qz6Var20.getValue()).booleanValue(), bool2), new bv2(rv2.j0, ((Boolean) qz6Var21.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_location_group_title, qz8.k(qz8.l(new bv2(rv2.x0, ((Boolean) qz6Var22.getValue()).booleanValue(), bool2), new bv2(rv2.y0, ((Boolean) qz6Var23.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_volume_group_title, qz8.l(qz8.k(new bv2(rv2.Z, ((Boolean) qz6Var24.getValue()).booleanValue(), bool2)), qz8.l(new bv2(rv2.r0, ((Boolean) qz6Var25.getValue()).booleanValue(), bool2), new bv2(rv2.s0, ((Boolean) qz6Var26.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_display_group_title, qz8.k(qz8.l(new bv2(rv2.h0, ((Boolean) qz6Var27.getValue()).booleanValue(), bool2), new bv2(rv2.o0, ((Boolean) qz6Var28.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_rotation_group_title, qz8.k(qz8.l(new bv2(rv2.t0, ((Boolean) qz6Var29.getValue()).booleanValue(), bool2), new bv2(rv2.u0, ((Boolean) qz6Var30.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_usb_group_title, qz8.k(qz8.l(new bv2(rv2.a0, ((Boolean) qz6Var31.getValue()).booleanValue(), bool2), new bv2(rv2.b0, ((Boolean) qz6Var32.getValue()).booleanValue(), bool2)))));
                                    pd4VarG.add(new cv2(R.string.notification_third_party_apps, qz8.k(qz8.k(new bv2(rv2.g0, ((Boolean) qz6Var33.getValue()).booleanValue(), bool2)))));
                                    ListIterator listIterator = qz8.f(pd4VarG).listIterator(0);
                                    while (true) {
                                        hk3 hk3Var = (hk3) listIterator;
                                        if (!hk3Var.hasNext()) {
                                            return mm7.a;
                                        }
                                        cv2 cv2Var = (cv2) hk3Var.next();
                                        j94.g(j94Var, Integer.valueOf(cv2Var.a), new ij1(602261552, true, new g8(12, cv2Var)), 2);
                                        ym1.c(j94Var, cv2Var.b, iB, new sd2(16), new ij1(1865411605, true, new jp2(cw2Var6, i5)));
                                    }
                                }
                            };
                            ra3Var3.k0(objO7);
                        }
                        s8a.a(lu4VarO, v94VarA, wf5VarD, null, null, null, false, null, (z83) objO7, ra3Var3, 0, 504);
                        ra3 ra3Var4 = ra3Var3;
                        b30 b30Var = ro3.a0;
                        t70 t70Var = t70.a;
                        ze9.a(v94VarA, ze9.m(nt6.b(t70Var.a(iu4Var, b30Var), 1.0f), 0.0f, 0.0f, 4.0f, 0.0f, 11), ((hn4) ra3Var4.j(jn4.a)).a.a, ra3Var4, 0);
                        qz6 qz6Var34 = oy4VarC;
                        if (qz6Var34.getValue() != null) {
                            ra3Var4.a0(460799161);
                            Boolean bool = (Boolean) qz6Var34.getValue();
                            Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                            lu4 lu4VarC = nt6.c(nt6.p(iu4Var, 3), 1.0f);
                            Context context2 = context;
                            boolean zH4 = ra3Var4.h(context2);
                            Object objO8 = ra3Var4.O();
                            if (zH4) {
                                lo8Var2 = lo8Var3;
                            } else {
                                lo8Var2 = lo8Var3;
                                if (objO8 == lo8Var2) {
                                }
                                lu4 lu4VarA = t70Var.a(ld9.c(lu4VarC, (z83) objO8), ro3.c0);
                                objO3 = ra3Var4.O();
                                if (objO3 == lo8Var2) {
                                    objO3 = new sd2(17);
                                    ra3Var4.k0(objO3);
                                }
                                ln4.b(boolValueOf, lu4VarA, (z83) objO3, null, "animatedContent", null, i29.c(-98200855, new kd6(1, oy4VarC2, cw2Var6), ra3Var4), ra3Var4, 1597824, 40);
                                ra3Var4 = ra3Var4;
                                ra3Var4.p(false);
                            }
                            objO8 = new mz(oy4Var2, context2, 2);
                            ra3Var4.k0(objO8);
                            lu4 lu4VarA2 = t70Var.a(ld9.c(lu4VarC, (z83) objO8), ro3.c0);
                            objO3 = ra3Var4.O();
                            if (objO3 == lo8Var2) {
                                objO3 = new sd2(17);
                                ra3Var4.k0(objO3);
                            }
                            ln4.b(boolValueOf, lu4VarA2, (z83) objO3, null, "animatedContent", null, i29.c(-98200855, new kd6(1, oy4VarC2, cw2Var6), ra3Var4), ra3Var4, 1597824, 40);
                            ra3Var4 = ra3Var4;
                            ra3Var4.p(false);
                        } else {
                            ra3Var4.a0(1407146875);
                            ra3Var4.p(false);
                        }
                        ra3Var4.p(true);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            };
            ra3Var2 = ra3Var;
            g69.b(i29.c(1520848461, o93Var, ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            cw2Var2 = cw2Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, cw2Var2, q05Var, 9);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01bd  */
    public static final void c(String str, z83 z83Var, r43 r43Var, ra3 ra3Var, int i) {
        int i2;
        ra3 ra3Var2;
        ze6 ze6Var;
        lo8 lo8Var;
        Object objO;
        ra3Var.c0(-1850524614);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(r43Var) ? 256 : 128;
        }
        if (ra3Var.R(i2 & 1, (i2 & 147) != 146)) {
            i07 i07Var = jn4.a;
            fg1 fg1Var = ((hn4) ra3Var.j(i07Var)).a;
            hd7 hd7Var = ((hn4) ra3Var.j(i07Var)).b.j;
            dc2 dc2Var = (dc2) ra3Var.j(ol1.h);
            ze6 ze6VarC = ak9.c(ra3Var);
            Object objO2 = ra3Var.O();
            lo8 lo8Var2 = wk1.a;
            if (objO2 == lo8Var2) {
                objO2 = a5a.k(new ac7(str, 0L, 6));
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var2) {
                objO3 = a5a.k(null);
                ra3Var.k0(objO3);
            }
            oy4 oy4Var2 = (oy4) objO3;
            ad7 ad7Var = new ad7(((ac7) oy4Var.getValue()).b);
            sc7 sc7Var = (sc7) oy4Var2.getValue();
            boolean zF = ra3Var.f(dc2Var) | ra3Var.f(ze6VarC);
            Object objO4 = ra3Var.O();
            if (zF || objO4 == lo8Var2) {
                objO4 = new hf(dc2Var, ze6VarC, oy4Var2, oy4Var, null, 21);
                ze6Var = ze6VarC;
                ra3Var.k0(objO4);
            } else {
                ze6Var = ze6VarC;
            }
            f79.d(ad7Var, sc7Var, (n93) objO4, ra3Var);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = ak9.d(nt6.e(nt6.c(iu4Var, 1.0f), 120.0f), ze6Var);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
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
            t58.e(m7a.Y, ra3Var, lu4VarD2);
            ac7 ac7Var = (ac7) oy4Var.getValue();
            lu4 lu4VarD3 = a89.d(ze9.m(nt6.f(nt6.c(iu4Var, 1.0f), 120.0f, Float.NaN), 0.0f, 10.0f, 0.0f, 14.0f, 5), r43Var);
            hd7 hd7VarA = hd7.a(hd7Var, fg1Var.q, 0L, null, null, 0L, 0L, null, null, 0, 16777214);
            ex6 ex6Var = new ex6(fg1Var.a);
            int i3 = i2;
            j44 j44Var = new j44(3, 0, 126);
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objO5 = ra3Var.O();
            if (z) {
                lo8Var = lo8Var2;
            } else {
                lo8Var = lo8Var2;
                if (objO5 == lo8Var) {
                }
                z83 z83Var2 = (z83) objO5;
                objO = ra3Var.O();
                if (objO == lo8Var) {
                    objO = new sh(oy4Var2, 23);
                    ra3Var.k0(objO);
                }
                e20.a(ac7Var, z83Var2, lu4VarD3, false, hd7VarA, j44Var, null, false, 0, 0, null, (z83) objO, ex6Var, i29.c(-182216579, new u55(fg1Var, hd7Var, oy4Var, 1), ra3Var), ra3Var, 1572864, 196992, 12184);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
            }
            objO5 = new u45(2, str, z83Var, oy4Var);
            ra3Var.k0(objO5);
            z83 z83Var3 = (z83) objO5;
            objO = ra3Var.O();
            if (objO == lo8Var) {
                objO = new sh(oy4Var2, 23);
                ra3Var.k0(objO);
            }
            e20.a(ac7Var, z83Var3, lu4VarD3, false, hd7VarA, j44Var, null, false, 0, 0, null, (z83) objO, ex6Var, i29.c(-182216579, new u55(fg1Var, hd7Var, oy4Var, 1), ra3Var), ra3Var, 1572864, 196992, 12184);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yd(i, 16, str, z83Var, r43Var);
        }
    }

    public static final void d(String str, z83 z83Var, hd7 hd7Var, boolean z, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(-860531536);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.h(z83Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.d(R.string.quick_note_title_hint) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.f(hd7Var) ? 2048 : 1024;
        }
        int i3 = i & 24576;
        iu4 iu4Var = iu4.b;
        if (i3 == 0) {
            i2 |= ra3Var.f(iu4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        int i4 = i2;
        if (ra3Var.R(i4 & 1, (i4 & 74899) != 74898)) {
            fg1 fg1Var = ((hn4) ra3Var.j(jn4.a)).a;
            e20.b(str, z83Var, nt6.c(iu4Var, 1.0f), false, hd7.a(hd7Var, fg1Var.q, 0L, null, null, 0L, 0L, null, null, 0, 16777214), new j44(3, z ? 6 : 1, 118), null, z, 0, 0, null, null, null, new ex6(fg1Var.a), i29.c(88838701, new v55(str, fg1Var, hd7Var), ra3Var), ra3Var, (i4 & 126) | ((i4 << 9) & 234881024), 196608, 16024);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xz(str, z83Var, hd7Var, z, i);
        }
    }

    public static final void e(lu4 lu4Var, String str, z83 z83Var, String str2, z83 z83Var2, r43 r43Var, boolean z, ty5 ty5Var, x83 x83Var, x83 x83Var2, ra3 ra3Var, int i) {
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-422839659);
        int i2 = i | (ra3Var2.f(lu4Var) ? 4 : 2) | (ra3Var2.f(str) ? 32 : 16) | (ra3Var2.f(str2) ? 2048 : 1024) | (ra3Var2.g(z) ? 1048576 : 524288) | (ra3Var2.f(ty5Var) ? 8388608 : 4194304) | (ra3Var2.c(16.0f) ? 67108864 : 33554432) | (ra3Var2.h(x83Var) ? 536870912 : 268435456);
        int i3 = ra3Var2.h(x83Var2) ? 4 : 2;
        if (ra3Var2.R(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            i07 i07Var = jn4.a;
            fg1 fg1Var = ((hn4) ra3Var2.j(i07Var)).a;
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int i4 = i3;
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            boolean z2 = ra3Var2.S;
            e04 e04Var = u64.M0;
            if (z2) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var2, hh1VarA);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var2, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var2, numValueOf);
            t58.d(ra3Var2);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var2, lu4VarD);
            iu4 iu4Var = iu4.b;
            lu4 lu4VarM = ze9.m(r48.d(ln8.e(nt6.c(iu4Var, 1.0f), t86.b(24.0f)), fg1Var.G, ej9.a), 16.0f, 14.0f, 16.0f, 0.0f, 8);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarM);
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(e04Var);
            } else {
                ra3Var2.n0();
            }
            t58.e(xj1Var, ra3Var2, hh1VarA2);
            t58.e(xj1Var2, ra3Var2, qk5VarL2);
            hi0.r(iHashCode2, ra3Var2, xj1Var3, ra3Var2);
            t58.e(xj1Var4, ra3Var2, lu4VarD2);
            d(str, z83Var, hd7.a(((hn4) ra3Var2.j(i07Var)).b.g, 0L, 0L, n63.c0, null, 0L, 0L, null, null, 0, 16777211), true, ra3Var2, ((i2 >> 3) & 14) | 221232);
            rc9.b(0.0f, 6, 2, ef1.b(0.6f, fg1Var.B), ra3Var, ze9.m(iu4Var, 0.0f, 10.0f, 0.0f, 0.0f, 13));
            c(str2, z83Var2, r43Var, ra3Var, (i2 >> 9) & 1022);
            ra3Var.p(true);
            h5a.b(ra3Var, nt6.e(iu4Var, 16.0f));
            lu4 lu4VarC = nt6.c(iu4Var, 1.0f);
            f96 f96VarA = e96.a(new ls(8.0f, true, new ev2(2)), ro3.e0, ra3Var, 6);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, f96VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            wf5 wf5Var = ga0.a;
            long j = ty5Var.a;
            long j2 = ty5Var.b;
            long j3 = ef1.j;
            x7a.b(x83Var, nt6.e(g96.b(iu4Var, 1.0f), 40.0f), false, null, ga0.c(((hn4) ra3Var.j(i07Var)).a).a(j, j2, j3, j3), null, ze9.b(2, 16.0f), x39.a, ra3Var, ((i2 >> 27) & 14) | 817889280, 364);
            qz6 qz6VarB = at6.b(z ? ty5Var.c : ty5Var.e, null, "saveContainer", ra3Var, 384, 10);
            qz6 qz6VarB2 = at6.b(z ? ty5Var.d : ty5Var.f, null, "saveContent", ra3Var, 384, 10);
            x7a.a(x83Var2, nt6.e(g96.b(iu4Var, 1.0f), 40.0f), z, null, ga0.a(((ef1) qz6VarB.getValue()).a, ((ef1) qz6VarB2.getValue()).a, ((ef1) qz6VarB.getValue()).a, ((ef1) qz6VarB2.getValue()).a, ra3Var, 0), null, null, ze9.b(2, 16.0f), x39.b, ra3Var, (i4 & 14) | 817889280 | ((i2 >> 12) & 896), 360);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new tv5(lu4Var, str, z83Var, str2, z83Var2, r43Var, z, ty5Var, x83Var, x83Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0036  */
    /* JADX WARN: Code duplicated, block: B:20:0x0038  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00de  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:52:0x0131  */
    /* JADX WARN: Code duplicated, block: B:56:0x015c  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:64:0x019c  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:79:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0226  */
    /* JADX WARN: Code duplicated, block: B:83:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:86:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void f(final long j, boolean z, ra3 ra3Var, final int i, final int i2) {
        final boolean z2;
        boolean z3;
        m16 m16VarT;
        boolean z4;
        Context context;
        final qx0 qx0Var;
        final bx6 bx6Var;
        boolean zF;
        Object objO;
        lo8 lo8Var;
        j55 j55Var;
        Object objO2;
        final oy4 oy4Var;
        Object objO3;
        oy4 oy4Var2;
        Object objO4;
        oy4 oy4Var3;
        Object objO5;
        final r43 r43Var;
        j55 j55Var2;
        final oy4 oy4Var4;
        boolean z5;
        boolean zF2;
        Object objO6;
        fg1 fg1Var;
        pg1 pg1Var;
        boolean z6;
        Object objO7;
        boolean zH;
        Object objO8;
        boolean zBooleanValue;
        Object objO9;
        oy4 oy4Var5;
        boolean zG;
        Object xy5Var;
        boolean zF3;
        Object objO10;
        ra3Var.c0(-242042328);
        int i3 = i | (ra3Var.e(j) ? 4 : 2);
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                z2 = z;
                i3 |= ra3Var.g(z2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i3 & 1, z3)) {
                if (i4 != 0) {
                    z4 = false;
                } else {
                    z4 = z2;
                }
                context = (Context) ra3Var.j(id.b);
                qx0Var = (qx0) ra3Var.j(xq7.b);
                ed0 ed0Var = (ed0) ra3Var.j(xq7.c);
                bx6Var = (bx6) ra3Var.j(ol1.q);
                zF = ra3Var.f(context);
                objO = ra3Var.O();
                lo8Var = wk1.a;
                if (zF || objO == lo8Var) {
                    Context applicationContext = context.getApplicationContext();
                    applicationContext.getClass();
                    objO = (j55) ((yu1) ((z45) ys9.b(applicationContext, z45.class))).B.get();
                    ra3Var.k0(objO);
                }
                j55Var = (j55) objO;
                objO2 = ra3Var.O();
                if (objO2 == lo8Var) {
                    objO2 = a5a.k("");
                    ra3Var.k0(objO2);
                }
                oy4Var = (oy4) objO2;
                objO3 = ra3Var.O();
                if (objO3 == lo8Var) {
                    objO3 = a5a.k("");
                    ra3Var.k0(objO3);
                }
                oy4Var2 = (oy4) objO3;
                objO4 = ra3Var.O();
                if (objO4 == lo8Var) {
                    objO4 = a5a.k(Boolean.FALSE);
                    ra3Var.k0(objO4);
                }
                oy4Var3 = (oy4) objO4;
                objO5 = ra3Var.O();
                if (objO5 == lo8Var) {
                    objO5 = new r43();
                    ra3Var.k0(objO5);
                }
                r43Var = (r43) objO5;
                if (z4) {
                    j55Var2 = j55Var;
                    lo8Var = lo8Var;
                    oy4Var4 = oy4Var3;
                    z5 = false;
                    ra3Var.a0(569465434);
                    ra3Var.p(false);
                } else {
                    ra3Var.a0(568470799);
                    zH = ra3Var.h(j55Var);
                    objO8 = ra3Var.O();
                    if (!zH || objO8 == lo8Var) {
                        objO8 = new n7(oy4Var3, oy4Var2, oy4Var, j55Var, 25);
                        oy4Var4 = oy4Var3;
                        oy4Var2 = oy4Var2;
                        oy4Var = oy4Var;
                        ra3Var.k0(objO8);
                    } else {
                        oy4Var4 = oy4Var3;
                    }
                    mm7 mm7Var = mm7.a;
                    f79.a(mm7Var, (z83) objO8, ra3Var);
                    WeakHashMap weakHashMap = cz7.w;
                    Boolean bool = (Boolean) g68.f(ra3Var).c.d.getValue();
                    zBooleanValue = bool.booleanValue();
                    objO9 = ra3Var.O();
                    if (objO9 == lo8Var) {
                        objO9 = a5a.k(Boolean.FALSE);
                        ra3Var.k0(objO9);
                    }
                    oy4Var5 = (oy4) objO9;
                    zG = ra3Var.g(zBooleanValue) | ra3Var.h(j55Var) | ra3Var.f(bx6Var) | ra3Var.h(qx0Var);
                    Object objO11 = ra3Var.O();
                    if (!zG || objO11 == lo8Var) {
                        j55Var2 = j55Var;
                        oy4 oy4Var6 = oy4Var4;
                        xy5Var = new xy5(zBooleanValue, oy4Var5, bx6Var, qx0Var, oy4Var6, oy4Var2, oy4Var, j55Var2, null);
                        oy4Var4 = oy4Var6;
                        ra3Var.k0(xy5Var);
                    } else {
                        j55Var2 = j55Var;
                        xy5Var = objO11;
                    }
                    f79.c((n93) xy5Var, ra3Var, bool);
                    zF3 = ra3Var.f(bx6Var);
                    objO10 = ra3Var.O();
                    if (zF3 || objO10 == lo8Var) {
                        objO10 = new zx5(r43Var, bx6Var, null, 1);
                        ra3Var.k0(objO10);
                    }
                    f79.c((n93) objO10, ra3Var, mm7Var);
                    z5 = false;
                    ra3Var.p(false);
                }
                zF2 = ra3Var.f(context);
                objO6 = ra3Var.O();
                if (zF2 || objO6 == lo8Var) {
                    objO6 = sh9.a(context);
                    ra3Var.k0(objO6);
                }
                fg1Var = (fg1) objO6;
                pg1Var = (pg1) ra3Var.j(xq7.a);
                boolean zF4 = ra3Var.f(fg1Var) | ra3Var.f(pg1Var);
                if ((i3 & 14) == 4) {
                    z5 = true;
                }
                z6 = z5 | zF4;
                objO7 = ra3Var.O();
                if (!z6 || objO7 == lo8Var) {
                    if (j == 0) {
                        fg1Var.getClass();
                        long j2 = fg1Var.q;
                        objO7 = new ch5(fg1Var, new ty5(fg1Var.h, fg1Var.i, fg1Var.a, fg1Var.b, ef1.b(0.12f, j2), ef1.b(0.38f, j2)));
                    } else {
                        hf1 hf1VarD = pg1Var.d(Long.valueOf(j));
                        long jD = hf1VarD.d(true);
                        long jB = hf1VarD.b(true);
                        objO7 = new ch5(fg1.a(fg1Var, jB, 0L, 0L, jB, 0L, jB, ef1.b(0.35f, jB), 0L, 0L, 0L, jD, 0L, 0L, 0L, -134545410, 65534), new ty5(ef1.b(0.22f, jD), jD, jD, jB, ef1.b(0.12f, jD), ef1.b(0.38f, jD)));
                    }
                    ra3Var.k0(objO7);
                } else {
                    z4 = z4;
                    ed0Var = ed0Var;
                    bx6Var = bx6Var;
                }
                ch5 ch5Var = (ch5) objO7;
                fg1 fg1Var2 = (fg1) ch5Var.U;
                final ty5 ty5Var = (ty5) ch5Var.V;
                dx5 dx5Var = jn4.a;
                final oy4 oy4Var7 = oy4Var2;
                final j55 j55Var3 = j55Var2;
                final ed0 ed0Var2 = ed0Var;
                jn4.b(fg1Var2, ((hn4) ra3Var.j(dx5Var)).c, ((hn4) ra3Var.j(dx5Var)).b, i29.c(-1707268612, new n93() { // from class: vy5
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        Object obj3;
                        final oy4 oy4Var8;
                        ra3 ra3Var2 = (ra3) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                            lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                            ed0 ed0Var3 = ed0Var2;
                            float f = ed0Var3.s;
                            lu4 lu4VarL = ze9.l(lu4VarC, f, ed0Var3.r, f, 16.0f);
                            final oy4 oy4Var9 = oy4Var;
                            String str = (String) oy4Var9.getValue();
                            Object objO12 = ra3Var2.O();
                            lo8 lo8Var2 = wk1.a;
                            if (objO12 == lo8Var2) {
                                objO12 = new sh(oy4Var9, 21);
                                ra3Var2.k0(objO12);
                            }
                            z83 z83Var = (z83) objO12;
                            final oy4 oy4Var10 = oy4Var7;
                            String str2 = (String) oy4Var10.getValue();
                            Object objO13 = ra3Var2.O();
                            if (objO13 == lo8Var2) {
                                objO13 = new sh(oy4Var10, 22);
                                ra3Var2.k0(objO13);
                            }
                            z83 z83Var2 = (z83) objO13;
                            boolean zH2 = lu9.h(oy4Var10, oy4Var9);
                            final j55 j55Var4 = j55Var3;
                            boolean zH3 = ra3Var2.h(j55Var4);
                            final bx6 bx6Var2 = bx6Var;
                            boolean zF5 = zH3 | ra3Var2.f(bx6Var2);
                            final qx0 qx0Var2 = qx0Var;
                            boolean zH4 = zF5 | ra3Var2.h(qx0Var2);
                            Object objO14 = ra3Var2.O();
                            oy4 oy4Var11 = oy4Var4;
                            if (zH4 || objO14 == lo8Var2) {
                                oy4Var8 = oy4Var11;
                                final int i5 = 0;
                                obj3 = new x83() { // from class: uy5
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i6 = i5;
                                        mm7 mm7Var2 = mm7.a;
                                        switch (i6) {
                                            case 0:
                                                lu9.g(bx6Var2, qx0Var2, oy4Var8, oy4Var10, oy4Var9, j55Var4, false);
                                                break;
                                            default:
                                                lu9.g(bx6Var2, qx0Var2, oy4Var8, oy4Var10, oy4Var9, j55Var4, true);
                                                break;
                                        }
                                        return mm7Var2;
                                    }
                                };
                                ra3Var2.k0(obj3);
                            } else {
                                obj3 = objO14;
                                oy4Var8 = oy4Var11;
                            }
                            x83 x83Var = (x83) obj3;
                            boolean zH5 = ra3Var2.h(j55Var4) | ra3Var2.f(bx6Var2) | ra3Var2.h(qx0Var2);
                            Object objO15 = ra3Var2.O();
                            if (zH5 || objO15 == lo8Var2) {
                                final int i6 = 1;
                                x83 x83Var2 = new x83() { // from class: uy5
                                    @Override // defpackage.x83
                                    public final Object c() {
                                        int i7 = i6;
                                        mm7 mm7Var2 = mm7.a;
                                        switch (i7) {
                                            case 0:
                                                lu9.g(bx6Var2, qx0Var2, oy4Var8, oy4Var10, oy4Var9, j55Var4, false);
                                                break;
                                            default:
                                                lu9.g(bx6Var2, qx0Var2, oy4Var8, oy4Var10, oy4Var9, j55Var4, true);
                                                break;
                                        }
                                        return mm7Var2;
                                    }
                                };
                                ra3Var2.k0(x83Var2);
                                objO15 = x83Var2;
                            }
                            lu9.e(lu4VarL, str, z83Var, str2, z83Var2, r43Var, zH2, ty5Var, x83Var, (x83) objO15, ra3Var2, 221568);
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 3072);
                z2 = z4;
            } else {
                ra3Var.U();
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: wy5
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        lu9.f(j, z2, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i3 |= 48;
        z2 = z;
        if ((i3 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i3 & 1, z3)) {
            if (i4 != 0) {
                z4 = false;
            } else {
                z4 = z2;
            }
            context = (Context) ra3Var.j(id.b);
            qx0Var = (qx0) ra3Var.j(xq7.b);
            ed0 ed0Var3 = (ed0) ra3Var.j(xq7.c);
            bx6Var = (bx6) ra3Var.j(ol1.q);
            zF = ra3Var.f(context);
            objO = ra3Var.O();
            lo8Var = wk1.a;
            if (zF) {
                Context applicationContext2 = context.getApplicationContext();
                applicationContext2.getClass();
                objO = (j55) ((yu1) ((z45) ys9.b(applicationContext2, z45.class))).B.get();
                ra3Var.k0(objO);
            } else {
                Context applicationContext3 = context.getApplicationContext();
                applicationContext3.getClass();
                objO = (j55) ((yu1) ((z45) ys9.b(applicationContext3, z45.class))).B.get();
                ra3Var.k0(objO);
            }
            j55Var = (j55) objO;
            objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k("");
                ra3Var.k0(objO2);
            }
            oy4Var = (oy4) objO2;
            objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = a5a.k("");
                ra3Var.k0(objO3);
            }
            oy4Var2 = (oy4) objO3;
            objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO4);
            }
            oy4Var3 = (oy4) objO4;
            objO5 = ra3Var.O();
            if (objO5 == lo8Var) {
                objO5 = new r43();
                ra3Var.k0(objO5);
            }
            r43Var = (r43) objO5;
            if (z4) {
                ra3Var.a0(568470799);
                zH = ra3Var.h(j55Var);
                objO8 = ra3Var.O();
                if (zH) {
                    objO8 = new n7(oy4Var3, oy4Var2, oy4Var, j55Var, 25);
                    oy4Var4 = oy4Var3;
                    oy4Var2 = oy4Var2;
                    oy4Var = oy4Var;
                    ra3Var.k0(objO8);
                } else {
                    objO8 = new n7(oy4Var3, oy4Var2, oy4Var, j55Var, 25);
                    oy4Var4 = oy4Var3;
                    oy4Var2 = oy4Var2;
                    oy4Var = oy4Var;
                    ra3Var.k0(objO8);
                }
                mm7 mm7Var2 = mm7.a;
                f79.a(mm7Var2, (z83) objO8, ra3Var);
                WeakHashMap weakHashMap2 = cz7.w;
                Boolean bool2 = (Boolean) g68.f(ra3Var).c.d.getValue();
                zBooleanValue = bool2.booleanValue();
                objO9 = ra3Var.O();
                if (objO9 == lo8Var) {
                    objO9 = a5a.k(Boolean.FALSE);
                    ra3Var.k0(objO9);
                }
                oy4Var5 = (oy4) objO9;
                zG = ra3Var.g(zBooleanValue) | ra3Var.h(j55Var) | ra3Var.f(bx6Var) | ra3Var.h(qx0Var);
                Object objO12 = ra3Var.O();
                if (zG) {
                    j55Var2 = j55Var;
                    oy4 oy4Var8 = oy4Var4;
                    xy5Var = new xy5(zBooleanValue, oy4Var5, bx6Var, qx0Var, oy4Var8, oy4Var2, oy4Var, j55Var2, null);
                    oy4Var4 = oy4Var8;
                    ra3Var.k0(xy5Var);
                } else {
                    j55Var2 = j55Var;
                    oy4 oy4Var9 = oy4Var4;
                    xy5Var = new xy5(zBooleanValue, oy4Var5, bx6Var, qx0Var, oy4Var9, oy4Var2, oy4Var, j55Var2, null);
                    oy4Var4 = oy4Var9;
                    ra3Var.k0(xy5Var);
                }
                f79.c((n93) xy5Var, ra3Var, bool2);
                zF3 = ra3Var.f(bx6Var);
                objO10 = ra3Var.O();
                if (zF3) {
                    objO10 = new zx5(r43Var, bx6Var, null, 1);
                    ra3Var.k0(objO10);
                } else {
                    objO10 = new zx5(r43Var, bx6Var, null, 1);
                    ra3Var.k0(objO10);
                }
                f79.c((n93) objO10, ra3Var, mm7Var2);
                z5 = false;
                ra3Var.p(false);
            } else {
                j55Var2 = j55Var;
                lo8Var = lo8Var;
                oy4Var4 = oy4Var3;
                z5 = false;
                ra3Var.a0(569465434);
                ra3Var.p(false);
            }
            zF2 = ra3Var.f(context);
            objO6 = ra3Var.O();
            if (zF2) {
                objO6 = sh9.a(context);
                ra3Var.k0(objO6);
            } else {
                objO6 = sh9.a(context);
                ra3Var.k0(objO6);
            }
            fg1Var = (fg1) objO6;
            pg1Var = (pg1) ra3Var.j(xq7.a);
            boolean zF5 = ra3Var.f(fg1Var) | ra3Var.f(pg1Var);
            if ((i3 & 14) == 4) {
                z5 = true;
            }
            z6 = z5 | zF5;
            objO7 = ra3Var.O();
            if (z6) {
                if (j == 0) {
                    fg1Var.getClass();
                    long j3 = fg1Var.q;
                    objO7 = new ch5(fg1Var, new ty5(fg1Var.h, fg1Var.i, fg1Var.a, fg1Var.b, ef1.b(0.12f, j3), ef1.b(0.38f, j3)));
                } else {
                    hf1 hf1VarD2 = pg1Var.d(Long.valueOf(j));
                    long jD2 = hf1VarD2.d(true);
                    long jB2 = hf1VarD2.b(true);
                    objO7 = new ch5(fg1.a(fg1Var, jB2, 0L, 0L, jB2, 0L, jB2, ef1.b(0.35f, jB2), 0L, 0L, 0L, jD2, 0L, 0L, 0L, -134545410, 65534), new ty5(ef1.b(0.22f, jD2), jD2, jD2, jB2, ef1.b(0.12f, jD2), ef1.b(0.38f, jD2)));
                }
                ra3Var.k0(objO7);
            } else {
                if (j == 0) {
                    fg1Var.getClass();
                    long j4 = fg1Var.q;
                    objO7 = new ch5(fg1Var, new ty5(fg1Var.h, fg1Var.i, fg1Var.a, fg1Var.b, ef1.b(0.12f, j4), ef1.b(0.38f, j4)));
                } else {
                    hf1 hf1VarD3 = pg1Var.d(Long.valueOf(j));
                    long jD3 = hf1VarD3.d(true);
                    long jB3 = hf1VarD3.b(true);
                    objO7 = new ch5(fg1.a(fg1Var, jB3, 0L, 0L, jB3, 0L, jB3, ef1.b(0.35f, jB3), 0L, 0L, 0L, jD3, 0L, 0L, 0L, -134545410, 65534), new ty5(ef1.b(0.22f, jD3), jD3, jD3, jB3, ef1.b(0.12f, jD3), ef1.b(0.38f, jD3)));
                }
                ra3Var.k0(objO7);
            }
            ch5 ch5Var2 = (ch5) objO7;
            fg1 fg1Var3 = (fg1) ch5Var2.U;
            final ty5 ty5Var2 = (ty5) ch5Var2.V;
            dx5 dx5Var2 = jn4.a;
            final oy4 oy4Var10 = oy4Var2;
            final j55 j55Var4 = j55Var2;
            final ed0 ed0Var4 = ed0Var3;
            jn4.b(fg1Var3, ((hn4) ra3Var.j(dx5Var2)).c, ((hn4) ra3Var.j(dx5Var2)).b, i29.c(-1707268612, new n93() { // from class: vy5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    Object obj3;
                    final oy4 oy4Var11;
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        lu4 lu4VarC = nt6.c(iu4.b, 1.0f);
                        ed0 ed0Var5 = ed0Var4;
                        float f = ed0Var5.s;
                        lu4 lu4VarL = ze9.l(lu4VarC, f, ed0Var5.r, f, 16.0f);
                        final oy4 oy4Var12 = oy4Var;
                        String str = (String) oy4Var12.getValue();
                        Object objO13 = ra3Var2.O();
                        lo8 lo8Var2 = wk1.a;
                        if (objO13 == lo8Var2) {
                            objO13 = new sh(oy4Var12, 21);
                            ra3Var2.k0(objO13);
                        }
                        z83 z83Var = (z83) objO13;
                        final oy4 oy4Var13 = oy4Var10;
                        String str2 = (String) oy4Var13.getValue();
                        Object objO14 = ra3Var2.O();
                        if (objO14 == lo8Var2) {
                            objO14 = new sh(oy4Var13, 22);
                            ra3Var2.k0(objO14);
                        }
                        z83 z83Var2 = (z83) objO14;
                        boolean zH2 = lu9.h(oy4Var13, oy4Var12);
                        final j55 j55Var5 = j55Var4;
                        boolean zH3 = ra3Var2.h(j55Var5);
                        final bx6 bx6Var2 = bx6Var;
                        boolean zF6 = zH3 | ra3Var2.f(bx6Var2);
                        final qx0 qx0Var2 = qx0Var;
                        boolean zH4 = zF6 | ra3Var2.h(qx0Var2);
                        Object objO15 = ra3Var2.O();
                        oy4 oy4Var14 = oy4Var4;
                        if (zH4 || objO15 == lo8Var2) {
                            oy4Var11 = oy4Var14;
                            final int i5 = 0;
                            obj3 = new x83() { // from class: uy5
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i7 = i5;
                                    mm7 mm7Var3 = mm7.a;
                                    switch (i7) {
                                        case 0:
                                            lu9.g(bx6Var2, qx0Var2, oy4Var11, oy4Var13, oy4Var12, j55Var5, false);
                                            break;
                                        default:
                                            lu9.g(bx6Var2, qx0Var2, oy4Var11, oy4Var13, oy4Var12, j55Var5, true);
                                            break;
                                    }
                                    return mm7Var3;
                                }
                            };
                            ra3Var2.k0(obj3);
                        } else {
                            obj3 = objO15;
                            oy4Var11 = oy4Var14;
                        }
                        x83 x83Var = (x83) obj3;
                        boolean zH5 = ra3Var2.h(j55Var5) | ra3Var2.f(bx6Var2) | ra3Var2.h(qx0Var2);
                        Object objO16 = ra3Var2.O();
                        if (zH5 || objO16 == lo8Var2) {
                            final int i6 = 1;
                            x83 x83Var2 = new x83() { // from class: uy5
                                @Override // defpackage.x83
                                public final Object c() {
                                    int i7 = i6;
                                    mm7 mm7Var3 = mm7.a;
                                    switch (i7) {
                                        case 0:
                                            lu9.g(bx6Var2, qx0Var2, oy4Var11, oy4Var13, oy4Var12, j55Var5, false);
                                            break;
                                        default:
                                            lu9.g(bx6Var2, qx0Var2, oy4Var11, oy4Var13, oy4Var12, j55Var5, true);
                                            break;
                                    }
                                    return mm7Var3;
                                }
                            };
                            ra3Var2.k0(x83Var2);
                            objO16 = x83Var2;
                        }
                        lu9.e(lu4VarL, str, z83Var, str2, z83Var2, r43Var, zH2, ty5Var2, x83Var, (x83) objO16, ra3Var2, 221568);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 3072);
            z2 = z4;
        } else {
            ra3Var.U();
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: wy5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    lu9.f(j, z2, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void g(bx6 bx6Var, qx0 qx0Var, oy4 oy4Var, oy4 oy4Var2, oy4 oy4Var3, j55 j55Var, boolean z) {
        if (((Boolean) oy4Var.getValue()).booleanValue()) {
            return;
        }
        oy4Var.setValue(Boolean.TRUE);
        if (z && h(oy4Var2, oy4Var3)) {
            String str = (String) oy4Var3.getValue();
            String str2 = (String) oy4Var2.getValue();
            j55Var.getClass();
            str.getClass();
            str2.getClass();
            t7a.e(j55Var.c, null, null, new h55(j55Var, str, str2, System.currentTimeMillis(), (rp1) null), 3);
        }
        if (bx6Var != null) {
            ((sb2) bx6Var).a();
        }
        qx0Var.o();
    }

    public static final boolean h(oy4 oy4Var, oy4 oy4Var2) {
        return (r27.G((String) oy4Var.getValue()) && r27.G((String) oy4Var2.getValue())) ? false : true;
    }

    public static final void i(int i, ra3 ra3Var, int i2) {
        ra3Var.c0(1766067909);
        int i3 = i2 | (ra3Var.d(i) ? 4 : 2);
        if (ra3Var.R(i3 & 1, (i3 & 3) != 2)) {
            lu4 lu4VarM = ze9.m(nt6.p(nt6.c(iu4.b, 1.0f), 3), 24.0f, 22.0f, 0.0f, 0.0f, 12);
            String strC = p6a.c(i, ra3Var);
            i07 i07Var = jn4.a;
            nc7.b(strC, lu4VarM, ((hn4) ra3Var.j(i07Var)).a.a, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.h, ra3Var, 0, 0, 131064);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new z61(i, i2, 5);
        }
    }

    public static final void j(fi7 fi7Var, di7 di7Var, Object obj, Object obj2, d03 d03Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(867041821);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(fi7Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var.f(di7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(obj) : ra3Var.h(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ra3Var.f(obj2) : ra3Var.h(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? ra3Var.f(d03Var) : ra3Var.h(d03Var) ? 16384 : 8192;
        }
        if (!ra3Var.R(i2 & 1, (i2 & 9363) != 9362)) {
            ra3Var.U();
        } else if (fi7Var.h()) {
            di7Var.h(obj, obj2, d03Var);
        } else {
            di7Var.i(obj2, d03Var, null, null);
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new j20(fi7Var, di7Var, obj, obj2, d03Var, i);
        }
    }

    public static final ai7 k(fi7 fi7Var, oj7 oj7Var, String str, ra3 ra3Var, int i, int i2) {
        zh7 zh7Var;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean zF = ra3Var.f(fi7Var);
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        if (zF || objO == obj) {
            objO = new ai7(fi7Var, oj7Var, str);
            ra3Var.k0(objO);
        }
        ai7 ai7Var = (ai7) objO;
        boolean zF2 = ra3Var.f(fi7Var) | ra3Var.h(ai7Var);
        Object objO2 = ra3Var.O();
        if (zF2 || objO2 == obj) {
            objO2 = new qp5(29, fi7Var, ai7Var);
            ra3Var.k0(objO2);
        }
        f79.a(ai7Var, (z83) objO2, ra3Var);
        if (fi7Var.h() && (zh7Var = (zh7) ai7Var.b.getValue()) != null) {
            fi7 fi7Var2 = ai7Var.c;
            zh7Var.U.h(zh7Var.W.n(fi7Var2.f().c()), zh7Var.W.n(fi7Var2.f().d()), (d03) zh7Var.V.n(fi7Var2.f()));
        }
        return ai7Var;
    }

    public static final di7 l(fi7 fi7Var, Object obj, Object obj2, d03 d03Var, oj7 oj7Var, ra3 ra3Var, int i) {
        Object obj3;
        Object obj4;
        int i2 = i & 14;
        int i3 = i2 ^ 6;
        boolean z = true;
        boolean z2 = (i3 > 4 && ra3Var.f(fi7Var)) || (i & 6) == 4;
        Object objO = ra3Var.O();
        Object obj5 = wk1.a;
        if (z2 || objO == obj5) {
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                obj3 = obj2;
                hm hmVar = (hm) oj7Var.a.n(obj3);
                hmVar.d();
                obj4 = obj;
                Object di7Var = new di7(fi7Var, obj4, hmVar, oj7Var);
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                ra3Var.k0(di7Var);
                objO = di7Var;
            } catch (Throwable th) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th;
            }
        } else {
            obj4 = obj;
            obj3 = obj2;
        }
        di7 di7Var2 = (di7) objO;
        int i4 = (i >> 3) & 8;
        int i5 = i << 3;
        j(fi7Var, di7Var2, obj4, obj3, d03Var, ra3Var, i2 | (i4 << 6) | (i5 & 896) | (i4 << 9) | (i5 & 7168) | (57344 & i5));
        if ((i3 <= 4 || !ra3Var.f(fi7Var)) && (i & 6) != 4) {
            z = false;
        }
        boolean zF = ra3Var.f(di7Var2) | z;
        Object objO2 = ra3Var.O();
        if (zF || objO2 == obj5) {
            objO2 = new qp5(25, fi7Var, di7Var2);
            ra3Var.k0(objO2);
        }
        f79.a(di7Var2, (z83) objO2, ra3Var);
        return di7Var2;
    }

    public static final fi7 m(p00 p00Var, String str, ra3 ra3Var, int i) {
        int i2 = (i & 14) ^ 6;
        boolean z = true;
        boolean z2 = (i2 > 4 && ra3Var.f(p00Var)) || (i & 6) == 4;
        Object objO = ra3Var.O();
        Object obj = wk1.a;
        rp1 rp1Var = null;
        if (z2 || objO == obj) {
            dw6 dw6VarD = x4a.d();
            z83 z83VarE = dw6VarD != null ? dw6VarD.e() : null;
            dw6 dw6VarE = x4a.e(dw6VarD);
            try {
                Object fi7Var = new fi7(p00Var, null, str);
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                ra3Var.k0(fi7Var);
                objO = fi7Var;
            } catch (Throwable th) {
                x4a.g(dw6VarD, dw6VarE, z83VarE);
                throw th;
            }
        }
        fi7 fi7Var2 = (fi7) objO;
        if (p00Var instanceof jg6) {
            ra3Var.a0(-1357398105);
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = f79.j(ra3Var);
                ra3Var.k0(objO2);
            }
            Object obj2 = (gr1) objO2;
            boolean zH = ra3Var.h(obj2) | ((i2 > 4 && ra3Var.f(p00Var)) || (i & 6) == 4);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                objO3 = new qp5(26, p00Var, obj2);
                ra3Var.k0(objO3);
            }
            f79.a(obj2, (z83) objO3, ra3Var);
            jg6 jg6Var = (jg6) p00Var;
            Object value = jg6Var.d.getValue();
            Object value2 = jg6Var.c.getValue();
            if ((i2 <= 4 || !ra3Var.f(p00Var)) && (i & 6) != 4) {
                z = false;
            }
            Object objO4 = ra3Var.O();
            if (z || objO4 == obj) {
                objO4 = new zx5(p00Var, rp1Var, 18);
                ra3Var.k0(objO4);
            }
            f79.d(value, value2, (n93) objO4, ra3Var);
            ra3Var.p(false);
        } else {
            ra3Var.a0(-1356407283);
            fi7Var2.a(p00Var.w(), ra3Var, 0);
            ra3Var.p(false);
        }
        boolean zF = ra3Var.f(fi7Var2);
        Object objO5 = ra3Var.O();
        if (zF || objO5 == obj) {
            objO5 = new gi7(fi7Var2, 0);
            ra3Var.k0(objO5);
        }
        f79.a(fi7Var2, (z83) objO5, ra3Var);
        return fi7Var2;
    }

    public static final fi7 n(Object obj, String str, ra3 ra3Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        Object objO = ra3Var.O();
        lo8 lo8Var = wk1.a;
        if (objO == lo8Var) {
            objO = new fi7(new sy4(obj), null, str);
            ra3Var.k0(objO);
        }
        fi7 fi7Var = (fi7) objO;
        fi7Var.a(obj, ra3Var, (i & 8) | 48 | (i & 14));
        Object objO2 = ra3Var.O();
        if (objO2 == lo8Var) {
            objO2 = new gi7(fi7Var, 1);
            ra3Var.k0(objO2);
        }
        f79.a(fi7Var, (z83) objO2, ra3Var);
        return fi7Var;
    }
}
