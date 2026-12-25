package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.view.inputmethod.EditorInfo;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public final class iq2 {
    public static final Object j = new Object();
    public static volatile iq2 k;
    public final ReentrantReadWriteLock a;
    public final at b;
    public volatile int c;
    public final Handler d;
    public final g30 e;
    public final hq2 f;
    public final ro3 g;
    public final int h;
    public final i92 i;

    public iq2(y53 y53Var) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.a = reentrantReadWriteLock;
        this.c = 3;
        hq2 hq2Var = (hq2) y53Var.b;
        this.f = hq2Var;
        int i = y53Var.a;
        this.h = i;
        this.i = (i92) y53Var.c;
        this.d = new Handler(Looper.getMainLooper());
        this.b = new at(0);
        this.g = new ro3(15);
        g30 g30Var = new g30(this);
        this.e = g30Var;
        reentrantReadWriteLock.writeLock().lock();
        if (i == 0) {
            try {
                this.c = 0;
            } catch (Throwable th) {
                this.a.writeLock().unlock();
                throw th;
            }
        }
        reentrantReadWriteLock.writeLock().unlock();
        if (c() == 0) {
            try {
                hq2Var.b(new eq2(g30Var));
            } catch (Throwable th2) {
                f(th2);
            }
        }
    }

    public static iq2 a() {
        iq2 iq2Var;
        synchronized (j) {
            iq2Var = k;
            bj9.f("EmojiCompat is not initialized.\n\nYou must initialize EmojiCompat prior to referencing the EmojiCompat instance.\n\nThe most likely cause of this error is disabling the EmojiCompatInitializer\neither explicitly in AndroidManifest.xml, or by including\nandroidx.emoji2:emoji2-bundled.\n\nAutomatic initialization is typically performed by EmojiCompatInitializer. If\nyou are not expecting to initialize EmojiCompat manually in your application,\nplease check to ensure it has not been removed from your APK's manifest. You can\ndo this in Android Studio using Build > Analyze APK.\n\nIn the APK Analyzer, ensure that the startup entry for\nEmojiCompatInitializer and InitializationProvider is present in\n AndroidManifest.xml. If it is missing or contains tools:node=\"remove\", and you\nintend to use automatic configuration, verify:\n\n  1. Your application does not include emoji2-bundled\n  2. All modules do not contain an exclusion manifest rule for\n     EmojiCompatInitializer or InitializationProvider. For more information\n     about manifest exclusions see the documentation for the androidx startup\n     library.\n\nIf you intend to use emoji2-bundled, please call EmojiCompat.init. You can\nlearn more in the documentation for BundledEmojiCompatConfig.\n\nIf you intended to perform manual configuration, it is recommended that you call\nEmojiCompat.init immediately on application startup.\n\nIf you still cannot resolve this issue, please open a bug with your specific\nconfiguration to help improve error message.", iq2Var != null);
        }
        return iq2Var;
    }

    public static boolean d() {
        return k != null;
    }

    public final int b(CharSequence charSequence, int i) {
        bj9.f("Not initialized yet", c() == 1);
        bj9.e(charSequence, "charSequence cannot be null");
        ic1 ic1Var = (ic1) this.e.b;
        ic1Var.getClass();
        if (i < 0 || i >= charSequence.length()) {
            return -1;
        }
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            wj7[] wj7VarArr = (wj7[]) spanned.getSpans(i, i + 1, wj7.class);
            if (wj7VarArr.length > 0) {
                return spanned.getSpanStart(wj7VarArr[0]);
            }
        }
        return ((uq2) ic1Var.B(charSequence, Math.max(0, i - 16), Math.min(charSequence.length(), i + 16), Integer.MAX_VALUE, true, new uq2(i))).V;
    }

    public final int c() {
        this.a.readLock().lock();
        try {
            return this.c;
        } finally {
            this.a.readLock().unlock();
        }
    }

    public final void e() {
        bj9.f("Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading", this.h == 1);
        if (c() == 1) {
            return;
        }
        this.a.writeLock().lock();
        try {
            if (this.c == 0) {
                this.a.writeLock().unlock();
                return;
            }
            this.c = 0;
            this.a.writeLock().unlock();
            g30 g30Var = this.e;
            iq2 iq2Var = (iq2) g30Var.a;
            try {
                iq2Var.f.b(new eq2(g30Var));
            } catch (Throwable th) {
                iq2Var.f(th);
            }
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    public final void f(Throwable th) {
        ArrayList arrayList = new ArrayList();
        this.a.writeLock().lock();
        try {
            this.c = 2;
            arrayList.addAll(this.b);
            this.b.clear();
            this.a.writeLock().unlock();
            this.d.post(new me0(arrayList, this.c, th));
        } catch (Throwable th2) {
            this.a.writeLock().unlock();
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ab A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:35:0x0066, B:38:0x006b, B:40:0x006f, B:42:0x007c, B:49:0x009b, B:51:0x00a5, B:53:0x00a8, B:55:0x00ab, B:57:0x00bb, B:58:0x00be), top: B:94:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00bb A[Catch: all -> 0x008e, TryCatch #2 {all -> 0x008e, blocks: (B:35:0x0066, B:38:0x006b, B:40:0x006f, B:42:0x007c, B:49:0x009b, B:51:0x00a5, B:53:0x00a8, B:55:0x00ab, B:57:0x00bb, B:58:0x00be), top: B:94:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
    public final CharSequence g(int i, int i2, int i3, CharSequence charSequence) throws Throwable {
        CharSequence charSequence2;
        Throwable th;
        int i4;
        int i5;
        wj7[] wj7VarArr;
        int spanStart;
        bj9.f("Not initialized yet", c() == 1);
        hn7 hn7Var = null;
        if (i < 0) {
            ev2.o("start cannot be negative");
            return null;
        }
        if (i2 < 0) {
            ev2.o("end cannot be negative");
            return null;
        }
        bj9.b("start should be <= than end", i <= i2);
        if (charSequence == null) {
            return null;
        }
        bj9.b("start should be < than charSequence length", i <= charSequence.length());
        bj9.b("end should be < than charSequence length", i2 <= charSequence.length());
        if (charSequence.length() == 0 || i == i2) {
            return charSequence;
        }
        boolean z = i3 == 1;
        ic1 ic1Var = (ic1) this.e.b;
        ic1Var.getClass();
        boolean z2 = charSequence instanceof sx6;
        if (z2) {
            ((sx6) charSequence).a();
        }
        if (z2) {
            hn7Var = new hn7((Spannable) charSequence);
            if (hn7Var != null) {
                for (wj7 wj7Var : wj7VarArr) {
                    spanStart = hn7Var.V.getSpanStart(wj7Var);
                    int spanEnd = hn7Var.V.getSpanEnd(wj7Var);
                    if (spanStart != i2) {
                        hn7Var.removeSpan(wj7Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            }
            ((sx6) charSequence2).b();
            return charSequence2;
        }
        try {
            if (charSequence instanceof Spannable) {
                try {
                    hn7Var = new hn7((Spannable) charSequence);
                } catch (Throwable th2) {
                    th = th2;
                    charSequence2 = charSequence;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((sx6) charSequence2).b();
                    throw th;
                }
            } else if ((charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(i - 1, i2 + 1, wj7.class) <= i2) {
                hn7Var = new hn7();
                hn7Var.U = false;
                hn7Var.V = new SpannableString(charSequence);
            }
            if (hn7Var != null && (wj7VarArr = (wj7[]) hn7Var.V.getSpans(i, i2, wj7.class)) != null && wj7VarArr.length > 0) {
                while (i < r2) {
                    spanStart = hn7Var.V.getSpanStart(wj7Var);
                    int spanEnd2 = hn7Var.V.getSpanEnd(wj7Var);
                    if (spanStart != i2) {
                        hn7Var.removeSpan(wj7Var);
                    }
                    i = Math.min(spanStart, i);
                    i2 = Math.max(spanEnd2, i2);
                }
            }
            i4 = i;
            i5 = i2;
            if (i4 != i5 || i4 >= charSequence.length()) {
                charSequence2 = charSequence;
                if (!z2) {
                    return charSequence2;
                }
            } else {
                charSequence2 = charSequence;
                try {
                    hn7 hn7Var2 = (hn7) ic1Var.B(charSequence2, i4, i5, Integer.MAX_VALUE, z, new ds1(7, hn7Var, (ro3) ic1Var.V));
                    if (hn7Var2 != null) {
                        Spannable spannable = hn7Var2.V;
                        if (z2) {
                            ((sx6) charSequence2).b();
                        }
                        return spannable;
                    }
                    if (!z2) {
                        return charSequence2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    if (!z2) {
                        throw th;
                    }
                    ((sx6) charSequence2).b();
                    throw th;
                }
            }
            ((sx6) charSequence2).b();
            return charSequence2;
        } catch (Throwable th4) {
            th = th4;
            charSequence2 = charSequence;
        }
        if (!z2) {
            throw th;
        }
        ((sx6) charSequence2).b();
        throw th;
    }

    public final void h(gq2 gq2Var) {
        bj9.e(gq2Var, "initCallback cannot be null");
        this.a.writeLock().lock();
        try {
            if (this.c == 1 || this.c == 2) {
                this.d.post(new me0(Arrays.asList(gq2Var), this.c, (Throwable) null));
            } else {
                this.b.add(gq2Var);
            }
        } finally {
            this.a.writeLock().unlock();
        }
    }

    public final void i(EditorInfo editorInfo) {
        if (c() != 1 || editorInfo == null) {
            return;
        }
        if (editorInfo.extras == null) {
            editorInfo.extras = new Bundle();
        }
        g30 g30Var = this.e;
        g30Var.getClass();
        Bundle bundle = editorInfo.extras;
        ir4 ir4Var = (ir4) ((gh5) g30Var.c).V;
        int iA = ir4Var.a(4);
        bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) ir4Var.X).getInt(iA + ir4Var.U) : 0);
        editorInfo.extras.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
    }
}
