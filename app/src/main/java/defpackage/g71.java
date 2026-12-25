package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioManager;
import android.provider.Settings;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g71 implements n93 {
    public final /* synthetic */ int U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;

    public /* synthetic */ g71(a01 a01Var, hs4 hs4Var, ht0 ht0Var, boolean z) {
        this.U = 4;
        this.W = a01Var;
        this.X = hs4Var;
        this.Y = ht0Var;
        this.V = z;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x026e  */
    /* JADX WARN: Code duplicated, block: B:101:0x0271 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x0273  */
    /* JADX WARN: Code duplicated, block: B:103:0x0276  */
    /* JADX WARN: Code duplicated, block: B:104:0x0279 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x027b  */
    /* JADX WARN: Code duplicated, block: B:106:0x027e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0281 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x0283  */
    /* JADX WARN: Code duplicated, block: B:109:0x0286  */
    /* JADX WARN: Code duplicated, block: B:110:0x0289 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x028b  */
    /* JADX WARN: Code duplicated, block: B:112:0x028e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0291 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0293  */
    /* JADX WARN: Code duplicated, block: B:115:0x0296  */
    /* JADX WARN: Code duplicated, block: B:116:0x0299 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x029b  */
    /* JADX WARN: Code duplicated, block: B:118:0x029e  */
    /* JADX WARN: Code duplicated, block: B:119:0x02a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:29:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:97:0x0266  */
    /* JADX WARN: Code duplicated, block: B:98:0x0269 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x026b  */
    @Override // defpackage.n93
    public final Object k(Object obj, Object obj2) {
        int iOrdinal;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4 = this.U;
        int i5 = 8;
        lo8 lo8Var = wk1.a;
        mm7 mm7Var = mm7.a;
        Object obj3 = this.X;
        Object obj4 = this.Y;
        Object obj5 = this.W;
        switch (i4) {
            case 0:
                gp0 gp0Var = (gp0) obj5;
                pg1 pg1Var = (pg1) obj3;
                oy4 oy4Var = (oy4) obj4;
                ra3 ra3Var = (ra3) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!ra3Var.R(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ra3Var.U();
                } else {
                    int iIntValue2 = ((Number) oy4Var.getValue()).intValue();
                    fp0 fp0Var = gp0.Companion;
                    v48.b(this.V, gp0Var, pg1Var, iIntValue2, ra3Var, 0);
                }
                break;
            case 1:
                String str = (String) obj5;
                String str2 = (String) obj3;
                k21 k21Var = (k21) obj4;
                ra3 ra3Var2 = (ra3) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!ra3Var2.R(1 & iIntValue3, (iIntValue3 & 3) != 2)) {
                    ra3Var2.U();
                } else {
                    tc1 tc1Var = new tc1(td1.V, 136235L, "", null, qz8.l(new a75(str, null, null), new a75(str2, null, null)), false);
                    Object objO = ra3Var2.O();
                    if (objO == lo8Var) {
                        objO = new gg1(2);
                        ra3Var2.k0(objO);
                    }
                    x83 x83Var = (x83) objO;
                    Object objO2 = ra3Var2.O();
                    if (objO2 == lo8Var) {
                        objO2 = new g1(i5);
                        ra3Var2.k0(objO2);
                    }
                    z83 z83Var = (z83) objO2;
                    Object objO3 = ra3Var2.O();
                    if (objO3 == lo8Var) {
                        objO3 = new gg1(2);
                        ra3Var2.k0(objO3);
                    }
                    x83 x83Var2 = (x83) objO3;
                    g77 g77Var = k21.h1;
                    po8.b(this.V, 20.0f, 20.0f, 20.0f, k21Var, tc1Var, x83Var, z83Var, x83Var2, ra3Var2, 115117488);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                np2.a((String) obj5, this.V, (x83) obj3, (z83) obj4, (ra3) obj, hv9.j(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                m79.b((lu4) obj5, this.V, (a01) obj3, (ef1) obj4, (ra3) obj, hv9.j(1));
                break;
            case 4:
                a01 a01Var = (a01) obj5;
                hs4 hs4Var = (hs4) obj3;
                ht0 ht0Var = (ht0) obj4;
                ra3 ra3Var3 = (ra3) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (ra3Var3.R(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    iu0 iu0Var = a01Var.a;
                    int iOrdinal2 = iu0Var.ordinal();
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 != 1) {
                            if (iOrdinal2 != 5) {
                                if (iOrdinal2 != 6) {
                                    if (iOrdinal2 != 43) {
                                        switch (iOrdinal2) {
                                            case 20:
                                            case 21:
                                            case 22:
                                                ra3Var3.a0(-1139299511);
                                                i07 i07Var = xq7.a;
                                                Context context = (Context) ra3Var3.j(id.b);
                                                Object objO4 = ra3Var3.O();
                                                if (objO4 == lo8Var) {
                                                    objO4 = context.getContentResolver();
                                                    ra3Var3.k0(objO4);
                                                }
                                                ContentResolver contentResolver = (ContentResolver) objO4;
                                                Object objO5 = ra3Var3.O();
                                                if (objO5 == lo8Var) {
                                                    objO5 = a5a.k(Boolean.valueOf(Settings.System.getInt(contentResolver, "screen_brightness_mode", 0) == 1));
                                                    ra3Var3.k0(objO5);
                                                }
                                                oy4 oy4Var2 = (oy4) objO5;
                                                boolean zH = ra3Var3.h(contentResolver);
                                                Object objO6 = ra3Var3.O();
                                                if (zH || objO6 == lo8Var) {
                                                    objO6 = new yj7(i5, contentResolver, oy4Var2);
                                                    ra3Var3.k0(objO6);
                                                }
                                                f79.a(contentResolver, (z83) objO6, ra3Var3);
                                                boolean zBooleanValue = ((Boolean) oy4Var2.getValue()).booleanValue();
                                                int iOrdinal3 = iu0Var.ordinal();
                                                if (iOrdinal3 == 20) {
                                                    i2 = zBooleanValue ? 134 : 131;
                                                } else if (iOrdinal3 != 22) {
                                                    i2 = zBooleanValue ? 135 : 132;
                                                } else {
                                                    i2 = zBooleanValue ? 136 : 133;
                                                }
                                                r48.b(hs4Var, ht0Var.e, a01Var, Integer.valueOf(i2), ra3Var3, 0, 0);
                                                ra3Var3.p(false);
                                                break;
                                            case 23:
                                            case 24:
                                            case 25:
                                            case 26:
                                                ra3Var3.a0(-1138185433);
                                                i07 i07Var2 = xq7.a;
                                                Context context2 = (Context) ra3Var3.j(id.b);
                                                Object objO7 = ra3Var3.O();
                                                if (objO7 == lo8Var) {
                                                    Object systemService = context2.getSystemService("audio");
                                                    systemService.getClass();
                                                    objO7 = (AudioManager) systemService;
                                                    ra3Var3.k0(objO7);
                                                }
                                                AudioManager audioManager = (AudioManager) objO7;
                                                Object objO8 = ra3Var3.O();
                                                if (objO8 == lo8Var) {
                                                    objO8 = j33.h(audioManager.getRingerMode(), ra3Var3);
                                                }
                                                gi5 gi5Var = (gi5) objO8;
                                                boolean zH2 = ra3Var3.h(audioManager) | ra3Var3.h(context2);
                                                Object objO9 = ra3Var3.O();
                                                if (zH2 || objO9 == lo8Var) {
                                                    objO9 = new u45(17, context2, audioManager, gi5Var);
                                                    ra3Var3.k0(objO9);
                                                }
                                                f79.a(audioManager, (z83) objO9, ra3Var3);
                                                int iA = gi5Var.a();
                                                iu0 iu0Var2 = iu0.r0;
                                                iu0 iu0Var3 = iu0.t0;
                                                boolean z2 = iu0Var == iu0Var2 || iu0Var == iu0Var3;
                                                boolean z3 = iu0Var == iu0.s0 || iu0Var == iu0Var3;
                                                if (iA == 1) {
                                                    i3 = z2 ? 291 : 290;
                                                } else if (z3) {
                                                    i3 = z2 ? 285 : 284;
                                                } else {
                                                    i3 = z2 ? 281 : 280;
                                                }
                                                if (iA == 0) {
                                                    ra3Var3.a0(-1137901938);
                                                    s48.c(0, a01.a(a01Var, i3, 8127), ra3Var3, hs4Var, ht0Var.e);
                                                    ra3Var3.p(false);
                                                } else {
                                                    ra3Var3.a0(-1137663083);
                                                    r48.b(hs4Var, ht0Var.e, a01Var, Integer.valueOf(i3), ra3Var3, 0, 0);
                                                    ra3Var3.p(false);
                                                }
                                                ra3Var3.p(false);
                                                break;
                                            default:
                                                switch (iOrdinal2) {
                                                    case 29:
                                                    case 30:
                                                    case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                                                    case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                                                    case 33:
                                                    case 34:
                                                    case 35:
                                                        ra3Var3.a0(-1138575196);
                                                        iOrdinal = iu0Var.ordinal();
                                                        z = this.V;
                                                        if (iOrdinal != 43) {
                                                            switch (iOrdinal) {
                                                                case 30:
                                                                    if (z) {
                                                                        i = 243;
                                                                    } else {
                                                                        i = 249;
                                                                    }
                                                                    break;
                                                                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                                                                    if (z) {
                                                                        i = 31;
                                                                    } else {
                                                                        i = 49;
                                                                    }
                                                                    break;
                                                                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                                                                    if (z) {
                                                                        i = 251;
                                                                    } else {
                                                                        i = 245;
                                                                    }
                                                                    break;
                                                                case 33:
                                                                    if (z) {
                                                                        i = 253;
                                                                    } else {
                                                                        i = 239;
                                                                    }
                                                                    break;
                                                                case 34:
                                                                    if (z) {
                                                                        i = 254;
                                                                    } else {
                                                                        i = 240;
                                                                    }
                                                                    break;
                                                                case 35:
                                                                    if (z) {
                                                                        i = 241;
                                                                    } else {
                                                                        i = 247;
                                                                    }
                                                                    break;
                                                                default:
                                                                    if (z) {
                                                                        i = 242;
                                                                    } else {
                                                                        i = 248;
                                                                    }
                                                                    break;
                                                            }
                                                        } else if (z) {
                                                            i = 246;
                                                        } else {
                                                            i = 252;
                                                        }
                                                        r48.b(hs4Var, ht0Var.e, a01Var, Integer.valueOf(i), ra3Var3, 0, 0);
                                                        ra3Var3.p(false);
                                                        break;
                                                    case 36:
                                                        ra3Var3.a0(-1976347147);
                                                        f9a.e(ht0Var.g, a01Var, ht0Var.i, ht0Var.j, ht0Var.c, ht0Var.k, null, null, null, hs4Var, null, false, ra3Var3, 0, 0, 3520);
                                                        ra3Var3.p(false);
                                                        break;
                                                    default:
                                                        ra3Var3.a0(-1136382473);
                                                        ra3Var3.p(false);
                                                        break;
                                                }
                                                break;
                                        }
                                    } else {
                                        ra3Var3.a0(-1138575196);
                                        iOrdinal = iu0Var.ordinal();
                                        z = this.V;
                                        if (iOrdinal != 43) {
                                            switch (iOrdinal) {
                                                case 30:
                                                    if (z) {
                                                        i = 243;
                                                    } else {
                                                        i = 249;
                                                    }
                                                    break;
                                                case a85.ICON_ANIMATION_LEFT_FIELD_NUMBER /* 31 */:
                                                    if (z) {
                                                        i = 31;
                                                    } else {
                                                        i = 49;
                                                    }
                                                    break;
                                                case a85.ICON_ANIMATION_RIGHT_FIELD_NUMBER /* 32 */:
                                                    if (z) {
                                                        i = 251;
                                                    } else {
                                                        i = 245;
                                                    }
                                                    break;
                                                case 33:
                                                    if (z) {
                                                        i = 253;
                                                    } else {
                                                        i = 239;
                                                    }
                                                    break;
                                                case 34:
                                                    if (z) {
                                                        i = 254;
                                                    } else {
                                                        i = 240;
                                                    }
                                                    break;
                                                case 35:
                                                    if (z) {
                                                        i = 241;
                                                    } else {
                                                        i = 247;
                                                    }
                                                    break;
                                                default:
                                                    if (z) {
                                                        i = 242;
                                                    } else {
                                                        i = 248;
                                                    }
                                                    break;
                                            }
                                        } else if (z) {
                                            i = 246;
                                        } else {
                                            i = 252;
                                        }
                                        r48.b(hs4Var, ht0Var.e, a01Var, Integer.valueOf(i), ra3Var3, 0, 0);
                                        ra3Var3.p(false);
                                        break;
                                    }
                                } else {
                                    ra3Var3.a0(-1136572534);
                                    s48.c(0, a01Var, ra3Var3, hs4Var, ht0Var.e);
                                    ra3Var3.p(false);
                                    break;
                                }
                            } else {
                                ra3Var3.a0(-1136789968);
                                r48.b(hs4Var, ht0Var.e, a01Var, null, ra3Var3, 0, 8);
                                ra3Var3.p(false);
                                break;
                            }
                        } else {
                            ra3Var3.a0(-1136971442);
                            l81.b(0, a01Var, ra3Var3, hs4Var, ht0Var.e);
                            ra3Var3.p(false);
                            break;
                        }
                    } else {
                        ra3Var3.a0(-1137386501);
                        x89.a(ht0Var.e, a01Var, null, null, ra3Var3, 0, 12);
                        ra3Var3.p(false);
                        break;
                    }
                } else {
                    ra3Var3.U();
                    break;
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                g89.a((lu4) obj5, (dh6) obj3, this.V, (x83) obj4, (ra3) obj, hv9.j(65));
                break;
            case 6:
                ((Integer) obj2).getClass();
                d99.a((lu4) obj5, (String) obj3, (String) obj4, this.V, (ra3) obj, hv9.j(1));
                break;
            default:
                ((Integer) obj2).getClass();
                ms9.c(this.V, (x83) obj5, (k21) obj4, (pg1) obj3, (ra3) obj, hv9.j(513));
                break;
        }
        return mm7Var;
    }

    public /* synthetic */ g71(lu4 lu4Var, dh6 dh6Var, boolean z, x83 x83Var, int i) {
        this.U = 5;
        this.W = lu4Var;
        this.X = dh6Var;
        this.V = z;
        this.Y = x83Var;
    }

    public /* synthetic */ g71(lu4 lu4Var, String str, String str2, boolean z, int i) {
        this.U = 6;
        this.W = lu4Var;
        this.X = str;
        this.Y = str2;
        this.V = z;
    }

    public /* synthetic */ g71(Object obj, boolean z, Object obj2, Object obj3, int i, int i2) {
        this.U = i2;
        this.W = obj;
        this.V = z;
        this.X = obj2;
        this.Y = obj3;
    }

    public /* synthetic */ g71(String str, String str2, boolean z, k21 k21Var) {
        this.U = 1;
        this.W = str;
        this.X = str2;
        this.V = z;
        this.Y = k21Var;
    }

    public /* synthetic */ g71(boolean z, gp0 gp0Var, pg1 pg1Var, oy4 oy4Var) {
        this.U = 0;
        this.V = z;
        this.W = gp0Var;
        this.X = pg1Var;
        this.Y = oy4Var;
    }

    public /* synthetic */ g71(boolean z, x83 x83Var, k21 k21Var, pg1 pg1Var, int i) {
        this.U = 7;
        this.V = z;
        this.W = x83Var;
        this.Y = k21Var;
        this.X = pg1Var;
    }
}
