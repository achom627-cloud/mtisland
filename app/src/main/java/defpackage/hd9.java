package defpackage;

import android.graphics.Bitmap;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hd9 {
    public static kt3 a;

    public static final void a(final lu4 lu4Var, final boolean z, final float f, final k21 k21Var, final boolean z2, final long j, final Bitmap bitmap, final int i, ra3 ra3Var, final int i2) {
        int i3;
        final boolean z3;
        Bitmap bitmap2;
        int i4;
        lu4Var.getClass();
        k21Var.getClass();
        ra3Var.c0(1135834244);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            z3 = z;
            i3 |= ra3Var.g(z3) ? 32 : 16;
        } else {
            z3 = z;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.c(f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.g(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.e(j) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i2) == 0) {
            bitmap2 = bitmap;
            i3 |= ra3Var.h(bitmap2) ? 1048576 : 524288;
        } else {
            bitmap2 = bitmap;
        }
        if ((12582912 & i2) == 0) {
            i4 = i;
            i3 |= ra3Var.d(i4) ? 8388608 : 4194304;
        } else {
            i4 = i;
        }
        final int i5 = 0;
        final boolean z4 = true;
        if (ra3Var.R(i3 & 1, (4793491 & i3) != 4793490)) {
            float f2 = k21Var.o0;
            float f3 = k21Var.n0;
            float f4 = gn1.a;
            final float f5 = 16.0f * f2;
            if (ch2.a(f5, 0.0f) > 0) {
                ch2.a(f5, 0.0f);
            }
            lu4 lu4VarB = j89.b(lu4Var, new z83() { // from class: a50
                @Override // defpackage.z83
                public final Object n(Object obj) {
                    v66 v66Var = (v66) obj;
                    float fB = v66Var.n0.b() * f5;
                    float fB2 = v66Var.n0.b() * f5;
                    v66Var.k((fB <= 0.0f || fB2 <= 0.0f) ? null : new y40(fB, fB2, i5));
                    v66Var.u(ej9.a);
                    v66Var.i(z4);
                    return mm7.a;
                }
            });
            boolean zC = ra3Var.c(f3);
            Object objO = ra3Var.O();
            if (zC || objO == wk1.a) {
                objO = new r60(4, f3);
                ra3Var.k0(objO);
            }
            final Bitmap bitmap3 = bitmap2;
            final int i6 = i4;
            b7a.a(j89.b(lu4VarB, (z83) objO), null, i29.c(-1974147346, new o93() { // from class: vm5
                @Override // defpackage.o93
                public final Object h(Object obj, Object obj2, Object obj3) {
                    final u70 u70Var = (u70) obj;
                    ra3 ra3Var2 = (ra3) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    u70Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(u70Var) ? 4 : 2;
                    }
                    int i7 = 0;
                    int i8 = 1;
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        u70Var.c();
                        int iOrdinal = k21Var.e0.ordinal();
                        Bitmap bitmap4 = bitmap3;
                        boolean z5 = z3;
                        int i9 = i6;
                        boolean z6 = z2;
                        final long j2 = j;
                        final float f6 = f;
                        switch (iOrdinal) {
                            case 1:
                                ra3Var2.a0(-836251136);
                                x79.a(bitmap4, null, !z5, i9, i29.c(1578288801, new xm5(i7, j2, u70Var), ra3Var2), ra3Var2, 24576, 2);
                                ra3Var2.p(false);
                                break;
                            case 2:
                                ra3Var2.a0(-835296646);
                                final int i10 = 0;
                                x79.a(bitmap4, null, !z5, i9, i29.c(117354136, new o93() { // from class: ym5
                                    @Override // defpackage.o93
                                    public final Object h(Object obj4, Object obj5, Object obj6) {
                                        zg5 zg5VarB;
                                        zg5 zg5VarB2;
                                        int i11 = i10;
                                        mm7 mm7Var = mm7.a;
                                        t70 t70Var = t70.a;
                                        long j3 = j2;
                                        u70 u70Var2 = u70Var;
                                        switch (i11) {
                                            case 0:
                                                Bitmap bitmap5 = (Bitmap) obj4;
                                                ra3 ra3Var3 = (ra3) obj5;
                                                ((Integer) obj6).intValue();
                                                if (bitmap5 != null) {
                                                    ra3Var3.a0(1108177714);
                                                    zg5VarB = xq7.Q(bitmap5, ra3Var3);
                                                } else {
                                                    ra3Var3.a0(1108178756);
                                                    zg5VarB = r89.b(R.drawable.ic_cover_preview, ra3Var3, 0);
                                                }
                                                ra3Var3.p(false);
                                                lu4 lu4VarM = ze9.m(nt6.c, 0.0f, f6, 0.0f, 0.0f, 13);
                                                b30 b30Var = ro3.Z;
                                                u70Var2.getClass();
                                                e5a.b(zg5VarB, null, x79.e(t70Var.a(lu4VarM, b30Var), u70Var2.c() / 3.0f, 0.0f, 0.0f, ra3Var3, 14), null, yo1.a, 0.0f, bitmap5 == null ? new o40(5, j3) : null, ra3Var3, 24632, 40);
                                                break;
                                            default:
                                                Bitmap bitmap6 = (Bitmap) obj4;
                                                ra3 ra3Var4 = (ra3) obj5;
                                                ((Integer) obj6).intValue();
                                                if (bitmap6 != null) {
                                                    ra3Var4.a0(-1021756748);
                                                    zg5VarB2 = xq7.Q(bitmap6, ra3Var4);
                                                } else {
                                                    ra3Var4.a0(-1021755706);
                                                    zg5VarB2 = r89.b(R.drawable.ic_cover_preview, ra3Var4, 0);
                                                }
                                                ra3Var4.p(false);
                                                xz2 xz2Var = nt6.c;
                                                b30 b30Var2 = ro3.Z;
                                                u70Var2.getClass();
                                                lu4 lu4VarM2 = ze9.m(t70Var.a(xz2Var, b30Var2), 0.0f, f6, 0.0f, 0.0f, 13);
                                                lu4VarM2.getClass();
                                                e5a.b(zg5VarB2, null, d79.d(j89.b(lu4VarM2, new p75(22)), new r60(5, 0.75f)), null, yo1.a, 0.0f, bitmap6 == null ? new o40(5, j3) : null, ra3Var4, 24632, 40);
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                }, ra3Var2), ra3Var2, 24576, 2);
                                ra3Var2.p(false);
                                break;
                            case 3:
                                ra3Var2.a0(-834329198);
                                x79.a(bitmap4, null, !z5, i9, i29.c(-277049703, new xm5(i8, j2, u70Var), ra3Var2), ra3Var2, 24576, 2);
                                ra3Var2.p(false);
                                break;
                            case 4:
                                ra3Var2.a0(-833137775);
                                final int i11 = 1;
                                x79.a(bitmap4, null, !z5, i9, i29.c(-671453542, new o93() { // from class: ym5
                                    @Override // defpackage.o93
                                    public final Object h(Object obj4, Object obj5, Object obj6) {
                                        zg5 zg5VarB;
                                        zg5 zg5VarB2;
                                        int i12 = i11;
                                        mm7 mm7Var = mm7.a;
                                        t70 t70Var = t70.a;
                                        long j3 = j2;
                                        u70 u70Var2 = u70Var;
                                        switch (i12) {
                                            case 0:
                                                Bitmap bitmap5 = (Bitmap) obj4;
                                                ra3 ra3Var3 = (ra3) obj5;
                                                ((Integer) obj6).intValue();
                                                if (bitmap5 != null) {
                                                    ra3Var3.a0(1108177714);
                                                    zg5VarB = xq7.Q(bitmap5, ra3Var3);
                                                } else {
                                                    ra3Var3.a0(1108178756);
                                                    zg5VarB = r89.b(R.drawable.ic_cover_preview, ra3Var3, 0);
                                                }
                                                ra3Var3.p(false);
                                                lu4 lu4VarM = ze9.m(nt6.c, 0.0f, f6, 0.0f, 0.0f, 13);
                                                b30 b30Var = ro3.Z;
                                                u70Var2.getClass();
                                                e5a.b(zg5VarB, null, x79.e(t70Var.a(lu4VarM, b30Var), u70Var2.c() / 3.0f, 0.0f, 0.0f, ra3Var3, 14), null, yo1.a, 0.0f, bitmap5 == null ? new o40(5, j3) : null, ra3Var3, 24632, 40);
                                                break;
                                            default:
                                                Bitmap bitmap6 = (Bitmap) obj4;
                                                ra3 ra3Var4 = (ra3) obj5;
                                                ((Integer) obj6).intValue();
                                                if (bitmap6 != null) {
                                                    ra3Var4.a0(-1021756748);
                                                    zg5VarB2 = xq7.Q(bitmap6, ra3Var4);
                                                } else {
                                                    ra3Var4.a0(-1021755706);
                                                    zg5VarB2 = r89.b(R.drawable.ic_cover_preview, ra3Var4, 0);
                                                }
                                                ra3Var4.p(false);
                                                xz2 xz2Var = nt6.c;
                                                b30 b30Var2 = ro3.Z;
                                                u70Var2.getClass();
                                                lu4 lu4VarM2 = ze9.m(t70Var.a(xz2Var, b30Var2), 0.0f, f6, 0.0f, 0.0f, 13);
                                                lu4VarM2.getClass();
                                                e5a.b(zg5VarB2, null, d79.d(j89.b(lu4VarM2, new p75(22)), new r60(5, 0.75f)), null, yo1.a, 0.0f, bitmap6 == null ? new o40(5, j3) : null, ra3Var4, 24632, 40);
                                                break;
                                        }
                                        return mm7Var;
                                    }
                                }, ra3Var2), ra3Var2, 24576, 2);
                                ra3Var2.p(false);
                                break;
                            case 5:
                                ra3Var2.a0(1220102015);
                                hu9.a(z6, t70.a.a(nt6.b(nt6.c(iu4.b, 1.0f), 1.0f), ro3.c0), j2, z5, ra3Var2, 0);
                                ra3Var2.p(false);
                                break;
                            case 6:
                                ra3Var2.a0(-831195780);
                                waa.a(z6, nt6.c, j2, z5, 0.0f, ra3Var2, 48);
                                ra3Var2.p(false);
                                break;
                            case 7:
                                ra3Var2.a0(-830898552);
                                xaa.b(z6, nt6.c, j2, z5, 0.0f, ra3Var2, 48);
                                ra3Var2.p(false);
                                break;
                            case 8:
                                ra3Var2.a0(-831912438);
                                pz5.a(z6, nt6.c, ef1.b(1.0f, j2), 2.3f, 0.45f, ra3Var2, 224304);
                                ra3Var2.p(false);
                                break;
                            default:
                                ra3Var2.a0(-830649870);
                                ra3Var2.p(false);
                                break;
                        }
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 3072, 6);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: wm5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    hd9.a(lu4Var, z, f, k21Var, z2, j, bitmap, i, (ra3) obj, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Outlined.DoNotDisturbOn", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5Var = new bj5(0);
        bj5Var.j(7.0f, 11.0f);
        bj5Var.o(2.0f);
        bj5Var.g(10.0f);
        bj5Var.o(-2.0f);
        bj5Var.f(7.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 2.0f);
        bj5Var.d(6.48f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
        bj5Var.m(4.48f, 10.0f, 10.0f, 10.0f);
        bj5Var.m(10.0f, -4.48f, 10.0f, -10.0f);
        bj5Var.l(17.52f, 2.0f, 12.0f, 2.0f);
        bj5Var.c();
        bj5Var.j(12.0f, 20.0f);
        bj5Var.e(-4.41f, 0.0f, -8.0f, -3.59f, -8.0f, -8.0f);
        bj5Var.m(3.59f, -8.0f, 8.0f, -8.0f);
        bj5Var.m(8.0f, 3.59f, 8.0f, 8.0f);
        bj5Var.l(16.41f, 20.0f, 12.0f, 20.0f);
        bj5Var.c();
        jt3.a(jt3Var, bj5Var.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static final lu4 c(lu4 lu4Var, z83 z83Var) {
        return lu4Var.c(new pb5(z83Var));
    }
}
