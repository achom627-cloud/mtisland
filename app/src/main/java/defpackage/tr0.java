package defpackage;

import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tr0 {
    public static final i07 a = new i07(new e4(24));
    public static final float b = 10.0f;

    public static final void a(dm1 dm1Var, boolean z, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        dm1 dm1Var2;
        long j;
        lu4 lu4Var2;
        long j2;
        lu4 lu4Var3;
        long j3;
        long j4;
        boolean z2;
        boolean z3 = z;
        ra3 ra3Var2 = ra3Var;
        iu0 iu0Var = dm1Var.c;
        ra3Var2.c0(621702456);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var2.f(dm1Var) : ra3Var2.h(dm1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.g(z3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.f(lu4Var) ? 256 : 128;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            if (z3) {
                ra3Var2.a0(455610815);
                j = ((hn4) ra3Var2.j(jn4.a)).a.a;
            } else {
                ra3Var2.a0(455612065);
                j = ((hn4) ra3Var2.j(jn4.a)).a.q;
            }
            ra3Var2.p(false);
            int i3 = dm1Var.d;
            Integer num = dm1Var.k;
            int iOrdinal = iu0Var.ordinal();
            if (iOrdinal != 0) {
                lo8 lo8Var = wk1.a;
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            if (iOrdinal == 5) {
                                j4 = j;
                            } else if (iOrdinal == 6) {
                                long j5 = j;
                                z3 = z3;
                                dm1Var2 = dm1Var;
                                ra3Var2.a0(1239679233);
                                oy4 oy4VarF = kw9.f(dm1Var2.e, ra3Var2, 0);
                                bm bmVarG = l79.g((i2 >> 3) & 14, ra3Var2, z3);
                                boolean zF = ra3Var2.f(bmVarG);
                                Object objO = ra3Var2.O();
                                if (zF || objO == lo8Var) {
                                    objO = new fq0(bmVarG, 7);
                                    ra3Var2.k0(objO);
                                }
                                s48.b(lu4Var, (x83) objO, (ji4) oy4VarF.getValue(), j5, q39.m(dm1Var2), dm1Var2.i, ra3Var2, (i2 >> 6) & 14);
                                ra3Var2.p(false);
                            } else if (iOrdinal == 7) {
                                j4 = j;
                            } else if (iOrdinal == 12) {
                                j2 = j;
                                lu4Var2 = lu4Var;
                            } else if (iOrdinal != 13) {
                                switch (iOrdinal) {
                                    case 52:
                                    case 53:
                                    case 54:
                                        long j6 = j;
                                        dm1Var2 = dm1Var;
                                        z3 = z3;
                                        ra3Var2.a0(455666794);
                                        iv7.b(dm1Var2.c, j6, kr2.U, lu4Var, ra3Var2, ((i2 << 3) & 7168) | 384);
                                        ra3Var2.p(false);
                                        break;
                                    default:
                                        ra3Var2.a0(455677083);
                                        if (taa.h(iu0Var)) {
                                            ra3Var2.a0(1241109635);
                                            uq3.b(r89.b(R.drawable.ic_text_variant, ra3Var2, 0), null, lu4Var, j, ra3Var2, 56 | (i2 & 896), 0);
                                            ra3Var2.p(false);
                                            dm1Var2 = dm1Var;
                                            z2 = false;
                                        } else {
                                            long j7 = j;
                                            if (num != null) {
                                                ra3Var2.a0(1241251677);
                                                e(dm1Var, z3, j7, lu4Var, 0.0f, num.intValue(), ra3Var2, (i2 & 126) | ((i2 << 3) & 7168), 16);
                                                dm1Var2 = dm1Var;
                                                z2 = false;
                                                ra3Var2.p(false);
                                            } else {
                                                dm1Var2 = dm1Var;
                                                z2 = false;
                                                ra3Var2.a0(455686011);
                                                uq3.b(r89.b(dm1Var2.b, ra3Var2, 0), null, lu4Var, j7, ra3Var, 56 | (i2 & 896), 0);
                                                ra3Var2 = ra3Var;
                                                ra3Var2.p(false);
                                            }
                                        }
                                        ra3Var2.p(z2);
                                        break;
                                }
                            } else {
                                j3 = j;
                                lu4Var3 = lu4Var;
                            }
                            ra3Var2.a0(455642956);
                            e(dm1Var, z3, j4, lu4Var, 0.0f, 0, ra3Var2, (i2 & 126) | ((i2 << 3) & 7168), 48);
                            ra3Var2.p(false);
                            dm1Var2 = dm1Var;
                            z3 = z;
                        } else {
                            lu4Var3 = lu4Var;
                            j3 = j;
                        }
                        ra3Var2.a0(455655332);
                        e(dm1Var, z, j3, ny9.d(lu4Var3, 90.0f), 0.6f, 0, ra3Var2, (i2 & 14) | 24576 | (i2 & 112), 32);
                        ra3Var2.p(false);
                        dm1Var2 = dm1Var;
                        z3 = z;
                    } else {
                        lu4Var2 = lu4Var;
                        j2 = j;
                    }
                    ra3Var2.a0(455647608);
                    e(dm1Var, z, j2, lu4Var2, 0.6f, 0, ra3Var2, (i2 & 14) | 24576 | (i2 & 112) | ((i2 << 3) & 7168), 32);
                    dm1Var2 = dm1Var;
                    z3 = z;
                    ra3Var2.p(false);
                } else {
                    long j8 = j;
                    z3 = z3;
                    dm1Var2 = dm1Var;
                    ra3Var2.a0(1239363033);
                    bm bmVarG2 = l79.g((i2 >> 3) & 14, ra3Var2, z3);
                    boolean zF2 = ra3Var2.f(bmVarG2);
                    Object objO2 = ra3Var2.O();
                    if (zF2 || objO2 == lo8Var) {
                        objO2 = new fq0(bmVarG2, 6);
                        ra3Var2.k0(objO2);
                    }
                    l81.a(lu4Var, (x83) objO2, r89.b(i3, ra3Var2, 0), j8, q39.m(dm1Var2), dm1Var2.i, ra3Var2, ((i2 >> 6) & 14) | 512);
                    ra3Var2.p(false);
                }
            } else {
                long j9 = j;
                dm1Var2 = dm1Var;
                z3 = z3;
                ra3Var2.a0(455614370);
                uq3.b(r89.b(i3, ra3Var2, 0), null, lu4Var, j9, ra3Var, 56 | (i2 & 896), 0);
                ra3Var2 = ra3Var;
                ra3Var2.p(false);
            }
        } else {
            dm1Var2 = dm1Var;
            z3 = z3;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new fl((Object) dm1Var2, z3, lu4Var, i, 1);
        }
    }

    public static final void b(final List list, final int i, final z83 z83Var, int i2, x25 x25Var, ra3 ra3Var, final int i3, final int i4) {
        int i5;
        final int i6;
        final x25 x25Var2;
        list.getClass();
        z83Var.getClass();
        ra3Var.c0(-1411115307);
        int i7 = i3 | (ra3Var.f(list) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128) | (((i4 & 8) == 0 && ra3Var.d(i2)) ? 2048 : 1024);
        int i8 = i4 & 16;
        if (i8 != 0) {
            i5 = i7 | 24576;
        } else {
            i5 = i7 | (ra3Var.d(x25Var == null ? -1 : x25Var.ordinal()) ? 16384 : 8192);
        }
        if (ra3Var.R(i5 & 1, (i5 & 9363) != 9362)) {
            ra3Var.W();
            if ((i3 & 1) == 0 || ra3Var.A()) {
                i6 = (i4 & 8) != 0 ? R.string.capsule_demo_player_app : i2;
                if (i8 != 0) {
                    x25Var2 = x25.V;
                }
                ra3Var.q();
                e39.a(a.a(x25Var2), i29.c(1307269653, new ir0(list, i, z83Var, i6), ra3Var), ra3Var, 56);
            } else {
                ra3Var.U();
                i6 = i2;
            }
            x25Var2 = x25Var;
            ra3Var.q();
            e39.a(a.a(x25Var2), i29.c(1307269653, new ir0(list, i, z83Var, i6), ra3Var), ra3Var, 56);
        } else {
            ra3Var.U();
            i6 = i2;
            x25Var2 = x25Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(list, i, z83Var, i6, x25Var2, i3, i4) { // from class: nr0
                public final /* synthetic */ List U;
                public final /* synthetic */ int V;
                public final /* synthetic */ z83 W;
                public final /* synthetic */ int X;
                public final /* synthetic */ x25 Y;
                public final /* synthetic */ int Z;

                {
                    this.Z = i4;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(1);
                    tr0.b(this.U, this.V, this.W, this.X, this.Y, (ra3) obj, iJ, this.Z);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(List list, int i, z83 z83Var, final int i2, ra3 ra3Var, int i3) {
        boolean z;
        Object objValueOf;
        int i4;
        ra3Var.c0(-481295212);
        int i5 = i3 | (ra3Var.f(list) ? 4 : 2) | (ra3Var.d(i) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128) | (ra3Var.d(i2) ? 2048 : 1024);
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            int i6 = i5 & 14;
            boolean z2 = i6 == 4;
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (z2 || objO == obj) {
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            iu0 iu0Var = ((dm1) it.next()).c;
                            if (iu0Var == iu0.R0 || iu0Var == iu0.S0) {
                                z = true;
                            }
                        } else {
                            z = false;
                        }
                    }
                } else {
                    z = false;
                }
                objO = Boolean.valueOf(z);
                ra3Var.k0(objO);
            }
            final boolean zBooleanValue = ((Boolean) objO).booleanValue();
            boolean z3 = i6 == 4;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == obj) {
                objO2 = df1.g0(list, new e53(11));
                ra3Var.k0(objO2);
            }
            final List list2 = (List) objO2;
            boolean zF = ra3Var.f(list2);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj) {
                objValueOf = Integer.valueOf((int) q39.c(list2));
                ra3Var.k0(objValueOf);
            } else {
                objValueOf = objO3;
            }
            int iIntValue = ((Number) objValueOf).intValue();
            int size = list2.size();
            Iterator it2 = list2.iterator();
            int i7 = 0;
            while (true) {
                i4 = -1;
                if (!it2.hasNext()) {
                    i7 = -1;
                    break;
                } else if (((int) ((dm1) it2.next()).a) == i) {
                    break;
                } else {
                    i7++;
                }
            }
            Iterator it3 = list2.iterator();
            int i8 = 0;
            while (it3.hasNext()) {
                Iterator it4 = it3;
                if (((int) ((dm1) it3.next()).a) == iIntValue) {
                    i4 = i8;
                    break;
                } else {
                    i8++;
                    it3 = it4;
                }
            }
            boolean z4 = i != iIntValue;
            int i9 = i5 & 896;
            boolean zH = (i9 == 256) | ra3Var.h(list2);
            Object objO4 = ra3Var.O();
            if (zH || objO4 == obj) {
                objO4 = new or0(z83Var, list2, 0);
                ra3Var.k0(objO4);
            }
            z83 z83Var2 = (z83) objO4;
            boolean z5 = i9 == 256;
            Object objO5 = ra3Var.O();
            if (z5 || objO5 == obj) {
                objO5 = new pr0(0, z83Var);
                ra3Var.k0(objO5);
            }
            x83 x83Var = (x83) objO5;
            boolean zH2 = ra3Var.h(list2);
            Object objO6 = ra3Var.O();
            if (zH2 || objO6 == obj) {
                objO6 = new qr0(0, list2);
                ra3Var.k0(objO6);
            }
            z83 z83Var3 = (z83) objO6;
            boolean zH3 = ra3Var.h(list2);
            Object objO7 = ra3Var.O();
            if (zH3 || objO7 == obj) {
                objO7 = new qr0(1, list2);
                ra3Var.k0(objO7);
            }
            z83 z83Var4 = (z83) objO7;
            boolean zH4 = ra3Var.h(list2);
            Object objO8 = ra3Var.O();
            if (zH4 || objO8 == obj) {
                objO8 = new qr0(2, list2);
                ra3Var.k0(objO8);
            }
            dj6.d(R.string.capsule_icon, size, i7, i4, z83Var2, x83Var, null, z4, z83Var3, null, null, null, z83Var4, (z83) objO8, 0, i29.c(2114414110, new r93() { // from class: rr0
                /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
                /* JADX WARN: Code duplicated, block: B:55:0x0103  */
                /* JADX WARN: Code duplicated, block: B:56:0x0119  */
                /* JADX WARN: Code duplicated, block: B:59:0x0129  */
                /* JADX WARN: Code duplicated, block: B:60:0x0130  */
                @Override // defpackage.r93
                public final Object g(Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
                    int i10;
                    boolean zBooleanValue2;
                    boolean zBooleanValue3;
                    iu4 iu4Var;
                    lu4 lu4VarI;
                    s70 s70Var = (s70) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    boolean zBooleanValue4 = ((Boolean) obj4).booleanValue();
                    lu4 lu4Var = (lu4) obj5;
                    ra3 ra3Var2 = (ra3) obj6;
                    int iIntValue3 = ((Integer) obj7).intValue();
                    b30 b30Var = ro3.Z;
                    s70Var.getClass();
                    lu4Var.getClass();
                    if ((iIntValue3 & 6) == 0) {
                        i10 = (ra3Var2.f(s70Var) ? 4 : 2) | iIntValue3;
                    } else {
                        i10 = iIntValue3;
                    }
                    if ((iIntValue3 & 48) == 0) {
                        i10 |= ra3Var2.d(iIntValue2) ? 32 : 16;
                    }
                    if ((iIntValue3 & 384) == 0) {
                        i10 |= ra3Var2.g(zBooleanValue4) ? 256 : 128;
                    }
                    if ((iIntValue3 & 3072) == 0) {
                        i10 |= ra3Var2.f(lu4Var) ? 2048 : 1024;
                    }
                    if (ra3Var2.R(i10 & 1, (i10 & 9363) != 9362)) {
                        dm1 dm1Var = (dm1) list2.get(iIntValue2);
                        iu0 iu0Var2 = dm1Var.c;
                        if (taa.h(iu0Var2)) {
                            ra3Var2.a0(432435909);
                            zBooleanValue2 = ((Boolean) ra3Var2.j(dj6.i)).booleanValue();
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(520612528);
                            ra3Var2.p(false);
                            zBooleanValue2 = false;
                        }
                        if (zBooleanValue2) {
                            ra3Var2.a0(520632714);
                            tr0.d(dm1Var, zBooleanValue4, i2, ze9.k(nt6.c(s70Var.a(lu4Var, b30Var), 1.0f), tr0.b, 0.0f, 2), ra3Var2, (i10 >> 3) & 112);
                            ra3Var2.p(false);
                        } else if (zBooleanValue) {
                            iu0 iu0Var3 = iu0.b0;
                            iu0 iu0Var4 = iu0.S0;
                            if (iu0Var2 == iu0Var3 || iu0Var2 == iu0Var4) {
                                ra3Var2.a0(521150011);
                                tr0.f(iu0Var2 == iu0Var4, zBooleanValue4, s70Var.a(lu4Var, b30Var), ra3Var2, (i10 >> 3) & 112);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(432461161);
                                lu4 lu4VarA = s70Var.a(lu4Var, b30Var);
                                if (taa.i(iu0Var2)) {
                                    ra3Var2.a0(432471141);
                                    zBooleanValue3 = ((Boolean) ra3Var2.j(dj6.i)).booleanValue();
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(521704720);
                                    ra3Var2.p(false);
                                    zBooleanValue3 = false;
                                }
                                iu4Var = iu4.b;
                                if (zBooleanValue3) {
                                    lu4VarI = nt6.k(iu4Var, 48.0f, 24.0f);
                                } else {
                                    lu4VarI = nt6.i(iu4Var, 24.0f);
                                }
                                tr0.a(dm1Var, zBooleanValue4, lu4VarA.c(lu4VarI), ra3Var2, (i10 >> 3) & 112);
                                ra3Var2.p(false);
                            }
                        } else {
                            ra3Var2.a0(432461161);
                            lu4 lu4VarA2 = s70Var.a(lu4Var, b30Var);
                            if (taa.i(iu0Var2)) {
                                ra3Var2.a0(432471141);
                                zBooleanValue3 = ((Boolean) ra3Var2.j(dj6.i)).booleanValue();
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(521704720);
                                ra3Var2.p(false);
                                zBooleanValue3 = false;
                            }
                            iu4Var = iu4.b;
                            if (zBooleanValue3) {
                                lu4VarI = nt6.k(iu4Var, 48.0f, 24.0f);
                            } else {
                                lu4VarI = nt6.i(iu4Var, 24.0f);
                            }
                            tr0.a(dm1Var, zBooleanValue4, lu4VarA2.c(lu4VarI), ra3Var2, (i10 >> 3) & 112);
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 0, 20032);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ir0(list, i, z83Var, i2, i3);
        }
    }

    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [boolean, int] */
    public static final void d(dm1 dm1Var, boolean z, int i, lu4 lu4Var, ra3 ra3Var, int i2) {
        int i3;
        long j;
        String strC;
        String str;
        ?? r5;
        ra3 ra3Var2 = ra3Var;
        iu0 iu0Var = dm1Var.c;
        ra3Var2.c0(542735934);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? ra3Var2.f(dm1Var) : ra3Var2.h(dm1Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var2.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var2.d(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var2.f(lu4Var) ? 2048 : 1024;
        }
        if (ra3Var2.R(i3 & 1, (i3 & 1171) != 1170)) {
            if (z) {
                ra3Var2.a0(1878195909);
                j = ((hn4) ra3Var2.j(jn4.a)).a.a;
            } else {
                ra3Var2.a0(1878197159);
                j = ((hn4) ra3Var2.j(jn4.a)).a.q;
            }
            ra3Var2.p(false);
            long j2 = j;
            int iOrdinal = iu0Var.ordinal();
            if (iOrdinal != 50) {
                switch (iOrdinal) {
                    case 37:
                        ra3Var2.a0(-1903828890);
                        ra3Var2.p(false);
                        strC = "1:23";
                        break;
                    case 38:
                        ra3Var2.a0(-1905242938);
                        ra3Var2.p(false);
                        strC = "73%";
                        break;
                    case 39:
                        ra3Var2.a0(1878214381);
                        strC = p6a.c(R.string.capsule_demo_chip_text, ra3Var2);
                        ra3Var2.p(false);
                        break;
                    case 40:
                        ra3Var2.a0(1878206649);
                        strC = p6a.c(i, ra3Var2);
                        ra3Var2.p(false);
                        break;
                    case 41:
                        ra3Var2.a0(1878208874);
                        strC = p6a.c(R.string.capsule_demo_person, ra3Var2);
                        ra3Var2.p(false);
                        break;
                    case 42:
                        ra3Var2.a0(1878211659);
                        strC = p6a.c(R.string.capsule_demo_message, ra3Var2);
                        ra3Var2.p(false);
                        break;
                    default:
                        ra3Var2.a0(1878217927);
                        Integer num = dm1Var.f;
                        if (num == null) {
                            ra3Var2.a0(-1904812663);
                            ra3Var2.p(false);
                            strC = null;
                        } else {
                            ra3Var2.a0(-1904812662);
                            strC = p6a.c(num.intValue(), ra3Var2);
                            ra3Var2.p(false);
                        }
                        if (strC == null) {
                            strC = "";
                        }
                        ra3Var2.p(false);
                        break;
                }
            } else {
                ra3Var2.a0(1878202982);
                strC = "24 " + g((x25) ra3Var2.j(a), false, ra3Var2);
                ra3Var2.p(false);
            }
            hd7 hd7VarA = hd7.a(((hn4) ra3Var2.j(jn4.a)).b.i, j2, 0L, null, null, 0L, jaa.g(1.15f, 8589934592L), null, new bd4(yc4.b, 17, 0), 0, 15564798);
            boolean z2 = iu0Var == iu0.G0;
            f96 f96VarA = e96.a(i18.d, ro3.f0, ra3Var2, 54);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, lu4Var);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, f96VarA);
            t58.e(m7a.Z, ra3Var2, qk5VarL);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD);
            if (z2) {
                ra3Var2.a0(1133625707);
                zg5 zg5VarB = r89.b(R.drawable.ic_demo_chip_car, ra3Var2, 0);
                iu4 iu4Var = iu4.b;
                str = strC;
                uq3.b(zg5VarB, null, nt6.i(iu4Var, 18.0f), j2, ra3Var2, 440, 0);
                h5a.b(ra3Var2, nt6.n(iu4Var, 4.0f));
                r5 = 0;
                ra3Var2.p(false);
            } else {
                str = strC;
                r5 = 0;
                ra3Var2.a0(1133776584);
                ra3Var2.p(false);
            }
            b7a.a(new k74(1.0f, r5), null, i29.c(-1077784892, new kr0(str, hd7VarA, z2, (int) r5), ra3Var2), ra3Var, 3072, 6);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new lr0(dm1Var, z, i, lu4Var, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153  */
    /* JADX WARN: Code duplicated, block: B:103:0x0181 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:104:0x0183  */
    /* JADX WARN: Code duplicated, block: B:106:0x019e  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf A[PHI: r3 r7
      0x00bf: PHI (r3v31 int) = (r3v9 int), (r3v9 int), (r3v32 int) binds: [B:74:0x00c9, B:68:0x00bc, B:69:0x00be] A[DONT_GENERATE, DONT_INLINE]
      0x00bf: PHI (r7v10 float) = (r7v5 float), (r7v2 float), (r7v2 float) binds: [B:74:0x00c9, B:68:0x00bc, B:69:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x0119  */
    /* JADX WARN: Code duplicated, block: B:89:0x0131  */
    /* JADX WARN: Code duplicated, block: B:91:0x0137  */
    /* JADX WARN: Code duplicated, block: B:97:0x0148 A[ADDED_TO_REGION] */
    public static final void e(final dm1 dm1Var, final boolean z, final long j, final lu4 lu4Var, float f, int i, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        float f2;
        int i5;
        boolean z2;
        final float f3;
        final int i6;
        m16 m16VarT;
        int i7;
        int i8;
        ji4 ji4Var;
        zh4 zh4VarE;
        Object objO;
        Object obj;
        boolean zBooleanValue;
        boolean zH;
        Object sr0Var;
        zh4 zh4Var;
        Object obj2;
        ji4 ji4Var2;
        boolean zF;
        Object objO2;
        int i9;
        ra3Var.c0(1456011070);
        if ((i2 & 6) == 0) {
            i4 = ((i2 & 8) == 0 ? ra3Var.f(dm1Var) : ra3Var.h(dm1Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= ra3Var.e(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= ra3Var.f(lu4Var) ? 2048 : 1024;
        }
        int i10 = i3 & 16;
        if (i10 == 0) {
            if ((i2 & 24576) == 0) {
                f2 = f;
                i4 |= ra3Var.c(f2) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    i5 = i;
                    if (ra3Var.d(i5)) {
                        i9 = 131072;
                    }
                    i4 |= i9;
                } else {
                    i5 = i;
                }
                i9 = ShadeBlockUserService.DISABLE_EXPAND;
                i4 |= i9;
            } else {
                i5 = i;
            }
            if ((74899 & i4) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var.R(i4 & 1, z2)) {
                ra3Var.W();
                if ((i2 & 1) != 0 || ra3Var.A()) {
                    if (i10 != 0) {
                        f2 = 1.0f;
                    }
                    if ((i3 & 32) != 0) {
                        i7 = i4 & (-458753);
                        i8 = dm1Var.e;
                    }
                    ra3Var.q();
                    oy4 oy4VarF = kw9.f(i8, ra3Var, (i7 >> 15) & 14);
                    ji4Var = (ji4) oy4VarF.getValue();
                    int i11 = (i7 & 112) | ((i7 >> 6) & 896);
                    zh4VarE = t18.e(ra3Var);
                    objO = ra3Var.O();
                    obj = wk1.a;
                    if (objO == obj) {
                        objO = Boolean.valueOf(z);
                        ra3Var.k0(objO);
                    }
                    zBooleanValue = ((Boolean) objO).booleanValue();
                    Boolean boolValueOf = Boolean.valueOf(z);
                    zH = ra3Var.h(ji4Var) | ((((i11 & 112) ^ 48) <= 32 && ra3Var.g(z)) || (i11 & 48) == 32) | ra3Var.f(zh4VarE) | ((((i11 & 896) ^ 384) <= 256 && ra3Var.c(f2)) || (i11 & 384) == 256);
                    Object objO3 = ra3Var.O();
                    if (!zH || objO3 == obj) {
                        zh4Var = zh4VarE;
                        obj2 = obj;
                        ji4Var2 = ji4Var;
                        sr0Var = new sr0(ji4Var2, z, zBooleanValue, zh4Var, f2, null);
                        ra3Var.k0(sr0Var);
                    } else {
                        sr0Var = objO3;
                        obj2 = obj;
                        zh4Var = zh4VarE;
                        ji4Var2 = ji4Var;
                    }
                    f79.d(ji4Var2, boolValueOf, (n93) sr0Var, ra3Var);
                    ji4 ji4Var3 = (ji4) oy4VarF.getValue();
                    ui4 ui4VarF = r48.f(j, ra3Var);
                    zF = ra3Var.f(zh4Var);
                    objO2 = ra3Var.O();
                    if (zF || objO2 == obj2) {
                        objO2 = new rd0(zh4Var, 1);
                        ra3Var.k0(objO2);
                    }
                    q48.b(ji4Var3, (x83) objO2, lu4Var, ui4VarF, ra3Var, ((i7 >> 3) & 896) | 1073741824);
                    f3 = f2;
                    i6 = i8;
                } else {
                    ra3Var.U();
                    if ((i3 & 32) != 0) {
                        i4 &= -458753;
                    }
                }
                i7 = i4;
                i8 = i5;
                ra3Var.q();
                oy4 oy4VarF2 = kw9.f(i8, ra3Var, (i7 >> 15) & 14);
                ji4Var = (ji4) oy4VarF2.getValue();
                int i12 = (i7 & 112) | ((i7 >> 6) & 896);
                zh4VarE = t18.e(ra3Var);
                objO = ra3Var.O();
                obj = wk1.a;
                if (objO == obj) {
                    objO = Boolean.valueOf(z);
                    ra3Var.k0(objO);
                }
                zBooleanValue = ((Boolean) objO).booleanValue();
                Boolean boolValueOf2 = Boolean.valueOf(z);
                zH = ra3Var.h(ji4Var) | ((((i12 & 112) ^ 48) <= 32 && ra3Var.g(z)) || (i12 & 48) == 32) | ra3Var.f(zh4VarE) | ((((i12 & 896) ^ 384) <= 256 && ra3Var.c(f2)) || (i12 & 384) == 256);
                Object objO4 = ra3Var.O();
                if (zH) {
                    zh4Var = zh4VarE;
                    obj2 = obj;
                    ji4Var2 = ji4Var;
                    sr0Var = new sr0(ji4Var2, z, zBooleanValue, zh4Var, f2, null);
                    ra3Var.k0(sr0Var);
                } else {
                    zh4Var = zh4VarE;
                    obj2 = obj;
                    ji4Var2 = ji4Var;
                    sr0Var = new sr0(ji4Var2, z, zBooleanValue, zh4Var, f2, null);
                    ra3Var.k0(sr0Var);
                }
                f79.d(ji4Var2, boolValueOf2, (n93) sr0Var, ra3Var);
                ji4 ji4Var4 = (ji4) oy4VarF2.getValue();
                ui4 ui4VarF2 = r48.f(j, ra3Var);
                zF = ra3Var.f(zh4Var);
                objO2 = ra3Var.O();
                if (zF) {
                    objO2 = new rd0(zh4Var, 1);
                    ra3Var.k0(objO2);
                } else {
                    objO2 = new rd0(zh4Var, 1);
                    ra3Var.k0(objO2);
                }
                q48.b(ji4Var4, (x83) objO2, lu4Var, ui4VarF2, ra3Var, ((i7 >> 3) & 896) | 1073741824);
                f3 = f2;
                i6 = i8;
            } else {
                ra3Var.U();
                f3 = f2;
                i6 = i5;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: mr0
                    @Override // defpackage.n93
                    public final Object k(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        tr0.e(dm1Var, z, j, lu4Var, f3, i6, (ra3) obj3, hv9.j(i2 | 1), i3);
                        return mm7.a;
                    }
                };
            }
        }
        i4 |= 24576;
        f2 = f;
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                i5 = i;
                if (ra3Var.d(i5)) {
                    i9 = 131072;
                }
                i4 |= i9;
            } else {
                i5 = i;
            }
            i9 = ShadeBlockUserService.DISABLE_EXPAND;
            i4 |= i9;
        } else {
            i5 = i;
        }
        if ((74899 & i4) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var.R(i4 & 1, z2)) {
            ra3Var.W();
            if ((i2 & 1) != 0) {
                if (i10 != 0) {
                    f2 = 1.0f;
                }
                if ((i3 & 32) != 0) {
                    i7 = i4 & (-458753);
                    i8 = dm1Var.e;
                } else {
                    i7 = i4;
                    i8 = i5;
                }
            } else {
                if (i10 != 0) {
                    f2 = 1.0f;
                }
                if ((i3 & 32) != 0) {
                    i7 = i4 & (-458753);
                    i8 = dm1Var.e;
                } else {
                    i7 = i4;
                    i8 = i5;
                }
            }
            ra3Var.q();
            oy4 oy4VarF3 = kw9.f(i8, ra3Var, (i7 >> 15) & 14);
            ji4Var = (ji4) oy4VarF3.getValue();
            int i13 = (i7 & 112) | ((i7 >> 6) & 896);
            zh4VarE = t18.e(ra3Var);
            objO = ra3Var.O();
            obj = wk1.a;
            if (objO == obj) {
                objO = Boolean.valueOf(z);
                ra3Var.k0(objO);
            }
            zBooleanValue = ((Boolean) objO).booleanValue();
            Boolean boolValueOf3 = Boolean.valueOf(z);
            zH = ra3Var.h(ji4Var) | ((((i13 & 112) ^ 48) <= 32 && ra3Var.g(z)) || (i13 & 48) == 32) | ra3Var.f(zh4VarE) | ((((i13 & 896) ^ 384) <= 256 && ra3Var.c(f2)) || (i13 & 384) == 256);
            Object objO5 = ra3Var.O();
            if (zH) {
                zh4Var = zh4VarE;
                obj2 = obj;
                ji4Var2 = ji4Var;
                sr0Var = new sr0(ji4Var2, z, zBooleanValue, zh4Var, f2, null);
                ra3Var.k0(sr0Var);
            } else {
                zh4Var = zh4VarE;
                obj2 = obj;
                ji4Var2 = ji4Var;
                sr0Var = new sr0(ji4Var2, z, zBooleanValue, zh4Var, f2, null);
                ra3Var.k0(sr0Var);
            }
            f79.d(ji4Var2, boolValueOf3, (n93) sr0Var, ra3Var);
            ji4 ji4Var5 = (ji4) oy4VarF3.getValue();
            ui4 ui4VarF3 = r48.f(j, ra3Var);
            zF = ra3Var.f(zh4Var);
            objO2 = ra3Var.O();
            if (zF) {
                objO2 = new rd0(zh4Var, 1);
                ra3Var.k0(objO2);
            } else {
                objO2 = new rd0(zh4Var, 1);
                ra3Var.k0(objO2);
            }
            q48.b(ji4Var5, (x83) objO2, lu4Var, ui4VarF3, ra3Var, ((i7 >> 3) & 896) | 1073741824);
            f3 = f2;
            i6 = i8;
        } else {
            ra3Var.U();
            f3 = f2;
            i6 = i5;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: mr0
                @Override // defpackage.n93
                public final Object k(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    tr0.e(dm1Var, z, j, lu4Var, f3, i6, (ra3) obj3, hv9.j(i2 | 1), i3);
                    return mm7.a;
                }
            };
        }
    }

    public static final void f(boolean z, boolean z2, lu4 lu4Var, ra3 ra3Var, int i) {
        int i2;
        lu4 lu4Var2;
        m16 m16VarT;
        jr0 jr0Var;
        long j;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(1941159919);
        if ((i & 6) == 0) {
            i2 = (ra3Var2.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.g(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var2.f(lu4Var) ? 256 : 128;
        }
        if (ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
            if (z2) {
                ra3Var2.a0(1438880022);
                j = ((hn4) ra3Var2.j(jn4.a)).a.a;
            } else {
                ra3Var2.a0(1438881272);
                j = ((hn4) ra3Var2.j(jn4.a)).a.q;
            }
            ra3Var2.p(false);
            hd7 hd7VarA = hd7.a(((hn4) ra3Var2.j(jn4.a)).b.h, j, 0L, n63.d0, null, 0L, 0L, null, new bd4(yc4.b, 17, 0), 0, 15695866);
            if (z) {
                lu4Var2 = lu4Var;
                ra3Var2.a0(1656100531);
                ra3Var2.p(false);
                String strG = g((x25) ra3Var2.j(a), true, ra3Var2);
                hh1 hh1VarA = gh1.a(i18.d, ro3.i0, ra3Var2, 54);
                int iHashCode = Long.hashCode(ra3Var2.T);
                qk5 qk5VarL = ra3Var2.l();
                lu4 lu4VarD = x29.d(ra3Var2, lu4Var2);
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
                i5a.a("24", null, hd7.a(hd7VarA, 0L, jaa.f(15), null, null, 0L, jaa.f(15), null, null, 0, 16646141), 0, false, 1, 0, null, ra3Var2, 1572870, 954);
                ra3Var2 = ra3Var;
                i5a.a(strG, null, hd7.a(hd7VarA, 0L, jaa.f(10), null, null, 0L, jaa.f(11), null, null, 0, 16646141), 0, false, 1, 0, null, ra3Var2, 1572864, 954);
                ra3Var2.p(true);
            } else {
                ra3Var2.a0(1655972718);
                i5a.a("24", lu4Var, hd7.a(hd7VarA, 0L, jaa.f(20), null, null, 0L, jaa.f(20), null, null, 0, 16646141), 0, false, 1, 0, null, ra3Var, ((i2 >> 3) & 112) | 1572870, 952);
                ra3Var.p(false);
                m16VarT = ra3Var.t();
                if (m16VarT == null) {
                    return;
                } else {
                    jr0Var = new jr0(z, z2, lu4Var, i, 0);
                }
            }
            m16VarT.d = jr0Var;
        }
        lu4Var2 = lu4Var;
        ra3Var2.U();
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            jr0Var = new jr0(z, z2, lu4Var2, i, 1);
            m16VarT.d = jr0Var;
        }
    }

    public static final String g(x25 x25Var, boolean z, ra3 ra3Var) {
        String strC = p6a.c(x25Var == x25.U ? R.string.net_speed_mbit : R.string.net_speed_mbyte, ra3Var);
        return z ? r27.Z(r27.V(strC, '/')).toString() : strC;
    }
}
