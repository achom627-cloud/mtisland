package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l41 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ long V;
    public final /* synthetic */ Object W;

    public /* synthetic */ l41(long j, x83 x83Var) {
        this.U = 17;
        this.V = j;
        this.W = x83Var;
    }

    @Override // defpackage.z83
    public final Object n(Object obj) throws Exception {
        int i = this.U;
        long j = 4294967295L;
        char c = ' ';
        long j2 = this.V;
        mm7 mm7Var = mm7.a;
        Object obj2 = this.W;
        switch (i) {
            case 0:
                uu6 uu6Var = (uu6) obj2;
                l96 l96Var = (l96) obj;
                l96Var.getClass();
                s96 s96VarR0 = l96Var.r0("UPDATE carditem SET slider_orientation= ? WHERE card_id =?");
                try {
                    s96VarR0.s(t41.N(uu6Var), 1);
                    s96VarR0.k(2, j2);
                    s96VarR0.m0();
                    return mm7Var;
                } finally {
                    s96VarR0.close();
                }
            case 1:
                x25 x25Var = (x25) obj2;
                l96 l96Var2 = (l96) obj;
                l96Var2.getClass();
                s96 s96VarR1 = l96Var2.r0("UPDATE carditem SET net_speed_unit= ? WHERE card_id =?");
                try {
                    s96VarR1.s(t41.x(x25Var), 1);
                    s96VarR1.k(2, j2);
                    s96VarR1.m0();
                    return mm7Var;
                } finally {
                    s96VarR1.close();
                }
            case 2:
                p11 p11Var = (p11) obj2;
                l96 l96Var3 = (l96) obj;
                l96Var3.getClass();
                s96 s96VarR2 = l96Var3.r0("UPDATE carditem SET card_button_style = ? WHERE card_id =?");
                try {
                    s96VarR2.s(t41.c(p11Var), 1);
                    s96VarR2.k(2, j2);
                    s96VarR2.m0();
                    return mm7Var;
                } finally {
                    s96VarR2.close();
                }
            case 3:
                cv6 cv6Var = (cv6) obj2;
                l96 l96Var4 = (l96) obj;
                l96Var4.getClass();
                s96 s96VarR3 = l96Var4.r0("UPDATE carditem SET slider_toggle_type= ? WHERE card_id =?");
                try {
                    s96VarR3.s(t41.P(cv6Var), 1);
                    s96VarR3.k(2, j2);
                    s96VarR3.m0();
                    return mm7Var;
                } finally {
                    s96VarR3.close();
                }
            case 4:
                ev6 ev6Var = (ev6) obj2;
                l96 l96Var5 = (l96) obj;
                l96Var5.getClass();
                s96 s96VarR4 = l96Var5.r0("UPDATE carditem SET slider_ui_type= ? WHERE card_id =?");
                try {
                    s96VarR4.s(t41.T(ev6Var), 1);
                    s96VarR4.k(2, j2);
                    s96VarR4.m0();
                    return mm7Var;
                } finally {
                    s96VarR4.close();
                }
            case 5:
                h21 h21Var = (h21) obj2;
                l96 l96Var6 = (l96) obj;
                l96Var6.getClass();
                s96 s96VarR5 = l96Var6.r0("UPDATE carditem SET card_design = ? WHERE card_id =?");
                try {
                    s96VarR5.s(t41.e(h21Var), 1);
                    s96VarR5.k(2, j2);
                    s96VarR5.m0();
                    return mm7Var;
                } finally {
                    s96VarR5.close();
                }
            case 6:
                h00 h00Var = (h00) obj2;
                l96 l96Var7 = (l96) obj;
                l96Var7.getClass();
                s96 s96VarR6 = l96Var7.r0("UPDATE carditem SET barcode_type = ? WHERE card_id =?");
                try {
                    s96VarR6.s(t41.a(h00Var), 1);
                    s96VarR6.k(2, j2);
                    s96VarR6.m0();
                    return mm7Var;
                } finally {
                    s96VarR6.close();
                }
            case 7:
                gp5 gp5Var = (gp5) obj2;
                l96 l96Var8 = (l96) obj;
                l96Var8.getClass();
                s96 s96VarR7 = l96Var8.r0("UPDATE carditem SET player_slider_type= ? WHERE card_id =?");
                try {
                    s96VarR7.s(t41.L(gp5Var), 1);
                    s96VarR7.k(2, j2);
                    s96VarR7.m0();
                    return mm7Var;
                } finally {
                    s96VarR7.close();
                }
            case 8:
                xo5 xo5Var = (xo5) obj2;
                l96 l96Var9 = (l96) obj;
                l96Var9.getClass();
                s96 s96VarR8 = l96Var9.r0("UPDATE carditem SET player_mode = ? WHERE card_id =?");
                try {
                    s96VarR8.s(t41.G(xo5Var), 1);
                    s96VarR8.k(2, j2);
                    s96VarR8.m0();
                    return mm7Var;
                } finally {
                    s96VarR8.close();
                }
            case 9:
                cn5 cn5Var = (cn5) obj2;
                l96 l96Var10 = (l96) obj;
                l96Var10.getClass();
                s96 s96VarR9 = l96Var10.r0("UPDATE carditem SET player_card_button_icons= ? WHERE card_id =?");
                try {
                    s96VarR9.s(t41.C(cn5Var), 1);
                    s96VarR9.k(2, j2);
                    s96VarR9.m0();
                    return mm7Var;
                } finally {
                    s96VarR9.close();
                }
            case 10:
                zm5 zm5Var = (zm5) obj2;
                l96 l96Var11 = (l96) obj;
                l96Var11.getClass();
                s96 s96VarR10 = l96Var11.r0("UPDATE carditem SET player_card_background_type= ? WHERE card_id =?");
                try {
                    s96VarR10.s(t41.A(zm5Var), 1);
                    s96VarR10.k(2, j2);
                    s96VarR10.m0();
                    return mm7Var;
                } finally {
                    s96VarR10.close();
                }
            case 11:
                pr1 pr1Var = (pr1) obj2;
                l96 l96Var12 = (l96) obj;
                l96Var12.getClass();
                s96 s96VarR11 = l96Var12.r0("UPDATE carditem SET player_cover_style = ? WHERE card_id =?");
                try {
                    s96VarR11.s(t41.k(pr1Var), 1);
                    s96VarR11.k(2, j2);
                    s96VarR11.m0();
                    return mm7Var;
                } finally {
                    s96VarR11.close();
                }
            case 12:
                fp5 fp5Var = (fp5) obj2;
                l96 l96Var13 = (l96) obj;
                l96Var13.getClass();
                s96 s96VarR12 = l96Var13.r0("UPDATE carditem SET player_slider_layout = ? WHERE card_id =?");
                try {
                    s96VarR12.s(t41.J(fp5Var), 1);
                    s96VarR12.k(2, j2);
                    s96VarR12.m0();
                    return mm7Var;
                } finally {
                    s96VarR12.close();
                }
            case 13:
                dn5 dn5Var = (dn5) obj2;
                l96 l96Var14 = (l96) obj;
                l96Var14.getClass();
                s96 s96VarR13 = l96Var14.r0("UPDATE carditem SET player_card_button_style= ? WHERE card_id =?");
                try {
                    s96VarR13.s(t41.E(dn5Var), 1);
                    s96VarR13.k(2, j2);
                    s96VarR13.m0();
                    return mm7Var;
                } finally {
                    s96VarR13.close();
                }
            case 14:
                dv6 dv6Var = (dv6) obj2;
                l96 l96Var15 = (l96) obj;
                l96Var15.getClass();
                s96 s96VarR14 = l96Var15.r0("UPDATE carditem SET slider_type = ? WHERE card_id =?");
                try {
                    s96VarR14.s(t41.R(dv6Var), 1);
                    s96VarR14.k(2, j2);
                    s96VarR14.m0();
                    return mm7Var;
                } finally {
                    s96VarR14.close();
                }
            case 15:
                c84 c84Var = (c84) obj2;
                c84Var.g(lx3.c(((lx3) ((lj) obj).e()).a, j2));
                c84Var.c.c();
                return mm7Var;
            case 16:
                yc0 yc0Var = (yc0) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                float fB = xu9.b(0.9f, 0.0f, 1.0f);
                if (Build.VERSION.SDK_INT < 33 || yc0Var == null) {
                    v66Var.j(1);
                } else {
                    v66Var.k(yc0Var.a(Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (v66Var.l0 & 4294967295L)), fB, this.V, v66Var.n0.b(), true));
                }
                return mm7Var;
            case 17:
                lj2.x0((lj2) obj, this.V, 0L, 0L, xu9.b(((Number) ((x83) obj2).c()).floatValue(), 0.0f, 1.0f), null, 0, 118);
                return mm7Var;
            case 18:
                ((fi5) obj2).k((((Long) obj).longValue() - j2) / 1.0E9f);
                return mm7Var;
            default:
                ArrayList arrayList = (ArrayList) obj2;
                lj2 lj2Var = (lj2) obj;
                lj2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lj2Var.d() >> 32)) / 6.0f;
                float f = 0.62f * fIntBitsToFloat;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lj2Var.d() & 4294967295L)) * 0.74f;
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj3 = arrayList.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        qz8.q();
                        throw null;
                    }
                    float fB2 = xu9.b(((((Number) ((qz6) obj3).getValue()).floatValue() * 0.84f) + 0.16f) * fIntBitsToFloat2, f, fIntBitsToFloat2);
                    float f2 = f / 2.0f;
                    long j3 = j;
                    char c2 = c;
                    i2 = i4;
                    lj2.K(lj2Var, this.V, (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (lj2Var.d() & j3)) - fB2) / 2.0f)) & j3) | (Float.floatToRawIntBits((i4 * fIntBitsToFloat) - f2) << c2), (((long) Float.floatToRawIntBits(f)) << c2) | (((long) Float.floatToRawIntBits(fB2)) & j3), (((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(f2)) & j3), null, 0.0f, 240);
                    size = size;
                    fIntBitsToFloat = fIntBitsToFloat;
                    j = j3;
                    c = c2;
                    f = f;
                }
                return mm7Var;
        }
    }

    public /* synthetic */ l41(int i, long j, Object obj) {
        this.U = i;
        this.W = obj;
        this.V = j;
    }

    public /* synthetic */ l41(t41 t41Var, Enum r2, long j, int i) {
        this.U = i;
        this.W = r2;
        this.V = j;
    }
}
