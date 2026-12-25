package defpackage;

import android.content.Context;
import android.os.Build;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mt9 {
    public static final Object a = new Object();
    public static final Object b = new Object();
    public static final Object c = new Object();
    public static final Object d = new Object();
    public static final Object e = new Object();
    public static kt3 f;

    public static final void a(final nv2 nv2Var, final boolean z, final boolean z2, final pg1 pg1Var, final long j, final long j2, final av2 av2Var, ra3 ra3Var, final int i) {
        ra3Var.c0(-1186099019);
        int i2 = i | (ra3Var.f(nv2Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.g(z2) ? 2048 : 1024) | (ra3Var.f(pg1Var) ? 16384 : 8192) | (ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.e(j2) ? 1048576 : 524288) | (ra3Var.h(av2Var) ? 8388608 : 4194304);
        if (ra3Var.R(i2 & 1, (4793491 & i2) != 4793490)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = ro3.f();
                ra3Var.k0(objO);
            }
            eh6 eh6Var = (eh6) objO;
            xr0 xr0Var = nv2Var.u;
            int iOrdinal = xr0Var.ordinal();
            boolean z3 = (i2 & 29360128) == 8388608 || ra3Var.h(av2Var);
            Object objO2 = ra3Var.O();
            boolean z4 = z3;
            int i3 = 8;
            if (z4 || objO2 == lo8Var) {
                objO2 = new fu2(av2Var, i3);
                ra3Var.k0(objO2);
            }
            g58.b(eh6Var, iOrdinal, (z83) objO2, ra3Var, 8);
            boolean zF = taa.f(xr0Var);
            ij1 ij1VarC = i29.c(-1961152263, new kp2(nv2Var, j, j2, z2, pg1Var, av2Var, 1), ra3Var);
            ih1 ih1Var = ih1.a;
            o58.a(ih1Var, zF, null, ij1VarC, ra3Var, 3078);
            o58.a(ih1Var, taa.f(xr0Var) && nv2Var.v == ur0.W, null, i29.c(-363248592, new nu2(z, z2, pg1Var, nv2Var, av2Var, 0), ra3Var), ra3Var, 3078);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z, z2, pg1Var, j, j2, av2Var, i) { // from class: ou2
                public final /* synthetic */ boolean V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ pg1 X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ long Z;
                public final /* synthetic */ av2 a0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(16777223);
                    mt9.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0277  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0080  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:53:0x0107  */
    /* JADX WARN: Code duplicated, block: B:54:0x010a  */
    /* JADX WARN: Code duplicated, block: B:60:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0155  */
    /* JADX WARN: Code duplicated, block: B:64:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160  */
    /* JADX WARN: Code duplicated, block: B:71:0x0168  */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0174  */
    /* JADX WARN: Code duplicated, block: B:76:0x0176  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0184  */
    /* JADX WARN: Code duplicated, block: B:85:0x01df  */
    /* JADX WARN: Code duplicated, block: B:86:0x0201  */
    /* JADX WARN: Code duplicated, block: B:90:0x0238  */
    /* JADX WARN: Code duplicated, block: B:91:0x023b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0243 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x0249  */
    /* JADX WARN: Code duplicated, block: B:99:0x026c  */
    public static final void b(final ur0 ur0Var, final long j, final long j2, final long j3, ef1 ef1Var, final z83 z83Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        int i4;
        boolean z;
        final ef1 ef1Var2;
        m16 m16VarT;
        boolean z2;
        int i5;
        boolean z3;
        Object objO;
        lo8 lo8Var;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO2;
        lo8 lo8Var2;
        r67 r67Var;
        p67 p67Var;
        boolean z9;
        Object objO3;
        ra3 ra3Var2 = ra3Var;
        ur0Var.getClass();
        z83Var.getClass();
        ra3Var2.c0(-185485889);
        int i6 = (ra3Var2.d(ur0Var.ordinal()) ? 4 : 2) | i | (ra3Var2.e(j) ? 32 : 16) | (ra3Var2.e(j2) ? 256 : 128) | (ra3Var2.e(j3) ? 2048 : 1024);
        int i7 = i2 & 16;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                i6 |= ra3Var2.f(ef1Var) ? 16384 : 8192;
            }
            if (ra3Var2.h(z83Var)) {
                i3 = 131072;
            } else {
                i3 = ShadeBlockUserService.DISABLE_EXPAND;
            }
            i4 = i6 | i3;
            if ((i4 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (ra3Var2.R(i4 & 1, z)) {
                if (i7 != 0) {
                    ef1Var2 = null;
                } else {
                    ef1Var2 = ef1Var;
                }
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
                if (ur0Var != ur0.U) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                i5 = 458752 & i4;
                if (i5 == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO = ra3Var2.O();
                lo8Var = wk1.a;
                if (z3 || objO == lo8Var) {
                    objO = new wd2(21, z83Var);
                    ra3Var2.k0(objO);
                }
                wf7.a(lu4VarM, R.string.capsule_entry_animation_color_source, hi0.q(z2, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
                if ((i4 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i4 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean z10 = z5 | z4;
                if ((i4 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean z11 = z10 | z6;
                if ((i4 & 57344) == 16384) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z11 | z7;
                objO2 = ra3Var2.O();
                if (z8) {
                    lo8Var2 = lo8Var;
                } else {
                    lo8Var2 = lo8Var;
                    if (objO2 == lo8Var2) {
                    }
                    List list = (List) objO2;
                    lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                    int i8 = st6.a;
                    lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
                    int iOrdinal = ur0Var.ordinal();
                    ra4 ra4VarC = s7a.c(0, ra3Var2, true);
                    if (i5 == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO3 = ra3Var2.O();
                    if (z9 || objO3 == lo8Var2) {
                        objO3 = new u4(26, z83Var);
                        ra3Var2.k0(objO3);
                    }
                    gt9.b(lu4VarE, list, iOrdinal, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
                    ra3Var2 = ra3Var;
                    ra3Var2.p(true);
                }
                Integer numValueOf = Integer.valueOf(R.string.capsule_entry_animation_color_source_left_icon);
                ef1 ef1Var3 = new ef1(j);
                r67Var = r67.U;
                p67 p67Var2 = new p67(null, numValueOf, null, r67Var, ef1Var3, null, null, 485);
                p67 p67Var3 = new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_right_icon), null, r67Var, new ef1(j2), null, null, 485);
                p67 p67Var4 = new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_custom), null, r67Var, new ef1(j3), null, null, 485);
                if (ef1Var2 != null) {
                    p67Var = new p67(null, Integer.valueOf(R.string.color_source_icon), null, r67Var, new ef1(ef1Var2.a), null, null, 229);
                } else {
                    p67Var = null;
                }
                objO2 = bt.w(new p67[]{p67Var2, p67Var3, p67Var4, p67Var});
                ra3Var2.k0(objO2);
                List list2 = (List) objO2;
                lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                int i9 = st6.a;
                lu4 lu4VarE2 = nt6.e(lu4VarC2, 72.0f);
                int iOrdinal2 = ur0Var.ordinal();
                ra4 ra4VarC2 = s7a.c(0, ra3Var2, true);
                if (i5 == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = ra3Var2.O();
                if (z9) {
                    objO3 = new u4(26, z83Var);
                    ra3Var2.k0(objO3);
                } else {
                    objO3 = new u4(26, z83Var);
                    ra3Var2.k0(objO3);
                }
                gt9.b(lu4VarE2, list2, iOrdinal2, ra4VarC2, false, false, false, (z83) objO3, ra3Var, 0, 112);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
            } else {
                ra3Var2.U();
                ef1Var2 = ef1Var;
            }
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93() { // from class: qu2
                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        mt9.b(ur0Var, j, j2, j3, ef1Var2, z83Var, (ra3) obj, hv9.j(i | 1), i2);
                        return mm7.a;
                    }
                };
            }
        }
        i6 |= 24576;
        if (ra3Var2.h(z83Var)) {
            i3 = 131072;
        } else {
            i3 = ShadeBlockUserService.DISABLE_EXPAND;
        }
        i4 = i6 | i3;
        if ((i4 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (ra3Var2.R(i4 & 1, z)) {
            if (i7 != 0) {
                ef1Var2 = null;
            } else {
                ef1Var2 = ef1Var;
            }
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP2);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA2);
            t58.e(m7a.Z, ra3Var2, qk5VarL2);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(iu4Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            if (ur0Var != ur0.U) {
                z2 = true;
            } else {
                z2 = false;
            }
            i5 = 458752 & i4;
            if (i5 == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO = ra3Var2.O();
            lo8Var = wk1.a;
            if (z3) {
                objO = new wd2(21, z83Var);
                ra3Var2.k0(objO);
            } else {
                objO = new wd2(21, z83Var);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM2, R.string.capsule_entry_animation_color_source, hi0.q(z2, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            if ((i4 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i4 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean z12 = z5 | z4;
            if ((i4 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean z13 = z12 | z6;
            if ((i4 & 57344) == 16384) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z13 | z7;
            objO2 = ra3Var2.O();
            if (z8) {
                lo8Var2 = lo8Var;
                if (objO2 == lo8Var2) {
                }
                List list3 = (List) objO2;
                lu4 lu4VarC3 = nt6.c(ze9.l(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                int i10 = st6.a;
                lu4 lu4VarE3 = nt6.e(lu4VarC3, 72.0f);
                int iOrdinal3 = ur0Var.ordinal();
                ra4 ra4VarC3 = s7a.c(0, ra3Var2, true);
                if (i5 == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO3 = ra3Var2.O();
                if (z9) {
                    objO3 = new u4(26, z83Var);
                    ra3Var2.k0(objO3);
                } else {
                    objO3 = new u4(26, z83Var);
                    ra3Var2.k0(objO3);
                }
                gt9.b(lu4VarE3, list3, iOrdinal3, ra4VarC3, false, false, false, (z83) objO3, ra3Var, 0, 112);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
            } else {
                lo8Var2 = lo8Var;
            }
            Integer numValueOf2 = Integer.valueOf(R.string.capsule_entry_animation_color_source_left_icon);
            ef1 ef1Var4 = new ef1(j);
            r67Var = r67.U;
            p67 p67Var5 = new p67(null, numValueOf2, null, r67Var, ef1Var4, null, null, 485);
            p67 p67Var6 = new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_right_icon), null, r67Var, new ef1(j2), null, null, 485);
            p67 p67Var7 = new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_custom), null, r67Var, new ef1(j3), null, null, 485);
            if (ef1Var2 != null) {
                p67Var = new p67(null, Integer.valueOf(R.string.color_source_icon), null, r67Var, new ef1(ef1Var2.a), null, null, 229);
            } else {
                p67Var = null;
            }
            objO2 = bt.w(new p67[]{p67Var5, p67Var6, p67Var7, p67Var});
            ra3Var2.k0(objO2);
            List list4 = (List) objO2;
            lu4 lu4VarC4 = nt6.c(ze9.l(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i11 = st6.a;
            lu4 lu4VarE4 = nt6.e(lu4VarC4, 72.0f);
            int iOrdinal4 = ur0Var.ordinal();
            ra4 ra4VarC4 = s7a.c(0, ra3Var2, true);
            if (i5 == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO3 = ra3Var2.O();
            if (z9) {
                objO3 = new u4(26, z83Var);
                ra3Var2.k0(objO3);
            } else {
                objO3 = new u4(26, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE4, list4, iOrdinal4, ra4VarC4, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
            ef1Var2 = ef1Var;
        }
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: qu2
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    mt9.b(ur0Var, j, j2, j3, ef1Var2, z83Var, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void c(av2 av2Var, final q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        av2 av2Var2;
        int i2;
        av2 av2Var3;
        av2 av2Var4;
        rv2 rv2Var;
        ra3Var.c0(1742166911);
        int i3 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        int i4 = 1;
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    i2 = i3 & (-15);
                    av2Var3 = (av2) fz8.c(m26.a(av2.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                }
            } else {
                ra3Var.U();
                i2 = i3 & (-15);
                av2Var3 = av2Var;
            }
            ra3Var.q();
            final oy4 oy4VarC = a5a.c(av2Var3.j, ra3Var);
            final Context context = (Context) ra3Var.j(id.b);
            final oy4 oy4VarC2 = a5a.c(av2Var3.k, ra3Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(Boolean.TRUE);
                ra3Var.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(0);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            boolean zBooleanValue = ((Boolean) ra3Var.j(xq7.g)).booleanValue();
            final oy4 oy4VarC3 = a5a.c(av2Var3.l, ra3Var);
            nv2 nv2Var = (nv2) oy4VarC3.getValue();
            rv2 rv2Var2 = nv2Var != null ? nv2Var.b : null;
            final oy4 oy4VarC4 = a5a.c(av2Var3.p, ra3Var);
            final pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            final boolean z = ((ru2) oy4VarC4.getValue()).a;
            nv2 nv2Var2 = (nv2) oy4VarC3.getValue();
            List listB = nv2Var2 != null ? st9.b(nv2Var2) : null;
            nv2 nv2Var3 = (nv2) oy4VarC3.getValue();
            List listC = nv2Var3 != null ? st9.c(nv2Var3) : null;
            nv2 nv2Var4 = (nv2) oy4VarC3.getValue();
            ch5 ch5VarA = (nv2Var4 == null || (rv2Var = nv2Var4.b) == null) ? null : sv2.a(rv2Var);
            nv2 nv2Var5 = (nv2) oy4VarC3.getValue();
            if (nv2Var5 != null && nv2Var5.b != null) {
                List list = sv2.a;
            }
            nv2 nv2Var6 = (nv2) oy4VarC3.getValue();
            if (nv2Var6 != null && nv2Var6.b != null) {
                List list2 = sv2.a;
            }
            nv2 nv2Var7 = (nv2) oy4VarC3.getValue();
            if (nv2Var7 != null && nv2Var7.b != null) {
                List list3 = sv2.a;
            }
            nv2 nv2Var8 = (nv2) oy4VarC3.getValue();
            if (nv2Var8 != null && nv2Var8.b != null) {
                List list4 = sv2.a;
            }
            long jLongValue = ch5VarA != null ? ((Number) ch5VarA.U).longValue() : 1L;
            long jLongValue2 = ch5VarA != null ? ((Number) ch5VarA.U).longValue() : 1L;
            boolean zH = ra3Var.h(context);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == lo8Var) {
                objO3 = new td0(oy4Var, context, i4);
                ra3Var.k0(objO3);
            }
            xq7.c((x83) objO3, ra3Var, 0);
            boolean zH2 = ra3Var.h(av2Var3) | ra3Var.g(zBooleanValue);
            Object objO4 = ra3Var.O();
            if (zH2 || objO4 == lo8Var) {
                av2Var4 = av2Var3;
                m10 m10Var = new m10(av2Var4, zBooleanValue, oy4Var2, (rp1) null, 6);
                ra3Var.k0(m10Var);
                objO4 = m10Var;
            } else {
                av2Var4 = av2Var3;
            }
            f79.c((n93) objO4, ra3Var, mm7.a);
            xl4.b(av2Var4.n, q05Var, ra3Var, i2 & 112);
            boolean zH3 = ra3Var.h(q05Var) | ra3Var.h(av2Var4);
            Object objO5 = ra3Var.O();
            if (zH3 || objO5 == lo8Var) {
                objO5 = new up0(29, q05Var, av2Var4);
                ra3Var.k0(objO5);
            }
            xq7.c((x83) objO5, ra3Var, 0);
            final av2 av2Var5 = av2Var4;
            final rv2 rv2Var3 = rv2Var2;
            final List list5 = listB;
            final List list6 = listC;
            final long j = jLongValue2;
            final long j2 = jLongValue;
            o93 o93Var = new o93() { // from class: iu2
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ih1) obj).getClass();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        xz2 xz2Var = nt6.c;
                        final oy4 oy4Var3 = oy4VarC3;
                        boolean z2 = oy4Var3.getValue() != null;
                        final q05 q05Var2 = q05Var;
                        final boolean z3 = z;
                        final av2 av2Var6 = av2Var5;
                        ij1 ij1VarC = i29.c(-730495641, new g6(q05Var2, oy4Var3, z3, av2Var6, oy4VarC2, 4), ra3Var3);
                        final pg1 pg1Var2 = pg1Var;
                        final rv2 rv2Var4 = rv2Var3;
                        final oy4 oy4Var4 = oy4VarC4;
                        final qz6 qz6Var = oy4VarC;
                        final List list7 = list5;
                        final List list8 = list6;
                        final long j3 = j2;
                        final long j4 = j;
                        final oy4 oy4Var5 = oy4Var;
                        final Context context2 = context;
                        gf5.e(xz2Var, z2, null, ij1VarC, i29.c(-844106136, new n93() { // from class: pu2
                            @Override // defpackage.n93
                            public final Object k(Object obj4, Object obj5) {
                                rv2 rv2Var5;
                                ra3 ra3Var4 = (ra3) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                int i5 = 1;
                                if (ra3Var4.R(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    final nv2 nv2Var9 = (nv2) oy4Var3.getValue();
                                    if (nv2Var9 != null) {
                                        ra3Var4.a0(268132471);
                                        List listB2 = st9.b(nv2Var9);
                                        int iG = R.drawable.ic_android_mini_24;
                                        final int iG2 = listB2 != null ? n39.g(nv2Var9.o, listB2) : R.drawable.ic_android_mini_24;
                                        List listC2 = st9.c(nv2Var9);
                                        if (listC2 != null) {
                                            iG = n39.g(nv2Var9.p, listC2);
                                        }
                                        final int i6 = iG;
                                        final boolean z4 = z3;
                                        final pg1 pg1Var3 = pg1Var2;
                                        final long jB = nv2Var9.b(z4, pg1Var3);
                                        final long jC = nv2Var9.c(z4, pg1Var3);
                                        lu4 lu4VarG = gf5.g(nv2Var9.a, ra3Var4);
                                        float f2 = gn1.a;
                                        final av2 av2Var7 = av2Var6;
                                        ij1 ij1VarC2 = i29.c(1005786160, new ku2(z4, av2Var7, i5), ra3Var4);
                                        final oy4 oy4Var6 = oy4Var4;
                                        final av2 av2Var8 = av2Var7;
                                        ij1 ij1VarC3 = i29.c(-2057049841, new n93() { // from class: au2
                                            @Override // defpackage.n93
                                            public final Object k(Object obj6, Object obj7) {
                                                ra3 ra3Var5 = (ra3) obj6;
                                                int iIntValue3 = ((Integer) obj7).intValue();
                                                int i7 = 1;
                                                int i8 = 0;
                                                if (ra3Var5.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                                    hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var5, 0);
                                                    int iHashCode = Long.hashCode(ra3Var5.T);
                                                    qk5 qk5VarL = ra3Var5.l();
                                                    lu4 lu4VarD = x29.d(ra3Var5, iu4.b);
                                                    qk1.h.getClass();
                                                    ra3Var5.e0();
                                                    if (ra3Var5.S) {
                                                        ra3Var5.k(u64.M0);
                                                    } else {
                                                        ra3Var5.n0();
                                                    }
                                                    t58.e(m7a.a0, ra3Var5, hh1VarA);
                                                    t58.e(m7a.Z, ra3Var5, qk5VarL);
                                                    t58.e(m7a.b0, ra3Var5, Integer.valueOf(iHashCode));
                                                    t58.d(ra3Var5);
                                                    t58.e(m7a.Y, ra3Var5, lu4VarD);
                                                    nv2 nv2Var10 = nv2Var9;
                                                    boolean zF = ra3Var5.f(nv2Var10);
                                                    Object objO6 = ra3Var5.O();
                                                    lo8 lo8Var2 = wk1.a;
                                                    if (zF || objO6 == lo8Var2) {
                                                        objO6 = new gr0(nv2Var10, null);
                                                        ra3Var5.k0(objO6);
                                                    }
                                                    gr0 gr0Var = (gr0) objO6;
                                                    oy4 oy4Var7 = oy4Var6;
                                                    int i9 = ((ru2) oy4Var7.getValue()).d != null ? 2 : ((ru2) oy4Var7.getValue()).b;
                                                    av2 av2Var9 = av2Var7;
                                                    boolean zH4 = ra3Var5.h(av2Var9);
                                                    Object objO7 = ra3Var5.O();
                                                    if (zH4 || objO7 == lo8Var2) {
                                                        objO7 = new fu2(av2Var9, i8);
                                                        ra3Var5.k0(objO7);
                                                    }
                                                    z83 z83Var = (z83) objO7;
                                                    er3 er3Var = nv2Var10.s;
                                                    er3 er3Var2 = nv2Var10.t;
                                                    gr3 gr3Var = nv2Var10.c;
                                                    gr3 gr3Var2 = nv2Var10.d;
                                                    pq3 pq3Var = nv2Var10.e;
                                                    pq3 pq3Var2 = nv2Var10.f;
                                                    boolean z5 = z4;
                                                    oj9.a(z5, i9, z83Var, iG2, i6, jB, jC, er3Var, er3Var2, gr3Var, gr3Var2, pq3Var, pq3Var2, i29.c(-1993787679, new a6(gr0Var, z5, i7), ra3Var5), cs4.g(gr0Var, z5, ra3Var5), gr0Var, (ie3) a5a.c(av2Var9.h, ra3Var5).getValue(), false, ra3Var5, 0, 2362368, 131072);
                                                    int iOrdinal = av2Var9.i.ordinal();
                                                    if (iOrdinal == 2 || iOrdinal == 8) {
                                                        ra3Var5.a0(498495173);
                                                        ia9.b(mk5.X, ra3Var5, 6);
                                                        ra3Var5.p(false);
                                                    } else {
                                                        ra3Var5.a0(-1726346521);
                                                        ra3Var5.p(false);
                                                    }
                                                    ra3Var5.p(true);
                                                } else {
                                                    ra3Var5.U();
                                                }
                                                return mm7.a;
                                            }
                                        }, ra3Var4);
                                        final rv2 rv2Var6 = rv2Var4;
                                        boolean zD = ra3Var4.d(rv2Var6 == null ? -1 : rv2Var6.ordinal()) | ra3Var4.h(av2Var8) | ra3Var4.f(oy4Var6) | ra3Var4.h(nv2Var9);
                                        final nv2 nv2Var10 = nv2Var9;
                                        final qz6 qz6Var2 = qz6Var;
                                        boolean zF = zD | ra3Var4.f(qz6Var2) | ra3Var4.g(z4) | ra3Var4.h(pg1Var3) | ra3Var4.e(jB) | ra3Var4.e(jC);
                                        final List list9 = list7;
                                        boolean zH4 = zF | ra3Var4.h(list9);
                                        final List list10 = list8;
                                        boolean zD2 = ra3Var4.d(5) | zH4 | ra3Var4.h(list10) | ra3Var4.d(5) | ra3Var4.d(1) | ra3Var4.d(1);
                                        final long j5 = j3;
                                        boolean zE = zD2 | ra3Var4.e(j5);
                                        final long j6 = j4;
                                        boolean zE2 = zE | ra3Var4.e(j6);
                                        Object objO6 = ra3Var4.O();
                                        lo8 lo8Var2 = wk1.a;
                                        if (zE2 || objO6 == lo8Var2) {
                                            z83 z83Var = new z83() { // from class: bu2
                                                @Override // defpackage.z83
                                                public final Object n(Object obj6) {
                                                    j94 j94Var = (j94) obj6;
                                                    j94Var.getClass();
                                                    int i7 = 0;
                                                    boolean z5 = rv2Var6 == rv2.g0;
                                                    final av2 av2Var9 = av2Var8;
                                                    q6a.c(j94Var, z5, iu4.b, new ij1(-860163691, true, new cu2(av2Var9, i7)));
                                                    final oy4 oy4Var7 = oy4Var6;
                                                    final nv2 nv2Var11 = nv2Var10;
                                                    final qz6 qz6Var3 = qz6Var2;
                                                    final boolean z6 = z4;
                                                    final pg1 pg1Var4 = pg1Var3;
                                                    final long j7 = jB;
                                                    final long j8 = jC;
                                                    final List list11 = list9;
                                                    final List list12 = list10;
                                                    final long j9 = j5;
                                                    final long j10 = j6;
                                                    j94.g(j94Var, null, new ij1(964243769, true, new o93() { // from class: du2
                                                        @Override // defpackage.o93
                                                        public final Object h(Object obj7, Object obj8, Object obj9) {
                                                            int iIntValue3;
                                                            ra3 ra3Var5 = (ra3) obj8;
                                                            int iIntValue4 = ((Integer) obj9).intValue();
                                                            ((q74) obj7).getClass();
                                                            if (ra3Var5.R(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                                                                oy4 oy4Var8 = oy4Var7;
                                                                Integer num = ((ru2) oy4Var8.getValue()).d;
                                                                if (num != null) {
                                                                    iIntValue3 = num.intValue() + 100;
                                                                } else {
                                                                    iIntValue3 = ((ru2) oy4Var8.getValue()).c + (((ru2) oy4Var8.getValue()).b * 10);
                                                                }
                                                                Integer numValueOf = Integer.valueOf(iIntValue3);
                                                                lu4 lu4VarP = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                                                                g1 g1Var = new g1(27);
                                                                final nv2 nv2Var12 = nv2Var11;
                                                                final av2 av2Var10 = av2Var9;
                                                                final qz6 qz6Var4 = qz6Var3;
                                                                final boolean z7 = z6;
                                                                final pg1 pg1Var5 = pg1Var4;
                                                                final long j11 = j7;
                                                                final long j12 = j8;
                                                                final List list13 = list11;
                                                                final List list14 = list12;
                                                                final long j13 = j9;
                                                                final long j14 = j10;
                                                                ln4.b(numValueOf, lu4VarP, g1Var, null, null, null, i29.c(-867979217, new p93() { // from class: gu2
                                                                    /* JADX WARN: Code duplicated, block: B:139:0x0376  */
                                                                    /* JADX WARN: Code duplicated, block: B:140:0x0378  */
                                                                    /* JADX WARN: Code duplicated, block: B:221:0x04d3  */
                                                                    /* JADX WARN: Code duplicated, block: B:241:0x0512  */
                                                                    /* JADX WARN: Code duplicated, block: B:73:0x01e0  */
                                                                    /* JADX WARN: Code duplicated, block: B:74:0x01e2  */
                                                                    /* JADX WARN: Multi-variable type inference failed */
                                                                    @Override // defpackage.p93
                                                                    public final Object s(Object obj10, Object obj11, Object obj12, Object obj13) {
                                                                        boolean z8;
                                                                        ra3 ra3Var6;
                                                                        ra3 ra3Var7;
                                                                        float f3;
                                                                        float f4;
                                                                        boolean z9;
                                                                        boolean z10;
                                                                        boolean z11;
                                                                        boolean z12;
                                                                        boolean z13;
                                                                        boolean z14;
                                                                        boolean z15;
                                                                        nv2 nv2Var13 = nv2Var12;
                                                                        jq3 jq3Var = nv2Var13.C;
                                                                        jq3 jq3Var2 = nv2Var13.D;
                                                                        pq3 pq3Var = nv2Var13.f;
                                                                        pq3 pq3Var2 = nv2Var13.e;
                                                                        boolean z16 = nv2Var13.l;
                                                                        boolean z17 = nv2Var13.n;
                                                                        boolean z18 = nv2Var13.k;
                                                                        boolean z19 = nv2Var13.m;
                                                                        long j15 = nv2Var13.h;
                                                                        long j16 = nv2Var13.j;
                                                                        long j17 = nv2Var13.g;
                                                                        long j18 = nv2Var13.i;
                                                                        rv2 rv2Var7 = nv2Var13.b;
                                                                        int iIntValue5 = ((Integer) obj11).intValue();
                                                                        ra3 ra3Var8 = (ra3) obj12;
                                                                        int iIntValue6 = ((Integer) obj13).intValue();
                                                                        ((lk) obj10).getClass();
                                                                        if ((iIntValue6 & 48) == 0) {
                                                                            iIntValue6 |= ra3Var8.d(iIntValue5) ? 32 : 16;
                                                                        }
                                                                        int i8 = iIntValue6;
                                                                        if (ra3Var8.R(i8 & 1, (i8 & 145) != 144)) {
                                                                            lu4 lu4VarP2 = nt6.p(nt6.c(iu4.b, 1.0f), 3);
                                                                            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var8, 0);
                                                                            int iHashCode = Long.hashCode(ra3Var8.T);
                                                                            qk5 qk5VarL = ra3Var8.l();
                                                                            lu4 lu4VarD = x29.d(ra3Var8, lu4VarP2);
                                                                            qk1.h.getClass();
                                                                            ra3Var8.e0();
                                                                            if (ra3Var8.S) {
                                                                                ra3Var8.k(u64.M0);
                                                                            } else {
                                                                                ra3Var8.n0();
                                                                            }
                                                                            t58.e(m7a.a0, ra3Var8, hh1VarA);
                                                                            t58.e(m7a.Z, ra3Var8, qk5VarL);
                                                                            t58.e(m7a.b0, ra3Var8, Integer.valueOf(iHashCode));
                                                                            t58.d(ra3Var8);
                                                                            t58.e(m7a.Y, ra3Var8, lu4VarD);
                                                                            final av2 av2Var11 = av2Var10;
                                                                            qz6 qz6Var5 = qz6Var4;
                                                                            boolean z20 = z7;
                                                                            pg1 pg1Var6 = pg1Var5;
                                                                            lo8 lo8Var3 = wk1.a;
                                                                            if (iIntValue5 != 100) {
                                                                                if (iIntValue5 != 101) {
                                                                                    ra3Var8.a0(-1787893483);
                                                                                    final boolean z21 = iIntValue5 / 10 == 0;
                                                                                    int i9 = iIntValue5 % 10;
                                                                                    if (i9 != 0) {
                                                                                        if (i9 != 1) {
                                                                                            ra3Var8.a0(-1781864479);
                                                                                            o58.a(ih1.a, !((Boolean) a5a.c(av2Var11.g, ra3Var8).getValue()).booleanValue(), null, i29.c(-323802738, new a6(z20, av2Var11, 2), ra3Var8), ra3Var8, 3078);
                                                                                            boolean zBooleanValue2 = ((Boolean) qz6Var5.getValue()).booleanValue();
                                                                                            long j19 = z21 ? z20 ? j18 : j17 : z20 ? j16 : j15;
                                                                                            boolean z22 = z21 ? z20 ? z19 : z18 : z20 ? z17 : z16;
                                                                                            long j20 = z21 ? j13 : j14;
                                                                                            boolean zG = ra3Var8.g(z21) | ra3Var8.h(av2Var11);
                                                                                            Object objO7 = ra3Var8.O();
                                                                                            if (zG || objO7 == lo8Var3) {
                                                                                                objO7 = new ku2(z21, av2Var11, 0);
                                                                                                ra3Var8.k0(objO7);
                                                                                            }
                                                                                            n93 n93Var = (n93) objO7;
                                                                                            boolean zH5 = ra3Var8.h(av2Var11);
                                                                                            Object objO8 = ra3Var8.O();
                                                                                            if (zH5 || objO8 == lo8Var3) {
                                                                                                objO8 = new eu2(av2Var11, 3);
                                                                                                ra3Var8.k0(objO8);
                                                                                            }
                                                                                            x83 x83Var = (x83) objO8;
                                                                                            boolean zH6 = ra3Var8.h(av2Var11);
                                                                                            Object objO9 = ra3Var8.O();
                                                                                            if (zH6 || objO9 == lo8Var3) {
                                                                                                objO9 = new fu2(av2Var11, 3);
                                                                                                ra3Var8.k0(objO9);
                                                                                            }
                                                                                            f1a.a(zBooleanValue2, z20, pg1Var6, j19, z22, j20, n93Var, x83Var, (z83) objO9, false, ra3Var8, 0, 1024);
                                                                                            ch5 ch5VarA2 = sv2.a(rv2Var7);
                                                                                            Object obj14 = ch5VarA2.V;
                                                                                            Object obj15 = ch5VarA2.U;
                                                                                            if (z21) {
                                                                                                Number number = (Number) obj15;
                                                                                                if (j17 == number.longValue() && j18 == number.longValue() && z18 && z19) {
                                                                                                    z15 = false;
                                                                                                } else {
                                                                                                    z15 = true;
                                                                                                }
                                                                                            } else {
                                                                                                Number number2 = (Number) obj14;
                                                                                                if (j15 == number2.longValue() && j16 == number2.longValue() && z16 && z17) {
                                                                                                    z15 = false;
                                                                                                } else {
                                                                                                    z15 = true;
                                                                                                }
                                                                                            }
                                                                                            boolean zH7 = ra3Var8.h(av2Var11) | ra3Var8.g(z21);
                                                                                            Object objO10 = ra3Var8.O();
                                                                                            if (zH7 || objO10 == lo8Var3) {
                                                                                                final int i10 = 1;
                                                                                                objO10 = new x83() { // from class: ju2
                                                                                                    @Override // defpackage.x83
                                                                                                    public final Object c() {
                                                                                                        int i11 = i10;
                                                                                                        mm7 mm7Var = mm7.a;
                                                                                                        rp1 rp1Var = null;
                                                                                                        boolean z23 = z21;
                                                                                                        av2 av2Var12 = av2Var11;
                                                                                                        switch (i11) {
                                                                                                            case 0:
                                                                                                                xq7.I(av2Var12, new vu2(z23, av2Var12, rp1Var, 1));
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                xq7.I(av2Var12, new m10(av2Var12, z23, null));
                                                                                                                break;
                                                                                                            default:
                                                                                                                xq7.I(av2Var12, new vu2(z23, av2Var12, rp1Var, 0));
                                                                                                                break;
                                                                                                        }
                                                                                                        return mm7Var;
                                                                                                    }
                                                                                                };
                                                                                                ra3Var8.k0(objO10);
                                                                                            }
                                                                                            mt9.d(R.string.player_reset_colors, z15, (x83) objO10, ra3Var8, 6);
                                                                                            z14 = false;
                                                                                            ra3Var8.p(false);
                                                                                            ra3Var7 = ra3Var8;
                                                                                        } else {
                                                                                            ra3Var8.a0(-1784733653);
                                                                                            gr3 gr3Var = gr3.V;
                                                                                            if (z21) {
                                                                                                ra3Var8.a0(358069529);
                                                                                                gr3 gr3Var2 = nv2Var13.c;
                                                                                                er3 er3Var = nv2Var13.s;
                                                                                                boolean zH8 = ra3Var8.h(av2Var11);
                                                                                                Object objO11 = ra3Var8.O();
                                                                                                if (zH8 || objO11 == lo8Var3) {
                                                                                                    objO11 = new fu2(av2Var11, 4);
                                                                                                    ra3Var8.k0(objO11);
                                                                                                }
                                                                                                z83 z83Var2 = (z83) objO11;
                                                                                                boolean zH9 = ra3Var8.h(av2Var11);
                                                                                                Object objO12 = ra3Var8.O();
                                                                                                if (zH9 || objO12 == lo8Var3) {
                                                                                                    objO12 = new fu2(av2Var11, 5);
                                                                                                    ra3Var8.k0(objO12);
                                                                                                }
                                                                                                x4a.a(gr3Var2, er3Var, gr3Var, z83Var2, (z83) objO12, taa.h(st9.e(nv2Var13).c), false, ra3Var8, 0, 128);
                                                                                                ra3Var8.p(false);
                                                                                                ra3Var7 = ra3Var8;
                                                                                            } else {
                                                                                                ra3Var8.a0(358088800);
                                                                                                gr3 gr3Var3 = nv2Var13.d;
                                                                                                er3 er3Var2 = nv2Var13.t;
                                                                                                boolean zH10 = ra3Var8.h(av2Var11);
                                                                                                Object objO13 = ra3Var8.O();
                                                                                                if (zH10 || objO13 == lo8Var3) {
                                                                                                    objO13 = new fu2(av2Var11, 6);
                                                                                                    ra3Var8.k0(objO13);
                                                                                                }
                                                                                                z83 z83Var3 = (z83) objO13;
                                                                                                boolean zH11 = ra3Var8.h(av2Var11);
                                                                                                Object objO14 = ra3Var8.O();
                                                                                                if (zH11 || objO14 == lo8Var3) {
                                                                                                    objO14 = new fu2(av2Var11, 7);
                                                                                                    ra3Var8.k0(objO14);
                                                                                                }
                                                                                                x4a.a(gr3Var3, er3Var2, gr3Var, z83Var3, (z83) objO14, taa.h(st9.g(nv2Var13).c), false, ra3Var8, 0, 128);
                                                                                                ra3Var7 = ra3Var8;
                                                                                                ra3Var7.p(false);
                                                                                            }
                                                                                            int i11 = Build.VERSION.SDK_INT;
                                                                                            if (i11 >= 33) {
                                                                                                ra3Var7.a0(-1783453415);
                                                                                                boolean zH12 = taa.h((z21 ? st9.e(nv2Var13) : st9.g(nv2Var13)).c);
                                                                                                boolean zG2 = ra3Var7.g(zH12);
                                                                                                Object objO15 = ra3Var7.O();
                                                                                                if (zG2 || objO15 == lo8Var3) {
                                                                                                    objO15 = ro3.g(zH12);
                                                                                                    ra3Var7.k0(objO15);
                                                                                                }
                                                                                                eh6 eh6Var = (eh6) objO15;
                                                                                                int iOrdinal = (z21 ? pq3Var2 : pq3Var).ordinal();
                                                                                                boolean zG3 = ra3Var7.g(z21) | ra3Var7.h(av2Var11);
                                                                                                Object objO16 = ra3Var7.O();
                                                                                                if (zG3 || objO16 == lo8Var3) {
                                                                                                    objO16 = new lu2(z21, av2Var11, 3);
                                                                                                    ra3Var7.k0(objO16);
                                                                                                }
                                                                                                g58.b(eh6Var, iOrdinal, (z83) objO16, ra3Var7, 8);
                                                                                                ra3Var7.p(false);
                                                                                            } else {
                                                                                                ra3Var7.a0(-1782557763);
                                                                                                ra3Var7.p(false);
                                                                                            }
                                                                                            int i12 = i11 >= 33 ? R.string.event_reset_style_effect : R.string.event_reset_style;
                                                                                            pq3 pq3Var3 = pq3.U;
                                                                                            er3 er3Var3 = er3.Z;
                                                                                            if (z21) {
                                                                                                gr3 gr3Var4 = nv2Var13.c;
                                                                                                List list15 = sv2.a;
                                                                                                rv2Var7.getClass();
                                                                                                if (gr3Var4 == gr3Var && nv2Var13.s == er3Var3 && pq3Var2 == pq3Var3) {
                                                                                                    z13 = false;
                                                                                                } else {
                                                                                                    z13 = true;
                                                                                                }
                                                                                            } else {
                                                                                                gr3 gr3Var5 = nv2Var13.d;
                                                                                                List list16 = sv2.a;
                                                                                                rv2Var7.getClass();
                                                                                                if (gr3Var5 == gr3Var && nv2Var13.t == er3Var3 && pq3Var == pq3Var3) {
                                                                                                    z13 = false;
                                                                                                } else {
                                                                                                    z13 = true;
                                                                                                }
                                                                                            }
                                                                                            boolean zH13 = ra3Var7.h(av2Var11) | ra3Var7.g(z21);
                                                                                            Object objO17 = ra3Var7.O();
                                                                                            if (zH13 || objO17 == lo8Var3) {
                                                                                                z14 = false;
                                                                                                final Object[] objArr = 0 == true ? 1 : 0;
                                                                                                objO17 = new x83() { // from class: ju2
                                                                                                    @Override // defpackage.x83
                                                                                                    public final Object c() {
                                                                                                        int i13 = objArr;
                                                                                                        mm7 mm7Var = mm7.a;
                                                                                                        rp1 rp1Var = null;
                                                                                                        boolean z23 = z21;
                                                                                                        av2 av2Var12 = av2Var11;
                                                                                                        switch (i13) {
                                                                                                            case 0:
                                                                                                                xq7.I(av2Var12, new vu2(z23, av2Var12, rp1Var, 1));
                                                                                                                break;
                                                                                                            case 1:
                                                                                                                xq7.I(av2Var12, new m10(av2Var12, z23, null));
                                                                                                                break;
                                                                                                            default:
                                                                                                                xq7.I(av2Var12, new vu2(z23, av2Var12, rp1Var, 0));
                                                                                                                break;
                                                                                                        }
                                                                                                        return mm7Var;
                                                                                                    }
                                                                                                };
                                                                                                ra3Var7.k0(objO17);
                                                                                            } else {
                                                                                                z14 = false;
                                                                                            }
                                                                                            mt9.d(i12, z13, (x83) objO17, ra3Var7, 6);
                                                                                            ra3Var7.p(z14);
                                                                                        }
                                                                                        z11 = z14;
                                                                                        z8 = true;
                                                                                    } else {
                                                                                        ra3Var7 = ra3Var8;
                                                                                        ra3Var7.a0(-1787877704);
                                                                                        List<dm1> list17 = z21 ? list13 : list14;
                                                                                        float f5 = nv2Var13.B;
                                                                                        float f6 = nv2Var13.A;
                                                                                        long jL = z21 ? nv2Var13.o : nv2Var13.p;
                                                                                        List listB3 = z21 ? st9.b(nv2Var13) : st9.c(nv2Var13);
                                                                                        if (listB3 != null) {
                                                                                            jL = q39.l(jL, listB3);
                                                                                        }
                                                                                        int i13 = (int) jL;
                                                                                        jq3 jq3Var3 = z21 ? jq3Var : jq3Var2;
                                                                                        jq3 jq3Var4 = jq3.U;
                                                                                        if (list17 != null) {
                                                                                            ra3Var7.a0(357983726);
                                                                                            ArrayList arrayList = new ArrayList(ye1.r(list17, 10));
                                                                                            for (dm1 dm1Var : list17) {
                                                                                                float f7 = f5;
                                                                                                float f8 = f6;
                                                                                                arrayList.add(q39.n(dm1Var, ((int) dm1Var.a) == i13 ? jq3Var3 : jq3Var4));
                                                                                                f5 = f7;
                                                                                                f6 = f8;
                                                                                            }
                                                                                            f3 = f5;
                                                                                            f4 = f6;
                                                                                            boolean zG4 = ra3Var7.g(z21) | ra3Var7.h(av2Var11);
                                                                                            Object objO18 = ra3Var7.O();
                                                                                            if (zG4 || objO18 == lo8Var3) {
                                                                                                z12 = false;
                                                                                                objO18 = new lu2(z21, av2Var11, (int) (0 == true ? 1 : 0));
                                                                                                ra3Var7.k0(objO18);
                                                                                            } else {
                                                                                                z12 = false;
                                                                                            }
                                                                                            tr0.b(arrayList, i13, (z83) objO18, 0, null, ra3Var7, 0, 24);
                                                                                            ra3Var7.p(z12);
                                                                                        } else {
                                                                                            f3 = f5;
                                                                                            f4 = f6;
                                                                                            ra3Var7.a0(-1786444419);
                                                                                            ra3Var7.p(false);
                                                                                        }
                                                                                        dm1 dm1VarD = z21 ? st9.d(nv2Var13) : st9.f(nv2Var13);
                                                                                        jq3 jq3Var5 = z21 ? jq3Var : jq3Var2;
                                                                                        boolean zH14 = ra3Var7.h(av2Var11) | ra3Var7.g(z21);
                                                                                        Object objO19 = ra3Var7.O();
                                                                                        if (zH14 || objO19 == lo8Var3) {
                                                                                            z8 = true;
                                                                                            objO19 = new lu2(av2Var11, z21, 1 == true ? 1 : 0);
                                                                                            ra3Var7.k0(objO19);
                                                                                        } else {
                                                                                            z8 = true;
                                                                                        }
                                                                                        h79.b(dm1VarD, jq3Var5, (z83) objO19, ra3Var7, 6);
                                                                                        jq3 jq3VarK = z21 ? q39.k(st9.d(nv2Var13), jq3Var) : q39.k(st9.f(nv2Var13), jq3Var2);
                                                                                        dm1 dm1VarE = z21 ? st9.e(nv2Var13) : st9.g(nv2Var13);
                                                                                        if (jq3VarK != jq3.V) {
                                                                                            iu0 iu0Var = dm1VarE.c;
                                                                                            iu0Var.getClass();
                                                                                            if ((!taa.g(iu0Var) || iu0Var == iu0.d0 || iu0Var == iu0.e0) && jq3VarK != jq3.X) {
                                                                                                z9 = false;
                                                                                            } else {
                                                                                                z9 = z8;
                                                                                            }
                                                                                        } else {
                                                                                            z9 = false;
                                                                                        }
                                                                                        float f9 = z21 ? f4 : f3;
                                                                                        boolean zH15 = ra3Var7.h(av2Var11) | ra3Var7.g(z21);
                                                                                        Object objO20 = ra3Var7.O();
                                                                                        if (zH15 || objO20 == lo8Var3) {
                                                                                            objO20 = new lu2(av2Var11, z21, 2);
                                                                                            ra3Var7.k0(objO20);
                                                                                        }
                                                                                        q2a.a(z9, f9, (z83) objO20, ra3Var7, 6);
                                                                                        if (st9.h(nv2Var13, z21)) {
                                                                                            if (!z21) {
                                                                                                jq3Var = jq3Var2;
                                                                                            }
                                                                                            if (jq3Var != jq3Var4) {
                                                                                                z10 = z8;
                                                                                            } else if ((z21 ? f4 : f3) == 1.0f) {
                                                                                                z10 = false;
                                                                                            } else {
                                                                                                z10 = z8;
                                                                                            }
                                                                                        } else {
                                                                                            z10 = z8;
                                                                                        }
                                                                                        boolean zH16 = ra3Var7.h(av2Var11) | ra3Var7.g(z21);
                                                                                        Object objO21 = ra3Var7.O();
                                                                                        if (zH16 || objO21 == lo8Var3) {
                                                                                            final int i14 = 2;
                                                                                            objO21 = new x83() { // from class: ju2
                                                                                                @Override // defpackage.x83
                                                                                                public final Object c() {
                                                                                                    int i15 = i14;
                                                                                                    mm7 mm7Var = mm7.a;
                                                                                                    rp1 rp1Var = null;
                                                                                                    boolean z23 = z21;
                                                                                                    av2 av2Var12 = av2Var11;
                                                                                                    switch (i15) {
                                                                                                        case 0:
                                                                                                            xq7.I(av2Var12, new vu2(z23, av2Var12, rp1Var, 1));
                                                                                                            break;
                                                                                                        case 1:
                                                                                                            xq7.I(av2Var12, new m10(av2Var12, z23, null));
                                                                                                            break;
                                                                                                        default:
                                                                                                            xq7.I(av2Var12, new vu2(z23, av2Var12, rp1Var, 0));
                                                                                                            break;
                                                                                                    }
                                                                                                    return mm7Var;
                                                                                                }
                                                                                            };
                                                                                            ra3Var7.k0(objO21);
                                                                                        }
                                                                                        mt9.d(R.string.event_reset_content, z10, (x83) objO21, ra3Var7, 6);
                                                                                        z11 = false;
                                                                                        ra3Var7.p(false);
                                                                                    }
                                                                                    ra3Var7.p(z11);
                                                                                } else {
                                                                                    ra3Var7 = ra3Var8;
                                                                                    z8 = true;
                                                                                    ra3Var7.a0(-1788777262);
                                                                                    mt9.g(nv2Var13, av2Var11, ra3Var7, 64);
                                                                                    ra3Var7.p(false);
                                                                                }
                                                                                ra3Var6 = ra3Var7;
                                                                            } else {
                                                                                z8 = true;
                                                                                ra3Var8.a0(-1788621890);
                                                                                mt9.a(nv2Var13, ((Boolean) qz6Var5.getValue()).booleanValue(), z20, pg1Var6, j11, j12, av2Var11, ra3Var8, 16777222);
                                                                                ra3Var6 = ra3Var8;
                                                                                boolean z23 = (nv2Var13.u == xr0.U && nv2Var13.v == ur0.U && nv2Var13.w == 1 && nv2Var13.x == 1 && nv2Var13.y && nv2Var13.z) ? false : true;
                                                                                boolean zH17 = ra3Var6.h(av2Var11);
                                                                                Object objO22 = ra3Var6.O();
                                                                                if (zH17 || objO22 == lo8Var3) {
                                                                                    objO22 = new eu2(av2Var11, 2);
                                                                                    ra3Var6.k0(objO22);
                                                                                }
                                                                                mt9.d(R.string.event_reset_entry, z23, (x83) objO22, ra3Var6, 6);
                                                                                ra3Var6.p(false);
                                                                            }
                                                                            ra3Var6.p(z8);
                                                                        } else {
                                                                            ra3Var8.U();
                                                                        }
                                                                        return mm7.a;
                                                                    }
                                                                }, ra3Var5), ra3Var5, 1572912, 56);
                                                            } else {
                                                                ra3Var5.U();
                                                            }
                                                            return mm7.a;
                                                        }
                                                    }), 3);
                                                    return mm7.a;
                                                }
                                            };
                                            rv2Var5 = rv2Var6;
                                            nv2Var10 = nv2Var10;
                                            av2Var8 = av2Var8;
                                            ra3Var4.k0(z83Var);
                                            objO6 = z83Var;
                                        } else {
                                            rv2Var5 = rv2Var6;
                                        }
                                        z83 z83Var2 = (z83) objO6;
                                        Object objO7 = ra3Var4.O();
                                        if (objO7 == lo8Var2) {
                                            objO7 = new gg1(2);
                                            ra3Var4.k0(objO7);
                                        }
                                        gf5.a(lu4VarG, ij1VarC2, ij1VarC3, z83Var2, true, (x83) objO7, i29.c(2004257620, new g7(nv2Var10, oy4Var5, av2Var8, rv2Var5, context2, q05Var2), ra3Var4), 0.0f, i29.c(1040770633, new e8(21, (Object) oy4Var6, (Object) nv2Var10, (Object) av2Var8), ra3Var4), null, ra3Var4, 819662208, 0, 1280);
                                        ra3Var4.p(false);
                                    } else {
                                        ra3Var4.a0(282066010);
                                        ra3Var4.p(false);
                                    }
                                } else {
                                    ra3Var4.U();
                                }
                                return mm7.a;
                            }
                        }, ra3Var3), ra3Var3, 27654, 4);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            };
            av2Var2 = av2Var5;
            ra3Var2 = ra3Var;
            g69.b(i29.c(1426913223, o93Var, ra3Var2), ra3Var2, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
            av2Var2 = av2Var;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, av2Var2, q05Var, 7);
        }
    }

    public static final void d(int i, boolean z, x83 x83Var, ra3 ra3Var, int i2) {
        ra3Var.c0(1072607903);
        int i3 = (ra3Var.d(i) ? 32 : 16) | i2 | (ra3Var.g(z) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            o58.a(ih1.a, z, null, i29.c(1599397339, new t71(i, 2, x83Var), ra3Var), ra3Var, 3078 | ((i3 >> 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ky(i, i2, 2, x83Var, z);
        }
    }

    public static final void e(final s70 s70Var, final boolean z, final boolean z2, final int i, final x83 x83Var, final x83 x83Var2, final x83 x83Var3, ra3 ra3Var, final int i2) {
        int i3;
        s70Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        x83Var3.getClass();
        ra3Var.c0(-1654402109);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(s70Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.g(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.g(z2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= ra3Var.d(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.h(x83Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.h(x83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            i3 |= ra3Var.h(x83Var3) ? 1048576 : 524288;
        }
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            iu4 iu4Var = iu4.b;
            lu4 lu4VarG = x79.g(s70Var.a(nt6.q(iu4Var, 3), ro3.c0));
            f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarG);
            qk1.h.getClass();
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(u64.M0);
            } else {
                ra3Var.n0();
            }
            t58.e(m7a.a0, ra3Var, f96VarA);
            t58.e(m7a.Z, ra3Var, qk5VarL);
            t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
            t58.d(ra3Var);
            t58.e(m7a.Y, ra3Var, lu4VarD);
            t2a.a(z, x79.f(iu4Var, 0.0f, 0.0f, 16.0f, 7), i29.c(1352617925, new kq0(4, x83Var), ra3Var), ra3Var, ((i3 >> 3) & 14) | 3456);
            t2a.a(z2, x79.f(new k74(1.0f, false), 0.0f, 0.0f, 16.0f, 7), i29.c(-1972638866, new t71(i, 1, x83Var2), ra3Var), ra3Var, ((i3 >> 6) & 14) | 3456);
            String strC = p6a.c(R.string.accessibility_save, ra3Var);
            boolean zF = ra3Var.f(strC);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                objO = new m5(strC, 13);
                ra3Var.k0(objO);
            }
            lu4 lu4VarB = pk6.b(iu4Var, false, (z83) objO);
            boolean z3 = (i3 & 3670016) == 1048576;
            Object objO2 = ra3Var.O();
            if (z3 || objO2 == obj) {
                objO2 = new xs1(8, x83Var3);
                ra3Var.k0(objO2);
            }
            cl8.a(lu4VarB, (x83) objO2, ra3Var, 0);
            ra3Var.p(true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: hu2
                @Override // defpackage.n93
                public final Object k(Object obj2, Object obj3) {
                    ((Integer) obj3).intValue();
                    mt9.e(s70Var, z, z2, i, x83Var, x83Var2, x83Var3, (ra3) obj2, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void f(int i, int i2, int i3, z83 z83Var, ra3 ra3Var, int i4) {
        rp1 rp1Var;
        ra3Var.c0(616417608);
        int i5 = i4 | (ra3Var.d(i) ? 4 : 2) | (ra3Var.d(i2) ? 32 : 16) | (ra3Var.d(i3) ? 256 : 128) | (ra3Var.h(z83Var) ? 2048 : 1024);
        int i6 = 1;
        if (ra3Var.R(i5 & 1, (i5 & 1171) != 1170)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                objO = j33.g(i, ra3Var);
            }
            fi5 fi5Var = (fi5) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = j33.h(i, ra3Var);
            }
            gi5 gi5Var = (gi5) objO2;
            Object objN = a5a.n(z83Var, ra3Var);
            Integer numValueOf = Integer.valueOf(i);
            boolean z = (i5 & 14) == 4;
            Object objO3 = ra3Var.O();
            rp1 rp1Var2 = null;
            if (z || objO3 == obj) {
                objO3 = new jn2(i, gi5Var, fi5Var, (rp1) null);
                ra3Var.k0(objO3);
            }
            f79.c((n93) objO3, ra3Var, numValueOf);
            boolean zF = ra3Var.f(objN);
            Object objO4 = ra3Var.O();
            if (zF || objO4 == obj) {
                objO4 = new cz1(fi5Var, gi5Var, objN, rp1Var2, 9);
                rp1Var = null;
                ra3Var.k0(objO4);
            } else {
                rp1Var = null;
            }
            mm7 mm7Var = mm7.a;
            f79.c((n93) objO4, ra3Var, mm7Var);
            dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            boolean zH = ra3Var.h(dt7Var);
            Object objO5 = ra3Var.O();
            if (zH || objO5 == obj) {
                objO5 = new gj(fi5Var, dt7Var, rp1Var, i6);
                ra3Var.k0(objO5);
            }
            f79.c((n93) objO5, ra3Var, mm7Var);
            int iJ = j(fi5Var.i());
            float f2 = iJ;
            float f3 = i2;
            String str = iJ + "%";
            Object objO6 = ra3Var.O();
            if (objO6 == obj) {
                objO6 = new bj(fi5Var, 1);
                ra3Var.k0(objO6);
            }
            e0a.d(null, i3, f2, f3, 5.0f, 100.0f, 5.0f, str, (z83) objO6, ra3Var, ((i5 >> 3) & 112) | 100663296, 1);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new at1(i, i2, i3, z83Var, i4);
        }
    }

    public static final void g(nv2 nv2Var, av2 av2Var, ra3 ra3Var, int i) {
        ra3Var.c0(1057883517);
        int i2 = (ra3Var.f(nv2Var) ? 4 : 2) | i | (ra3Var.h(av2Var) ? 32 : 16);
        boolean z = true;
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            rv2 rv2Var = nv2Var.b;
            if (rv2Var == rv2.g0) {
                ra3Var.a0(-1062039006);
                aaa.d(0, ra3Var);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1061974619);
                ra3Var.p(false);
            }
            rv2 rv2Var2 = rv2.W;
            lo8 lo8Var = wk1.a;
            if (rv2Var == rv2Var2) {
                ra3Var.a0(-1061914200);
                int i3 = i2 & 112;
                boolean z2 = i3 == 32 || ra3Var.h(av2Var);
                Object objO = ra3Var.O();
                if (z2 || objO == lo8Var) {
                    objO = new eu2(av2Var, 5);
                    ra3Var.k0(objO);
                }
                x83 x83Var = (x83) objO;
                boolean z3 = nv2Var.q;
                boolean z4 = i3 == 32 || ra3Var.h(av2Var);
                Object objO2 = ra3Var.O();
                if (z4 || objO2 == lo8Var) {
                    objO2 = new fu2(av2Var, 9);
                    ra3Var.k0(objO2);
                }
                k58.e(R.string.events_other, x83Var, qz8.k(new tm7(R.string.events_show_headphones_battery_title, R.string.events_show_headphones_battery_description, (z83) objO2, z3, false)), ra3Var, 512);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1061455803);
                ra3Var.p(false);
            }
            rv2 rv2Var3 = rv2.X;
            rv2 rv2Var4 = rv2.z0;
            if (rv2Var == rv2Var3 || rv2Var == rv2Var4) {
                ra3Var.a0(-1061356696);
                int i4 = nv2Var.r;
                int iB = hu9.b(rv2Var);
                int i5 = rv2Var == rv2Var4 ? R.string.events_battery_charged_level : R.string.edit_capsule_warning_percent;
                if ((i2 & 112) != 32 && !ra3Var.h(av2Var)) {
                    z = false;
                }
                Object objO3 = ra3Var.O();
                if (z || objO3 == lo8Var) {
                    objO3 = new fu2(av2Var, 10);
                    ra3Var.k0(objO3);
                }
                f(i4, iB, i5, (z83) objO3, ra3Var, 0);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-1061052059);
                ra3Var.p(false);
            }
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new yn2(i, nv2Var, av2Var, 8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x0101  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:57:0x010c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0118  */
    /* JADX WARN: Code duplicated, block: B:64:0x0144  */
    /* JADX WARN: Code duplicated, block: B:65:0x0146  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:82:0x01de  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0219  */
    /* JADX WARN: Code duplicated, block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(final boolean z, final boolean z2, final long j, final long j2, int i, final z83 z83Var, ra3 ra3Var, final int i2, final int i3) {
        int i4;
        int i5;
        int i6;
        boolean z3;
        final int i7;
        m16 m16VarT;
        boolean z4;
        int i8;
        char c2;
        char c3;
        boolean z5;
        Object objO;
        boolean z6;
        boolean z7;
        Object objO2;
        boolean z8;
        Object objO3;
        ra3 ra3Var2 = ra3Var;
        z83Var.getClass();
        ra3Var2.c0(1235233197);
        int i9 = i2 | (ra3Var2.g(z) ? 4 : 2) | (ra3Var2.g(z2) ? 32 : 16) | (ra3Var2.e(j2) ? 2048 : 1024);
        if ((i3 & 16) == 0) {
            i4 = i;
            int i10 = ra3Var2.d(i4) ? 16384 : 8192;
            int i11 = i9 | i10;
            if (ra3Var2.h(z83Var)) {
                i5 = 131072;
            } else {
                i5 = ShadeBlockUserService.DISABLE_EXPAND;
            }
            i6 = i11 | i5;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (ra3Var2.R(i6 & 1, z3)) {
                ra3Var2.W();
                if ((i2 & 1) == 0 && !ra3Var2.A()) {
                    ra3Var2.U();
                    if ((i3 & 16) != 0) {
                        i6 &= -57345;
                    }
                } else if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    i4 = R.string.color_source_icon;
                }
                ra3Var2.q();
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
                if (z != z2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                i8 = 458752 & i6;
                if (i8 == 131072) {
                    c2 = true;
                } else {
                    c2 = false;
                }
                if ((i6 & 112) == 32) {
                    c3 = true;
                } else {
                    c3 = false;
                }
                z5 = c3 | c2;
                objO = ra3Var2.O();
                lo8 lo8Var = wk1.a;
                if (z5 || objO == lo8Var) {
                    objO = new ia1(1, z83Var, z2);
                    ra3Var2.k0(objO);
                }
                wf7.a(lu4VarM, R.string.color_source, hi0.q(z4, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
                if ((i6 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = ((((57344 & i6) ^ 24576) <= 16384 && ra3Var2.d(i4)) || (i6 & 24576) == 16384) | z6;
                objO2 = ra3Var2.O();
                if (z7 || objO2 == lo8Var) {
                    Integer numValueOf = Integer.valueOf(i4);
                    ef1 ef1Var = new ef1(j);
                    r67 r67Var = r67.U;
                    objO2 = qz8.l(new p67(null, numValueOf, null, r67Var, ef1Var, null, null, 229), new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_custom), null, r67Var, new ef1(j2), null, null, 485));
                    ra3Var2.k0(objO2);
                }
                List list = (List) objO2;
                lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
                int i12 = st6.a;
                lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
                int i13 = !z ? 1 : 0;
                ra4 ra4VarC = s7a.c(1, ra3Var2, false);
                z8 = i8 == 131072;
                objO3 = ra3Var2.O();
                if (z8 || objO3 == lo8Var) {
                    objO3 = new u4(25, z83Var);
                    ra3Var2.k0(objO3);
                }
                gt9.b(lu4VarE, list, i13, ra4VarC, false, false, false, (z83) objO3, ra3Var, 0, 112);
                ra3Var2 = ra3Var;
                ra3Var2.p(true);
            } else {
                ra3Var2.U();
            }
            i7 = i4;
            m16VarT = ra3Var2.t();
            if (m16VarT != null) {
                m16VarT.d = new n93(z, z2, j, j2, i7, z83Var, i2, i3) { // from class: mu2
                    public final /* synthetic */ boolean U;
                    public final /* synthetic */ boolean V;
                    public final /* synthetic */ long W;
                    public final /* synthetic */ long X;
                    public final /* synthetic */ int Y;
                    public final /* synthetic */ z83 Z;
                    public final /* synthetic */ int a0;

                    {
                        this.a0 = i3;
                    }

                    @Override // defpackage.n93
                    public final Object k(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iJ = hv9.j(385);
                        mt9.h(this.U, this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ, this.a0);
                        return mm7.a;
                    }
                };
            }
        }
        i4 = i;
        int i14 = i9 | i10;
        if (ra3Var2.h(z83Var)) {
            i5 = 131072;
        } else {
            i5 = ShadeBlockUserService.DISABLE_EXPAND;
        }
        i6 = i14 | i5;
        if ((74899 & i6) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (ra3Var2.R(i6 & 1, z3)) {
            ra3Var2.W();
            if ((i2 & 1) == 0) {
                if ((i3 & 16) != 0) {
                    i6 &= -57345;
                    i4 = R.string.color_source_icon;
                }
            } else if ((i3 & 16) != 0) {
                i6 &= -57345;
                i4 = R.string.color_source_icon;
            }
            ra3Var2.q();
            iu4 iu4Var2 = iu4.b;
            lu4 lu4VarP2 = nt6.p(nt6.c(iu4Var2, 1.0f), 3);
            hh1 hh1VarA2 = gh1.a(i18.c, ro3.h0, ra3Var2, 0);
            int iHashCode2 = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL2 = ra3Var2.l();
            lu4 lu4VarD2 = x29.d(ra3Var2, lu4VarP2);
            qk1.h.getClass();
            ra3Var2.e0();
            if (ra3Var2.S) {
                ra3Var2.k(u64.M0);
            } else {
                ra3Var2.n0();
            }
            t58.e(m7a.a0, ra3Var2, hh1VarA2);
            t58.e(m7a.Z, ra3Var2, qk5VarL2);
            t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode2));
            t58.d(ra3Var2);
            t58.e(m7a.Y, ra3Var2, lu4VarD2);
            lu4 lu4VarM2 = ze9.m(iu4Var2, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            if (z != z2) {
                z4 = true;
            } else {
                z4 = false;
            }
            i8 = 458752 & i6;
            if (i8 == 131072) {
                c2 = true;
            } else {
                c2 = false;
            }
            if ((i6 & 112) == 32) {
                c3 = true;
            } else {
                c3 = false;
            }
            z5 = c3 | c2;
            objO = ra3Var2.O();
            lo8 lo8Var2 = wk1.a;
            if (z5) {
                objO = new ia1(1, z83Var, z2);
                ra3Var2.k0(objO);
            } else {
                objO = new ia1(1, z83Var, z2);
                ra3Var2.k0(objO);
            }
            wf7.a(lu4VarM2, R.string.color_source, hi0.q(z4, R.string.edit_screen_btn_reset, (x83) objO, false), null, null, ra3Var2, 0, 24);
            if ((i6 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = ((((57344 & i6) ^ 24576) <= 16384 && ra3Var2.d(i4)) || (i6 & 24576) == 16384) | z6;
            objO2 = ra3Var2.O();
            if (z7) {
                Integer numValueOf2 = Integer.valueOf(i4);
                ef1 ef1Var2 = new ef1(j);
                r67 r67Var2 = r67.U;
                objO2 = qz8.l(new p67(null, numValueOf2, null, r67Var2, ef1Var2, null, null, 229), new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_custom), null, r67Var2, new ef1(j2), null, null, 485));
                ra3Var2.k0(objO2);
            } else {
                Integer numValueOf3 = Integer.valueOf(i4);
                ef1 ef1Var3 = new ef1(j);
                r67 r67Var3 = r67.U;
                objO2 = qz8.l(new p67(null, numValueOf3, null, r67Var3, ef1Var3, null, null, 229), new p67(null, Integer.valueOf(R.string.capsule_entry_animation_color_source_custom), null, r67Var3, new ef1(j2), null, null, 485));
                ra3Var2.k0(objO2);
            }
            List list2 = (List) objO2;
            lu4 lu4VarC2 = nt6.c(ze9.l(iu4Var2, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i15 = st6.a;
            lu4 lu4VarE2 = nt6.e(lu4VarC2, 56.0f);
            int i16 = !z ? 1 : 0;
            ra4 ra4VarC2 = s7a.c(1, ra3Var2, false);
            if (i8 == 131072) {
            }
            objO3 = ra3Var2.O();
            if (z8) {
                objO3 = new u4(25, z83Var);
                ra3Var2.k0(objO3);
            } else {
                objO3 = new u4(25, z83Var);
                ra3Var2.k0(objO3);
            }
            gt9.b(lu4VarE2, list2, i16, ra4VarC2, false, false, false, (z83) objO3, ra3Var, 0, 112);
            ra3Var2 = ra3Var;
            ra3Var2.p(true);
        } else {
            ra3Var2.U();
        }
        i7 = i4;
        m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new n93(z, z2, j, j2, i7, z83Var, i2, i3) { // from class: mu2
                public final /* synthetic */ boolean U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ long W;
                public final /* synthetic */ long X;
                public final /* synthetic */ int Y;
                public final /* synthetic */ z83 Z;
                public final /* synthetic */ int a0;

                {
                    this.a0 = i3;
                }

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(385);
                    mt9.h(this.U, this.V, this.W, this.X, this.Y, this.Z, (ra3) obj, iJ, this.a0);
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 i() {
        kt3 kt3Var = f;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.QrCodeScanner", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(9.5f, 6.5f);
        bj5Var.o(3.0f);
        bj5Var.g(-3.0f);
        bj5Var.o(-3.0f);
        bj5Var.f(9.5f);
        bj5Var.j(11.0f, 5.0f);
        bj5Var.f(5.0f);
        bj5Var.o(6.0f);
        bj5Var.g(6.0f);
        bj5Var.n(5.0f);
        hi0.z(bj5Var, 11.0f, 5.0f, 9.5f, 14.5f);
        bj5Var.o(3.0f);
        bj5Var.g(-3.0f);
        bj5Var.o(-3.0f);
        bj5Var.f(9.5f);
        bj5Var.j(11.0f, 13.0f);
        bj5Var.f(5.0f);
        bj5Var.o(6.0f);
        bj5Var.g(6.0f);
        bj5Var.n(13.0f);
        bj5Var.h(11.0f, 13.0f);
        bj5Var.c();
        bj5Var.j(17.5f, 6.5f);
        bj5Var.o(3.0f);
        bj5Var.g(-3.0f);
        bj5Var.o(-3.0f);
        bj5Var.f(17.5f);
        bj5Var.j(19.0f, 5.0f);
        bj5Var.g(-6.0f);
        bj5Var.o(6.0f);
        bj5Var.g(6.0f);
        bj5Var.n(5.0f);
        hi0.z(bj5Var, 19.0f, 5.0f, 13.0f, 13.0f);
        bj5Var.g(1.5f);
        bj5Var.o(1.5f);
        bj5Var.f(13.0f);
        bj5Var.n(13.0f);
        bj5Var.c();
        bj5Var.j(14.5f, 14.5f);
        bj5Var.f(16.0f);
        bj5Var.n(16.0f);
        kq5.v(bj5Var, -1.5f, 14.5f, 16.0f, 13.0f);
        bj5Var.g(1.5f);
        bj5Var.o(1.5f);
        bj5Var.f(16.0f);
        bj5Var.n(13.0f);
        bj5Var.c();
        hi0.B(bj5Var, 13.0f, 16.0f, 1.5f, 1.5f);
        bj5Var.f(13.0f);
        bj5Var.n(16.0f);
        bj5Var.c();
        bj5Var.j(14.5f, 17.5f);
        bj5Var.f(16.0f);
        bj5Var.n(19.0f);
        bj5Var.g(-1.5f);
        bj5Var.n(17.5f);
        bj5Var.c();
        hi0.B(bj5Var, 16.0f, 16.0f, 1.5f, 1.5f);
        bj5Var.f(16.0f);
        bj5Var.n(16.0f);
        bj5Var.c();
        bj5Var.j(17.5f, 14.5f);
        bj5Var.f(19.0f);
        bj5Var.n(16.0f);
        bj5Var.g(-1.5f);
        bj5Var.n(14.5f);
        bj5Var.c();
        bj5Var.j(17.5f, 17.5f);
        bj5Var.f(19.0f);
        bj5Var.n(19.0f);
        kq5.v(bj5Var, -1.5f, 17.5f, 21.0f, 7.0f);
        bj5Var.h(21.0f, 7.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5Var.n(4.0f);
        bj5Var.g(-2.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5Var.g(3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5Var.o(3.0f);
        bj5Var.d(22.0f, 6.55f, 21.55f, 7.0f, 21.0f, 7.0f);
        kq5.u(bj5Var, 22.0f, 21.0f, -3.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(0.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(2.0f);
        bj5Var.g(-2.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(3.0f);
        bj5Var.d(21.55f, 22.0f, 22.0f, 21.55f, 22.0f, 21.0f);
        hi0.t(bj5Var, 3.0f, 22.0f, 3.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.f(4.0f);
        bj5Var.o(-2.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.g(0.0f);
        bj5Var.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5Var.o(3.0f);
        bj5Var.d(2.0f, 21.55f, 2.45f, 22.0f, 3.0f, 22.0f);
        kq5.u(bj5Var, 2.0f, 3.0f, 3.0f);
        bj5Var.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5Var.g(0.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.n(4.0f);
        bj5Var.g(2.0f);
        bj5Var.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5Var.o(0.0f);
        bj5Var.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5Var.f(3.0f);
        bj5Var.d(2.45f, 2.0f, 2.0f, 2.45f, 2.0f, 3.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        f = kt3VarB;
        return kt3VarB;
    }

    public static final int j(float f2) {
        return xu9.c(ln4.i(f2 / 5.0f) * 5, 5, 100);
    }
}
