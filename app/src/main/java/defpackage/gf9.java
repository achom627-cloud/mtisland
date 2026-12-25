package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.pryshedko.mtisland.R;
import com.pryshedko.mtisland.utils.shizuku.ShadeBlockUserService;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gf9 {
    public static kt3 a;

    public static final void a(lu4 lu4Var, gf1 gf1Var, boolean z, x83 x83Var, x83 x83Var2, List list, ra3 ra3Var, int i, int i2) {
        int i3;
        List list2;
        int i4;
        boolean z2;
        List list3;
        lj ljVar;
        Object oh5Var;
        oy4 oy4Var;
        Object obj;
        Boolean bool;
        lj ljVar2;
        lu4Var.getClass();
        gf1Var.getClass();
        x83Var.getClass();
        x83Var2.getClass();
        ra3Var.c0(1339373184);
        if ((i & 6) == 0) {
            i3 = i | (ra3Var.f(lu4Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i3 | (ra3Var.h(gf1Var) ? 32 : 16) | (ra3Var.g(z) ? 256 : 128) | (ra3Var.h(x83Var2) ? 16384 : 8192);
        int i6 = i2 & 32;
        if (i6 != 0) {
            i4 = i5 | 196608;
            list2 = list;
        } else {
            list2 = list;
            i4 = i5 | (ra3Var.f(list2) ? 131072 : ShadeBlockUserService.DISABLE_EXPAND);
        }
        if (ra3Var.R(i4 & 1, (74899 & i4) != 74898)) {
            List list4 = i6 != 0 ? null : list2;
            Object objO = ra3Var.O();
            Object obj2 = wk1.a;
            if (objO == obj2) {
                objO = pk4.a(0.0f);
                ra3Var.k0(objO);
            }
            lj ljVar3 = (lj) objO;
            Object objO2 = ra3Var.O();
            if (objO2 == obj2) {
                objO2 = a5a.k(Boolean.TRUE);
                ra3Var.k0(objO2);
            }
            oy4 oy4Var2 = (oy4) objO2;
            Object objC = p6a.c(z ? R.string.accessibility_selected : R.string.accessibility_not_selected, ra3Var);
            int i7 = st6.a;
            lu4 lu4VarE = nt6.e(nt6.n(lu4Var, (((Number) ljVar3.e()).floatValue() * 2.0f) + 48.0f), 48.0f);
            int i8 = i4 & 112;
            boolean zF = (i8 == 32 || ra3Var.h(gf1Var)) | ra3Var.f(objC);
            Object objO3 = ra3Var.O();
            if (zF || objO3 == obj2) {
                objO3 = new z94(25, gf1Var, objC);
                ra3Var.k0(objO3);
            }
            lu4 lu4VarB = pk6.b(lu4VarE, false, (z83) objO3);
            Object objO4 = ra3Var.O();
            if (objO4 == obj2) {
                objO4 = new f55(4, x83Var);
                ra3Var.k0(objO4);
            }
            x83 x83Var3 = (x83) objO4;
            boolean z3 = (57344 & i4) == 16384;
            Object objO5 = ra3Var.O();
            if (z3 || objO5 == obj2) {
                objO5 = new f55(5, x83Var2);
                ra3Var.k0(objO5);
            }
            lu4 lu4VarD = u58.d(lu4VarB, x83Var3, (x83) objO5, 239);
            s86 s86Var = t86.a;
            lu4VarD.getClass();
            s86Var.getClass();
            if (list4 != null && !list4.isEmpty()) {
                lu4VarD = rk3.e(lu4VarD, list4, s86Var);
            }
            b30 b30Var = ro3.V;
            sn4 sn4VarD = o70.d(b30Var, false);
            int iHashCode = Long.hashCode(ra3Var.T);
            qk5 qk5VarL = ra3Var.l();
            lu4 lu4VarD2 = x29.d(ra3Var, lu4VarD);
            qk1.h.getClass();
            ra3Var.e0();
            boolean z4 = ra3Var.S;
            x83 x83Var4 = u64.M0;
            if (z4) {
                ra3Var.k(x83Var4);
            } else {
                ra3Var.n0();
            }
            xj1 xj1Var = m7a.a0;
            t58.e(xj1Var, ra3Var, sn4VarD);
            xj1 xj1Var2 = m7a.Z;
            t58.e(xj1Var2, ra3Var, qk5VarL);
            Integer numValueOf = Integer.valueOf(iHashCode);
            xj1 xj1Var3 = m7a.b0;
            t58.e(xj1Var3, ra3Var, numValueOf);
            t58.d(ra3Var);
            xj1 xj1Var4 = m7a.Y;
            t58.e(xj1Var4, ra3Var, lu4VarD2);
            Object objO6 = ra3Var.O();
            if (objO6 == obj2) {
                objO6 = pk4.a(z ? 1.0f : 0.0f);
                ra3Var.k0(objO6);
            }
            lj ljVar4 = (lj) objO6;
            Object objO7 = ra3Var.O();
            if (objO7 == obj2) {
                objO7 = pk4.a(z ? 0.0f : -15.0f);
                ra3Var.k0(objO7);
            }
            lj ljVar5 = (lj) objO7;
            List list5 = list4;
            Object objO8 = ra3Var.O();
            if (objO8 == obj2) {
                objO8 = new lj(new ch2(z ? st6.d : 24.0f), hv9.c, null, 12);
                ra3Var.k0(objO8);
            }
            lj ljVar6 = (lj) objO8;
            Boolean boolValueOf = Boolean.valueOf(z);
            int i9 = i4 & 896;
            boolean zH = (i9 == 256) | ra3Var.h(ljVar6) | ra3Var.h(ljVar5) | ra3Var.h(ljVar3) | ra3Var.h(ljVar4);
            Object objO9 = ra3Var.O();
            if (zH || objO9 == obj2) {
                ljVar = ljVar5;
                oy4Var = oy4Var2;
                obj = obj2;
                bool = boolValueOf;
                ljVar2 = ljVar4;
                oh5Var = new oh5(oy4Var, z, ljVar6, ljVar, ljVar3, ljVar2, null, 0);
                z2 = z;
                ra3Var.k0(oh5Var);
            } else {
                ljVar2 = ljVar4;
                bool = boolValueOf;
                ljVar = ljVar5;
                oh5Var = objO9;
                z2 = z;
                oy4Var = oy4Var2;
                obj = obj2;
            }
            f79.c((n93) oh5Var, ra3Var, bool);
            Object objO10 = ra3Var.O();
            if (objO10 == obj) {
                objO10 = new ar3(oy4Var, null, 2);
                ra3Var.k0(objO10);
            }
            f79.c((n93) objO10, ra3Var, mm7.a);
            fg1 fg1VarA = sh9.a((Context) ra3Var.j(id.b));
            long j = fg1VarA.h;
            lj ljVar7 = ljVar;
            long j2 = fg1VarA.a;
            long j3 = fg1VarA.B;
            s86 s86VarB = t86.b(((ch2) ljVar6.e()).U);
            long jB = hw4.b(gf1Var.b);
            lj ljVar8 = ljVar2;
            iu4 iu4Var = iu4.b;
            lu4 lu4VarD3 = s27.d(ln8.e(r48.d(iu4Var, jB, s86VarB).c(nt6.c), s86VarB), st6.t, j3, s86VarB);
            boolean zE = (i8 == 32 || ra3Var.h(gf1Var)) | (i9 == 256) | ra3Var.e(j);
            Object objO11 = ra3Var.O();
            if (zE || objO11 == obj) {
                objO11 = new eh(gf1Var, z2, j);
                ra3Var.k0(objO11);
            }
            lu4 lu4VarB2 = d79.b(lu4VarD3, (z83) objO11);
            b30 b30Var2 = ro3.Z;
            t70 t70Var = t70.a;
            lu4 lu4VarA = t70Var.a(lu4VarB2, b30Var2);
            sn4 sn4VarD2 = o70.d(b30Var, false);
            int iHashCode2 = Long.hashCode(ra3Var.T);
            qk5 qk5VarL2 = ra3Var.l();
            lu4 lu4VarD4 = x29.d(ra3Var, lu4VarA);
            ra3Var.e0();
            if (ra3Var.S) {
                ra3Var.k(x83Var4);
            } else {
                ra3Var.n0();
            }
            t58.e(xj1Var, ra3Var, sn4VarD2);
            t58.e(xj1Var2, ra3Var, qk5VarL2);
            hi0.r(iHashCode2, ra3Var, xj1Var3, ra3Var);
            t58.e(xj1Var4, ra3Var, lu4VarD4);
            if (!z2 || ((Number) ljVar8.e()).floatValue() <= 0.0f) {
                ra3Var.a0(-2128395730);
                ra3Var.p(false);
            } else {
                ra3Var.a0(-2128761871);
                uq3.a(no8.e(R.drawable.ic_big_check, ra3Var, 6), null, t70Var.a(s1a.a(ny9.d(iu4Var, ((Number) ljVar7.e()).floatValue()), ((Number) ljVar8.e()).floatValue()), b30Var2), j2, ra3Var, 48, 0);
                ra3Var.p(false);
            }
            ra3Var.p(true);
            ra3Var.p(true);
            list3 = list5;
        } else {
            z2 = z;
            ra3Var.U();
            list3 = list2;
        }
        m16 m16VarT = ra3Var.t();
        if (m16VarT != null) {
            m16VarT.d = new uv2(lu4Var, gf1Var, z2, x83Var, x83Var2, list3, i, i2, 1);
        }
    }

    public static final kt3 b() {
        kt3 kt3Var = a;
        if (kt3Var != null) {
            return kt3Var;
        }
        jt3 jt3Var = new jt3("Rounded.PlaylistAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = as7.a;
        ex6 ex6Var = new ex6(ef1.b);
        bj5 bj5VarK = j33.k(13.0f, 10.0f, 3.0f, 10.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        hi0.y(bj5VarK, 13.0f, 6.0f, 3.0f, 6.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(10.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        kq5.u(bj5VarK, 18.0f, 14.0f, -3.0f);
        bj5VarK.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.m(-1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.o(3.0f);
        bj5VarK.g(-3.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.g(3.0f);
        bj5VarK.o(3.0f);
        bj5VarK.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.m(1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.o(-3.0f);
        bj5VarK.g(3.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.g(-3.0f);
        bj5VarK.c();
        bj5VarK.j(3.0f, 16.0f);
        bj5VarK.g(6.0f);
        bj5VarK.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        bj5VarK.m(-0.45f, -1.0f, -1.0f, -1.0f);
        bj5VarK.h(3.0f, 14.0f);
        bj5VarK.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
        bj5VarK.m(0.45f, 1.0f, 1.0f, 1.0f);
        bj5VarK.c();
        jt3.a(jt3Var, bj5VarK.a, 0, ex6Var);
        kt3 kt3VarB = jt3Var.b();
        a = kt3VarB;
        return kt3VarB;
    }

    public static Bitmap c(Drawable drawable, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = drawable.getIntrinsicWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (bitmapDrawable.getBitmap() == null) {
                ev2.o("bitmap is null");
                return null;
            }
            if (i == bitmapDrawable.getBitmap().getWidth() && i2 == bitmapDrawable.getBitmap().getHeight()) {
                Bitmap bitmap = bitmapDrawable.getBitmap();
                bitmap.getClass();
                return bitmap;
            }
            Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDrawable.getBitmap(), i, i2, true);
            bitmapCreateScaledBitmap.getClass();
            return bitmapCreateScaledBitmap;
        }
        Rect bounds = drawable.getBounds();
        bounds.getClass();
        int i4 = bounds.left;
        int i5 = bounds.top;
        int i6 = bounds.right;
        int i7 = bounds.bottom;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        bitmapCreateBitmap.getClass();
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(new Canvas(bitmapCreateBitmap));
        drawable.setBounds(i4, i5, i6, i7);
        return bitmapCreateBitmap;
    }
}
