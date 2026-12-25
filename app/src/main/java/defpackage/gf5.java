package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf5 {
    public static final i07 a = new i07(new ba5(4));
    public static final ql1 b = new ql1(new ba5(5));

    /* JADX WARN: Code duplicated, block: B:100:0x0118  */
    /* JADX WARN: Code duplicated, block: B:102:0x011d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0131  */
    /* JADX WARN: Code duplicated, block: B:109:0x0139  */
    /* JADX WARN: Code duplicated, block: B:112:0x0143  */
    /* JADX WARN: Code duplicated, block: B:114:0x014a  */
    /* JADX WARN: Code duplicated, block: B:120:0x0161 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0164  */
    /* JADX WARN: Code duplicated, block: B:124:0x0168  */
    /* JADX WARN: Code duplicated, block: B:126:0x0170  */
    /* JADX WARN: Code duplicated, block: B:130:0x017f  */
    /* JADX WARN: Code duplicated, block: B:133:0x0184 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x0186  */
    /* JADX WARN: Code duplicated, block: B:135:0x018b  */
    /* JADX WARN: Code duplicated, block: B:136:0x018d  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:139:0x019a  */
    /* JADX WARN: Code duplicated, block: B:141:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:146:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:94:0x0100  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x010b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0115  */
    public static final void a(final lu4 lu4Var, n93 n93Var, ij1 ij1Var, z83 z83Var, boolean z, x83 x83Var, o93 o93Var, float f, final n93 n93Var2, n93 n93Var3, ra3 ra3Var, int i, int i2, int i3) {
        int i4;
        n93 n93Var4;
        ij1 ij1Var2;
        z83 z83Var2;
        boolean z2;
        int i5;
        x83 x83Var2;
        int i6;
        int i7;
        o93 o93Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z3;
        boolean z4;
        x83 x83Var3;
        o93 o93Var3;
        float f2;
        n93 n93Var5;
        m16 m16VarT;
        boolean z5;
        float f3;
        final float f4;
        final x83 x83Var4;
        final boolean z6;
        final n93 n93Var6;
        Object objO;
        int i13;
        n93Var.getClass();
        z83Var.getClass();
        ra3Var.c0(1129756629);
        if ((i & 6) == 0) {
            i4 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= ra3Var.c(32.0f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            n93Var4 = n93Var;
            i4 |= ra3Var.h(n93Var4) ? 256 : 128;
        } else {
            n93Var4 = n93Var;
        }
        if ((i & 3072) == 0) {
            ij1Var2 = ij1Var;
            i4 |= ra3Var.h(ij1Var2) ? 2048 : 1024;
        } else {
            ij1Var2 = ij1Var;
        }
        if ((i & 24576) == 0) {
            z83Var2 = z83Var;
            i4 |= ra3Var.h(z83Var2) ? 16384 : 8192;
        } else {
            z83Var2 = z83Var;
        }
        int i14 = i3 & 32;
        if (i14 == 0) {
            if ((196608 & i) == 0) {
                z2 = z;
                i4 |= ra3Var.g(z2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((1572864 & i) == 0) {
                    x83Var2 = x83Var;
                    if (ra3Var.h(x83Var2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 128;
                if (i7 != 0) {
                    if ((12582912 & i) == 0) {
                        o93Var2 = o93Var;
                        if (ra3Var.h(o93Var2)) {
                            i8 = 8388608;
                        } else {
                            i8 = 4194304;
                        }
                        i4 |= i8;
                    }
                    if ((i & 100663296) != 0) {
                        i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
                    }
                    if ((i & 805306368) == 0) {
                        if (ra3Var.h(n93Var2)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i4 |= i13;
                    }
                    i9 = i4;
                    i10 = i3 & 1024;
                    if (i10 != 0) {
                        i11 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (ra3Var.h(n93Var3)) {
                            i12 = 4;
                        } else {
                            i12 = 2;
                        }
                        i11 = i2 | i12;
                    } else {
                        i11 = i2;
                    }
                    if ((i9 & 306783379) == 306783378 || (i11 & 3) != 2) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (ra3Var.R(i9 & 1, z3)) {
                        ra3Var.W();
                        if ((i & 1) != 0 || ra3Var.A()) {
                            z5 = i14 == 0 ? z2 : true;
                            if (i5 != 0) {
                                objO = ra3Var.O();
                                if (objO == wk1.a) {
                                    objO = new ba5(6);
                                    ra3Var.k0(objO);
                                }
                                x83Var2 = (x83) objO;
                            }
                            if (i7 != 0) {
                                o93Var2 = null;
                            }
                            if ((i3 & 256) == 0) {
                                f3 = f;
                            } else if (o93Var2 != null) {
                                int i15 = st6.a;
                                f3 = 98.0f;
                            } else {
                                f3 = 0.0f;
                            }
                            if (i10 != 0) {
                                f4 = f3;
                                x83Var4 = x83Var2;
                                z6 = z5;
                                n93Var6 = null;
                            } else {
                                f4 = f3;
                                x83Var4 = x83Var2;
                                z6 = z5;
                                n93Var6 = n93Var3;
                            }
                            final o93 o93Var4 = o93Var2;
                            ra3Var.q();
                            final v94 v94VarA = y94.a(0, 0, 3, ra3Var);
                            final n93 n93Var7 = n93Var4;
                            final ij1 ij1Var3 = ij1Var2;
                            final z83 z83Var3 = z83Var2;
                            b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                                @Override // defpackage.o93
                                public final Object h(Object obj, Object obj2, Object obj3) {
                                    u70 u70Var = (u70) obj;
                                    ra3 ra3Var2 = (ra3) obj2;
                                    int iIntValue = ((Integer) obj3).intValue();
                                    u70Var.getClass();
                                    int i16 = 2;
                                    if ((iIntValue & 6) == 0) {
                                        iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                                    }
                                    int i17 = 1;
                                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                        boolean zI = gf5.i(u70Var.d(), u70Var.c());
                                        lu4 lu4Var2 = lu4Var;
                                        v94 v94Var = v94VarA;
                                        boolean z7 = z6;
                                        x83 x83Var5 = x83Var4;
                                        z83 z83Var4 = z83Var3;
                                        o93 o93Var5 = o93Var4;
                                        n93 n93Var8 = n93Var6;
                                        n93 n93Var9 = n93Var2;
                                        n93 n93Var10 = n93Var7;
                                        ij1 ij1Var4 = ij1Var3;
                                        if (zI) {
                                            ra3Var2.a0(1451256375);
                                            gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var8, n93Var9, i17), ra3Var2), i29.c(-1831210722, new j9(n93Var10, ij1Var4), ra3Var2), z83Var4, o93Var5, ra3Var2, 1769472);
                                            ra3Var2.p(false);
                                        } else {
                                            ra3Var2.a0(1451754018);
                                            gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var8, n93Var10, i16), ra3Var2), i29.c(1227738105, new j9(ij1Var4, n93Var9, 3), ra3Var2), z83Var4, z7, x83Var5, o93Var5, v94Var, ra3Var2, 3456, 0);
                                            ra3Var2.p(false);
                                        }
                                    } else {
                                        ra3Var2.U();
                                    }
                                    return mm7.a;
                                }
                            }, ra3Var), ra3Var, 3078, 6);
                            z4 = z6;
                            x83Var3 = x83Var4;
                            f2 = f4;
                            o93Var3 = o93Var4;
                            n93Var5 = n93Var6;
                        } else {
                            ra3Var.U();
                            f4 = f;
                            n93Var6 = n93Var3;
                            z6 = z2;
                            x83Var4 = x83Var2;
                        }
                        final o93 o93Var5 = o93Var2;
                        ra3Var.q();
                        final v94 v94VarA2 = y94.a(0, 0, 3, ra3Var);
                        final n93 n93Var8 = n93Var4;
                        final ij1 ij1Var4 = ij1Var2;
                        final z83 z83Var4 = z83Var2;
                        b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                            @Override // defpackage.o93
                            public final Object h(Object obj, Object obj2, Object obj3) {
                                u70 u70Var = (u70) obj;
                                ra3 ra3Var2 = (ra3) obj2;
                                int iIntValue = ((Integer) obj3).intValue();
                                u70Var.getClass();
                                int i16 = 2;
                                if ((iIntValue & 6) == 0) {
                                    iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                                }
                                int i17 = 1;
                                if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                    boolean zI = gf5.i(u70Var.d(), u70Var.c());
                                    lu4 lu4Var2 = lu4Var;
                                    v94 v94Var = v94VarA2;
                                    boolean z7 = z6;
                                    x83 x83Var5 = x83Var4;
                                    z83 z83Var5 = z83Var4;
                                    o93 o93Var6 = o93Var5;
                                    n93 n93Var9 = n93Var6;
                                    n93 n93Var10 = n93Var2;
                                    n93 n93Var11 = n93Var8;
                                    ij1 ij1Var5 = ij1Var4;
                                    if (zI) {
                                        ra3Var2.a0(1451256375);
                                        gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var9, n93Var10, i17), ra3Var2), i29.c(-1831210722, new j9(n93Var11, ij1Var5), ra3Var2), z83Var5, o93Var6, ra3Var2, 1769472);
                                        ra3Var2.p(false);
                                    } else {
                                        ra3Var2.a0(1451754018);
                                        gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var9, n93Var11, i16), ra3Var2), i29.c(1227738105, new j9(ij1Var5, n93Var10, 3), ra3Var2), z83Var5, z7, x83Var5, o93Var6, v94Var, ra3Var2, 3456, 0);
                                        ra3Var2.p(false);
                                    }
                                } else {
                                    ra3Var2.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var), ra3Var, 3078, 6);
                        z4 = z6;
                        x83Var3 = x83Var4;
                        f2 = f4;
                        o93Var3 = o93Var5;
                        n93Var5 = n93Var6;
                    } else {
                        ra3Var.U();
                        z4 = z2;
                        x83Var3 = x83Var2;
                        o93Var3 = o93Var2;
                        f2 = f;
                        n93Var5 = n93Var3;
                    }
                    m16VarT = ra3Var.t();
                    if (m16VarT != null) {
                        m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
                    }
                }
                i4 |= 12582912;
                o93Var2 = o93Var;
                if ((i & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
                }
                if ((i & 805306368) == 0) {
                    if (ra3Var.h(n93Var2)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                i9 = i4;
                i10 = i3 & 1024;
                if (i10 != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (ra3Var.h(n93Var3)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (ra3Var.R(i9 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if (i14 == 0) {
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i7 != 0) {
                            o93Var2 = null;
                        }
                        if ((i3 & 256) == 0) {
                            f3 = f;
                        } else if (o93Var2 != null) {
                            int i16 = st6.a;
                            f3 = 98.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        if (i10 != 0) {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = null;
                        } else {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = n93Var3;
                        }
                    } else {
                        if (i14 == 0) {
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i7 != 0) {
                            o93Var2 = null;
                        }
                        if ((i3 & 256) == 0) {
                            f3 = f;
                        } else if (o93Var2 != null) {
                            int i17 = st6.a;
                            f3 = 98.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        if (i10 != 0) {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = null;
                        } else {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = n93Var3;
                        }
                    }
                    final o93 o93Var6 = o93Var2;
                    ra3Var.q();
                    final v94 v94VarA3 = y94.a(0, 0, 3, ra3Var);
                    final n93 n93Var9 = n93Var4;
                    final ij1 ij1Var5 = ij1Var2;
                    final z83 z83Var5 = z83Var2;
                    b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            u70 u70Var = (u70) obj;
                            ra3 ra3Var2 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            u70Var.getClass();
                            int i18 = 2;
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                            }
                            int i19 = 1;
                            if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean zI = gf5.i(u70Var.d(), u70Var.c());
                                lu4 lu4Var2 = lu4Var;
                                v94 v94Var = v94VarA3;
                                boolean z7 = z6;
                                x83 x83Var5 = x83Var4;
                                z83 z83Var6 = z83Var5;
                                o93 o93Var7 = o93Var6;
                                n93 n93Var10 = n93Var6;
                                n93 n93Var11 = n93Var2;
                                n93 n93Var12 = n93Var9;
                                ij1 ij1Var6 = ij1Var5;
                                if (zI) {
                                    ra3Var2.a0(1451256375);
                                    gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var10, n93Var11, i19), ra3Var2), i29.c(-1831210722, new j9(n93Var12, ij1Var6), ra3Var2), z83Var6, o93Var7, ra3Var2, 1769472);
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(1451754018);
                                    gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var10, n93Var12, i18), ra3Var2), i29.c(1227738105, new j9(ij1Var6, n93Var11, 3), ra3Var2), z83Var6, z7, x83Var5, o93Var7, v94Var, ra3Var2, 3456, 0);
                                    ra3Var2.p(false);
                                }
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 3078, 6);
                    z4 = z6;
                    x83Var3 = x83Var4;
                    f2 = f4;
                    o93Var3 = o93Var6;
                    n93Var5 = n93Var6;
                } else {
                    ra3Var.U();
                    z4 = z2;
                    x83Var3 = x83Var2;
                    o93Var3 = o93Var2;
                    f2 = f;
                    n93Var5 = n93Var3;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
                }
            }
            i4 |= 1572864;
            x83Var2 = x83Var;
            i7 = i3 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    o93Var2 = o93Var;
                    if (ra3Var.h(o93Var2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
                }
                if ((i & 805306368) == 0) {
                    if (ra3Var.h(n93Var2)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                i9 = i4;
                i10 = i3 & 1024;
                if (i10 != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (ra3Var.h(n93Var3)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (ra3Var.R(i9 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if (i14 == 0) {
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i7 != 0) {
                            o93Var2 = null;
                        }
                        if ((i3 & 256) == 0) {
                            f3 = f;
                        } else if (o93Var2 != null) {
                            int i18 = st6.a;
                            f3 = 98.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        if (i10 != 0) {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = null;
                        } else {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = n93Var3;
                        }
                    } else {
                        if (i14 == 0) {
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i7 != 0) {
                            o93Var2 = null;
                        }
                        if ((i3 & 256) == 0) {
                            f3 = f;
                        } else if (o93Var2 != null) {
                            int i19 = st6.a;
                            f3 = 98.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        if (i10 != 0) {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = null;
                        } else {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = n93Var3;
                        }
                    }
                    final o93 o93Var7 = o93Var2;
                    ra3Var.q();
                    final v94 v94VarA4 = y94.a(0, 0, 3, ra3Var);
                    final n93 n93Var10 = n93Var4;
                    final ij1 ij1Var6 = ij1Var2;
                    final z83 z83Var6 = z83Var2;
                    b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            u70 u70Var = (u70) obj;
                            ra3 ra3Var2 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            u70Var.getClass();
                            int i110 = 2;
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                            }
                            int i111 = 1;
                            if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean zI = gf5.i(u70Var.d(), u70Var.c());
                                lu4 lu4Var2 = lu4Var;
                                v94 v94Var = v94VarA4;
                                boolean z7 = z6;
                                x83 x83Var5 = x83Var4;
                                z83 z83Var7 = z83Var6;
                                o93 o93Var8 = o93Var7;
                                n93 n93Var11 = n93Var6;
                                n93 n93Var12 = n93Var2;
                                n93 n93Var13 = n93Var10;
                                ij1 ij1Var7 = ij1Var6;
                                if (zI) {
                                    ra3Var2.a0(1451256375);
                                    gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var11, n93Var12, i111), ra3Var2), i29.c(-1831210722, new j9(n93Var13, ij1Var7), ra3Var2), z83Var7, o93Var8, ra3Var2, 1769472);
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(1451754018);
                                    gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var11, n93Var13, i110), ra3Var2), i29.c(1227738105, new j9(ij1Var7, n93Var12, 3), ra3Var2), z83Var7, z7, x83Var5, o93Var8, v94Var, ra3Var2, 3456, 0);
                                    ra3Var2.p(false);
                                }
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 3078, 6);
                    z4 = z6;
                    x83Var3 = x83Var4;
                    f2 = f4;
                    o93Var3 = o93Var7;
                    n93Var5 = n93Var6;
                } else {
                    ra3Var.U();
                    z4 = z2;
                    x83Var3 = x83Var2;
                    o93Var3 = o93Var2;
                    f2 = f;
                    n93Var5 = n93Var3;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
                }
            }
            i4 |= 12582912;
            o93Var2 = o93Var;
            if ((i & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (ra3Var.h(n93Var2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            i9 = i4;
            i10 = i3 & 1024;
            if (i10 != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (ra3Var.h(n93Var3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i9 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i14 == 0) {
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i7 != 0) {
                        o93Var2 = null;
                    }
                    if ((i3 & 256) == 0) {
                        f3 = f;
                    } else if (o93Var2 != null) {
                        int i110 = st6.a;
                        f3 = 98.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i10 != 0) {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = null;
                    } else {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = n93Var3;
                    }
                } else {
                    if (i14 == 0) {
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i7 != 0) {
                        o93Var2 = null;
                    }
                    if ((i3 & 256) == 0) {
                        f3 = f;
                    } else if (o93Var2 != null) {
                        int i111 = st6.a;
                        f3 = 98.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i10 != 0) {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = null;
                    } else {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = n93Var3;
                    }
                }
                final o93 o93Var8 = o93Var2;
                ra3Var.q();
                final v94 v94VarA5 = y94.a(0, 0, 3, ra3Var);
                final n93 n93Var11 = n93Var4;
                final ij1 ij1Var7 = ij1Var2;
                final z83 z83Var7 = z83Var2;
                b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        u70 u70Var = (u70) obj;
                        ra3 ra3Var2 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        u70Var.getClass();
                        int i112 = 2;
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                        }
                        int i113 = 1;
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean zI = gf5.i(u70Var.d(), u70Var.c());
                            lu4 lu4Var2 = lu4Var;
                            v94 v94Var = v94VarA5;
                            boolean z7 = z6;
                            x83 x83Var5 = x83Var4;
                            z83 z83Var8 = z83Var7;
                            o93 o93Var9 = o93Var8;
                            n93 n93Var12 = n93Var6;
                            n93 n93Var13 = n93Var2;
                            n93 n93Var14 = n93Var11;
                            ij1 ij1Var8 = ij1Var7;
                            if (zI) {
                                ra3Var2.a0(1451256375);
                                gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var12, n93Var13, i113), ra3Var2), i29.c(-1831210722, new j9(n93Var14, ij1Var8), ra3Var2), z83Var8, o93Var9, ra3Var2, 1769472);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(1451754018);
                                gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var12, n93Var14, i112), ra3Var2), i29.c(1227738105, new j9(ij1Var8, n93Var13, 3), ra3Var2), z83Var8, z7, x83Var5, o93Var9, v94Var, ra3Var2, 3456, 0);
                                ra3Var2.p(false);
                            }
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 3078, 6);
                z4 = z6;
                x83Var3 = x83Var4;
                f2 = f4;
                o93Var3 = o93Var8;
                n93Var5 = n93Var6;
            } else {
                ra3Var.U();
                z4 = z2;
                x83Var3 = x83Var2;
                o93Var3 = o93Var2;
                f2 = f;
                n93Var5 = n93Var3;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
            }
        }
        i4 |= 196608;
        z2 = z;
        i5 = i3 & 64;
        if (i5 != 0) {
            if ((1572864 & i) == 0) {
                x83Var2 = x83Var;
                if (ra3Var.h(x83Var2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i3 & 128;
            if (i7 != 0) {
                if ((12582912 & i) == 0) {
                    o93Var2 = o93Var;
                    if (ra3Var.h(o93Var2)) {
                        i8 = 8388608;
                    } else {
                        i8 = 4194304;
                    }
                    i4 |= i8;
                }
                if ((i & 100663296) != 0) {
                    i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
                }
                if ((i & 805306368) == 0) {
                    if (ra3Var.h(n93Var2)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i4 |= i13;
                }
                i9 = i4;
                i10 = i3 & 1024;
                if (i10 != 0) {
                    i11 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (ra3Var.h(n93Var3)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i11 = i2 | i12;
                } else {
                    i11 = i2;
                }
                if ((i9 & 306783379) == 306783378) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (ra3Var.R(i9 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0) {
                        if (i14 == 0) {
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i7 != 0) {
                            o93Var2 = null;
                        }
                        if ((i3 & 256) == 0) {
                            f3 = f;
                        } else if (o93Var2 != null) {
                            int i112 = st6.a;
                            f3 = 98.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        if (i10 != 0) {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = null;
                        } else {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = n93Var3;
                        }
                    } else {
                        if (i14 == 0) {
                        }
                        if (i5 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i7 != 0) {
                            o93Var2 = null;
                        }
                        if ((i3 & 256) == 0) {
                            f3 = f;
                        } else if (o93Var2 != null) {
                            int i113 = st6.a;
                            f3 = 98.0f;
                        } else {
                            f3 = 0.0f;
                        }
                        if (i10 != 0) {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = null;
                        } else {
                            f4 = f3;
                            x83Var4 = x83Var2;
                            z6 = z5;
                            n93Var6 = n93Var3;
                        }
                    }
                    final o93 o93Var9 = o93Var2;
                    ra3Var.q();
                    final v94 v94VarA6 = y94.a(0, 0, 3, ra3Var);
                    final n93 n93Var12 = n93Var4;
                    final ij1 ij1Var8 = ij1Var2;
                    final z83 z83Var8 = z83Var2;
                    b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                        @Override // defpackage.o93
                        public final Object h(Object obj, Object obj2, Object obj3) {
                            u70 u70Var = (u70) obj;
                            ra3 ra3Var2 = (ra3) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            u70Var.getClass();
                            int i114 = 2;
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                            }
                            int i115 = 1;
                            if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean zI = gf5.i(u70Var.d(), u70Var.c());
                                lu4 lu4Var2 = lu4Var;
                                v94 v94Var = v94VarA6;
                                boolean z7 = z6;
                                x83 x83Var5 = x83Var4;
                                z83 z83Var9 = z83Var8;
                                o93 o93Var10 = o93Var9;
                                n93 n93Var13 = n93Var6;
                                n93 n93Var14 = n93Var2;
                                n93 n93Var15 = n93Var12;
                                ij1 ij1Var9 = ij1Var8;
                                if (zI) {
                                    ra3Var2.a0(1451256375);
                                    gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var13, n93Var14, i115), ra3Var2), i29.c(-1831210722, new j9(n93Var15, ij1Var9), ra3Var2), z83Var9, o93Var10, ra3Var2, 1769472);
                                    ra3Var2.p(false);
                                } else {
                                    ra3Var2.a0(1451754018);
                                    gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var13, n93Var15, i114), ra3Var2), i29.c(1227738105, new j9(ij1Var9, n93Var14, 3), ra3Var2), z83Var9, z7, x83Var5, o93Var10, v94Var, ra3Var2, 3456, 0);
                                    ra3Var2.p(false);
                                }
                            } else {
                                ra3Var2.U();
                            }
                            return mm7.a;
                        }
                    }, ra3Var), ra3Var, 3078, 6);
                    z4 = z6;
                    x83Var3 = x83Var4;
                    f2 = f4;
                    o93Var3 = o93Var9;
                    n93Var5 = n93Var6;
                } else {
                    ra3Var.U();
                    z4 = z2;
                    x83Var3 = x83Var2;
                    o93Var3 = o93Var2;
                    f2 = f;
                    n93Var5 = n93Var3;
                }
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
                }
            }
            i4 |= 12582912;
            o93Var2 = o93Var;
            if ((i & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (ra3Var.h(n93Var2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            i9 = i4;
            i10 = i3 & 1024;
            if (i10 != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (ra3Var.h(n93Var3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i9 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i14 == 0) {
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i7 != 0) {
                        o93Var2 = null;
                    }
                    if ((i3 & 256) == 0) {
                        f3 = f;
                    } else if (o93Var2 != null) {
                        int i114 = st6.a;
                        f3 = 98.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i10 != 0) {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = null;
                    } else {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = n93Var3;
                    }
                } else {
                    if (i14 == 0) {
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i7 != 0) {
                        o93Var2 = null;
                    }
                    if ((i3 & 256) == 0) {
                        f3 = f;
                    } else if (o93Var2 != null) {
                        int i115 = st6.a;
                        f3 = 98.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i10 != 0) {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = null;
                    } else {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = n93Var3;
                    }
                }
                final o93 o93Var10 = o93Var2;
                ra3Var.q();
                final v94 v94VarA7 = y94.a(0, 0, 3, ra3Var);
                final n93 n93Var13 = n93Var4;
                final ij1 ij1Var9 = ij1Var2;
                final z83 z83Var9 = z83Var2;
                b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        u70 u70Var = (u70) obj;
                        ra3 ra3Var2 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        u70Var.getClass();
                        int i116 = 2;
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                        }
                        int i117 = 1;
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean zI = gf5.i(u70Var.d(), u70Var.c());
                            lu4 lu4Var2 = lu4Var;
                            v94 v94Var = v94VarA7;
                            boolean z7 = z6;
                            x83 x83Var5 = x83Var4;
                            z83 z83Var10 = z83Var9;
                            o93 o93Var11 = o93Var10;
                            n93 n93Var14 = n93Var6;
                            n93 n93Var15 = n93Var2;
                            n93 n93Var16 = n93Var13;
                            ij1 ij1Var10 = ij1Var9;
                            if (zI) {
                                ra3Var2.a0(1451256375);
                                gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var14, n93Var15, i117), ra3Var2), i29.c(-1831210722, new j9(n93Var16, ij1Var10), ra3Var2), z83Var10, o93Var11, ra3Var2, 1769472);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(1451754018);
                                gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var14, n93Var16, i116), ra3Var2), i29.c(1227738105, new j9(ij1Var10, n93Var15, 3), ra3Var2), z83Var10, z7, x83Var5, o93Var11, v94Var, ra3Var2, 3456, 0);
                                ra3Var2.p(false);
                            }
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 3078, 6);
                z4 = z6;
                x83Var3 = x83Var4;
                f2 = f4;
                o93Var3 = o93Var10;
                n93Var5 = n93Var6;
            } else {
                ra3Var.U();
                z4 = z2;
                x83Var3 = x83Var2;
                o93Var3 = o93Var2;
                f2 = f;
                n93Var5 = n93Var3;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
            }
        }
        i4 |= 1572864;
        x83Var2 = x83Var;
        i7 = i3 & 128;
        if (i7 != 0) {
            if ((12582912 & i) == 0) {
                o93Var2 = o93Var;
                if (ra3Var.h(o93Var2)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((i & 100663296) != 0) {
                i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
            }
            if ((i & 805306368) == 0) {
                if (ra3Var.h(n93Var2)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i4 |= i13;
            }
            i9 = i4;
            i10 = i3 & 1024;
            if (i10 != 0) {
                i11 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (ra3Var.h(n93Var3)) {
                    i12 = 4;
                } else {
                    i12 = 2;
                }
                i11 = i2 | i12;
            } else {
                i11 = i2;
            }
            if ((i9 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (ra3Var.R(i9 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i14 == 0) {
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i7 != 0) {
                        o93Var2 = null;
                    }
                    if ((i3 & 256) == 0) {
                        f3 = f;
                    } else if (o93Var2 != null) {
                        int i116 = st6.a;
                        f3 = 98.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i10 != 0) {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = null;
                    } else {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = n93Var3;
                    }
                } else {
                    if (i14 == 0) {
                    }
                    if (i5 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i7 != 0) {
                        o93Var2 = null;
                    }
                    if ((i3 & 256) == 0) {
                        f3 = f;
                    } else if (o93Var2 != null) {
                        int i117 = st6.a;
                        f3 = 98.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    if (i10 != 0) {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = null;
                    } else {
                        f4 = f3;
                        x83Var4 = x83Var2;
                        z6 = z5;
                        n93Var6 = n93Var3;
                    }
                }
                final o93 o93Var11 = o93Var2;
                ra3Var.q();
                final v94 v94VarA8 = y94.a(0, 0, 3, ra3Var);
                final n93 n93Var14 = n93Var4;
                final ij1 ij1Var10 = ij1Var2;
                final z83 z83Var10 = z83Var2;
                b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                    @Override // defpackage.o93
                    public final Object h(Object obj, Object obj2, Object obj3) {
                        u70 u70Var = (u70) obj;
                        ra3 ra3Var2 = (ra3) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        u70Var.getClass();
                        int i118 = 2;
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                        }
                        int i119 = 1;
                        if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean zI = gf5.i(u70Var.d(), u70Var.c());
                            lu4 lu4Var2 = lu4Var;
                            v94 v94Var = v94VarA8;
                            boolean z7 = z6;
                            x83 x83Var5 = x83Var4;
                            z83 z83Var11 = z83Var10;
                            o93 o93Var12 = o93Var11;
                            n93 n93Var15 = n93Var6;
                            n93 n93Var16 = n93Var2;
                            n93 n93Var17 = n93Var14;
                            ij1 ij1Var11 = ij1Var10;
                            if (zI) {
                                ra3Var2.a0(1451256375);
                                gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var15, n93Var16, i119), ra3Var2), i29.c(-1831210722, new j9(n93Var17, ij1Var11), ra3Var2), z83Var11, o93Var12, ra3Var2, 1769472);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(1451754018);
                                gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var15, n93Var17, i118), ra3Var2), i29.c(1227738105, new j9(ij1Var11, n93Var16, 3), ra3Var2), z83Var11, z7, x83Var5, o93Var12, v94Var, ra3Var2, 3456, 0);
                                ra3Var2.p(false);
                            }
                        } else {
                            ra3Var2.U();
                        }
                        return mm7.a;
                    }
                }, ra3Var), ra3Var, 3078, 6);
                z4 = z6;
                x83Var3 = x83Var4;
                f2 = f4;
                o93Var3 = o93Var11;
                n93Var5 = n93Var6;
            } else {
                ra3Var.U();
                z4 = z2;
                x83Var3 = x83Var2;
                o93Var3 = o93Var2;
                f2 = f;
                n93Var5 = n93Var3;
            }
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
            }
        }
        i4 |= 12582912;
        o93Var2 = o93Var;
        if ((i & 100663296) != 0) {
            i4 |= ((i3 & 256) == 0 || !ra3Var.c(f)) ? 33554432 : 67108864;
        }
        if ((i & 805306368) == 0) {
            if (ra3Var.h(n93Var2)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i4 |= i13;
        }
        i9 = i4;
        i10 = i3 & 1024;
        if (i10 != 0) {
            i11 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (ra3Var.h(n93Var3)) {
                i12 = 4;
            } else {
                i12 = 2;
            }
            i11 = i2 | i12;
        } else {
            i11 = i2;
        }
        if ((i9 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (ra3Var.R(i9 & 1, z3)) {
            ra3Var.W();
            if ((i & 1) != 0) {
                if (i14 == 0) {
                }
                if (i5 != 0) {
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new ba5(6);
                        ra3Var.k0(objO);
                    }
                    x83Var2 = (x83) objO;
                }
                if (i7 != 0) {
                    o93Var2 = null;
                }
                if ((i3 & 256) == 0) {
                    f3 = f;
                } else if (o93Var2 != null) {
                    int i118 = st6.a;
                    f3 = 98.0f;
                } else {
                    f3 = 0.0f;
                }
                if (i10 != 0) {
                    f4 = f3;
                    x83Var4 = x83Var2;
                    z6 = z5;
                    n93Var6 = null;
                } else {
                    f4 = f3;
                    x83Var4 = x83Var2;
                    z6 = z5;
                    n93Var6 = n93Var3;
                }
            } else {
                if (i14 == 0) {
                }
                if (i5 != 0) {
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new ba5(6);
                        ra3Var.k0(objO);
                    }
                    x83Var2 = (x83) objO;
                }
                if (i7 != 0) {
                    o93Var2 = null;
                }
                if ((i3 & 256) == 0) {
                    f3 = f;
                } else if (o93Var2 != null) {
                    int i119 = st6.a;
                    f3 = 98.0f;
                } else {
                    f3 = 0.0f;
                }
                if (i10 != 0) {
                    f4 = f3;
                    x83Var4 = x83Var2;
                    z6 = z5;
                    n93Var6 = null;
                } else {
                    f4 = f3;
                    x83Var4 = x83Var2;
                    z6 = z5;
                    n93Var6 = n93Var3;
                }
            }
            final o93 o93Var12 = o93Var2;
            ra3Var.q();
            final v94 v94VarA9 = y94.a(0, 0, 3, ra3Var);
            final n93 n93Var15 = n93Var4;
            final ij1 ij1Var11 = ij1Var2;
            final z83 z83Var11 = z83Var2;
            b7a.a(nt6.c, null, i29.c(707634879, new o93() { // from class: bf5
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    u70 u70Var = (u70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    int i1110 = 2;
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                    }
                    int i1111 = 1;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean zI = gf5.i(u70Var.d(), u70Var.c());
                        lu4 lu4Var2 = lu4Var;
                        v94 v94Var = v94VarA9;
                        boolean z7 = z6;
                        x83 x83Var5 = x83Var4;
                        z83 z83Var12 = z83Var11;
                        o93 o93Var13 = o93Var12;
                        n93 n93Var16 = n93Var6;
                        n93 n93Var17 = n93Var2;
                        n93 n93Var18 = n93Var15;
                        ij1 ij1Var12 = ij1Var11;
                        if (zI) {
                            ra3Var2.a0(1451256375);
                            gf5.f(lu4Var2, v94Var, z7, x83Var5, f4, i29.c(663962397, new e9(n93Var16, n93Var17, i1111), ra3Var2), i29.c(-1831210722, new j9(n93Var18, ij1Var12), ra3Var2), z83Var12, o93Var13, ra3Var2, 1769472);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(1451754018);
                            gf5.d(lu4Var2, i29.c(-1224479944, new e9(n93Var16, n93Var18, i1110), ra3Var2), i29.c(1227738105, new j9(ij1Var12, n93Var17, 3), ra3Var2), z83Var12, z7, x83Var5, o93Var13, v94Var, ra3Var2, 3456, 0);
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 3078, 6);
            z4 = z6;
            x83Var3 = x83Var4;
            f2 = f4;
            o93Var3 = o93Var12;
            n93Var5 = n93Var6;
        } else {
            ra3Var.U();
            z4 = z2;
            x83Var3 = x83Var2;
            o93Var3 = o93Var2;
            f2 = f;
            n93Var5 = n93Var3;
        }
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cf5(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, o93Var3, f2, n93Var2, n93Var5, i, i2, i3);
        }
    }

    public static final void b(ij1 ij1Var, lu4 lu4Var, wf5 wf5Var, z83 z83Var, ra3 ra3Var, int i) {
        lu4Var.getClass();
        z83Var.getClass();
        ra3Var.c0(425916270);
        int i2 = i | (ra3Var.f(lu4Var) ? 32 : 16) | (ra3Var.f(wf5Var) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        if (ra3Var.R(i2 & 1, (i2 & 1171) != 1170)) {
            b7a.a(nt6.c, null, i29.c(269246040, new z65(y94.a(0, 0, 3, ra3Var), ij1Var, z83Var, lu4Var, wf5Var, 6), ra3Var), ra3Var, 3078, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vq3(ij1Var, lu4Var, wf5Var, z83Var, i, 18);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0097  */
    /* JADX WARN: Code duplicated, block: B:51:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x010f  */
    /* JADX WARN: Code duplicated, block: B:84:0x011b  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    public static final void c(lu4 lu4Var, n93 n93Var, ij1 ij1Var, z83 z83Var, boolean z, x83 x83Var, n93 n93Var2, n93 n93Var3, ra3 ra3Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        x83 x83Var2;
        int i5;
        n93 n93Var4;
        int i6;
        n93 n93Var5;
        int i7;
        boolean z3;
        x83 x83Var3;
        boolean z4;
        n93 n93Var6;
        m16 m16VarT;
        n93 n93Var7;
        boolean z5;
        Object objO;
        n93Var.getClass();
        z83Var.getClass();
        ra3Var.c0(-950633541);
        if ((i & 48) == 0) {
            i3 = i | (ra3Var.c(32.0f) ? 32 : 16);
        } else {
            i3 = i;
        }
        int i8 = i3 | (ra3Var.h(z83Var) ? 16384 : 8192);
        int i9 = i2 & 32;
        if (i9 != 0) {
            i4 = i8 | 196608;
            z2 = z;
        } else {
            z2 = z;
            i4 = i8 | (ra3Var.g(z2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        }
        int i10 = i2 & 64;
        if (i10 != 0) {
            i5 = i4 | 1572864;
            x83Var2 = x83Var;
        } else {
            x83Var2 = x83Var;
            i5 = i4 | (ra3Var.h(x83Var2) ? 1048576 : 524288);
        }
        int i11 = i2 & 128;
        if (i11 == 0) {
            if ((i & 12582912) == 0) {
                n93Var4 = n93Var2;
                i5 |= ra3Var.h(n93Var4) ? 8388608 : 4194304;
            }
            i6 = i2 & 256;
            if (i6 != 0) {
                if ((i & 100663296) == 0) {
                    n93Var5 = n93Var3;
                    if (ra3Var.h(n93Var5)) {
                        i7 = 67108864;
                    } else {
                        i7 = 33554432;
                    }
                    i5 |= i7;
                }
                if ((38347923 & i5) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (ra3Var.R(i5 & 1, z3)) {
                    ra3Var.W();
                    if ((i & 1) != 0 || ra3Var.A()) {
                        boolean z6 = i9 == 0 ? z2 : true;
                        if (i10 != 0) {
                            objO = ra3Var.O();
                            if (objO == wk1.a) {
                                objO = new ba5(6);
                                ra3Var.k0(objO);
                            }
                            x83Var2 = (x83) objO;
                        }
                        if (i11 != 0) {
                            n93Var4 = null;
                        }
                        if (i6 != 0) {
                            n93Var5 = null;
                        }
                        n93Var7 = n93Var4;
                        z5 = z6;
                    } else {
                        ra3Var.U();
                        z5 = z2;
                        n93Var7 = n93Var4;
                    }
                    ra3Var.q();
                    int i12 = st6.a;
                    a(lu4Var, n93Var, ij1Var, z83Var, z5, x83Var2, null, 106.0f, n93Var7, n93Var5, ra3Var, (4194302 & i5) | ((i5 << 6) & 1879048192), (i5 >> 24) & 14, 128);
                    x83Var3 = x83Var2;
                    n93Var4 = n93Var7;
                    z4 = z5;
                } else {
                    ra3Var.U();
                    x83Var3 = x83Var2;
                    z4 = z2;
                }
                n93Var6 = n93Var5;
                m16VarT = ra3Var.t();
                if (m16VarT != null) {
                    m16VarT.d = new ka0(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, n93Var4, n93Var6, i, i2);
                }
            }
            i5 |= 100663296;
            n93Var5 = n93Var3;
            if ((38347923 & i5) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i5 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i11 != 0) {
                        n93Var4 = null;
                    }
                    if (i6 != 0) {
                        n93Var5 = null;
                    }
                    n93Var7 = n93Var4;
                    z5 = z6;
                } else {
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i11 != 0) {
                        n93Var4 = null;
                    }
                    if (i6 != 0) {
                        n93Var5 = null;
                    }
                    n93Var7 = n93Var4;
                    z5 = z6;
                }
                ra3Var.q();
                int i13 = st6.a;
                a(lu4Var, n93Var, ij1Var, z83Var, z5, x83Var2, null, 106.0f, n93Var7, n93Var5, ra3Var, (4194302 & i5) | ((i5 << 6) & 1879048192), (i5 >> 24) & 14, 128);
                x83Var3 = x83Var2;
                n93Var4 = n93Var7;
                z4 = z5;
            } else {
                ra3Var.U();
                x83Var3 = x83Var2;
                z4 = z2;
            }
            n93Var6 = n93Var5;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new ka0(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, n93Var4, n93Var6, i, i2);
            }
        }
        i5 |= 12582912;
        n93Var4 = n93Var2;
        i6 = i2 & 256;
        if (i6 != 0) {
            if ((i & 100663296) == 0) {
                n93Var5 = n93Var3;
                if (ra3Var.h(n93Var5)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i5 |= i7;
            }
            if ((38347923 & i5) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var.R(i5 & 1, z3)) {
                ra3Var.W();
                if ((i & 1) != 0) {
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i11 != 0) {
                        n93Var4 = null;
                    }
                    if (i6 != 0) {
                        n93Var5 = null;
                    }
                    n93Var7 = n93Var4;
                    z5 = z6;
                } else {
                    if (i9 == 0) {
                    }
                    if (i10 != 0) {
                        objO = ra3Var.O();
                        if (objO == wk1.a) {
                            objO = new ba5(6);
                            ra3Var.k0(objO);
                        }
                        x83Var2 = (x83) objO;
                    }
                    if (i11 != 0) {
                        n93Var4 = null;
                    }
                    if (i6 != 0) {
                        n93Var5 = null;
                    }
                    n93Var7 = n93Var4;
                    z5 = z6;
                }
                ra3Var.q();
                int i14 = st6.a;
                a(lu4Var, n93Var, ij1Var, z83Var, z5, x83Var2, null, 106.0f, n93Var7, n93Var5, ra3Var, (4194302 & i5) | ((i5 << 6) & 1879048192), (i5 >> 24) & 14, 128);
                x83Var3 = x83Var2;
                n93Var4 = n93Var7;
                z4 = z5;
            } else {
                ra3Var.U();
                x83Var3 = x83Var2;
                z4 = z2;
            }
            n93Var6 = n93Var5;
            m16VarT = ra3Var.t();
            if (m16VarT != null) {
                m16VarT.d = new ka0(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, n93Var4, n93Var6, i, i2);
            }
        }
        i5 |= 100663296;
        n93Var5 = n93Var3;
        if ((38347923 & i5) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var.R(i5 & 1, z3)) {
            ra3Var.W();
            if ((i & 1) != 0) {
                if (i9 == 0) {
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new ba5(6);
                        ra3Var.k0(objO);
                    }
                    x83Var2 = (x83) objO;
                }
                if (i11 != 0) {
                    n93Var4 = null;
                }
                if (i6 != 0) {
                    n93Var5 = null;
                }
                n93Var7 = n93Var4;
                z5 = z6;
            } else {
                if (i9 == 0) {
                }
                if (i10 != 0) {
                    objO = ra3Var.O();
                    if (objO == wk1.a) {
                        objO = new ba5(6);
                        ra3Var.k0(objO);
                    }
                    x83Var2 = (x83) objO;
                }
                if (i11 != 0) {
                    n93Var4 = null;
                }
                if (i6 != 0) {
                    n93Var5 = null;
                }
                n93Var7 = n93Var4;
                z5 = z6;
            }
            ra3Var.q();
            int i15 = st6.a;
            a(lu4Var, n93Var, ij1Var, z83Var, z5, x83Var2, null, 106.0f, n93Var7, n93Var5, ra3Var, (4194302 & i5) | ((i5 << 6) & 1879048192), (i5 >> 24) & 14, 128);
            x83Var3 = x83Var2;
            n93Var4 = n93Var7;
            z4 = z5;
        } else {
            ra3Var.U();
            x83Var3 = x83Var2;
            z4 = z2;
        }
        n93Var6 = n93Var5;
        m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ka0(lu4Var, n93Var, ij1Var, z83Var, z4, x83Var3, n93Var4, n93Var6, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:102:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:105:0x02df  */
    /* JADX WARN: Code duplicated, block: B:108:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:109:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:113:0x0321  */
    /* JADX WARN: Code duplicated, block: B:116:0x034f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0353  */
    /* JADX WARN: Code duplicated, block: B:120:0x0378  */
    /* JADX WARN: Code duplicated, block: B:122:0x0386  */
    /* JADX WARN: Code duplicated, block: B:124:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:127:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    /* JADX WARN: Code duplicated, block: B:82:0x013b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0171  */
    /* JADX WARN: Code duplicated, block: B:86:0x0173  */
    /* JADX WARN: Code duplicated, block: B:89:0x019f  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:97:0x027b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0281  */
    public static final void d(lu4 lu4Var, ij1 ij1Var, ij1 ij1Var2, z83 z83Var, boolean z, x83 x83Var, o93 o93Var, v94 v94Var, ra3 ra3Var, int i, int i2) {
        int i3;
        v94 v94VarA;
        int i4;
        boolean z2;
        ij1 ij1Var3;
        ra3 ra3Var2;
        o93 o93Var2;
        m16 m16VarT;
        Object objO;
        lo8 lo8Var;
        gi5 gi5Var;
        float fC;
        Object objO2;
        oy4 oy4Var;
        Object objO3;
        fi5 fi5Var;
        Object objO4;
        boolean zC;
        Object objO5;
        rp1 rp1Var;
        oy4 oy4Var2;
        v94 v94Var2;
        ch2 ch2Var;
        ch2 ch2Var2;
        ch2 ch2Var3;
        int i5;
        boolean z3;
        e04 e04Var;
        e04 e04Var2;
        boolean z4;
        Object objO6;
        lo8 lo8Var2;
        lo8 lo8Var3;
        e04 e04Var3;
        ra3 ra3Var3;
        Object objO7;
        o93 o93Var3;
        o93 o93Var4 = o93Var;
        ra3 ra3Var4 = ra3Var;
        z83Var.getClass();
        ra3Var4.c0(1282859960);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var4.f(lu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i6 = i3 | (ra3Var4.c(32.0f) ? 32 : 16) | (ra3Var4.h(z83Var) ? 16384 : 8192) | (ra3Var4.g(z) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var4.h(x83Var) ? 1048576 : 524288);
        if ((i & 12582912) == 0) {
            i6 |= ra3Var4.h(o93Var4) ? 8388608 : 4194304;
        }
        if ((i2 & 256) == 0) {
            v94VarA = v94Var;
            int i7 = ra3Var4.f(v94VarA) ? 67108864 : 33554432;
            i4 = i6 | i7;
            if ((38347923 & i4) != 38347922) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ra3Var4.R(i4 & 1, z2)) {
                ra3Var4.W();
                if ((i & 1) == 0 && !ra3Var4.A()) {
                    ra3Var4.U();
                    if ((i2 & 256) != 0) {
                        i4 &= -234881025;
                    }
                } else if ((i2 & 256) != 0) {
                    v94VarA = y94.a(0, 0, 3, ra3Var4);
                    i4 &= -234881025;
                }
                ra3Var4.q();
                objO = ra3Var4.O();
                lo8Var = wk1.a;
                if (objO == lo8Var) {
                    objO = j33.h(0, ra3Var4);
                }
                gi5Var = (gi5) objO;
                dc2 dc2Var = (dc2) ra3Var4.j(ol1.h);
                fC = dc2Var.C(28.0f);
                objO2 = ra3Var4.O();
                if (objO2 == lo8Var) {
                    objO2 = a5a.k(Boolean.FALSE);
                    ra3Var4.k0(objO2);
                }
                oy4Var = (oy4) objO2;
                objO3 = ra3Var4.O();
                if (objO3 == lo8Var) {
                    objO3 = j33.g(0.0f, ra3Var4);
                }
                fi5Var = (fi5) objO3;
                objO4 = ra3Var4.O();
                if (objO4 == lo8Var) {
                    objO4 = new ef5(fC, v94VarA, fi5Var, oy4Var);
                    ra3Var4.k0(objO4);
                }
                ef5 ef5Var = (ef5) objO4;
                zC = ((((234881024 & i4) ^ 100663296) <= 67108864 && ra3Var4.f(v94VarA)) || (i4 & 100663296) == 67108864) | ra3Var4.c(fC);
                objO5 = ra3Var4.O();
                rp1Var = null;
                if (!zC || objO5 == lo8Var) {
                    oy4Var2 = oy4Var;
                    v94 v94Var3 = v94VarA;
                    objO5 = new fy0(v94Var3, fC, oy4Var2, rp1Var, 3);
                    v94Var2 = v94Var3;
                    ra3Var4.k0(objO5);
                } else {
                    oy4Var2 = oy4Var;
                    v94Var2 = v94VarA;
                }
                f79.c((n93) objO5, ra3Var4, v94Var2);
                ch2Var = new ch2(dc2Var.A0(gi5Var.a()) - 32.0f);
                ch2Var2 = new ch2(0.0f);
                if (ch2Var.compareTo(ch2Var2) < 0) {
                    ch2Var3 = ch2Var2;
                } else {
                    ch2Var3 = ch2Var;
                }
                xz2 xz2Var = nt6.c;
                b30 b30Var = ro3.V;
                sn4 sn4VarD = o70.d(b30Var, false);
                ch2 ch2Var4 = ch2Var3;
                int iHashCode = Long.hashCode(ra3Var4.T);
                qk5 qk5VarL = ra3Var4.l();
                lu4 lu4VarD = x29.d(ra3Var4, xz2Var);
                qk1.h.getClass();
                ra3Var4.e0();
                i5 = i4;
                z3 = ra3Var4.S;
                e04Var = u64.M0;
                if (z3) {
                    ra3Var4.k(e04Var);
                } else {
                    ra3Var4.n0();
                }
                xj1 xj1Var = m7a.a0;
                t58.e(xj1Var, ra3Var4, sn4VarD);
                xj1 xj1Var2 = m7a.Z;
                t58.e(xj1Var2, ra3Var4, qk5VarL);
                Integer numValueOf = Integer.valueOf(iHashCode);
                xj1 xj1Var3 = m7a.b0;
                t58.e(xj1Var3, ra3Var4, numValueOf);
                t58.d(ra3Var4);
                xj1 xj1Var4 = m7a.Y;
                t58.e(xj1Var4, ra3Var4, lu4VarD);
                lu4 lu4VarG = kc9.g(lu4Var.c(xz2Var), ef5Var, null);
                v94 v94Var4 = v94Var2;
                hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var4, 48);
                int iHashCode2 = Long.hashCode(ra3Var4.T);
                qk5 qk5VarL2 = ra3Var4.l();
                lu4 lu4VarD2 = x29.d(ra3Var4, lu4VarG);
                ra3Var4.e0();
                if (ra3Var4.S) {
                    ra3Var4.k(e04Var);
                } else {
                    ra3Var4.n0();
                }
                t58.e(xj1Var, ra3Var4, hh1VarA);
                t58.e(xj1Var2, ra3Var4, qk5VarL2);
                hi0.r(iHashCode2, ra3Var4, xj1Var3, ra3Var4);
                t58.e(xj1Var4, ra3Var4, lu4VarD2);
                boolean z5 = !((Boolean) oy4Var2.getValue()).booleanValue();
                iu4 iu4Var = iu4.b;
                do4.b(ih1.a, z5, x79.e(iu4Var, 22.0f, 0.0f, 0.0f, ra3Var4, 14), null, null, null, i29.c(2074522508, new kn6(ij1Var, 4), ra3Var4), ra3Var, 1572870, 28);
                sn4 sn4VarD2 = o70.d(b30Var, false);
                int iHashCode3 = Long.hashCode(ra3Var.T);
                qk5 qk5VarL3 = ra3Var.l();
                lu4 lu4VarD3 = x29.d(ra3Var, xz2Var);
                ra3Var.e0();
                if (ra3Var.S) {
                    e04Var2 = e04Var;
                    ra3Var.k(e04Var2);
                } else {
                    e04Var2 = e04Var;
                    ra3Var.n0();
                }
                t58.e(xj1Var, ra3Var, sn4VarD2);
                t58.e(xj1Var2, ra3Var, qk5VarL3);
                hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
                t58.e(xj1Var4, ra3Var, lu4VarD3);
                int i8 = i5 >> 12;
                lu4 lu4VarF = x79.f(ze9.m(h((i8 & 896) | (i8 & 112) | 6, x83Var, ra3Var, xz2Var, z), 0.0f, ch2Var4.U, 0.0f, 0.0f, 13), 32.0f, 0.0f, 0.0f, 14);
                int i9 = st6.a;
                wf5 wf5VarD = ze9.d(0.0f, 32.0f, 0.0f, x79.h(ra3Var) + 98.0f, 5);
                z20 z20Var = ro3.i0;
                if ((i5 & 57344) == 16384) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO6 = ra3Var.O();
                if (z4) {
                    lo8Var2 = lo8Var;
                } else {
                    lo8Var2 = lo8Var;
                    if (objO6 == lo8Var2) {
                    }
                    lo8Var3 = lo8Var2;
                    e04Var3 = e04Var2;
                    s8a.a(lu4VarF, v94Var4, wf5VarD, null, z20Var, null, false, null, (z83) objO6, ra3Var, ((i5 >> 21) & 112) | 196608, 472);
                    ra3Var3 = ra3Var;
                    objO7 = ra3Var3.O();
                    if (objO7 == lo8Var3) {
                        objO7 = new h84(17, gi5Var);
                        ra3Var3.k0(objO7);
                    }
                    lu4 lu4VarC = ld9.c(iu4Var, (z83) objO7);
                    sn4 sn4VarD3 = o70.d(b30Var, false);
                    int iHashCode4 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL4 = ra3Var3.l();
                    lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarC);
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var3);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var, ra3Var3, sn4VarD3);
                    t58.e(xj1Var2, ra3Var3, qk5VarL4);
                    hi0.r(iHashCode4, ra3Var3, xj1Var3, ra3Var3);
                    t58.e(xj1Var4, ra3Var3, lu4VarD4);
                    ij1 ij1Var4 = ij1Var2;
                    ij1Var4.k(ra3Var3, 6);
                    ra3Var3.p(true);
                    ra3Var3.p(true);
                    ra3Var3.p(true);
                    if (o93Var == null) {
                        ra3Var3.a0(-2017658665);
                        ra3Var3.p(false);
                        o93Var3 = o93Var;
                    } else {
                        ra3Var3.a0(1458934890);
                        o93 o93Var5 = o93Var;
                        o93Var5.h(t70.a, ra3Var3, Integer.valueOf(6 | ((i5 >> 18) & 112)));
                        ra3Var3.p(false);
                        o93Var3 = o93Var5;
                    }
                    ra3Var3.p(true);
                    v94VarA = v94Var4;
                    ij1Var3 = ij1Var4;
                    o93Var2 = o93Var3;
                    ra3Var2 = ra3Var3;
                }
                objO6 = new xd4(7, z83Var);
                ra3Var.k0(objO6);
                lo8Var3 = lo8Var2;
                e04Var3 = e04Var2;
                s8a.a(lu4VarF, v94Var4, wf5VarD, null, z20Var, null, false, null, (z83) objO6, ra3Var, ((i5 >> 21) & 112) | 196608, 472);
                ra3Var3 = ra3Var;
                objO7 = ra3Var3.O();
                if (objO7 == lo8Var3) {
                    objO7 = new h84(17, gi5Var);
                    ra3Var3.k0(objO7);
                }
                lu4 lu4VarC2 = ld9.c(iu4Var, (z83) objO7);
                sn4 sn4VarD4 = o70.d(b30Var, false);
                int iHashCode5 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL5 = ra3Var3.l();
                lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarC2);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var3);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var, ra3Var3, sn4VarD4);
                t58.e(xj1Var2, ra3Var3, qk5VarL5);
                hi0.r(iHashCode5, ra3Var3, xj1Var3, ra3Var3);
                t58.e(xj1Var4, ra3Var3, lu4VarD5);
                ij1 ij1Var5 = ij1Var2;
                ij1Var5.k(ra3Var3, 6);
                ra3Var3.p(true);
                ra3Var3.p(true);
                ra3Var3.p(true);
                if (o93Var == null) {
                    ra3Var3.a0(-2017658665);
                    ra3Var3.p(false);
                    o93Var3 = o93Var;
                } else {
                    ra3Var3.a0(1458934890);
                    o93 o93Var6 = o93Var;
                    o93Var6.h(t70.a, ra3Var3, Integer.valueOf(6 | ((i5 >> 18) & 112)));
                    ra3Var3.p(false);
                    o93Var3 = o93Var6;
                }
                ra3Var3.p(true);
                v94VarA = v94Var4;
                ij1Var3 = ij1Var5;
                o93Var2 = o93Var3;
                ra3Var2 = ra3Var3;
            } else {
                ij1Var3 = ij1Var2;
                ra3Var4.U();
                o93Var2 = o93Var4;
                ra3Var2 = ra3Var4;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new ka0(lu4Var, ij1Var, ij1Var3, z83Var, z, x83Var, o93Var2, v94VarA, i, i2);
            }
        }
        v94VarA = v94Var;
        i4 = i6 | i7;
        if ((38347923 & i4) != 38347922) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (ra3Var4.R(i4 & 1, z2)) {
            ra3Var4.W();
            if ((i & 1) == 0) {
                if ((i2 & 256) != 0) {
                    v94VarA = y94.a(0, 0, 3, ra3Var4);
                    i4 &= -234881025;
                }
            } else if ((i2 & 256) != 0) {
                v94VarA = y94.a(0, 0, 3, ra3Var4);
                i4 &= -234881025;
            }
            ra3Var4.q();
            objO = ra3Var4.O();
            lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = j33.h(0, ra3Var4);
            }
            gi5Var = (gi5) objO;
            dc2 dc2Var2 = (dc2) ra3Var4.j(ol1.h);
            fC = dc2Var2.C(28.0f);
            objO2 = ra3Var4.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var4.k0(objO2);
            }
            oy4Var = (oy4) objO2;
            objO3 = ra3Var4.O();
            if (objO3 == lo8Var) {
                objO3 = j33.g(0.0f, ra3Var4);
            }
            fi5Var = (fi5) objO3;
            objO4 = ra3Var4.O();
            if (objO4 == lo8Var) {
                objO4 = new ef5(fC, v94VarA, fi5Var, oy4Var);
                ra3Var4.k0(objO4);
            }
            ef5 ef5Var2 = (ef5) objO4;
            zC = ((((234881024 & i4) ^ 100663296) <= 67108864 && ra3Var4.f(v94VarA)) || (i4 & 100663296) == 67108864) | ra3Var4.c(fC);
            objO5 = ra3Var4.O();
            rp1Var = null;
            if (zC) {
                oy4Var2 = oy4Var;
                v94 v94Var5 = v94VarA;
                objO5 = new fy0(v94Var5, fC, oy4Var2, rp1Var, 3);
                v94Var2 = v94Var5;
                ra3Var4.k0(objO5);
            } else {
                oy4Var2 = oy4Var;
                v94 v94Var6 = v94VarA;
                objO5 = new fy0(v94Var6, fC, oy4Var2, rp1Var, 3);
                v94Var2 = v94Var6;
                ra3Var4.k0(objO5);
            }
            f79.c((n93) objO5, ra3Var4, v94Var2);
            ch2Var = new ch2(dc2Var2.A0(gi5Var.a()) - 32.0f);
            ch2Var2 = new ch2(0.0f);
            if (ch2Var.compareTo(ch2Var2) < 0) {
                ch2Var3 = ch2Var2;
            } else {
                ch2Var3 = ch2Var;
            }
            xz2 xz2Var2 = nt6.c;
            b30 b30Var2 = ro3.V;
            sn4 sn4VarD5 = o70.d(b30Var2, false);
            ch2 ch2Var5 = ch2Var3;
            int iHashCode6 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL6 = ra3Var4.l();
            lu4 lu4VarD6 = x29.d(ra3Var4, xz2Var2);
            qk1.h.getClass();
            ra3Var4.e0();
            i5 = i4;
            z3 = ra3Var4.S;
            e04Var = u64.M0;
            if (z3) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            xj1 xj1Var5 = m7a.a0;
            t58.e(xj1Var5, ra3Var4, sn4VarD5);
            xj1 xj1Var6 = m7a.Z;
            t58.e(xj1Var6, ra3Var4, qk5VarL6);
            Integer numValueOf2 = Integer.valueOf(iHashCode6);
            xj1 xj1Var7 = m7a.b0;
            t58.e(xj1Var7, ra3Var4, numValueOf2);
            t58.d(ra3Var4);
            xj1 xj1Var8 = m7a.Y;
            t58.e(xj1Var8, ra3Var4, lu4VarD6);
            lu4 lu4VarG2 = kc9.g(lu4Var.c(xz2Var2), ef5Var2, null);
            v94 v94Var7 = v94Var2;
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var4, 48);
            int iHashCode7 = Long.hashCode(ra3Var4.T);
            qk5 qk5VarL7 = ra3Var4.l();
            lu4 lu4VarD7 = x29.d(ra3Var4, lu4VarG2);
            ra3Var4.e0();
            if (ra3Var4.S) {
                ra3Var4.k(e04Var);
            } else {
                ra3Var4.n0();
            }
            t58.e(xj1Var5, ra3Var4, hh1VarA2);
            t58.e(xj1Var6, ra3Var4, qk5VarL7);
            hi0.r(iHashCode7, ra3Var4, xj1Var7, ra3Var4);
            t58.e(xj1Var8, ra3Var4, lu4VarD7);
            boolean z6 = !((Boolean) oy4Var2.getValue()).booleanValue();
            iu4 iu4Var2 = iu4.b;
            do4.b(ih1.a, z6, x79.e(iu4Var2, 22.0f, 0.0f, 0.0f, ra3Var4, 14), null, null, null, i29.c(2074522508, new kn6(ij1Var, 4), ra3Var4), ra3Var, 1572870, 28);
            sn4 sn4VarD6 = o70.d(b30Var2, false);
            int iHashCode8 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL8 = ra3Var.l();
            lu4 lu4VarD8 = x29.d(ra3Var, xz2Var2);
            ra3Var.e0();
            if (ra3Var.S) {
                e04Var2 = e04Var;
                ra3Var.k(e04Var2);
            } else {
                e04Var2 = e04Var;
                ra3Var.n0();
            }
            t58.e(xj1Var5, ra3Var, sn4VarD6);
            t58.e(xj1Var6, ra3Var, qk5VarL8);
            hi0.r(iHashCode8, ra3Var, xj1Var7, ra3Var);
            t58.e(xj1Var8, ra3Var, lu4VarD8);
            int i10 = i5 >> 12;
            lu4 lu4VarF2 = x79.f(ze9.m(h((i10 & 896) | (i10 & 112) | 6, x83Var, ra3Var, xz2Var2, z), 0.0f, ch2Var5.U, 0.0f, 0.0f, 13), 32.0f, 0.0f, 0.0f, 14);
            int i11 = st6.a;
            wf5 wf5VarD2 = ze9.d(0.0f, 32.0f, 0.0f, x79.h(ra3Var) + 98.0f, 5);
            z20 z20Var2 = ro3.i0;
            if ((i5 & 57344) == 16384) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO6 = ra3Var.O();
            if (z4) {
                lo8Var2 = lo8Var;
                if (objO6 == lo8Var2) {
                }
                lo8Var3 = lo8Var2;
                e04Var3 = e04Var2;
                s8a.a(lu4VarF2, v94Var7, wf5VarD2, null, z20Var2, null, false, null, (z83) objO6, ra3Var, ((i5 >> 21) & 112) | 196608, 472);
                ra3Var3 = ra3Var;
                objO7 = ra3Var3.O();
                if (objO7 == lo8Var3) {
                    objO7 = new h84(17, gi5Var);
                    ra3Var3.k0(objO7);
                }
                lu4 lu4VarC3 = ld9.c(iu4Var2, (z83) objO7);
                sn4 sn4VarD7 = o70.d(b30Var2, false);
                int iHashCode9 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL9 = ra3Var3.l();
                lu4 lu4VarD9 = x29.d(ra3Var3, lu4VarC3);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    ra3Var3.k(e04Var3);
                } else {
                    ra3Var3.n0();
                }
                t58.e(xj1Var5, ra3Var3, sn4VarD7);
                t58.e(xj1Var6, ra3Var3, qk5VarL9);
                hi0.r(iHashCode9, ra3Var3, xj1Var7, ra3Var3);
                t58.e(xj1Var8, ra3Var3, lu4VarD9);
                ij1 ij1Var6 = ij1Var2;
                ij1Var6.k(ra3Var3, 6);
                ra3Var3.p(true);
                ra3Var3.p(true);
                ra3Var3.p(true);
                if (o93Var == null) {
                    ra3Var3.a0(-2017658665);
                    ra3Var3.p(false);
                    o93Var3 = o93Var;
                } else {
                    ra3Var3.a0(1458934890);
                    o93 o93Var7 = o93Var;
                    o93Var7.h(t70.a, ra3Var3, Integer.valueOf(6 | ((i5 >> 18) & 112)));
                    ra3Var3.p(false);
                    o93Var3 = o93Var7;
                }
                ra3Var3.p(true);
                v94VarA = v94Var7;
                ij1Var3 = ij1Var6;
                o93Var2 = o93Var3;
                ra3Var2 = ra3Var3;
            } else {
                lo8Var2 = lo8Var;
            }
            objO6 = new xd4(7, z83Var);
            ra3Var.k0(objO6);
            lo8Var3 = lo8Var2;
            e04Var3 = e04Var2;
            s8a.a(lu4VarF2, v94Var7, wf5VarD2, null, z20Var2, null, false, null, (z83) objO6, ra3Var, ((i5 >> 21) & 112) | 196608, 472);
            ra3Var3 = ra3Var;
            objO7 = ra3Var3.O();
            if (objO7 == lo8Var3) {
                objO7 = new h84(17, gi5Var);
                ra3Var3.k0(objO7);
            }
            lu4 lu4VarC4 = ld9.c(iu4Var2, (z83) objO7);
            sn4 sn4VarD8 = o70.d(b30Var2, false);
            int iHashCode10 = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL10 = ra3Var3.l();
            lu4 lu4VarD10 = x29.d(ra3Var3, lu4VarC4);
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(e04Var3);
            } else {
                ra3Var3.n0();
            }
            t58.e(xj1Var5, ra3Var3, sn4VarD8);
            t58.e(xj1Var6, ra3Var3, qk5VarL10);
            hi0.r(iHashCode10, ra3Var3, xj1Var7, ra3Var3);
            t58.e(xj1Var8, ra3Var3, lu4VarD10);
            ij1 ij1Var7 = ij1Var2;
            ij1Var7.k(ra3Var3, 6);
            ra3Var3.p(true);
            ra3Var3.p(true);
            ra3Var3.p(true);
            if (o93Var == null) {
                ra3Var3.a0(-2017658665);
                ra3Var3.p(false);
                o93Var3 = o93Var;
            } else {
                ra3Var3.a0(1458934890);
                o93 o93Var8 = o93Var;
                o93Var8.h(t70.a, ra3Var3, Integer.valueOf(6 | ((i5 >> 18) & 112)));
                ra3Var3.p(false);
                o93Var3 = o93Var8;
            }
            ra3Var3.p(true);
            v94VarA = v94Var7;
            ij1Var3 = ij1Var7;
            o93Var2 = o93Var3;
            ra3Var2 = ra3Var3;
        } else {
            ij1Var3 = ij1Var2;
            ra3Var4.U();
            o93Var2 = o93Var4;
            ra3Var2 = ra3Var4;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new ka0(lu4Var, ij1Var, ij1Var3, z83Var, z, x83Var, o93Var2, v94VarA, i, i2);
        }
    }

    public static final void e(lu4 lu4Var, boolean z, lu4 lu4Var2, ij1 ij1Var, ij1 ij1Var2, ra3 ra3Var, int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z2;
        lu4 lu4Var3;
        ra3Var.c0(1853649277);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i4 = i3 | 48;
        } else {
            i4 = i3 | (ra3Var.g(z) ? 32 : 16);
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i5 = i4 | 384;
        } else {
            i5 = i4 | (ra3Var.f(lu4Var2) ? 256 : 128);
        }
        if (ra3Var.R(i5 & 1, (i5 & 9363) != 9362)) {
            boolean z3 = i6 == 0 ? z : true;
            lu4 lu4Var4 = i7 != 0 ? iu4.b : lu4Var2;
            b7a.a(lu4Var, null, i29.c(1291839443, new ze5(z3, ij1Var, lu4Var4, ij1Var2), ra3Var), ra3Var, (i5 & 14) | 3072, 6);
            lu4Var3 = lu4Var4;
            z2 = z3;
        } else {
            ra3Var.U();
            z2 = z;
            lu4Var3 = lu4Var2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ur1(lu4Var, z2, lu4Var3, ij1Var, ij1Var2, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [ra3] */
    /* JADX WARN: Type inference failed for: r10v1, types: [ra3] */
    /* JADX WARN: Type inference failed for: r10v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Object, ra3] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r38v0, types: [java.lang.Object, ra3] */
    /* JADX WARN: Type inference failed for: r9v1, types: [o93] */
    /* JADX WARN: Type inference failed for: r9v13, types: [o93] */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    public static final void f(final lu4 lu4Var, final v94 v94Var, final boolean z, final x83 x83Var, final float f, final ij1 ij1Var, ij1 ij1Var2, final z83 z83Var, o93 o93Var, ra3 ra3Var, final int i) {
        int i2;
        ?? r10;
        final ?? r9;
        ?? r11;
        boolean z2;
        long j;
        ?? r12;
        final ij1 ij1Var3 = ij1Var2;
        o93 o93Var2 = o93Var;
        ra3Var.c0(838576265);
        if ((i & 6) == 0) {
            i2 = (ra3Var.f(lu4Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (ra3Var.f(v94Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.h(x83Var) ? 2048 : 1024;
        }
        int i4 = i3 | (ra3Var.c(f) ? 16384 : 8192);
        if ((1572864 & i) == 0) {
            i4 |= ra3Var.h(ij1Var3) ? 1048576 : 524288;
        }
        int i5 = i4 | (ra3Var.h(z83Var) ? 8388608 : 4194304);
        if ((100663296 & i) == 0) {
            i5 |= ra3Var.h(o93Var2) ? 67108864 : 33554432;
        }
        if (ra3Var.R(i5 & 1, (38347923 & i5) != 38347922)) {
            n93 n93Var = (n93) ra3Var.j(a);
            lu4 lu4VarC = lu4Var.c((lu4) ra3Var.j(b));
            xz2 xz2Var = nt6.c;
            lu4 lu4VarJ = j(ra3Var, xz2Var);
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarJ);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z3 = ra3Var.S;
            e04 e04Var = u64.M0;
            if (z3) {
                ra3Var.k(e04Var);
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
            iu4 iu4Var = iu4.b;
            int i6 = i5;
            lu4 lu4VarB = nt6.b(g96.b(iu4Var, 1.0f), 1.0f);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var, 0);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarB);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            if (n93Var == null) {
                ra3Var.a0(-1395828746);
                r11 = 0;
            } else {
                r11 = 0;
                ra3Var.a0(786257259);
                n93Var.k(ra3Var, 0);
            }
            ra3Var.p(r11);
            lu4 lu4VarC2 = nt6.c(ih1.b(iu4Var), 1.0f).c(lu4VarC);
            hh1 hh1VarA2 = gh1.a(jsVar, z20Var, ra3Var, r11);
            int iHashCode3 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL3 = ra3Var.l();
            lu4 lu4VarD3 = x29.d(ra3Var, lu4VarC2);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(e04Var);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, hh1VarA2);
            t58.e(xj1Var2, ra3Var, qk5VarL3);
            hi0.r(iHashCode3, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD3);
            ij1Var.k(ra3Var, 6);
            s8a.a(h((i6 >> 3) & 1008, x83Var, ra3Var, ln8.f(nt6.c(ih1.b(iu4Var), 1.0f)), z), v94Var, ze9.d(0.0f, 0.0f, 0.0f, x79.h(ra3Var) + 22.0f, 7), null, ro3.i0, null, false, null, z83Var, ra3Var, (i6 & 112) | 196608 | ((i6 << 6) & 1879048192), 472);
            ?? r13 = ra3Var;
            r13.p(true);
            r13.p(true);
            boolean zBooleanValue = ((Boolean) r13.j(xq7.h)).booleanValue();
            if (zBooleanValue) {
                r13.a0(-1872920867);
                j = ((hn4) r13.j(jn4.a)).a.F;
                z2 = false;
            } else {
                z2 = false;
                r13.a0(-1872919328);
                j = ((hn4) r13.j(jn4.a)).a.I;
            }
            r13.p(z2);
            long j2 = j;
            long j3 = ((hn4) r13.j(jn4.a)).a.B;
            WeakHashMap weakHashMap = cz7.w;
            xi xiVar = g68.f(r13).f;
            dc2 dc2Var = (dc2) r13.j(ol1.h);
            float fA0 = dc2Var.A0(xiVar.b(dc2Var));
            lu4 lu4VarB2 = nt6.b(g96.b(iu4Var, 1.0f), 1.0f);
            boolean zC = r13.c(fA0) | r13.e(j2) | r13.g(zBooleanValue) | r13.e(j3);
            Object objO = r13.O();
            if (zC || objO == wk1.a) {
                ac3 ac3Var = new ac3(fA0, j2, zBooleanValue, j3, 1);
                r13.k0(ac3Var);
                objO = ac3Var;
            }
            lu4 lu4VarB3 = d79.b(lu4VarB2, (z83) objO);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode4 = Long.hashCode(r13.T);
            qk5 qk5VarL4 = r13.l();
            lu4 lu4VarD4 = x29.d(r13, lu4VarB3);
            r13.e0();
            if (r13.S) {
                r13.k(e04Var);
            } else {
                r13.n0();
            }
            t58.e(xj1Var, r13, sn4VarD);
            t58.e(xj1Var2, r13, qk5VarL4);
            hi0.r(iHashCode4, r13, xj1Var3, r13);
            t58.e(xj1Var4, r13, lu4VarD4);
            lu4 lu4VarM = ze9.m(ak9.d(xz2Var.c(lu4VarC), ak9.c(r13)), 0.0f, 0.0f, 0.0f, x79.h(r13) + f, 7);
            hh1 hh1VarA3 = gh1.a(jsVar, z20Var, r13, 0);
            int iHashCode5 = Long.hashCode(r13.T);
            qk5 qk5VarL5 = r13.l();
            lu4 lu4VarD5 = x29.d(r13, lu4VarM);
            r13.e0();
            if (r13.S) {
                r13.k(e04Var);
            } else {
                r13.n0();
            }
            t58.e(xj1Var, r13, hh1VarA3);
            t58.e(xj1Var2, r13, qk5VarL5);
            hi0.r(iHashCode5, r13, xj1Var3, r13);
            t58.e(xj1Var4, r13, lu4VarD5);
            ij1Var3 = ij1Var2;
            e39.a(vt5.a.a(new ch2(0.0f)), i29.c(606637225, new g60(ij1Var3, 16), r13), r13, 56);
            r13.p(true);
            if (o93Var == null) {
                r13.a0(250163106);
                r13.p(false);
                r12 = o93Var;
            } else {
                r13.a0(1532090431);
                ?? r14 = o93Var;
                r14.h(t70.a, r13, Integer.valueOf(6 | ((i6 >> 21) & 112)));
                r13.p(false);
                r12 = r14;
            }
            r13.p(true);
            r13.p(true);
            r9 = r12;
            r10 = r13;
        } else {
            ?? r15 = ra3Var;
            r15.U();
            r9 = o93Var2;
            r10 = r15;
        }
        m16 m16VarT = r10.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ye5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gf5.f(lu4Var, v94Var, z, x83Var, f, ij1Var, ij1Var3, z83Var, r9, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final lu4 g(boolean z, ra3 ra3Var) {
        float f;
        if (z) {
            float f2 = gn1.a;
            f = 1.0f;
        } else {
            float f3 = gn1.a;
            f = 0.5f;
        }
        float fFloatValue = ((Number) wj.b(f, null, null, ra3Var, 0, 30).getValue()).floatValue();
        iu4 iu4Var = iu4.b;
        return s1a.a(iu4Var, fFloatValue).c(iu4Var);
    }

    public static final lu4 h(int i, x83 x83Var, ra3 ra3Var, lu4 lu4Var, boolean z) {
        lu4Var.getClass();
        float f = gn1.a;
        lu4 lu4VarA = s1a.a(lu4Var, ((Number) wj.b(z ? 1.0f : 0.5f, null, "enabledAlpha", ra3Var, 3072, 22).getValue()).floatValue());
        lu4 lu4VarB = iu4.b;
        if (z) {
            ra3Var.a0(-1974536726);
        } else {
            ra3Var.a0(-1974450329);
            boolean z2 = (((i & 896) ^ 384) > 256 && ra3Var.f(x83Var)) || (i & 384) == 256;
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new un1(3, x83Var);
                ra3Var.k0(objO);
            }
            lu4 lu4VarA2 = h67.a(lu4VarB, mm7.a, (PointerInputEventHandler) objO);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = new p75(7);
                ra3Var.k0(objO2);
            }
            lu4VarB = pk6.b(lu4VarA2, false, (z83) objO2);
        }
        ra3Var.p(false);
        return lu4VarA.c(lu4VarB);
    }

    public static final boolean i(float f, float f2) {
        if (ch2.a(f, 700.0f) < 0) {
            return ch2.a(f, 520.0f) >= 0 && ch2.a(f, f2) > 0;
        }
        return true;
    }

    public static final lu4 j(ra3 ra3Var, lu4 lu4Var) {
        lu4Var.getClass();
        WeakHashMap weakHashMap = cz7.w;
        return hw9.c(lu4Var, new sc4(new jm7(g68.f(ra3Var).b, g68.f(ra3Var).e), g59.g));
    }
}
