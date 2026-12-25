package defpackage;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x55 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ q65 V;

    public /* synthetic */ x55(q65 q65Var, int i) {
        this.U = i;
        this.V = q65Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        q65 q65Var = this.V;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                rv7 rv7Var = rv7.a;
                rv7.c = str;
                q65Var.e.edit().putString("transcribe_language", str).apply();
                tz6 tz6Var = q65Var.t;
                tz6Var.l(null, Integer.valueOf(((Number) tz6Var.getValue()).intValue() + 1));
                tz6 tz6Var2 = q65Var.x;
                Boolean bool = Boolean.FALSE;
                tz6Var2.getClass();
                tz6Var2.l(null, bool);
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                dz6 dz6Var = q65Var.z;
                if (dz6Var != null) {
                    dz6Var.m(null);
                }
                tz6 tz6Var3 = q65Var.x;
                Boolean boolValueOf = Boolean.valueOf(!zBooleanValue);
                tz6Var3.getClass();
                tz6Var3.l(null, boolValueOf);
                if (!zBooleanValue) {
                    q65Var.z = t7a.e(lv9.b(q65Var), null, null, new i65(q65Var, null, 1), 3);
                }
                break;
        }
        return mm7.a;
    }
}
