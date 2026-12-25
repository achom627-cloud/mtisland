package defpackage;

import android.R;
import android.content.Context;
import com.pryshedko.mtisland.model.room.MIRepository;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class fh1 {
    public final Context a;
    public final tz6 b;
    public final tz6 c;
    public final tz6 d;
    public final tz6 e;
    public final tz6 f;
    public final tz6 g;
    public final tz6 h;
    public final tz6 i;
    public final tz6 j;
    public final tz6 k;
    public Integer l;

    public fh1(Context context, gr1 gr1Var, bm1 bm1Var, MIRepository mIRepository) {
        this.a = context;
        kr2 kr2Var = kr2.U;
        tz6 tz6VarA = ws9.a(kr2Var);
        this.b = tz6VarA;
        tz6 tz6VarA2 = ws9.a(kr2Var);
        this.c = tz6VarA2;
        tz6 tz6VarA3 = ws9.a(kr2Var);
        this.d = tz6VarA3;
        tz6 tz6VarA4 = ws9.a(kr2Var);
        this.e = tz6VarA4;
        tz6 tz6VarA5 = ws9.a(kr2Var);
        this.f = tz6VarA5;
        tz6 tz6VarA6 = ws9.a(kr2Var);
        this.g = tz6VarA6;
        tz6 tz6VarA7 = ws9.a(kr2Var);
        this.h = tz6VarA7;
        tz6 tz6VarA8 = ws9.a(kr2Var);
        this.i = tz6VarA8;
        tz6 tz6VarA9 = ws9.a(new pg1());
        this.j = tz6VarA9;
        this.k = tz6VarA9;
        int i = 3;
        pz9.p(new g23(bm1Var.W, new i7(this, (rp1) null, 6), i), gr1Var);
        pz9.p(new wg1(f0a.a(mIRepository.r().a, false, new String[]{"colorcombinationsingle"}, new wa7(18)), this, 0), gr1Var);
        pz9.p(new wg1(f0a.a(mIRepository.r().a, false, new String[]{"colorcombination"}, new wa7(17)), this, 1), gr1Var);
        pz9.p(new wg1(f0a.a(mIRepository.r().a, false, new String[]{"colorcombinationonedaynight"}, new wa7(16)), this, 2), gr1Var);
        pz9.p(new wg1(f0a.a(mIRepository.r().a, false, new String[]{"colorcombinationplayer"}, new wa7(15)), this, 3), gr1Var);
        pz9.p(new su0(i, pz9.h(new cv0((t13[]) df1.m0(qz8.l(tz6VarA, tz6VarA2, tz6VarA3, tz6VarA4, tz6VarA5, tz6VarA6, tz6VarA7, tz6VarA8)).toArray(new t13[0]), 1), 100L), this), gr1Var);
    }

    public static gf1 a(long j, long j2, long j3) {
        return new gf1(j, hw4.j(j2), Integer.valueOf(hw4.j(j3)));
    }

    public static ArrayList b(Context context) {
        fg1 fg1VarB = sh9.b(context);
        fg1 fg1VarA = sh9.a(context);
        ArrayList arrayList = new ArrayList();
        try {
            int iJ = hw4.j(fg1VarB.c);
            int iJ2 = hw4.j(fg1VarB.d);
            int iJ3 = hw4.j(fg1VarA.c);
            int iJ4 = hw4.j(fg1VarA.d);
            c(arrayList, 0L, iJ2, iJ, iJ4, iJ3);
            d(arrayList, 1L, iJ2, iJ);
            e(arrayList, 2L, iJ4, iJ3);
        } catch (Throwable unused) {
        }
        try {
            int iJ5 = hw4.j(fg1VarB.p);
            int iJ6 = hw4.j(fg1VarB.q);
            int iJ7 = hw4.j(fg1VarA.p);
            int iJ8 = hw4.j(fg1VarA.q);
            c(arrayList, 3L, iJ6, iJ5, iJ8, iJ7);
            d(arrayList, 4L, iJ6, iJ5);
            e(arrayList, 5L, iJ8, iJ7);
        } catch (Throwable unused2) {
        }
        try {
            c(arrayList, 6L, context.getColor(R.color.system_accent1_700), context.getColor(R.color.system_accent1_100), context.getColor(R.color.system_accent1_200), context.getColor(R.color.system_accent2_800));
            int iJ9 = hw4.j(fg1VarB.a);
            int iJ10 = hw4.j(fg1VarB.b);
            int iJ11 = hw4.j(fg1VarA.a);
            int iJ12 = hw4.j(fg1VarA.b);
            c(arrayList, 7L, iJ10, iJ9, iJ12, iJ11);
            d(arrayList, 8L, iJ10, iJ9);
            e(arrayList, 9L, iJ12, iJ11);
        } catch (Throwable unused3) {
        }
        try {
            int iJ13 = hw4.j(fg1VarB.j);
            int iJ14 = hw4.j(fg1VarB.k);
            int iJ15 = hw4.j(fg1VarA.j);
            int iJ16 = hw4.j(fg1VarA.k);
            c(arrayList, 10L, iJ14, iJ13, iJ16, iJ15);
            d(arrayList, 11L, iJ14, iJ13);
            e(arrayList, 12L, iJ16, iJ15);
            d(arrayList, 13L, hw4.j(fg1VarB.m), hw4.j(fg1VarB.l));
        } catch (Throwable unused4) {
        }
        Iterator it = qz8.l(dx2.GREEN, dx2.RED, dx2.PINK, dx2.BLUE, dx2.ORANGE, dx2.INDIGO, dx2.GREY).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                qz8.q();
                throw null;
            }
            dx2 dx2Var = (dx2) next;
            long j = i * 3;
            long j2 = dx2Var.U;
            long j3 = dx2Var.X;
            long j4 = dx2Var.V;
            Iterator it2 = it;
            long j5 = dx2Var.W;
            c(arrayList, 14 + j, hw4.j(j2), hw4.j(j5), hw4.j(j4), hw4.j(j3));
            d(arrayList, 15 + j, hw4.j(dx2Var.U), hw4.j(j5));
            e(arrayList, j + 16, hw4.j(j4), hw4.j(j3));
            it = it2;
            i = i2;
        }
        return arrayList;
    }

    public static final void c(ArrayList arrayList, long j, int i, int i2, int i3, int i4) {
        arrayList.add(new if1(j, i, i2, Integer.valueOf(i3), Integer.valueOf(i4)));
    }

    public static final void d(ArrayList arrayList, long j, int i, int i2) {
        arrayList.add(new if1(i, i2, 24, j));
    }

    public static final void e(ArrayList arrayList, long j, int i, int i2) {
        arrayList.add(new if1(i, i2, 24, j));
    }

    public static gf1 f(long j, long j2) {
        return new gf1(hw4.j(j2), 4, j);
    }
}
