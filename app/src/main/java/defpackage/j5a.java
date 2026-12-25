package defpackage;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spanned;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j5a {
    public static final void a(or5 or5Var, ij1 ij1Var, xg7 xg7Var, lu4 lu4Var, ij1 ij1Var2, ra3 ra3Var, int i) {
        or5 or5Var2;
        int i2;
        oy4 oy4Var;
        ra3 ra3Var2 = ra3Var;
        ra3Var2.c0(-1221877520);
        if ((i & 6) == 0) {
            or5Var2 = or5Var;
            i2 = (ra3Var2.f(or5Var2) ? 4 : 2) | i;
        } else {
            or5Var2 = or5Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ra3Var2.h(ij1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ra3Var2.f(xg7Var) : ra3Var2.h(xg7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var2.f(lu4Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var2.h(null) ? 16384 : 8192;
        }
        boolean z = false;
        if ((i & 196608) == 0) {
            i2 |= ra3Var2.g(false) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var2.g(true) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= ra3Var2.g(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= ra3Var2.h(ij1Var2) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (ra3Var2.R(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objO = ra3Var2.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = f79.j(ra3Var2);
                ra3Var2.k0(objO);
            }
            gr1 gr1Var = (gr1) objO;
            Object objO2 = ra3Var2.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var2.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            ra3Var2.a0(-1104742522);
            ra3Var2.p(false);
            sn4 sn4VarD = o70.d(ro3.V, false);
            int iHashCode = Long.hashCode(ra3Var2.T);
            qk5 qk5VarL = ra3Var2.l();
            lu4 lu4VarD = x29.d(ra3Var2, iu4.b);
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
            if (xg7Var.b()) {
                ra3Var2.a0(-1891243071);
                b(or5Var2, xg7Var, gr1Var, false, oy4Var2, ij1Var, ra3Var2, ((i3 << 15) & 3670016) | (i3 & 14) | 196608 | ((i3 >> 3) & 112) | ((i3 >> 6) & 896));
                oy4Var = oy4Var2;
                ra3Var2 = ra3Var2;
                ra3Var2.p(false);
            } else {
                oy4Var = oy4Var2;
                ra3Var2.a0(-1890863476);
                ra3Var2.p(false);
            }
            int i4 = 14;
            c(xg7Var, oy4Var, lu4Var, ij1Var2, ra3Var2, ((i3 >> 18) & 14) | 384 | ((i3 >> 3) & 112) | ((i3 >> 12) & 7168) | (57344 & (i3 << 3)) | ((i3 >> 9) & 458752));
            ra3Var2.p(true);
            if ((i3 & 896) == 256 || ((i3 & 512) != 0 && ra3Var2.h(xg7Var))) {
                z = true;
            }
            Object objO3 = ra3Var2.O();
            if (z || objO3 == lo8Var) {
                objO3 = new x(i4, xg7Var);
                ra3Var2.k0(objO3);
            }
            f79.a(xg7Var, (z83) objO3, ra3Var2);
        } else {
            ra3Var2.U();
        }
        m16 m16VarT = ra3Var2.t();
        if (m16VarT != null) {
            m16VarT.d = new j20(or5Var, ij1Var, xg7Var, lu4Var, ij1Var2, i);
        }
    }

    public static final void b(or5 or5Var, xg7 xg7Var, gr1 gr1Var, boolean z, oy4 oy4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        or5 or5Var2;
        int i2;
        ra3Var.c0(-1413720282);
        int i3 = 2;
        if ((i & 6) == 0) {
            or5Var2 = or5Var;
            i2 = (ra3Var.f(or5Var2) ? 4 : 2) | i;
        } else {
            or5Var2 = or5Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(xg7Var) : ra3Var.h(xg7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.h(null) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ra3Var.h(gr1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.g(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.f(oy4Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if ((1572864 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 1048576 : 524288;
        }
        if (ra3Var.R(i2 & 1, (599187 & i2) != 599186)) {
            String strC = p6a.c(R.string.tooltip_description, ra3Var);
            boolean zH = ((i2 & 112) == 32 || ((i2 & 64) != 0 && ra3Var.h(xg7Var))) | ((i2 & 896) == 256) | ra3Var.h(gr1Var) | ((458752 & i2) == 131072);
            Object objO = ra3Var.O();
            if (zH || objO == wk1.a) {
                objO = new e5(i3, oy4Var, (Object) xg7Var, (Object) gr1Var);
                ra3Var.k0(objO);
            }
            pg.a(or5Var2, (x83) objO, new pr5(22, z), i29.c(-1287705660, new ud0(22, strC, ij1Var), ra3Var), ra3Var, (i2 & 14) | 3072, 0);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k20(or5Var, xg7Var, gr1Var, z, oy4Var, ij1Var, i, 0);
        }
    }

    public static final void c(xg7 xg7Var, oy4 oy4Var, lu4 lu4Var, ij1 ij1Var, ra3 ra3Var, int i) {
        int i2;
        ra3Var.c0(1873232064);
        int i3 = 1;
        int i4 = 2;
        if ((i & 6) == 0) {
            i2 = (ra3Var.g(true) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ra3Var.f(xg7Var) : ra3Var.h(xg7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ra3Var.f(oy4Var) ? 256 : 128;
        }
        int i5 = 0;
        if ((i & 3072) == 0) {
            i2 |= ra3Var.g(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= ra3Var.f(lu4Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= ra3Var.h(ij1Var) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND;
        }
        if (ra3Var.R(i2 & 1, (74899 & i2) != 74898)) {
            Object objO = ra3Var.O();
            lo8 lo8Var = wk1.a;
            if (objO == lo8Var) {
                objO = f79.j(ra3Var);
                ra3Var.k0(objO);
            }
            gr1 gr1Var = (gr1) objO;
            String strC = p6a.c(R.string.tooltip_label, ra3Var);
            Object objO2 = ra3Var.O();
            if (objO2 == lo8Var) {
                objO2 = a5a.k(Boolean.FALSE);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            lu4 lu4VarD = r99.d(x79.j(h67.a(h67.a(lu4Var, xg7Var, new o20(xg7Var, i5)), xg7Var, new o20(xg7Var, i3)).c(new mi5(new ni(3, strC, gr1Var, xg7Var))), new ni(i4, gr1Var, oy4Var2, xg7Var)), new q20(i5, xg7Var, oy4Var, oy4Var2));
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
            j33.r((i2 >> 15) & 14, ij1Var, ra3Var, true);
        } else {
            ra3Var.U();
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new k9(xg7Var, oy4Var, lu4Var, ij1Var, i);
        }
    }

    public static final Drawable d(lr3 lr3Var, Resources resources) {
        if (lr3Var instanceof rj2) {
            return ((rj2) lr3Var).a;
        }
        return lr3Var instanceof j40 ? new BitmapDrawable(resources, ((j40) lr3Var).a) : new w2(1, lr3Var);
    }

    public static final lr3 e(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? new j40(((BitmapDrawable) drawable).getBitmap()) : new rj2(drawable);
    }

    public static final boolean f(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }
}
