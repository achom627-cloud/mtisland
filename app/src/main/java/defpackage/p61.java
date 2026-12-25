package defpackage;

import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class p61 extends cu7 {
    public final ra6 b;
    public final fh1 c;
    public final MIRepository d;
    public final es e;
    public final dq6 f;
    public final e06 g;
    public final tz6 h;
    public final tz6 i;
    public final tz6 j;
    public final g06 k;
    public final g06 l;
    public final g06 m;
    public final g06 n;
    public if1 o;

    public p61(ra6 ra6Var, fh1 fh1Var, dk5 dk5Var, MIRepository mIRepository, es esVar) {
        ra6Var.getClass();
        fh1Var.getClass();
        dk5Var.getClass();
        mIRepository.getClass();
        esVar.getClass();
        this.b = ra6Var;
        this.c = fh1Var;
        this.d = mIRepository;
        this.e = esVar;
        dq6 dq6VarB = es9.b(0, 7, null);
        this.f = dq6VarB;
        this.g = pz9.a(dq6VarB);
        tz6 tz6VarA = ws9.a(new y31((k21) null, 3));
        this.h = tz6VarA;
        pg1 pg1Var = (pg1) fh1Var.k.getValue();
        List list = pg1Var.a;
        List list2 = pg1Var.b;
        List list3 = pg1Var.c;
        List list4 = pg1Var.d;
        List list5 = pg1Var.e;
        List list6 = pg1Var.f;
        List list7 = pg1Var.g;
        List list8 = pg1Var.h;
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        list6.getClass();
        list7.getClass();
        list8.getClass();
        tz6 tz6VarA2 = ws9.a(new pg1(list, list2, list3, list4, list5, list6, list7, list8));
        tz6 tz6VarA3 = ws9.a(new if1(0, 0, 31, 0L));
        this.i = tz6VarA3;
        tz6 tz6VarA4 = ws9.a(new l61(rg1.U, false, false));
        this.j = tz6VarA4;
        this.k = pz9.b(tz6VarA4);
        this.l = pz9.b(tz6VarA);
        this.m = pz9.b(tz6VarA2);
        this.n = pz9.b(tz6VarA3);
        this.o = new if1(0, 0, 31, 0L);
        xq7.I(this, new p5(this, null, 28));
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    public static final void e(p61 p61Var) {
        Object value;
        tz6 tz6Var = p61Var.j;
        l61 l61Var = (l61) tz6Var.getValue();
        if1 if1Var = (if1) p61Var.i.getValue();
        boolean z = l61Var.b;
        boolean z2 = true;
        if (!z || if1Var.d == null || if1Var.e == null) {
            if1 if1Var2 = p61Var.o;
            if1Var.getClass();
            if1Var2.getClass();
            if (if1Var.b == if1Var2.b && if1Var.c == if1Var2.c) {
                z2 = false;
            }
        } else {
            if1 if1Var3 = p61Var.o;
            if (z) {
                if1Var3.getClass();
                Integer num = if1Var.d;
                int i = if1Var3.b;
                if (num != null && num.intValue() == i) {
                    Integer num2 = if1Var.e;
                    int i2 = if1Var3.c;
                    if (num2 != null && num2.intValue() == i2) {
                        z2 = false;
                    }
                }
            } else {
                if1Var3.getClass();
                if (oz3.d(if1Var.d, if1Var3.d) && oz3.d(if1Var.e, if1Var3.e)) {
                    z2 = false;
                }
            }
        }
        do {
            value = tz6Var.getValue();
        } while (!tz6Var.j(value, l61.a((l61) value, null, false, z2, 3)));
    }
}
