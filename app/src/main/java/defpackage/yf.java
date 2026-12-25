package defpackage;

import android.graphics.Typeface;
import android.os.LocaleList;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.ScaleXSpan;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class yf implements wh5 {
    public final String U;
    public final hd7 V;
    public final List W;
    public final List X;
    public final m53 Y;
    public final dc2 Z;
    public final uh a0;
    public final CharSequence b0;
    public final i64 c0;
    public uu4 d0;
    public final boolean e0;
    public final int f0;
    public final int g0;

    /* JADX WARN: Code duplicated, block: B:15:0x0071  */
    /* JADX WARN: Code duplicated, block: B:18:0x0076  */
    /* JADX WARN: Code duplicated, block: B:197:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:199:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:200:0x03db  */
    /* JADX WARN: Code duplicated, block: B:203:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:204:0x0400  */
    /* JADX WARN: Code duplicated, block: B:210:0x040d  */
    /* JADX WARN: Code duplicated, block: B:217:0x042d  */
    /* JADX WARN: Code duplicated, block: B:218:0x042f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0433  */
    /* JADX WARN: Code duplicated, block: B:223:0x0441  */
    /* JADX WARN: Code duplicated, block: B:226:0x0448  */
    /* JADX WARN: Code duplicated, block: B:228:0x044e  */
    /* JADX WARN: Code duplicated, block: B:233:0x0464  */
    /* JADX WARN: Code duplicated, block: B:234:0x0467  */
    /* JADX WARN: Code duplicated, block: B:237:0x046d  */
    /* JADX WARN: Code duplicated, block: B:238:0x0470  */
    /* JADX WARN: Code duplicated, block: B:242:0x048b  */
    /* JADX WARN: Code duplicated, block: B:244:0x049b  */
    /* JADX WARN: Code duplicated, block: B:246:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:248:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:254:0x04c6  */
    /* JADX WARN: Code duplicated, block: B:255:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:257:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:261:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:262:0x0503  */
    /* JADX WARN: Code duplicated, block: B:264:0x050e  */
    /* JADX WARN: Code duplicated, block: B:265:0x0515  */
    /* JADX WARN: Code duplicated, block: B:269:0x0544  */
    /* JADX WARN: Code duplicated, block: B:271:0x0550  */
    /* JADX WARN: Code duplicated, block: B:273:0x0557  */
    /* JADX WARN: Code duplicated, block: B:280:0x0566  */
    /* JADX WARN: Code duplicated, block: B:284:0x0570  */
    /* JADX WARN: Code duplicated, block: B:293:0x0581  */
    /* JADX WARN: Code duplicated, block: B:296:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:298:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:301:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:303:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:305:0x05ff A[LOOP:8: B:304:0x05fd->B:305:0x05ff, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:308:0x0615  */
    /* JADX WARN: Code duplicated, block: B:310:0x061a  */
    /* JADX WARN: Code duplicated, block: B:312:0x0621  */
    /* JADX WARN: Code duplicated, block: B:314:0x0625  */
    /* JADX WARN: Code duplicated, block: B:315:0x062e  */
    /* JADX WARN: Code duplicated, block: B:317:0x0638  */
    /* JADX WARN: Code duplicated, block: B:319:0x064c  */
    /* JADX WARN: Code duplicated, block: B:328:0x066f  */
    /* JADX WARN: Code duplicated, block: B:333:0x068c  */
    /* JADX WARN: Code duplicated, block: B:335:0x0698  */
    /* JADX WARN: Code duplicated, block: B:337:0x069e  */
    /* JADX WARN: Code duplicated, block: B:342:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:395:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:397:0x07e3  */
    /* JADX WARN: Code duplicated, block: B:399:0x07f1  */
    /* JADX WARN: Code duplicated, block: B:401:0x07f7  */
    /* JADX WARN: Code duplicated, block: B:406:0x0805  */
    /* JADX WARN: Code duplicated, block: B:420:0x0853  */
    /* JADX WARN: Code duplicated, block: B:422:0x0864  */
    /* JADX WARN: Code duplicated, block: B:423:0x0868  */
    /* JADX WARN: Code duplicated, block: B:425:0x0873  */
    /* JADX WARN: Code duplicated, block: B:428:0x087d A[LOOP:6: B:427:0x087b->B:428:0x087d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:431:0x088e  */
    /* JADX WARN: Code duplicated, block: B:433:0x0899  */
    /* JADX WARN: Code duplicated, block: B:435:0x08a6 A[LOOP:7: B:434:0x08a4->B:435:0x08a6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:438:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:442:0x08c5  */
    /* JADX WARN: Code duplicated, block: B:454:0x0569 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:471:0x065e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:433:0x0899, please report this as an issue */
    public yf(String str, hd7 hd7Var, List list, List list2, m53 m53Var, dc2 dc2Var, boolean z) throws Throwable {
        boolean zBooleanValue;
        Locale locale;
        int i;
        Object obj;
        xf xfVar;
        Typeface typeface;
        CharSequence charSequence;
        Spannable spannableString;
        px6 px6Var;
        yh5 yh5Var;
        om5 om5Var;
        boolean z2;
        bd4 bd4Var;
        float fC;
        int length;
        int i2;
        boolean z3;
        boolean z4;
        int i3;
        ec7 ec7Var;
        dc2 dc2Var2;
        ArrayList arrayList;
        int size;
        int i4;
        n53 n53Var;
        px6 px6Var2;
        dw5 dw5Var;
        int size2;
        int i5;
        int[] iArr;
        int size3;
        int i6;
        int i7;
        int i8;
        int i9;
        int size4;
        px6 px6VarC;
        int i10;
        ArrayList arrayList2;
        px6 px6Var3;
        int i11;
        int i12;
        int i13;
        int size5;
        int i14;
        boolean z5;
        dc2 dc2Var3;
        ec7 ec7Var2;
        int size6;
        int i15;
        int i16;
        mm mmVar;
        long j;
        long jB;
        int size7;
        int i17;
        mm mmVar2;
        jm jmVar;
        int i18;
        int i19;
        int i20;
        mm mmVar3;
        Object obj2;
        int i21;
        int i22;
        dc2 dc2Var4;
        int i23;
        int i24;
        mm mmVar4;
        Object obj3;
        px6 px6Var4;
        long j2;
        long j3;
        int i25;
        long jB2;
        float f;
        float fC2;
        long jB3;
        float fC3;
        cm5 cm5Var;
        CharSequence charSequence2;
        cm5 cm5Var2;
        this.U = str;
        this.V = hd7Var;
        this.W = list;
        this.X = list2;
        this.Y = m53Var;
        this.Z = dc2Var;
        float fB = dc2Var.b();
        uh uhVar = new uh(1);
        ((TextPaint) uhVar).density = fB;
        uhVar.b = ga7.b;
        uhVar.c = 3;
        uhVar.d = io6.d;
        this.a0 = uhVar;
        boolean zB = c99.b(hd7Var);
        px6 px6Var5 = hd7Var.a;
        yh5 yh5Var2 = hd7Var.b;
        int i26 = 0;
        if (zB) {
            i36 i36Var = mq2.a;
            i36 i36Var2 = mq2.a;
            qz6 qz6VarM = (qz6) i36Var2.V;
            if (qz6VarM == null) {
                if (iq2.d()) {
                    qz6VarM = i36Var2.M();
                    i36Var2.V = qz6VarM;
                } else {
                    qz6VarM = h79.a;
                }
            }
            zBooleanValue = ((Boolean) qz6VarM.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e0 = zBooleanValue;
        int i27 = yh5Var2.b;
        kf4 kf4Var = px6Var5.k;
        if (i27 == 4) {
            i = 2;
        } else if (i27 == 5) {
            i = 3;
        } else if (i27 == 1) {
            i = 0;
        } else if (i27 == 2) {
            i = 1;
        } else {
            if (i27 != 3 && i27 != 0) {
                ev2.r("Invalid TextDirection.");
                throw null;
            }
            int layoutDirectionFromLocale = TextUtils.getLayoutDirectionFromLocale((kf4Var == null || (locale = ((jf4) kf4Var.U.get(0)).a) == null) ? Locale.getDefault() : locale);
            if (layoutDirectionFromLocale == 0 || layoutDirectionFromLocale != 1) {
                i = 2;
            } else {
                i = 3;
            }
        }
        this.f0 = i;
        this.g0 = -1;
        xf xfVar2 = new xf(i26, this);
        yc7 yc7Var = yh5Var2.i;
        yc7Var = yc7Var == null ? yc7.c : yc7Var;
        uhVar.setFlags(yc7Var.b ? uhVar.getFlags() | 128 : uhVar.getFlags() & (-129));
        int i28 = yc7Var.a;
        if (i28 == 1) {
            uhVar.setFlags(uhVar.getFlags() | 64);
            uhVar.setHinting(0);
        } else if (i28 == 2) {
            uhVar.getFlags();
            uhVar.setHinting(1);
        } else if (i28 == 3) {
            uhVar.getFlags();
            uhVar.setHinting(0);
        } else {
            uhVar.getFlags();
        }
        int size8 = list.size();
        int i29 = 0;
        while (true) {
            if (i29 >= size8) {
                obj = null;
                break;
            }
            obj = list.get(i29);
            if (((mm) obj).a instanceof px6) {
                break;
            } else {
                i29++;
            }
        }
        boolean z6 = obj != null;
        long j4 = px6Var5.b;
        n63 n63Var = px6Var5.c;
        j63 j63Var = px6Var5.d;
        String str2 = px6Var5.g;
        kf4 kf4Var2 = px6Var5.k;
        cc7 cc7Var = px6Var5.a;
        dc7 dc7Var = px6Var5.j;
        long j5 = px6Var5.h;
        long jB4 = kd7.b(j4);
        boolean z7 = z6;
        if (ld7.a(jB4, 4294967296L)) {
            uhVar.setTextSize(dc2Var.k0(j4));
        } else if (ld7.a(jB4, 8589934592L)) {
            uhVar.setTextSize(kd7.c(j4) * uhVar.getTextSize());
        }
        n53 n53Var2 = px6Var5.f;
        if (n53Var2 == null && j63Var == null && n63Var == null) {
            xfVar = xfVar2;
        } else {
            n63 n63Var2 = n63Var == null ? n63.a0 : n63Var;
            int i30 = j63Var != null ? j63Var.a : 0;
            k63 k63Var = px6Var5.e;
            int i31 = k63Var != null ? k63Var.a : 65535;
            xfVar = xfVar2;
            yf yfVar = (yf) xfVar.V;
            bk7 bk7VarB = ((o53) yfVar.Y).b(n53Var2, n63Var2, i30, i31);
            if (bk7VarB instanceof ak7) {
                Object obj4 = ((ak7) bk7VarB).U;
                obj4.getClass();
                typeface = (Typeface) obj4;
            } else {
                uu4 uu4Var = new uu4(bk7VarB, yfVar.d0);
                yfVar.d0 = uu4Var;
                Object obj5 = uu4Var.X;
                obj5.getClass();
                typeface = (Typeface) obj5;
            }
            uhVar.setTypeface(typeface);
        }
        if (kf4Var2 != null) {
            kf4 kf4Var3 = kf4.W;
            if (!kf4Var2.equals(am5.a.r())) {
                ArrayList arrayList3 = new ArrayList(ye1.r(kf4Var2, 10));
                Iterator it = kf4Var2.U.iterator();
                while (it.hasNext()) {
                    arrayList3.add(((jf4) it.next()).a);
                }
                Locale[] localeArr = (Locale[]) arrayList3.toArray(new Locale[0]);
                uhVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
            }
        }
        if (str2 != null && !str2.equals("")) {
            uhVar.setFontFeatureSettings(str2);
        }
        if (dc7Var != null && !dc7Var.equals(dc7.c)) {
            uhVar.setTextScaleX(uhVar.getTextScaleX() * dc7Var.a);
            uhVar.setTextSkewX(uhVar.getTextSkewX() + dc7Var.b);
        }
        uhVar.d(cc7Var.a());
        uhVar.c(cc7Var.b(), 9205357640488583168L, cc7Var.c());
        uhVar.f(px6Var5.n);
        uhVar.g(px6Var5.m);
        uhVar.e(px6Var5.p);
        if (ld7.a(kd7.b(j5), 4294967296L) && kd7.c(j5) != 0.0f) {
            float textScaleX = uhVar.getTextScaleX() * uhVar.getTextSize();
            float fK0 = dc2Var.k0(j5);
            if (textScaleX != 0.0f) {
                uhVar.setLetterSpacing(fK0 / textScaleX);
            }
        } else if (ld7.a(kd7.b(j5), 8589934592L)) {
            uhVar.setLetterSpacing(kd7.c(j5));
        }
        long j6 = px6Var5.l;
        v10 v10Var = px6Var5.i;
        boolean z8 = z7 && ld7.a(kd7.b(j5), 4294967296L) && kd7.c(j5) != 0.0f;
        long j7 = ef1.j;
        boolean z9 = (ef1.d(j6, j7) || ef1.d(j6, ef1.i)) ? false : true;
        boolean z10 = (v10Var == null || Float.compare(v10Var.a, 0.0f) == 0) ? false : true;
        px6 px6Var6 = (z8 || z9 || z10) ? new px6(0L, 0L, (n63) null, (j63) null, (k63) null, (n53) null, (String) null, z8 ? j5 : kd7.c, z10 ? v10Var : null, (dc7) null, (kf4) null, z9 ? j6 : j7, (ga7) null, (io6) null, 63103) : null;
        List list3 = this.W;
        if (px6Var6 != null) {
            int size9 = list3.size() + 1;
            ArrayList arrayList4 = new ArrayList(size9);
            int i32 = 0;
            while (i32 < size9) {
                arrayList4.add(i32 == 0 ? new mm(px6Var6, 0, this.U.length()) : (mm) this.W.get(i32 - 1));
                i32++;
            }
            list3 = arrayList4;
        }
        String str3 = this.U;
        float textSize = this.a0.getTextSize();
        hd7 hd7Var2 = this.V;
        List list4 = this.X;
        dc2 dc2Var5 = this.Z;
        boolean z11 = this.e0;
        String str4 = this.U;
        if (this.g0 == -1) {
            this.g0 = (str4.length() > 512 || r27.x(str4, '\n')) ? 1 : 0;
        }
        vf vfVar = wf.a;
        if (z11 && iq2.d()) {
            om5 om5Var2 = hd7Var2.c;
            wq2 wq2Var = (om5Var2 == null || (cm5Var2 = om5Var2.b) == null) ? null : new wq2(cm5Var2.b);
            CharSequence charSequenceG = iq2.a().g(0, str3.length(), (wq2Var != null && wq2Var.a == 2) ? 1 : 0, str3);
            charSequenceG.getClass();
            charSequence = charSequenceG;
        } else {
            charSequence = str3;
        }
        if (list3.isEmpty() && list4.isEmpty() && oz3.d(hd7Var2.b.d, ec7.c)) {
            charSequence2 = charSequence;
            if ((hd7Var2.b.c & 1095216660480L) != 0) {
                if (charSequence instanceof Spannable) {
                    spannableString = (Spannable) charSequence;
                } else {
                    spannableString = new SpannableString(charSequence);
                }
                px6Var = hd7Var2.a;
                yh5Var = hd7Var2.b;
                if (oz3.d(px6Var.m, ga7.c)) {
                    spannableString.setSpan(wf.a, 0, str3.length(), 33);
                }
                om5Var = hd7Var2.c;
                if (om5Var != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    bd4Var = yh5Var.f;
                    if (bd4Var == null) {
                    }
                    fC = i5a.c(yh5Var.c, textSize, dc2Var5);
                    if (Float.isNaN(fC)) {
                        i3 = 0;
                    } else {
                        if (spannableString.length() == 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i33 = length;
                        i2 = bd4Var.b;
                        if ((i2 & 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i2 & 16) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i3 = 0;
                        spannableString.setSpan(new cd4(fC, i33, z3, z4, bd4Var.a, bd4Var.c), 0, spannableString.length(), 33);
                    }
                } else {
                    bd4Var = yh5Var.f;
                    if (bd4Var == null) {
                    }
                    fC = i5a.c(yh5Var.c, textSize, dc2Var5);
                    if (Float.isNaN(fC)) {
                        if (spannableString.length() == 0) {
                            length = spannableString.length() + 1;
                        } else {
                            length = spannableString.length();
                        }
                        int i34 = length;
                        i2 = bd4Var.b;
                        if ((i2 & 1) > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i2 & 16) > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        i3 = 0;
                        spannableString.setSpan(new cd4(fC, i34, z3, z4, bd4Var.a, bd4Var.c), 0, spannableString.length(), 33);
                    } else {
                        i3 = 0;
                    }
                }
                ec7Var = yh5Var.d;
                if (ec7Var != null) {
                    j2 = ec7Var.a;
                    j3 = ec7Var.b;
                    i25 = i3;
                    if (!kd7.a(j2, jaa.f(i25))) {
                        jB2 = kd7.b(j2);
                        if (ld7.a(jB2, 4294967296L)) {
                            dc2Var2 = dc2Var5;
                            f = textSize;
                            fC2 = dc2Var2.k0(j2);
                        } else {
                            f = textSize;
                            dc2Var2 = dc2Var5;
                            if (ld7.a(jB2, 8589934592L)) {
                                fC2 = kd7.c(j2) * f;
                            } else {
                                fC2 = 0.0f;
                            }
                        }
                        jB3 = kd7.b(j3);
                        if (ld7.a(jB3, 4294967296L)) {
                            fC3 = dc2Var2.k0(j3);
                        } else if (ld7.a(jB3, 8589934592L)) {
                            fC3 = kd7.c(j3) * f;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    } else {
                        jB2 = kd7.b(j2);
                        if (ld7.a(jB2, 4294967296L)) {
                            dc2Var2 = dc2Var5;
                            f = textSize;
                            fC2 = dc2Var2.k0(j2);
                        } else {
                            f = textSize;
                            dc2Var2 = dc2Var5;
                            if (ld7.a(jB2, 8589934592L)) {
                                fC2 = kd7.c(j2) * f;
                            } else {
                                fC2 = 0.0f;
                            }
                        }
                        jB3 = kd7.b(j3);
                        if (ld7.a(jB3, 4294967296L)) {
                            fC3 = dc2Var2.k0(j3);
                        } else if (ld7.a(jB3, 8589934592L)) {
                            fC3 = kd7.c(j3) * f;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                } else {
                    dc2Var2 = dc2Var5;
                }
                arrayList = new ArrayList(list3.size());
                size = list3.size();
                for (i4 = 0; i4 < size; i4++) {
                    mmVar4 = (mm) list3.get(i4);
                    obj3 = mmVar4.a;
                    if (obj3 instanceof px6) {
                        px6Var4 = (px6) obj3;
                        if (px6Var4.f == null) {
                            arrayList.add(mmVar4);
                        } else {
                            arrayList.add(mmVar4);
                        }
                    }
                }
                n53Var = px6Var.f;
                if (n53Var != null) {
                    px6Var2 = new px6(0L, 0L, px6Var.c, px6Var.d, px6Var.e, n53Var, (String) null, 0L, (v10) null, (dc7) null, (kf4) null, 0L, (ga7) null, (io6) null, 65475);
                } else {
                    px6Var2 = new px6(0L, 0L, px6Var.c, px6Var.d, px6Var.e, n53Var, (String) null, 0L, (v10) null, (dc7) null, (kf4) null, 0L, (ga7) null, (io6) null, 65475);
                }
                dw5Var = new dw5(3, spannableString, xfVar);
                if (arrayList.size() > 1) {
                    size2 = arrayList.size();
                    i5 = size2 * 2;
                    iArr = new int[i5];
                    size3 = arrayList.size();
                    for (i6 = 0; i6 < size3; i6++) {
                        mm mmVar5 = (mm) arrayList.get(i6);
                        iArr[i6] = mmVar5.b;
                        iArr[i6 + size2] = mmVar5.c;
                    }
                    if (i5 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i5 == 0) {
                        b66.l("Array is empty.");
                        throw null;
                    }
                    i7 = iArr[0];
                    i8 = 0;
                    while (i8 < i5) {
                        i9 = iArr[i8];
                        if (i9 == i7) {
                            arrayList2 = arrayList;
                            px6Var3 = px6Var2;
                            i11 = i5;
                        } else {
                            size4 = arrayList.size();
                            px6VarC = px6Var2;
                            i10 = 0;
                            while (i10 < size4) {
                                ArrayList arrayList5 = arrayList;
                                mm mmVar6 = (mm) arrayList.get(i10);
                                px6 px6Var7 = px6Var2;
                                i12 = mmVar6.b;
                                int i35 = i5;
                                i13 = mmVar6.c;
                                if (i12 == i13) {
                                }
                                i10++;
                                arrayList = arrayList5;
                                px6Var2 = px6Var7;
                                i5 = i35;
                            }
                            arrayList2 = arrayList;
                            px6Var3 = px6Var2;
                            i11 = i5;
                            if (px6VarC != null) {
                                dw5Var.h(px6VarC, Integer.valueOf(i7), Integer.valueOf(i9));
                            }
                            i7 = i9;
                        }
                        i8++;
                        arrayList = arrayList2;
                        px6Var2 = px6Var3;
                        i5 = i11;
                    }
                } else if (!arrayList.isEmpty()) {
                    px6 px6Var8 = (px6) ((mm) arrayList.get(0)).a;
                    dw5Var.h(px6Var2 != null ? px6Var2.c(px6Var8) : px6Var8, Integer.valueOf(((mm) arrayList.get(0)).b), Integer.valueOf(((mm) arrayList.get(0)).c));
                }
                size5 = list3.size();
                i14 = 0;
                z5 = false;
                while (i14 < size5) {
                    mmVar3 = (mm) list3.get(i14);
                    obj2 = mmVar3.a;
                    if (obj2 instanceof px6) {
                        i23 = mmVar3.b;
                        int i36 = mmVar3.c;
                        if (i23 >= 0) {
                            i21 = size5;
                            i22 = i14;
                            z5 = z5;
                            dc2Var4 = dc2Var2;
                            z5 = z5;
                        } else {
                            i21 = size5;
                            i22 = i14;
                            z5 = z5;
                            dc2Var4 = dc2Var2;
                            z5 = z5;
                        }
                    } else {
                        i21 = size5;
                        i22 = i14;
                        z5 = z5;
                        dc2Var4 = dc2Var2;
                        z5 = z5;
                    }
                    i14 = i22 + 1;
                    size5 = i21;
                    dc2Var2 = dc2Var4;
                }
                dc2Var3 = dc2Var2;
                if (z5) {
                    size7 = list3.size();
                    i17 = 0;
                    while (i17 < size7) {
                        mmVar2 = (mm) list3.get(i17);
                        jmVar = (jm) mmVar2.a;
                        if (jmVar instanceof px6) {
                            i20 = mmVar2.b;
                            int i37 = mmVar2.c;
                            if (i20 >= 0) {
                                i18 = size7;
                                i19 = i17;
                            } else {
                                i18 = size7;
                                i19 = i17;
                            }
                        } else {
                            i18 = size7;
                            i19 = i17;
                        }
                        i17 = i19 + 1;
                        size7 = i18;
                    }
                }
                ec7Var2 = yh5Var.d;
                if (ec7Var2 != null) {
                    j = ec7Var2.a;
                    jB = kd7.b(j);
                    if (ld7.a(jB, 4294967296L)) {
                        dc2Var3.k0(j);
                    } else if (ld7.a(jB, 8589934592L)) {
                        kd7.c(j);
                    }
                }
                size6 = list3.size();
                for (i15 = 0; i15 < size6; i15++) {
                    Object obj6 = ((mm) list3.get(i15)).a;
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                    mmVar = (mm) list4.get(0);
                    if (mmVar.a != null) {
                        e83.s();
                        throw null;
                    }
                    for (Object obj7 : spannableString.getSpans(mmVar.b, mmVar.c, wj7.class)) {
                        spannableString.removeSpan((wj7) obj7);
                    }
                    throw null;
                }
            }
        } else {
            if (charSequence instanceof Spannable) {
                spannableString = (Spannable) charSequence;
            } else {
                spannableString = new SpannableString(charSequence);
            }
            px6Var = hd7Var2.a;
            yh5Var = hd7Var2.b;
            if (oz3.d(px6Var.m, ga7.c)) {
                spannableString.setSpan(wf.a, 0, str3.length(), 33);
            }
            om5Var = hd7Var2.c;
            if (om5Var != null || (cm5Var = om5Var.b) == null) {
                z2 = false;
            } else {
                z2 = cm5Var.a;
            }
            if (z2 || yh5Var.f != null) {
                bd4Var = yh5Var.f;
                bd4Var = bd4Var == null ? bd4.d : bd4Var;
                fC = i5a.c(yh5Var.c, textSize, dc2Var5);
                if (Float.isNaN(fC)) {
                    if (spannableString.length() == 0 && r27.H(spannableString) != '\n') {
                        length = spannableString.length();
                    } else {
                        length = spannableString.length() + 1;
                    }
                    int i38 = length;
                    i2 = bd4Var.b;
                    if ((i2 & 1) > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i2 & 16) > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i3 = 0;
                    spannableString.setSpan(new cd4(fC, i38, z3, z4, bd4Var.a, bd4Var.c), 0, spannableString.length(), 33);
                }
                ec7Var = yh5Var.d;
                if (ec7Var != null) {
                    j2 = ec7Var.a;
                    j3 = ec7Var.b;
                    i25 = i3;
                    if ((!kd7.a(j2, jaa.f(i25)) && kd7.a(j3, jaa.f(i25))) || (j2 & 1095216660480L) == r13 || (j3 & 1095216660480L) == 0) {
                        dc2Var2 = dc2Var5;
                    } else {
                        jB2 = kd7.b(j2);
                        if (ld7.a(jB2, 4294967296L)) {
                            dc2Var2 = dc2Var5;
                            f = textSize;
                            fC2 = dc2Var2.k0(j2);
                        } else {
                            f = textSize;
                            dc2Var2 = dc2Var5;
                            if (ld7.a(jB2, 8589934592L)) {
                                fC2 = kd7.c(j2) * f;
                            } else {
                                fC2 = 0.0f;
                            }
                        }
                        jB3 = kd7.b(j3);
                        if (ld7.a(jB3, 4294967296L)) {
                            fC3 = dc2Var2.k0(j3);
                        } else if (ld7.a(jB3, 8589934592L)) {
                            fC3 = kd7.c(j3) * f;
                        } else {
                            fC3 = 0.0f;
                        }
                        spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                    }
                } else {
                    dc2Var2 = dc2Var5;
                }
                arrayList = new ArrayList(list3.size());
                size = list3.size();
                while (i4 < size) {
                    mmVar4 = (mm) list3.get(i4);
                    obj3 = mmVar4.a;
                    if (obj3 instanceof px6) {
                        px6Var4 = (px6) obj3;
                        if (px6Var4.f == null || px6Var4.d != null || px6Var4.c != null || ((px6) obj3).e != null) {
                            arrayList.add(mmVar4);
                        }
                    }
                }
                n53Var = px6Var.f;
                if (n53Var != null && px6Var.d == null && px6Var.c == null && px6Var.e == null) {
                    px6Var2 = null;
                } else {
                    px6Var2 = new px6(0L, 0L, px6Var.c, px6Var.d, px6Var.e, n53Var, (String) null, 0L, (v10) null, (dc7) null, (kf4) null, 0L, (ga7) null, (io6) null, 65475);
                }
                dw5Var = new dw5(3, spannableString, xfVar);
                if (arrayList.size() > 1) {
                    size2 = arrayList.size();
                    i5 = size2 * 2;
                    iArr = new int[i5];
                    size3 = arrayList.size();
                    while (i6 < size3) {
                        mm mmVar7 = (mm) arrayList.get(i6);
                        iArr[i6] = mmVar7.b;
                        iArr[i6 + size2] = mmVar7.c;
                    }
                    if (i5 > 1) {
                        Arrays.sort(iArr);
                    }
                    if (i5 == 0) {
                        b66.l("Array is empty.");
                        throw null;
                    }
                    i7 = iArr[0];
                    i8 = 0;
                    while (i8 < i5) {
                        i9 = iArr[i8];
                        if (i9 == i7) {
                            arrayList2 = arrayList;
                            px6Var3 = px6Var2;
                            i11 = i5;
                        } else {
                            size4 = arrayList.size();
                            px6VarC = px6Var2;
                            i10 = 0;
                            while (i10 < size4) {
                                ArrayList arrayList6 = arrayList;
                                mm mmVar8 = (mm) arrayList.get(i10);
                                px6 px6Var9 = px6Var2;
                                i12 = mmVar8.b;
                                int i39 = i5;
                                i13 = mmVar8.c;
                                if (i12 == i13 && om.b(i7, i9, i12, i13)) {
                                    px6 px6Var10 = (px6) mmVar8.a;
                                    px6VarC = px6VarC == null ? px6Var10 : px6VarC.c(px6Var10);
                                }
                                i10++;
                                arrayList = arrayList6;
                                px6Var2 = px6Var9;
                                i5 = i39;
                            }
                            arrayList2 = arrayList;
                            px6Var3 = px6Var2;
                            i11 = i5;
                            if (px6VarC != null) {
                                dw5Var.h(px6VarC, Integer.valueOf(i7), Integer.valueOf(i9));
                            }
                            i7 = i9;
                        }
                        i8++;
                        arrayList = arrayList2;
                        px6Var2 = px6Var3;
                        i5 = i11;
                    }
                } else if (!arrayList.isEmpty()) {
                    px6 px6Var11 = (px6) ((mm) arrayList.get(0)).a;
                    dw5Var.h(px6Var2 != null ? px6Var2.c(px6Var11) : px6Var11, Integer.valueOf(((mm) arrayList.get(0)).b), Integer.valueOf(((mm) arrayList.get(0)).c));
                }
                size5 = list3.size();
                i14 = 0;
                z5 = false;
                while (i14 < size5) {
                    mmVar3 = (mm) list3.get(i14);
                    obj2 = mmVar3.a;
                    if (obj2 instanceof px6) {
                        i23 = mmVar3.b;
                        int i310 = mmVar3.c;
                        if (i23 >= 0 || i23 >= spannableString.length() || i310 <= i23 || i310 > spannableString.length()) {
                            i21 = size5;
                            i22 = i14;
                            z5 = z5;
                            dc2Var4 = dc2Var2;
                        } else {
                            px6 px6Var12 = (px6) obj2;
                            i21 = size5;
                            i22 = i14;
                            long j8 = px6Var12.h;
                            v10 v10Var2 = px6Var12.i;
                            cc7 cc7Var2 = px6Var12.a;
                            if (v10Var2 != null) {
                                spannableString.setSpan(new w10(0, v10Var2.a), i23, i310, 33);
                            }
                            i5a.d(spannableString, cc7Var2.a(), i23, i310);
                            x80 x80VarB = cc7Var2.b();
                            float fC4 = cc7Var2.c();
                            if (x80VarB != null) {
                                if (x80VarB instanceof ex6) {
                                    i5a.d(spannableString, ((ex6) x80VarB).a, i23, i310);
                                } else {
                                    spannableString.setSpan(new ho6((go6) x80VarB, fC4), i23, i310, 33);
                                }
                            }
                            ga7 ga7Var = px6Var12.m;
                            if (ga7Var != null) {
                                int i40 = ga7Var.a;
                                ha7 ha7Var = new ha7((i40 | 1) == i40, (i40 | 2) == i40);
                                i24 = 33;
                                spannableString.setSpan(ha7Var, i23, i310, 33);
                            } else {
                                i24 = 33;
                            }
                            dc2Var4 = dc2Var2;
                            i5a.e(spannableString, px6Var12.b, dc2Var4, i23, i310);
                            String str5 = px6Var12.g;
                            if (str5 != null) {
                                spannableString.setSpan(new q53(0, str5), i23, i310, i24);
                            }
                            dc7 dc7Var2 = px6Var12.j;
                            if (dc7Var2 != null) {
                                spannableString.setSpan(new ScaleXSpan(dc7Var2.a), i23, i310, i24);
                                spannableString.setSpan(new w10(1, dc7Var2.b), i23, i310, i24);
                            }
                            i5a.f(spannableString, px6Var12.k, i23, i310);
                            long j9 = px6Var12.l;
                            if (j9 != 16) {
                                spannableString.setSpan(new BackgroundColorSpan(hw4.j(j9)), i23, i310, i24);
                            }
                            io6 io6Var = px6Var12.n;
                            if (io6Var != null) {
                                long j10 = io6Var.b;
                                int iJ = hw4.j(io6Var.a);
                                float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
                                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
                                float f2 = io6Var.c;
                                lo6 lo6Var = new lo6(iJ, fIntBitsToFloat, fIntBitsToFloat2, f2 == 0.0f ? Float.MIN_VALUE : f2);
                                i24 = 33;
                                spannableString.setSpan(lo6Var, i23, i310, 33);
                            }
                            mj2 mj2Var = px6Var12.p;
                            if (mj2Var != null) {
                                spannableString.setSpan(new nj2(mj2Var), i23, i310, i24);
                            }
                            z5 = (ld7.a(kd7.b(j8), 4294967296L) || ld7.a(kd7.b(j8), 8589934592L)) ? true : z5;
                        }
                        z5 = z5;
                    } else {
                        i21 = size5;
                        i22 = i14;
                        z5 = z5;
                        dc2Var4 = dc2Var2;
                        z5 = z5;
                    }
                    i14 = i22 + 1;
                    size5 = i21;
                    dc2Var2 = dc2Var4;
                }
                dc2Var3 = dc2Var2;
                if (z5) {
                    size7 = list3.size();
                    i17 = 0;
                    while (i17 < size7) {
                        mmVar2 = (mm) list3.get(i17);
                        jmVar = (jm) mmVar2.a;
                        if (jmVar instanceof px6) {
                            i20 = mmVar2.b;
                            int i311 = mmVar2.c;
                            if (i20 >= 0 || i20 >= spannableString.length() || i311 <= i20 || i311 > spannableString.length()) {
                                i18 = size7;
                                i19 = i17;
                            } else {
                                long j11 = ((px6) jmVar).h;
                                long jB5 = kd7.b(j11);
                                i18 = size7;
                                i19 = i17;
                                Object nb4Var = ld7.a(jB5, 4294967296L) ? new nb4(dc2Var3.k0(j11)) : ld7.a(jB5, 8589934592L) ? new mb4(kd7.c(j11)) : null;
                                if (nb4Var != null) {
                                    spannableString.setSpan(nb4Var, i20, i311, 33);
                                }
                            }
                        } else {
                            i18 = size7;
                            i19 = i17;
                        }
                        i17 = i19 + 1;
                        size7 = i18;
                    }
                }
                ec7Var2 = yh5Var.d;
                if (ec7Var2 != null) {
                    j = ec7Var2.a;
                    jB = kd7.b(j);
                    if (ld7.a(jB, 4294967296L)) {
                        dc2Var3.k0(j);
                    } else if (ld7.a(jB, 8589934592L)) {
                        kd7.c(j);
                    }
                }
                size6 = list3.size();
                while (i15 < size6) {
                    Object obj8 = ((mm) list3.get(i15)).a;
                }
                charSequence2 = spannableString;
                if (list4.size() > 0) {
                    mmVar = (mm) list4.get(0);
                    if (mmVar.a != null) {
                        e83.s();
                        throw null;
                    }
                    while (i16 < r1) {
                        spannableString.removeSpan((wj7) obj7);
                    }
                    throw null;
                }
            } else {
                float fC5 = i5a.c(yh5Var.c, textSize, dc2Var5);
                if (!Float.isNaN(fC5)) {
                    spannableString.setSpan(new xc4(fC5), 0, spannableString.length(), 33);
                }
            }
            i3 = 0;
            ec7Var = yh5Var.d;
            if (ec7Var != null) {
                j2 = ec7Var.a;
                j3 = ec7Var.b;
                i25 = i3;
                if (!kd7.a(j2, jaa.f(i25))) {
                    jB2 = kd7.b(j2);
                    if (ld7.a(jB2, 4294967296L)) {
                        dc2Var2 = dc2Var5;
                        f = textSize;
                        fC2 = dc2Var2.k0(j2);
                    } else {
                        f = textSize;
                        dc2Var2 = dc2Var5;
                        if (ld7.a(jB2, 8589934592L)) {
                            fC2 = kd7.c(j2) * f;
                        } else {
                            fC2 = 0.0f;
                        }
                    }
                    jB3 = kd7.b(j3);
                    if (ld7.a(jB3, 4294967296L)) {
                        fC3 = dc2Var2.k0(j3);
                    } else if (ld7.a(jB3, 8589934592L)) {
                        fC3 = kd7.c(j3) * f;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                } else {
                    jB2 = kd7.b(j2);
                    if (ld7.a(jB2, 4294967296L)) {
                        dc2Var2 = dc2Var5;
                        f = textSize;
                        fC2 = dc2Var2.k0(j2);
                    } else {
                        f = textSize;
                        dc2Var2 = dc2Var5;
                        if (ld7.a(jB2, 8589934592L)) {
                            fC2 = kd7.c(j2) * f;
                        } else {
                            fC2 = 0.0f;
                        }
                    }
                    jB3 = kd7.b(j3);
                    if (ld7.a(jB3, 4294967296L)) {
                        fC3 = dc2Var2.k0(j3);
                    } else if (ld7.a(jB3, 8589934592L)) {
                        fC3 = kd7.c(j3) * f;
                    } else {
                        fC3 = 0.0f;
                    }
                    spannableString.setSpan(new LeadingMarginSpan.Standard((int) Math.ceil(fC2), (int) Math.ceil(fC3)), 0, spannableString.length(), 33);
                }
            } else {
                dc2Var2 = dc2Var5;
            }
            arrayList = new ArrayList(list3.size());
            size = list3.size();
            while (i4 < size) {
                mmVar4 = (mm) list3.get(i4);
                obj3 = mmVar4.a;
                if (obj3 instanceof px6) {
                    px6Var4 = (px6) obj3;
                    if (px6Var4.f == null) {
                        arrayList.add(mmVar4);
                    } else {
                        arrayList.add(mmVar4);
                    }
                }
            }
            n53Var = px6Var.f;
            if (n53Var != null) {
                px6Var2 = new px6(0L, 0L, px6Var.c, px6Var.d, px6Var.e, n53Var, (String) null, 0L, (v10) null, (dc7) null, (kf4) null, 0L, (ga7) null, (io6) null, 65475);
            } else {
                px6Var2 = new px6(0L, 0L, px6Var.c, px6Var.d, px6Var.e, n53Var, (String) null, 0L, (v10) null, (dc7) null, (kf4) null, 0L, (ga7) null, (io6) null, 65475);
            }
            dw5Var = new dw5(3, spannableString, xfVar);
            if (arrayList.size() > 1) {
                size2 = arrayList.size();
                i5 = size2 * 2;
                iArr = new int[i5];
                size3 = arrayList.size();
                while (i6 < size3) {
                    mm mmVar9 = (mm) arrayList.get(i6);
                    iArr[i6] = mmVar9.b;
                    iArr[i6 + size2] = mmVar9.c;
                }
                if (i5 > 1) {
                    Arrays.sort(iArr);
                }
                if (i5 == 0) {
                    b66.l("Array is empty.");
                    throw null;
                }
                i7 = iArr[0];
                i8 = 0;
                while (i8 < i5) {
                    i9 = iArr[i8];
                    if (i9 == i7) {
                        arrayList2 = arrayList;
                        px6Var3 = px6Var2;
                        i11 = i5;
                    } else {
                        size4 = arrayList.size();
                        px6VarC = px6Var2;
                        i10 = 0;
                        while (i10 < size4) {
                            ArrayList arrayList7 = arrayList;
                            mm mmVar10 = (mm) arrayList.get(i10);
                            px6 px6Var13 = px6Var2;
                            i12 = mmVar10.b;
                            int i312 = i5;
                            i13 = mmVar10.c;
                            if (i12 == i13) {
                            }
                            i10++;
                            arrayList = arrayList7;
                            px6Var2 = px6Var13;
                            i5 = i312;
                        }
                        arrayList2 = arrayList;
                        px6Var3 = px6Var2;
                        i11 = i5;
                        if (px6VarC != null) {
                            dw5Var.h(px6VarC, Integer.valueOf(i7), Integer.valueOf(i9));
                        }
                        i7 = i9;
                    }
                    i8++;
                    arrayList = arrayList2;
                    px6Var2 = px6Var3;
                    i5 = i11;
                }
            } else if (!arrayList.isEmpty()) {
                px6 px6Var14 = (px6) ((mm) arrayList.get(0)).a;
                dw5Var.h(px6Var2 != null ? px6Var2.c(px6Var14) : px6Var14, Integer.valueOf(((mm) arrayList.get(0)).b), Integer.valueOf(((mm) arrayList.get(0)).c));
            }
            size5 = list3.size();
            i14 = 0;
            z5 = false;
            while (i14 < size5) {
                mmVar3 = (mm) list3.get(i14);
                obj2 = mmVar3.a;
                if (obj2 instanceof px6) {
                    i23 = mmVar3.b;
                    int i313 = mmVar3.c;
                    if (i23 >= 0) {
                        i21 = size5;
                        i22 = i14;
                        z5 = z5;
                        dc2Var4 = dc2Var2;
                        z5 = z5;
                    } else {
                        i21 = size5;
                        i22 = i14;
                        z5 = z5;
                        dc2Var4 = dc2Var2;
                        z5 = z5;
                    }
                } else {
                    i21 = size5;
                    i22 = i14;
                    z5 = z5;
                    dc2Var4 = dc2Var2;
                    z5 = z5;
                }
                i14 = i22 + 1;
                size5 = i21;
                dc2Var2 = dc2Var4;
            }
            dc2Var3 = dc2Var2;
            if (z5) {
                size7 = list3.size();
                i17 = 0;
                while (i17 < size7) {
                    mmVar2 = (mm) list3.get(i17);
                    jmVar = (jm) mmVar2.a;
                    if (jmVar instanceof px6) {
                        i20 = mmVar2.b;
                        int i314 = mmVar2.c;
                        if (i20 >= 0) {
                            i18 = size7;
                            i19 = i17;
                        } else {
                            i18 = size7;
                            i19 = i17;
                        }
                    } else {
                        i18 = size7;
                        i19 = i17;
                    }
                    i17 = i19 + 1;
                    size7 = i18;
                }
            }
            ec7Var2 = yh5Var.d;
            if (ec7Var2 != null) {
                j = ec7Var2.a;
                jB = kd7.b(j);
                if (ld7.a(jB, 4294967296L)) {
                    dc2Var3.k0(j);
                } else if (ld7.a(jB, 8589934592L)) {
                    kd7.c(j);
                }
            }
            size6 = list3.size();
            while (i15 < size6) {
                Object obj9 = ((mm) list3.get(i15)).a;
            }
            charSequence2 = spannableString;
            if (list4.size() > 0) {
                mmVar = (mm) list4.get(0);
                if (mmVar.a != null) {
                    e83.s();
                    throw null;
                }
                while (i16 < r1) {
                    spannableString.removeSpan((wj7) obj7);
                }
                throw null;
            }
        }
        this.b0 = charSequence2;
        this.c0 = new i64(charSequence2, this.a0, this.f0);
    }

    @Override // defpackage.wh5
    public final float b() {
        i64 i64Var = this.c0;
        float f = i64Var.e;
        TextPaint textPaint = i64Var.b;
        if (!Float.isNaN(f)) {
            return i64Var.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = i64Var.a;
        lineInstance.setText(new q91(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, aa9.a);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new ox3(i, next, 1));
            } else {
                ox3 ox3Var = (ox3) priorityQueue.peek();
                if (ox3Var != null && ox3Var.V - ox3Var.U < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new ox3(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                e83.b();
                return 0.0f;
            }
            ox3 ox3Var2 = (ox3) it.next();
            desiredWidth = Layout.getDesiredWidth(i64Var.b(), ox3Var2.U, ox3Var2.V, textPaint);
            while (it.hasNext()) {
                ox3 ox3Var3 = (ox3) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(i64Var.b(), ox3Var3.U, ox3Var3.V, textPaint));
            }
        }
        i64Var.e = desiredWidth;
        return desiredWidth;
    }

    @Override // defpackage.wh5
    public final boolean c() {
        uu4 uu4Var = this.d0;
        if (uu4Var != null ? uu4Var.R() : false) {
            return true;
        }
        if (!this.e0 && c99.b(this.V)) {
            i36 i36Var = mq2.a;
            i36 i36Var2 = mq2.a;
            qz6 qz6VarM = (qz6) i36Var2.V;
            if (qz6VarM == null) {
                if (iq2.d()) {
                    qz6VarM = i36Var2.M();
                    i36Var2.V = qz6VarM;
                } else {
                    qz6VarM = h79.a;
                }
            }
            if (((Boolean) qz6VarM.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wh5
    public final float i() {
        return this.c0.c();
    }
}
