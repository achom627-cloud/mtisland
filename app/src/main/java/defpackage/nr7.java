package defpackage;

import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class nr7 implements z83 {
    public final /* synthetic */ int U;

    public /* synthetic */ nr7(int i) {
        this.U = i;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) {
        int i = this.U;
        mm7 mm7Var = mm7.a;
        d64 d64Var = d64.U;
        switch (i) {
            case 0:
                em emVar = (em) obj;
                return new p95((((long) Float.floatToRawIntBits(emVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(emVar.a)) << 32));
            case 1:
                long j = ((lx3) obj).a;
                return new em((int) (j >> 32), (int) (j & 4294967295L));
            case 2:
                em emVar2 = (em) obj;
                return new lx3((((long) Math.round(emVar2.b)) & 4294967295L) | (((long) Math.round(emVar2.a)) << 32));
            case 3:
                long j2 = ((tx3) obj).a;
                return new em((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case 4:
                em emVar3 = (em) obj;
                int iRound = Math.round(emVar3.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(emVar3.b);
                return new tx3((((long) iRound) << 32) | (((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L));
            case 5:
                x16 x16Var = (x16) obj;
                return new gm(x16Var.a, x16Var.b, x16Var.c, x16Var.d);
            case 6:
                gm gmVar = (gm) obj;
                return new x16(gmVar.a, gmVar.b, gmVar.c, gmVar.d);
            case 7:
                return Float.valueOf(((dm) obj).a);
            case 8:
                q44 q44Var = (q44) obj;
                q44Var.getClass();
                q44Var.a = 1600;
                Float fValueOf = Float.valueOf(1.0f);
                p44 p44VarA = q44Var.a(fValueOf, 0);
                ns1 ns1Var = iv7.a;
                p44VarA.b = ns1Var;
                q44Var.a(Float.valueOf(0.72f), 420).b = ns1Var;
                q44Var.a(fValueOf, 980);
                return mm7Var;
            case 9:
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                v66Var.c(0.01f);
                return mm7Var;
            case 10:
                d64 d64Var2 = (d64) obj;
                d64Var2.getClass();
                return Float.valueOf(d64Var2 == d64Var ? 1.0f : -1.0f);
            case 11:
                d64 d64Var3 = (d64) obj;
                d64Var3.getClass();
                return Float.valueOf(d64Var3 != d64Var ? 1.0f : -1.0f);
            case 12:
                ((d64) obj).getClass();
                return Float.valueOf(1.0f);
            case 13:
                ((d64) obj).getClass();
                return Float.valueOf(-1.0f);
            case 14:
                float fFloatValue = ((Float) obj).floatValue();
                return Float.valueOf((fFloatValue <= 0.1f || fFloatValue >= 0.95f) ? 0.0f : 1.0f);
            case 15:
                int i2 = WidgetPickerActivity.A0;
                ((mk) obj).getClass();
                return new bp1(ts2.e(u2a.f(200, 0, null, 6), 2), ts2.g(u2a.f(200, 0, null, 6), 2));
            case 16:
                int i3 = WidgetPickerActivity.A0;
                ((mk) obj).getClass();
                return new bp1(ts2.e(null, 3), ts2.g(null, 3));
            case 17:
                return ((cz7) obj).g;
            case 18:
                return ((cz7) obj).f;
            case 19:
                return ((cz7) obj).c;
            case 20:
                return ((cz7) obj).e;
            case 21:
                jz7 jz7Var = (jz7) obj;
                jz7Var.getClass();
                return jz7Var;
            default:
                ((w08) obj).getClass();
                return Boolean.TRUE;
        }
    }
}
