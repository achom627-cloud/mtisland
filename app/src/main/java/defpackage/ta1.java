package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ta1 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ ta1(fn3 fn3Var) {
        this.U = 26;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        int i2 = 2;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                oi7 oi7Var = (oi7) obj;
                oi7Var.getClass();
                li5 li5Var = (li5) oi7Var;
                li5Var.j0 = false;
                o1a.c(li5Var);
                return Boolean.FALSE;
            case 1:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            case 2:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            case 3:
                ((zk6) obj).getClass();
                return mm7Var;
            case 4:
                ((zk6) obj).getClass();
                return mm7Var;
            case 5:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.r(0.65f);
                v66Var.s(0.65f);
                return mm7Var;
            case 6:
                qk1 qk1Var = (qk1) obj;
                u64 u64Var = qk1Var instanceof u64 ? (u64) qk1Var : null;
                if (u64Var != null && u64Var.K0) {
                    vv3.b("Apply is called on deactivated node " + qk1Var);
                }
                return mm7Var;
            case 7:
                return Boolean.valueOf(!(((ju4) obj) instanceof vk1));
            case 8:
                qk5 qk5Var = (qk5) obj;
                ql1 ql1Var = jl3.a;
                qk5Var.getClass();
                View view = ((uu7) h39.c(qk5Var, ql1Var)).a;
                while (view != null) {
                    Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
                    if (tag != null) {
                        return tag;
                    }
                    ViewParent viewParentB = s09.b(view);
                    view = viewParentB instanceof View ? (View) viewParentB : null;
                }
                return null;
            case 9:
                return Integer.valueOf((int) (((Integer) obj).intValue() * 0.1f));
            case 10:
                mk mkVar = (mk) obj;
                mkVar.getClass();
                return mkVar.a(new bp1(ts2.m(u2a.f(350, 0, nm2.b, 2), new ta1(11)).a(ts2.e(u2a.f(350, 0, nm2.a, 2), 2)), ts2.g(u2a.f(200, 0, nm2.c, 2), 2)), ln4.d(2));
            case 11:
                return Integer.valueOf(((Integer) obj).intValue() / 4);
            case 12:
                hc1 hc1Var = (hc1) obj;
                hc1Var.getClass();
                oo1 oo1Var = (oo1) hc1Var.b;
                ArrayList arrayList = oo1Var.b;
                Set set = oo1Var.a;
                hc1Var.a(hu4.c0, new qo1(hc1Var, null, arrayList, set));
                hc1Var.a(sv4.c0, new ro1(hc1Var, null, arrayList, set));
                return mm7Var;
            case 13:
                no1 no1Var = (no1) obj;
                no1Var.getClass();
                return no1Var.a.toString();
            case 14:
                String str = (String) obj;
                str.getClass();
                return i4a.c(str);
            case 15:
                vq1 vq1Var = (vq1) obj;
                if (vq1Var instanceof zq1) {
                    return (zq1) vq1Var;
                }
                return null;
            case 16:
                ((zk6) obj).getClass();
                return mm7Var;
            case 17:
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(250, 0, null, 6), 2), ts2.g(u2a.f(250, 0, null, 6), 2));
            case 18:
                v66 v66Var2 = (v66) obj;
                v66Var2.getClass();
                v66Var2.j(1);
                return mm7Var;
            case 19:
                v66 v66Var3 = (v66) obj;
                v66Var3.getClass();
                v66Var3.j(1);
                return mm7Var;
            case 20:
                v66 v66Var4 = (v66) obj;
                v66Var4.getClass();
                v66Var4.j(1);
                return mm7Var;
            case 21:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 22:
                ((Context) obj).getClass();
                return kr2.U;
            case 23:
                o14 o14Var = (o14) obj;
                o14Var.getClass();
                o14Var.b = true;
                o14Var.a = true;
                return mm7Var;
            case 24:
                return obj instanceof Object[] ? bt.D((Object[]) obj, "[", "]", new ta1(24), 25) : String.valueOf(obj);
            case 25:
                List list = (List) obj;
                Object obj2 = list.get(0);
                obj2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = list.get(1);
                obj3.getClass();
                return new v92(iIntValue, ((Float) obj3).floatValue(), new pp0(1, list));
            case 26:
                tm3 tm3Var = (tm3) obj;
                tm3Var.getClass();
                tm3Var.c = false;
                tm3Var.a.add(new iz1(i2, null == true ? 1 : 0));
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                j94 j94Var = (j94) obj;
                j94Var.getClass();
                j94.g(j94Var, null, new ij1(223509824, true, new wj1(10)), 3);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                o14 o14Var2 = (o14) obj;
                o14Var2.getClass();
                o14Var2.b = true;
                return mm7Var;
            default:
                tz4 tz4Var = (tz4) obj;
                tz4Var.getClass();
                tz4Var.a.W = f15.a;
                tz4Var.a(0);
                return mm7Var;
        }
    }

    public /* synthetic */ ta1(int i) {
        this.U = i;
    }
}
