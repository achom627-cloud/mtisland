package defpackage;

import com.pryshedko.mtisland.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class in0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ Object a0;

    public /* synthetic */ in0(zz0 zz0Var, oy4 oy4Var, zz0 zz0Var2, oy4 oy4Var2, oy4 oy4Var3, gi5 gi5Var) {
        this.U = 0;
        this.V = zz0Var;
        this.X = oy4Var;
        this.W = zz0Var2;
        this.Y = oy4Var2;
        this.Z = oy4Var3;
        this.a0 = gi5Var;
    }

    @Override // defpackage.x83
    public final Object c() throws IOException {
        int i = this.U;
        boolean z = false;
        mm7 mm7Var = mm7.a;
        Object obj = this.a0;
        Object obj2 = this.X;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.W;
        Object obj6 = this.V;
        switch (i) {
            case 0:
                zz0 zz0Var = (zz0) obj6;
                zz0 zz0Var2 = (zz0) obj5;
                oy4 oy4Var = (oy4) obj4;
                oy4 oy4Var2 = (oy4) obj3;
                gi5 gi5Var = (gi5) obj;
                if (((ch5) ((oy4) obj2).getValue()) != null) {
                    if (zz0Var != null) {
                        un0.c(oy4Var2, gi5Var, new it5(un0.b(zz0Var, zz0Var2, oy4Var), (zz0) oy4Var.getValue()));
                    } else {
                        un0.c(oy4Var2, gi5Var, new ft5(un0.b(zz0Var, zz0Var2, oy4Var)));
                    }
                }
                return mm7Var;
            case 1:
                yv5 yv5Var = (yv5) obj2;
                q05 q05Var = (q05) obj4;
                String str = (String) obj3;
                dt7 dt7Var = (dt7) obj;
                if (((sd6) obj6).a(((vd6) obj5).a)) {
                    yv5Var.e(new sn5(16));
                    xq7.T(q05Var, str, false);
                } else {
                    dt7Var.e();
                    xq7.I(yv5Var, new xi5(yv5Var, new tl7(R.string.profile_edit_warning_message), (rp1) null, 2));
                }
                return mm7Var;
            case 2:
                ga6 ga6Var = (ga6) obj6;
                db6 db6Var = (db6) obj5;
                ka6 ka6Var = (ka6) obj2;
                String str2 = (String) obj4;
                Object[] objArr = (Object[]) obj;
                boolean z2 = true;
                if (ga6Var.V != ka6Var) {
                    ga6Var.V = ka6Var;
                    z = true;
                }
                if (oz3.d(ga6Var.W, str2)) {
                    z2 = z;
                } else {
                    ga6Var.W = str2;
                }
                ga6Var.U = db6Var;
                ga6Var.X = obj3;
                ga6Var.Y = objArr;
                ja6 ja6Var = ga6Var.Z;
                if (ja6Var != null && z2) {
                    ((uu4) ja6Var).X();
                    ga6Var.Z = null;
                    ga6Var.d();
                }
                return mm7Var;
            case 3:
                return Boolean.valueOf(((u47) obj6).a((t47) obj5, (ArrayList) obj2, (LinkedHashMap) obj4, (List) obj3, (ArrayList) obj));
            default:
                ji4 ji4Var = (ji4) obj5;
                x83 x83Var = (x83) obj4;
                gr1 gr1Var = (gr1) obj3;
                oy4 oy4Var3 = (oy4) obj2;
                lj ljVar = (lj) obj;
                if (((Integer) obj6) == null || ji4Var == null) {
                    x83Var.c();
                } else if (!((Boolean) oy4Var3.getValue()).booleanValue()) {
                    oy4Var3.setValue(Boolean.TRUE);
                    t7a.e(gr1Var, null, null, new zx5(ljVar, ji4Var, x83Var, (rp1) null, 20), 3);
                }
                return mm7Var;
        }
    }

    public /* synthetic */ in0(Integer num, ji4 ji4Var, x83 x83Var, gr1 gr1Var, oy4 oy4Var, lj ljVar) {
        this.U = 4;
        this.V = num;
        this.W = ji4Var;
        this.Y = x83Var;
        this.Z = gr1Var;
        this.X = oy4Var;
        this.a0 = ljVar;
    }

    public /* synthetic */ in0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
        this.X = obj3;
        this.Y = obj4;
        this.Z = obj5;
        this.a0 = obj6;
    }
}
