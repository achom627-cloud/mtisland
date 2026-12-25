package com.pryshedko.mtisland;

import android.app.Application;
import android.content.Context;
import com.pryshedko.mtisland.model.room.MIRepository;
import defpackage.ab3;
import defpackage.af2;
import defpackage.bt6;
import defpackage.c35;
import defpackage.cj1;
import defpackage.da2;
import defpackage.dw0;
import defpackage.e4;
import defpackage.e69;
import defpackage.e7a;
import defpackage.en;
import defpackage.fa5;
import defpackage.g23;
import defpackage.gh5;
import defpackage.h72;
import defpackage.ir6;
import defpackage.ko7;
import defpackage.l69;
import defpackage.lc0;
import defpackage.m26;
import defpackage.n09;
import defpackage.o83;
import defpackage.o92;
import defpackage.ov1;
import defpackage.oz3;
import defpackage.p72;
import defpackage.pi3;
import defpackage.pj3;
import defpackage.pz9;
import defpackage.q;
import defpackage.q3;
import defpackage.qi3;
import defpackage.r07;
import defpackage.rp1;
import defpackage.sy1;
import defpackage.t7a;
import defpackage.tr;
import defpackage.up0;
import defpackage.vv1;
import defpackage.w06;
import defpackage.wr;
import defpackage.x72;
import defpackage.y37;
import defpackage.yu1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public class App extends Application implements bt6, ab3 {
    public static final /* synthetic */ int d0 = 0;
    public boolean U = false;
    public final wr V = new wr(new o83(this));
    public p72 W;
    public h72 X;
    public sy1 Y;
    public MIRepository Z;
    public ir6 a0;
    public r07 b0;
    public pj3 c0;

    @Override // defpackage.bt6
    public final w06 a(Context context) {
        context.getClass();
        gh5 gh5Var = new gh5(context);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        int i = 12;
        arrayList4.add(new up0(i, new c35(new fa5(1, new e4(13))), m26.a(ko7.class)));
        gh5Var.X = new cj1(n09.f(arrayList), n09.f(arrayList2), n09.f(arrayList3), n09.f(arrayList4), n09.f(arrayList5));
        return gh5Var.i();
    }

    public final void b() {
        if (!this.U) {
            this.U = true;
            yu1 yu1Var = (yu1) ((tr) this.V.d());
            this.W = (p72) yu1Var.q.get();
            this.X = (h72) yu1Var.t.get();
            this.Y = (sy1) yu1Var.s.get();
            this.Z = (MIRepository) yu1Var.u.get();
            this.a0 = (ir6) yu1Var.v.get();
            this.b0 = (r07) yu1Var.y.get();
            this.c0 = (pj3) yu1Var.A.get();
        }
        super.onCreate();
    }

    @Override // defpackage.ab3
    public final Object d() {
        return this.V.d();
    }

    @Override // android.app.Application
    public final void onCreate() {
        b();
        pi3 pi3Var = qi3.a;
        y37 y37VarA = e7a.a();
        da2 da2Var = af2.a;
        o92 o92Var = o92.W;
        lc0 lc0VarA = l69.a(e69.h(y37VarA, o92Var));
        sy1 sy1Var = this.Y;
        rp1 rp1Var = null;
        if (sy1Var == null) {
            oz3.i("dataStoreBehavior");
            throw null;
        }
        ov1 ov1Var = sy1Var.a;
        pz9.p(new g23(new x72(pz9.i(new vv1(ov1Var.v(), sy1Var, 10)), pz9.i(new vv1(ov1Var.v(), sy1Var, 9)), new dw0(3, 3, null), 2), new q3(2, 11, rp1Var), 3), lc0VarA);
        t7a.e(l69.a(e69.h(e7a.a(), o92Var)), null, null, new q(this, rp1Var, 7), 3);
        t7a.e(l69.a(e69.h(e7a.a(), o92Var)), null, null, new en(this, null), 3);
    }
}
