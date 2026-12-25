package defpackage;

import android.app.Activity;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class ag1 implements p93 {
    public final /* synthetic */ int U = 0;
    public final /* synthetic */ List V;
    public final /* synthetic */ dt7 W;
    public final /* synthetic */ oy4 X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;
    public final /* synthetic */ Object b0;
    public final /* synthetic */ Object c0;

    public ag1(List list, qz6 qz6Var, zf zfVar, dt7 dt7Var, WidgetPickerActivity widgetPickerActivity, Activity activity, cl4 cl4Var, oy4 oy4Var) {
        this.V = list;
        this.Y = qz6Var;
        this.Z = zfVar;
        this.W = dt7Var;
        this.a0 = widgetPickerActivity;
        this.b0 = activity;
        this.c0 = cl4Var;
        this.X = oy4Var;
    }

    @Override // defpackage.p93
    public final Object s(Object obj, Object obj2, Object obj3, Object obj4) {
        long j;
        ra3 ra3Var;
        m04 m04Var;
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.X;
        Object obj5 = this.Z;
        List list = this.V;
        Object obj6 = this.a0;
        Object obj7 = this.Y;
        dt7 dt7Var = this.W;
        lo8 lo8Var = wk1.a;
        Object obj8 = this.b0;
        Object obj9 = this.c0;
        switch (i) {
            case 0:
                cg1 cg1Var = (cg1) obj7;
                q74 q74Var = (q74) obj;
                int iIntValue = ((Number) obj2).intValue();
                ra3 ra3Var2 = (ra3) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i2 = (iIntValue2 & 6) == 0 ? iIntValue2 | (ra3Var2.f(q74Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= ra3Var2.d(iIntValue) ? 32 : 16;
                }
                if (!ra3Var2.R(i2 & 1, (i2 & 147) != 146)) {
                    ra3Var2.U();
                } else {
                    long j2 = ((ef1) list.get(iIntValue)).a;
                    ra3Var2.a0(559925171);
                    boolean zC = ef1.c(j2, (ef1) oy4Var.getValue());
                    boolean zH = ra3Var2.h(dt7Var) | ra3Var2.h(cg1Var) | ra3Var2.e(j2);
                    Object objO = ra3Var2.O();
                    if (zH || objO == lo8Var) {
                        j = j2;
                        ra3Var = ra3Var2;
                        objO = new zf1(j, cg1Var, (oy4) obj5, this.X, (fi5) obj6, (fi5) obj8, (fi5) obj9, this.W);
                        ra3Var.k0(objO);
                    } else {
                        ra3Var = ra3Var2;
                        j = j2;
                    }
                    d19.e(0, j, (x83) objO, ra3Var, zC);
                    ra3Var.p(false);
                }
                break;
            default:
                q74 q74Var2 = (q74) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                ra3 ra3Var3 = (ra3) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                cl4 cl4Var = (cl4) obj9;
                Activity activity = (Activity) obj8;
                qz6 qz6Var = (qz6) obj7;
                WidgetPickerActivity widgetPickerActivity = (WidgetPickerActivity) obj6;
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (ra3Var3.f(q74Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= ra3Var3.d(iIntValue3) ? 32 : 16;
                }
                if (!ra3Var3.R(i3 & 1, (i3 & 147) != 146)) {
                    ra3Var3.U();
                } else {
                    ch5 ch5Var = (ch5) list.get(iIntValue3);
                    ra3Var3.a0(-302080364);
                    m04 m04Var2 = m04.V;
                    m04 m04Var3 = m04.W;
                    if (iIntValue3 == 0 && ((List) qz6Var.getValue()).size() == 1) {
                        m04Var = m04.X;
                    } else if (iIntValue3 == 0) {
                        m04Var = m04.U;
                    } else {
                        m04Var = iIntValue3 == ((List) qz6Var.getValue()).size() - 1 ? m04Var3 : m04Var2;
                    }
                    lu4 lu4VarM = ze9.m(iu4.b, 0.0f, (m04Var == m04Var2 || m04Var == m04Var3) ? 2.0f : 0.0f, 0.0f, 0.0f, 13);
                    sx7 sx7Var = (sx7) ch5Var.U;
                    boolean zBooleanValue = ((Boolean) ch5Var.V).booleanValue();
                    zf zfVar = (zf) obj5;
                    boolean zH2 = ra3Var3.h(dt7Var) | ra3Var3.h(widgetPickerActivity) | ra3Var3.h(ch5Var);
                    Object objO2 = ra3Var3.O();
                    if (zH2 || objO2 == lo8Var) {
                        objO2 = new h5(4, dt7Var, widgetPickerActivity, ch5Var);
                        ra3Var3.k0(objO2);
                    }
                    x83 x83Var = (x83) objO2;
                    boolean zH3 = ra3Var3.h(widgetPickerActivity) | ra3Var3.h(activity) | ra3Var3.h(cl4Var);
                    Object objO3 = ra3Var3.O();
                    if (zH3 || objO3 == lo8Var) {
                        objO3 = new mx7(widgetPickerActivity, oy4Var, activity, cl4Var);
                        ra3Var3.k0(objO3);
                    }
                    sj8.a(lu4VarM, sx7Var, zBooleanValue, zfVar, m04Var, x83Var, (z83) objO3, ra3Var3, 64);
                    ra3Var3.p(false);
                }
                break;
        }
        return mm7Var;
    }

    public ag1(List list, dt7 dt7Var, cg1 cg1Var, oy4 oy4Var, fi5 fi5Var, fi5 fi5Var2, fi5 fi5Var3, oy4 oy4Var2) {
        this.V = list;
        this.W = dt7Var;
        this.Y = cg1Var;
        this.X = oy4Var;
        this.a0 = fi5Var;
        this.b0 = fi5Var2;
        this.c0 = fi5Var3;
        this.Z = oy4Var2;
    }
}
