package defpackage;

import com.pryshedko.mtisland.AppActivity;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sh implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ sh(oy4 oy4Var, int i) {
        this.U = i;
        this.V = oy4Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                oy4Var.setValue((c64) obj);
                return mm7Var;
            case 1:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                int i2 = AppActivity.z0;
                oy4Var.setValue(bool);
                return mm7Var;
            case 2:
                oy4Var.setValue((c64) obj);
                return mm7Var;
            case 3:
                oy4Var.setValue(Integer.valueOf((int) (((tx3) obj).a >> 32)));
                return mm7Var;
            case 4:
                p95 p95Var = (p95) obj;
                String str = ba0.a;
                x16 x16VarA = pt0.a((rs1) ((x83) oy4Var.getValue()).c());
                float fB = xu9.b(Float.intBitsToFloat((int) (p95Var.a >> 32)), x16VarA.a, x16VarA.c);
                return new p95((((long) Float.floatToRawIntBits(xu9.b(Float.intBitsToFloat((int) (p95Var.a & 4294967295L)), x16VarA.b, x16VarA.d))) & 4294967295L) | (((long) Float.floatToRawIntBits(fB)) << 32));
            case 5:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                oy4Var.setValue(bool2);
                return mm7Var;
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue == ((Boolean) oy4Var.getValue()).booleanValue()) {
                    zBooleanValue = !zBooleanValue;
                }
                oy4Var.setValue(Boolean.valueOf(zBooleanValue));
                return mm7Var;
            case 7:
                Boolean bool3 = (Boolean) obj;
                if (((Boolean) oy4Var.getValue()).booleanValue() != bool3.booleanValue()) {
                    oy4Var.setValue(bool3);
                }
                return mm7Var;
            case 8:
                x83 x83Var = (x83) obj;
                x83Var.getClass();
                oy4Var.setValue(x83Var);
                return mm7Var;
            case 9:
                ((z83) oy4Var.getValue()).n(Float.valueOf(xu9.b(((Float) obj).floatValue() * 360.0f, 0.0f, 360.0f)));
                return Boolean.TRUE;
            case 10:
                oy4Var.setValue(Integer.valueOf((int) (((tx3) obj).a >> 32)));
                return mm7Var;
            case 11:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 12:
                oy4Var.setValue(new tx3(((tx3) obj).a));
                return mm7Var;
            case 13:
                String str2 = (String) obj;
                str2.getClass();
                oy4Var.setValue(str2);
                return mm7Var;
            case 14:
                String str3 = (String) obj;
                str3.getClass();
                oy4Var.setValue(str3);
                return mm7Var;
            case 15:
                String str4 = (String) obj;
                str4.getClass();
                oy4Var.setValue(str4);
                return mm7Var;
            case 16:
                String str5 = (String) obj;
                str5.getClass();
                oy4Var.setValue(str5);
                return mm7Var;
            case 17:
                a55 a55Var = (a55) obj;
                a55Var.getClass();
                oy4Var.setValue(a55Var);
                return mm7Var;
            case 18:
                String str6 = (String) obj;
                str6.getClass();
                oy4Var.setValue(str6);
                return mm7Var;
            case 19:
                Integer num = (Integer) obj;
                ih5 ih5Var = (ih5) df1.I(num.intValue(), (List) oy4Var.getValue());
                return ih5Var != null ? ih5Var.a : num;
            case 20:
                oy4Var.setValue((c64) obj);
                return mm7Var;
            case 21:
                String str7 = (String) obj;
                str7.getClass();
                oy4Var.setValue(str7);
                return mm7Var;
            case 22:
                String str8 = (String) obj;
                str8.getClass();
                oy4Var.setValue(str8);
                return mm7Var;
            case 23:
                sc7 sc7Var = (sc7) obj;
                sc7Var.getClass();
                oy4Var.setValue(sc7Var);
                return mm7Var;
            case 24:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((z83) oy4Var.getValue()).n(f)).floatValue());
            case 25:
                ((z83) oy4Var.getValue()).n((p95) obj);
                return mm7Var;
            case 26:
                oy4Var.setValue((c64) obj);
                return mm7Var;
            default:
                oy4Var.setValue(new p95(((c64) obj).c(0L)));
                return mm7Var;
        }
    }
}
