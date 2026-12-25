package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.PowerManager;
import android.view.WindowManager;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w48 {
    public static kt3 a;

    public static final void a(k81 k81Var, gp0 gp0Var, gp0 gp0Var2, final boolean z, final pg1 pg1Var, final int i, final boolean z2, final boolean z3, ra3 ra3Var, final int i2) {
        k81 k81Var2;
        gp0 gp0Var3;
        gp0 gp0Var4;
        ra3 ra3Var2;
        int i3;
        tm7 tm7Var;
        boolean z4;
        tm7 tm7Var2;
        ra3Var.c0(-642346376);
        int i4 = i2 | (ra3Var.h(k81Var) ? 32 : 16) | (ra3Var.f(gp0Var) ? 256 : 128) | (ra3Var.f(gp0Var2) ? 2048 : 1024) | (ra3Var.g(z) ? 16384 : 8192) | (ra3Var.f(pg1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.d(i) ? 1048576 : 524288) | (ra3Var.g(z3) ? 67108864 : 33554432);
        if (ra3Var.R(i4 & 1, (i4 & 38347923) != 38347922)) {
            int i5 = i4 >> 6;
            b(k81Var, lp0.U, z, pg1Var, i, R.string.capsule_color, R.string.change_island_color_transparency_title, gp0Var.a, gp0Var.b, gp0Var2.a, gp0Var.c, gp0Var2.c, null, false, ra3Var, (i5 & 57344) | (i5 & 896) | 56 | ((i4 >> 3) & 14) | (i5 & 7168), 12288);
            gp0Var3 = gp0Var;
            k81Var2 = k81Var;
            ra3Var2 = ra3Var;
            boolean z5 = gp0Var3.o;
            gp0Var4 = gp0Var2;
            boolean z6 = gp0Var4.o;
            int i6 = i4 & 112;
            boolean z7 = i6 == 32 || ra3Var2.h(k81Var2);
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (z7 || objO == lo8Var) {
                i3 = 1;
                objO = new m71(k81Var2, i3);
                ra3Var2.k0(objO);
            } else {
                i3 = 1;
            }
            tm7 tm7Var3 = new tm7(R.string.card_color_shadow, -1, (z83) objO, z5, z6);
            boolean z8 = gp0Var3.q;
            boolean z9 = gp0Var4.q;
            int i7 = (i6 == 32 || ra3Var2.h(k81Var2)) ? i3 : 0;
            Object objO2 = ra3Var2.O();
            int i8 = 2;
            if (i7 != 0 || objO2 == lo8Var) {
                objO2 = new m71(k81Var2, i8);
                ra3Var2.k0(objO2);
            }
            tm7 tm7Var4 = new tm7(R.string.card_color_gradient, -1, (z83) objO2, z8, z9);
            boolean z10 = gp0Var3.n;
            boolean z11 = gp0Var4.n;
            int i9 = (i6 == 32 || ra3Var2.h(k81Var2)) ? i3 : 0;
            Object objO3 = ra3Var2.O();
            int i10 = 3;
            if (i9 != 0 || objO3 == lo8Var) {
                objO3 = new m71(k81Var2, i10);
                ra3Var2.k0(objO3);
            }
            tm7 tm7Var5 = new tm7(R.string.card_color_soft_light, -1, (z83) objO3, z10, z11);
            boolean z12 = gp0Var3.p;
            boolean z13 = gp0Var4.p;
            int i11 = (i6 == 32 || ra3Var2.h(k81Var2)) ? i3 : 0;
            Object objO4 = ra3Var2.O();
            if (i11 != 0 || objO4 == lo8Var) {
                objO4 = new m71(k81Var2, 4);
                ra3Var2.k0(objO4);
            }
            tm7 tm7Var6 = new tm7(R.string.card_color_bouncy, -1, (z83) objO4, z12, z13);
            if (z2) {
                ra3Var2.a0(1180479327);
                int i12 = (i6 == 32 || ra3Var2.h(k81Var2)) ? i3 : 0;
                Object objO5 = ra3Var2.O();
                if (i12 != 0 || objO5 == lo8Var) {
                    objO5 = new m71(k81Var2, 5);
                    ra3Var2.k0(objO5);
                }
                tm7Var = tm7Var4;
                tm7Var2 = new tm7(R.string.blur_screen, -1, (z83) objO5, z3, false);
                z4 = false;
                ra3Var2.p(false);
            } else {
                tm7Var = tm7Var4;
                z4 = false;
                ra3Var2.a0(-2059679963);
                ra3Var2.p(false);
                tm7Var2 = null;
            }
            List listW = bt.w(new tm7[]{tm7Var3, tm7Var, tm7Var5, tm7Var6, tm7Var2});
            boolean z14 = (i6 == 32 || ra3Var2.h(k81Var2)) ? true : z4;
            Object objO6 = ra3Var2.O();
            if (z14 || objO6 == lo8Var) {
                objO6 = new l71(k81Var2, 2);
                ra3Var2.k0(objO6);
            }
            k58.e(R.string.card_color_effects_title, (x83) objO6, listW, ra3Var2, 512);
            boolean z15 = (gp0Var3.a == gp0Var4.a && gp0Var3.b == gp0Var4.b && gp0Var3.c == gp0Var4.c && gp0Var3.o == gp0Var4.o && gp0Var3.q == gp0Var4.q && gp0Var3.n == gp0Var4.n && gp0Var3.p == gp0Var4.p && gp0Var3.r == gp0Var4.r && !z3) ? z4 : true;
            boolean z16 = (i6 == 32 || ra3Var2.h(k81Var2)) ? true : z4;
            Object objO7 = ra3Var2.O();
            if (z16 || objO7 == lo8Var) {
                objO7 = new l71(k81Var2, 3);
                ra3Var2.k0(objO7);
            }
            d(R.string.card_color_reset_background, z15, (x83) objO7, ra3Var2, 6);
        } else {
            k81Var2 = k81Var;
            gp0Var3 = gp0Var;
            gp0Var4 = gp0Var2;
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final k81 k81Var3 = k81Var2;
            final gp0 gp0Var5 = gp0Var3;
            final gp0 gp0Var6 = gp0Var4;
            m16VarT.d = new n93(gp0Var5, gp0Var6, z, pg1Var, i, z2, z3, i2) { // from class: p71
                public final /* synthetic */ gp0 V;
                public final /* synthetic */ gp0 W;
                public final /* synthetic */ boolean X;
                public final /* synthetic */ pg1 Y;
                public final /* synthetic */ int Z;
                public final /* synthetic */ boolean a0;
                public final /* synthetic */ boolean b0;

                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(12582983);
                    w48.a(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, (ra3) obj, iJ);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(k81 k81Var, final lp0 lp0Var, final boolean z, final pg1 pg1Var, final int i, final int i2, final int i3, final long j, final boolean z2, final long j2, final float f, final float f2, lu4 lu4Var, boolean z3, ra3 ra3Var, final int i4, final int i5) {
        int i6;
        int i7;
        int i8;
        boolean z4;
        int i9;
        final k81 k81Var2;
        lp0 lp0Var2;
        ra3 ra3Var2;
        final lu4 lu4Var2;
        ra3Var.c0(-819752070);
        if ((i4 & 6) == 0) {
            i6 = ((i4 & 8) == 0 ? ra3Var.f(k81Var) : ra3Var.h(k81Var) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= ra3Var.d(lp0Var.ordinal()) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i6 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i6 |= (i4 & 4096) == 0 ? ra3Var.f(pg1Var) : ra3Var.h(pg1Var) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i7 = i;
            i6 |= ra3Var.d(i7) ? 16384 : 8192;
        } else {
            i7 = i;
        }
        if ((196608 & i4) == 0) {
            i8 = i2;
            i6 |= ra3Var.d(i8) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        } else {
            i8 = i2;
        }
        if ((1572864 & i4) == 0) {
            i6 |= ra3Var.d(i3) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i6 |= ra3Var.e(j) ? 8388608 : 4194304;
        }
        if ((i4 & 100663296) == 0) {
            i6 |= ra3Var.g(z2) ? 67108864 : 33554432;
        }
        if ((i4 & 805306368) == 0) {
            i6 |= ra3Var.e(j2) ? 536870912 : 268435456;
        }
        int i10 = i6;
        int i11 = (ra3Var.c(f) ? 4 : 2) | (ra3Var.c(f2) ? 32 : 16);
        int i12 = i11 | 384;
        int i13 = i5 & 8192;
        if (i13 != 0) {
            i9 = i11 | 3456;
            z4 = z3;
        } else {
            z4 = z3;
            i9 = i12 | (ra3Var.g(z4) ? 2048 : 1024);
        }
        if (ra3Var.R(i10 & 1, ((i10 & 306783379) == 306783378 && (i9 & 1171) == 1170) ? false : true)) {
            boolean z5 = i13 != 0 ? true : z4;
            int i14 = i9 >> 6;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var, 0);
            int i15 = i9;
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
            k81Var2 = k81Var;
            final int i16 = i7;
            final int i17 = i8;
            ra3Var2 = ra3Var;
            boolean z6 = z5;
            o58.a(ih1.a, z6, null, i29.c(-1615764864, new o93() { // from class: r71
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var3 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((nl) obj).getClass();
                    if (ra3Var3.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        k81 k81Var3 = k81Var2;
                        boolean zH = ra3Var3.h(k81Var3);
                        lp0 lp0Var3 = lp0Var;
                        boolean zD = zH | ra3Var3.d(lp0Var3.ordinal());
                        Object objO = ra3Var3.O();
                        lo8 lo8Var = wk1.a;
                        if (zD || objO == lo8Var) {
                            objO = new vo0(13, k81Var3, lp0Var3);
                            ra3Var3.k0(objO);
                        }
                        n93 n93Var = (n93) objO;
                        boolean zH2 = ra3Var3.h(k81Var3);
                        Object objO2 = ra3Var3.O();
                        if (zH2 || objO2 == lo8Var) {
                            objO2 = new l71(k81Var3, 6);
                            ra3Var3.k0(objO2);
                        }
                        x83 x83Var = (x83) objO2;
                        boolean zH3 = ra3Var3.h(k81Var3);
                        Object objO3 = ra3Var3.O();
                        if (zH3 || objO3 == lo8Var) {
                            objO3 = new m71(k81Var3, 9);
                            ra3Var3.k0(objO3);
                        }
                        z83 z83Var = (z83) objO3;
                        boolean zH4 = ra3Var3.h(k81Var3) | ra3Var3.d(lp0Var3.ordinal());
                        Object objO4 = ra3Var3.O();
                        if (zH4 || objO4 == lo8Var) {
                            objO4 = new up0(11, k81Var3, lp0Var3);
                            ra3Var3.k0(objO4);
                        }
                        s58.a(i16, i17, z, pg1Var, j, z2, j2, n93Var, x83Var, z83Var, (x83) objO4, ra3Var3, 6);
                    } else {
                        ra3Var3.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var2, 3078 | (i14 & 112));
            z4 = z6;
            boolean z7 = ((i10 & 14) == 4 || ((i10 & 8) != 0 && ra3Var2.h(k81Var2))) | ((i10 & 112) == 32);
            Object objO = ra3Var2.O();
            if (z7 || objO == wk1.a) {
                lp0Var2 = lp0Var;
                objO = new s61(3, k81Var2, lp0Var2);
                ra3Var2.k0(objO);
            } else {
                lp0Var2 = lp0Var;
            }
            x48.a(f, i3, f2, (z83) objO, ra3Var2, (i15 & 14) | ((i10 >> 15) & 112) | ((i15 << 3) & 896));
            ra3Var2.p(true);
            lu4Var2 = iu4Var;
        } else {
            k81Var2 = k81Var;
            lp0Var2 = lp0Var;
            ra3Var2 = ra3Var;
            ra3Var2.U();
            lu4Var2 = lu4Var;
        }
        final boolean z8 = z4;
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            final lp0 lp0Var3 = lp0Var2;
            final k81 k81Var3 = k81Var2;
            m16VarT.d = new n93() { // from class: s71
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iJ = hv9.j(i4 | 1);
                    w48.b(k81Var3, lp0Var3, z, pg1Var, i, i2, i3, j, z2, j2, f, f2, lu4Var2, z8, (ra3) obj, iJ, i5);
                    return mm7.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0110  */
    public static final void c(k81 k81Var, final q05 q05Var, ra3 ra3Var, int i) {
        final k81 k81Var2;
        k81 k81Var3;
        int i2;
        int i3;
        boolean z;
        ra3Var.c0(-1779657100);
        int i4 = i | 2 | (ra3Var.h(q05Var) ? 32 : 16);
        if (ra3Var.R(i4 & 1, (i4 & 19) != 18)) {
            ra3Var.W();
            if ((i & 1) == 0 || ra3Var.A()) {
                ju7 ju7VarA = if4.a(ra3Var);
                if (ju7VarA == null) {
                    ev2.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                } else {
                    k81Var3 = (k81) fz8.c(m26.a(k81.class), ju7VarA, o3a.c(iz8.d(ju7VarA), ra3Var), iz8.c(ju7VarA), ra3Var);
                    i2 = i4 & (-15);
                }
            } else {
                ra3Var.U();
                i2 = i4 & (-15);
                k81Var3 = k81Var;
            }
            ra3Var.q();
            Boolean bool = (Boolean) ra3Var.j(xq7.g);
            final boolean zBooleanValue = bool.booleanValue();
            if (!k81Var3.m) {
                k81Var3.m = true;
                tz6 tz6Var = k81Var3.h;
                tz6Var.getClass();
                tz6Var.l(null, bool);
            }
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = a5a.k(0);
                ra3Var.k0(objO);
            }
            final oy4 oy4Var = (oy4) objO;
            final oy4 oy4VarC = a5a.c(k81Var3.k, ra3Var);
            final oy4 oy4VarC2 = a5a.c(k81Var3.i, ra3Var);
            final oy4 oy4VarC3 = a5a.c(k81Var3.j, ra3Var);
            final oy4 oy4VarC4 = a5a.c(k81Var3.l, ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                context.getClass();
                SharedPreferences sharedPreferences = context.getSharedPreferences("supported_features", 0);
                WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
                if (windowManager != null) {
                    i3 = i2;
                    if (windowManager.isCrossWindowBlurEnabled()) {
                        if (!sharedPreferences.getBoolean("window_blur_seen", false)) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.getClass();
                            editorEdit.putBoolean("window_blur_seen", true);
                            editorEdit.apply();
                        }
                    }
                    z = true;
                    objO2 = Boolean.valueOf(z);
                    ra3Var.k0(objO2);
                } else {
                    i3 = i2;
                }
                if (sharedPreferences.getBoolean("window_blur_seen", false)) {
                    z = true;
                } else {
                    PowerManager powerManager = (PowerManager) context.getSystemService(PowerManager.class);
                    if (powerManager != null) {
                        z = true;
                        if (!powerManager.isPowerSaveMode()) {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                objO2 = Boolean.valueOf(z);
                ra3Var.k0(objO2);
            } else {
                i3 = i2;
            }
            final boolean zBooleanValue2 = ((Boolean) objO2).booleanValue();
            Object[] objArr = new Object[0];
            Object objO3 = ra3Var.O();
            if (objO3 == lo8Var) {
                objO3 = new e4(29);
                ra3Var.k0(objO3);
            }
            final gi5 gi5Var = (gi5) iw9.c(objArr, (x83) objO3, ra3Var, 48);
            Object objO4 = ra3Var.O();
            if (objO4 == lo8Var) {
                objO4 = new v71(oy4Var, null, 0);
                ra3Var.k0(objO4);
            }
            f79.c((n93) objO4, ra3Var, mm7.a);
            boolean zH = ra3Var.h(q05Var) | ra3Var.h(k81Var3);
            Object objO5 = ra3Var.O();
            if (zH || objO5 == lo8Var) {
                objO5 = new up0(9, q05Var, k81Var3);
                ra3Var.k0(objO5);
            }
            xq7.c((x83) objO5, ra3Var, 0);
            xl4.b(k81Var3.g, q05Var, ra3Var, i3 & 112);
            k81Var2 = k81Var3;
            g69.b(i29.c(1888987436, new o93() { // from class: q71
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((ih1) obj).getClass();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 17) != 16)) {
                        xz2 xz2Var = nt6.c;
                        qz6 qz6Var = oy4VarC;
                        boolean z2 = qz6Var.getValue() != null;
                        q05 q05Var2 = q05Var;
                        qz6 qz6Var2 = oy4VarC3;
                        k81 k81Var4 = k81Var2;
                        gf5.e(xz2Var, z2, null, i29.c(2027538316, new e8(15, q05Var2, qz6Var2, k81Var4), ra3Var2), i29.c(1785841003, new u71(qz6Var, qz6Var2, oy4VarC2, gi5Var, k81Var4, oy4VarC4, zBooleanValue, oy4Var, zBooleanValue2, q05Var2), ra3Var2), ra3Var2, 27654, 4);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 6);
        } else {
            ra3Var.U();
            k81Var2 = k81Var;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new vo0(i, k81Var2, q05Var, 12);
        }
    }

    public static final void d(int i, boolean z, x83 x83Var, ra3 ra3Var, int i2) {
        ra3Var.c0(-787700967);
        int i3 = (ra3Var.d(i) ? 32 : 16) | i2 | (ra3Var.g(z) ? 256 : 128) | (ra3Var.h(x83Var) ? 2048 : 1024);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (i3 & 1171) != 1170)) {
            o58.a(ih1.a, z, null, i29.c(-632268195, new t71(i, i4, x83Var), ra3Var), ra3Var, 3078 | ((i3 >> 3) & 112));
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new ky(i, i2, 1, x83Var, z);
        }
    }

    public static final void e(int i, z83 z83Var, ra3 ra3Var, int i2) {
        ra3Var.c0(-1291347946);
        int i3 = (ra3Var.d(i) ? 4 : 2) | i2 | (ra3Var.h(z83Var) ? 32 : 16);
        if (ra3Var.R(i3 & 1, (i3 & 19) != 18)) {
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (objO == obj) {
                Integer numValueOf = Integer.valueOf(R.drawable.ic_player_main_settings_2);
                Integer numValueOf2 = Integer.valueOf(R.drawable.ic_player_main_settings_selected);
                r67 r67Var = r67.V;
                objO = qz8.l(new p67(numValueOf, null, null, r67Var, null, numValueOf2, null, 470), new p67(Integer.valueOf(R.drawable.ic_capsule_outline_tab), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_capsule_outline_tab_selected), null, 470), new p67(Integer.valueOf(R.drawable.ic_capsule_ripple_tab), null, null, r67Var, null, Integer.valueOf(R.drawable.ic_capsule_ripple_tab_selected), null, 470));
                ra3Var.k0(objO);
            }
            List list = (List) objO;
            List listL = qz8.l(p6a.c(R.string.card_color_tab_background, ra3Var), p6a.c(R.string.card_color_outline, ra3Var), p6a.c(R.string.card_color_ripple_title, ra3Var));
            String str = (String) ((i < 0 || i >= listL.size()) ? "" : listL.get(i));
            lu4 lu4VarC = nt6.c(ze9.l(iu4.b, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 56.0f);
            boolean zF = ra3Var.f(str);
            Object objO2 = ra3Var.O();
            if (zF || objO2 == obj) {
                objO2 = new m5(str, 7);
                ra3Var.k0(objO2);
            }
            lu4 lu4VarB = pk6.b(lu4VarE, false, (z83) objO2);
            ra4 ra4Var = new ra4(null, null, null, null, null, new ch2(8.0f), null, false, 447);
            boolean z = (i3 & 112) == 32;
            Object objO3 = ra3Var.O();
            if (z || objO3 == obj) {
                objO3 = new u4(15, z83Var);
                ra3Var.k0(objO3);
            }
            gt9.b(lu4VarB, list, i, ra4Var, false, false, false, (z83) objO3, ra3Var, (i3 << 6) & 896, 112);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new y21(i, i2, 2, z83Var);
        }
    }

    public static final void f(q05 q05Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        q05Var.getClass();
        ra3Var.c0(1456234697);
        int i2 = (ra3Var.h(q05Var) ? 4 : 2) | i;
        byte b = 0;
        if (ra3Var.R(i2 & 1, (i2 & 3) != 2)) {
            boolean zH = ra3Var.h(q05Var);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new u5(q05Var, 27);
                ra3Var.k0(objO);
            }
            ra3Var2 = ra3Var;
            gb9.a((x83) objO, 0.0f, false, i29.c(1986269214, new hn(q05Var, 5, b), ra3Var), ra3Var2, 3072, 6);
        } else {
            ra3Var2 = ra3Var;
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new hn(q05Var, i);
        }
    }

    public static final void g(k81 k81Var, gp0 gp0Var, gp0 gp0Var2, boolean z, pg1 pg1Var, int i, ra3 ra3Var, int i2) {
        k81 k81Var2;
        gp0 gp0Var3;
        gp0 gp0Var4;
        ra3Var.c0(1380918872);
        int i3 = i2 | (ra3Var.h(k81Var) ? 32 : 16) | (ra3Var.f(gp0Var) ? 256 : 128) | (ra3Var.f(gp0Var2) ? 2048 : 1024) | (ra3Var.g(z) ? 16384 : 8192) | (ra3Var.f(pg1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.d(i) ? 1048576 : 524288);
        int i4 = 0;
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            int i5 = i3 & 112;
            boolean z2 = i5 == 32 || ra3Var.h(k81Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new l71(k81Var, 0);
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean z3 = gp0Var.d;
            boolean z4 = gp0Var2.d;
            boolean z5 = i5 == 32 || ra3Var.h(k81Var);
            Object objO2 = ra3Var.O();
            if (z5 || objO2 == lo8Var) {
                objO2 = new m71(k81Var, i4);
                ra3Var.k0(objO2);
            }
            k58.e(R.string.card_color_outline, x83Var, qz8.k(new tm7(R.string.card_color_outline_show, -1, (z83) objO2, z3, z4)), ra3Var, 512);
            gp0Var3 = gp0Var;
            gp0Var4 = gp0Var2;
            k81Var2 = k81Var;
            o58.a(ih1.a, gp0Var.d, null, i29.c(766377116, new n71(gp0Var, gp0Var2, k81Var, z, pg1Var, i, 0), ra3Var), ra3Var, 3078);
            boolean z6 = (gp0Var3.d == gp0Var4.d && gp0Var3.e == gp0Var4.e && gp0Var3.f == gp0Var4.f && gp0Var3.g == gp0Var4.g && gp0Var3.h == gp0Var4.h) ? false : true;
            i4 = (i5 == 32 || ra3Var.h(k81Var2)) ? 1 : 0;
            Object objO3 = ra3Var.O();
            if (i4 != 0 || objO3 == lo8Var) {
                objO3 = new l71(k81Var2, 1);
                ra3Var.k0(objO3);
            }
            d(R.string.card_color_reset_outline, z6, (x83) objO3, ra3Var, 6);
        } else {
            k81Var2 = k81Var;
            gp0Var3 = gp0Var;
            gp0Var4 = gp0Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new o71(k81Var2, gp0Var3, gp0Var4, z, pg1Var, i, i2, 0);
        }
    }

    public static final void h(w76 w76Var, w76 w76Var2, z83 z83Var, ra3 ra3Var, int i) {
        ra3 ra3Var2;
        ra3 ra3Var3 = ra3Var;
        ra3Var3.c0(50619187);
        int i2 = i | (ra3Var3.d(w76Var.ordinal()) ? 32 : 16) | (ra3Var3.d(w76Var2.ordinal()) ? 256 : 128) | (ra3Var3.h(z83Var) ? 2048 : 1024);
        if (ra3Var3.R(i2 & 1, (i2 & 1171) != 1170)) {
            Object objO = ra3Var3.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                pd4 pd4VarG = qz8.g();
                Integer numValueOf = Integer.valueOf(R.drawable.ic_ripple_sparkles);
                Integer numValueOf2 = Integer.valueOf(R.string.card_color_ripple_sparkles);
                r67 r67Var = r67.U;
                pd4VarG.add(new ch5(w76.V, new p67(numValueOf, numValueOf2, null, r67Var, null, null, null, 500)));
                if (Build.VERSION.SDK_INT >= 33) {
                    pd4VarG.add(new ch5(w76.Y, new p67(Integer.valueOf(R.drawable.ic_ripple_distortion), Integer.valueOf(R.string.card_color_ripple_distortion), null, r67Var, null, null, null, 500)));
                }
                pd4VarG.add(new ch5(w76.U, new p67(Integer.valueOf(R.drawable.ic_ripple_gradient), Integer.valueOf(R.string.card_color_ripple_gradient), null, r67Var, null, null, null, 500)));
                pd4VarG.add(new ch5(w76.W, new p67(Integer.valueOf(R.drawable.ic_ripple_ring), Integer.valueOf(R.string.card_color_ripple_ring), null, r67Var, null, null, null, 500)));
                pd4VarG.add(new ch5(w76.X, new p67(Integer.valueOf(R.drawable.ic_ripple_prism), Integer.valueOf(R.string.card_color_ripple_prism), null, r67Var, null, null, null, 500)));
                objO = qz8.f(pd4VarG);
                ra3Var3.k0(objO);
            }
            List list = (List) objO;
            boolean zF = ra3Var3.f(list);
            Object objO2 = ra3Var3.O();
            Object obj = objO2;
            if (zF || objO2 == lo8Var) {
                ArrayList arrayList = new ArrayList(ye1.r(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((w76) ((ch5) it.next()).U);
                }
                ra3Var3.k0(arrayList);
                obj = arrayList;
            }
            List list2 = (List) obj;
            boolean zF2 = ra3Var3.f(list);
            Object objO3 = ra3Var3.O();
            Object obj2 = objO3;
            if (zF2 || objO3 == lo8Var) {
                ArrayList arrayList2 = new ArrayList(ye1.r(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((p67) ((ch5) it2.next()).V);
                }
                ra3Var3.k0(arrayList2);
                obj2 = arrayList2;
            }
            List list3 = (List) obj2;
            hh1 hh1VarA = gh1.a(i18.c, ro3.h0, ra3Var3, 0);
            int iHashCode = Long.hashCode(ra3Var3.T);
            qk5 qk5VarL = ra3Var3.l();
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD = x29.d(ra3Var3, iu4Var);
            qk1.h.getClass();
            ra3Var3.e0();
            if (ra3Var3.S) {
                ra3Var3.k(u64.M0);
            } else {
                ra3Var3.n0();
            }
            t58.e(m7a.a0, ra3Var3, hh1VarA);
            t58.e(m7a.Z, ra3Var3, qk5VarL);
            t58.e(m7a.b0, ra3Var3, Integer.valueOf(iHashCode));
            t58.d(ra3Var3);
            t58.e(m7a.Y, ra3Var3, lu4VarD);
            lu4 lu4VarM = ze9.m(iu4Var, 0.0f, 22.0f, 0.0f, 0.0f, 13);
            boolean z = w76Var != w76Var2;
            int i3 = i2 & 7168;
            boolean z2 = ((i2 & 896) == 256) | (i3 == 2048);
            Object objO4 = ra3Var3.O();
            if (z2 || objO4 == lo8Var) {
                objO4 = new up0(10, z83Var, w76Var2);
                ra3Var3.k0(objO4);
            }
            wf7.a(lu4VarM, R.string.card_color_ripple_style, hi0.q(z, R.string.edit_screen_btn_reset, (x83) objO4, false), null, null, ra3Var3, 0, 24);
            lu4 lu4VarC = nt6.c(ze9.l(iu4Var, 16.0f, 14.0f, 16.0f, 0.0f), 1.0f);
            int i4 = st6.a;
            lu4 lu4VarE = nt6.e(lu4VarC, 72.0f);
            int iIndexOf = list2.indexOf(w76Var);
            int i5 = iIndexOf < 0 ? 0 : iIndexOf;
            ra4 ra4VarC = s7a.c(0, ra3Var3, true);
            boolean zH = ra3Var3.h(list2) | (i3 == 2048);
            Object objO5 = ra3Var3.O();
            if (zH || objO5 == lo8Var) {
                objO5 = new or0(list2, z83Var, 2);
                ra3Var3.k0(objO5);
            }
            gt9.b(lu4VarE, list3, i5, ra4VarC, false, false, false, (z83) objO5, ra3Var, 0, 112);
            ra3 ra3Var4 = ra3Var;
            ra3Var4.p(true);
            ra3Var2 = ra3Var4;
        } else {
            ra3Var3.U();
            ra3Var2 = ra3Var3;
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new e8(i, 14, w76Var, w76Var2, z83Var);
        }
    }

    public static final void i(k81 k81Var, gp0 gp0Var, gp0 gp0Var2, boolean z, pg1 pg1Var, int i, ra3 ra3Var, int i2) {
        k81 k81Var2;
        gp0 gp0Var3;
        gp0 gp0Var4;
        ra3Var.c0(168279874);
        int i3 = i2 | (ra3Var.h(k81Var) ? 32 : 16) | (ra3Var.f(gp0Var) ? 256 : 128) | (ra3Var.f(gp0Var2) ? 2048 : 1024) | (ra3Var.g(z) ? 16384 : 8192) | (ra3Var.f(pg1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND) | (ra3Var.d(i) ? 1048576 : 524288);
        if (ra3Var.R(i3 & 1, (599187 & i3) != 599186)) {
            int i4 = i3 & 112;
            boolean z2 = i4 == 32 || ra3Var.h(k81Var);
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (z2 || objO == lo8Var) {
                objO = new l71(k81Var, 4);
                ra3Var.k0(objO);
            }
            x83 x83Var = (x83) objO;
            boolean z3 = gp0Var.i;
            boolean z4 = gp0Var2.i;
            boolean z5 = i4 == 32 || ra3Var.h(k81Var);
            Object objO2 = ra3Var.O();
            int i5 = 6;
            if (z5 || objO2 == lo8Var) {
                objO2 = new m71(k81Var, i5);
                ra3Var.k0(objO2);
            }
            k58.e(R.string.card_color_ripple_title, x83Var, qz8.k(new tm7(R.string.card_color_ripple, -1, (z83) objO2, z3, z4)), ra3Var, 512);
            gp0Var3 = gp0Var;
            gp0Var4 = gp0Var2;
            k81Var2 = k81Var;
            o58.a(ih1.a, gp0Var.i, null, i29.c(-267186050, new n71(gp0Var, gp0Var2, k81Var, z, pg1Var, i, 1), ra3Var), ra3Var, 3078);
            boolean z6 = (gp0Var3.i == gp0Var4.i && gp0Var3.m == gp0Var4.m && gp0Var3.j == gp0Var4.j && gp0Var3.k == gp0Var4.k && gp0Var3.l == gp0Var4.l) ? false : true;
            boolean z7 = i4 == 32 || ra3Var.h(k81Var2);
            Object objO3 = ra3Var.O();
            if (z7 || objO3 == lo8Var) {
                objO3 = new l71(k81Var2, 5);
                ra3Var.k0(objO3);
            }
            d(R.string.card_color_reset_ripple, z6, (x83) objO3, ra3Var, 6);
        } else {
            k81Var2 = k81Var;
            gp0Var3 = gp0Var;
            gp0Var4 = gp0Var2;
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new o71(k81Var2, gp0Var3, gp0Var4, z, pg1Var, i, i2, 1);
        }
    }

    public static lu4 j() {
        return new am4(1200, ab9.a, 30.0f);
    }

    public static final kt3 k() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.Tv", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(21.0f, 3.0f, 3.0f, 3.0f);
        bj5VarK.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        bj5VarK.o(12.0f);
        bj5VarK.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        bj5VarK.g(5.0f);
        bj5VarK.o(1.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-1.0f);
        bj5VarK.g(5.0f);
        bj5VarK.e(1.1f, 0.0f, 1.99f, -0.9f, 1.99f, -2.0f);
        bj5VarK.h(23.0f, 5.0f);
        bj5VarK.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        hi0.y(bj5VarK, 20.0f, 17.0f, 4.0f, 17.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        bj5VarK.h(3.0f, 6.0f);
        bj5VarK.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        bj5VarK.g(16.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
        bj5VarK.o(10.0f);
        bj5VarK.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }
}
