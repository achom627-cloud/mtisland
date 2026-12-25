package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class w41 {
    public final ze6 a;
    public final gr1 b;
    public final float c;
    public final up0 d;
    public final rh e;
    public final vd f;
    public final rh g;
    public final rh h;
    public final ji5 i;
    public final ji5 j;
    public final fi5 k;
    public float l;
    public float m;
    public final HashMap n;
    public float o;
    public boolean p;
    public dz6 q;
    public dz6 r;

    public w41(ze6 ze6Var, gr1 gr1Var, float f, up0 up0Var, rh rhVar, vd vdVar, rh rhVar2, rh rhVar3) {
        gr1Var.getClass();
        this.a = ze6Var;
        this.b = gr1Var;
        this.c = f;
        this.d = up0Var;
        this.e = rhVar;
        this.f = vdVar;
        this.g = rhVar2;
        this.h = rhVar3;
        this.i = a5a.k(null);
        this.j = a5a.k(Boolean.FALSE);
        this.k = new fi5(0.0f);
        this.n = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static final Object a(w41 w41Var, sp1 sp1Var) {
        u41 u41Var;
        j04 j04Var;
        float f;
        float fB;
        hr1 hr1Var;
        float f2 = w41Var.c;
        ze6 ze6Var = w41Var.a;
        if (sp1Var instanceof u41) {
            u41Var = (u41) sp1Var;
            int i = u41Var.Z;
            if ((i & Integer.MIN_VALUE) != 0) {
                u41Var.Z = i - Integer.MIN_VALUE;
            } else {
                u41Var = new u41(w41Var, sp1Var);
            }
        } else {
            u41Var = new u41(w41Var, sp1Var);
        }
        Object objC = u41Var.X;
        int i2 = u41Var.Z;
        mm7 mm7Var = mm7.a;
        if (i2 == 0) {
            fy9.e(objC);
            HashMap map = w41Var.n;
            Object value = w41Var.i.getValue();
            if (value != null && (j04Var = (j04) map.get(value)) != null) {
                float fI = (w41Var.k.i() + (w41Var.m + j04Var.a)) - ze6Var.a.a();
                float f3 = j04Var.b + fI;
                float fFloatValue = w41Var.l - ((Number) w41Var.d.c()).floatValue();
                if (fI >= f2 || !ze6Var.a()) {
                    float f4 = fFloatValue - f2;
                    if (f3 <= f4 || !ze6Var.c()) {
                        f = 0.0f;
                    } else {
                        fB = xu9.b((f3 - f4) / f2, 0.0f, 1.0f);
                    }
                    if (f != 0.0f) {
                        u41Var.Z = 1;
                        objC = t0a.c(ze6Var, f, u41Var);
                        hr1Var = hr1.U;
                        if (objC == hr1Var) {
                            return hr1Var;
                        }
                    }
                } else {
                    fB = -kq5.c(f2, fI, f2, 0.0f, 1.0f);
                }
                f = fB * 28.0f;
                if (f != 0.0f) {
                    u41Var.Z = 1;
                    objC = t0a.c(ze6Var, f, u41Var);
                    hr1Var = hr1.U;
                    if (objC == hr1Var) {
                        return hr1Var;
                    }
                }
            }
            return mm7Var;
        }
        if (i2 != 1) {
            ev2.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        fy9.e(objC);
        w41Var.o += ((Number) objC).floatValue();
        w41Var.b();
        w41Var.c();
        return mm7Var;
    }

    public final void b() {
        j04 j04Var;
        j04 j04Var2;
        float fMin = this.o;
        Object value = this.i.getValue();
        if (value == null) {
            return;
        }
        HashMap map = this.n;
        j04 j04Var3 = (j04) map.get(value);
        if (j04Var3 != null) {
            float f = j04Var3.a;
            ch5 ch5Var = (ch5) this.e.c();
            Object obj = ch5Var.U;
            Object obj2 = ch5Var.V;
            if (obj != null && (j04Var2 = (j04) map.get(obj)) != null) {
                fMin = Math.max(fMin, j04Var2.a - f);
            }
            if (obj2 != null && (j04Var = (j04) map.get(obj2)) != null) {
                fMin = Math.min(fMin, (j04Var.a + j04Var.b) - (f + j04Var3.b));
            }
        }
        this.k.k(fMin);
    }

    public final void c() {
        Object value;
        Object next;
        if (this.p || (value = this.i.getValue()) == null) {
            return;
        }
        HashMap map = this.n;
        j04 j04Var = (j04) map.get(value);
        if (j04Var == null) {
            return;
        }
        float f = j04Var.a;
        fi5 fi5Var = this.k;
        float fI = fi5Var.i() + f;
        boolean z = fi5Var.i() < 0.0f;
        if (!z) {
            fI += j04Var.b;
        }
        Set setEntrySet = map.entrySet();
        setEntrySet.getClass();
        Iterator it = setEntrySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            entry.getClass();
            Object key = entry.getKey();
            key.getClass();
            Object value2 = entry.getValue();
            value2.getClass();
            j04 j04Var2 = (j04) value2;
            float f2 = j04Var2.a;
            if (!key.equals(value) && fI >= f2 && fI <= j04Var2.b + f2) {
                if (z) {
                    if (f2 < f) {
                        break;
                    }
                } else if (f2 > f) {
                    break;
                }
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 == null) {
            return;
        }
        float f3 = (((j04) entry2.getValue()).b / 2.0f) + ((j04) entry2.getValue()).a;
        if (!z || fI <= f3) {
            if (z || fI >= f3) {
                this.p = true;
                Object key2 = entry2.getKey();
                key2.getClass();
                this.f.k(value, key2);
                this.g.c();
            }
        }
    }
}
