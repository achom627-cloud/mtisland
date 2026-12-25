package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.BatteryManager;
import android.util.TypedValue;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g58 {
    public static boolean a;
    public static final vr b = new vr(0.3f, 0.91f);
    public static final vr c = new vr(0.36f, 1.0f);
    public static final vr d = new vr(0.28f, 1.0f);
    public static final vr e = new vr(0.22f, 1.0f);
    public static final vr f = new vr(0.32f, 0.9f);
    public static final vr g = new vr(0.3f, 1.0f);
    public static final vr h;
    public static final vr i;
    public static final vr j;
    public static final vr k;
    public static final vr l;

    static {
        new vr(0.34f, 1.0f);
        h = new vr(0.38f, 0.78f);
        i = new vr(0.34f, 1.0f);
        j = new vr(0.18f, 1.0f);
        k = new vr(0.12f, 1.0f);
        l = new vr(0.42f, 1.0f);
    }

    public static final void a(final lu4 lu4Var, final float f2, final boolean z, final k21 k21Var, final x83 x83Var, final x83 x83Var2, ra3 ra3Var, final int i2) {
        int i3;
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(167014767);
        if ((i2 & 6) == 0) {
            i3 = (ra3Var.f(lu4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ra3Var.c(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ra3Var.g(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= (i2 & 4096) == 0 ? ra3Var.f(k21Var) : ra3Var.h(k21Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= ra3Var.h(x83Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= ra3Var.h(x83Var2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i3 & 1, (74899 & i3) != 74898)) {
            ra3Var.W();
            if ((i2 & 1) != 0 && !ra3Var.A()) {
                ra3Var.U();
            }
            ra3Var.q();
            final dt7 dt7Var = (dt7) ra3Var.j(xq7.f);
            pg1 pg1Var = (pg1) ra3Var.j(xq7.a);
            Context applicationContext = ((Context) ra3Var.j(id.b)).getApplicationContext();
            boolean zF = ra3Var.f(applicationContext);
            Object objO = ra3Var.O();
            Object obj = wk1.a;
            if (zF || objO == obj) {
                Object systemService = applicationContext.getSystemService("batterymanager");
                systemService.getClass();
                objO = (BatteryManager) systemService;
                ra3Var.k0(objO);
            }
            Object obj2 = (BatteryManager) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj) {
                objO2 = a5a.k(null);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var = (oy4) objO2;
            boolean zH = ra3Var.h(obj2) | ra3Var.h(applicationContext);
            Object objO3 = ra3Var.O();
            if (zH || objO3 == obj) {
                objO3 = new u45(18, applicationContext, obj2, oy4Var);
                ra3Var.k0(objO3);
            }
            f79.b(applicationContext, obj2, (z83) objO3, ra3Var);
            final u20 u20Var = (u20) oy4Var.getValue();
            long j2 = k21Var.U;
            long j3 = k21Var.V;
            int i4 = i3 & 896;
            boolean zE = (i4 == 256) | ra3Var.e(j2);
            Object objO4 = ra3Var.O();
            if (zE || objO4 == obj) {
                objO4 = j33.b(pg1Var.f(Long.valueOf(k21Var.U)).b(z), ra3Var);
            }
            final long j4 = ((ef1) objO4).a;
            boolean zE2 = (i4 == 256) | ra3Var.e(j3);
            Object objO5 = ra3Var.O();
            if (zE2 || objO5 == obj) {
                objO5 = j33.b(pg1Var.f(Long.valueOf(j3)).b(z), ra3Var);
            }
            final long j5 = ((ef1) objO5).a;
            x79.a(Boolean.valueOf(u20Var != null), null, false, 0, i29.c(746724807, new o93() { // from class: v91
                @Override // defpackage.o93
                public final Object h(Object obj3, Object obj4, Object obj5) {
                    u20 u20Var2;
                    Boolean bool = (Boolean) obj3;
                    ra3 ra3Var2 = (ra3) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ra3Var2.f(bool) ? 4 : 2;
                    }
                    if (ra3Var2.R(iIntValue & 1, (iIntValue & 19) != 18)) {
                        Object objO6 = ra3Var2.O();
                        lo8 lo8Var = wk1.a;
                        if (objO6 == lo8Var) {
                            objO6 = hi0.e(ra3Var2);
                        }
                        nx4 nx4Var = (nx4) objO6;
                        k21 k21Var2 = k21Var;
                        boolean zH2 = ra3Var2.h(k21Var2);
                        dt7 dt7Var2 = dt7Var;
                        boolean zH3 = zH2 | ra3Var2.h(dt7Var2);
                        x83 x83Var3 = x83Var2;
                        boolean zF2 = zH3 | ra3Var2.f(x83Var3);
                        x83 x83Var4 = x83Var;
                        boolean zF3 = zF2 | ra3Var2.f(x83Var4);
                        Object objO7 = ra3Var2.O();
                        if (zF3 || objO7 == lo8Var) {
                            objO7 = new xd(k21Var2, dt7Var2, x83Var3, x83Var4);
                            ra3Var2.k0(objO7);
                        }
                        lu4 lu4VarK = ze9.k(u58.a(lu4Var, nx4Var, null, false, null, (x83) objO7, 28), f2, 0.0f, 2);
                        b30 b30Var = ro3.Z;
                        sn4 sn4VarD = o70.d(b30Var, false);
                        int iHashCode = Long.hashCode(ra3Var2.T);
                        qk5 qk5VarL = ra3Var2.l();
                        lu4 lu4VarD = x29.d(ra3Var2, lu4VarK);
                        qk1.h.getClass();
                        ra3Var2.e0();
                        if (ra3Var2.S) {
                            ra3Var2.k(u64.M0);
                        } else {
                            ra3Var2.n0();
                        }
                        t58.e(m7a.a0, ra3Var2, sn4VarD);
                        t58.e(m7a.Z, ra3Var2, qk5VarL);
                        t58.e(m7a.b0, ra3Var2, Integer.valueOf(iHashCode));
                        t58.d(ra3Var2);
                        t58.e(m7a.Y, ra3Var2, lu4VarD);
                        boolean zD = oz3.d(bool, Boolean.TRUE);
                        iu4 iu4Var = iu4.b;
                        long j6 = j4;
                        if (!zD || (u20Var2 = u20Var) == null) {
                            ra3Var2.a0(636601933);
                            wa9.a(nt6.i(iu4Var, 56.0f), j6, null, ra3Var2, 6);
                            ra3Var2.p(false);
                        } else {
                            ra3Var2.a0(636805758);
                            lu4 lu4VarA = t70.a.a(iu4Var, b30Var);
                            g77 g77Var = k21.h1;
                            f58.l(u20Var2, k21Var2, j6, j5, lu4VarA, ra3Var2, 64);
                            ra3Var2 = ra3Var2;
                            ra3Var2.p(false);
                        }
                        ra3Var2.p(true);
                    } else {
                        ra3Var2.U();
                    }
                    return mm7.a;
                }
            }, ra3Var), ra3Var, 24576, 14);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new n93() { // from class: w91
                @Override // defpackage.n93
                public final Object k(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    g58.a(lu4Var, f2, z, k21Var, x83Var, x83Var2, (ra3) obj3, hv9.j(i2 | 1));
                    return mm7.a;
                }
            };
        }
    }

    public static final void b(eh6 eh6Var, int i2, z83 z83Var, ra3 ra3Var, int i3) {
        int i4;
        eh6Var.getClass();
        int i5 = eh6Var.b;
        ra3Var.c0(2133829668);
        int i6 = i3 | (ra3Var.h(eh6Var) ? 4 : 2) | (ra3Var.d(i2) ? 32 : 16) | (ra3Var.h(z83Var) ? 256 : 128);
        if (ra3Var.R(i6 & 1, (i6 & 147) != 146)) {
            List list = eh6Var.c;
            int i7 = eh6Var.a;
            int i8 = eh6Var.d;
            int size = list.size();
            Iterator it = list.iterator();
            int i9 = 0;
            while (true) {
                i4 = -1;
                if (!it.hasNext()) {
                    i9 = -1;
                    break;
                } else if (((dh6) it.next()).a == i2) {
                    break;
                } else {
                    i9++;
                }
            }
            Iterator it2 = list.iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (((dh6) it2.next()).a == i5) {
                    i4 = i10;
                    break;
                }
                i10++;
            }
            boolean z = i2 != i5;
            int i11 = i6 & 896;
            boolean zH = (i11 == 256) | ra3Var.h(list);
            Object objO = ra3Var.O();
            int i12 = 8;
            Object obj = wk1.a;
            if (zH || objO == obj) {
                objO = new or0(z83Var, list, i12);
                ra3Var.k0(objO);
            }
            z83 z83Var2 = (z83) objO;
            boolean z2 = (i11 == 256) | ((i6 & 14) == 4 || ra3Var.h(eh6Var));
            Object objO2 = ra3Var.O();
            if (z2 || objO2 == obj) {
                objO2 = new zb3(z83Var, eh6Var, 1);
                ra3Var.k0(objO2);
            }
            x83 x83Var = (x83) objO2;
            boolean zH2 = ra3Var.h(list);
            Object objO3 = ra3Var.O();
            if (zH2 || objO3 == obj) {
                objO3 = new qr0(5, list);
                ra3Var.k0(objO3);
            }
            z83 z83Var3 = (z83) objO3;
            boolean zH3 = ra3Var.h(list);
            Object objO4 = ra3Var.O();
            if (zH3 || objO4 == obj) {
                objO4 = new qr0(6, list);
                ra3Var.k0(objO4);
            }
            z83 z83Var4 = (z83) objO4;
            boolean zH4 = ra3Var.h(list);
            Object objO5 = ra3Var.O();
            if (zH4 || objO5 == obj) {
                objO5 = new qr0(7, list);
                ra3Var.k0(objO5);
            }
            dj6.d(i7, size, i9, i4, z83Var2, x83Var, null, z, z83Var3, z83Var4, (z83) objO5, new lq6(8, list), null, null, i8, i29.c(-42824230, new so6(1, list), ra3Var), ra3Var, 0, 12352);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new xq(eh6Var, i2, z83Var, i3, 19);
        }
    }

    public static TypedValue c(Resources.Theme theme, int i2) {
        TypedValue typedValue = new TypedValue();
        if (theme.resolveAttribute(i2, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean d(Resources.Theme theme, int i2, boolean z) {
        TypedValue typedValueC = c(theme, i2);
        if (typedValueC == null || typedValueC.type != 18) {
            return z;
        }
        return typedValueC.data != 0;
    }
}
