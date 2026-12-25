package defpackage;

import android.os.Trace;
import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class n43 implements l43 {
    public final uc a;
    public final uc b;
    public final i43 d;
    public rx4 f;
    public b53 h;
    public final b53 c = new b53(2, null, 14);
    public final m43 e = new m43(this);
    public final yx4 g = new yx4(1);

    public n43(uc ucVar, uc ucVar2) {
        this.a = ucVar;
        this.b = ucVar2;
        this.d = new i43(this, ucVar2);
    }

    public final boolean a(boolean z) {
        gb gbVar;
        if (f() != null) {
            b53 b53VarF = f();
            i(null);
            if (b53VarF != null) {
                x43 x43Var = x43.U;
                x43 x43Var2 = x43.W;
                b53VarF.Y0(x43Var, x43Var2);
                if (!b53VarF.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4 ku4Var = b53VarF.U.Y;
                u64 u64VarH = x99.h(b53VarF);
                while (u64VarH != null) {
                    if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                        while (ku4Var != null) {
                            if ((ku4Var.W & 1024) != 0) {
                                ku4 ku4VarB = ku4Var;
                                ty4 ty4Var = null;
                                while (ku4VarB != null) {
                                    if (ku4VarB instanceof b53) {
                                        ((b53) ku4VarB).Y0(x43.V, x43Var2);
                                    } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                        int i = 0;
                                        for (ku4 ku4Var2 = ((qb2) ku4VarB).j0; ku4Var2 != null; ku4Var2 = ku4Var2.Z) {
                                            if ((ku4Var2.W & 1024) != 0) {
                                                i++;
                                                if (i == 1) {
                                                    ku4VarB = ku4Var2;
                                                } else {
                                                    if (ty4Var == null) {
                                                        ty4Var = new ty4(new ku4[16]);
                                                    }
                                                    if (ku4VarB != null) {
                                                        ty4Var.c(ku4VarB);
                                                        ku4VarB = null;
                                                    }
                                                    ty4Var.c(ku4Var2);
                                                }
                                            }
                                        }
                                        if (i == 1) {
                                        }
                                    }
                                    ku4VarB = x99.b(ty4Var);
                                }
                            }
                            ku4Var = ku4Var.Y;
                        }
                    }
                    u64VarH = u64VarH.u();
                    ku4Var = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
                }
            }
        }
        return true;
    }

    public final boolean b(int i, boolean z, boolean z2) {
        int iOrdinal;
        boolean z3 = true;
        if (z || (iOrdinal = k0a.d(this.c, i).ordinal()) == 0) {
            a(z);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                ev2.m();
                return false;
            }
            z3 = false;
        }
        if (z3 && z2) {
            c();
        }
        return z3;
    }

    public final void c() {
        uc ucVar = this.a;
        if (ucVar.isFocused() || ucVar.hasFocus()) {
            ucVar.clearFocus();
        } else if (ucVar.hasFocus()) {
            View viewFindFocus = ucVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            ucVar.clearFocus();
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0157 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0167 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x016c  */
    /* JADX WARN: Code duplicated, block: B:316:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:317:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:323:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x005b A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:336:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0160 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0149 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0061 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x006c A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0078 A[ADDED_TO_REGION, LOOP:12: B:39:0x0078->B:67:0x00c4, LOOP_START, PHI: r6
      0x0078: PHI (r6v29 ku4) = (r6v23 ku4), (r6v30 ku4) binds: [B:38:0x0076, B:67:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0084 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x00dd A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e3 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e9 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[ADDED_TO_REGION, LOOP:16: B:85:0x0102->B:113:0x014e, LOOP_START, PHI: r12
      0x0102: PHI (r12v14 ku4) = (r12v8 ku4), (r12v15 ku4) binds: [B:84:0x0100, B:113:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:86:0x0104 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x010a  */
    /* JADX WARN: Code duplicated, block: B:90:0x010e A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0113 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0119 A[Catch: all -> 0x02ee, TryCatch #0 {all -> 0x02ee, blocks: (B:3:0x0007, B:5:0x000e, B:8:0x0019, B:12:0x0023, B:15:0x002f, B:17:0x0035, B:18:0x003a, B:20:0x0042, B:22:0x0047, B:24:0x004d, B:28:0x0053, B:126:0x016f, B:128:0x0175, B:129:0x0178, B:131:0x0183, B:134:0x0191, B:138:0x019b, B:141:0x01a1, B:142:0x01a6, B:145:0x01ae, B:147:0x01b4, B:149:0x01b8, B:151:0x01c0, B:153:0x01c6, B:157:0x01ce, B:159:0x01d7, B:160:0x01db, B:161:0x01de, B:164:0x01e4, B:165:0x01e9, B:166:0x01ec, B:168:0x01f2, B:170:0x01f6, B:173:0x01ff, B:175:0x0207, B:182:0x021e, B:184:0x0223, B:186:0x0227, B:209:0x0269, B:190:0x0233, B:192:0x0239, B:194:0x023d, B:196:0x0245, B:198:0x024b, B:202:0x0253, B:204:0x025c, B:205:0x0260, B:206:0x0263, B:210:0x026e, B:214:0x027e, B:216:0x0283, B:218:0x0287, B:241:0x02c9, B:222:0x0293, B:224:0x0299, B:226:0x029d, B:228:0x02a5, B:230:0x02ab, B:234:0x02b3, B:236:0x02bc, B:237:0x02c0, B:238:0x02c3, B:243:0x02d0, B:245:0x02d7, B:32:0x005b, B:34:0x0061, B:35:0x0064, B:37:0x006c, B:40:0x007a, B:44:0x0084, B:75:0x00d9, B:77:0x00dd, B:47:0x0089, B:49:0x008f, B:51:0x0093, B:53:0x009b, B:55:0x00a1, B:59:0x00a9, B:61:0x00b2, B:62:0x00b6, B:63:0x00b9, B:66:0x00bf, B:67:0x00c4, B:68:0x00c7, B:70:0x00cd, B:72:0x00d1, B:78:0x00e3, B:80:0x00e9, B:81:0x00ec, B:83:0x00f6, B:86:0x0104, B:90:0x010e, B:121:0x0163, B:123:0x0167, B:93:0x0113, B:95:0x0119, B:97:0x011d, B:99:0x0125, B:101:0x012b, B:105:0x0133, B:107:0x013c, B:108:0x0140, B:109:0x0143, B:112:0x0149, B:113:0x014e, B:114:0x0151, B:116:0x0157, B:118:0x015b), top: B:255:0x0007 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v20, types: [ty4] */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [ty4] */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v31 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r12v24, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v25, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v29, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v30, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v34, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v43, types: [ku4] */
    /* JADX WARN: Type inference failed for: r12v44 */
    /* JADX WARN: Type inference failed for: r12v45, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v46 */
    /* JADX WARN: Type inference failed for: r12v47 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v49 */
    /* JADX WARN: Type inference failed for: r12v64 */
    /* JADX WARN: Type inference failed for: r12v65 */
    /* JADX WARN: Type inference failed for: r12v66 */
    /* JADX WARN: Type inference failed for: r12v67 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [ty4] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v6, types: [ty4] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r6v39 */
    public final boolean d(KeyEvent keyEvent, x83 x83Var) {
        ku4 ku4Var;
        u64 u64VarH;
        Object obj;
        Object obj2;
        ku4 ku4Var2;
        gb gbVar;
        ku4 ku4VarB;
        ty4 ty4Var;
        ku4 ku4Var3;
        u64 u64VarH2;
        Object obj3;
        Object obj4;
        gb gbVar2;
        ty4 ty4Var2;
        ku4 ku4VarB2;
        int size;
        gb gbVar3;
        boolean z;
        b53 b53Var = this.c;
        Trace.beginSection("FocusOwnerImpl:dispatchKeyEvent");
        try {
            if (this.d.e) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching key event while focus system is invalidated.");
                Trace.endSection();
                return false;
            }
            if (!j(keyEvent)) {
                Trace.endSection();
                return false;
            }
            b53 b53VarA = l0a.a(b53Var);
            if (b53VarA != null) {
                if (!b53VarA.U.h0) {
                    vv3.b("visitLocalDescendants called on an unattached node");
                }
                ku4 ku4Var4 = b53VarA.U;
                if ((ku4Var4.X & 9216) != 0) {
                    ku4Var2 = null;
                    for (ku4 ku4Var5 = ku4Var4.Z; ku4Var5 != null; ku4Var5 = ku4Var5.Z) {
                        int i = ku4Var5.W;
                        if ((i & 9216) != 0) {
                            if ((i & 1024) != 0) {
                                break;
                            }
                            ku4Var2 = ku4Var5;
                        }
                    }
                } else {
                    ku4Var2 = null;
                }
                if (ku4Var2 == null) {
                    if (b53VarA == null) {
                        if (!b53Var.U.h0) {
                            vv3.b("visitAncestors called on an unattached node");
                        }
                        ku4Var = b53Var.U.Y;
                        u64VarH = x99.h(b53Var);
                        loop15: while (true) {
                            if (u64VarH != null) {
                                obj = null;
                                break;
                            }
                            if ((((ku4) u64VarH.z0.g).X & 8192) != 0) {
                                while (ku4Var != null) {
                                    if ((ku4Var.W & 8192) != 0) {
                                        ku4VarB = ku4Var;
                                        ty4Var = null;
                                        while (ku4VarB != null) {
                                            if (ku4VarB instanceof b44) {
                                                obj = ku4VarB;
                                                break loop15;
                                            }
                                            if ((ku4VarB.W & 8192) == 0) {
                                            }
                                            ku4VarB = x99.b(ty4Var);
                                        }
                                    }
                                    ku4Var = ku4Var.Y;
                                }
                            }
                            u64VarH = u64VarH.u();
                            if (u64VarH != null) {
                            }
                        }
                        obj2 = (b44) obj;
                        if (obj2 != null) {
                            ku4Var2 = ((ku4) obj2).U;
                        } else {
                            ku4Var2 = null;
                        }
                    } else {
                        if (!b53VarA.U.h0) {
                            vv3.b("visitAncestors called on an unattached node");
                        }
                        ku4Var3 = b53VarA.U;
                        u64VarH2 = x99.h(b53VarA);
                        loop11: while (true) {
                            if (u64VarH2 != null) {
                                obj3 = null;
                                break;
                            }
                            if ((((ku4) u64VarH2.z0.g).X & 8192) != 0) {
                                while (ku4Var3 != null) {
                                    if ((ku4Var3.W & 8192) != 0) {
                                        ty4Var2 = null;
                                        ku4VarB2 = ku4Var3;
                                        while (ku4VarB2 != null) {
                                            if (ku4VarB2 instanceof b44) {
                                                obj3 = ku4VarB2;
                                                break loop11;
                                            }
                                            if ((ku4VarB2.W & 8192) == 0) {
                                            }
                                            ku4VarB2 = x99.b(ty4Var2);
                                        }
                                    }
                                    ku4Var3 = ku4Var3.Y;
                                }
                            }
                            u64VarH2 = u64VarH2.u();
                            if (u64VarH2 != null) {
                            }
                        }
                        obj4 = (b44) obj3;
                        if (obj4 != null) {
                            ku4Var2 = ((ku4) obj4).U;
                        } else {
                            if (!b53Var.U.h0) {
                                vv3.b("visitAncestors called on an unattached node");
                            }
                            ku4Var = b53Var.U.Y;
                            u64VarH = x99.h(b53Var);
                            loop15: while (true) {
                                if (u64VarH != null) {
                                    obj = null;
                                    break;
                                }
                                if ((((ku4) u64VarH.z0.g).X & 8192) != 0) {
                                    while (ku4Var != null) {
                                        if ((ku4Var.W & 8192) != 0) {
                                            ku4VarB = ku4Var;
                                            ty4Var = null;
                                            while (ku4VarB != null) {
                                                if (ku4VarB instanceof b44) {
                                                    obj = ku4VarB;
                                                    break loop15;
                                                }
                                                if ((ku4VarB.W & 8192) == 0) {
                                                }
                                                ku4VarB = x99.b(ty4Var);
                                            }
                                        }
                                        ku4Var = ku4Var.Y;
                                    }
                                }
                                u64VarH = u64VarH.u();
                                if (u64VarH != null) {
                                }
                            }
                            obj2 = (b44) obj;
                            if (obj2 != null) {
                                ku4Var2 = ((ku4) obj2).U;
                            } else {
                                ku4Var2 = null;
                            }
                        }
                    }
                }
            } else if (b53VarA == null) {
                if (!b53Var.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4Var = b53Var.U.Y;
                u64VarH = x99.h(b53Var);
                loop15: while (true) {
                    if (u64VarH != null) {
                        obj = null;
                        break;
                    }
                    if ((((ku4) u64VarH.z0.g).X & 8192) != 0) {
                        while (ku4Var != null) {
                            if ((ku4Var.W & 8192) != 0) {
                                ku4VarB = ku4Var;
                                ty4Var = null;
                                while (ku4VarB != null) {
                                    if (ku4VarB instanceof b44) {
                                        obj = ku4VarB;
                                        break loop15;
                                    }
                                    if ((ku4VarB.W & 8192) == 0 && (ku4VarB instanceof qb2)) {
                                        ku4 ku4Var6 = ((qb2) ku4VarB).j0;
                                        int i2 = 0;
                                        ku4VarB = ku4VarB;
                                        ty4Var = ty4Var;
                                        while (ku4Var6 != null) {
                                            if ((ku4Var6.W & 8192) != 0) {
                                                i2++;
                                                ty4Var = ty4Var;
                                                if (i2 == 1) {
                                                    ku4VarB = ku4Var6;
                                                } else {
                                                    if (ty4Var == null) {
                                                        ty4Var = new ty4(new ku4[16]);
                                                    }
                                                    if (ku4VarB != null) {
                                                        ty4Var.c(ku4VarB);
                                                        ku4VarB = null;
                                                    }
                                                    ty4Var.c(ku4Var6);
                                                }
                                            }
                                            ku4Var6 = ku4Var6.Z;
                                            ku4VarB = ku4VarB;
                                            ty4Var = ty4Var;
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    ku4VarB = x99.b(ty4Var);
                                }
                            }
                            ku4Var = ku4Var.Y;
                        }
                    }
                    u64VarH = u64VarH.u();
                    ku4Var = (u64VarH != null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
                }
                obj2 = (b44) obj;
                if (obj2 != null) {
                    ku4Var2 = ((ku4) obj2).U;
                } else {
                    ku4Var2 = null;
                }
            } else {
                if (!b53VarA.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4Var3 = b53VarA.U;
                u64VarH2 = x99.h(b53VarA);
                loop11: while (true) {
                    if (u64VarH2 != null) {
                        obj3 = null;
                        break;
                    }
                    if ((((ku4) u64VarH2.z0.g).X & 8192) != 0) {
                        while (ku4Var3 != null) {
                            if ((ku4Var3.W & 8192) != 0) {
                                ty4Var2 = null;
                                ku4VarB2 = ku4Var3;
                                while (ku4VarB2 != null) {
                                    if (ku4VarB2 instanceof b44) {
                                        obj3 = ku4VarB2;
                                        break loop11;
                                    }
                                    if ((ku4VarB2.W & 8192) == 0 && (ku4VarB2 instanceof qb2)) {
                                        ku4 ku4Var7 = ((qb2) ku4VarB2).j0;
                                        int i3 = 0;
                                        ku4VarB2 = ku4VarB2;
                                        ty4Var2 = ty4Var2;
                                        while (ku4Var7 != null) {
                                            if ((ku4Var7.W & 8192) != 0) {
                                                i3++;
                                                ty4Var2 = ty4Var2;
                                                if (i3 == 1) {
                                                    ku4VarB2 = ku4Var7;
                                                } else {
                                                    if (ty4Var2 == null) {
                                                        ty4Var2 = new ty4(new ku4[16]);
                                                    }
                                                    if (ku4VarB2 != null) {
                                                        ty4Var2.c(ku4VarB2);
                                                        ku4VarB2 = null;
                                                    }
                                                    ty4Var2.c(ku4Var7);
                                                }
                                            }
                                            ku4Var7 = ku4Var7.Z;
                                            ku4VarB2 = ku4VarB2;
                                            ty4Var2 = ty4Var2;
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    ku4VarB2 = x99.b(ty4Var2);
                                }
                            }
                            ku4Var3 = ku4Var3.Y;
                        }
                    }
                    u64VarH2 = u64VarH2.u();
                    ku4Var3 = (u64VarH2 != null || (gbVar2 = u64VarH2.z0) == null) ? null : (w77) gbVar2.f;
                }
                obj4 = (b44) obj3;
                if (obj4 != null) {
                    ku4Var2 = ((ku4) obj4).U;
                } else {
                    if (!b53Var.U.h0) {
                        vv3.b("visitAncestors called on an unattached node");
                    }
                    ku4Var = b53Var.U.Y;
                    u64VarH = x99.h(b53Var);
                    loop15: while (true) {
                        if (u64VarH != null) {
                            obj = null;
                            break;
                        }
                        if ((((ku4) u64VarH.z0.g).X & 8192) != 0) {
                            while (ku4Var != null) {
                                if ((ku4Var.W & 8192) != 0) {
                                    ku4VarB = ku4Var;
                                    ty4Var = null;
                                    while (ku4VarB != null) {
                                        if (ku4VarB instanceof b44) {
                                            obj = ku4VarB;
                                            break loop15;
                                        }
                                        if ((ku4VarB.W & 8192) == 0) {
                                        }
                                        ku4VarB = x99.b(ty4Var);
                                    }
                                }
                                ku4Var = ku4Var.Y;
                            }
                        }
                        u64VarH = u64VarH.u();
                        if (u64VarH != null) {
                        }
                    }
                    obj2 = (b44) obj;
                    if (obj2 != null) {
                        ku4Var2 = ((ku4) obj2).U;
                    } else {
                        ku4Var2 = null;
                    }
                }
            }
            if (ku4Var2 != null) {
                if (!ku4Var2.U.h0) {
                    vv3.b("visitAncestors called on an unattached node");
                }
                ku4 ku4Var8 = ku4Var2.U.Y;
                u64 u64VarH3 = x99.h(ku4Var2);
                ArrayList arrayList = null;
                while (u64VarH3 != null) {
                    if ((((ku4) u64VarH3.z0.g).X & 8192) != 0) {
                        while (ku4Var8 != null) {
                            if ((ku4Var8.W & 8192) != 0) {
                                ku4 ku4VarB3 = ku4Var8;
                                ty4 ty4Var3 = null;
                                while (ku4VarB3 != null) {
                                    if (ku4VarB3 instanceof b44) {
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                        }
                                        arrayList.add(ku4VarB3);
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && (ku4VarB3.W & 8192) != 0 && (ku4VarB3 instanceof qb2)) {
                                        int i4 = 0;
                                        for (ku4 ku4Var9 = ((qb2) ku4VarB3).j0; ku4Var9 != null; ku4Var9 = ku4Var9.Z) {
                                            if ((ku4Var9.W & 8192) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    ku4VarB3 = ku4Var9;
                                                } else {
                                                    if (ty4Var3 == null) {
                                                        ty4Var3 = new ty4(new ku4[16]);
                                                    }
                                                    if (ku4VarB3 != null) {
                                                        ty4Var3.c(ku4VarB3);
                                                        ku4VarB3 = null;
                                                    }
                                                    ty4Var3.c(ku4Var9);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    ku4VarB3 = x99.b(ty4Var3);
                                }
                            }
                            ku4Var8 = ku4Var8.Y;
                        }
                    }
                    u64VarH3 = u64VarH3.u();
                    ku4Var8 = (u64VarH3 == null || (gbVar3 = u64VarH3.z0) == null) ? null : (w77) gbVar3.f;
                }
                if (arrayList != null && (size = arrayList.size() - 1) >= 0) {
                    while (true) {
                        int i5 = size - 1;
                        if (((b44) arrayList.get(size)).m(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                        if (i5 < 0) {
                            break;
                        }
                        size = i5;
                    }
                }
                ?? B = ku4Var2.U;
                ?? ty4Var4 = 0;
                while (B != 0) {
                    if (B instanceof b44) {
                        if (((b44) B).m(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((B.W & 8192) != 0 && (B instanceof qb2)) {
                        ku4 ku4Var10 = ((qb2) B).j0;
                        int i6 = 0;
                        ty4Var4 = ty4Var4;
                        B = B;
                        while (ku4Var10 != null) {
                            if ((ku4Var10.W & 8192) != 0) {
                                i6++;
                                ty4Var4 = ty4Var4;
                                if (i6 == 1) {
                                    B = ku4Var10;
                                } else {
                                    if (ty4Var4 == 0) {
                                        ty4Var4 = new ty4(new ku4[16]);
                                    }
                                    if (B != 0) {
                                        ty4Var4.c(B);
                                        B = 0;
                                    }
                                    ty4Var4.c(ku4Var10);
                                }
                            }
                            ku4Var10 = ku4Var10.Z;
                            ty4Var4 = ty4Var4;
                            B = B;
                        }
                        if (i6 == 1) {
                        }
                    }
                    B = x99.b(ty4Var4);
                }
                if (((Boolean) x83Var.c()).booleanValue()) {
                    Trace.endSection();
                    return true;
                }
                ?? B2 = ku4Var2.U;
                ?? ty4Var5 = 0;
                while (B2 != 0) {
                    if (B2 instanceof b44) {
                        if (((b44) B2).b0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    } else if ((B2.W & 8192) != 0 && (B2 instanceof qb2)) {
                        ku4 ku4Var11 = ((qb2) B2).j0;
                        int i7 = 0;
                        B2 = B2;
                        ty4Var5 = ty4Var5;
                        while (ku4Var11 != null) {
                            if ((ku4Var11.W & 8192) != 0) {
                                i7++;
                                ty4Var5 = ty4Var5;
                                if (i7 == 1) {
                                    B2 = ku4Var11;
                                } else {
                                    if (ty4Var5 == 0) {
                                        ty4Var5 = new ty4(new ku4[16]);
                                    }
                                    if (B2 != 0) {
                                        ty4Var5.c(B2);
                                        B2 = 0;
                                    }
                                    ty4Var5.c(ku4Var11);
                                }
                            }
                            ku4Var11 = ku4Var11.Z;
                            B2 = B2;
                            ty4Var5 = ty4Var5;
                        }
                        if (i7 == 1) {
                        }
                    }
                    B2 = x99.b(ty4Var5);
                }
                if (arrayList != null) {
                    int size2 = arrayList.size();
                    for (int i8 = 0; i8 < size2; i8++) {
                        if (((b44) arrayList.get(i8)).b0(keyEvent)) {
                            Trace.endSection();
                            return true;
                        }
                    }
                }
            }
            Trace.endSection();
            return false;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final Boolean e(int i, x16 x16Var, z83 z83Var) {
        boolean zF;
        b53 b53Var;
        gb gbVar;
        b53 b53Var2 = this.c;
        b53 b53VarA = l0a.a(b53Var2);
        int i2 = 4;
        uc ucVar = this.b;
        boolean zBooleanValue = false;
        if (b53VarA != null) {
            d64 layoutDirection = ucVar.getLayoutDirection();
            p43 p43VarZ0 = b53VarA.Z0();
            r43 r43Var = p43VarZ0.h;
            r43 r43Var2 = p43VarZ0.i;
            if (i == 1) {
                r43Var = p43VarZ0.b;
            } else if (i == 2) {
                r43Var = p43VarZ0.c;
            } else if (i == 5) {
                r43Var = p43VarZ0.d;
            } else if (i == 6) {
                r43Var = p43VarZ0.e;
            } else if (i == 3) {
                int iOrdinal = layoutDirection.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        ev2.m();
                        return null;
                    }
                    r43Var = r43Var2;
                }
                if (r43Var == r43.b) {
                    r43Var = null;
                }
                if (r43Var == null) {
                    r43Var = p43VarZ0.f;
                }
            } else if (i == 4) {
                int iOrdinal2 = layoutDirection.ordinal();
                if (iOrdinal2 == 0) {
                    r43Var = r43Var2;
                } else if (iOrdinal2 != 1) {
                    ev2.m();
                    return null;
                }
                if (r43Var == r43.b) {
                    r43Var = null;
                }
                if (r43Var == null) {
                    r43Var = p43VarZ0.g;
                }
            } else {
                if (i != 7 && i != 8) {
                    ev2.r("invalid FocusDirection");
                    return null;
                }
                sl0 sl0Var = new sl0(i);
                n43 n43Var = (n43) ((uc) x99.i(b53VarA)).getFocusOwner();
                b53 b53VarF = n43Var.f();
                if (i == 7) {
                    p43VarZ0.j.n(sl0Var);
                } else {
                    p43VarZ0.k.n(sl0Var);
                }
                r43Var = sl0Var.b ? r43.c : b53VarF != n43Var.f() ? r43.d : r43.b;
            }
            r43 r43Var3 = r43.c;
            if (!oz3.d(r43Var, r43Var3)) {
                if (oz3.d(r43Var, r43.d)) {
                    b53 b53VarA2 = l0a.a(b53Var2);
                    if (b53VarA2 != null) {
                        return (Boolean) z83Var.n(b53VarA2);
                    }
                } else {
                    r43 r43Var4 = r43.b;
                    if (!oz3.d(r43Var, r43Var4)) {
                        if (r43Var == r43Var4) {
                            ev2.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        if (r43Var == r43Var3) {
                            ev2.r("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
                            return null;
                        }
                        ty4 ty4Var = r43Var.a;
                        int i3 = ty4Var.W;
                        if (i3 == 0) {
                            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
                        } else {
                            Object[] objArr = ty4Var.U;
                            boolean z = false;
                            for (int i4 = 0; i4 < i3; i4++) {
                                Object obj = (t43) objArr[i4];
                                if (!((ku4) obj).U.h0) {
                                    vv3.b("visitChildren called on an unattached node");
                                }
                                ty4 ty4Var2 = new ty4(new ku4[16]);
                                ku4 ku4Var = ((ku4) obj).U;
                                ku4 ku4Var2 = ku4Var.Z;
                                if (ku4Var2 == null) {
                                    x99.a(ty4Var2, ku4Var);
                                } else {
                                    ty4Var2.c(ku4Var2);
                                }
                                while (true) {
                                    int i5 = ty4Var2.W;
                                    if (i5 == 0) {
                                        break;
                                    }
                                    ku4 ku4VarB = (ku4) ty4Var2.n(i5 - 1);
                                    if ((ku4VarB.X & 1024) == 0) {
                                        x99.a(ty4Var2, ku4VarB);
                                    } else {
                                        while (ku4VarB != null) {
                                            if ((ku4VarB.W & 1024) != 0) {
                                                ty4 ty4Var3 = null;
                                                while (ku4VarB != null) {
                                                    if (ku4VarB instanceof b53) {
                                                        if (((Boolean) z83Var.n((b53) ku4VarB)).booleanValue()) {
                                                            z = true;
                                                            break;
                                                        }
                                                    } else if ((ku4VarB.W & 1024) != 0 && (ku4VarB instanceof qb2)) {
                                                        int i6 = 0;
                                                        for (ku4 ku4Var3 = ((qb2) ku4VarB).j0; ku4Var3 != null; ku4Var3 = ku4Var3.Z) {
                                                            if ((ku4Var3.W & 1024) != 0) {
                                                                i6++;
                                                                if (i6 == 1) {
                                                                    ku4VarB = ku4Var3;
                                                                } else {
                                                                    if (ty4Var3 == null) {
                                                                        ty4Var3 = new ty4(new ku4[16]);
                                                                    }
                                                                    if (ku4VarB != null) {
                                                                        ty4Var3.c(ku4VarB);
                                                                        ku4VarB = null;
                                                                    }
                                                                    ty4Var3.c(ku4Var3);
                                                                }
                                                            }
                                                        }
                                                        if (i6 == 1) {
                                                        }
                                                    }
                                                    ku4VarB = x99.b(ty4Var3);
                                                }
                                                break;
                                            }
                                            ku4VarB = ku4VarB.Z;
                                        }
                                    }
                                }
                            }
                            zBooleanValue = z;
                        }
                        return Boolean.valueOf(zBooleanValue);
                    }
                }
            }
            return null;
        }
        b53VarA = null;
        d64 layoutDirection2 = ucVar.getLayoutDirection();
        ni niVar = new ni(19, b53VarA, this, z83Var);
        if (i == 1 || i == 2) {
            if (i == 1) {
                zF = r79.g(b53Var2, niVar);
            } else {
                if (i != 2) {
                    ev2.r("This function should only be used for 1-D focus search");
                    return null;
                }
                zF = r79.f(b53Var2, niVar);
            }
            return Boolean.valueOf(zF);
        }
        if (i == 3 || i == 4 || i == 5 || i == 6) {
            return y48.p(i, niVar, b53Var2, x16Var);
        }
        if (i == 7) {
            int iOrdinal3 = layoutDirection2.ordinal();
            if (iOrdinal3 != 0) {
                if (iOrdinal3 != 1) {
                    ev2.m();
                    return null;
                }
                i2 = 3;
            }
            b53 b53VarA3 = l0a.a(b53Var2);
            if (b53VarA3 != null) {
                return y48.p(i2, niVar, b53VarA3, x16Var);
            }
            return null;
        }
        if (i != 8) {
            throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(v33.a(i)).toString());
        }
        b53 b53VarA4 = l0a.a(b53Var2);
        if (b53VarA4 == null) {
            b53Var = null;
            break;
        }
        if (!b53VarA4.U.h0) {
            vv3.b("visitAncestors called on an unattached node");
        }
        ku4 ku4Var4 = b53VarA4.U.Y;
        u64 u64VarH = x99.h(b53VarA4);
        loop5: while (true) {
            if (u64VarH == null) {
                b53Var = null;
                break;
            }
            if ((((ku4) u64VarH.z0.g).X & 1024) != 0) {
                while (ku4Var4 != null) {
                    if ((ku4Var4.W & 1024) != 0) {
                        ku4 ku4VarB2 = ku4Var4;
                        ty4 ty4Var4 = null;
                        while (ku4VarB2 != null) {
                            if (ku4VarB2 instanceof b53) {
                                b53 b53Var3 = (b53) ku4VarB2;
                                if (b53Var3.Z0().a) {
                                    b53Var = b53Var3;
                                    break loop5;
                                }
                            } else if ((ku4VarB2.W & 1024) != 0 && (ku4VarB2 instanceof qb2)) {
                                int i7 = 0;
                                for (ku4 ku4Var5 = ((qb2) ku4VarB2).j0; ku4Var5 != null; ku4Var5 = ku4Var5.Z) {
                                    if ((ku4Var5.W & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            ku4VarB2 = ku4Var5;
                                        } else {
                                            if (ty4Var4 == null) {
                                                ty4Var4 = new ty4(new ku4[16]);
                                            }
                                            if (ku4VarB2 != null) {
                                                ty4Var4.c(ku4VarB2);
                                                ku4VarB2 = null;
                                            }
                                            ty4Var4.c(ku4Var5);
                                        }
                                    }
                                }
                                if (i7 != 1) {
                                    ku4VarB2 = x99.b(ty4Var4);
                                }
                            }
                            ku4VarB2 = x99.b(ty4Var4);
                        }
                    }
                    ku4Var4 = ku4Var4.Y;
                }
            }
            u64VarH = u64VarH.u();
            ku4Var4 = (u64VarH == null || (gbVar = u64VarH.z0) == null) ? null : (w77) gbVar.f;
        }
        if (b53Var != null && b53Var != b53Var2) {
            zBooleanValue = ((Boolean) niVar.n(b53Var)).booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public final b53 f() {
        b53 b53Var = this.h;
        if (b53Var == null || !b53Var.h0) {
            return null;
        }
        return b53Var;
    }

    public final boolean g(int i, boolean z) {
        b53 b53VarF = f();
        uc ucVar = this.a;
        int i2 = 1;
        if (b53VarF == null || !b53VarF.i0 || !ucVar.t(i)) {
            j26 j26Var = new j26();
            j26Var.U = Boolean.FALSE;
            b53 b53VarF2 = f();
            Boolean boolE = e(i, ucVar.getEmbeddedViewFocusRect(), new lt1(j26Var, i, i2));
            if (!oz3.d(boolE, Boolean.TRUE) || b53VarF2 == f()) {
                if (boolE != null && j26Var.U != null) {
                    if (!boolE.booleanValue() || !((Boolean) j26Var.U).booleanValue()) {
                        if ((i == 1 || i == 2) && z && b(i, false, false)) {
                            Boolean boolE2 = e(i, null, new kc(i, 6));
                            if (boolE2 != null ? boolE2.booleanValue() : false) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final boolean h(int i) {
        if (!b(i, false, false)) {
            return false;
        }
        Boolean boolE = e(i, null, new kc(i, 5));
        boolean zBooleanValue = boolE != null ? boolE.booleanValue() : false;
        if (!zBooleanValue) {
            c();
        }
        return zBooleanValue;
    }

    public final void i(b53 b53Var) {
        b53 b53Var2 = this.h;
        this.h = b53Var;
        yx4 yx4Var = this.g;
        Object[] objArr = yx4Var.a;
        int i = yx4Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((j43) objArr[i2]).a(b53Var2, b53Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r21v3, types: [int] */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5 */
    public final boolean j(KeyEvent keyEvent) {
        int iNumberOfTrailingZeros;
        boolean z;
        long j;
        int iNumberOfTrailingZeros2;
        long[] jArr;
        int i;
        long jC = e7a.c(keyEvent);
        int iD = e7a.d(keyEvent);
        int i2 = -862048943;
        long j2 = 0;
        char c = '\b';
        int i3 = 0;
        boolean z2 = true;
        if (iD != 2) {
            if (iD != 1) {
                return true;
            }
            rx4 rx4Var = this.f;
            if (rx4Var == null || !rx4Var.a(jC)) {
                return false;
            }
            rx4 rx4Var2 = this.f;
            if (rx4Var2 != null) {
                int iHashCode = Long.hashCode(jC) * (-862048943);
                int i4 = iHashCode ^ (iHashCode << 16);
                int i5 = i4 & 127;
                int i6 = rx4Var2.c;
                int i7 = i4 >>> 7;
                loop5: while (true) {
                    int i8 = i7 & i6;
                    long[] jArr2 = rx4Var2.a;
                    int i9 = i8 >> 3;
                    int i10 = (i8 & 7) << 3;
                    long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
                    long j4 = (((long) i5) * 72340172838076673L) ^ j3;
                    for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                        iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i8) & i6;
                        if (rx4Var2.b[iNumberOfTrailingZeros] == jC) {
                            break loop5;
                        }
                    }
                    if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                        iNumberOfTrailingZeros = -1;
                        break;
                    }
                    i3 += 8;
                    i7 = i8 + i3;
                }
                if (iNumberOfTrailingZeros >= 0) {
                    rx4Var2.d--;
                    long[] jArr3 = rx4Var2.a;
                    int i11 = rx4Var2.c;
                    int i12 = iNumberOfTrailingZeros >> 3;
                    int i13 = (iNumberOfTrailingZeros & 7) << 3;
                    long j6 = (jArr3[i12] & (~(255 << i13))) | (254 << i13);
                    jArr3[i12] = j6;
                    jArr3[(((iNumberOfTrailingZeros - 7) & i11) + (i11 & 7)) >> 3] = j6;
                    return true;
                }
            }
            return true;
        }
        rx4 rx4Var3 = this.f;
        if (rx4Var3 == null) {
            rx4Var3 = new rx4(3);
            this.f = rx4Var3;
        }
        rx4 rx4Var4 = rx4Var3;
        int iHashCode2 = Long.hashCode(jC) * (-862048943);
        int i14 = iHashCode2 ^ (iHashCode2 << 16);
        int i15 = i14 >>> 7;
        int i16 = i14 & 127;
        int i17 = rx4Var4.c;
        int i18 = i15 & i17;
        int i19 = 0;
        loop0: while (true) {
            long[] jArr4 = rx4Var4.a;
            int i20 = i18 >> 3;
            int i21 = (i18 & 7) << 3;
            long j7 = (jArr4[i20] >>> i21) | ((jArr4[i20 + 1] << (64 - i21)) & ((-i21) >> 63));
            int i22 = i2;
            long j8 = i16;
            long j9 = j7 ^ (j8 * 72340172838076673L);
            long j10 = (j9 - 72340172838076673L) & (~j9) & (-9187201950435737472L);
            while (j10 != j2) {
                iNumberOfTrailingZeros2 = (i18 + (Long.numberOfTrailingZeros(j10) >> 3)) & i17;
                long j11 = j2;
                if (rx4Var4.b[iNumberOfTrailingZeros2] == jC) {
                    z = true;
                    break loop0;
                }
                j10 &= j10 - 1;
                j2 = j11;
            }
            long j12 = j2;
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != j12) {
                int iB = rx4Var4.b(i15);
                if (rx4Var4.e != 0 || ((rx4Var4.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    z = true;
                    j = 128;
                } else {
                    int i23 = rx4Var4.c;
                    if (i23 <= 8 || Long.compareUnsigned(((long) rx4Var4.d) * 32, ((long) i23) * 25) > 0) {
                        z = true;
                        j = 128;
                        int iB2 = rb6.b(rx4Var4.c);
                        long[] jArr5 = rx4Var4.a;
                        long[] jArr6 = rx4Var4.b;
                        int i24 = rx4Var4.c;
                        rx4Var4.c(iB2);
                        long[] jArr7 = rx4Var4.a;
                        long[] jArr8 = rx4Var4.b;
                        int i25 = rx4Var4.c;
                        int i26 = 0;
                        while (i26 < i24) {
                            if (((jArr5[i26 >> 3] >> ((i26 & 7) << 3)) & 255) < 128) {
                                long j13 = jArr6[i26];
                                int iHashCode3 = Long.hashCode(j13) * i22;
                                int i27 = iHashCode3 ^ (iHashCode3 << 16);
                                jArr = jArr7;
                                int iB3 = rx4Var4.b(i27 >>> 7);
                                long j14 = i27 & 127;
                                int i28 = iB3 >> 3;
                                int i29 = (iB3 & 7) << 3;
                                long j15 = (jArr[i28] & (~(255 << i29))) | (j14 << i29);
                                jArr[i28] = j15;
                                jArr[(((iB3 - 7) & i25) + (i25 & 7)) >> 3] = j15;
                                jArr8[iB3] = j13;
                            } else {
                                jArr = jArr7;
                            }
                            i26++;
                            jArr7 = jArr;
                            jArr5 = jArr5;
                            jArr6 = jArr6;
                        }
                    } else {
                        long[] jArr9 = rx4Var4.a;
                        int i30 = rx4Var4.c;
                        long[] jArr10 = rx4Var4.b;
                        int i31 = (i30 + 7) >> 3;
                        int i32 = 0;
                        while (i32 < i31) {
                            long j16 = jArr9[i32] & (-9187201950435737472L);
                            jArr9[i32] = ((~j16) + (j16 >>> 7)) & (-72340172838076674L);
                            i32++;
                            c = c;
                            i30 = i30;
                        }
                        char c2 = c;
                        int i33 = i30;
                        j = 128;
                        int iZ = bt.z(jArr9);
                        int i34 = iZ - 1;
                        long j17 = 72057594037927935L;
                        jArr9[i34] = (jArr9[i34] & 72057594037927935L) | (-72057594037927936L);
                        jArr9[iZ] = jArr9[0];
                        int i35 = i33;
                        int i36 = 0;
                        while (i36 != i35) {
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            long j18 = (jArr9[i37] >> i38) & 255;
                            if (j18 != 128 && j18 == 254) {
                                int iHashCode4 = Long.hashCode(jArr10[i36]) * i22;
                                int i39 = iHashCode4 ^ (iHashCode4 << 16);
                                long j19 = j17;
                                int i40 = i39 >>> 7;
                                int iB4 = rx4Var4.b(i40);
                                int i41 = i40 & i35;
                                char c3 = c2;
                                if (((iB4 - i41) & i35) / 8 == ((i36 - i41) & i35) / 8) {
                                    jArr9[i37] = ((~(255 << i38)) & jArr9[i37]) | (((long) (i39 & 127)) << i38);
                                    jArr9[jArr9.length - 1] = (jArr9[0] & j19) | Long.MIN_VALUE;
                                    i36++;
                                } else {
                                    int i42 = iB4 >> 3;
                                    long j20 = jArr9[i42];
                                    int i43 = (iB4 & 7) << 3;
                                    if (((j20 >> i43) & 255) == 128) {
                                        int i44 = i36;
                                        jArr9[i42] = (j20 & (~(255 << i43))) | (((long) (i39 & 127)) << i43);
                                        jArr9[i37] = (jArr9[i37] & (~(255 << i38))) | (128 << i38);
                                        jArr10[iB4] = jArr10[i44];
                                        jArr10[i44] = j12;
                                        i = i44;
                                    } else {
                                        int i45 = i36;
                                        jArr9[i42] = (j20 & (~(255 << i43))) | (((long) (i39 & 127)) << i43);
                                        long j21 = jArr10[iB4];
                                        jArr10[iB4] = jArr10[i45];
                                        jArr10[i45] = j21;
                                        i = i45 - 1;
                                    }
                                    jArr9[jArr9.length - 1] = (jArr9[0] & j19) | Long.MIN_VALUE;
                                    i36 = i + 1;
                                    i35 = i35;
                                }
                                j17 = j19;
                                c2 = c3;
                                z2 = z2;
                            } else {
                                i36++;
                            }
                        }
                        z = z2;
                        rx4Var4.e = rb6.a(rx4Var4.c) - rx4Var4.d;
                    }
                    iB = rx4Var4.b(i15);
                }
                iNumberOfTrailingZeros2 = iB;
                rx4Var4.d++;
                int i46 = rx4Var4.e;
                long[] jArr11 = rx4Var4.a;
                int i47 = iNumberOfTrailingZeros2 >> 3;
                long j22 = jArr11[i47];
                int i48 = (iNumberOfTrailingZeros2 & 7) << 3;
                rx4Var4.e = i46 - (((j22 >> i48) & 255) == j ? z : 0);
                int i49 = rx4Var4.c;
                long j23 = (j22 & (~(255 << i48))) | (j8 << i48);
                jArr11[i47] = j23;
                jArr11[(((iNumberOfTrailingZeros2 - 7) & i49) + (i49 & 7)) >> 3] = j23;
                break;
            }
            i19 += 8;
            i18 = (i18 + i19) & i17;
            i2 = i22;
            j2 = j12;
        }
        rx4Var4.b[iNumberOfTrailingZeros2] = jC;
        return z;
    }
}
