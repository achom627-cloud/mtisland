package defpackage;

import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class cs extends e67 implements n93 {
    public final /* synthetic */ int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs(Object obj, Object obj2, Object obj3, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.Z = obj;
        this.a0 = obj2;
        this.b0 = obj3;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.Y;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                return ((cs) v((rp1) obj2, (gr1) obj)).x(mm7Var);
            case 1:
                ((cs) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 2:
                ((cs) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            case 3:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 4:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 5:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 6:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 7:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 8:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 9:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 10:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 11:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 12:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 13:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 14:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 15:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 16:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 17:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 18:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 19:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 20:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 21:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 22:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 23:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 24:
                ((cs) v((rp1) obj2, (dy4) obj)).x(mm7Var);
                return mm7Var;
            case 25:
                return ((cs) v((rp1) obj2, (x9) obj)).x(mm7Var);
            case 26:
                return ((cs) v((rp1) obj2, (x9) obj)).x(mm7Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return ((cs) v((rp1) obj2, (v9) obj)).x(mm7Var);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                ((cs) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
            default:
                ((cs) v((rp1) obj2, (gr1) obj)).x(mm7Var);
                return mm7Var;
        }
    }

    @Override // defpackage.u00
    public final rp1 v(rp1 rp1Var, Object obj) {
        int i = this.Y;
        Object obj2 = this.b0;
        Object obj3 = this.a0;
        switch (i) {
            case 0:
                cs csVar = new cs((ResolveInfo) obj3, (PackageManager) obj2, rp1Var, 0);
                csVar.Z = obj;
                return csVar;
            case 1:
                return new cs((j26) this.Z, (k21) obj3, (j26) obj2, rp1Var, 1);
            case 2:
                cs csVar2 = new cs((List) obj3, (qx0) obj2, rp1Var, 2);
                csVar2.Z = obj;
                return csVar2;
            case 3:
                cs csVar3 = new cs((sy1) obj3, (mt0) obj2, rp1Var, 3);
                csVar3.Z = obj;
                return csVar3;
            case 4:
                cs csVar4 = new cs((sy1) obj3, (j21) obj2, rp1Var, 4);
                csVar4.Z = obj;
                return csVar4;
            case 5:
                cs csVar5 = new cs((sy1) obj3, (pi3) obj2, rp1Var, 5);
                csVar5.Z = obj;
                return csVar5;
            case 6:
                cs csVar6 = new cs((sy1) obj3, (ks6) obj2, rp1Var, 6);
                csVar6.Z = obj;
                return csVar6;
            case 7:
                cs csVar7 = new cs((sy1) obj3, (ls6) obj2, rp1Var, 7);
                csVar7.Z = obj;
                return csVar7;
            case 8:
                cs csVar8 = new cs((sy1) obj3, (am) obj2, rp1Var, 8);
                csVar8.Z = obj;
                return csVar8;
            case 9:
                cs csVar9 = new cs((sy1) obj3, (cm) obj2, rp1Var, 9);
                csVar9.Z = obj;
                return csVar9;
            case 10:
                cs csVar10 = new cs((sy1) obj3, (g70) obj2, rp1Var, 10);
                csVar10.Z = obj;
                return csVar10;
            case 11:
                cs csVar11 = new cs((String) obj3, (d12) obj2, rp1Var, 11);
                csVar11.Z = obj;
                return csVar11;
            case 12:
                cs csVar12 = new cs((d12) obj3, (xr0) obj2, rp1Var, 12);
                csVar12.Z = obj;
                return csVar12;
            case 13:
                cs csVar13 = new cs((d12) obj3, (ur0) obj2, rp1Var, 13);
                csVar13.Z = obj;
                return csVar13;
            case 14:
                cs csVar14 = new cs((d12) obj3, (p11) obj2, rp1Var, 14);
                csVar14.Z = obj;
                return csVar14;
            case 15:
                cs csVar15 = new cs((d12) obj3, (h21) obj2, rp1Var, 15);
                csVar15.Z = obj;
                return csVar15;
            case 16:
                cs csVar16 = new cs((d12) obj3, (er3) obj2, rp1Var, 16);
                csVar16.Z = obj;
                return csVar16;
            case 17:
                cs csVar17 = new cs((d12) obj3, (c85) obj2, rp1Var, 17);
                csVar17.Z = obj;
                return csVar17;
            case 18:
                cs csVar18 = new cs((v22) obj3, (String) obj2, rp1Var, 18);
                csVar18.Z = obj;
                return csVar18;
            case 19:
                cs csVar19 = new cs((v22) obj3, (sr) obj2, rp1Var, 19);
                csVar19.Z = obj;
                return csVar19;
            case 20:
                cs csVar20 = new cs((v22) obj3, (List) obj2, rp1Var, 20);
                csVar20.Z = obj;
                return csVar20;
            case 21:
                cs csVar21 = new cs((g32) obj3, (String) obj2, rp1Var, 21);
                csVar21.Z = obj;
                return csVar21;
            case 22:
                cs csVar22 = new cs((b52) obj3, (vr4) obj2, rp1Var, 22);
                csVar22.Z = obj;
                return csVar22;
            case 23:
                cs csVar23 = new cs((b52) obj3, (hf5) obj2, rp1Var, 23);
                csVar23.Z = obj;
                return csVar23;
            case 24:
                cs csVar24 = new cs((b52) obj3, (z83) obj2, rp1Var, 24);
                csVar24.Z = obj;
                return csVar24;
            case 25:
                cs csVar25 = new cs((xr0) obj3, (rv2) obj2, rp1Var, 25);
                csVar25.Z = obj;
                return csVar25;
            case 26:
                cs csVar26 = new cs((ur0) obj3, (rv2) obj2, rp1Var, 26);
                csVar26.Z = obj;
                return csVar26;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                cs csVar27 = new cs((String) obj3, (j21) obj2, rp1Var, 27);
                csVar27.Z = obj;
                return csVar27;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return new cs((oy4) this.Z, (od2) obj3, (tw6) obj2, rp1Var, 28);
            default:
                return new cs((w41) this.Z, (tw6) obj3, (List) obj2, rp1Var, 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0476  */
    @Override // defpackage.u00
    public final Object x(Object obj) {
        ApplicationInfo applicationInfo;
        Object g66Var;
        Object g66Var2;
        Object g66Var3;
        int i = this.Y;
        int i2 = 0;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.a0;
        Object obj3 = this.b0;
        switch (i) {
            case 0:
                PackageManager packageManager = (PackageManager) obj3;
                fy9.e(obj);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                if (activityInfo == null || (applicationInfo = activityInfo.applicationInfo) == null) {
                    return null;
                }
                String str = applicationInfo.packageName;
                try {
                    g66Var = packageManager.getApplicationLabel(applicationInfo).toString();
                    break;
                } catch (Throwable th) {
                    g66Var = new g66(th);
                }
                if (g66Var instanceof g66) {
                    g66Var = null;
                }
                String str2 = (String) g66Var;
                if (str2 == null) {
                    return null;
                }
                try {
                    g66Var2 = applicationInfo.loadIcon(packageManager);
                    break;
                } catch (Throwable th2) {
                    g66Var2 = new g66(th2);
                }
                if (g66Var2 instanceof g66) {
                    g66Var2 = null;
                }
                Drawable drawable = (Drawable) g66Var2;
                if (drawable == null) {
                    return null;
                }
                try {
                    int i3 = Build.VERSION.SDK_INT;
                    if (i3 < 33) {
                        g66Var3 = null;
                    } else {
                        AdaptiveIconDrawable adaptiveIconDrawable = drawable instanceof AdaptiveIconDrawable ? (AdaptiveIconDrawable) drawable : null;
                        if (adaptiveIconDrawable == null || (g66Var3 = adaptiveIconDrawable.getMonochrome()) == null || i3 < 33) {
                            g66Var3 = null;
                        }
                    }
                } catch (Throwable th3) {
                    g66Var3 = new g66(th3);
                }
                Object obj4 = g66Var3 instanceof g66 ? null : g66Var3;
                str.getClass();
                return new oq3(str2, str, drawable, (Drawable) obj4, true, -1);
            case 1:
                fy9.e(obj);
                k21 k21Var = (k21) obj2;
                ((oy4) ((j26) this.Z).U).setValue(String.valueOf(k21Var != null ? k21Var.G : null));
                ((oy4) ((j26) obj3).U).setValue(String.valueOf(k21Var != null ? k21Var.H : null));
                return mm7Var;
            case 2:
                fy9.e(obj);
                qx0 qx0Var = (qx0) obj3;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    qx0Var.i.b(((y31) it.next()).b);
                }
                return mm7Var;
            case 3:
                dy4 dy4Var = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((mt0) obj3).ordinal(), dy4Var, ((sy1) obj2).b.V);
                return mm7Var;
            case 4:
                dy4 dy4Var2 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((j21) obj3).ordinal(), dy4Var2, ((sy1) obj2).b.H);
                return mm7Var;
            case 5:
                dy4 dy4Var3 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((pi3) obj3).U, dy4Var3, ((sy1) obj2).b.Q);
                return mm7Var;
            case 6:
                dy4 dy4Var4 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((ks6) obj3).ordinal(), dy4Var4, ((sy1) obj2).b.J);
                return mm7Var;
            case 7:
                dy4 dy4Var5 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((ls6) obj3).U, dy4Var5, ((sy1) obj2).b.O);
                return mm7Var;
            case 8:
                dy4 dy4Var6 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((am) obj3).ordinal(), dy4Var6, ((sy1) obj2).b.k);
                return mm7Var;
            case 9:
                dy4 dy4Var7 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((cm) obj3).ordinal(), dy4Var7, ((sy1) obj2).b.j);
                return mm7Var;
            case 10:
                dy4 dy4Var8 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((g70) obj3).ordinal(), dy4Var8, ((sy1) obj2).b.m);
                return mm7Var;
            case 11:
                dy4 dy4Var9 = (dy4) this.Z;
                fy9.e(obj);
                String str3 = (String) obj2;
                ty1 ty1Var = ((d12) obj3).b;
                if (str3 != null) {
                    dy4Var9.e(ty1Var.L0, str3);
                } else {
                    dy4Var9.d(ty1Var.L0);
                }
                return mm7Var;
            case 12:
                dy4 dy4Var10 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((xr0) obj3).ordinal(), dy4Var10, ((d12) obj2).b.k1);
                return mm7Var;
            case 13:
                dy4 dy4Var11 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((ur0) obj3).ordinal(), dy4Var11, ((d12) obj2).b.l1);
                return mm7Var;
            case 14:
                dy4 dy4Var12 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((p11) obj3).ordinal(), dy4Var12, ((d12) obj2).b.N0);
                return mm7Var;
            case 15:
                dy4 dy4Var13 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((h21) obj3).ordinal(), dy4Var13, ((d12) obj2).b.Q0);
                return mm7Var;
            case 16:
                dy4 dy4Var14 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((er3) obj3).ordinal(), dy4Var14, ((d12) obj2).b.F0);
                return mm7Var;
            case 17:
                dy4 dy4Var15 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((c85) obj3).ordinal(), dy4Var15, ((d12) obj2).b.D0);
                return mm7Var;
            case 18:
                dy4 dy4Var16 = (dy4) this.Z;
                fy9.e(obj);
                bs5 bs5Var = new bs5(uq1.k(((v22) obj2).b.t, (String) obj3));
                Boolean bool = Boolean.TRUE;
                dy4Var16.getClass();
                dy4Var16.f(bs5Var, bool);
                return mm7Var;
            case 19:
                dy4 dy4Var17 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((sr) obj3).ordinal(), dy4Var17, ((v22) obj2).b.a);
                return mm7Var;
            case 20:
                dy4 dy4Var18 = (dy4) this.Z;
                fy9.e(obj);
                dy4Var18.e(((v22) obj2).b.p, df1.O((List) obj3, ",", null, null, null, 62));
                return mm7Var;
            case 21:
                dy4 dy4Var19 = (dy4) this.Z;
                fy9.e(obj);
                dy4Var19.e(((g32) obj2).b, (String) obj3);
                return mm7Var;
            case 22:
                dy4 dy4Var20 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((vr4) obj3).ordinal(), dy4Var20, ((b52) obj2).b.r0);
                return mm7Var;
            case 23:
                dy4 dy4Var21 = (dy4) this.Z;
                fy9.e(obj);
                hi0.s(((hf5) obj3).ordinal(), dy4Var21, ((b52) obj2).b.q0);
                return mm7Var;
            case 24:
                dy4 dy4Var22 = (dy4) this.Z;
                fy9.e(obj);
                b52 b52Var = (b52) obj2;
                bs5 bs5Var2 = b52Var.b.F;
                f24 f24Var = b52Var.c;
                Object objN = ((z83) obj3).n(b52.b(b52Var, dy4Var22));
                f24Var.getClass();
                dy4Var22.e(bs5Var2, f24Var.b(a17.Companion.serializer(), objN));
                return mm7Var;
            case 25:
                x9 x9Var = (x9) this.Z;
                fy9.e(obj);
                vy3 vy3VarU = x9Var.u();
                vy3VarU.getClass();
                rv2 rv2Var = (rv2) obj3;
                Iterator it2 = vy3VarU.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it2.next()).z0() != e58.t(rv2Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var;
                }
                z75 z75Var = (z75) ((a85) vy3VarU.get(i2)).r();
                yr0 yr0VarN = e58.n((xr0) obj2);
                z75Var.c();
                a85.u((a85) z75Var.V, yr0VarN);
                a85 a85Var = (a85) z75Var.a();
                w9 w9Var = (w9) x9Var.r();
                w9Var.g(i2, a85Var);
                return w9Var.a();
            case 26:
                x9 x9Var2 = (x9) this.Z;
                fy9.e(obj);
                vy3 vy3VarU2 = x9Var2.u();
                vy3VarU2.getClass();
                rv2 rv2Var2 = (rv2) obj3;
                Iterator it3 = vy3VarU2.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        i2 = -1;
                    } else if (((a85) it3.next()).z0() != e58.t(rv2Var2)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return x9Var2;
                }
                z75 z75Var2 = (z75) ((a85) vy3VarU2.get(i2)).r();
                vr0 vr0VarM = e58.m((ur0) obj2);
                z75Var2.c();
                a85.z((a85) z75Var2.V, vr0VarM);
                a85 a85Var2 = (a85) z75Var2.a();
                w9 w9Var2 = (w9) x9Var2.r();
                w9Var2.g(i2, a85Var2);
                return w9Var2.a();
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                v9 v9Var = (v9) this.Z;
                fy9.e(obj);
                vy3 vy3VarW = v9Var.w();
                vy3VarW.getClass();
                j21 j21Var = (j21) obj3;
                Iterator it4 = vy3VarW.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        i2 = -1;
                    } else if (((vc3) it4.next()).m0() != e58.p(j21Var)) {
                        i2++;
                    }
                }
                if (i2 == -1) {
                    return v9Var;
                }
                vc3 vc3Var = (vc3) v9Var.w().get(i2);
                u9 u9Var = (u9) v9Var.r();
                uc3 uc3Var = (uc3) vc3Var.r();
                uc3Var.c();
                vc3.G((vc3) uc3Var.V, (String) obj2);
                u9Var.f(i2, (vc3) uc3Var.a());
                return u9Var.a();
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                fy9.e(obj);
                od2 od2Var = (od2) obj2;
                tw6 tw6Var = (tw6) obj3;
                for (uz4 uz4Var : (Set) ((oy4) this.Z).getValue()) {
                    if (!((List) od2Var.b().e.U.getValue()).contains(uz4Var) && !tw6Var.contains(uz4Var)) {
                        od2Var.b().c(uz4Var);
                    }
                }
                return mm7Var;
            default:
                List list = (List) obj3;
                tw6 tw6Var2 = (tw6) obj2;
                fy9.e(obj);
                if (((w41) this.Z).i.getValue() == null) {
                    tw6Var2.getClass();
                    if (!oz3.d(os9.e(tw6Var2).c, list)) {
                        tw6Var2.clear();
                        tw6Var2.addAll(list);
                    }
                }
                return mm7Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cs(Object obj, Object obj2, rp1 rp1Var, int i) {
        super(2, rp1Var);
        this.Y = i;
        this.a0 = obj;
        this.b0 = obj2;
    }
}
