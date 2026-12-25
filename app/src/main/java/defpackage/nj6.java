package defpackage;

import com.pryshedko.mtisland.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nj6 implements n93 {
    public final /* synthetic */ int U;

    public /* synthetic */ nj6(int i) {
        this.U = i;
    }

    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i = this.U;
        int i2 = 4;
        sv4 sv4Var = as9.a;
        mm7 mm7Var = mm7.a;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                if1 if1Var = (if1) obj2;
                if1Var.getClass();
                return if1Var.a + "_" + iIntValue;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                if1 if1Var2 = (if1) obj2;
                if1Var2.getClass();
                return if1Var2.a + "_" + iIntValue2;
            case 2:
                return u2a.e(0.68f, 400.0f, null, 4);
            case 3:
                Collection collection = (List) obj;
                List list = (List) obj2;
                if (collection == null) {
                    collection = kr2.U;
                }
                return df1.U(collection, list);
            case 4:
                List list2 = (List) obj;
                List list3 = (List) obj2;
                if (list2 == null) {
                    return list3;
                }
                ArrayList arrayList = new ArrayList(list2);
                arrayList.addAll(list3);
                return arrayList;
            case 5:
                Float f = (Float) obj;
                ((Float) obj2).floatValue();
                return f;
            case 6:
                throw new IllegalStateException("merge function called on unmergeable property IsPopup. A popup should not be a child of a clickable/focusable node.");
            case 7:
                throw new IllegalStateException("merge function called on unmergeable property IsDialog. A dialog should not be a child of a clickable/focusable node.");
            case 8:
                return (y76) obj;
            case 9:
                return (String) obj;
            case 10:
                return (mm7) obj;
            case 11:
                List list4 = (List) obj;
                List list5 = (List) obj2;
                if (list4 == null) {
                    return list5;
                }
                ArrayList arrayList2 = new ArrayList(list4);
                arrayList2.addAll(list5);
                return arrayList2;
            case 12:
                return (mo6) obj;
            case 13:
                throw new IllegalStateException("merge function called on unmergeable property PaneTitle.");
            case 14:
                return (hp1) obj;
            case 15:
                return (nd) obj;
            case 16:
                return (ne) obj;
            case 17:
                Boolean bool = (Boolean) obj;
                ((Boolean) obj2).booleanValue();
                return bool;
            case 18:
                if (obj != null || obj2 != null) {
                    e83.s();
                }
                return null;
            case 19:
                return obj == null ? obj2 : obj;
            case 20:
                sk6 sk6Var = (sk6) obj2;
                Object objValueOf = Float.valueOf(0.0f);
                nk6 nk6Var = ((sk6) obj).d;
                yk6 yk6Var = wk6.u;
                Object objG = nk6Var.U.g(yk6Var);
                if (objG == null) {
                    objG = objValueOf;
                }
                float fFloatValue = ((Number) objG).floatValue();
                Object objG2 = sk6Var.d.U.g(yk6Var);
                if (objG2 != null) {
                    objValueOf = objG2;
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objValueOf).floatValue()));
            case 21:
                pb1 pb1Var = (pb1) obj;
                List list6 = (List) obj2;
                pb1Var.getClass();
                list6.getClass();
                ArrayList arrayListG = e2a.g(sv4Var, list6, true);
                arrayListG.getClass();
                return e2a.d(pb1Var, arrayListG, new pp0(3, list6));
            case 22:
                pb1 pb1Var2 = (pb1) obj;
                List list7 = (List) obj2;
                pb1Var2.getClass();
                list7.getClass();
                ArrayList arrayListG2 = e2a.g(sv4Var, list7, true);
                arrayListG2.getClass();
                p34 p34VarD = e2a.d(pb1Var2, arrayListG2, new pp0(i2, list7));
                if (p34VarD != null) {
                    return u7a.b(p34VarD);
                }
                return null;
            case 23:
                return ((sq6) obj2).c();
            case 24:
                ra3 ra3Var = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (ra3Var.R(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    s4a.a(R.drawable.ic_side_arcs, 0, ra3Var, ze9.m(iu4.b, 0.0f, 0.0f, 16.0f, 0.0f, 11));
                } else {
                    ra3Var.U();
                }
                return mm7Var;
            case 25:
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var2.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    nc7.b(p6a.c(R.string.multiple_cards_swipe_replace_title, ra3Var2), null, 0L, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, null, ra3Var2, 0, 0, 262142);
                } else {
                    ra3Var2.U();
                }
                return mm7Var;
            case 26:
                ((Float) obj2).floatValue();
                ((lq5) obj).a();
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return Integer.valueOf(((nn4) obj).g(((Integer) obj2).intValue()));
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return Integer.valueOf(((nn4) obj).e0(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((nn4) obj).X(((Integer) obj2).intValue()));
        }
    }
}
