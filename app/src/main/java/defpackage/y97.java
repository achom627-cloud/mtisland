package defpackage;

import android.graphics.RenderEffect;
import android.os.SystemClock;
import com.pryshedko.mtisland.widget.WidgetPickerActivity;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y97 implements z83 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public /* synthetic */ y97(y97 y97Var, p pVar) {
        this.U = 1;
        this.V = y97Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z83
    public final Object n(Object obj) {
        ci0 ci0VarC;
        int i = this.U;
        Object[] objArr = 0;
        Object obj2 = this.V;
        switch (i) {
            case 0:
                ((z83) obj).n((n97) obj2);
                return mm7.a;
            case 1:
                y97 y97Var = (y97) obj2;
                oi7 oi7Var = (oi7) obj;
                if (oi7Var instanceof x7) {
                    y97Var.n(((x7) oi7Var).i0);
                    return Boolean.TRUE;
                }
                ev2.r("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case 2:
                CharSequence charSequence = (CharSequence) obj2;
                zk6 zk6Var = (zk6) obj;
                nm nmVar = charSequence instanceof nm ? (nm) charSequence : null;
                if (nmVar == null) {
                    nmVar = new nm(charSequence.toString());
                }
                o34[] o34VarArr = xk6.a;
                zk6Var.b(wk6.C, qz8.k(nmVar));
                return mm7.a;
            case 3:
                kb7 kb7Var = (kb7) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                fi5 fi5Var = kb7Var.a;
                float fI = fi5Var.i() + fFloatValue;
                fi5 fi5Var2 = kb7Var.b;
                if (fI > fi5Var2.i()) {
                    fFloatValue = fi5Var2.i() - fi5Var.i();
                } else if (fI < 0.0f) {
                    fFloatValue = -fi5Var.i();
                }
                fi5Var.k(fi5Var.i() + fFloatValue);
                return Float.valueOf(fFloatValue);
            case 4:
                uf7 uf7Var = (uf7) obj2;
                ((Boolean) obj).getClass();
                xq7.I(uf7Var, new yk3(uf7Var, objArr == true ? 1 : 0, 26));
                return mm7.a;
            case 5:
                ((ch7) obj2).j = null;
                return mm7.a;
            case 6:
                px3 px3Var = (px3) obj2;
                ((dc2) obj).getClass();
                return new lx3((((long) px3Var.b) & 4294967295L) | (((long) px3Var.a) << 32));
            case 7:
                jj7 jj7Var = (jj7) obj2;
                qb1 qb1Var = (qb1) obj;
                qb1Var.getClass();
                qb1.a(qb1Var, "first", jj7Var.a.c());
                qb1.a(qb1Var, "second", jj7Var.b.c());
                qb1.a(qb1Var, "third", jj7Var.c.c());
                return mm7.a;
            case 8:
                uh0 uh0Var = (uh0) obj;
                uh0Var.getClass();
                cj0 cj0Var = ((xp7) obj2).a;
                synchronized (cj0Var.c) {
                    if (cj0Var.d) {
                        throw new IllegalStateException("Check failed.");
                    }
                    StringBuilder sb = new StringBuilder("CameraGraph-");
                    lu luVar = ai0.b;
                    luVar.getClass();
                    sb.append(lu.b.incrementAndGet(luVar));
                    ci0VarC = cj0Var.c(uh0Var, new ai0(sb.toString()));
                }
                return ci0VarC;
            case 9:
                kt7 kt7Var = (kt7) obj2;
                v66 v66Var = (v66) obj;
                v66Var.getClass();
                kt7Var.k0.setFloatUniform("resolution", Float.intBitsToFloat((int) (v66Var.l0 >> 32)), Float.intBitsToFloat((int) (4294967295L & v66Var.l0)));
                kt7Var.k0.setFloatUniform("time", ((Number) kt7Var.l0.e()).floatValue());
                kt7Var.k0.setFloatUniform("glint", ((Number) kt7Var.m0.e()).floatValue());
                kt7Var.k0.setFloatUniform("intensity", kt7Var.i0);
                RenderEffect renderEffectCreateRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(kt7Var.k0, "composable");
                renderEffectCreateRuntimeShaderEffect.getClass();
                v66Var.k(new tg(renderEffectCreateRuntimeShaderEffect));
                return mm7.a;
            case 10:
                ((Long) obj).longValue();
                ((hi5) obj2).j(SystemClock.elapsedRealtime());
                return mm7.a;
            default:
                String str = (String) obj;
                int i2 = WidgetPickerActivity.A0;
                str.getClass();
                rx7 rx7VarX = ((WidgetPickerActivity) obj2).x();
                xq7.I(rx7VarX, new qx7(rx7VarX, str, null, 1));
                return mm7.a;
        }
    }

    public /* synthetic */ y97(int i, Object obj) {
        this.U = i;
        this.V = obj;
    }
}
