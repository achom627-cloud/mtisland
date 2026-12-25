package defpackage;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.Log;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class qi9 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: Code duplicated, block: B:185:0x0671  */
    /* JADX WARN: Code duplicated, block: B:186:0x067d  */
    /* JADX WARN: Code duplicated, block: B:189:0x068f  */
    /* JADX WARN: Code duplicated, block: B:192:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:194:0x06e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v19, types: [ra3] */
    /* JADX WARN: Type inference failed for: r11v2, types: [ra3] */
    /* JADX WARN: Type inference failed for: r11v21, types: [ra3] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r2v36, types: [boolean] */
    /* JADX WARN: Type inference failed for: r40v0 */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v31 */
    public static final void a(final boolean z, k21 k21Var, final mw5 mw5Var, final float f, final float f2, final z83 z83Var, final x83 x83Var, ra3 ra3Var, final int i) {
        int i2;
        ?? r11;
        float f3;
        qz6 qz6Var;
        e04 e04Var;
        final mw5 mw5Var2;
        xj1 xj1Var;
        qz6 qz6Var2;
        e04 e04Var2;
        b30 b30Var;
        float f4;
        iu4 iu4Var;
        final ?? r4;
        xj1 xj1Var2;
        e04 e04Var3;
        int i3;
        char c;
        ra3 ra3Var2;
        lo8 lo8Var;
        iu4 iu4Var2;
        Bitmap bitmap;
        boolean zF;
        Object objO;
        boolean z2;
        boolean z3;
        ?? r12;
        final int i4;
        final k21 k21Var2 = k21Var;
        b30 b30Var2 = ro3.V;
        k21Var2.getClass();
        int i5 = k21Var2.j0;
        long j = k21Var2.Q;
        er3 er3Var = k21Var2.M;
        mw5Var.getClass();
        List list = mw5Var.q;
        z83Var.getClass();
        x83Var.getClass();
        ra3Var.c0(1611547203);
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(k21Var2) : ra3Var.h(k21Var2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var.f(mw5Var) : ra3Var.h(mw5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.c(f) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.c(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(z83Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((i & 1572864) == 0) {
            i2 |= ra3Var.h(x83Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (i2 & 599187) != 599186)) {
            float f5 = st6.m;
            iu4 iu4Var3 = iu4.b;
            int i6 = i2;
            lu4 lu4VarC = nt6.c(ze9.m(nt6.p(nt6.f(iu4Var3, f + f5 + f2, Float.NaN), 3), 0.0f, f2, 0.0f, 0.0f, 13), 1.0f);
            z20 z20Var = ro3.h0;
            js jsVar = i18.c;
            hh1 hh1VarA = gh1.a(jsVar, z20Var, ra3Var, 0);
            z20 z20Var2 = z20Var;
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD = x29.d(ra3Var, lu4VarC);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            e04 e04Var4 = u64.M0;
            if (z4) {
                ra3Var.k(e04Var4);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var3 = m7a.a0;
            t58.e(xj1Var3, ra3Var, hh1VarA);
            xj1 xj1Var4 = m7a.Z;
            t58.e(xj1Var4, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var5 = m7a.b0;
            t58.e(xj1Var5, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var6 = m7a.Y;
            t58.e(xj1Var6, ra3Var, lu4VarD);
            final Context context = (Context) ra3Var.j(id.b);
            qz6 qz6VarB = wj.b(mw5Var.l, null, null, ra3Var, 0, 30);
            hf1 hf1VarD = ((pg1) ra3Var.j(xq7.a)).d(Long.valueOf(k21Var2.u));
            qz6 qz6VarB2 = at6.b(hf1VarD.c(z), null, null, ra3Var, 0, 14);
            qz6 qz6VarB3 = at6.b(hf1VarD.d(z), null, null, ra3Var, 0, 14);
            qz6 qz6VarB4 = at6.b(hf1VarD.b(z), null, null, ra3Var, 0, 14);
            ra3 ra3Var3 = ra3Var;
            bu1 bu1VarB = wd5.b(er3Var, ra3Var3, 0);
            bu1 bu1VarB2 = wd5.b(er3.Z, ra3Var3, 6);
            String str = mw5Var.f;
            if (r27.G(str)) {
                str = mw5Var.g;
            }
            float f6 = (!list.isEmpty() || str.length() > 0) ? f : 16.0f;
            if (list.isEmpty()) {
                f3 = str.length() > 0 ? f : 16.0f;
            } else {
                f3 = 0.0f;
            }
            h21 h21Var = k21Var2.b1;
            h21 h21Var2 = h21.W;
            g68 g68Var = ow5.U;
            lo8 lo8Var2 = wk1.a;
            if (h21Var == h21Var2) {
                ra3Var3.a0(696791123);
                String str2 = mw5Var.d;
                String str3 = mw5Var.e;
                Bitmap bitmap2 = mw5Var.k;
                er3 er3Var2 = k21Var2.M;
                g68Var.getClass();
                ow5 ow5VarG = g68.g(j);
                boolean zF2 = ra3Var3.f(qz6VarB);
                Object objO2 = ra3Var3.O();
                if (zF2 || objO2 == lo8Var2) {
                    objO2 = new fq0(qz6VarB, 22);
                    ra3Var3.k0(objO2);
                }
                x83 x83Var2 = (x83) objO2;
                boolean z5 = !mw5Var.m && mw5Var.l >= 0.0f;
                long j2 = ((ef1) qz6VarB2.getValue()).a;
                long jB = b(qz6VarB3);
                int i7 = k21Var2.j0;
                boolean z6 = z5;
                boolean zH = ((i6 & 896) == 256 || ((i6 & 512) != 0 && ra3Var3.h(mw5Var))) | ra3Var3.h(context) | ((i6 & 3670016) == 1048576);
                Object objO3 = ra3Var3.O();
                if (zH || objO3 == lo8Var2) {
                    i4 = 0;
                    objO3 = new x83() { // from class: cw5
                        @Override // defpackage.x83
                        public final Object c() throws PendingIntent.CanceledException {
                            int i8 = i4;
                            mm7 mm7Var = mm7.a;
                            x83 x83Var3 = x83Var;
                            Context context2 = context;
                            mw5 mw5Var3 = mw5Var;
                            switch (i8) {
                                case 0:
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        PendingIntent pendingIntent = mw5Var3.o;
                                        if (pendingIntent != null) {
                                            qi9.g(pendingIntent, context2);
                                        }
                                    } else {
                                        PendingIntent pendingIntent2 = mw5Var3.o;
                                        if (pendingIntent2 != null) {
                                            pendingIntent2.send();
                                        }
                                    }
                                    x83Var3.c();
                                    break;
                                default:
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        PendingIntent pendingIntent3 = mw5Var3.o;
                                        if (pendingIntent3 != null) {
                                            qi9.g(pendingIntent3, context2);
                                        }
                                    } else {
                                        PendingIntent pendingIntent4 = mw5Var3.o;
                                        if (pendingIntent4 != null) {
                                            pendingIntent4.send();
                                        }
                                    }
                                    x83Var3.c();
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var3.k0(objO3);
                } else {
                    i4 = 0;
                }
                ?? r2 = i4;
                qz6Var = qz6VarB4;
                r79.c(str2, str3, str, bitmap2, er3Var2, ow5VarG, x83Var2, z6, j2, jB, i7, f, (x83) objO3, i29.c(-807599364, new dw5(i4, mw5Var, qz6VarB4), ra3Var3), ra3Var3, 0, ((i6 >> 6) & 112) | 3072);
                ?? r13 = ra3Var3;
                if (list.isEmpty()) {
                    r13.a0(-2055672285);
                    h5a.b(r13, nt6.e(iu4Var3, f));
                } else {
                    r13.a0(698708969);
                }
                r13.p(r2);
                r13.p(r2);
                i3 = i6;
                mw5Var2 = mw5Var;
                c = 3;
                r12 = r13;
            } else {
                qz6Var = qz6VarB4;
                String str4 = str;
                ra3Var3.a0(-2055665826);
                lu4 lu4VarK = ze9.k(nt6.p(iu4Var3, 3), f, 0.0f, 2);
                f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var3, 0);
                int iHashCode2 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL2 = ra3Var3.l();
                lu4 lu4VarD2 = x29.d(ra3Var3, lu4VarK);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    e04Var = e04Var4;
                    ra3Var3.k(e04Var);
                } else {
                    e04Var = e04Var4;
                    ra3Var3.n0();
                }
                t58.e(xj1Var3, ra3Var3, f96VarA);
                t58.e(xj1Var4, ra3Var3, qk5VarL2);
                xj1 xj1Var7 = xj1Var5;
                hi0.r(iHashCode2, ra3Var3, xj1Var7, ra3Var3);
                xj1 xj1Var8 = xj1Var6;
                t58.e(xj1Var8, ra3Var3, lu4VarD2);
                er3 er3Var3 = er3.U;
                il3 il3Var = ej9.a;
                if (er3Var != er3Var3) {
                    ra3Var3.a0(1694823663);
                    iu4Var = iu4Var3;
                    f4 = f5;
                    lu4 lu4VarD3 = r48.d(s27.d(ln8.e(nt6.i(ze9.m(iu4Var3, 0.0f, 0.0f, 16.0f, 0.0f, 11), f5), bu1VarB), 1.6f, b(qz6VarB3), bu1VarB), ((ef1) qz6VarB3.getValue()).a, il3Var);
                    sn4 sn4VarD = o70.d(b30Var2, false);
                    int iHashCode3 = Long.hashCode(ra3Var3.T);
                    qk5 qk5VarL3 = ra3Var3.l();
                    lu4 lu4VarD4 = x29.d(ra3Var3, lu4VarD3);
                    ra3Var3.e0();
                    if (ra3Var3.S) {
                        ra3Var3.k(e04Var);
                    } else {
                        ra3Var3.n0();
                    }
                    t58.e(xj1Var3, ra3Var3, sn4VarD);
                    t58.e(xj1Var4, ra3Var3, qk5VarL3);
                    hi0.r(iHashCode3, ra3Var3, xj1Var7, ra3Var3);
                    t58.e(xj1Var8, ra3Var3, lu4VarD4);
                    mw5Var2 = mw5Var;
                    qq qqVar = mw5Var2.p;
                    ye yeVar = qqVar != null ? qqVar.b : null;
                    if (yeVar != null) {
                        ra3Var3.a0(230202492);
                        qz6Var2 = qz6VarB;
                        b30Var = b30Var2;
                        xj1Var = xj1Var4;
                        e04Var2 = e04Var;
                        xj1Var2 = xj1Var3;
                        e5a.b(new m40(yeVar), null, nt6.c, null, yo1.a, 0.0f, null, ra3Var3, 25016, 104);
                        z3 = false;
                        ra3Var3.p(false);
                    } else {
                        b30Var = b30Var2;
                        xj1Var = xj1Var4;
                        qz6Var2 = qz6VarB;
                        e04Var2 = e04Var;
                        z3 = false;
                        xj1Var2 = xj1Var3;
                        ra3Var3.a0(230531495);
                        uq3.b(r89.b(R.drawable.ic_android_mini_24, ra3Var3, 0), null, g0a.b(nt6.c, 0.8f, 0.8f), ((ef1) qz6Var.getValue()).a, ra3Var, 440, 0);
                        ra3Var3 = ra3Var;
                        ra3Var3.p(false);
                    }
                    r4 = 1;
                    ra3Var3.p(true);
                    ra3Var3.p(z3);
                } else {
                    mw5Var2 = mw5Var;
                    xj1Var8 = xj1Var8;
                    xj1Var7 = xj1Var7;
                    xj1Var = xj1Var4;
                    qz6Var2 = qz6VarB;
                    e04Var2 = e04Var;
                    b30Var = b30Var2;
                    f4 = f5;
                    z20Var2 = z20Var2;
                    iu4Var = iu4Var3;
                    r4 = 1;
                    il3Var = il3Var;
                    xj1Var2 = xj1Var3;
                    ra3Var3.a0(1001108033);
                    ra3Var3.p(false);
                }
                lu4 lu4VarP = nt6.p(new k74(1.0f, r4), 3);
                Object objO4 = ra3Var3.O();
                if (objO4 == lo8Var2) {
                    objO4 = hi0.e(ra3Var3);
                }
                nx4 nx4Var = (nx4) objO4;
                ?? r8 = (((i6 & 896) == 256 || ((i6 & 512) != 0 && ra3Var3.h(mw5Var2))) ? r4 : 0) | (ra3Var3.h(r7) ? 1 : 0) | ((i6 & 3670016) == 1048576 ? r4 : 0);
                Object objO5 = ra3Var3.O();
                if (r8 != 0 || objO5 == lo8Var2) {
                    objO5 = new x83() { // from class: cw5
                        @Override // defpackage.x83
                        public final Object c() throws PendingIntent.CanceledException {
                            int i8 = r4;
                            mm7 mm7Var = mm7.a;
                            x83 x83Var3 = x83Var;
                            Context context2 = context;
                            mw5 mw5Var3 = mw5Var2;
                            switch (i8) {
                                case 0:
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        PendingIntent pendingIntent = mw5Var3.o;
                                        if (pendingIntent != null) {
                                            qi9.g(pendingIntent, context2);
                                        }
                                    } else {
                                        PendingIntent pendingIntent2 = mw5Var3.o;
                                        if (pendingIntent2 != null) {
                                            pendingIntent2.send();
                                        }
                                    }
                                    x83Var3.c();
                                    break;
                                default:
                                    if (Build.VERSION.SDK_INT >= 34) {
                                        PendingIntent pendingIntent3 = mw5Var3.o;
                                        if (pendingIntent3 != null) {
                                            qi9.g(pendingIntent3, context2);
                                        }
                                    } else {
                                        PendingIntent pendingIntent4 = mw5Var3.o;
                                        if (pendingIntent4 != null) {
                                            pendingIntent4.send();
                                        }
                                    }
                                    x83Var3.c();
                                    break;
                            }
                            return mm7Var;
                        }
                    };
                    ra3Var3.k0(objO5);
                }
                lu4 lu4VarA = u58.a(lu4VarP, nx4Var, null, false, null, (x83) objO5, 28);
                hh1 hh1VarA2 = gh1.a(jsVar, z20Var2, ra3Var3, 0);
                int iHashCode4 = Long.hashCode(ra3Var3.T);
                qk5 qk5VarL4 = ra3Var3.l();
                lu4 lu4VarD5 = x29.d(ra3Var3, lu4VarA);
                ra3Var3.e0();
                if (ra3Var3.S) {
                    e04Var3 = e04Var2;
                    ra3Var3.k(e04Var3);
                } else {
                    e04Var3 = e04Var2;
                    ra3Var3.n0();
                }
                t58.e(xj1Var2, ra3Var3, hh1VarA2);
                t58.e(xj1Var, ra3Var3, qk5VarL4);
                hi0.r(iHashCode4, ra3Var3, xj1Var7, ra3Var3);
                t58.e(xj1Var8, ra3Var3, lu4VarD5);
                lu4 lu4VarC2 = nt6.c(nt6.p(iu4Var, 3), 1.0f);
                String str5 = mw5Var2.e;
                i07 i07Var = jn4.a;
                e04 e04Var5 = e04Var3;
                xj1 xj1Var9 = xj1Var2;
                il3 il3Var2 = il3Var;
                i3 = i6;
                xj1 xj1Var10 = xj1Var8;
                xj1 xj1Var11 = xj1Var7;
                c = 3;
                nc7.b(str5, lu4VarC2, ((ef1) qz6VarB2.getValue()).a, null, 0L, null, null, 0L, null, 0L, 2, false, 3, 0, ze9.n(((hn4) ra3Var3.j(i07Var)).b.j, i5), ra3Var, 48, 24960, 110584);
                ra3 ra3Var4 = ra3Var;
                if (str4.length() > 0) {
                    ra3Var4.a0(-465645229);
                    nc7.b(str4, nt6.c(nt6.p(ze9.m(iu4Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), 3), 1.0f), b(qz6VarB3), null, 0L, n63.a0, null, 0L, null, 0L, 2, false, 3, 0, ze9.n(((hn4) ra3Var4.j(i07Var)).b.h, i5), ra3Var, 1572864, 24960, 110520);
                    ra3 ra3Var5 = ra3Var;
                    ra3Var5.p(false);
                    ra3Var2 = ra3Var5;
                } else {
                    ra3Var4.a0(-465081525);
                    ra3Var4.p(false);
                    ra3Var2 = ra3Var4;
                }
                g68Var.getClass();
                ow5 ow5VarG2 = g68.g(j);
                qz6 qz6Var3 = qz6Var2;
                boolean zF3 = ra3Var2.f(qz6Var3);
                Object objO6 = ra3Var2.O();
                if (zF3) {
                    lo8Var = lo8Var2;
                } else {
                    lo8Var = lo8Var2;
                    if (objO6 == lo8Var) {
                    }
                    iu4Var2 = iu4Var;
                    ss9.a(ow5VarG2, (x83) objO6, ((ef1) qz6VarB2.getValue()).a, b(qz6VarB3), nt6.e(nt6.c(ze9.m(iu4Var2, 0.0f, f6, 0.0f, f3, 5), 1.0f), 10.0f), ra3Var2, 0);
                    ra3Var2.p(true);
                    bitmap = mw5Var2.k;
                    if (bitmap == null) {
                        ra3Var2.a0(1003557218);
                        z2 = false;
                        ra3Var2.p(false);
                    } else {
                        ra3Var2.a0(1003557219);
                        zF = ra3Var2.f(bitmap);
                        objO = ra3Var2.O();
                        if (zF || objO == lo8Var) {
                            objO = new ye(bitmap);
                            ra3Var2.k0(objO);
                        }
                        ye yeVar2 = (ye) objO;
                        lu4 lu4VarD6 = r48.d(ln8.e(nt6.i(ze9.m(iu4Var2, 16.0f, 0.0f, 0.0f, 0.0f, 14), f4), bu1VarB2), ((ef1) qz6VarB3.getValue()).a, il3Var2);
                        sn4 sn4VarD2 = o70.d(b30Var, false);
                        int iHashCode5 = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL5 = ra3Var2.l();
                        lu4 lu4VarD7 = x29.d(ra3Var2, lu4VarD6);
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(e04Var5);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(xj1Var9, ra3Var2, sn4VarD2);
                        t58.e(xj1Var, ra3Var2, qk5VarL5);
                        hi0.r(iHashCode5, ra3Var2, xj1Var11, ra3Var2);
                        t58.e(xj1Var10, ra3Var2, lu4VarD7);
                        e5a.b(new m40(yeVar2), null, g0a.b(nt6.c, 0.8f, 0.8f), null, null, 0.0f, null, ra3Var2, 440, 120);
                        ra3Var2.p(true);
                        z2 = false;
                        ra3Var2.p(false);
                    }
                    ra3Var2.p(true);
                    ra3Var2.p(z2);
                    r12 = ra3Var2;
                }
                objO6 = new fq0(qz6Var3, 23);
                ra3Var2.k0(objO6);
                iu4Var2 = iu4Var;
                ss9.a(ow5VarG2, (x83) objO6, ((ef1) qz6VarB2.getValue()).a, b(qz6VarB3), nt6.e(nt6.c(ze9.m(iu4Var2, 0.0f, f6, 0.0f, f3, 5), 1.0f), 10.0f), ra3Var2, 0);
                ra3Var2.p(true);
                bitmap = mw5Var2.k;
                if (bitmap == null) {
                    ra3Var2.a0(1003557218);
                    z2 = false;
                    ra3Var2.p(false);
                } else {
                    ra3Var2.a0(1003557219);
                    zF = ra3Var2.f(bitmap);
                    objO = ra3Var2.O();
                    if (zF) {
                        objO = new ye(bitmap);
                        ra3Var2.k0(objO);
                    } else {
                        objO = new ye(bitmap);
                        ra3Var2.k0(objO);
                    }
                    ye yeVar3 = (ye) objO;
                    lu4 lu4VarD8 = r48.d(ln8.e(nt6.i(ze9.m(iu4Var2, 16.0f, 0.0f, 0.0f, 0.0f, 14), f4), bu1VarB2), ((ef1) qz6VarB3.getValue()).a, il3Var2);
                    sn4 sn4VarD3 = o70.d(b30Var, false);
                    int iHashCode6 = Long.hashCode(ra3Var2.T);
                    qk5 qk5VarL6 = ra3Var2.l();
                    lu4 lu4VarD9 = x29.d(ra3Var2, lu4VarD8);
                    ra3Var2.e0();
                    if (ra3Var2.S) {
                        ra3Var2.k(e04Var5);
                    } else {
                        ra3Var2.n0();
                    }
                    t58.e(xj1Var9, ra3Var2, sn4VarD3);
                    t58.e(xj1Var, ra3Var2, qk5VarL6);
                    hi0.r(iHashCode6, ra3Var2, xj1Var11, ra3Var2);
                    t58.e(xj1Var10, ra3Var2, lu4VarD9);
                    e5a.b(new m40(yeVar3), null, g0a.b(nt6.c, 0.8f, 0.8f), null, null, 0.0f, null, ra3Var2, 440, 120);
                    ra3Var2.p(true);
                    z2 = false;
                    ra3Var2.p(false);
                }
                ra3Var2.p(true);
                ra3Var2.p(z2);
                r12 = ra3Var2;
            }
            if (list.isEmpty()) {
                k21Var2 = k21Var;
                r12.a0(704228457);
                r12.p(false);
            } else {
                r12.a0(703413529);
                fg1 fg1Var = ((hn4) r12.j(jn4.a)).a;
                long j3 = ((ef1) qz6Var.getValue()).a;
                long jB2 = b(qz6VarB3);
                long j4 = ((ef1) qz6Var.getValue()).a;
                long j5 = ((ef1) qz6VarB3.getValue()).a;
                long j6 = fg1Var.a;
                long jB3 = ef1.b(0.5f, j6);
                long jB4 = ef1.b(0.5f, fg1Var.a);
                k21Var2 = k21Var;
                int i8 = i3 << 3;
                r59.a(true, mw5Var2.r, mw5Var2.q, new b75(j3, jB2, j4, j5, j6, jB3, jB4, k21Var2.W0, k21Var2.j0), f, z83Var, x83Var, r12, (57344 & i8) | 70 | (i8 & 3670016) | (i8 & 29360128));
                r12.p(false);
            }
            r12.p(true);
            r11 = r12;
        } else {
            ra3 ra3Var6 = ra3Var;
            ra3Var6.U();
            r11 = ra3Var6;
        }
        m16 m16VarT = r11.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: ew5
                @Override // defpackage.n93
                public final Object k(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    qi9.a(z, k21Var2, mw5Var, f, f2, z83Var, x83Var, (ra3) obj, hv9.j(i | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final long b(qz6 qz6Var) {
        return ((ef1) qz6Var.getValue()).a;
    }

    public static String c(int i, int i2, String str) {
        if (i < 0) {
            return s6a.d("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return s6a.d("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        ev2.o(kq5.n("negative size: ", i2));
        return null;
    }

    public static void d(int i, int i2) {
        String strD;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strD = s6a.d("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    ev2.o(kq5.n("negative size: ", i2));
                    return;
                }
                strD = s6a.d("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strD);
        }
    }

    public static void e(int i, int i2) {
        if (i < 0 || i > i2) {
            ev2.j(c(i, i2, "index"));
        }
    }

    public static void f(int i, int i2, int i3) {
        String strC;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strC = c(i, i3, "start index");
            } else {
                strC = (i2 < 0 || i2 > i3) ? c(i2, i3, "end index") : s6a.d("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strC);
        }
    }

    public static final void g(PendingIntent pendingIntent, Context context) {
        PendingIntent pendingIntent2;
        try {
            try {
                ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(1);
                pendingIntent2 = pendingIntent;
                try {
                    pendingIntent2.send(context, 0, null, null, null, null, activityOptionsMakeBasic.toBundle());
                } catch (PendingIntent.CanceledException e) {
                    e = e;
                    Log.w("NotificationCard", "PendingIntent was canceled: " + pendingIntent2, e);
                }
            } catch (PendingIntent.CanceledException e2) {
                e = e2;
                pendingIntent2 = pendingIntent;
            }
        } catch (SecurityException e3) {
            Log.w("NotificationCard", "PendingIntent execution was denied", e3);
        }
    }
}
