package defpackage;

import android.view.autofill.AutofillValue;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mq1 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ nq1 V;

    public /* synthetic */ mq1(nq1 nq1Var, zk6 zk6Var) {
        this.U = 3;
        this.V = nq1Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        StringBuilder sb = null;
        boolean z = true;
        nq1 nq1Var = this.V;
        switch (i) {
            case 0:
                ji5 ji5Var = nq1Var.m0.t;
                Boolean bool = Boolean.TRUE;
                ji5Var.setValue(bool);
                nq1Var.m0.s.setValue(bool);
                hb4 hb4Var = nq1Var.m0;
                AutofillValue autofillValue = ((ne) obj).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                nq1.a1(hb4Var, (String) textValue, nq1Var.n0);
                return bool;
            case 1:
                List list = (List) obj;
                if (nq1Var.m0.d() != null) {
                    tc7 tc7VarD = nq1Var.m0.d();
                    tc7VarD.getClass();
                    list.add(tc7VarD.a);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                nq1.a1(nq1Var.m0, ((nm) obj).V, nq1Var.n0);
                return Boolean.TRUE;
            default:
                nm nmVar = (nm) obj;
                if (nq1Var.n0) {
                    jc7 jc7Var = nq1Var.m0.e;
                    if (jc7Var != null) {
                        List listL = qz8.l(new c03(), new zh1(nmVar, 1));
                        hb4 hb4Var2 = nq1Var.m0;
                        ds1 ds1Var = hb4Var2.d;
                        bq1 bq1Var = hb4Var2.v;
                        ac7 ac7VarR = ds1Var.r(listL);
                        jc7Var.a(null, ac7VarR);
                        bq1Var.n(ac7VarR);
                    } else {
                        ac7 ac7Var = nq1Var.l0;
                        String str = ac7Var.a.V;
                        long j = ac7Var.b;
                        int i2 = ad7.c;
                        int i3 = (int) (j >> 32);
                        int i4 = (int) (j & 4294967295L);
                        str.getClass();
                        nmVar.getClass();
                        if (i4 >= i3) {
                            sb = new StringBuilder();
                            sb.append((CharSequence) str, 0, i3);
                            sb.append((CharSequence) nmVar);
                            sb.append((CharSequence) str, i4, str.length());
                        } else {
                            ev2.j(kq5.k(i4, i3, "End index (", ") is less than start index (", ")."));
                        }
                        String string = sb.toString();
                        int length = nmVar.V.length() + ((int) (nq1Var.l0.b >> 32));
                        nq1Var.m0.v.n(new ac7(string, faa.a(length, length), 4));
                    }
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ mq1(nq1 nq1Var, int i) {
        this.U = i;
        this.V = nq1Var;
    }
}
