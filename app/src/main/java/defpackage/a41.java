package defpackage;

import com.pryshedko.mtisland.R;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class a41 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    public /* synthetic */ a41(int i, Object obj, Object obj2) {
        this.U = i;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:71:0x01fc  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int i;
        int iOrdinal;
        int i2 = this.U;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.W;
        Object obj4 = this.V;
        switch (i2) {
            case 0:
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Number) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                    return mm7Var;
                }
                y31 y31Var = (y31) obj4;
                pg1 pg1Var = (pg1) obj3;
                f96 f96VarA = e96.a(i18.a, ro3.e0, ra3Var, 0);
                int iHashCode = Long.hashCode(ra3Var.T);
                qk5 qk5VarL = ra3Var.l();
                iu4 iu4Var = iu4.b;
                lu4 lu4VarD = x29.d(ra3Var, iu4Var);
                qk1.h.getClass();
                ra3Var.e0();
                if (ra3Var.S) {
                    ra3Var.k(u64.M0);
                } else {
                    ra3Var.n0();
                }
                t58.e(m7a.a0, ra3Var, f96VarA);
                t58.e(m7a.Z, ra3Var, qk5VarL);
                t58.e(m7a.b0, ra3Var, Integer.valueOf(iHashCode));
                t58.d(ra3Var);
                t58.e(m7a.Y, ra3Var, lu4VarD);
                k21 k21Var = y31Var.a;
                switch (k21Var.c.ordinal()) {
                    case 0:
                        i = R.string.card_type_shortcuts_1;
                        String strC = p6a.c(i, ra3Var);
                        i07 i07Var = jn4.a;
                        nc7.b(strC, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var = new ys7();
                            g77 g77Var = k21.h1;
                            o4a.c(ys7Var, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var2 = new ys7();
                            g77 g77Var2 = k21.h1;
                            u48.b(ys7Var2, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 1:
                        int iOrdinal2 = k21Var.e.ordinal();
                        if (iOrdinal2 == 0) {
                            i = R.string.card_type_slider_volume;
                        } else if (iOrdinal2 == 1) {
                            i = R.string.card_type_slider_brightness;
                        } else {
                            if (iOrdinal2 != 2) {
                                ev2.m();
                                return null;
                            }
                            i = R.string.card_type_slider_flashlight;
                        }
                        String strC2 = p6a.c(i, ra3Var);
                        i07 i07Var2 = jn4.a;
                        nc7.b(strC2, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var2)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var2)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var3 = new ys7();
                            g77 g77Var3 = k21.h1;
                            o4a.c(ys7Var3, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var4 = new ys7();
                            g77 g77Var4 = k21.h1;
                            u48.b(ys7Var4, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 2:
                        i = R.string.card_type_player;
                        String strC3 = p6a.c(i, ra3Var);
                        i07 i07Var3 = jn4.a;
                        nc7.b(strC3, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var3)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var3)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var5 = new ys7();
                            g77 g77Var5 = k21.h1;
                            o4a.c(ys7Var5, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var6 = new ys7();
                            g77 g77Var6 = k21.h1;
                            u48.b(ys7Var6, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 3:
                        i = R.string.card_type_flashlight;
                        String strC4 = p6a.c(i, ra3Var);
                        i07 i07Var4 = jn4.a;
                        nc7.b(strC4, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var4)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var4)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var7 = new ys7();
                            g77 g77Var7 = k21.h1;
                            o4a.c(ys7Var7, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var8 = new ys7();
                            g77 g77Var8 = k21.h1;
                            u48.b(ys7Var8, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 4:
                        i = R.string.card_type_volume;
                        String strC5 = p6a.c(i, ra3Var);
                        i07 i07Var5 = jn4.a;
                        nc7.b(strC5, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var5)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var5)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var9 = new ys7();
                            g77 g77Var9 = k21.h1;
                            o4a.c(ys7Var9, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var10 = new ys7();
                            g77 g77Var10 = k21.h1;
                            u48.b(ys7Var10, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 5:
                        i = R.string.card_type_loading_indication;
                        String strC6 = p6a.c(i, ra3Var);
                        i07 i07Var6 = jn4.a;
                        nc7.b(strC6, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var6)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var6)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var11 = new ys7();
                            g77 g77Var11 = k21.h1;
                            o4a.c(ys7Var11, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var12 = new ys7();
                            g77 g77Var12 = k21.h1;
                            u48.b(ys7Var12, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 6:
                        i = R.string.card_type_barcode;
                        String strC7 = p6a.c(i, ra3Var);
                        i07 i07Var7 = jn4.a;
                        nc7.b(strC7, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var7)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var7)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var13 = new ys7();
                            g77 g77Var13 = k21.h1;
                            o4a.c(ys7Var13, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var14 = new ys7();
                            g77 g77Var14 = k21.h1;
                            u48.b(ys7Var14, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 7:
                    case 8:
                    case 12:
                    case 13:
                        i = R.string.card_type_none;
                        String strC8 = p6a.c(i, ra3Var);
                        i07 i07Var8 = jn4.a;
                        nc7.b(strC8, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var8)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var8)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var15 = new ys7();
                            g77 g77Var15 = k21.h1;
                            o4a.c(ys7Var15, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var16 = new ys7();
                            g77 g77Var16 = k21.h1;
                            u48.b(ys7Var16, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 9:
                        i = R.string.card_type_charging_indication;
                        String strC9 = p6a.c(i, ra3Var);
                        i07 i07Var9 = jn4.a;
                        nc7.b(strC9, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var9)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var9)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var17 = new ys7();
                            g77 g77Var17 = k21.h1;
                            o4a.c(ys7Var17, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var18 = new ys7();
                            g77 g77Var18 = k21.h1;
                            u48.b(ys7Var18, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 10:
                        i = R.string.card_type_timer;
                        String strC10 = p6a.c(i, ra3Var);
                        i07 i07Var10 = jn4.a;
                        nc7.b(strC10, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var10)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var10)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var19 = new ys7();
                            g77 g77Var19 = k21.h1;
                            o4a.c(ys7Var19, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var110 = new ys7();
                            g77 g77Var110 = k21.h1;
                            u48.b(ys7Var110, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 11:
                        i = R.string.card_type_call;
                        String strC11 = p6a.c(i, ra3Var);
                        i07 i07Var11 = jn4.a;
                        nc7.b(strC11, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var11)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var11)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var111 = new ys7();
                            g77 g77Var111 = k21.h1;
                            o4a.c(ys7Var111, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var112 = new ys7();
                            g77 g77Var112 = k21.h1;
                            u48.b(ys7Var112, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 14:
                        i = R.string.card_type_net_speed;
                        String strC12 = p6a.c(i, ra3Var);
                        i07 i07Var12 = jn4.a;
                        nc7.b(strC12, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var12)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var12)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var113 = new ys7();
                            g77 g77Var113 = k21.h1;
                            o4a.c(ys7Var113, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var114 = new ys7();
                            g77 g77Var114 = k21.h1;
                            u48.b(ys7Var114, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    case 15:
                        i = R.string.voice_note_card_title;
                        String strC13 = p6a.c(i, ra3Var);
                        i07 i07Var13 = jn4.a;
                        nc7.b(strC13, j33.f(g96.b(iu4Var, 1.0f)), ((hn4) ra3Var.j(i07Var13)).a.q, null, 0L, null, null, 0L, null, 0L, 0, false, 0, 0, ((hn4) ra3Var.j(i07Var13)).b.j, ra3Var, 0, 0, 131064);
                        iOrdinal = k21Var.c.ordinal();
                        if (iOrdinal == 0) {
                            ra3Var.a0(-1547591002);
                            is9.d(new ys7(), y31Var, pg1Var, ra3Var, y31.c << 3);
                            ra3Var.p(false);
                        } else if (iOrdinal == 1) {
                            ra3Var.a0(-1547585624);
                            ys7 ys7Var115 = new ys7();
                            g77 g77Var115 = k21.h1;
                            o4a.c(ys7Var115, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        } else if (iOrdinal != 6) {
                            ra3Var.a0(-730189671);
                            ra3Var.p(false);
                        } else {
                            ra3Var.a0(-1547580151);
                            ys7 ys7Var116 = new ys7();
                            g77 g77Var116 = k21.h1;
                            u48.b(ys7Var116, k21Var, pg1Var, ra3Var, 64);
                            ra3Var.p(false);
                        }
                        ra3Var.p(true);
                        return mm7Var;
                    default:
                        ev2.m();
                        return null;
                }
            case 1:
                ra3 ra3Var2 = (ra3) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && ra3Var2.D()) {
                    ra3Var2.U();
                } else {
                    ((nd2) obj4).a0.h((uz4) obj3, ra3Var2, 0);
                }
                return mm7Var;
            case 2:
                ra3 ra3Var3 = (ra3) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && ra3Var3.D()) {
                    ra3Var3.U();
                } else {
                    r19.c((ha6) obj4, (ij1) obj3, ra3Var3, 0);
                }
                return mm7Var;
            default:
                ra3 ra3Var4 = (ra3) obj;
                uz4 uz4Var = (uz4) obj4;
                if ((((Number) obj2).intValue() & 3) == 2 && ra3Var4.D()) {
                    ra3Var4.U();
                } else {
                    j05 j05Var = uz4Var.V;
                    j05Var.getClass();
                    ((dk1) j05Var).Z.s((lk) obj3, uz4Var, ra3Var4, 0);
                }
                return mm7Var;
        }
    }
}
