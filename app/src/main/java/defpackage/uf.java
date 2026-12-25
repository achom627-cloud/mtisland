package defpackage;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.SegmentFinder;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class uf {
    public final yf a;
    public final int b;
    public final long c;
    public final qc7 d;
    public final CharSequence e;
    public final float f;
    public final List g;

    /* JADX WARN: Code duplicated, block: B:100:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x013f  */
    /* JADX WARN: Code duplicated, block: B:105:0x014a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0196  */
    /* JADX WARN: Code duplicated, block: B:137:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:140:0x0210  */
    /* JADX WARN: Code duplicated, block: B:141:0x0212  */
    /* JADX WARN: Code duplicated, block: B:143:0x022c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0246  */
    /* JADX WARN: Code duplicated, block: B:147:0x024a A[LOOP:1: B:146:0x0248->B:147:0x024a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:150:0x0273  */
    /* JADX WARN: Code duplicated, block: B:151:0x0277  */
    /* JADX WARN: Code duplicated, block: B:153:0x028f  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:156:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:165:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:168:0x02d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:170:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:92:0x0117  */
    /* JADX WARN: Code duplicated, block: B:94:0x0120  */
    /* JADX WARN: Code duplicated, block: B:96:0x0123  */
    /* JADX WARN: Code duplicated, block: B:97:0x0126  */
    /* JADX WARN: Code duplicated, block: B:99:0x0129  */
    /* JADX WARN: Instruction removed from duplicated block: B:145:0x0246, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:151:0x0277, please report this as an issue */
    public uf(yf yfVar, int i, int i2, long j) {
        int i3;
        int i4;
        int i5;
        int i6;
        char c;
        TextUtils.TruncateAt truncateAt;
        TextUtils.TruncateAt truncateAt2;
        qc7 qc7VarB;
        int i7;
        uf ufVar;
        int i8;
        int i9;
        int i10;
        Layout layout;
        Spanned spanned;
        ho6[] ho6VarArr;
        CharSequence charSequence;
        Spanned spanned2;
        ArrayList arrayList;
        int i11;
        List list;
        int spanEnd;
        int iG;
        boolean z;
        boolean z2;
        boolean z3;
        x16 x16Var;
        float fK;
        int iC;
        float fJ;
        int iC2;
        int i12;
        int i13;
        this.a = yfVar;
        this.b = i;
        this.c = j;
        if (in1.i(j) != 0 || in1.j(j) != 0) {
            wv3.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        if (i < 1) {
            wv3.a("maxLines should be greater than 0");
        }
        hd7 hd7Var = yfVar.V;
        CharSequence charSequence2 = yfVar.b0;
        if (i2 == 2) {
            i3 = 0;
            if (!kd7.a(hd7Var.a.h, jaa.f(0)) && !kd7.a(hd7Var.a.h, kd7.c) && (i13 = hd7Var.b.a) != 0 && i13 != 5 && i13 != 4 && charSequence2.length() != 0) {
                Spannable spannableString = charSequence2 instanceof Spannable ? (Spannable) charSequence2 : null;
                spannableString = spannableString == null ? new SpannableString(charSequence2) : spannableString;
                if (!j5a.f(spannableString, ju3.class)) {
                    spannableString.setSpan(new ju3(), spannableString.length() - 1, spannableString.length() - 1, 33);
                }
                charSequence2 = spannableString;
            }
        } else {
            i3 = 0;
        }
        CharSequence charSequence3 = charSequence2;
        this.e = charSequence3;
        yh5 yh5Var = hd7Var.b;
        px6 px6Var = hd7Var.a;
        int i14 = yh5Var.a;
        int i15 = 3;
        int i16 = i14 == 1 ? 3 : i14 == 2 ? 4 : i14 == 3 ? 2 : (i14 != 5 && i14 == 6) ? 1 : i3;
        int i17 = i14 == 4 ? 1 : i3;
        int i18 = yh5Var.h == 2 ? Build.VERSION.SDK_INT <= 32 ? 2 : 4 : i3;
        int i19 = yh5Var.g;
        int i20 = i19 & 255;
        if (i20 == 1) {
            i4 = i3;
        } else if (i20 == 2) {
            i4 = 1;
        } else if (i20 == 3) {
            i4 = 2;
        } else {
            i4 = i3;
        }
        int i21 = (i19 >> 8) & 255;
        if (i21 == 1) {
            i15 = i3;
        } else if (i21 == 2) {
            i15 = 1;
        } else if (i21 == 3) {
            i15 = 2;
        } else if (i21 != 4) {
            i15 = i3;
        }
        int i22 = (i19 >> 16) & 255;
        if (i22 != 1) {
            i5 = 2;
            i6 = i22 == 2 ? 1 : i6;
            if (i2 == i5) {
                truncateAt2 = TextUtils.TruncateAt.END;
            } else {
                if (i2 == 5) {
                    if (i2 == 4) {
                        truncateAt2 = TextUtils.TruncateAt.START;
                    } else {
                        c = ' ';
                        truncateAt = null;
                    }
                    qc7VarB = b(i16, i17, truncateAt, i, i18, i4, i15, i6, charSequence3);
                    Layout layout2 = qc7VarB.f;
                    i7 = i16;
                    if (Build.VERSION.SDK_INT < 35 || yfVar.a0.getLetterSpacing() == 0.0f || (!(i2 == 4 || i2 == 5) || layout2.getEllipsisCount(0) <= 0)) {
                        ufVar = this;
                        i8 = i;
                        i9 = i7;
                        i10 = 2;
                    } else {
                        int ellipsisStart = layout2.getEllipsisStart(0);
                        i10 = 2;
                        CharSequence[] charSequenceArr = {charSequence3.subSequence(0, ellipsisStart), "…", charSequence3.subSequence(layout2.getEllipsisCount(0) + ellipsisStart, charSequence3.length())};
                        ufVar = this;
                        i8 = i;
                        i9 = i7;
                        qc7VarB = ufVar.b(i9, i17, truncateAt, i8, i18, i4, i15, i6, TextUtils.concat(charSequenceArr));
                    }
                    int i23 = qc7VarB.g;
                    if (i2 == i10 || qc7VarB.a() <= in1.g(j) || i8 <= 1) {
                        ufVar.d = qc7VarB;
                    } else {
                        int iG2 = in1.g(j);
                        int i24 = 0;
                        while (true) {
                            if (i24 >= i23) {
                                i24 = i23;
                                break;
                            } else if (qc7VarB.e(i24) > iG2) {
                                break;
                            } else {
                                i24++;
                            }
                        }
                        if (i24 >= 0 && i24 != ufVar.b) {
                            qc7VarB = ufVar.b(i9, i17, truncateAt, i24 < 1 ? 1 : i24, i18, i4, i15, i6, ufVar.e);
                        }
                        ufVar.d = qc7VarB;
                    }
                    ufVar.f = ufVar.d.a();
                    ufVar.a.a0.c(px6Var.a.b(), (((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c), px6Var.a.c());
                    layout = ufVar.d.f;
                    if (layout.getText() instanceof Spanned) {
                        CharSequence text = layout.getText();
                        text.getClass();
                        spanned = (Spanned) text;
                        if (spanned.nextSpanTransition(-1, spanned.length(), ho6.class) != spanned.length()) {
                            CharSequence text2 = layout.getText();
                            text2.getClass();
                            ho6VarArr = (ho6[]) ((Spanned) text2).getSpans(0, layout.getText().length(), ho6.class);
                        } else {
                            ho6VarArr = null;
                        }
                    } else {
                        ho6VarArr = null;
                    }
                    if (ho6VarArr != null) {
                        for (ho6 ho6Var : ho6VarArr) {
                            ho6Var.W.setValue(new ht6((((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c)));
                        }
                    }
                    charSequence = ufVar.e;
                    if (charSequence instanceof Spanned) {
                        spanned2 = (Spanned) charSequence;
                        Object[] spans = spanned2.getSpans(0, charSequence.length(), wl5.class);
                        arrayList = new ArrayList(spans.length);
                        for (Object obj : spans) {
                            wl5 wl5Var = (wl5) obj;
                            int spanStart = spanned2.getSpanStart(wl5Var);
                            spanEnd = spanned2.getSpanEnd(wl5Var);
                            iG = ufVar.d.g(spanStart);
                            if (iG >= ufVar.b) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (ufVar.d.f.getEllipsisCount(iG) > 0 || spanEnd <= ufVar.d.f.getEllipsisStart(iG) + ufVar.d.f.getLineStart(iG)) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (spanEnd > ufVar.d.f(iG)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z2 && !z3 && !z) {
                                boolean z4 = ufVar.d.f.getParagraphDirection(iG) == 1;
                                boolean zIsRtlCharAt = ufVar.d.f.isRtlCharAt(spanStart);
                                if (!z4 || zIsRtlCharAt) {
                                    if (z4 && zIsRtlCharAt) {
                                        fJ = ufVar.d.k(spanStart, false);
                                        iC2 = wl5Var.c();
                                    } else {
                                        qc7 qc7Var = ufVar.d;
                                        if (zIsRtlCharAt) {
                                            fJ = qc7Var.j(spanStart, false);
                                            iC2 = wl5Var.c();
                                        } else {
                                            fK = qc7Var.k(spanStart, false);
                                            iC = wl5Var.c();
                                        }
                                    }
                                    fK = fJ - iC2;
                                    qc7 qc7Var2 = ufVar.d;
                                    wl5Var.getClass();
                                    float fD = qc7Var2.d(iG) - wl5Var.b();
                                    x16Var = new x16(fK, fD, fJ, wl5Var.b() + fD);
                                } else {
                                    fK = ufVar.d.j(spanStart, false);
                                    iC = wl5Var.c();
                                }
                                fJ = iC + fK;
                                qc7 qc7Var3 = ufVar.d;
                                wl5Var.getClass();
                                float fD2 = qc7Var3.d(iG) - wl5Var.b();
                                x16Var = new x16(fK, fD2, fJ, wl5Var.b() + fD2);
                            }
                            arrayList.add(x16Var);
                        }
                        list = arrayList;
                    } else {
                        list = kr2.U;
                    }
                    ufVar.g = list;
                }
                truncateAt2 = TextUtils.TruncateAt.MIDDLE;
            }
            c = ' ';
            truncateAt = truncateAt2;
            qc7VarB = b(i16, i17, truncateAt, i, i18, i4, i15, i6, charSequence3);
            Layout layout3 = qc7VarB.f;
            i7 = i16;
            if (Build.VERSION.SDK_INT < 35) {
                ufVar = this;
                i8 = i;
                i9 = i7;
                i10 = 2;
            } else {
                ufVar = this;
                i8 = i;
                i9 = i7;
                i10 = 2;
            }
            int i25 = qc7VarB.g;
            if (i2 == i10) {
                ufVar.d = qc7VarB;
            } else {
                ufVar.d = qc7VarB;
            }
            ufVar.f = ufVar.d.a();
            ufVar.a.a0.c(px6Var.a.b(), (((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c), px6Var.a.c());
            layout = ufVar.d.f;
            if (layout.getText() instanceof Spanned) {
                ho6VarArr = null;
            } else {
                CharSequence text3 = layout.getText();
                text3.getClass();
                spanned = (Spanned) text3;
                if (spanned.nextSpanTransition(-1, spanned.length(), ho6.class) != spanned.length()) {
                    CharSequence text4 = layout.getText();
                    text4.getClass();
                    ho6VarArr = (ho6[]) ((Spanned) text4).getSpans(0, layout.getText().length(), ho6.class);
                } else {
                    ho6VarArr = null;
                }
            }
            if (ho6VarArr != null) {
                while (i12 < r2) {
                    ho6Var.W.setValue(new ht6((((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c)));
                }
            }
            charSequence = ufVar.e;
            if (charSequence instanceof Spanned) {
                list = kr2.U;
            } else {
                spanned2 = (Spanned) charSequence;
                Object[] spans2 = spanned2.getSpans(0, charSequence.length(), wl5.class);
                arrayList = new ArrayList(spans2.length);
                while (i11 < r4) {
                    wl5 wl5Var2 = (wl5) obj;
                    int spanStart2 = spanned2.getSpanStart(wl5Var2);
                    spanEnd = spanned2.getSpanEnd(wl5Var2);
                    iG = ufVar.d.g(spanStart2);
                    if (iG >= ufVar.b) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (ufVar.d.f.getEllipsisCount(iG) > 0) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (spanEnd > ufVar.d.f(iG)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    x16Var = z2 ? null : null;
                    arrayList.add(x16Var);
                }
                list = arrayList;
            }
            ufVar.g = list;
        }
        i5 = 2;
        i6 = i3;
        if (i2 == i5) {
            truncateAt2 = TextUtils.TruncateAt.END;
        } else {
            if (i2 == 5) {
                if (i2 == 4) {
                    truncateAt2 = TextUtils.TruncateAt.START;
                } else {
                    c = ' ';
                    truncateAt = null;
                }
                qc7VarB = b(i16, i17, truncateAt, i, i18, i4, i15, i6, charSequence3);
                Layout layout4 = qc7VarB.f;
                i7 = i16;
                if (Build.VERSION.SDK_INT < 35) {
                    ufVar = this;
                    i8 = i;
                    i9 = i7;
                    i10 = 2;
                } else {
                    ufVar = this;
                    i8 = i;
                    i9 = i7;
                    i10 = 2;
                }
                int i26 = qc7VarB.g;
                if (i2 == i10) {
                    ufVar.d = qc7VarB;
                } else {
                    ufVar.d = qc7VarB;
                }
                ufVar.f = ufVar.d.a();
                ufVar.a.a0.c(px6Var.a.b(), (((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c), px6Var.a.c());
                layout = ufVar.d.f;
                if (layout.getText() instanceof Spanned) {
                    ho6VarArr = null;
                } else {
                    CharSequence text5 = layout.getText();
                    text5.getClass();
                    spanned = (Spanned) text5;
                    if (spanned.nextSpanTransition(-1, spanned.length(), ho6.class) != spanned.length()) {
                        CharSequence text6 = layout.getText();
                        text6.getClass();
                        ho6VarArr = (ho6[]) ((Spanned) text6).getSpans(0, layout.getText().length(), ho6.class);
                    } else {
                        ho6VarArr = null;
                    }
                }
                if (ho6VarArr != null) {
                    while (i12 < r2) {
                        ho6Var.W.setValue(new ht6((((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c)));
                    }
                }
                charSequence = ufVar.e;
                if (charSequence instanceof Spanned) {
                    list = kr2.U;
                } else {
                    spanned2 = (Spanned) charSequence;
                    Object[] spans3 = spanned2.getSpans(0, charSequence.length(), wl5.class);
                    arrayList = new ArrayList(spans3.length);
                    while (i11 < r4) {
                        wl5 wl5Var3 = (wl5) obj;
                        int spanStart3 = spanned2.getSpanStart(wl5Var3);
                        spanEnd = spanned2.getSpanEnd(wl5Var3);
                        iG = ufVar.d.g(spanStart3);
                        if (iG >= ufVar.b) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ufVar.d.f.getEllipsisCount(iG) > 0) {
                            z2 = false;
                        } else {
                            z2 = false;
                        }
                        if (spanEnd > ufVar.d.f(iG)) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (z2) {
                        }
                        arrayList.add(x16Var);
                    }
                    list = arrayList;
                }
                ufVar.g = list;
            }
            truncateAt2 = TextUtils.TruncateAt.MIDDLE;
        }
        c = ' ';
        truncateAt = truncateAt2;
        qc7VarB = b(i16, i17, truncateAt, i, i18, i4, i15, i6, charSequence3);
        Layout layout5 = qc7VarB.f;
        i7 = i16;
        if (Build.VERSION.SDK_INT < 35) {
            ufVar = this;
            i8 = i;
            i9 = i7;
            i10 = 2;
        } else {
            ufVar = this;
            i8 = i;
            i9 = i7;
            i10 = 2;
        }
        int i27 = qc7VarB.g;
        if (i2 == i10) {
            ufVar.d = qc7VarB;
        } else {
            ufVar.d = qc7VarB;
        }
        ufVar.f = ufVar.d.a();
        ufVar.a.a0.c(px6Var.a.b(), (((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c), px6Var.a.c());
        layout = ufVar.d.f;
        if (layout.getText() instanceof Spanned) {
            ho6VarArr = null;
        } else {
            CharSequence text7 = layout.getText();
            text7.getClass();
            spanned = (Spanned) text7;
            if (spanned.nextSpanTransition(-1, spanned.length(), ho6.class) != spanned.length()) {
                CharSequence text8 = layout.getText();
                text8.getClass();
                ho6VarArr = (ho6[]) ((Spanned) text8).getSpans(0, layout.getText().length(), ho6.class);
            } else {
                ho6VarArr = null;
            }
        }
        if (ho6VarArr != null) {
            while (i12 < r2) {
                ho6Var.W.setValue(new ht6((((long) Float.floatToRawIntBits(ufVar.f)) & 4294967295L) | (((long) Float.floatToRawIntBits(ufVar.d())) << c)));
            }
        }
        charSequence = ufVar.e;
        if (charSequence instanceof Spanned) {
            list = kr2.U;
        } else {
            spanned2 = (Spanned) charSequence;
            Object[] spans4 = spanned2.getSpans(0, charSequence.length(), wl5.class);
            arrayList = new ArrayList(spans4.length);
            while (i11 < r4) {
                wl5 wl5Var4 = (wl5) obj;
                int spanStart4 = spanned2.getSpanStart(wl5Var4);
                spanEnd = spanned2.getSpanEnd(wl5Var4);
                iG = ufVar.d.g(spanStart4);
                if (iG >= ufVar.b) {
                    z = true;
                } else {
                    z = false;
                }
                if (ufVar.d.f.getEllipsisCount(iG) > 0) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (spanEnd > ufVar.d.f(iG)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                arrayList.add(x16Var);
            }
            list = arrayList;
        }
        ufVar.g = list;
    }

    public static final void a(uf ufVar, am0 am0Var) {
        ufVar.getClass();
        Canvas canvasA = zb.a(am0Var);
        qc7 qc7Var = ufVar.d;
        if (qc7Var.d) {
            canvasA.save();
            canvasA.clipRect(0.0f, 0.0f, ufVar.d(), ufVar.f);
        }
        int i = qc7Var.h;
        if (canvasA.getClipBounds(qc7Var.p)) {
            if (i != 0) {
                canvasA.translate(0.0f, i);
            }
            ThreadLocal threadLocal = uc7.a;
            Object b97Var = threadLocal.get();
            if (b97Var == null) {
                b97Var = new b97();
                threadLocal.set(b97Var);
            }
            b97 b97Var2 = (b97) b97Var;
            b97Var2.a = canvasA;
            try {
                qc7Var.f.draw(b97Var2);
                b97Var2.a = null;
                if (i != 0) {
                    canvasA.translate(0.0f, (-1.0f) * i);
                }
            } catch (Throwable th) {
                b97Var2.a = null;
                throw th;
            }
        }
        if (qc7Var.d) {
            canvasA.restore();
        }
    }

    public final qc7 b(int i, int i2, TextUtils.TruncateAt truncateAt, int i3, int i4, int i5, int i6, int i7, CharSequence charSequence) {
        cm5 cm5Var;
        float fD = d();
        yf yfVar = this.a;
        uh uhVar = yfVar.a0;
        int i8 = yfVar.f0;
        i64 i64Var = yfVar.c0;
        hd7 hd7Var = yfVar.V;
        vf vfVar = wf.a;
        om5 om5Var = hd7Var.c;
        return new qc7(charSequence, fD, uhVar, i, truncateAt, i8, (om5Var == null || (cm5Var = om5Var.b) == null) ? false : cm5Var.a, i3, i5, i6, i7, i4, i2, i64Var);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c9  */
    /* JADX WARN: Type inference failed for: r10v23, types: [df] */
    public final long c(x16 x16Var, int i, b66 b66Var) {
        int i2;
        int[] rangeForRect;
        SegmentFinder segmentFinderI;
        RectF rectFE = lv9.e(x16Var);
        boolean z = i != 0 && i == 1;
        final a0 a0Var = new a0(3, b66Var);
        qc7 qc7Var = this.d;
        TextPaint textPaint = qc7Var.a;
        Layout layout = qc7Var.f;
        int i3 = 21;
        if (Build.VERSION.SDK_INT >= 34) {
            if (z) {
                segmentFinderI = new ym(new e26(i3, layout.getText(), qc7Var.l()));
            } else {
                x3.l();
                segmentFinderI = x3.i(x3.h(layout.getText(), textPaint));
            }
            rangeForRect = layout.getRangeForRect(rectFE, segmentFinderI, new Layout.TextInclusionStrategy() { // from class: df
                @Override // android.text.Layout.TextInclusionStrategy
                public final boolean isSegmentInside(RectF rectF, RectF rectF2) {
                    return ((Boolean) a0Var.k(rectF, rectF2)).booleanValue();
                }
            });
        } else {
            kf1 kf1VarC = qc7Var.c();
            pg6 e26Var = z ? new e26(i3, layout.getText(), qc7Var.l()) : new ds1(12, layout.getText(), textPaint);
            int lineForVertical = layout.getLineForVertical((int) rectFE.top);
            if (rectFE.top <= qc7Var.e(lineForVertical) || (lineForVertical = lineForVertical + 1) < qc7Var.g) {
                int i4 = lineForVertical;
                int lineForVertical2 = layout.getLineForVertical((int) rectFE.bottom);
                if (lineForVertical2 != 0 || rectFE.bottom >= qc7Var.i(0)) {
                    int iF = baa.f(qc7Var, layout, kf1VarC, i4, rectFE, e26Var, a0Var, true);
                    while (true) {
                        i2 = i4;
                        if (iF != -1 || i2 >= lineForVertical2) {
                            break;
                        }
                        i4 = i2 + 1;
                        iF = baa.f(qc7Var, layout, kf1VarC, i4, rectFE, e26Var, a0Var, true);
                    }
                    if (iF == -1) {
                        rangeForRect = null;
                    } else {
                        int i5 = lineForVertical2;
                        int iF2 = baa.f(qc7Var, layout, kf1VarC, i5, rectFE, e26Var, a0Var, false);
                        while (iF2 == -1 && i2 < i5) {
                            i5--;
                            iF2 = baa.f(qc7Var, layout, kf1VarC, i5, rectFE, e26Var, a0Var, false);
                        }
                        if (iF2 == -1) {
                            rangeForRect = null;
                        } else {
                            rangeForRect = new int[]{e26Var.f(iF + 1), e26Var.g(iF2 - 1)};
                        }
                    }
                } else {
                    rangeForRect = null;
                }
            } else {
                rangeForRect = null;
            }
        }
        return rangeForRect == null ? ad7.b : faa.a(rangeForRect[0], rangeForRect[1]);
    }

    public final float d() {
        return in1.h(this.c);
    }

    public final void e(am0 am0Var, long j, io6 io6Var, ga7 ga7Var, mj2 mj2Var, int i) {
        uh uhVar = this.a.a0;
        int i2 = uhVar.c;
        uhVar.d(j);
        uhVar.f(io6Var);
        uhVar.g(ga7Var);
        uhVar.e(mj2Var);
        uhVar.b(i);
        a(this, am0Var);
        uhVar.b(i2);
    }

    public final void f(am0 am0Var, x80 x80Var, float f, io6 io6Var, ga7 ga7Var, mj2 mj2Var) {
        uh uhVar = this.a.a0;
        int i = uhVar.c;
        uhVar.c(x80Var, (((long) Float.floatToRawIntBits(d())) << 32) | (((long) Float.floatToRawIntBits(this.f)) & 4294967295L), f);
        uhVar.f(io6Var);
        uhVar.g(ga7Var);
        uhVar.e(mj2Var);
        uhVar.b(3);
        a(this, am0Var);
        uhVar.b(i);
    }
}
