package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-932226b1cf66357f5cf99843cf3fb412fc7debc11d27a05b635bcd8a7b927744 */
/* JADX INFO: loaded from: classes.dex */
public abstract class kaa {
    public static final String a(Object[] objArr, int i, int i2, p0 p0Var) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == p0Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final void b(rp1 rp1Var, Throwable th) {
        if (th instanceof te2) {
            th = ((te2) th).U;
        }
        rp1Var.j(fy9.c(th));
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b9  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Long c(String str) {
        long j;
        long j2;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String string = r27.Z(y27.r(y27.r(lowerCase, ".", ""), " ", " ")).toString();
        if (r27.G(string)) {
            return null;
        }
        List listL = qz8.l("now", "right now", "just now", "arriving now", "сейчас", "прямо сейчас", "зараз", "jetzt", "sofort", "maintenant", "ahora", "agora", "adesso", "nu", "teraz", "şimdi", "今", "現在", "现在", "現在", "지금");
        long j3 = 0;
        if (!listL.isEmpty()) {
            Iterator it = listL.iterator();
            while (it.hasNext()) {
                if (r27.w(string, (String) it.next(), false)) {
                    return 0L;
                }
            }
        }
        Pattern patternCompile = Pattern.compile("\\b\\d{1,3}:\\d{1,2}\\b");
        patternCompile.getClass();
        Matcher matcher = patternCompile.matcher(string);
        matcher.getClass();
        hm4 hm4VarA = hw9.a(matcher, 0, string);
        long j4 = 1000;
        if (hm4VarA != null) {
            String strGroup = hm4VarA.a.group();
            strGroup.getClass();
            List listR = r27.R(strGroup, new String[]{":"});
            Long lV = y27.v((String) listR.get(0));
            Long lV2 = y27.v((String) listR.get(1));
            if (lV != null && lV2 != null && lV2.longValue() < 60) {
                return Long.valueOf((lV2.longValue() + (lV.longValue() * 60)) * 1000);
            }
        }
        p26 p26Var = new p26("(\\d+)\\s*(hour|hours|h|hr|minute|minutes|min|m|second|seconds|sec|s)");
        if (string.length() < 0) {
            throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + string.length());
        }
        List<hm4> listF = nl6.f(new bc2(2, new ga5(6, p26Var, string), o26.b0));
        if (listF.isEmpty()) {
            j = 1000;
        } else {
            long j5 = 0;
            for (hm4 hm4Var : listF) {
                long j6 = j3;
                long j7 = Long.parseLong((String) ((fm4) hm4Var.a()).get(1));
                String str2 = (String) ((fm4) hm4Var.a()).get(2);
                long j8 = j4;
                switch (str2.hashCode()) {
                    case -1074026988:
                        if (str2.equals("minute")) {
                            j2 = j7 * 60000;
                            j5 += j2;
                        }
                        break;
                    case -906279820:
                        if (str2.equals("second")) {
                            j2 = j7 * j8;
                            j5 += j2;
                        }
                        break;
                    case 104:
                        if (str2.equals("h")) {
                            j2 = j7 * 3600000;
                            j5 += j2;
                        }
                        break;
                    case 109:
                        if (str2.equals("m")) {
                            j2 = j7 * 60000;
                            j5 += j2;
                        }
                        break;
                    case 115:
                        if (str2.equals("s")) {
                            j2 = j7 * j8;
                            j5 += j2;
                        }
                        break;
                    case 3338:
                        if (str2.equals("hr")) {
                            j2 = j7 * 3600000;
                            j5 += j2;
                        }
                        break;
                    case 108114:
                        if (str2.equals("min")) {
                            j2 = j7 * 60000;
                            j5 += j2;
                        }
                        break;
                    case 113745:
                        if (str2.equals("sec")) {
                            j2 = j7 * j8;
                            j5 += j2;
                        }
                        break;
                    case 3208676:
                        if (str2.equals("hour")) {
                            j2 = j7 * 3600000;
                            j5 += j2;
                        }
                        break;
                    case 99469071:
                        if (str2.equals("hours")) {
                            j2 = j7 * 3600000;
                            j5 += j2;
                        }
                        break;
                    case 1064901855:
                        if (str2.equals("minutes")) {
                            j2 = j7 * 60000;
                            j5 += j2;
                        }
                        break;
                    case 1970096767:
                        if (str2.equals("seconds")) {
                            j2 = j7 * j8;
                            j5 += j2;
                        }
                        break;
                }
                j3 = j6;
                j4 = j8;
            }
            j = j4;
            if (j5 > j3) {
                return Long.valueOf(j5);
            }
        }
        Pattern patternCompile2 = Pattern.compile("\\d+");
        patternCompile2.getClass();
        Matcher matcher2 = patternCompile2.matcher(string);
        matcher2.getClass();
        hm4 hm4VarA2 = hw9.a(matcher2, 0, string);
        if (hm4VarA2 == null) {
            return null;
        }
        String strGroup2 = hm4VarA2.a.group();
        strGroup2.getClass();
        Long lV3 = y27.v(strGroup2);
        if (lV3 == null) {
            return null;
        }
        long jLongValue = lV3.longValue();
        List listL2 = qz8.l("min", "mins", "minute", "minutes", "мин", "минута", "минуты", "минут", "хв", "хвилина", "хвилини", "хвилин", "minute", "minuten", "minute", "minutes", "minuto", "minutos", "minuto", "minuti", "minuta", "minuty", "minut", "dk", "minuut", "minuten", "分", "分钟", "分鐘", "분", "phút");
        List<String> listL3 = qz8.l("sec", "secs", "second", "seconds", "сек", "секунда", "секунды", "секунд", "秒", "초");
        List listL4 = qz8.l("h", "hr", "hour", "hours", "ч", "час", "часа", "часов", "時間", "小时", "小時", "시간");
        if (!listL2.isEmpty()) {
            Iterator it2 = listL2.iterator();
            while (it2.hasNext()) {
                if (r27.w(string, (String) it2.next(), false)) {
                    return Long.valueOf(jLongValue * 60000);
                }
            }
        }
        if (!listL3.isEmpty()) {
            for (String str3 : listL3) {
                if (r27.w(string, str3, false) && str3.length() > 1) {
                    return Long.valueOf(jLongValue * j);
                }
            }
        }
        if (!listL4.isEmpty()) {
            Iterator it3 = listL4.iterator();
            while (it3.hasNext()) {
                if (r27.w(string, (String) it3.next(), false)) {
                    return Long.valueOf(jLongValue * 3600000);
                }
            }
        }
        if (!r27.w(string, "eta", false) && !r27.w(string, "arriv", false)) {
            Pattern patternCompile3 = Pattern.compile("\\bin\\s+\\d+");
            patternCompile3.getClass();
            if (!patternCompile3.matcher(string).find() && !r27.w(string, "через", false) && !r27.w(string, "за ", false)) {
                return null;
            }
        }
        return Long.valueOf(jLongValue * 60000);
    }

    public static final void d(Object[] objArr, int i, int i2) {
        objArr.getClass();
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }
}
