package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fq0 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ qz6 V;

    public /* synthetic */ fq0(qz6 qz6Var, int i) {
        this.U = i;
        this.V = qz6Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        qz6 qz6Var = this.V;
        switch (i) {
            case 0:
                return (rs1) qz6Var.getValue();
            case 1:
                return (rs1) qz6Var.getValue();
            case 2:
                return (rs1) qz6Var.getValue();
            case 3:
                return (rs1) qz6Var.getValue();
            case 4:
                return (rs1) qz6Var.getValue();
            case 5:
                return (rs1) qz6Var.getValue();
            case 6:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 7:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 8:
                return (rs1) qz6Var.getValue();
            case 9:
                return (rs1) qz6Var.getValue();
            case 10:
                return (rs1) qz6Var.getValue();
            case 11:
                float fFloatValue = ((Number) qz6Var.getValue()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
            case 12:
                return (ch2) qz6Var.getValue();
            case 13:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 14:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 15:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 16:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 17:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 18:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 19:
                return Float.valueOf(((Number) qz6Var.getValue()).floatValue());
            case 20:
                List list = (List) qz6Var.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (oz3.d(((uz4) obj).V.U, "composable")) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            case 21:
                return Float.valueOf(ti9.d(((Number) qz6Var.getValue()).floatValue()));
            case 22:
                return Float.valueOf(ti9.d(((Number) qz6Var.getValue()).floatValue()));
            case 23:
                return Float.valueOf(ti9.d(((Number) qz6Var.getValue()).floatValue()));
            case 24:
                return Float.valueOf(ti9.d(((Number) qz6Var.getValue()).floatValue()));
            case 25:
                return new p95(((p95) qz6Var.getValue()).a);
            case 26:
                em emVar = kk6.a;
                return new p95(((p95) qz6Var.getValue()).a);
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                return (rs1) qz6Var.getValue();
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                return (rs1) qz6Var.getValue();
            default:
                return (rs1) qz6Var.getValue();
        }
    }
}
