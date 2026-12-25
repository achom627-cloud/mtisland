package com.pryshedko.mtisland.model.room;

import com.pryshedko.mtisland.model.room.MIRepository_Impl;
import defpackage.f04;
import defpackage.fq2;
import defpackage.g77;
import defpackage.iq7;
import defpackage.kr2;
import defpackage.m26;
import defpackage.pb1;
import defpackage.pj4;
import defpackage.qr6;
import defpackage.t41;
import defpackage.x83;
import defpackage.xn7;
import defpackage.y45;
import defpackage.y65;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class MIRepository_Impl extends MIRepository {
    public final g77 e0;
    public final g77 f0;
    public final g77 g0;
    public final g77 h0;
    public final g77 i0;
    public final g77 j0;

    public MIRepository_Impl() {
        final int i = 0;
        this.e0 = new g77(new x83(this) { // from class: oj4
            public final /* synthetic */ MIRepository_Impl V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i2 = i;
                MIRepository_Impl mIRepository_Impl = this.V;
                switch (i2) {
                    case 0:
                        return new t41(mIRepository_Impl);
                    case 1:
                        return new qr6(mIRepository_Impl);
                    case 2:
                        return new iq7(mIRepository_Impl);
                    case 3:
                        return new xn7(mIRepository_Impl);
                    case 4:
                        return new y65(mIRepository_Impl);
                    default:
                        return new y45(mIRepository_Impl);
                }
            }
        });
        final int i2 = 1;
        this.f0 = new g77(new x83(this) { // from class: oj4
            public final /* synthetic */ MIRepository_Impl V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i3 = i2;
                MIRepository_Impl mIRepository_Impl = this.V;
                switch (i3) {
                    case 0:
                        return new t41(mIRepository_Impl);
                    case 1:
                        return new qr6(mIRepository_Impl);
                    case 2:
                        return new iq7(mIRepository_Impl);
                    case 3:
                        return new xn7(mIRepository_Impl);
                    case 4:
                        return new y65(mIRepository_Impl);
                    default:
                        return new y45(mIRepository_Impl);
                }
            }
        });
        final int i3 = 2;
        this.g0 = new g77(new x83(this) { // from class: oj4
            public final /* synthetic */ MIRepository_Impl V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i4 = i3;
                MIRepository_Impl mIRepository_Impl = this.V;
                switch (i4) {
                    case 0:
                        return new t41(mIRepository_Impl);
                    case 1:
                        return new qr6(mIRepository_Impl);
                    case 2:
                        return new iq7(mIRepository_Impl);
                    case 3:
                        return new xn7(mIRepository_Impl);
                    case 4:
                        return new y65(mIRepository_Impl);
                    default:
                        return new y45(mIRepository_Impl);
                }
            }
        });
        final int i4 = 3;
        this.h0 = new g77(new x83(this) { // from class: oj4
            public final /* synthetic */ MIRepository_Impl V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i5 = i4;
                MIRepository_Impl mIRepository_Impl = this.V;
                switch (i5) {
                    case 0:
                        return new t41(mIRepository_Impl);
                    case 1:
                        return new qr6(mIRepository_Impl);
                    case 2:
                        return new iq7(mIRepository_Impl);
                    case 3:
                        return new xn7(mIRepository_Impl);
                    case 4:
                        return new y65(mIRepository_Impl);
                    default:
                        return new y45(mIRepository_Impl);
                }
            }
        });
        final int i5 = 4;
        this.i0 = new g77(new x83(this) { // from class: oj4
            public final /* synthetic */ MIRepository_Impl V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i6 = i5;
                MIRepository_Impl mIRepository_Impl = this.V;
                switch (i6) {
                    case 0:
                        return new t41(mIRepository_Impl);
                    case 1:
                        return new qr6(mIRepository_Impl);
                    case 2:
                        return new iq7(mIRepository_Impl);
                    case 3:
                        return new xn7(mIRepository_Impl);
                    case 4:
                        return new y65(mIRepository_Impl);
                    default:
                        return new y45(mIRepository_Impl);
                }
            }
        });
        final int i6 = 5;
        this.j0 = new g77(new x83(this) { // from class: oj4
            public final /* synthetic */ MIRepository_Impl V;

            {
                this.V = this;
            }

            @Override // defpackage.x83
            public final Object c() {
                int i7 = i6;
                MIRepository_Impl mIRepository_Impl = this.V;
                switch (i7) {
                    case 0:
                        return new t41(mIRepository_Impl);
                    case 1:
                        return new qr6(mIRepository_Impl);
                    case 2:
                        return new iq7(mIRepository_Impl);
                    case 3:
                        return new xn7(mIRepository_Impl);
                    case 4:
                        return new y65(mIRepository_Impl);
                    default:
                        return new y45(mIRepository_Impl);
                }
            }
        });
    }

    @Override // defpackage.c86
    public final List a(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // defpackage.c86
    public final f04 b() {
        return new f04(this, new LinkedHashMap(), new LinkedHashMap(), "CardItem", "Shortcut", "ColorCombination", "ColorCombinationPlayer", "ColorCombinationOneDayNight", "ColorCombinationSingle", "UnselectedApp", "NotificationApp", "Note");
    }

    @Override // defpackage.c86
    public final fq2 c() {
        return new pj4(this);
    }

    @Override // defpackage.c86
    public final Set f() {
        return new LinkedHashSet();
    }

    @Override // defpackage.c86
    public final LinkedHashMap g() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        pb1 pb1VarA = m26.a(t41.class);
        kr2 kr2Var = kr2.U;
        linkedHashMap.put(pb1VarA, kr2Var);
        linkedHashMap.put(m26.a(qr6.class), kr2Var);
        linkedHashMap.put(m26.a(iq7.class), kr2Var);
        linkedHashMap.put(m26.a(xn7.class), kr2Var);
        linkedHashMap.put(m26.a(y65.class), kr2Var);
        linkedHashMap.put(m26.a(y45.class), kr2Var);
        return linkedHashMap;
    }

    @Override // com.pryshedko.mtisland.model.room.MIRepository
    public final t41 m() {
        return (t41) this.e0.getValue();
    }

    @Override // com.pryshedko.mtisland.model.room.MIRepository
    public final y45 n() {
        return (y45) this.j0.getValue();
    }

    @Override // com.pryshedko.mtisland.model.room.MIRepository
    public final y65 o() {
        return (y65) this.i0.getValue();
    }

    @Override // com.pryshedko.mtisland.model.room.MIRepository
    public final qr6 p() {
        return (qr6) this.f0.getValue();
    }

    @Override // com.pryshedko.mtisland.model.room.MIRepository
    public final xn7 q() {
        return (xn7) this.h0.getValue();
    }

    @Override // com.pryshedko.mtisland.model.room.MIRepository
    public final iq7 r() {
        return (iq7) this.g0.getValue();
    }
}
