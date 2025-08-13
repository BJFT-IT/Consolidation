package com.consol.org.data.define;

import com.consol.org.data.document.sub.TermDTO;
import lombok.Getter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.IsoFields;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

@Getter
public enum Term {
    T1, T2, T3, T4, YTD;

    public static Term of(LocalDateTime ldt) {
        int quarter = ldt.get(IsoFields.QUARTER_OF_YEAR);
        switch (quarter){
            case 1:
               return T1;
            case 2:
                return T2;
            case 3:
                return T3;
            case 4:
                return T4;
            default:
                return null;
        }
    }

    public static TermDTO period(Term term, LocalDateTime now) {
        if(term == null) return null;

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        int year = now.getYear();
        LocalDateTime from;
        LocalDateTime to;

        switch (term) {
            case T1:
                from = LocalDateTime.parse(year + "-01-01 00:00:00", dtf);
                to = LocalDateTime.parse(year + "-03-01 23:59:59", dtf);
                to = to.with(TemporalAdjusters.lastDayOfMonth());
                break;
            case T2:
                from = LocalDateTime.parse(year + "-04-01 00:00:00", dtf);
                to = LocalDateTime.parse(year + "-06-01 23:59:59", dtf);
                to = to.with(TemporalAdjusters.lastDayOfMonth());
                break;
            case T3:
                from = LocalDateTime.parse(year + "-07-01 00:00:00", dtf);
                to = LocalDateTime.parse(year + "-09-01 23:59:59", dtf);
                to = to.with(TemporalAdjusters.lastDayOfMonth());
                break;
            case T4:
                from = LocalDateTime.parse(year + "-10-01 00:00:00", dtf);
                to = LocalDateTime.parse(year + "-12-01 23:59:59", dtf);
                to = to.with(TemporalAdjusters.lastDayOfMonth());
                break;
            case YTD:
                from = LocalDateTime.parse(year + "-01-01 00:00:00", dtf);
                to = now;
                break;
            default:
                return null;
        }

        return new TermDTO(from, to);
    }

    public static Term of(int index) {
        switch (index) {
            case 1:
                return T1;
            case 2:
                return T2;
            case 3:
                return T3;
            case 4:
                return T4;
            case 5:
                return YTD;
            default:
                return null;
        }
    }

    //Les trimestres inférieurs ou égales au trimestre passé en paramètre
    public static List<Term> previous(Term term) {
        return null;
    }
}
