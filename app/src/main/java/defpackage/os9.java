package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class os9 {
    public static final Object a = new Object();

    public static final void a(final a01 a01Var, final a01 a01Var2, final ht0 ht0Var, final float f, final ye yeVar, final qq qqVar, final Long l, final String str, zg5 zg5Var, ra3 ra3Var, final int i, final int i2) {
        int i3;
        final zg5 zg5Var2;
        zg5 zg5Var3 = zg5Var;
        ht0Var.getClass();
        ra3Var.c0(-764411730);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? ra3Var.f(a01Var) : ra3Var.h(a01Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? ra3Var.f(a01Var2) : ra3Var.h(a01Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (32768 & i) == 0 ? ra3Var.f(yeVar) : ra3Var.h(yeVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= (262144 & i) == 0 ? ra3Var.f(qqVar) : ra3Var.h(qqVar) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i3 |= ra3Var.f(l) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= ra3Var.f(str) ? 8388608 : 4194304;
        }
        int i4 = i2 & 256;
        int i5 = 100663296;
        if (i4 != 0) {
            i3 |= i5;
        } else if ((100663296 & i) == 0) {
            i5 = (134217728 & i) == 0 ? ra3Var.f(zg5Var3) : ra3Var.h(zg5Var3) ? 67108864 : 33554432;
            i3 |= i5;
        }
        int i6 = i3;
        if (ra3Var.R(i6 & 1, (38347923 & i6) != 38347922)) {
            if (i4 != 0) {
                zg5Var3 = null;
            }
            final boolean z = a01Var2.a == iu0.G0;
            final zg5 zg5Var4 = zg5Var3;
            zg5Var2 = zg5Var4;
            r19.a(ht0Var, a01Var.e, a01Var2.e, i29.c(-449271267, new n93() { // from class: jw5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        a01 a01Var3 = a01Var;
                        iu0 iu0Var = a01Var3.a;
                        iu0 iu0Var2 = iu0.U;
                        ht0 ht0Var2 = ht0Var;
                        if (iu0Var != iu0Var2) {
                            ra3Var2.a0(-1121887671);
                            us9.a(f, a01Var3, ht0Var2, true, ra3Var2, 3072, 0);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(2042023475);
                            qq qqVar2 = qqVar;
                            if ((qqVar2 != null ? qqVar2.c : null) != null) {
                                ra3Var2.a0(2042025457);
                                y48.c(qqVar2.c, ht0Var2.e, a01Var3, ra3Var2, 0);
                                ra3Var2.p(false);
                            } else if (qqVar2 != null) {
                                ra3Var2.a0(2042029186);
                                y48.b(qqVar2.b, ht0Var2.e, a01Var3, ra3Var2, 0);
                                ra3Var2.p(false);
                            } else {
                                ra3Var2.a0(2042032083);
                                x89.a(ht0Var2.e, a01Var3, Integer.valueOf(R.drawable.ic_android_mini_24), null, ra3Var2, 0, 8);
                                ra3Var2.p(false);
                            }
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), i29.c(-843675106, new n93() { // from class: kw5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    zg5 zg5Var5;
                    ra3 ra3Var2 = (ra3) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                        boolean z2 = z;
                        float f2 = f;
                        Long l2 = l;
                        ht0 ht0Var2 = ht0Var;
                        a01 a01Var3 = a01Var2;
                        lo8 lo8Var = wk1.a;
                        if (z2) {
                            ra3Var2.a0(223723409);
                            ye yeVar2 = yeVar;
                            if (yeVar2 == null) {
                                ra3Var2.a0(223824840);
                                ra3Var2.p(false);
                                zg5Var5 = null;
                            } else {
                                ra3Var2.a0(223824841);
                                boolean zF = ra3Var2.f(yeVar2);
                                Object objO = ra3Var2.O();
                                if (zF || objO == lo8Var) {
                                    objO = new m40(y48.o(yeVar2));
                                    ra3Var2.k0(objO);
                                }
                                zg5Var5 = (m40) objO;
                                ra3Var2.p(false);
                            }
                            if (zg5Var5 == null) {
                                ra3Var2.a0(223932969);
                                qq qqVar2 = qqVar;
                                ye yeVar3 = qqVar2 != null ? qqVar2.c : null;
                                if (yeVar3 == null) {
                                    ra3Var2.a0(223932968);
                                    ra3Var2.p(false);
                                    zg5Var5 = null;
                                } else {
                                    ra3Var2.a0(223932969);
                                    boolean zF2 = ra3Var2.f(yeVar3);
                                    Object objO2 = ra3Var2.O();
                                    if (zF2 || objO2 == lo8Var) {
                                        objO2 = new m40(y48.o(yeVar3));
                                        ra3Var2.k0(objO2);
                                    }
                                    zg5Var5 = (m40) objO2;
                                    ra3Var2.p(false);
                                }
                            } else {
                                ra3Var2.a0(977051218);
                            }
                            ra3Var2.p(false);
                            if (zg5Var5 == null) {
                                zg5Var5 = zg5Var4;
                            }
                            int i7 = ln4.i(100.0f * f2);
                            String strM = taa.m(i7);
                            boolean zF3 = ra3Var2.f(l2 != null ? Long.valueOf(l2.longValue() / 1000) : null);
                            String str2 = str;
                            boolean zF4 = zF3 | ra3Var2.f(str2) | ra3Var2.f(strM);
                            Object objO3 = ra3Var2.O();
                            if (zF4 || objO3 == lo8Var) {
                                if (l2 != null) {
                                    strM = po8.f(l2.longValue());
                                } else if (str2 != null && !r27.G(str2)) {
                                    strM = str2;
                                }
                                ra3Var2.k0(strM);
                                objO3 = strM;
                            }
                            String str3 = (String) objO3;
                            boolean zG = ra3Var2.g(zg5Var5 != null) | ra3Var2.f(l2) | ra3Var2.f(str2) | ra3Var2.d(i7);
                            Object objO4 = ra3Var2.O();
                            if (zG || objO4 == lo8Var) {
                                objO4 = taa.e(zg5Var5 != null, l2, str2, i7);
                                ra3Var2.k0(objO4);
                            }
                            f9a.c(ht0Var2, false, a01Var3, str3, (String) objO4, null, null, zg5Var5, false, ra3Var2, 16777264, 352);
                            ra3Var2.p(false);
                        } else if (l2 != null && a01Var3.a == iu0.F0) {
                            ra3Var2.a0(977093302);
                            boolean zE = ra3Var2.e(l2.longValue() / 1000);
                            Object objO5 = ra3Var2.O();
                            if (zE || objO5 == lo8Var) {
                                objO5 = po8.f(l2.longValue());
                                ra3Var2.k0(objO5);
                            }
                            String str4 = (String) objO5;
                            boolean zE2 = ra3Var2.e(l2.longValue() / 1000);
                            Object objO6 = ra3Var2.O();
                            if (zE2 || objO6 == lo8Var) {
                                objO6 = taa.n(po8.f(l2.longValue()));
                                ra3Var2.k0(objO6);
                            }
                            f9a.c(ht0Var2, false, a01Var3, str4, (String) objO6, null, null, null, false, ra3Var2, 48, 480);
                            ra3Var2.p(false);
                        } else if (l2 != null) {
                            ra3Var2.a0(225367587);
                            s69.b(os9.h(l2.longValue(), ra3Var2), ht0Var2.f, a01Var3, null, ra3Var2, 0, 8);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(977106996);
                            us9.a(f2, a01Var3, ht0Var2, false, ra3Var2, 0, 8);
                            ra3Var2.p(false);
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 27648 | ((i6 >> 6) & 14));
        } else {
            ra3Var.U();
            zg5Var2 = zg5Var3;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: lw5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    os9.a(a01Var, a01Var2, ht0Var, f, yeVar, qqVar, l, str, zg5Var2, (ra3) obj, hv9.j(i | 1), i2);
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(fr0 fr0Var, ht0 ht0Var, ra3 ra3Var, int i) {
        int i2;
        fr0Var.getClass();
        ht0Var.getClass();
        ra3Var.c0(-1380866005);
        int i3 = 4;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ra3Var.f(fr0Var) : ra3Var.h(fr0Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(ht0Var) : ra3Var.h(ht0Var) ? 32 : 16;
        }
        if (ra3Var.R(i2 & 1, (i2 & 19) != 18)) {
            qx0 qx0Var = (qx0) ra3Var.j(xq7.b);
            boolean zD = j89.d(ra3Var);
            Context context = (Context) ra3Var.j(id.b);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            int i4 = i2;
            a01 a01VarB = fr0Var.b(context, zD, pg1Var);
            a01 a01VarC = fr0Var.c(context, zD, pg1Var);
            mw5 mw5Var = (mw5) ms9.j(a5a.c(qx0Var.D, ra3Var).getValue(), ra3Var);
            a(a01VarB, a01VarC, ht0Var, mw5Var != null ? mw5Var.l : 0.0f, mw5Var != null ? mw5Var.j : null, mw5Var != null ? mw5Var.p : null, mw5Var != null ? mw5Var.i : null, mw5Var != null ? mw5Var.h : null, null, ra3Var, (i4 << 3) & 896, 256);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new cd1(fr0Var, ht0Var, i, i3);
        }
    }

    public static final void c(int i, int i2) {
        if (i < 0 || i >= i2) {
            ev2.j(kq5.k(i, i2, "index (", ") is out of bound of [0, ", ")"));
        }
    }

    public static final boolean d(xz6 xz6Var, int i, s0 s0Var, boolean z) {
        boolean z2;
        synchronized (a) {
            try {
                int i2 = xz6Var.d;
                if (i2 == i) {
                    xz6Var.c = s0Var;
                    z2 = true;
                    if (z) {
                        xz6Var.e++;
                    }
                    xz6Var.d = i2 + 1;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public static final xz6 e(tw6 tw6Var) {
        xz6 xz6Var = tw6Var.U;
        xz6Var.getClass();
        return (xz6) iw6.t(xz6Var, tw6Var);
    }

    public static final int f(tw6 tw6Var) {
        xz6 xz6Var = tw6Var.U;
        xz6Var.getClass();
        return ((xz6) iw6.h(xz6Var)).e;
    }

    public static final boolean g(tw6 tw6Var, z83 z83Var) {
        int i;
        s0 s0Var;
        Object objN;
        dw6 dw6VarJ;
        boolean zD;
        do {
            synchronized (a) {
                xz6 xz6Var = tw6Var.U;
                xz6Var.getClass();
                xz6 xz6Var2 = (xz6) iw6.h(xz6Var);
                i = xz6Var2.d;
                s0Var = xz6Var2.c;
            }
            s0Var.getClass();
            cl5 cl5VarI = s0Var.i();
            objN = z83Var.n(cl5VarI);
            s0 s0VarE = cl5VarI.e();
            if (oz3.d(s0VarE, s0Var)) {
                break;
            }
            xz6 xz6Var3 = tw6Var.U;
            xz6Var3.getClass();
            synchronized (iw6.c) {
                dw6VarJ = iw6.j();
                zD = d((xz6) iw6.w(xz6Var3, tw6Var, dw6VarJ), i, s0VarE, true);
            }
            iw6.n(dw6VarJ, tw6Var);
        } while (!zD);
        return ((Boolean) objN).booleanValue();
    }

    public static final v85 h(long j, ra3 ra3Var) {
        boolean zE = ra3Var.e(j);
        Object objO = ra3Var.O();
        if (zE || objO == wk1.a) {
            objO = ow9.b(j, d.V);
            ra3Var.k0(objO);
        }
        return (v85) objO;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009c  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final cs2 i(cs2 cs2Var, ct3 ct3Var, sd5 sd5Var, sv4 sv4Var, sp1 sp1Var) {
        is2 is2Var;
        List list;
        int i;
        boolean z;
        Bitmap bitmapB;
        int size;
        Bitmap bitmap;
        sv4 sv4Var2;
        cs2 cs2Var2 = cs2Var;
        ct3 ct3Var2 = ct3Var;
        sd5 sd5Var2 = sd5Var;
        if (sp1Var instanceof is2) {
            is2Var = (is2) sp1Var;
            int i2 = is2Var.f0;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                is2Var.f0 = i2 - Integer.MIN_VALUE;
            } else {
                is2Var = new is2(sp1Var);
            }
        } else {
            is2Var = new is2(sp1Var);
        }
        Object obj = is2Var.e0;
        int i3 = is2Var.f0;
        if (i3 == 0) {
            fy9.e(obj);
            list = (List) gx9.b(ct3Var2, et3.a);
            if (list.isEmpty()) {
                return cs2Var2;
            }
            lr3 lr3Var = cs2Var2.a;
            boolean z2 = lr3Var instanceof j40;
            if (!z2 && !((Boolean) gx9.b(ct3Var2, et3.d)).booleanValue()) {
                return cs2Var2;
            }
            i = 0;
            if (z2) {
                Bitmap bitmap2 = ((j40) lr3Var).a;
                Bitmap.Config config = bitmap2.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (bt.g(ar7.a, config)) {
                    bitmapB = bitmap2;
                } else {
                    Drawable drawableD = j5a.d(lr3Var, sd5Var2.a.getResources());
                    Bitmap.Config config2 = (Bitmap.Config) gx9.c(sd5Var2, ft3.b);
                    gt6 gt6Var = sd5Var2.b;
                    kb6 kb6Var = sd5Var2.c;
                    gt6 gt6Var2 = (gt6) gx9.c(sd5Var2, et3.b);
                    if (sd5Var2.d == rr5.V) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bitmapB = jf9.b(drawableD, config2, gt6Var, kb6Var, gt6Var2, z);
                }
            } else {
                Drawable drawableD2 = j5a.d(lr3Var, sd5Var2.a.getResources());
                Bitmap.Config config3 = (Bitmap.Config) gx9.c(sd5Var2, ft3.b);
                gt6 gt6Var3 = sd5Var2.b;
                kb6 kb6Var2 = sd5Var2.c;
                gt6 gt6Var4 = (gt6) gx9.c(sd5Var2, et3.b);
                if (sd5Var2.d == rr5.V) {
                    z = true;
                } else {
                    z = false;
                }
                bitmapB = jf9.b(drawableD2, config3, gt6Var3, kb6Var2, gt6Var4, z);
            }
            sv4Var.getClass();
            size = list.size();
            bitmap = bitmapB;
            sv4Var2 = sv4Var;
        } else {
            if (i3 != 1) {
                ev2.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i4 = is2Var.d0;
            int i5 = is2Var.c0;
            List list2 = is2Var.b0;
            sv4Var2 = is2Var.a0;
            sd5 sd5Var3 = is2Var.Z;
            ct3 ct3Var3 = is2Var.Y;
            cs2 cs2Var3 = is2Var.X;
            fy9.e(obj);
            xq1 xq1Var = is2Var.V;
            xq1Var.getClass();
            u6a.c(xq1Var);
            size = i4;
            cs2Var2 = cs2Var3;
            bitmap = (Bitmap) obj;
            list = list2;
            sd5Var2 = sd5Var3;
            i = i5 + 1;
            ct3Var2 = ct3Var3;
        }
        if (i >= size) {
            sv4Var2.getClass();
            return new cs2(new j40(bitmap), cs2Var2.b, cs2Var2.c, cs2Var2.d);
        }
        if (list.get(i) != null) {
            e83.s();
            return null;
        }
        gt6 gt6Var5 = sd5Var2.b;
        is2Var.X = cs2Var2;
        is2Var.Y = ct3Var2;
        is2Var.Z = sd5Var2;
        is2Var.a0 = sv4Var2;
        is2Var.b0 = list;
        is2Var.c0 = i;
        is2Var.d0 = size;
        is2Var.f0 = 1;
        throw null;
    }
}
