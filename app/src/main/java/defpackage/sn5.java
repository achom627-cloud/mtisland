package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sn5 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ sn5(c86 c86Var) {
        this.U = 22;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0254  */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        String str;
        int i = this.U;
        px6 px6Var = null;
        px6Var = null;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                k21 k21Var = (k21) obj;
                k21Var.getClass();
                return lp5.b(k21Var);
            case 1:
                k21 k21Var2 = (k21) obj;
                k21Var2.getClass();
                i07 i07Var = lp5.a;
                return qz8.l(k21Var2.T0, k21Var2.k0);
            case 2:
                ((ob6) obj).getClass();
                return mm7Var;
            case 3:
                ((ob6) obj).getClass();
                return mm7Var;
            case 4:
                ao5 ao5Var = (ao5) obj;
                if (ao5Var != null) {
                    return ao5Var.d;
                }
                return null;
            case 5:
                w64 w64Var = (w64) obj;
                w64Var.getClass();
                w64Var.a();
                lj2.h0(w64Var, new lz5(qz8.l(new ef1(ef1.i), new ef1(ef1.b(0.25f, ef1.b))), null, 9205357640488583168L, ht6.c(w64Var.U.d()) * 0.45f), 0L, 0L, 0.0f, null, 0, 126);
                return mm7Var;
            case 6:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(-1139176559, true, new wj1(20)), 3);
                j94.g(j94Var, null, new ij1(-535501638, true, new wj1(21)), 3);
                j94.g(j94Var, null, new ij1(-190938279, true, new wj1(22)), 3);
                j94.g(j94Var, null, new ij1(153625080, true, new wj1(23)), 3);
                return mm7Var;
            case 7:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.e(u2a.f(220, 0, nm2.b, 2), 2), ts2.g(u2a.f(180, 0, nm2.c, 2), 2)), ln4.d(2));
            case 8:
                ((zk6) obj).getClass();
                return mm7Var;
            case 9:
                nr5 nr5Var = (nr5) obj;
                if (nr5Var.isAttachedToWindow()) {
                    nr5Var.r();
                }
                return mm7Var;
            case 10:
                ((Context) obj).getClass();
                return kr2.U;
            case 11:
                mk mkVar2 = (mk) obj;
                mkVar2.getClass();
                return mkVar2.a(new bp1(ts2.e(u2a.f(240, 80, null, 4), 2).a(ts2.h(u2a.f(320, 80, null, 4), 0.9f, 4)), ts2.g(u2a.f(140, 0, null, 6), 2).a(ts2.i(u2a.f(180, 0, null, 6), 0.9f, 4))), ln4.d(2));
            case 12:
                lt5 lt5Var = (lt5) obj;
                if (lt5Var != null) {
                    return lt5Var.a;
                }
                return null;
            case 13:
                return uu5.b;
            case 14:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain"), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i2);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                }
                return arrayList;
            case 15:
                vd6 vd6Var = (vd6) obj;
                vd6Var.getClass();
                return vd6.b(vd6Var, null, !vd6Var.b, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217725);
            case 16:
                vd6 vd6Var2 = (vd6) obj;
                vd6Var2.getClass();
                return vd6.b(vd6Var2, null, true, 0, 0, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0, null, 0.0f, null, false, null, null, false, null, null, false, false, false, null, null, 134217725);
            case 17:
                q44 q44Var = (q44) obj;
                q44Var.a = 6000;
                Float fValueOf = Float.valueOf(90.0f);
                q44Var.a(fValueOf, 300).b = new ns1(0.05f, 0.7f, 0.1f, 1.0f);
                q44Var.a(fValueOf, 1500);
                Float fValueOf2 = Float.valueOf(180.0f);
                q44Var.a(fValueOf2, 1800);
                q44Var.a(fValueOf2, 3000);
                Float fValueOf3 = Float.valueOf(270.0f);
                q44Var.a(fValueOf3, 3300);
                q44Var.a(fValueOf3, 4500);
                Float fValueOf4 = Float.valueOf(360.0f);
                q44Var.a(fValueOf4, 4800);
                q44Var.a(fValueOf4, 6000);
                return mm7Var;
            case 18:
                xk6.j((zk6) obj, bw5.d);
                return mm7Var;
            case 19:
                ((List) obj).getClass();
                return mm7Var;
            case 20:
                w08 w08Var = (w08) obj;
                w08Var.getClass();
                aj5 aj5Var = l56.Z;
                return Boolean.valueOf(fa6.b(w08Var.a));
            case 21:
                return new g76();
            case 22:
                ((e82) obj).getClass();
                throw new q45(0);
            case 23:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.p(-90.0f);
                return mm7Var;
            case 24:
                return new ia6((Map) obj);
            case 25:
                return obj;
            case 26:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                z83 z83Var = (z83) ib6.h.W;
                Boolean bool = Boolean.FALSE;
                px6 px6Var2 = (oz3.d(obj2, bool) || obj2 == null) ? null : (px6) z83Var.n(obj2);
                Object obj3 = list.get(1);
                px6 px6Var3 = (oz3.d(obj3, bool) || obj3 == null) ? null : (px6) z83Var.n(obj3);
                Object obj4 = list.get(2);
                px6 px6Var4 = (oz3.d(obj4, bool) || obj4 == null) ? null : (px6) z83Var.n(obj4);
                Object obj5 = list.get(3);
                if (!oz3.d(obj5, bool) && obj5 != null) {
                    px6Var = (px6) z83Var.n(obj5);
                }
                return new vc7(px6Var2, px6Var3, px6Var4, px6Var);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                obj.getClass();
                List list2 = (List) obj;
                Object obj6 = list2.get(1);
                List list3 = (oz3.d(obj6, Boolean.FALSE) || obj6 == null) ? null : (List) ((z83) ib6.a.W).n(obj6);
                Object obj7 = list2.get(0);
                String str2 = obj7 != null ? (String) obj7 : null;
                str2.getClass();
                return new nm(list3, str2);
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                obj.getClass();
                return new ga7(((Integer) obj).intValue());
            default:
                obj.getClass();
                List list4 = (List) obj;
                return new dc7(((Number) list4.get(0)).floatValue(), ((Number) list4.get(1)).floatValue());
        }
    }

    public /* synthetic */ sn5(int i) {
        this.U = i;
    }
}
