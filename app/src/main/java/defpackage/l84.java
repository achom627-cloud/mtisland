package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l84 implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ l84(oy4 oy4Var, int i) {
        this.U = i;
        this.V = oy4Var;
    }

    @Override // defpackage.x83
    public final Object c() {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        oy4 oy4Var = this.V;
        switch (i) {
            case 0:
                return (k84) ((x83) oy4Var.getValue()).c();
            case 1:
                return new j94((z83) oy4Var.getValue());
            case 2:
                return new ea4((z83) oy4Var.getValue());
            case 3:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 4:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 5:
                if (((Number) oy4Var.getValue()).intValue() != 0) {
                    oy4Var.setValue(Integer.valueOf(((Number) oy4Var.getValue()).intValue() - 1));
                }
                return mm7Var;
            case 6:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 7:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 8:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 9:
                oy4Var.setValue(null);
                return mm7Var;
            case 10:
                oy4Var.setValue(null);
                return mm7Var;
            case 11:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 12:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 13:
                oy4Var.setValue(null);
                return mm7Var;
            case 14:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 15:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 16:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 17:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 18:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 19:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 20:
                return Integer.valueOf(((List) oy4Var.getValue()).size());
            case 21:
                c64 c64Var = (c64) oy4Var.getValue();
                if (c64Var != null) {
                    return c64Var;
                }
                yv3.d("Required value was null.");
                ev2.q();
                return null;
            case 22:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 23:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 24:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 25:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 26:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case a85.ANIM_SPEED_RIGHT_FIELD_NUMBER /* 28 */:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            default:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
        }
    }
}
