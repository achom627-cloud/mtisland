package defpackage;

import com.pryshedko.mtisland.AppActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rh implements x83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ oy4 V;

    public /* synthetic */ rh(oy4 oy4Var, int i) {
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
                c64 c64Var = (c64) oy4Var.getValue();
                if (c64Var != null) {
                    return c64Var;
                }
                yv3.d("Required value was null.");
                ev2.q();
                return null;
            case 1:
                int i2 = AppActivity.z0;
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 2:
                int i3 = AppActivity.z0;
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 3:
                c64 c64Var2 = (c64) oy4Var.getValue();
                if (c64Var2 != null) {
                    return c64Var2;
                }
                yv3.d("Required value was null.");
                ev2.q();
                return null;
            case 4:
                oy4Var.setValue(Boolean.valueOf(!((Boolean) oy4Var.getValue()).booleanValue()));
                return mm7Var;
            case 5:
                paa.d(oy4Var, 10);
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
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 10:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 11:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 12:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 13:
                return Long.valueOf(((Number) oy4Var.getValue()).longValue());
            case 14:
                Boolean bool = (Boolean) oy4Var.getValue();
                bool.booleanValue();
                return bool;
            case 15:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 16:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 17:
                return (ch5) ((x83) oy4Var.getValue()).c();
            case 18:
                ((x83) oy4Var.getValue()).c();
                return mm7Var;
            case 19:
                ((x83) oy4Var.getValue()).c();
                return mm7Var;
            case 20:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 21:
                oy4Var.setValue(Boolean.TRUE);
                return mm7Var;
            case 22:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 23:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 24:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 25:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case 26:
                oy4Var.setValue(Boolean.FALSE);
                return mm7Var;
            case a85.ANIM_SPEED_LEFT_FIELD_NUMBER /* 27 */:
                oy4Var.setValue(Boolean.FALSE);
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
