package defpackage;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class v16 implements InputConnection {
    public final o83 a;
    public final boolean b;
    public final hb4 c;
    public final rb7 d;
    public final yt7 e;
    public int f;
    public ac7 g;
    public int h;
    public boolean i;
    public final ArrayList j = new ArrayList();
    public boolean k = true;

    public v16(ac7 ac7Var, o83 o83Var, boolean z, hb4 hb4Var, rb7 rb7Var, yt7 yt7Var) {
        this.a = o83Var;
        this.b = z;
        this.c = hb4Var;
        this.d = rb7Var;
        this.e = yt7Var;
        this.g = ac7Var;
    }

    public final void a(fo2 fo2Var) {
        this.f++;
        try {
            this.j.add(fo2Var);
        } finally {
            b();
        }
    }

    public final boolean b() {
        int i = this.f - 1;
        this.f = i;
        if (i == 0) {
            ArrayList arrayList = this.j;
            if (!arrayList.isEmpty()) {
                ((jb4) this.a.U).c.n(new ArrayList(arrayList));
                arrayList.clear();
            }
        }
        return this.f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        this.f++;
        return true;
    }

    public final void c(int i) {
        sendKeyEvent(new KeyEvent(0, i));
        sendKeyEvent(new KeyEvent(1, i));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.j.clear();
        this.f = 0;
        this.k = false;
        ArrayList arrayList = ((jb4) this.a.U).j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (oz3.d(((WeakReference) arrayList.get(i)).get(), this)) {
                arrayList.remove(i);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return false;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z = this.k;
        return z ? this.b : z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new zh1(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new yb2(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new zb2(i, i2));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new c03());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i) {
        ac7 ac7Var = this.g;
        return TextUtils.getCapsMode(ac7Var.a.V, ad7.f(ac7Var.b), i);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        boolean z = (i & 1) != 0;
        this.i = z;
        if (z) {
            this.h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return jv9.a(this.g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i) {
        if (ad7.c(this.g.b)) {
            return null;
        }
        return u9a.b(this.g).V;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i, int i2) {
        return u9a.c(this.g, i).V;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i, int i2) {
        return u9a.d(this.g, i).V;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i) {
        boolean z = this.k;
        if (z) {
            z = false;
            switch (i) {
                case R.id.selectAll:
                    a(new vm6(0, this.g.a.V.length()));
                    break;
                case R.id.cut:
                    c(277);
                    return false;
                case R.id.copy:
                    c(278);
                    return false;
                case R.id.paste:
                    c(279);
                    return false;
                default:
                    return false;
            }
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i) {
        int i2;
        boolean z = this.k;
        if (z) {
            z = true;
            if (i != 0) {
                switch (i) {
                    case 2:
                        i2 = 2;
                        break;
                    case 3:
                        i2 = 3;
                        break;
                    case 4:
                        i2 = 4;
                        break;
                    case 5:
                        i2 = 6;
                        break;
                    case 6:
                        i2 = 7;
                        break;
                    case 7:
                        i2 = 5;
                        break;
                    default:
                        Log.w("RecordingIC", "IME sends unsupported Editor Action: " + i);
                        i2 = 1;
                        break;
                }
            } else {
                i2 = 1;
            }
            ((jb4) this.a.U).d.n(new pt3(i2));
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:119:0x026a  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, IntConsumer intConsumer) {
        nm nmVar;
        long jH;
        int i;
        int i2;
        int i3;
        String string;
        tc7 tc7VarD;
        tc7 tc7VarD2;
        rc7 rc7Var;
        if (Build.VERSION.SDK_INT >= 34) {
            wv5 wv5Var = new wv5(10, this);
            hb4 hb4Var = this.c;
            int iA = 3;
            if (hb4Var != null && (nmVar = hb4Var.j) != null) {
                tc7 tc7VarD3 = hb4Var.d();
                if (nmVar.equals((tc7VarD3 == null || (rc7Var = tc7VarD3.a.a) == null) ? null : rc7Var.a)) {
                    boolean zT = x3.t(handwritingGesture);
                    rb7 rb7Var = this.d;
                    if (zT) {
                        SelectGesture selectGestureN = ki3.n(handwritingGesture);
                        long jH2 = v2a.h(hb4Var, lv9.f(selectGestureN.getSelectionArea()), selectGestureN.getGranularity() == 1 ? 1 : 0);
                        if (ad7.c(jH2)) {
                            iA = u2a.a(ki3.j(selectGestureN), wv5Var);
                        } else {
                            wv5Var.n(new vm6((int) (jH2 >> 32), (int) (jH2 & 4294967295L)));
                            if (rb7Var != null) {
                                rb7Var.h(true);
                            }
                            iA = 1;
                        }
                    } else if (ki3.B(handwritingGesture)) {
                        DeleteGesture deleteGestureI = ki3.i(handwritingGesture);
                        int i4 = deleteGestureI.getGranularity() != 1 ? 0 : 1;
                        long jH3 = v2a.h(hb4Var, lv9.f(deleteGestureI.getDeletionArea()), i4);
                        if (ad7.c(jH3)) {
                            iA = u2a.a(ki3.j(deleteGestureI), wv5Var);
                        } else {
                            u2a.c(jH3, nmVar, i4 == 1, wv5Var);
                            iA = 1;
                        }
                    } else if (ki3.C(handwritingGesture)) {
                        SelectRangeGesture selectRangeGestureO = ki3.o(handwritingGesture);
                        long jC = v2a.c(hb4Var, lv9.f(selectRangeGestureO.getSelectionStartArea()), lv9.f(selectRangeGestureO.getSelectionEndArea()), selectRangeGestureO.getGranularity() == 1 ? 1 : 0);
                        if (ad7.c(jC)) {
                            iA = u2a.a(ki3.j(selectRangeGestureO), wv5Var);
                        } else {
                            wv5Var.n(new vm6((int) (jC >> 32), (int) (jC & 4294967295L)));
                            if (rb7Var != null) {
                                rb7Var.h(true);
                            }
                            iA = 1;
                        }
                    } else if (ki3.D(handwritingGesture)) {
                        DeleteRangeGesture deleteRangeGestureF = li3.f(handwritingGesture);
                        int i5 = deleteRangeGestureF.getGranularity() != 1 ? 0 : 1;
                        long jC2 = v2a.c(hb4Var, lv9.f(deleteRangeGestureF.getDeletionStartArea()), lv9.f(deleteRangeGestureF.getDeletionEndArea()), i5);
                        if (ad7.c(jC2)) {
                            iA = u2a.a(ki3.j(deleteRangeGestureF), wv5Var);
                        } else {
                            u2a.c(jC2, nmVar, i5 == 1, wv5Var);
                            iA = 1;
                        }
                    } else {
                        boolean zA = ki3.A(handwritingGesture);
                        yt7 yt7Var = this.e;
                        if (zA) {
                            JoinOrSplitGesture joinOrSplitGestureL = ki3.l(handwritingGesture);
                            if (yt7Var == null) {
                                iA = u2a.a(ki3.x(joinOrSplitGestureL), wv5Var);
                            } else {
                                int iB = v2a.b(hb4Var, v2a.e(joinOrSplitGestureL.getJoinOrSplitPoint()), yt7Var);
                                if (iB == -1 || ((tc7VarD2 = hb4Var.d()) != null && v2a.d(tc7VarD2.a, iB))) {
                                    iA = u2a.a(ki3.j(joinOrSplitGestureL), wv5Var);
                                } else {
                                    int iCharCount = iB;
                                    while (iCharCount > 0) {
                                        int iCodePointBefore = Character.codePointBefore(nmVar, iCharCount);
                                        if (!v2a.j(iCodePointBefore)) {
                                            break;
                                        } else {
                                            iCharCount -= Character.charCount(iCodePointBefore);
                                        }
                                    }
                                    while (iB < nmVar.V.length()) {
                                        int iCodePointAt = Character.codePointAt(nmVar, iB);
                                        if (!v2a.j(iCodePointAt)) {
                                            break;
                                        } else {
                                            iB += Character.charCount(iCodePointAt);
                                        }
                                    }
                                    long jA = faa.a(iCharCount, iB);
                                    if (ad7.c(jA)) {
                                        int i6 = (int) (jA >> 32);
                                        wv5Var.n(new mi3(new fo2[]{new vm6(i6, i6), new zh1(" ", 1)}));
                                    } else {
                                        u2a.c(jA, nmVar, false, wv5Var);
                                    }
                                    iA = 1;
                                }
                            }
                        } else if (ki3.r(handwritingGesture)) {
                            InsertGesture insertGestureK = ki3.k(handwritingGesture);
                            if (yt7Var == null) {
                                iA = u2a.a(ki3.x(insertGestureK), wv5Var);
                            } else {
                                int iB2 = v2a.b(hb4Var, v2a.e(insertGestureK.getInsertionPoint()), yt7Var);
                                if (iB2 == -1 || ((tc7VarD = hb4Var.d()) != null && v2a.d(tc7VarD.a, iB2))) {
                                    iA = u2a.a(ki3.j(insertGestureK), wv5Var);
                                } else {
                                    wv5Var.n(new mi3(new fo2[]{new vm6(iB2, iB2), new zh1(insertGestureK.getTextToInsert(), 1)}));
                                    iA = 1;
                                }
                            }
                        } else if (ki3.y(handwritingGesture)) {
                            RemoveSpaceGesture removeSpaceGestureM = ki3.m(handwritingGesture);
                            tc7 tc7VarD4 = hb4Var.d();
                            sc7 sc7Var = tc7VarD4 != null ? tc7VarD4.a : null;
                            long jE = v2a.e(removeSpaceGestureM.getStartPoint());
                            long jE2 = v2a.e(removeSpaceGestureM.getEndPoint());
                            c64 c64VarC = hb4Var.c();
                            if (sc7Var != null) {
                                vv4 vv4Var = sc7Var.b;
                                if (c64VarC == null) {
                                    jH = ad7.b;
                                } else {
                                    long jZ = c64VarC.z(jE);
                                    long jZ2 = c64VarC.z(jE2);
                                    int iG = v2a.g(vv4Var, jZ, yt7Var);
                                    int iG2 = v2a.g(vv4Var, jZ2, yt7Var);
                                    if (iG != -1) {
                                        if (iG2 != -1) {
                                            iG = Math.min(iG, iG2);
                                        }
                                        iG2 = iG;
                                    } else if (iG2 == -1) {
                                        jH = ad7.b;
                                    }
                                    float fB = (vv4Var.b(iG2) + vv4Var.f(iG2)) / 2.0f;
                                    int i7 = (int) (jZ >> 32);
                                    int i8 = (int) (jZ2 >> 32);
                                    jH = vv4Var.h(new x16(Math.min(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), fB - 0.1f, Math.max(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8)), fB + 0.1f), 0, ro3.u0);
                                }
                            } else {
                                jH = ad7.b;
                            }
                            if (ad7.c(jH)) {
                                iA = u2a.a(ki3.j(removeSpaceGestureM), wv5Var);
                            } else {
                                String str = nmVar.subSequence(ad7.f(jH), ad7.e(jH)).V;
                                Pattern patternCompile = Pattern.compile("\\s+");
                                patternCompile.getClass();
                                str.getClass();
                                Matcher matcher = patternCompile.matcher(str);
                                matcher.getClass();
                                hm4 hm4VarA = hw9.a(matcher, 0, str);
                                if (hm4VarA == null) {
                                    string = str.toString();
                                    i2 = -1;
                                    i = -1;
                                } else {
                                    int length = str.length();
                                    StringBuilder sb = new StringBuilder(length);
                                    int i9 = 0;
                                    i = -1;
                                    while (true) {
                                        sb.append((CharSequence) str, i9, hm4VarA.b().U);
                                        if (i == -1) {
                                            i = hm4VarA.b().U;
                                        }
                                        i2 = hm4VarA.b().V + 1;
                                        sb.append((CharSequence) "");
                                        i3 = hm4VarA.b().V + 1;
                                        hm4VarA = hm4VarA.c();
                                        if (i3 >= length || hm4VarA == null) {
                                            break;
                                        } else {
                                            i9 = i3;
                                        }
                                    }
                                    if (i3 < length) {
                                        sb.append((CharSequence) str, i3, length);
                                    }
                                    string = sb.toString();
                                }
                                if (i == -1 || i2 == -1) {
                                    iA = u2a.a(ki3.j(removeSpaceGestureM), wv5Var);
                                } else {
                                    int i10 = (int) (jH >> 32);
                                    wv5Var.n(new mi3(new fo2[]{new vm6(i10 + i, i10 + i2), new zh1(string.substring(i, string.length() - (ad7.d(jH) - i2)), 1)}));
                                    iA = 1;
                                }
                            }
                        } else {
                            iA = 2;
                        }
                    }
                }
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new yh(intConsumer, iA, 1));
            } else {
                intConsumer.accept(iA);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z = this.k;
        if (z) {
            return true;
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        hb4 hb4Var;
        nm nmVar;
        rc7 rc7Var;
        if (Build.VERSION.SDK_INT >= 34 && (hb4Var = this.c) != null && (nmVar = hb4Var.j) != null) {
            tc7 tc7VarD = hb4Var.d();
            if (nmVar.equals((tc7VarD == null || (rc7Var = tc7VarD.a.a) == null) ? null : rc7Var.a)) {
                boolean zT = x3.t(previewableHandwritingGesture);
                int i = 1;
                ci3 ci3Var = ci3.U;
                rb7 rb7Var = this.d;
                if (zT) {
                    SelectGesture selectGestureN = ki3.n(previewableHandwritingGesture);
                    if (rb7Var != null) {
                        long jH = v2a.h(hb4Var, lv9.f(selectGestureN.getSelectionArea()), selectGestureN.getGranularity() != 1 ? 0 : 1);
                        hb4 hb4Var2 = rb7Var.d;
                        if (hb4Var2 != null) {
                            hb4Var2.f(jH);
                        }
                        hb4 hb4Var3 = rb7Var.d;
                        if (hb4Var3 != null) {
                            hb4Var3.e(ad7.b);
                        }
                        if (!ad7.c(jH)) {
                            rb7Var.t(false);
                            rb7Var.q(ci3Var);
                        }
                    }
                } else if (ki3.B(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureI = ki3.i(previewableHandwritingGesture);
                    if (rb7Var != null) {
                        long jH2 = v2a.h(hb4Var, lv9.f(deleteGestureI.getDeletionArea()), deleteGestureI.getGranularity() != 1 ? 0 : 1);
                        hb4 hb4Var4 = rb7Var.d;
                        if (hb4Var4 != null) {
                            hb4Var4.e(jH2);
                        }
                        hb4 hb4Var5 = rb7Var.d;
                        if (hb4Var5 != null) {
                            hb4Var5.f(ad7.b);
                        }
                        if (!ad7.c(jH2)) {
                            rb7Var.t(false);
                            rb7Var.q(ci3Var);
                        }
                    }
                } else if (ki3.C(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureO = ki3.o(previewableHandwritingGesture);
                    if (rb7Var != null) {
                        long jC = v2a.c(hb4Var, lv9.f(selectRangeGestureO.getSelectionStartArea()), lv9.f(selectRangeGestureO.getSelectionEndArea()), selectRangeGestureO.getGranularity() != 1 ? 0 : 1);
                        hb4 hb4Var6 = rb7Var.d;
                        if (hb4Var6 != null) {
                            hb4Var6.f(jC);
                        }
                        hb4 hb4Var7 = rb7Var.d;
                        if (hb4Var7 != null) {
                            hb4Var7.e(ad7.b);
                        }
                        if (!ad7.c(jC)) {
                            rb7Var.t(false);
                            rb7Var.q(ci3Var);
                        }
                    }
                } else if (ki3.D(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureF = li3.f(previewableHandwritingGesture);
                    if (rb7Var != null) {
                        long jC2 = v2a.c(hb4Var, lv9.f(deleteRangeGestureF.getDeletionStartArea()), lv9.f(deleteRangeGestureF.getDeletionEndArea()), deleteRangeGestureF.getGranularity() != 1 ? 0 : 1);
                        hb4 hb4Var8 = rb7Var.d;
                        if (hb4Var8 != null) {
                            hb4Var8.e(jC2);
                        }
                        hb4 hb4Var9 = rb7Var.d;
                        if (hb4Var9 != null) {
                            hb4Var9.f(ad7.b);
                        }
                        if (!ad7.c(jC2)) {
                            rb7Var.t(false);
                            rb7Var.q(ci3Var);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new mk1(i, rb7Var));
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0065 A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:48:0x006b A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:44:0x005b, B:46:0x0065, B:48:0x006b, B:51:0x0071), top: B:57:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:57:0x005b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        db4 db4Var;
        boolean z4 = this.k;
        if (!z4) {
            return z4;
        }
        boolean z5 = false;
        boolean z6 = (i & 1) != 0;
        boolean z7 = (i & 2) != 0;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            z2 = (i & 16) != 0;
            z3 = (i & 8) != 0;
            boolean z8 = (i & 4) != 0;
            if (i2 >= 34 && (i & 32) != 0) {
                z5 = true;
            }
            if (z2 || z3 || z8 || z5) {
                z = z5;
                z5 = z8;
            } else {
                if (i2 >= 34) {
                    z = true;
                    z5 = true;
                } else {
                    z = z5;
                    z5 = true;
                }
                z2 = z5;
            }
            db4Var = ((jb4) this.a.U).m;
            synchronized (db4Var.c) {
                try {
                    db4Var.f = z2;
                    db4Var.g = z3;
                    db4Var.h = z5;
                    db4Var.i = z;
                    if (z6) {
                        db4Var.e = true;
                        if (db4Var.j != null) {
                            db4Var.a();
                        }
                    }
                    db4Var.d = z7;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        z = false;
        z2 = true;
        z3 = z2;
        db4Var = ((jb4) this.a.U).m;
        synchronized (db4Var.c) {
            db4Var.f = z2;
            db4Var.g = z3;
            db4Var.h = z5;
            db4Var.i = z;
            if (z6) {
                db4Var.e = true;
                if (db4Var.j != null) {
                    db4Var.a();
                }
            }
            db4Var.d = z7;
            return true;
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        ((BaseInputConnection) ((jb4) this.a.U).k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i, int i2) {
        boolean z = this.k;
        if (z) {
            a(new tm6(i, i2));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i) {
        boolean z = this.k;
        if (z) {
            a(new um6(String.valueOf(charSequence), i));
        }
        return z;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i, int i2) {
        boolean z = this.k;
        if (!z) {
            return z;
        }
        a(new vm6(i, i2));
        return true;
    }
}
